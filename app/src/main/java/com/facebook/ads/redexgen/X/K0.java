package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class K0 implements InterfaceC1810gQ {
    public static byte[] A06;
    public final InterfaceC1789g5 A00;
    public final HandlerC1796gC A01;
    public final C0952Hc A02;
    public final Handler A03;
    public final String A04;
    public final InterfaceC1804gK A05;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 36);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A06 = new byte[]{-65, -46, -53, -63, -55, -62, -36, -62, -43, -47, -49, -66, -48, -36, -56, -62, -42, -46, -41, -35, -24, -50, -37, -37, -40, -37, -24, -52, -40, -51, -50, -24, -44, -50, -30, -83, -82, -84, -71, -101, -98, -71, -93, -98, -71, -91, -97, -77, -24, -23, -25, -12, -38, -25, -25, -28, -25, -12, -30, -38, -24, -24, -42, -36, -38, -12, -32, -38, -18};
    }

    public abstract void A08();

    public abstract void A09();

    public abstract void A0A();

    public abstract void A0E(boolean r3);

    public K0(C0952Hc r3, String r4, InterfaceC1805gL r5) {
        this.A02 = r3;
        this.A04 = r4;
        DynamicLoaderFactory.makeLoader(this.A02).getInitApi().onAdLoadInvoked(this.A02);
        this.A00 = new K3(r3, this);
        this.A01 = new HandlerC1796gC(r3, this);
        this.A03 = new Handler(Looper.getMainLooper());
        this.A05 = r5.A61(this.A00, this, this.A01);
    }

    public final InterfaceC1789g5 A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A04;
    }

    public final void A05() {
        if (this.A01.A01 == false) goto L6;
        this.A02.A0F().AJF();
        A06();
        return;
    L6:
        this.A02.A0F().AJ7();
        this.A01.A02 = true;
        this.A01.A0E(AbstractC2208my.A01.get());
    }

    public final void A06() {
        this.A02.A0F().AJL();
        if (this.A01.A0F(this.A05.A91(), this.A05.A60(this.A04)) == true) goto L6;
        A0A();
        A09();
        this.A02.A0F().AJD();
        return;
    }

    public final void A07() {
        if (C2205mv.A0t(this.A02) == true) goto L5;
        return;
    L5:
        ExecutorC2421qV.A00(new K1(this));
    }

    public final void A0B(int r3) {
        this.A01.A0D(this.A02, r3);
    }

    public final void A0C(int r5, AdErrorType r6, String r7) {
        Bundle r3 = new Bundle();
        String r4 = A01(48, 21, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE);
        if (r7 == null) goto L7;
        r3.putString(r4, r7);
    L5:
        r3.putInt(A01(17, 18, 101), r6.getErrorCode());
        AFx(r5, this.A04, r3);
        return;
    L7:
        r3.putString(r4, r6.getDefaultErrorMessage());
        goto L5
    }

    public final void A0D(Message r3) {
        this.A05.AAN(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1810gQ
    public final void AFx(int r6, String r7, Bundle r8) {
        Message r4 = Message.obtain(null, r6);
        r4.getData().putString(A01(35, 13, 54), r7);
        if (r8 == null) goto L5;
        r4.getData().putBundle(A01(0, 17, 89), r8);
    L5:
        Runnable callbackApiRunnable = new K2(this, r4);
        this.A03.post(callbackApiRunnable);
    }
}
