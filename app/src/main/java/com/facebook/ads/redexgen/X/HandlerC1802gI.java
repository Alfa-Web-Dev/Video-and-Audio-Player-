package com.facebook.ads.redexgen.X;

import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class HandlerC1802gI extends Handler {
    public static byte[] A0D;
    public static String[] A0E;
    public int A00;
    public int A01;
    public Messenger A02;
    public InterfaceC2398q8 A03;
    public boolean A04;
    public boolean A05;
    public final ServiceConnection A06;
    public final Handler A07;
    public final Messenger A08;
    public final InterfaceC1642df A09;
    public final C0951Hb A0A;
    public final AbstractRunnableC2321oq A0B;
    public final AbstractRunnableC2321oq A0C;

    public static String A0A(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0D, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 17);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0B() {
        A0D = new byte[]{-121, -102, -104, -102, -98, -85, -102, -103, 85, -99, -106, -93, -103, -88, -99, -106, -96, -102, 85, -101, -106, -98, -95, -102, -103, 97, 85, -104, -92, -103, -102, 111, 85, -46, -45, -47, -34, -49, -64, -62, -54, -64, -58, -60, -34, -64, -53, -47, -60, -64, -61, -40, -34, -60, -41, -56, -46, -45, -46, -34, -54, -60, -40, -116, -115, -117, -104, -119, 122, 124, -124, 122, -128, 126, -104, -126, -121, -116, -115, 122, -123, -123, 126, 125, -104, -124, 126, -110, -30, -29, -31, -18, -33, -48, -46, -38, -48, -42, -44, -18, -38, -44, -24};
        if (A0E[7].length() != 32) goto L5;
        A0E[2] = "iPGKfbxDLhp";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A0E = new String[]{"7XGwSkVk3T00tnH9cVPKelrEGcawiCjw", "CQOuonMXQSYezZedNwAjlRkGSLi3aOjj", "mesEj11OvP9", "VZOpRMX1bgsh5uSD6zrhQF9CMqqU", "qOEuTvvHdf1ojQl77Cm2nWjluxHjpHjj", "MJ8oyn1cMPaioU5SW8VDhXvuoMQhG6hY", "cRCjMWliQ8bJ7V8UELoizUhtI", "6BrNpk2twP0gV2txjXjpJVsF16rKzLtO"};
        A0B();
    }

    public HandlerC1802gI(C0951Hb r3) {
        super(Looper.getMainLooper());
        this.A07 = new Handler(Looper.getMainLooper());
        this.A0B = new C1001Ja(this);
        this.A06 = new ServiceConnectionC1801gH(this);
        this.A0A = r3;
        this.A08 = new Messenger(this);
        InterfaceC1646dj funnelModule = r3.A00(r3);
        if (funnelModule == null) goto L7;
        this.A09 = funnelModule.ADC();
    L5:
        this.A0C = new JZ(this);
        return;
    L7:
        this.A09 = new C1082Mi();
        goto L5
    }

    public static /* synthetic */ int A00(HandlerC1802gI r3) {
        return r3.A00;
    }

    public static /* synthetic */ int A01(HandlerC1802gI r3) {
        int r4 = r3.A00;
        r3.A00 = r4 + 1;
        return r4;
    }

    public static /* synthetic */ int A02(HandlerC1802gI r3, int r4) {
        r3.A01 = r4;
        return r4;
    }

    public static /* synthetic */ Handler A03(HandlerC1802gI r3) {
        return r3.A07;
    }

    public static /* synthetic */ Messenger A04(HandlerC1802gI r3) {
        return r3.A02;
    }

    public static /* synthetic */ Messenger A05(HandlerC1802gI r3, Messenger r4) {
        r3.A02 = r4;
        return r4;
    }

    public static /* synthetic */ InterfaceC1642df A06(HandlerC1802gI r3) {
        return r3.A09;
    }

    public static /* synthetic */ C0951Hb A07(HandlerC1802gI r3) {
        return r3.A0A;
    }

    public static /* synthetic */ AbstractRunnableC2321oq A08(HandlerC1802gI r3) {
        return r3.A0C;
    }

    public static /* synthetic */ AbstractRunnableC2321oq A09(HandlerC1802gI r3) {
        return r3.A0B;
    }

    private void A0C(Messenger r3) {
        Message r4 = Message.obtain(null, 1);
        r4.replyTo = this.A08;
        r4.setData(AbstractC1811gR.A00(this.A0A));
        r3.send(r4);     // Catch: RemoteException -> L5
        return;
    }

    public static /* synthetic */ void A0D(HandlerC1802gI r3, Messenger r4) {
        r3.A0C(r4);
    }

    public static /* synthetic */ void A0E(HandlerC1802gI r3, boolean r4) {
        r3.A0F(r4);
    }

    private void A0F(boolean r6) {
        this.A04 = r6;
        C1798gE r4 = C1800gG.A01(this.A0A, r6, this.A06);
        this.A09.AJc(r4.A00, r4.A01, this.A00);
        if (r4.A00 != 0) goto L16;
        boolean r3 = true;
    L5:
        this.A05 = r3;
        if (this.A05 == false) goto L11;
        this.A09.AJZ(this.A00);
        if (this.A02 != null) goto L19;
        this.A07.removeCallbacks(this.A0C);
        this.A07.postDelayed(this.A0C, AbstractC2208my.A01(this.A0A));
        return;
    L19:
        return;
    L11:
        this.A09.AJb(this.A00);
        boolean r5 = AbstractC2208my.A0B(this.A0A);
        String[] r7 = A0E;
        if (r7[3].length() == r7[6].length()) goto L18;
        String[] r8 = A0E;
        r8[0] = "FxD7YzO4CyP1D0jV5Ld9721uIeTHQPLi";
        r8[4] = "onRm7tgfjCImirzUHi1hG1EU2Jl8lJWl";
        if (A0I(r5) == true) goto L20;
        AbstractC2155m7.A05(this.A0A);
        return;
    L20:
        return;
    L18:
        throw new RuntimeException();
    L16:
        r3 = false;
        goto L5
    }

    public static /* synthetic */ boolean A0G(HandlerC1802gI r3) {
        return r3.A04;
    }

    public static /* synthetic */ boolean A0H(HandlerC1802gI r3, boolean r4) {
        return r3.A0I(r4);
    }

    private boolean A0I(boolean r6) {
        if (r6 == true) goto L4;
        return false;
    L4:
        if (this.A02 == null) goto L6;
        return false;
    L6:
        if (this.A01 >= AbstractC2208my.A02(this.A0A)) goto L12;
        this.A01++;
        this.A07.postDelayed(this.A0B, AbstractC2208my.A03(this.A0A));
        return true;
    L12:
        return false;
    }

    public final void A0J() {
        if (this.A05 == false) goto L6;
        this.A05 = false;
        this.A0A.unbindService(this.A06);
        this.A02 = null;
        return;
    }

    public final void A0K(String r6, InterfaceC2398q8 r7, int r8) {
        if (this.A05 == false) goto L12;
        this.A09.AJf(r8);
        this.A03 = r7;
        Message r4 = Message.obtain(null, r8);
        r4.replyTo = this.A08;
        if (r6 == null) goto L18;
        Bundle r3 = new Bundle();
        r3.putString(A0A(88, 15, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE), r6);
        r4.setData(r3);
    L18:
    L10:
        e = move-exception;
        this.A09.AJg(e.toString());
        return;
    L8:
        if (this.A02 == null) goto L20;
        this.A02.send(r4);     // Catch: RemoteException -> L10
        return;
    L20:
        return;
    L12:
        InterfaceC1642df r5 = this.A09;
        if (A0E[7].length() != 32) goto L15;
        A0E[2] = "GMBTsYwMPeX";
        r5.AJh();
        return;
    L15:
        throw new RuntimeException();
    }

    public final void A0L(boolean r3) {
        this.A07.removeCallbacks(this.A0B);
        this.A07.removeCallbacks(this.A0C);
        this.A01 = 0;
        this.A00 = 0;
        A0F(r3);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r9) {
        if (AbstractC2313oi.A02(this) == false) goto L34;
        return;
    L34:
    L31:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L7:
        if (r9.what != 2) goto L10;
        C1800gG.A04(this.A0A, r9);     // Catch: Throwable -> L31
        this.A09.AJY(this.A00);     // Catch: Throwable -> L31
        return;
    L10:
        if (r9.what != 20) goto L12;
    L15:
        this.A09.AJd(r9.what, this.A00);     // Catch: Throwable -> L31
        if (r9.what != 20) goto L18;
        AbstractC2208my.A09(this.A0A);     // Catch: Throwable -> L31
    L18:
        String r3 = A0A(0, 33, 36) + r9.what;     // Catch: Throwable -> L31
        AbstractC2155m7.A05(this.A0A);     // Catch: Throwable -> L31
        return;
    L12:
        if (r9.what == 40) goto L15;
        if (r9.what == 30) goto L15;
        if (r9.what != 4) goto L37;
        this.A09.AJe();     // Catch: Throwable -> L31
        Bundle r7 = r9.getData();     // Catch: Throwable -> L31
        if (this.A03 == null) goto L38;
        boolean r5 = r7.getBoolean(A0A(33, 30, 110), false);     // Catch: Throwable -> L31
        String r4 = A0A(88, 15, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE);
        if (r5 == false) goto L28;
        this.A03.AGB(r7.getString(r4));     // Catch: Throwable -> L31
        return;
    L28:
        if (r7.getBoolean(A0A(63, 25, 40), false) == false) goto L40;
        this.A03.AGC(r7.getString(r4));     // Catch: Throwable -> L31
        return;
    L40:
        return;
    L38:
        return;
    }
}
