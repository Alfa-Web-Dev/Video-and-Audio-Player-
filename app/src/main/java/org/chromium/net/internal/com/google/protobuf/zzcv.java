package org.chromium.net.internal.com.google.protobuf;

import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: loaded from: classes7.dex */
final class zzcv {
    static /* synthetic */ void a(byte r3, byte r4, char[] r5, int r6) {
        if (r3 < (-62)) goto L9;
        if (e(r4) == true) goto L9;
        r5[r6] = (char) (((r3 & 31) << 6) | (r4 & 63));
        return;
    L9:
        throw new zzbe("Protocol message had invalid UTF-8.");
    }

    static /* synthetic */ void b(byte r3, byte r4, byte r5, char[] r6, int r7) {
        if (e(r4) == true) goto L17;
        if (r3 != (-32)) goto L9;
        if (r4 < (-96)) goto L17;
        r3 = -32;
    L9:
        if (r3 != (-19)) goto L13;
        if (r4 >= (-96)) goto L17;
        r3 = -19;
    L13:
        if (e(r5) == true) goto L17;
        r6[r7] = (char) ((((r3 & 15) << 12) | ((r4 & 63) << 6)) | (r5 & 63));
        return;
    L17:
        throw new zzbe("Protocol message had invalid UTF-8.");
    }

    static /* synthetic */ void c(byte r3, byte r4, byte r5, byte r6, char[] r7, int r8) {
        if (e(r4) == true) goto L13;
        if ((((r3 << 28) + (r4 + 112)) >> 30) != 0) goto L13;
        if (e(r5) == true) goto L13;
        if (e(r6) == true) goto L13;
        int r9 = (((r3 & 7) << 18) | ((r4 & 63) << 12)) | ((r5 & 63) << 6);
        int r10 = r9 | (r6 & 63);
        r7[r8] = (char) ((r10 >>> 10) + 55232);
        r7[r8 + 1] = (char) ((r10 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
        return;
    L13:
        throw new zzbe("Protocol message had invalid UTF-8.");
    }

    static /* synthetic */ boolean d(byte r3) {
        if (r3 < 0) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean e(byte r3) {
        if (r3 <= (-65)) goto L6;
        return true;
    L6:
        return false;
    }
}
