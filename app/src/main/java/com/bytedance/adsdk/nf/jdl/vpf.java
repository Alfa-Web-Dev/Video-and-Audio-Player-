package com.bytedance.adsdk.nf.jdl;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
class vpf {
    private static SparseArray<WeakReference<Interpolator>> nf;
    private static final Interpolator qam = null;

    static {
        qam = new LinearInterpolator();
    }

    vpf() {
    }

    private static <T> com.bytedance.adsdk.nf.no.qam<T> nf(com.bytedance.adsdk.nf.no r24, JsonReader r25, float r26, yfq<T> r27) throws IOException {
        r25.beginObject();
        boolean r6 = false;
        PointF r7 = null;
        PointF r8 = null;
        PointF r9 = null;
        T r10 = null;
        PointF r11 = null;
        PointF r12 = null;
        PointF r13 = null;
        PointF r14 = null;
        PointF r15 = null;
        float r16 = 0.0f;
        T r17 = null;
    L4:
        if (r25.hasNext() == false) goto L113;
        String r3 = r25.nextName();
        r3.getClass();
        byte r20 = -1;
        switch(r3.hashCode()) {
            case 101: goto L37;
            case 104: goto L33;
            case 105: goto L29;
            case 111: goto L25;
            case 115: goto L21;
            case 116: goto L17;
            case 3701: goto L13;
            case 3707: goto L9;
            default: goto L41;
        };
    L9:
        if (r3.equals(TypedValues.TransitionType.S_TO) == false) goto L41;
        r20 = 7;
        goto L41
    L13:
        if (r3.equals("ti") == false) goto L41;
        r20 = 6;
        goto L41
    L17:
        if (r3.equals("t") == false) goto L41;
        r20 = 5;
        goto L41
    L21:
        if (r3.equals(CmcdData.STREAMING_FORMAT_SS) == false) goto L41;
        r20 = 4;
        goto L41
    L25:
        if (r3.equals("o") == false) goto L41;
        r20 = 3;
        goto L41
    L29:
        if (r3.equals(CmcdData.OBJECT_TYPE_INIT_SEGMENT) == false) goto L41;
        r20 = 2;
        goto L41
    L33:
        if (r3.equals(CmcdData.STREAMING_FORMAT_HLS) == false) goto L41;
        r20 = 1;
        goto L41
    L37:
        if (r3.equals("e") == false) goto L41;
        r20 = 0;
    L41:
        switch(r20) {
            case 0: goto L112;
            case 1: goto L108;
            case 2: goto L78;
            case 3: goto L47;
            case 4: goto L46;
            case 5: goto L45;
            case 6: goto L44;
            case 7: goto L43;
            default: goto L42;
        };
    L43:
        r14 = bb.nf(r25, r26);
        goto L4
    L44:
        r15 = bb.nf(r25, r26);
        goto L4
    L45:
        r16 = (float) r25.nextDouble();
        goto L4
    L46:
        r10 = r27.nf(r25, r26);
        goto L4
    L47:
        boolean r21 = r6;
        if (r25.peek() != JsonToken.BEGIN_OBJECT) goto L77;
        r25.beginObject();
        float r4 = 0.0f;
        float r18 = 0.0f;
        float r19 = 0.0f;
        float r110 = 0.0f;
    L51:
        if (r25.hasNext() == false) goto L75;
        r10 = r10;
        String r111 = r25.nextName();
        r111.getClass();
        if (r111.equals("x") == true) goto L67;
        if (r111.equals("y") == false) goto L56;
        JsonToken r22 = r25.peek();
        JsonToken r112 = JsonToken.NUMBER;
        if (r22 == r112) goto L60;
        r25.beginArray();
        PointF r23 = r14;
        PointF r28 = r15;
        r18 = (float) r25.nextDouble();
        if (r25.peek() != r112) goto L64;
        r110 = (float) r25.nextDouble();
    L65:
        r25.endArray();
    L66:
        r14 = r23;
        r15 = r28;
        goto L51
    L64:
        r110 = r18;
        goto L65
    L60:
        r110 = (float) r25.nextDouble();
        r18 = r110;
        goto L51
    L56:
        r25.skipValue();
        goto L51
    L67:
        r23 = r14;
        r28 = r15;
        JsonToken r5 = r25.peek();
        JsonToken r29 = JsonToken.NUMBER;
        if (r5 != r29) goto L70;
        r19 = (float) r25.nextDouble();
        r4 = r19;
        goto L66
    L70:
        r25.beginArray();
        r4 = (float) r25.nextDouble();
        if (r25.peek() != r29) goto L73;
        r19 = (float) r25.nextDouble();
    L74:
        r25.endArray();
        goto L66
    L73:
        r19 = r4;
        goto L74
    L75:
        PointF r30 = new PointF(r4, r18);
        PointF r31 = new PointF(r19, r110);
        r25.endObject();
        r9 = r30;
        r11 = r31;
    L76:
        r6 = r21;
        goto L4
    L77:
        r7 = bb.nf(r25, r26);
        goto L76
    L78:
        boolean r210 = r6;
        T r211 = r10;
        PointF r212 = r14;
        PointF r213 = r15;
        if (r25.peek() != JsonToken.BEGIN_OBJECT) goto L107;
        r25.beginObject();
        float r32 = 0.0f;
        float r33 = 0.0f;
        float r113 = 0.0f;
        float r114 = 0.0f;
    L82:
        if (r25.hasNext() == false) goto L104;
        String r115 = r25.nextName();
        r115.getClass();
        if (r115.equals("x") == false) goto L86;
        JsonToken r34 = r25.peek();
        JsonToken r116 = JsonToken.NUMBER;
        if (r34 == r116) goto L98;
        r25.beginArray();
        r32 = (float) r25.nextDouble();
        if (r25.peek() != r116) goto L102;
        r113 = (float) r25.nextDouble();
    L103:
        r25.endArray();
        goto L82
    L102:
        r113 = r32;
        goto L103
    L98:
        r113 = (float) r25.nextDouble();
        r32 = r113;
        goto L82
    L86:
        if (r115.equals("y") == false) goto L87;
        JsonToken r35 = r25.peek();
        JsonToken r117 = JsonToken.NUMBER;
        if (r35 == r117) goto L90;
        r25.beginArray();
        r33 = (float) r25.nextDouble();
        if (r25.peek() != r117) goto L94;
        r114 = (float) r25.nextDouble();
    L95:
        r25.endArray();
        goto L82
    L94:
        r114 = r33;
        goto L95
    L90:
        r114 = (float) r25.nextDouble();
        r33 = r114;
        goto L82
    L87:
        r25.skipValue();
        goto L82
    L104:
        PointF r36 = new PointF(r32, r33);
        r13 = new PointF(r113, r114);
        r25.endObject();
        r12 = r36;
    L105:
        r6 = r210;
    L106:
        r10 = r211;
        r14 = r212;
        r15 = r213;
        goto L4
    L107:
        r8 = bb.nf(r25, r26);
        goto L105
    L108:
        r211 = r10;
        r212 = r14;
        r213 = r15;
        if (r25.nextInt() != 1) goto L111;
        r6 = true;
        goto L106
    L111:
        r6 = false;
        goto L106
    L112:
        r17 = r27.nf(r25, r26);
        goto L4
    L42:
        r25.skipValue();
        goto L4
    L113:
        boolean r214 = r6;
        T r215 = r10;
        PointF r216 = r14;
        PointF r217 = r15;
        r25.endObject();
        if (r214 == false) goto L116;
        r17 = r215;
    L125:
        Interpolator r37 = qam;
    L119:
        Interpolator r38 = r37;
        T r118 = r17;
        Interpolator r119 = null;
        Interpolator r120 = null;
    L126:
        if (r119 == null) goto L129;
        if (r120 == null) goto L129;
        com.bytedance.adsdk.nf.no.qam<T> r39 = new com.bytedance.adsdk.nf.no.qam(r24, r215, r118, r119, r120, r16, null);
    L130:
        r39.qgq = r216;
        r39.xi = r217;
        return r39;
    L129:
        r39 = new com.bytedance.adsdk.nf.no.qam(r24, r215, r118, r38, r16, null);
        goto L130
    L116:
        if (r7 == null) goto L120;
        if (r8 == null) goto L120;
        r37 = qam(r7, r8);
    L120:
        if (r9 == null) goto L125;
        if (r11 == null) goto L125;
        if (r12 == null) goto L125;
        if (r13 == null) goto L125;
        r119 = qam(r9, r12);
        r120 = qam(r11, r13);
        r118 = r17;
        r38 = null;
        goto L126
    }

    private static SparseArray<WeakReference<Interpolator>> qam() {
        if (nf != null) goto L6;
        nf = new SparseArray();
    L6:
        return nf;
    }

    private static WeakReference<Interpolator> qam(int r3) {
        monitor-enter(vpf.class);
        WeakReference<Interpolator> r4 = qam().get(r3);     // Catch: Throwable -> L7
        monitor-exit(vpf.class);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    private static void qam(int r3, WeakReference<Interpolator> r4) {
        monitor-enter(vpf.class);
        nf.put(r3, r4);     // Catch: Throwable -> L7
        monitor-exit(vpf.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static <T> com.bytedance.adsdk.nf.no.qam<T> qam(JsonReader r3, com.bytedance.adsdk.nf.no r4, float r5, yfq<T> r6, boolean r7, boolean r8) throws IOException {
        if (r7 == false) goto L6;
        if (r8 == false) goto L6;
        return nf(r4, r3, r5, r6);
    L6:
        if (r7 == false) goto L10;
        return qam(r4, r3, r5, r6);
    L10:
        return qam(r3, r5, r6);
    }

    private static <T> com.bytedance.adsdk.nf.no.qam<T> qam(com.bytedance.adsdk.nf.no r16, JsonReader r17, float r18, yfq<T> r19) throws IOException {
        r17.beginObject();
        PointF r3 = null;
        T r6 = null;
        T r8 = null;
        PointF r13 = null;
        PointF r14 = null;
        float r11 = 0.0f;
        boolean r7 = false;
        PointF r4 = null;
    L4:
        if (r17.hasNext() == false) goto L54;
        String r9 = r17.nextName();
        r9.getClass();
        byte r15 = -1;
        switch(r9.hashCode()) {
            case 101: goto L37;
            case 104: goto L33;
            case 105: goto L29;
            case 111: goto L25;
            case 115: goto L21;
            case 116: goto L17;
            case 3701: goto L13;
            case 3707: goto L9;
            default: goto L41;
        };
    L9:
        if (r9.equals(TypedValues.TransitionType.S_TO) == false) goto L41;
        r15 = 7;
        goto L41
    L13:
        if (r9.equals("ti") == false) goto L41;
        r15 = 6;
        goto L41
    L17:
        if (r9.equals("t") == false) goto L41;
        r15 = 5;
        goto L41
    L21:
        if (r9.equals(CmcdData.STREAMING_FORMAT_SS) == false) goto L41;
        r15 = 4;
        goto L41
    L25:
        if (r9.equals("o") == false) goto L41;
        r15 = 3;
        goto L41
    L29:
        if (r9.equals(CmcdData.OBJECT_TYPE_INIT_SEGMENT) == false) goto L41;
        r15 = 2;
        goto L41
    L33:
        if (r9.equals(CmcdData.STREAMING_FORMAT_HLS) == false) goto L41;
        r15 = 1;
        goto L41
    L37:
        if (r9.equals("e") == false) goto L41;
        r15 = 0;
    L41:
        switch(r15) {
            case 0: goto L53;
            case 1: goto L50;
            case 2: goto L48;
            case 3: goto L47;
            case 4: goto L46;
            case 5: goto L45;
            case 6: goto L44;
            case 7: goto L43;
            default: goto L42;
        };
    L43:
        r13 = bb.nf(r17, r18);
        goto L4
    L44:
        r14 = bb.nf(r17, r18);
        goto L4
    L45:
        r11 = (float) r17.nextDouble();
        goto L4
    L46:
        r8 = r19.nf(r17, r18);
        goto L4
    L47:
        r3 = bb.nf(r17, 1.0f);
        goto L4
    L48:
        r4 = bb.nf(r17, 1.0f);
        goto L4
    L50:
        if (r17.nextInt() == 1) goto L51;
        r7 = false;
        goto L4
    L51:
        r7 = true;
        goto L4
    L53:
        r6 = r19.nf(r17, r18);
        goto L4
    L42:
        r17.skipValue();
        goto L4
    L54:
        r17.endObject();
        if (r7 == false) goto L57;
        r6 = r8;
    L61:
        Interpolator r5 = qam;
    L62:
        com.bytedance.adsdk.nf.no.qam<T> r10 = new com.bytedance.adsdk.nf.no.qam(r16, r8, r6, r5, r11, null);
        r10.qgq = r13;
        r10.xi = r14;
        return r10;
    L57:
        if (r3 == null) goto L61;
        if (r4 == null) goto L61;
        r5 = qam(r3, r4);
        goto L62
    }

    private static Interpolator qam(PointF r6, PointF r7) {
        r6.x = com.bytedance.adsdk.nf.wc.jdl.nf(r6.x, -1.0f, 1.0f);
        r6.y = com.bytedance.adsdk.nf.wc.jdl.nf(r6.y, -100.0f, 100.0f);
        r7.x = com.bytedance.adsdk.nf.wc.jdl.nf(r7.x, -1.0f, 1.0f);
        float r3 = com.bytedance.adsdk.nf.wc.jdl.nf(r7.y, -100.0f, 100.0f);
        r7.y = r3;
        int r4 = com.bytedance.adsdk.nf.wc.wc.qam(r6.x, r6.y, r7.x, r3);
        Interpolator r5 = null;
        if (com.bytedance.adsdk.nf.jdl.qam() == false) goto L5;
        WeakReference<Interpolator> r8 = null;
    L6:
        if (r8 == null) goto L8;
        r5 = r8.get();
    L8:
        if (r8 == null) goto L26;
        if (r5 == null) goto L26;
        return r5;
    L26:
        Interpolator r9 = com.bytedance.adsdk.nf.xp.qam(r6.x, r6.y, r7.x, r7.y);     // Catch: IllegalArgumentException -> L14
    L20:
        if (com.bytedance.adsdk.nf.jdl.qam() == false) goto L24;
    L22:
        return r9;
    L24:
        qam(r4, new WeakReference(r9));     // Catch: ArrayIndexOutOfBoundsException -> L23
    L14:
        e = move-exception;
        if ("The Path cannot loop back on itself.".equals(e.getMessage()) == false) goto L18;
        r9 = com.bytedance.adsdk.nf.xp.qam(Math.min(r6.x, 1.0f), r6.y, Math.max(r7.x, 0.0f), r7.y);
        goto L20
    L18:
        r9 = new LinearInterpolator();
        goto L20
    L5:
        r8 = qam(r4);
        goto L6
    }

    private static <T> com.bytedance.adsdk.nf.no.qam<T> qam(JsonReader r3, float r4, yfq<T> r5) throws IOException {
        return new com.bytedance.adsdk.nf.no.qam(r5.nf(r3, r4));
    }
}
