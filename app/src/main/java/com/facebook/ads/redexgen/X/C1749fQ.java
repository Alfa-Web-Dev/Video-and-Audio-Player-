package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1749fQ implements Serializable {
    public static final long serialVersionUID = -2102939945352398575L;
    public long A00;
    public long A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final List<C2252ng> A07;
    public final List<String> A08;

    public C1749fQ(List<String> screenshots, long r3, long r4, boolean r6, boolean r7, boolean r8, boolean r9, boolean r10, List<C2252ng> r11) {
        this.A08 = screenshots;
        this.A00 = r3;
        this.A01 = r4;
        this.A04 = r6;
        this.A02 = r7;
        this.A03 = r8;
        this.A05 = r9;
        this.A06 = r10;
        this.A07 = r11;
    }

    public final long A00() {
        return this.A00;
    }

    public final long A01() {
        return this.A01;
    }

    public final List<C2252ng> A02() {
        return Collections.unmodifiableList(this.A07);
    }

    public final List<String> A03() {
        return Collections.unmodifiableList(this.A08);
    }

    public final boolean A04() {
        return this.A02;
    }

    public final boolean A05() {
        return this.A03;
    }

    public final boolean A06() {
        return this.A04;
    }

    public final boolean A07() {
        return this.A05;
    }

    public final boolean A08() {
        return this.A06;
    }
}
