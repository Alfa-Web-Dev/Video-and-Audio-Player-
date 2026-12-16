package com.facebook.ads.redexgen.X;

import android.media.AudioManager;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5M, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C5M extends BD {
    public static byte[] A01;
    public final /* synthetic */ C5L A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_CONNECTION_TIMED_OUT);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-7, 13, -4, 1, 7};
    }

    public C5M(C5L r3) {
        this.A00 = r3;
    }

    private final void A02(BE r5) {
        if (C5L.A03(this.A00) != null) goto L5;
    L6:
        C5L.A04(this.A00, new WeakReference(new Cdo(this)));
    L7:
        ((AudioManager) this.A00.getContext().getApplicationContext().getSystemService(A00(0, 5, 34))).requestAudioFocus((AudioManager.OnAudioFocusChangeListener) C5L.A03(this.A00).get(), 3, 1);
        return;
    L5:
        if (C5L.A03(this.A00).get() != null) goto L7;
        goto L6
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2174mQ
    public final /* bridge */ /* synthetic */ void A03(C2172mO r3) {
        A02((BE) r3);
    }
}
