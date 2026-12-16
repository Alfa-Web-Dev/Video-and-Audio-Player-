package com.facebook.ads.redexgen.X;

import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ViewOnAttachStateChangeListenerC0946Gw extends C2i implements View.OnAttachStateChangeListener {
    public static byte[] A02;
    public final View A00;
    public final C0951Hb A01;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A02 = new byte[]{8, 55, 59, 41, 46, 49, 55, 48, 42, 126, 8, 55, 59, 41, 126, 50, 55, 56, 59, 61, 39, 61, 50, 59, 126, 61, 44, 63, 45, 54, 55, 48, 57, 126, 45, 42, 63, 44, 42, 13, 61, 63, 48, 126, 126, 113, 78, 66, 80, 87, 72, 78, 73, 83, 7, 113, 78, 66, 80, 7, 75, 78, 65, 66, 68, 94, 68, 75, 66, 7, 68, 85, 70, 84, 79, 78, 73, 64, 7, 84, 83, 70, 85, 83, 116, 68, 70, 73, 105, 72, 80, 7, 7, 113, 78, 66, 80, 87, 72, 78, 73, 83, 7, 113, 78, 66, 80, 7, 75, 78, 65, 66, 68, 94, 68, 75, 66, 7, 68, 85, 70, 84, 79, 78, 73, 64, 7, 84, 83, 72, 87, 116, 68, 70, 73, 7, 7, 80, 70, 64, 76, 77, 71, 124, 64, 75, 66, 77, 77, 70, 79};
    }

    public ViewOnAttachStateChangeListenerC0946Gw(View r7, C0951Hb r8) {
        this.A00 = r7;
        this.A01 = r8;
        this.A00.addOnAttachStateChangeListener(this);
        if (A07() == false) goto L10;
        A03();     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        this.A01.A08().ABz(A01(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 14, 82), 3600, new C2129lg(A01(0, 45, 47) + th.getMessage()));
        return;
    }

    public final void A06() {
        A03();     // Catch: Throwable -> L3
        return;
    L3:
        th = move-exception;
        this.A01.A08().ABz(A01(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 14, 82), 3600, new C2129lg(A01(45, 48, 86) + th.getMessage()));
    }

    public final boolean A07() {
        return AbstractC1882hb.A0H(this.A00);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r7) {
        A03();     // Catch: Throwable -> L3
        return;
    L3:
        th = move-exception;
        this.A01.A08().ABz(A01(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 14, 82), 3600, new C2129lg(A01(0, 45, 47) + th.getMessage()));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r7) {
        A04();     // Catch: Throwable -> L3
        return;
    L3:
        th = move-exception;
        this.A01.A08().ABz(A01(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 14, 82), 3600, new C2129lg(A01(93, 44, 86) + th.getMessage()));
    }
}
