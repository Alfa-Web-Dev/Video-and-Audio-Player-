package com.mbridge.msdk.shake;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f55794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f55795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f55796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f55797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f55799f;

    public b(int r3, int r4) {
        this.f55794a = 0;
        this.f55795b = 0.0f;
        this.f55796c = 0.0f;
        this.f55797d = 0.0f;
        this.f55798e = r3;
        this.f55799f = r4;
    }

    public abstract void a();

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor r3, int r4) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent r9) {
        float[] r10 = r9.values;
        float r3 = -r10[0];
        float r4 = -r10[1];
        float r11 = -r10[2];
        float r5 = this.f55795b;
        if (r5 != 0.0f) goto L5;
    L6:
        float r6 = this.f55796c;
        if (r6 != 0.0f) goto L9;
    L10:
        float r7 = this.f55797d;
        if (r7 != 0.0f) goto L13;
    L17:
        this.f55795b = r3;
        this.f55796c = r4;
        this.f55797d = r11;
        return;
    L13:
        if (Math.abs(r11 - r7) <= this.f55798e) goto L17;
    L14:
        long r8 = System.currentTimeMillis();
        if ((r8 - this.f55794a) <= this.f55799f) goto L17;
        this.f55794a = r8;
        a();
        goto L17
    L9:
        if (Math.abs(r4 - r6) > this.f55798e) goto L14;
    L5:
        if (Math.abs(r3 - r5) > this.f55798e) goto L14;
        goto L6
    }
}
