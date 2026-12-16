package com.facebook.ads.redexgen.X;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class R1 {
    public static String[] A00;

    static {
        A00 = new String[]{"32tZsDNP7qtmUvptzHSwlXs", "rFWNIwCjo2C9c8Lz4hkUOVf", "XwfZ8", "wOisT0orcsF1ja2ooj9s8AFNpZJHNuHn", "RxDcPhta", "4teDNLI5JEyPGRhXjsBTMll5Mx6ub", "zfeJ1Qc6", "4lE590wyzlvTsxU0gAxK1O922GxdPx0C"};
    }

    public static void A00(AudioTrack r3, R3 r4) {
        if (r4 != null) goto L8;
        AudioDeviceInfo r5 = null;
    L4:
        r3.setPreferredDevice(r5);
        String[] r6 = A00;
        String r7 = r6[6];
        String r8 = r6[4];
        if (r7.length() != r8.length()) goto L7;
        String[] r9 = A00;
        r9[0] = "Zc5YWMWYUX0JycDLlBe7pbB";
        r9[1] = "7TgPKnzSUOwpq5sJYnvLvHG";
        return;
    L7:
        throw new RuntimeException();
    L8:
        r5 = r4.A00;
        goto L4
    }
}
