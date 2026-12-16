package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ge, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1824ge implements Serializable {
    public static final long serialVersionUID = -3209129042070173126L;
    public C1824ge A00;
    public final int A01;
    public final String A02;
    public final String A03;
    public final List<C1824ge> A04;

    public C1824ge(int r3, String r4, String r5) {
        this.A04 = new ArrayList();
        this.A01 = r3;
        this.A03 = r4;
        this.A02 = r5;
    }

    public C1824ge(String r3) {
        this(0, null, r3);
    }

    private void A00(C1824ge r3) {
        this.A00 = r3;
    }

    public final int A01() {
        return this.A01;
    }

    public final C1824ge A02() {
        return this.A00;
    }

    public final String A03() {
        return this.A02;
    }

    public final String A04() {
        return this.A03;
    }

    public final List<C1824ge> A05() {
        return this.A04;
    }

    public final void A06(C1824ge r3) {
        r3.A00(this);
        this.A04.add(r3);
    }
}
