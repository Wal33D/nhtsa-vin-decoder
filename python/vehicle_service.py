"""
High-level vehicle safety service that combines VIN decoding with recall lookup.
"""

from dataclasses import dataclass, field
from typing import List, Optional

from .nhtsa_vin_decoder import NHTSAVinDecoder, VehicleData
from .recall_lookup import NHTSARecallLookup, RecallRecord


@dataclass
class VehicleSafetyReport:
    """Aggregate result containing decoded vehicle data and associated recalls."""

    vehicle: VehicleData
    recalls: List[RecallRecord] = field(default_factory=list)
    errors: List[str] = field(default_factory=list)

    def has_recalls(self) -> bool:
        """Return True if any recalls were found."""
        return len(self.recalls) > 0

    def has_critical_recalls(self) -> bool:
        """Return True if any recall is marked as critical."""
        return any(recall.is_critical_safety() for recall in self.recalls)


class NHTSAVehicleSafetyService:
    """
    Unified service that decodes a VIN and retrieves relevant NHTSA recall data.

    Typical usage:

        service = NHTSAVehicleSafetyService()
        report = service.get_vehicle_safety_report("1HGCM82633A004352")

        if report.has_critical_recalls():
            ... alert driver ...
    """

    def __init__(
        self,
        decoder: Optional[NHTSAVinDecoder] = None,
        recall_lookup: Optional[NHTSARecallLookup] = None,
    ):
        self._decoder = decoder or NHTSAVinDecoder()
        self._recall_lookup = recall_lookup or NHTSARecallLookup()

    def decode_vin(self, vin: str, model_year: Optional[str] = None) -> VehicleData:
        """Decode VIN using the underlying decoder."""
        return self._decoder.decode(vin, model_year=model_year)

    def get_vehicle_recalls(self, vin: str) -> List[RecallRecord]:
        """
        Retrieve recalls for the supplied VIN.

        Falls back to make/model/year lookup when VIN lookups return no data.
        """
        recalls = self._recall_lookup.get_recalls_by_vin(vin)
        if recalls:
            return recalls

        # Fall back to decode + make/model search if VIN lookup fails
        vehicle = self._decoder.decode(vin)
        if vehicle.make and vehicle.model:
            model_year = str(vehicle.year) if vehicle.year else None
            fallback_recalls = self._recall_lookup.get_recalls_for_vehicle(
                vehicle.make,
                vehicle.model,
                model_year,
            )
            if fallback_recalls:
                return fallback_recalls
        return []

    def get_vehicle_safety_report(
        self,
        vin: str,
        model_year: Optional[str] = None,
    ) -> VehicleSafetyReport:
        """
        Decode the VIN and retrieve recall information in a single call.
        """
        errors: List[str] = []
        vehicle = self._decoder.decode(vin, model_year=model_year)

        if vehicle.error_text:
            errors.append(vehicle.error_text)

        recalls = self._recall_lookup.get_recalls_by_vin(vin)
        if not recalls and vehicle.make and vehicle.model:
            fallback_year = model_year or (str(vehicle.year) if vehicle.year else None)
            recalls = self._recall_lookup.get_recalls_for_vehicle(
                vehicle.make,
                vehicle.model,
                fallback_year,
            )

        return VehicleSafetyReport(vehicle=vehicle, recalls=recalls, errors=errors)

    def clear_cache(self) -> None:
        """Clear caches for decoder and recall lookup."""
        self._decoder.decode.cache_clear()  # type: ignore[attr-defined]
        self._recall_lookup.clear_cache()
