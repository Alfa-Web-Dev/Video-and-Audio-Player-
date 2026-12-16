package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1188Qw implements InterfaceC1018Jt {
    public static String[] A04;
    public static final InterfaceC1017Js<C1188Qw> A05 = null;
    public static final String A06 = null;
    public static final String A07 = null;
    public static final String A08 = null;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int[] A03;

    static {
        A04 = new String[]{"hGryzRRtnWWmlLI7xcYJx37xIrBucBeY", "no5wTIJGKzUywc2piihl3rAURL0pBOvb", "PVp2", "9qCi", "", "", "pZX1blWMjT5YBrawJvNIbAhoZ2EHHpZj", "vkgfNScxByl4gT2oBBi0wVUCY7ZCQpzR"};
        A06 = N1.A0h(0);
        A07 = N1.A0h(1);
        A08 = N1.A0h(2);
        A05 = new C1189Qx();
    }

    public C1188Qw(int r3, int[] r4, int r5) {
        this.A00 = r3;
        this.A03 = Arrays.copyOf(r4, r4.length);
        this.A01 = r4.length;
        this.A02 = r5;
        Arrays.sort(this.A03);
    }

    public static /* synthetic */ C1188Qw A00(Bundle r4) {
        int r3 = r4.getInt(A06, -1);
        int[] tracks = r4.getIntArray(A07);
        int trackType = r4.getInt(A08, -1);
        if (r3 < 0) goto L8;
        if (trackType < 0) goto L8;
        boolean r5 = true;
    L6:
        AbstractC1062Ln.A07(r5);
        AbstractC1062Ln.A01(tracks);
        return new C1188Qw(r3, tracks, trackType);
    L8:
        r5 = false;
        goto L6
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 == null) goto L13;
        Class<?> r3 = getClass();
        String[] r4 = A04;
        String r5 = r4[4];
        String r6 = r4[5];
        if (r5.length() != r6.length()) goto L10;
        A04[6] = "4p3ewgf2ZVaidpf0iQU4M8hHbY2z6Qyg";
        if (r3 != r7.getClass()) goto L13;
        C1188Qw r8 = (C1188Qw) r7;
        if (this.A00 == r8.A00) goto L17;
    L21:
        return false;
    L17:
        if (Arrays.equals(this.A03, r8.A03) == false) goto L21;
        if (this.A02 != r8.A02) goto L21;
        return true;
    L10:
        throw new RuntimeException();
    L13:
        return false;
    }

    public final int hashCode() {
        int r3 = ((this.A00 * 31) + Arrays.hashCode(this.A03)) * 31;
        int hash = this.A02;
        return r3 + hash;
    }
}
