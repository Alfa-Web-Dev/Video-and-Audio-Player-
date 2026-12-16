package com.facebook.ads.redexgen.X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.widget.Toast;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2447qv implements SensorEventListener {
    public static byte[] A0A;
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public SensorManager A07;
    public final C0952Hc A08;
    public final Set<InterfaceC2446qu> A09;

    static {
        A02();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0A, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 79);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A0A = new byte[]{119, 65, 74, 87, 75, 86, 87, 4, 74, 75, 80, 4, 87, 81, 84, 84, 75, 86, 80, 65, 64, 17, 42, 35, 41, 43, 44, 37, 98, 44, 45, 54, 98, 49, 55, 50, 50, 45, 48, 54, 39, 38, 21, 3, 8, 21, 9, 20};
    }

    public C2447qv(C0952Hc r3) {
        this.A03 = 0;
        this.A00 = -1.0f;
        this.A01 = -1.0f;
        this.A02 = -1.0f;
        this.A09 = new CopyOnWriteArraySet();
        this.A08 = r3;
    }

    private void A01() {
        this.A07 = (SensorManager) this.A08.getSystemService(A00(42, 6, 41));
        if (this.A07 != null) goto L5;
        Toast.makeText(this.A08, A00(0, 21, 107), 1).show();
    L5:
        boolean r4 = false;
        r4 = this.A07.registerListener(this, this.A07.getDefaultSensor(1), 3);     // Catch: Exception -> L7
    L8:
        if (r4 == false) goto L10;
        return;
    L10:
        if (this.A07 == null) goto L16;
        this.A07.unregisterListener(this);
        return;
    L16:
        return;
    L7:
        Toast.makeText(this.A08, A00(21, 21, 13), 1).show();
        goto L8
    }

    public final void A03(InterfaceC2446qu r3) {
        if (this.A09.isEmpty() == false) goto L8;
        A01();
    L5:
        this.A09.add(r3);
        return;
    L8:
        if (this.A09.contains(r3) == false) goto L5;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor r3, int r4) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent r12) {
        if (r12.sensor.getType() == 1) goto L5;
        return;
    L5:
        long now = SystemClock.elapsedRealtime();
        if ((now - this.A04) <= 500) goto L9;
        this.A03 = 0;
    L9:
        if ((now - this.A06) <= 100) goto L24;
        float speed = (Math.abs(((((r12.values[0] + r12.values[1]) + r12.values[2]) - this.A00) - this.A01) - this.A02) / (now - this.A06)) * 10000.0f;
        if (speed <= 800.0f) goto L21;
        int r3 = this.A03 + 1;
        this.A03 = r3;
        if (r3 >= 3) goto L15;
    L20:
        this.A04 = now;
        goto L21
    L15:
        if ((now - this.A05) <= 1000) goto L20;
        this.A05 = now;
        this.A03 = 0;
        Iterator<InterfaceC2446qu> r4 = this.A09.iterator();
    L18:
        if (r4.hasNext() == false) goto L20;
        r4.next().AH3();
    L21:
        this.A06 = now;
        this.A00 = r12.values[0];
        this.A01 = r12.values[1];
        this.A02 = r12.values[2];
        return;
    }
}
