package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Messenger;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ms, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2202ms {
    public static byte[] A06;

    @Nullable
    public Messenger A00;
    public boolean A01;
    public final ServiceConnection A02;
    public final C0952Hc A03;
    public final String A04;
    public final String A05;

    static {
        A06();
    }

    public static String A05(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 98);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A06 = new byte[]{-35, -50, -33, -50, -38, -20, -50, -37, -20, -30, -30, -42, -47, -18, -33, -16, -33, -21, -3, -18, -16, -19, -14, -19, -31, -19, -22, -3, -12, -29, -16, -15, -25, -19, -20, 6, -9, 8, -9, 3, 21, 8, -5, 7, 11, -5, 9, 10, 21, -1, -6, -67, -50, -48, -40, -50, -44, -46, -100, -48, -36, -38, -35, -36, -37, -46, -37, -31, -115, -37, -36, -31, -115, -45, -36, -30, -37, -47, -115, -36, -33, -115, -38, -42, -32, -32, -42, -37, -44, -115, -35, -46, -33, -38, -42, -32, -32, -42, -36, -37, -32, -12, 22, 19, 7, 9, 23, 23, 13, 18, 11, -60, 22, 9, 21, 25, 9, 23, 24, -33, -21, -23, -86, -30, -35, -33, -31, -34, -21, -21, -25, -86, -35, -15, -32, -27, -31, -22, -33, -31, -22, -31, -16, -13, -21, -18, -25, -86, -67, -15, -32, -27, -31, -22, -33, -31, -54, -31, -16, -13, -21, -18, -25, -49, -31, -18, -14, -27, -33, -31, 66, 78, 76, 13, 69, 64, 66, 68, 65, 78, 78, 74, 13, 74, 64, 83, 64, 77, 64, 21, 28, 15, 11, 34, 13, 24, 21, 16, 13, 32, 21, 27, 26};
    }

    public C2202ms(C0952Hc r3, String r4, String r5) {
        this.A01 = false;
        this.A02 = new ServiceConnectionC2201mr(this);
        this.A03 = r3;
        this.A05 = r4;
        this.A04 = r5;
    }

    private Bundle A00() {
        Bundle r3 = new Bundle();
        r3.putInt(A05(13, 22, 60), 1);
        r3.putString(A05(0, 13, 43), this.A04);
        r3.putString(A05(35, 16, 84), this.A05);
        return r3;
    }

    public static /* synthetic */ Bundle A01(C2202ms r3) {
        return r3.A00();
    }

    public static /* synthetic */ Messenger A02(C2202ms r3) {
        return r3.A00;
    }

    public static /* synthetic */ Messenger A03(C2202ms r3, Messenger r4) {
        r3.A00 = r4;
        return r4;
    }

    public static /* synthetic */ C0952Hc A04(C2202ms r3) {
        return r3.A03;
    }

    private void A07(int r5, C2129lg r6) {
        this.A03.A08().ABz(A05(189, 14, 74), r5, r6);
    }

    private void A08(int r5, C2129lg r6) {
        r6.A05(1);
        this.A03.A08().AC0(A05(189, 14, 74), r5, r6);
    }

    public static /* synthetic */ void A09(C2202ms r3, int r4, C2129lg r5) {
        r3.A08(r4, r5);
    }

    public static /* synthetic */ void A0A(C2202ms r3, int r4, C2129lg r5) {
        r3.A07(r4, r5);
    }

    public static /* synthetic */ boolean A0B(C2202ms r3, boolean r4) {
        r3.A01 = r4;
        return r4;
    }

    public final void A0C() {
        A08(AbstractC2128lf.A1t, new C2129lg(A05(101, 18, 66), this.A05));
        Intent r4 = new Intent();
        r4.setClassName(A05(170, 19, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE), A05(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 51, 26));
    L6:
        e = move-exception;
        A07(AbstractC2128lf.A1o, new C2129lg(e));
        return;
    L4:
        if (this.A03.bindService(r4, this.A02, 1) == true) goto L11;
        A08(AbstractC2128lf.A1p, new C2129lg(A05(51, 50, 11)));     // Catch: Exception -> L6
        this.A03.unbindService(this.A02);     // Catch: Exception -> L6
        return;
    }
}
