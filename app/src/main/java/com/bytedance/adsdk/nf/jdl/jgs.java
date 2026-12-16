package com.bytedance.adsdk.nf.jdl;

import android.util.JsonReader;
import android.util.JsonToken;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class jgs {
    static <T> List<com.bytedance.adsdk.nf.no.qam<T>> qam(JsonReader r9, com.bytedance.adsdk.nf.no r10, float r11, yfq<T> r12, boolean r13) throws IOException {
        ArrayList r3 = new ArrayList();
        if (r9.peek() != JsonToken.STRING) goto L6;
        r10.qam("Lottie doesn't support expressions.");
        return r3;
    L6:
        r9.beginObject();
    L8:
        if (r9.hasNext() == false) goto L23;
        String r4 = r9.nextName();
        r4.getClass();
        if (r4.equals(CampaignEx.JSON_KEY_AD_K) == false) goto L11;
        if (r9.peek() == JsonToken.BEGIN_ARRAY) goto L14;
        JsonReader r5 = r9;
        r3.add(vpf.qam(r5, r10, r11, r12, false, r13));
        r9 = r5;
        goto L8
    L14:
        r9.beginArray();
        if (r9.peek() != JsonToken.NUMBER) goto L17;
        JsonReader r6 = r9;
        com.bytedance.adsdk.nf.no r7 = r10;
        float r8 = r11;
        yfq<T> r14 = r12;
        boolean r15 = r13;
        com.bytedance.adsdk.nf.no.qam r16 = vpf.qam(r6, r7, r8, r14, false, r15);
        JsonReader r17 = r6;
        com.bytedance.adsdk.nf.no r18 = r7;
        float r19 = r8;
        yfq<T> r20 = r14;
        boolean r21 = r15;
        r3.add(r16);
    L21:
        r17.endArray();
        r9 = r17;
        r10 = r18;
        r11 = r19;
        r12 = r20;
        r13 = r21;
        goto L8
    L17:
        r17 = r9;
        r18 = r10;
        r19 = r11;
        r20 = r12;
        r21 = r13;
    L19:
        if (r17.hasNext() == false) goto L21;
        r3.add(vpf.qam(r17, r18, r19, r20, true, r21));
        goto L19
    L11:
        r9.skipValue();
        goto L8
    L23:
        r9.endObject();
        qam(r3);
        return r3;
    }

    public static <T> void qam(List<? extends com.bytedance.adsdk.nf.no.qam<T>> r5) {
        int r3 = r5.size();
        int r4 = 0;
    L3:
        int r6 = r3 - 1;
        if (r4 >= r6) goto L12;
        com.bytedance.adsdk.nf.no.qam<T> r7 = r5.get(r4);
        r4 = r4 + 1;
        com.bytedance.adsdk.nf.no.qam<T> r8 = r5.get(r4);
        r7.no = Float.valueOf(r8.wc);
        if (r7.nf != null) goto L3;
        T r9 = r8.qam;
        if (r9 == null) goto L3;
        r7.nf = r9;
        if ((r7 instanceof com.bytedance.adsdk.nf.qam.nf.xi) == false) goto L3;
        ((com.bytedance.adsdk.nf.qam.nf.xi) r7).qam();
        goto L3
    L12:
        com.bytedance.adsdk.nf.no.qam<T> r10 = r5.get(r6);
        if (r10.qam == null) goto L17;
        if (r10.nf == null) goto L17;
        return;
    L17:
        if (r5.size() <= 1) goto L30;
        r5.remove(r10);
        return;
    }
}
