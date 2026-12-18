import { VINDecoder } from './vin-decoder';
import { RecallLookup } from './recall-lookup';
import {
  DecoderOptions,
  RecallLookupOptions,
  RecallRecord,
  VehicleData
} from './types';

export interface VehicleSafetyReport {
  vehicle: VehicleData;
  recalls: RecallRecord[];
  errors: string[];
}

export interface VehicleSafetyServiceOptions {
  decoderOptions?: DecoderOptions;
  recallOptions?: RecallLookupOptions;
  decoder?: VINDecoder;
  recallLookup?: RecallLookup;
}

export class VehicleSafetyService {
  private readonly decoder: VINDecoder;
  private readonly recallLookup: RecallLookup;

  constructor(options: VehicleSafetyServiceOptions = {}) {
    this.decoder = options.decoder ?? new VINDecoder(options.decoderOptions);
    this.recallLookup = options.recallLookup ?? new RecallLookup(options.recallOptions);
  }

  async decodeVin(vin: string, modelYear?: string): Promise<VehicleData> {
    return this.decoder.decode(vin, modelYear);
  }

  async getRecallsForVin(vin: string): Promise<RecallRecord[]> {
    const normalizedVin = vin?.trim();
    if (!normalizedVin) {
      return [];
    }

    const recalls = await this.recallLookup.getRecallsByVIN(normalizedVin);
    if (recalls.length > 0) {
      return recalls;
    }

    // Fallback to make/model lookup when VIN endpoint returns nothing
    const vehicle = await this.decoder.decode(normalizedVin);
    if (vehicle.make && vehicle.model) {
      const modelYear = vehicle.modelYear ? String(vehicle.modelYear) : undefined;
      return this.recallLookup.getRecalls(vehicle.make, vehicle.model, modelYear);
    }

    return [];
  }

  async getVehicleSafetyReport(vin: string, modelYear?: string): Promise<VehicleSafetyReport> {
    const errors: string[] = [];
    const vehicle = await this.decoder.decode(vin, modelYear);

    if (vehicle.errorText) {
      errors.push(vehicle.errorText);
    }

    let recalls: RecallRecord[] = [];
    try {
      recalls = await this.recallLookup.getRecallsByVIN(vin);
      if (recalls.length === 0 && vehicle.make && vehicle.model) {
        const fallbackYear = modelYear ?? (vehicle.modelYear ? String(vehicle.modelYear) : undefined);
        recalls = await this.recallLookup.getRecalls(vehicle.make, vehicle.model, fallbackYear);
      }
    } catch (error) {
      errors.push(error instanceof Error ? error.message : String(error));
    }

    return { vehicle, recalls, errors };
  }
}
