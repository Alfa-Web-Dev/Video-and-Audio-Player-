package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class HH implements InterfaceC2113lQ {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 62);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{0, 5, 16, 5, 27, 20, 22, 11, 7, 1, 23, 23, 13, 10, 3, 27, 11, 20, 16, 13, 11, 10, 23, 27, 7, 11, 17, 10, 16, 22, 29, 27, 15, 1, 29, 39, 34, 55, 34, 60, 51, 49, 44, 32, 38, 48, 48, 42, 45, 36, 60, 44, 51, 55, 42, 44, 45, 48, 60, 40, 38, 58, 36, 33, 52, 33, 63, 48, 50, 47, 35, 37, 51, 51, 41, 46, 39, 63, 47, 48, 52, 41, 47, 46, 51, 63, 51, 52, 33, 52, 37, 63, 43, 37, 57};
    }

    public HH() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2113lQ
    public final void ADM(InterfaceC2112lP r8) {
        if (AdInternalSettings.sDataProcessingOptionsUpdate.getAndSet(false) == true) goto L5;
        return;
    L5:
        MultithreadedBundleWrapper r6 = AdInternalSettings.sSettingsBundle;
        monitor-enter(r6);
        String[] r5 = AdInternalSettings.sSettingsBundle.getStringArray(A00(35, 27, 93));     // Catch: Throwable -> L11
        Integer r4 = AdInternalSettings.sSettingsBundle.getInteger(A00(0, 35, 122));     // Catch: Throwable -> L11
        Integer r3 = AdInternalSettings.sSettingsBundle.getInteger(A00(62, 33, 94));     // Catch: Throwable -> L11
        monitor-exit(r6);     // Catch: Throwable -> L11
        r8.AH2(r5, r4, r3);
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
