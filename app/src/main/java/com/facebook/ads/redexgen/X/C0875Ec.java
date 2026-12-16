package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0875Ec implements InterfaceC2619th {
    public static String[] A01;
    public final WeakReference<C06896h> A00;

    static {
        A01 = new String[]{"rUOW", "aWRz9w57BbjdFqiLlVKULgjEpPmZvoH8", "O5R7kQjl9dlEbTmOxFM", "RTTXt1XGjQ7lc0JJN4k", "YWk5sDvdVq4OrfH6uqkpvIufIX02K612", "riiCfbbpSiQJxVLfaMk0fOBGnO7a3bhl", "ebL4stdzD1kZZbdyPmGvoJkp8ONqczPZ", "XaKiFBuErPwArMTrVIzzCBiiyB1SWdBx"};
    }

    public C0875Ec(C06896h r3) {
        this.A00 = new WeakReference(r3);
    }

    public /* synthetic */ C0875Ec(C06896h r3, C06946m r4) {
        this(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2619th
    public final void AFA(C2618tg r6) {
        C06896h r4 = this.A00.get();
        if (r4 == null) goto L14;
        Bitmap r3 = r6.A00();
        String[] r5 = A01;
        String r7 = r5[4];
        String r8 = r5[7];
        if (r7.charAt(12) != r8.charAt(12)) goto L7;
        A01[0] = "M8qO";
        if (r3 == null) goto L13;
        boolean r9 = true;
    L11:
        C06896h.A09(r4, r9);
        C06896h.A07(r4);
        return;
    L13:
        r9 = false;
        goto L11
    L7:
        throw new RuntimeException();
    }
}
