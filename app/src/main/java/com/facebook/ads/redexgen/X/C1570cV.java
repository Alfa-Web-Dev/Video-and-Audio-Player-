package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1570cV {
    public static byte[] A04;
    public static String[] A05;
    public final int A00;
    public final String A01;
    public final String A02;
    public final Set<String> A03;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 75);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A04 = new byte[]{24, 32, 82};
    }

    static {
        A05 = new String[]{"D0dXtGgXin3", "7nQrgzdjO7jRLraTW4nAKvh5tDBgYzp9", "wMq9ienP3lQK3ib7GY055MRfhMIp", "AMKJcKF431ywkvfCV25hNPgsdrXf", "osfNEYan4urd04zvWqfTTwvnDCxQsQKo", "8V8cp6PNtgCcEzTXHdpyymBlz2EEko", "0E7XsTVK4j29vCXDlAMOm9lQTPIH9hF2", "wy4yvRjj1Bly7wJuTgmemASOqG7Hv9n2"};
        A03();
    }

    public C1570cV(String r3, int r4, String r5, Set<String> classes) {
        this.A00 = r4;
        this.A01 = r3;
        this.A02 = r5;
        this.A03 = classes;
    }

    public static C1570cV A00() {
        Set r3 = Collections.emptySet();
        String r4 = A02(0, 0, 65);
        return new C1570cV(r4, 0, r4, r3);
    }

    public static C1570cV A01(String r8, int r9) {
        String r5 = r8.trim();
        AbstractC1062Ln.A07(!r5.isEmpty());
        int r3 = r5.indexOf(A02(0, 1, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE));
        if (r3 == (-1)) goto L5;
        String r4 = r5.substring(r3).trim();
        r5 = r5.substring(0, r3);
    L10:
        String[] r7 = N1.A1O(r5, A02(1, 2, 55));
        String r6 = r7[0];
        HashSet r10 = new HashSet();
        int r11 = 1;
    L11:
        int r12 = r7.length;
        String voice = A05[7];
        if (voice.charAt(18) == 'm') goto L15;
        if (r11 < r12) goto L14;
    L19:
        return new C1570cV(r6, r9, r4, r10);
    L14:
        r10.add(r7[r11]);
        r11 = r11 + 1;
        goto L11
    L15:
        A05[7] = "tu5TMGrF0b3bhXScxCmUyOgKmgN3la4S";
        if (r11 >= r12) goto L19;
    L5:
        if (A05[7].charAt(18) != 'm') goto L7;
        A05[1] = "OR07a21iGQGLSx93lkkPVi2GouDNNGDQ";
        r4 = A02(0, 0, 65);
        goto L10
    L7:
        throw new RuntimeException();
    }
}
