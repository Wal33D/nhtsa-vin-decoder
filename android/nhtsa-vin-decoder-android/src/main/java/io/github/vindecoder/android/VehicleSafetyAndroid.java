package io.github.vindecoder.android;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import io.github.vindecoder.nhtsa.VehicleSafetyReport;
import io.github.vindecoder.nhtsa.VehicleSafetyService;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/**
 * Android-friendly wrapper that bundles VIN decoding with recall lookup.
 */
public class VehicleSafetyAndroid {

    private final VehicleSafetyService safetyService;
    private final Executor executor;
    private final Handler mainHandler;

    public interface VehicleSafetyCallback {
        void onSuccess(VehicleSafetyReport report);
        void onError(String error);
    }

    public VehicleSafetyAndroid(Context context) {
        this(new VehicleSafetyService());
    }

    public VehicleSafetyAndroid(VehicleSafetyService safetyService) {
        this.safetyService = safetyService;
        this.executor = Executors.newFixedThreadPool(3);
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    /**
     * Fetch a vehicle safety report asynchronously. Callbacks are posted on the main thread.
     */
    public void getVehicleSafetyReport(String vin, VehicleSafetyCallback callback) {
        safetyService.getVehicleSafetyReport(vin, new VehicleSafetyService.VehicleSafetyCallback() {
            @Override
            public void onSuccess(VehicleSafetyReport report) {
                mainHandler.post(() -> callback.onSuccess(report));
            }

            @Override
            public void onError(String error) {
                mainHandler.post(() -> callback.onError(error));
            }
        });
    }

    /**
     * Blocking helper executed on background thread provided by the caller.
     */
    public VehicleSafetyReport getVehicleSafetyReportSync(String vin, String modelYear) throws IOException {
        return safetyService.getVehicleSafetyReportBlocking(vin, modelYear);
    }

    /**
     * Execute blocking lookup on internal executor and deliver result back on main thread.
     */
    public void getVehicleSafetyReportBlocking(String vin, String modelYear, VehicleSafetyCallback callback) {
        executor.execute(() -> {
            try {
                VehicleSafetyReport report = safetyService.getVehicleSafetyReportBlocking(vin, modelYear);
                mainHandler.post(() -> callback.onSuccess(report));
            } catch (IOException ex) {
                mainHandler.post(() -> callback.onError(ex.getMessage()));
            }
        });
    }

    public void clearCache() {
        safetyService.clearCache();
    }
}
