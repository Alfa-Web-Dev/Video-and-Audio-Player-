package com.bytedance.adsdk.nf.sh;

import android.content.Context;
import android.util.Pair;
import com.bytedance.adsdk.nf.oe;
import com.loopj.android.http.RequestParams;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes2.dex */
public class qgq {
    private final wc nf;
    private final no qam;

    public qgq(no r3, wc r4) {
        this.qam = r3;
        this.nf = r4;
    }

    private oe<com.bytedance.adsdk.nf.no> lej(Context r9, String r10, String r11) {
        Closeable r3 = null;
        sh r4 = this.nf.qam(r10);     // Catch: Throwable -> L8 Exception -> L10
        if (r4.qam() == false) goto L12;
        oe<com.bytedance.adsdk.nf.no> r12 = qam(r9, r10, r4.nf(), r4.lej(), r11);     // Catch: Throwable -> L8 Exception -> L10
        r12.qam();     // Catch: Throwable -> L8 Exception -> L10
        r4.close();     // Catch: IOException -> L22
    L7:
        return r12;
    L12:
        oe<com.bytedance.adsdk.nf.no> r13 = new oe(new IllegalArgumentException(r4.sh()));     // Catch: Throwable -> L8 Exception -> L10
        r4.close();     // Catch: IOException -> L23
    L14:
        return r13;
    L8:
        th = move-exception;
        if (0 == 0) goto L35;
        r3.close();     // Catch: IOException -> L24
        throw th;
    L36:
        throw th;
    L35:
        throw th;
    L10:
        e = move-exception;
        oe<com.bytedance.adsdk.nf.no> r14 = new oe(e);     // Catch: Throwable -> L8
        if (0 != 0) goto L27;
    L18:
        return r14;
    L27:
        r3.close();     // Catch: IOException -> L25
        goto L18
    }

    private com.bytedance.adsdk.nf.no nf(Context r4, String r5, String r6) {
        if (r6 == null) goto L18;
        no r3 = this.qam;
        if (r3 == null) goto L18;
        Pair<lej, InputStream> r7 = r3.qam(r5);
        if (r7 != null) goto L10;
        return null;
    L10:
        lej r8 = (lej) r7.first;
        InputStream r9 = (InputStream) r7.second;
        if (r8 != lej.nf) goto L13;
        oe<com.bytedance.adsdk.nf.no> r10 = com.bytedance.adsdk.nf.qgq.qam(r4, new ZipInputStream(r9), r6);
    L15:
        if (r10.qam() == null) goto L18;
        return r10.qam();
    L13:
        r10 = com.bytedance.adsdk.nf.qgq.nf(r9, r6);
    L18:
        return null;
    }

    public oe<com.bytedance.adsdk.nf.no> qam(Context r3, String r4, String r5) {
        com.bytedance.adsdk.nf.no r6 = nf(r3, r4, r5);
        if (r6 == null) goto L7;
        return new oe(r6);
    L7:
        return lej(r3, r4, r5);
    }

    private oe<com.bytedance.adsdk.nf.no> qam(Context r3, String r4, InputStream r5, String r6, String r7) throws IOException {
        if (r6 != null) goto L5;
        r6 = RequestParams.APPLICATION_JSON;
    L5:
        if (r6.contains("application/zip") == false) goto L7;
    L14:
        lej r8 = lej.nf;
        oe<com.bytedance.adsdk.nf.no> r9 = qam(r3, r4, r5, r7);
        lej r10 = r8;
    L15:
        if (r7 != null) goto L17;
    L21:
        return r9;
    L17:
        if (r9.qam() == null) goto L21;
        no r11 = this.qam;
        if (r11 == null) goto L21;
        r11.qam(r4, r10);
        goto L21
    L7:
        if (r6.contains("application/x-zip") == true) goto L14;
        if (r6.contains("application/x-zip-compressed") == true) goto L14;
        if (r4.split("\\?")[0].endsWith(".lottie") == true) goto L14;
        r10 = lej.qam;
        r9 = qam(r4, r5, r7);
        goto L15
    }

    private oe<com.bytedance.adsdk.nf.no> qam(Context r3, String r4, InputStream r5, String r6) throws IOException {
        if (r6 == null) goto L9;
        no r7 = this.qam;
        if (r7 == null) goto L9;
        return com.bytedance.adsdk.nf.qgq.qam(r3, new ZipInputStream(new FileInputStream(r7.qam(r4, r5, lej.nf))), r4);
    L9:
        return com.bytedance.adsdk.nf.qgq.qam(r3, new ZipInputStream(r5), null);
    }

    private oe<com.bytedance.adsdk.nf.no> qam(String r3, InputStream r4, String r5) throws IOException {
        if (r5 == null) goto L9;
        no r6 = this.qam;
        if (r6 == null) goto L9;
        return com.bytedance.adsdk.nf.qgq.nf(new FileInputStream(r6.qam(r3, r4, lej.qam).getAbsolutePath()), r3);
    L9:
        return com.bytedance.adsdk.nf.qgq.nf(r4, null);
    }
}
