package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.f7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1730f7 extends BroadcastReceiver {
    public static String[] A03;
    public AbstractC1048Kz A00;
    public InterfaceC1729f6 A01;
    public String A02;

    static {
        A03 = new String[]{"JgmY627JJ4fVvMUsUI7dBJzvca", "2Fivc7ze9Y6M7vLBAhVCw66dd2zEUTp", "oqNyJxLxp23hnAfKGRpFUMlaCTnSy4au", "HRO7fC4J0U3bXqsrOiWljP6J940cuLTJ", "rhEs9JkkityiMJcgD18RNPKtdGmllPs6", "c8I5EiJJKjWgwuyghylYWruaZ4nXJiut", "YeKDqRnNq5JcEGU0HYsnt6sxK1D4K6hE", "zIQMBMVVQmczFglCifMrZtV9RNUhKeCf"};
    }

    public C1730f7(String r3, AbstractC1048Kz r4, InterfaceC1729f6 r5) {
        this.A00 = r4;
        this.A01 = r5;
        this.A02 = r3;
    }

    public final IntentFilter A00() {
        IntentFilter r3 = new IntentFilter();
        r3.addAction(EnumC1651dp.A06.A04(this.A02));
        r3.addAction(EnumC1651dp.A09.A04(this.A02));
        r3.addAction(EnumC1651dp.A04.A04(this.A02));
        r3.addAction(EnumC1651dp.A0A.A04(this.A02));
        r3.addAction(EnumC1651dp.A05.A04(this.A02));
        r3.addAction(EnumC1651dp.A0C.A04(this.A02));
        r3.addAction(EnumC1651dp.A0B.A04(this.A02));
        r3.addAction(EnumC1651dp.A03.A04(this.A02));
        return r3;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r7, Intent r8) {
        String r3 = r8.getAction();
        EnumC1651dp r4 = EnumC1651dp.A06;
        String action = this.A02;
        if (r4.A04(action).equals(r3) == false) goto L8;
        InterfaceC1729f6 r5 = this.A01;
        AbstractC1048Kz r6 = this.A00;
        String action2 = A03[1];
        if (action2.length() == 11) goto L38;
        A03[0] = "z37hhVYNur1y5njE4t22VYTMbB";
        r5.AGw(r6);
        return;
    L38:
        throw new RuntimeException();
    L8:
        EnumC1651dp r9 = EnumC1651dp.A09;
        String action3 = this.A02;
        if (r9.A04(action3).equals(r3) == false) goto L19;
        boolean r10 = C2205mv.A1y(r7);
        String[] r11 = A03;
        String r12 = r11[3];
        String r13 = r11[4];
        if (r12.charAt(16) == r13.charAt(16)) goto L38;
        A03[0] = "a2nbOp8yH430aeg70B0MHQFnwN";
        if (r10 == false) goto L18;
        InterfaceC1729f6 r14 = this.A01;
        AbstractC1048Kz r15 = this.A00;
        AdError r16 = AdError.AD_PRESENTATION_ERROR;
        String[] r17 = A03;
        String r18 = r17[3];
        String r19 = r17[4];
        if (r18.charAt(16) == r19.charAt(16)) goto L17;
        String[] r20 = A03;
        r20[2] = "Smm3aT6IchFgLH9ob00fwQqxHFnPPG6O";
        r20[5] = "wzZfDEncWZ9M4YUYJFr8Gzf2lfnMb6hd";
        r14.AGx(r15, r16);
        return;
    L17:
        String[] r21 = A03;
        r21[6] = "douVyTcHxmEKv1YyJqQbVTsvWWCOpXBn";
        r21[7] = "x6yn97aV8hj96Z0WREVv4HAdEeLr9VIY";
        r14.AGx(r15, r16);
        return;
    L18:
        this.A01.AGx(this.A00, AdError.INTERNAL_ERROR);
        return;
    L19:
        EnumC1651dp r22 = EnumC1651dp.A04;
        String action4 = this.A02;
        if (r22.A04(action4).equals(r3) == false) goto L22;
        this.A01.AGt(this.A00);
        return;
    L22:
        EnumC1651dp r23 = EnumC1651dp.A0A;
        String action5 = this.A02;
        if (r23.A04(action5).equals(r3) == false) goto L25;
        this.A01.AGv(this.A00);
        return;
    L25:
        EnumC1651dp r24 = EnumC1651dp.A05;
        String action6 = this.A02;
        if (r24.A04(action6).equals(r3) == false) goto L28;
        this.A01.onRewardedVideoClosed();
        return;
    L28:
        EnumC1651dp r25 = EnumC1651dp.A0B;
        String action7 = this.A02;
        if (r25.A04(action7).equals(r3) == false) goto L31;
        this.A01.AGr(this.A00);
        return;
    L31:
        EnumC1651dp r26 = EnumC1651dp.A0C;
        String action8 = this.A02;
        if (r26.A04(action8).equals(r3) == false) goto L34;
        this.A01.AGs(this.A00);
        return;
    L34:
        EnumC1651dp r27 = EnumC1651dp.A03;
        String action9 = this.A02;
        if (r27.A04(action9).equals(r3) == false) goto L47;
        this.A01.onRewardedVideoActivityDestroyed();
        return;
    }
}
