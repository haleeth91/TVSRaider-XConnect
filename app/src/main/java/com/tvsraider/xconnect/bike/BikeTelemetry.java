package com.tvsraider.xconnect.bike;

/** Immutable snapshot of readings received from the motorcycle. Unknown values are -1. */
public final class BikeTelemetry {
    public final int speedKmh, rpm, gear, fuelBars, powerMode;
    public final float odometerKm, tripBKm, averageKmPerLitre, batteryVolts;
    public final long receivedAtMillis;

    public BikeTelemetry(int speedKmh, int rpm, int gear, int fuelBars, int powerMode,
                         float odometerKm, float tripBKm, float averageKmPerLitre,
                         float batteryVolts, long receivedAtMillis) {
        this.speedKmh = speedKmh; this.rpm = rpm; this.gear = gear;
        this.fuelBars = fuelBars; this.powerMode = powerMode;
        this.odometerKm = odometerKm; this.tripBKm = tripBKm;
        this.averageKmPerLitre = averageKmPerLitre; this.batteryVolts = batteryVolts;
        this.receivedAtMillis = receivedAtMillis;
    }

    public static BikeTelemetry empty() {
        return new BikeTelemetry(-1, -1, -1, -1, -1, -1, -1, -1, -1, 0);
    }
}
