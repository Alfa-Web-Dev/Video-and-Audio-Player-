package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdListener;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedAdListener;
import java.lang.ref.WeakReference;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1006Jg implements InterfaceC2094l7 {
    public long A00;
    public InterstitialAd A01;
    public InterstitialAdListener A02;
    public RewardData A03;
    public RewardedAdListener A04;
    public String A05;
    public String A06;
    public String A07;
    public EnumSet<CacheFlag> A08;
    public final InterfaceC2153m5 A09;
    public final C0952Hc A0A;
    public final String A0B;
    public final WeakReference<InterstitialAd> A0C;

    public C1006Jg(C0952Hc r3, InterstitialAd r4, String r5) {
        this(r3, r4, r5, new C1024Jz());
    }

    public C1006Jg(C0952Hc r3, InterstitialAd r4, String r5, InterfaceC2153m5 r6) {
        this.A0A = r3;
        this.A0B = r5;
        this.A01 = r4;
        this.A0C = new WeakReference(r4);
        this.A00 = -1;
        r3.A0N(this);
        this.A09 = r6;
    }

    public final long A00() {
        return this.A00;
    }

    public final InterstitialAd A01() {
        if (this.A01 == null) goto L7;
        return this.A01;
    L7:
        return this.A0C.get();
    }

    public final InterstitialAdListener A02() {
        return this.A02;
    }

    public final RewardData A03() {
        return this.A03;
    }

    public final RewardedAdListener A04() {
        return this.A04;
    }

    public final C0952Hc A05() {
        return this.A0A;
    }

    public final InterfaceC2153m5 A06() {
        return this.A09;
    }

    public final String A07() {
        return this.A05;
    }

    public final String A08() {
        return this.A06;
    }

    public final String A09() {
        return this.A07;
    }

    public final String A0A() {
        return this.A0B;
    }

    public final EnumSet<CacheFlag> A0B() {
        return this.A08;
    }

    public final void A0C(long r3) {
        this.A00 = r3;
    }

    public final void A0D(InterstitialAd r3) {
        if (r3 == null) goto L4;
    L6:
        this.A01 = r3;
        return;
    L4:
        if (C2205mv.A0t(this.A0A) == true) goto L6;
    }

    public final void A0E(InterstitialAdListener r3) {
        this.A02 = r3;
    }

    public final void A0F(RewardData r3) {
        this.A03 = r3;
    }

    public final void A0G(RewardedAdListener r3) {
        this.A04 = r3;
    }

    public final void A0H(String r3) {
        this.A05 = r3;
    }

    public final void A0I(String r3) {
        this.A06 = r3;
    }

    public final void A0J(String r3) {
        this.A07 = r3;
    }

    public final void A0K(EnumSet<CacheFlag> flags) {
        this.A08 = flags;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2094l7
    public final /* bridge */ /* synthetic */ com.facebook.ads.Ad A7K() {
        return A01();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2094l7
    public final /* bridge */ /* synthetic */ AdListener A7O() {
        return A02();
    }
}
