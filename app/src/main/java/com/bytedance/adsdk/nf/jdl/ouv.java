package com.bytedance.adsdk.nf.jdl;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ouv implements yfq<com.bytedance.adsdk.nf.lej.nf.cd> {
    public static final ouv qam = null;

    static {
        qam = new ouv();
    }

    private ouv() {
    }

    @Override // com.bytedance.adsdk.nf.jdl.yfq
    public /* synthetic */ com.bytedance.adsdk.nf.lej.nf.cd nf(JsonReader r3, float r4) throws IOException {
        return qam(r3, r4);
    }

    public com.bytedance.adsdk.nf.lej.nf.cd qam(JsonReader r13, float r14) throws IOException {
        if (r13.peek() != JsonToken.BEGIN_ARRAY) goto L5;
        r13.beginArray();
    L5:
        r13.beginObject();
        List<PointF> r3 = null;
        List<PointF> r4 = null;
        List<PointF> r5 = null;
        boolean r6 = false;
    L6:
        byte r7 = 1;
        if (r13.hasNext() == false) goto L32;
        String r8 = r13.nextName();
        r8.getClass();
        switch(r8.hashCode()) {
            case 99: goto L23;
            case 105: goto L20;
            case 111: goto L16;
            case 118: goto L12;
            default: goto L10;
        };
    L10:
        r7 = -1;
    L26:
        switch(r7) {
            case 0: goto L31;
            case 1: goto L30;
            case 2: goto L29;
            case 3: goto L28;
            default: goto L27;
        };
    L28:
        r3 = bb.qam(r13, r14);
        goto L6
    L29:
        r5 = bb.qam(r13, r14);
        goto L6
    L30:
        r4 = bb.qam(r13, r14);
        goto L6
    L31:
        r6 = r13.nextBoolean();
        goto L6
    L27:
        r13.skipValue();
        goto L6
    L12:
        if (r8.equals("v") == false) goto L64;
        r7 = 3;
        goto L26
    L64:
        r7 = -1;
        goto L26
    L16:
        if (r8.equals("o") == false) goto L65;
        r7 = 2;
        goto L26
    L65:
        r7 = -1;
        goto L26
    L20:
        if (r8.equals(CmcdData.OBJECT_TYPE_INIT_SEGMENT) == true) goto L26;
        r7 = -1;
        goto L26
    L23:
        if (r8.equals("c") == false) goto L67;
        r7 = 0;
        goto L26
    L67:
        r7 = -1;
        goto L26
    L32:
        r13.endObject();
        if (r13.peek() != JsonToken.END_ARRAY) goto L35;
        r13.endArray();
    L35:
        if (r3 == null) goto L50;
        if (r4 == null) goto L50;
        if (r5 == null) goto L50;
        if (r3.isEmpty() == true) goto L41;
        int r15 = r3.size();
        PointF r16 = r3.get(0);
        ArrayList r9 = new ArrayList(r15);
        int r10 = 1;
    L43:
        if (r10 >= r15) goto L45;
        PointF r11 = r3.get(r10);
        int r12 = r10 - 1;
        r9.add(new com.bytedance.adsdk.nf.lej.qam(com.bytedance.adsdk.nf.wc.jdl.qam(r3.get(r12), r5.get(r12)), com.bytedance.adsdk.nf.wc.jdl.qam(r11, r4.get(r10)), r11));
        r10 = r10 + 1;
        goto L43
    L45:
        if (r6 == false) goto L48;
        PointF r17 = r3.get(0);
        int r18 = r15 - 1;
        r9.add(new com.bytedance.adsdk.nf.lej.qam(com.bytedance.adsdk.nf.wc.jdl.qam(r3.get(r18), r5.get(r18)), com.bytedance.adsdk.nf.wc.jdl.qam(r17, r4.get(0)), r17));
    L48:
        return new com.bytedance.adsdk.nf.lej.nf.cd(r16, r6, r9);
    L41:
        return new com.bytedance.adsdk.nf.lej.nf.cd(new PointF(), false, Collections.EMPTY_LIST);
    L50:
        throw new IllegalArgumentException("Shape data was missing information.");
    }
}
