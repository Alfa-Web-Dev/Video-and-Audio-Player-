package com.facebook.ads.redexgen.X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2136ln implements SensorEventListener {
    public C2136ln() {
    }

    public /* synthetic */ C2136ln(C2135lm r3) {
        this();
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor r3, int r4) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent r3) {
        C2138lp.A0D(r3.values);
        C2138lp.A04();
    }
}
