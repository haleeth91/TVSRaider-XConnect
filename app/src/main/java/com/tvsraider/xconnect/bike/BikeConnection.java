package com.tvsraider.xconnect.bike;

/**
 * BLE connection boundary. Implement scanning, GATT discovery, notifications and reconnect
 * policy here. Keep Android Bluetooth APIs out of screens and business logic.
 */
public interface BikeConnection {
    interface Listener {
        void onConnectionStateChanged(State state, String detail);
        void onTelemetry(BikeTelemetry telemetry);
        void onError(String message, Throwable cause);
    }
    enum State { DISCONNECTED, SCANNING, CONNECTING, DISCOVERING_SERVICES, CONNECTED, ERROR }
    void setListener(Listener listener);
    void startScan();
    void connect(String deviceAddress);
    void disconnect();
    State getState();
}
