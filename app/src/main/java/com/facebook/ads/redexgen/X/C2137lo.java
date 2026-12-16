package com.facebook.ads.redexgen.X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2137lo implements SensorEventListener {
    public C2137lo() {
    }

    public /* synthetic */ C2137lo(C2135lm r3) {
        this();
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor r3, int r4) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent r3) {
        C2138lp.A0E(r3.values);
        C2138lp.A05();
    }
}
