package com.facebook.ads.redexgen.X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.o8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2278o8 extends ViewOutlineProvider {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ float A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A02[2].charAt(24) != 'Y') goto L6;
        A02[0] = "hpvYLrLiTEim5ctO9bUhQK5RKIaFxoDe";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] ^ r6) ^ 39);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A01 = new byte[]{89, 67, 66, 90, 95, 88, 83, 9, 22, 26, 8};
    }

    static {
        A02 = new String[]{"byXmvqVsG48CSr93T6eJGXgdWYrJdUYR", "M7wEDz2tkjeipDVmcAOapdqwmiMIp", "ZGjeWPkVy4rp6BeS0M9VsfZeY12NfYQ4", "dK1ZZEVDS8eNQJK5k8v1", "BhyL9pkFBh8PqqW4jEqlo8J2KoKoZhZ1", "FD6gaQ", "", "XgB2AjRR2uInvsGLr9HnTw4blOVZ38K2"};
        A01();
    }

    public C2278o8(float r3) {
        this.A00 = r3;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View r8, Outline r9) {
        C1g.A09(r8, A00(7, 4, 88));
        C1g.A09(r9, A00(0, 7, 17));
        r9.setRoundRect(0, 0, r8.getWidth(), r8.getHeight() + ((int) this.A00), this.A00);
    }
}
