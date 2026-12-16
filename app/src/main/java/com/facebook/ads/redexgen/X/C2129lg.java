package com.facebook.ads.redexgen.X;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2129lg extends Exception {
    public static final long serialVersionUID = 1;
    public int A00;
    public int A01;
    public int A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public transient JSONObject A06;

    public C2129lg(String r3) {
        super(r3);
        this.A01 = 0;
        this.A05 = true;
        this.A04 = true;
        this.A03 = false;
        this.A00 = 0;
        this.A02 = -1;
    }

    public C2129lg(String r3, String r4) {
        super(r3 + '\n' + r4);
        this.A01 = 0;
        this.A05 = true;
        this.A04 = true;
        this.A03 = false;
        this.A00 = 0;
        this.A02 = -1;
    }

    public C2129lg(Throwable r3) {
        super(r3);
        this.A01 = 0;
        this.A05 = true;
        this.A04 = true;
        this.A03 = false;
        this.A00 = 0;
        this.A02 = -1;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final int A02() {
        return this.A02;
    }

    public final JSONObject A03() {
        return this.A06;
    }

    public final void A04(int r3) {
        this.A00 = r3;
    }

    public final void A05(int r3) {
        this.A01 = r3;
    }

    public final void A06(int r3) {
        this.A02 = r3;
    }

    public final void A07(JSONObject r3) {
        this.A06 = r3;
    }

    public final void A08(boolean r3) {
        this.A04 = r3;
    }

    public final void A09(boolean r3) {
        this.A03 = r3;
    }

    public final void A0A(boolean r3) {
        this.A05 = r3;
    }

    public final boolean A0B() {
        return this.A04;
    }

    public final boolean A0C() {
        return this.A03;
    }

    public final boolean A0D() {
        return this.A05;
    }
}
