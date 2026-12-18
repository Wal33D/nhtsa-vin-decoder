import { VehicleSafetyService, VINDecoder, RecallLookup, RecallRecord, VehicleData } from '../src';

describe('VehicleSafetyService', () => {
  const sampleVehicle: VehicleData = {
    vin: '1HGCM82633A004352',
    make: 'Honda',
    model: 'Accord',
    modelYear: '2003'
  };

  it('returns recalls directly from VIN lookup when available', async () => {
    const recallRecords: RecallRecord[] = [
      { nhtsaCampaignNumber: 'TEST001' }
    ];

    const mockDecoder = {
      decode: jest.fn().mockResolvedValue(sampleVehicle)
    } as unknown as VINDecoder;

    const mockRecallLookup = {
      getRecallsByVIN: jest.fn().mockResolvedValue(recallRecords),
      getRecalls: jest.fn()
    } as unknown as RecallLookup;

    const service = new VehicleSafetyService({ decoder: mockDecoder, recallLookup: mockRecallLookup });
    const recalls = await service.getRecallsForVin('1HGCM82633A004352');

    expect(recalls).toEqual(recallRecords);
    expect(mockRecallLookup.getRecallsByVIN).toHaveBeenCalledWith('1HGCM82633A004352');
    expect(mockRecallLookup.getRecalls).not.toHaveBeenCalled();
  });

  it('falls back to make/model/year when VIN lookup returns nothing', async () => {
    const fallbackRecalls: RecallRecord[] = [
      { nhtsaCampaignNumber: 'TEST002' }
    ];

    const mockDecoder = {
      decode: jest.fn().mockResolvedValue(sampleVehicle)
    } as unknown as VINDecoder;

    const mockRecallLookup = {
      getRecallsByVIN: jest.fn().mockResolvedValue([]),
      getRecalls: jest.fn().mockResolvedValue(fallbackRecalls)
    } as unknown as RecallLookup;

    const service = new VehicleSafetyService({ decoder: mockDecoder, recallLookup: mockRecallLookup });
    const recalls = await service.getRecallsForVin('1HGCM82633A004352');

    expect(recalls).toEqual(fallbackRecalls);
    expect(mockRecallLookup.getRecalls).toHaveBeenCalledWith('Honda', 'Accord', '2003');
  });

  it('builds a safety report combining vehicle and recall data', async () => {
    const recallRecords: RecallRecord[] = [
      { nhtsaCampaignNumber: 'TEST003', parkOutside: true }
    ];

    const mockDecoder = {
      decode: jest.fn().mockResolvedValue(sampleVehicle)
    } as unknown as VINDecoder;

    const mockRecallLookup = {
      getRecallsByVIN: jest.fn().mockResolvedValue(recallRecords),
      getRecalls: jest.fn()
    } as unknown as RecallLookup;

    const service = new VehicleSafetyService({ decoder: mockDecoder, recallLookup: mockRecallLookup });
    const report = await service.getVehicleSafetyReport('1HGCM82633A004352');

    expect(report.vehicle).toEqual(sampleVehicle);
    expect(report.recalls).toEqual(recallRecords);
    expect(report.errors).toHaveLength(0);
  });
});
