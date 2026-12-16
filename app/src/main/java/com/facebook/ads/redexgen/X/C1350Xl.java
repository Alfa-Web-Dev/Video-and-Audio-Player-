package com.facebook.ads.redexgen.X;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1350Xl {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public final int A05;
    public final String A06;

    public C1350Xl(String r3, long r4, long r6, long r8) {
        this.A06 = r3;
        this.A05 = 100;
        this.A03 = ((long) this.A05) * r4;
        this.A01 = ((long) this.A05) * r6;
        this.A02 = ((long) this.A05) * r8;
        this.A00 = -1;
        A0A(-1);
    }

    public final long A00() {
        return this.A00;
    }

    public final long A01() {
        return this.A01;
    }

    public final long A02() {
        return this.A02;
    }

    public final long A03() {
        return this.A03;
    }

    public final long A04() {
        return this.A04;
    }

    public final List<String> A05() {
        return AbstractC05700v.A0A(new String[]{String.valueOf(this.A03), String.valueOf(this.A01), String.valueOf(this.A02)});
    }

    public final void A06(long r3) {
        this.A00 = r3;
    }

    public final void A07(long r3) {
        this.A01 = r3;
    }

    public final void A08(long r3) {
        this.A02 = r3;
    }

    public final void A09(long r3) {
        this.A03 = r3;
    }

    public final void A0A(long r3) {
        this.A04 = ((long) this.A05) * r3;
    }
}
