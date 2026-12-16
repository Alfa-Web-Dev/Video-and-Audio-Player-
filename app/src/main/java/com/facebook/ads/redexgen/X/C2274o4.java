package com.facebook.ads.redexgen.X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.o4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2274o4 extends ViewOutlineProvider {
    public static byte[] A01;
    public final /* synthetic */ float A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 59);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{9, 15, 14, 6, 3, 8, -1, -53, -66, -70, -52};
    }

    public C2274o4(float r3) {
        this.A00 = r3;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View r8, Outline r9) {
        C1g.A09(r8, A00(7, 4, 26));
        C1g.A09(r9, A00(0, 7, 95));
        r9.setRoundRect(0, -((int) this.A00), r8.getWidth(), r8.getHeight(), this.A00);
    }
}
