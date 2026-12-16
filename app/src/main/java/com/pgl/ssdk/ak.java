package com.pgl.ssdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class ak implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float[] f58620a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f58621b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile ak f58622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Sensor f58623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Sensor f58624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Sensor f58625f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f58626g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f58627h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Context f58628i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AtomicReference<a> f58629j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f58630k;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f58631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f58632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float[] f58633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float[] f58634d;

        public a(long r3) {
            this.f58632b = null;
            this.f58633c = null;
            this.f58634d = null;
            this.f58631a = r3;
        }
    }

    static {
        f58620a = new float[]{999999.0f, 999999.0f, 999999.0f};
    }

    private ak(Context r3) {
        this.f58623d = null;
        this.f58624e = null;
        this.f58625f = null;
        this.f58626g = false;
        this.f58627h = false;
        this.f58629j = new AtomicReference();
        this.f58630k = 999999;
        this.f58628i = r3;
    }

    public static ak a(Context r3) {
        if (f58622c != null) goto L16;
        monitor-enter(ak.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f58622c != null) goto L11;
        f58622c = new ak(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(ak.class);     // Catch: Throwable -> L9
    L16:
        if (f58621b == false) goto L19;
        f58622c.c();
    L19:
        return f58622c;
    }

    private void c() {
        if (this.f58627h == false) goto L12;
        return;
    L12:
        SensorManager r3 = (SensorManager) this.f58628i.getApplicationContext().getSystemService("sensor");     // Catch: Exception -> L11
        if (r3 == null) goto L9;
        this.f58623d = r3.getDefaultSensor(1);     // Catch: Exception -> L11
        this.f58624e = r3.getDefaultSensor(2);     // Catch: Exception -> L11
        this.f58625f = r3.getDefaultSensor(4);     // Catch: Exception -> L11
    L9:
        this.f58627h = true;
    }

    private void e() {
        this.f58630k = -1;
        this.f58626g = false;
        SensorManager r3 = (SensorManager) this.f58628i.getApplicationContext().getSystemService("sensor");     // Catch: Exception -> L7
        if (r3 == null) goto L10;
        r3.unregisterListener(this);     // Catch: Exception -> L7
        return;
    L10:
        return;
    }

    public Object[] b() {
        Object[] r3 = new Object[6];
        a r4 = this.f58629j.get();
        if (f58621b == false) goto L22;
        if (r4 == null) goto L22;
        int r5 = 0;
    L7:
        if (this.f58623d == null) goto L11;
        if (r4.f58632b != null) goto L11;
    L18:
        ay.a(50);
        r5 = r5 + 1;
        if (r5 <= 20) goto L7;
    L20:
        e();
        this.f58626g = false;
        a(r3, r4);
        this.f58629j.set(null);
        return r3;
    L11:
        if (this.f58624e == null) goto L15;
        if (r4.f58633c == null) goto L18;
    L15:
        if (this.f58625f == null) goto L20;
        if (r4.f58634d != null) goto L20;
    L22:
        a(r3);
        return r3;
    }

    public boolean d() {
        if (this.f58623d == null) goto L18;
        SensorManager r3 = (SensorManager) this.f58628i.getApplicationContext().getSystemService("sensor");     // Catch: Throwable -> L16
        if (r3 == null) goto L18;
        boolean r4 = r3.registerListener(this, this.f58623d, 2);     // Catch: Throwable -> L16
        Sensor r5 = this.f58624e;     // Catch: Throwable -> L16
        if (r5 == null) goto L9;
        r3.registerListener(this, r5, 2);     // Catch: Throwable -> L16
    L9:
        Sensor r6 = this.f58625f;     // Catch: Throwable -> L16
        if (r6 == null) goto L12;
        r3.registerListener(this, r6, 2);     // Catch: Throwable -> L16
    L12:
        if (r4 == true) goto L14;
        e();     // Catch: Throwable -> L16
        goto L18
    L14:
        long r7 = System.currentTimeMillis();     // Catch: Throwable -> L16
        this.f58630k = r7;     // Catch: Throwable -> L16
        this.f58629j.set(new a(r7));     // Catch: Throwable -> L16
        this.f58626g = true;     // Catch: Throwable -> L16
    L16:
        e();
    L18:
        return this.f58626g;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor r3, int r4) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent r4) {
        a r3 = this.f58629j.get();
        if (r3 == null) goto L27;
        int r5 = r4.sensor.getType();
        if (r5 == 1) goto L20;
        if (r5 == 2) goto L16;
        if (r5 == 4) goto L12;
        return;
    L12:
        if (r3.f58634d != null) goto L24;
        r3.f58634d = r4.values;
        return;
    L24:
        return;
    L16:
        if (r3.f58633c != null) goto L25;
        r3.f58633c = r4.values;
        return;
    L25:
        return;
    L20:
        if (r3.f58632b != null) goto L26;
        r3.f58632b = r4.values;
        return;
    L26:
        return;
    }

    public void a() {
        if (f58621b == true) goto L5;
        return;
    L5:
        if (this.f58626g == true) goto L9;
        d();
        return;
    }

    private static void a(Object[] r3) {
        Float r4 = Float.valueOf(999999.0f);
        r3[0] = r4;
        r3[1] = r4;
        r3[2] = r4;
        r3[3] = 999999L;
        float[] r5 = f58620a;
        r3[4] = r5;
        r3[5] = r5;
    }

    private static void a(Object[] r6, a r7) {
        Float r3 = Float.valueOf(999999.0f);
        float[] r4 = r7.f58632b;
        if (r4 == null) goto L9;
        float[] r5 = r7.f58633c;
        if (r5 == null) goto L7;
        float[] r8 = a(r6, r4, r5);
    L8:
        r6[0] = Float.valueOf(r8[0]);
        r6[1] = Float.valueOf(r8[1]);
        r6[2] = Float.valueOf(r8[2]);
        r6[4] = r7.f58632b;
    L10:
        r6[3] = Long.valueOf(r7.f58631a);
        float[] r9 = r7.f58634d;
        if (r9 == null) goto L14;
        r6[5] = r9;
        return;
    L14:
        r6[5] = f58620a;
        return;
    L7:
        r8 = a(r6, r4);
        goto L8
    L9:
        r6[0] = r3;
        r6[1] = r3;
        r6[2] = r3;
        r6[4] = f58620a;
        goto L10
    }

    private static float[] a(Object[] r8, float[] r9) {
        float r3 = r9[0];
        float r4 = r9[1];
        float r10 = r9[2];
        float r5 = 1.0f / ((float) Math.sqrt(((r3 * r3) + (r4 * r4)) + (r10 * r10)));
        return new float[]{999999.0f, (((float) Math.toDegrees((float) Math.asin(-(r4 * r5)))) + 360.0f) % 360.0f, (((float) Math.toDegrees((float) Math.atan2(-(r3 * r5), r10 * r5))) + 360.0f) % 360.0f};
    }

    private static float[] a(Object[] r7, float[] r8, float[] r9) {
        float[] r3 = new float[9];
        float[] r4 = new float[3];
        SensorManager.getRotationMatrix(r3, new float[9], r8, r9);
        SensorManager.getOrientation(r3, r4);
        return new float[]{(((float) Math.toDegrees(r4[0])) + 360.0f) % 360.0f, (((float) Math.toDegrees(r4[1])) + 360.0f) % 360.0f, (((float) Math.toDegrees(r4[2])) + 360.0f) % 360.0f};
    }
}
