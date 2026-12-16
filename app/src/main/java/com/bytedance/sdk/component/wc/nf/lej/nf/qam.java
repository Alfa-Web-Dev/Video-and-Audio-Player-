package com.bytedance.sdk.component.wc.nf.lej.nf;

import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bytedance.sdk.component.utils.no;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.component.wc.nf.lej.wc;
import com.bytedance.sdk.openadsdk.gow.lej;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class qam {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.wc.nf.lej.nf.qam$qam, reason: collision with other inner class name */
    public interface InterfaceC0071qam {
        void qam();

        void qam(Drawable r3);

        void qam(byte[] r3);
    }

    public qam() {
    }

    private void nf(byte[] r8, wc r9, InterfaceC0071qam r10) {
        FileOutputStream r4 = null;
        File r11 = no.qam(r9.qam(), "P_GIF_CACHE", "P_U_GIF_FILE");     // Catch: Throwable -> L20
        FileOutputStream r5 = new FileOutputStream(r11);     // Catch: Throwable -> L20
        r5.write(r8, 0, r8.length);     // Catch: Throwable -> L10
        if (Build.VERSION.SDK_INT < 28) goto L17;
        Drawable r12 = a.a(b.a(r11));     // Catch: Throwable -> L10
        if (r10 == null) goto L47;
        r10.qam(r12);     // Catch: Throwable -> L10
    L47:
        r5.close();     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6ApkACzbcI=", "a88KtA21ZMaUT/NYihC1JE/KKJYMuGzV", "V+EskSKyYMqBXt5SgjWyKUzvL5kGnnDhiUbS", Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
        return;
    L17:
        if (r10 == null) goto L47;
        r10.qam(r8);     // Catch: Throwable -> L10
    L10:
        th = th;
        r4 = r5;
    L38:
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6ApkACzbcI=", "a88KtA21ZMaUT/NYihC1JE/KKJYMuGzV", "V+EskSKyYMqBXt5SgjWyKUzvL5kGnnDhiUbS", 108);     // Catch: Throwable -> L31
        vpf.qam("PAGGifDefaultDecoder", "Gif  getSourceByFile fail : ", th);     // Catch: Throwable -> L31
        if (r4 != null) goto L43;
    L28:
        if (r10 == null) goto L49;
        r10.qam();
        return;
    L49:
        return;
    L43:
        r4.close();     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6ApkACzbcI=", "a88KtA21ZMaUT/NYihC1JE/KKJYMuGzV", "V+EskSKyYMqBXt5SgjWyKUzvL5kGnnDhiUbS", Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
    L31:
        th = move-exception;
        if (r4 != null) goto L45;
    L37:
        throw th;
    L45:
        r4.close();     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6ApkACzbcI=", "a88KtA21ZMaUT/NYihC1JE/KKJYMuGzV", "V+EskSKyYMqBXt5SgjWyKUzvL5kGnnDhiUbS", Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
    L20:
        th = th;
        goto L38
    }

    static /* synthetic */ void qam(qam r3, byte[] r4, wc r5, InterfaceC0071qam r6) {
        r3.nf(r4, r5, r6);
    }

    public void qam(byte[] r3, wc r4, InterfaceC0071qam r5) {
        if (Build.VERSION.SDK_INT > 30) goto L6;
        qam(r3, r5, r4);
        return;
    L6:
        qam(r3, r5);
    }

    public void qam(byte[] r5, InterfaceC0071qam r6) {
        ByteBuffer r3 = ByteBuffer.wrap(r5);
        if (Build.VERSION.SDK_INT >= 28) goto L16;
        if (r6 == null) goto L21;
        r6.qam(r5);
        return;
    L21:
        return;
    L16:
        Drawable r7 = a.a(com.bumptech.glide.load.resource.bitmap.b.a(r3));     // Catch: Throwable -> L9
        if (r6 == null) goto L18;
        r6.qam(r7);     // Catch: Throwable -> L9
        return;
    L18:
        return;
    L9:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6ApkACzbcI=", "a88KtA21ZMaUT/NYihC1JE/KKJYMuGzV", "V+EskSKyYMqBXt5SgjWyKUzvL5kG", 47);
        vpf.lej("PAGGifDefaultDecoder", th.getMessage());
        if (r6 == null) goto L19;
        r6.qam();
        return;
    }

    private void qam(final byte[] r4, final InterfaceC0071qam r5, final wc r6) {
        r6.qgq().submit(new AnonymousClass1(this, r4, r6, r5));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6ApkACzbcI=", "a88KtA21ZMaUT/NYihC1JE/KKJYMuGzV", "V+EskSKyYMqBXt5SgjWyKUzvL5kGmmbVoXr+Dtw=", 70);
        vpf.lej("PAGGifDefaultDecoder", th.getMessage());
        if (r5 == null) goto L11;
        r5.qam();
        return;
    }
}
