package com.mbridge.msdk.config.component.sen;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.constraintlayout.motion.widget.Key;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SensorManager f52389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.mbridge.msdk.config.component.sen.a> f52390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SensorEventListener f52391c;

    class a implements SensorEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f52392a;

        a(b r3) {
            this.f52392a = r3;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor r3, int r4) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent r18) {
            String r3 = r18.sensor.getName().toLowerCase();
            float[] r4 = r18.values;
            HashMap r5 = new HashMap();
            r5.put(com.mbridge.msdk.config.component.common.util.c.b("type"), "accelerometer");
            r5.put(com.mbridge.msdk.config.component.common.util.c.b("x"), String.valueOf(r4[0]));
            r5.put(com.mbridge.msdk.config.component.common.util.c.b("y"), String.valueOf(r4[1]));
            r5.put(com.mbridge.msdk.config.component.common.util.c.b("z"), String.valueOf(r4[2]));
            float[] r11 = new float[3];
            float[] r12 = new float[3];
            float[] r13 = new float[3];
            float[] r15 = new float[9];
            float[] r14 = new float[9];
            if (r18.sensor.getType() != 1) goto L6;
            float[] r6 = r18.values;
            System.arraycopy(r6, 0, r11, 0, r6.length);
        L9:
            if (r3.contains("accelerometer") == false) goto L16;
            if (SensorManager.getRotationMatrix(r15, r14, r11, r12) == false) goto L13;
            SensorManager.getOrientation(r15, r13);
            Math.toDegrees(r13[0]);
            float r7 = (float) Math.toDegrees(r13[1]);
            float r8 = (float) Math.toDegrees(r13[2]);
            float r9 = r4[0];
            float r10 = r4[1];
            float r16 = r4[2];
            double r17 = Math.sqrt(((r9 * r9) + (r10 * r10)) + (r16 * r16));
            r5.put(com.mbridge.msdk.config.component.common.util.c.b("tileX"), String.valueOf(r7));
            r5.put(com.mbridge.msdk.config.component.common.util.c.b("tileY"), String.valueOf(r8));
            r5.put(com.mbridge.msdk.config.component.common.util.c.b("magnitude"), String.valueOf(r17));
        L13:
            r5.put(com.mbridge.msdk.config.component.common.util.c.b("type"), "accelerometer");
            b.a(this.f52392a, r5);
            return;
        L16:
            if (r3.contains("magnetic") == false) goto L20;
            r5.put(com.mbridge.msdk.config.component.common.util.c.b("type"), "magnetic");
            b.a(this.f52392a, r5);
            return;
        L20:
            if (r3.contains("gyroscope") == false) goto L24;
            r5.put(com.mbridge.msdk.config.component.common.util.c.b("type"), "gyroscope");
            b.a(this.f52392a, r5);
            return;
        L24:
            if (r3.contains(Key.ROTATION) == false) goto L27;
            float r19 = r4[3];
            r5.put(com.mbridge.msdk.config.component.common.util.c.b("type"), Key.ROTATION);
            r5.put(com.mbridge.msdk.config.component.common.util.c.b("cos"), String.valueOf(r19));
            b.a(this.f52392a, r5);
            return;
        L27:
            return;
        L6:
            if (r18.sensor.getType() != 2) goto L9;
            float[] r20 = r18.values;
            System.arraycopy(r20, 0, r12, 0, r20.length);
            goto L9
        }
    }

    public b() {
        this.f52390b = new ArrayList();
        this.f52391c = new a(this);
        this.f52389a = (SensorManager) com.mbridge.msdk.foundation.controller.c.n().d().getSystemService("sensor");
    }

    static /* synthetic */ void a(b r3, HashMap r4) {
        r3.a(r4);
    }

    public void b(com.mbridge.msdk.config.component.sen.a r3) {
        if (r3 == null) goto L5;
        this.f52390b.remove(r3);
        return;
    }

    public void a(com.mbridge.msdk.config.component.sen.a r3) {
        if (this.f52390b.contains(r3) == true) goto L6;
        this.f52390b.add(r3);
        return;
    }

    public void a() {
        SensorManager r3 = this.f52389a;
        if (r3 == null) goto L5;
        r3.unregisterListener(this.f52391c);
    L5:
        this.f52390b.clear();
    }

    private void a(HashMap<String, Object> r3) {
        com.mbridge.msdk.config.component.base.b r4 = new com.mbridge.msdk.config.component.base.b();
        r4.b("917002");
        r4.a(r3);
        Iterator<com.mbridge.msdk.config.component.sen.a> r5 = this.f52390b.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().a(r4);
        goto L4
    }

    private void a(String r4, String r5) {
        com.mbridge.msdk.config.component.base.b r3 = new com.mbridge.msdk.config.component.base.b();
        r3.b("917002");
        HashMap r6 = new HashMap();
        r6.put(com.mbridge.msdk.config.component.common.util.c.b("type"), r4);
        r6.put(com.mbridge.msdk.config.component.common.util.c.b(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE), a(r4));
        r6.put(com.mbridge.msdk.config.component.common.util.c.b("reason"), r5);
        r3.a(r6);
        Iterator<com.mbridge.msdk.config.component.sen.a> r7 = this.f52390b.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r7.next().a(r3);
        goto L4
    }

    private String a(String r3) {
        if (r3.contains("accelerometer") == false) goto L7;
        return "200001";
    L7:
        if (r3.contains("magnetic") == false) goto L11;
        return "200002";
    L11:
        if (r3.contains("gyroscope") == false) goto L15;
        return "200003";
    L15:
        if (r3.contains(Key.ROTATION) == false) goto L18;
        return "200004";
    L18:
        return "";
    }

    public void a(int r3, String r4, int r5) {
        Sensor r6 = this.f52389a.getDefaultSensor(r3);     // Catch: Exception -> L6
        if (r6 == null) goto L8;
        this.f52389a.registerListener(this.f52391c, r6, r5);     // Catch: Exception -> L6
        return;
    L8:
        a(r4, r4 + " is not available");     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        a(r4, e.getMessage());
    }
}
