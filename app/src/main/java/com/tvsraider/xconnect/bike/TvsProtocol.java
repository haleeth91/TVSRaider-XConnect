package com.tvsraider.xconnect.bike;

/**
 * TVS protocol implementation boundary.
 *
 * IMPORTANT: this starter intentionally does not copy Disha's implementation.
 * Implement and validate frame encoding/decoding from independently captured test
 * vectors and documented protocol behaviour. Mark each decoded field as confirmed
 * or experimental until checked against the Raider cluster.
 */
public final class TvsProtocol {
    public static final String SERVICE_UUID = "5456534d-5647-5341-5342-454e544f5251";
    public static final String WRITE_CHARACTERISTIC_UUID = "00005352-0000-1000-8000-00805f9b34fb";
    public static final String NOTIFY_CHARACTERISTIC_UUID = "00005354-0000-1000-8000-00805f9b34fb";
    private TvsProtocol() {}
}
