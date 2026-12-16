package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2097lA extends ContextWrapper {
    public final InterfaceC2099lC A00;
    public final AtomicReference<String> A01;

    public C2097lA(Context r3, InterfaceC2099lC r4) {
        super(r3.getApplicationContext());
        this.A01 = new AtomicReference();
        this.A00 = r4;
    }

    public final InterfaceC1646dj A00(C2097lA r3) {
        return this.A00.A8n(r3);
    }

    public final InterfaceC2092l3 A01() {
        return this.A00.A7r();
    }

    public final C0951Hb A02() {
        return this.A00.A9c(this);
    }

    public final InterfaceC2098lB A03() {
        return this.A00.A7e(this);
    }

    public final InterfaceC2100lD A04() {
        return this.A00.A8Y(this);
    }

    public final InterfaceC2102lF A05() {
        return this.A00.A9b(this);
    }

    public final InterfaceC2103lG A06() {
        return this.A00.A9s();
    }

    public final InterfaceC2114lR A07() {
        return this.A00.A8M(this);
    }

    public final InterfaceC2127le A08() {
        return this.A00.A8O(this);
    }

    public final C2158mA A09() {
        return this.A00.A9j();
    }

    public final InterfaceC2226nG A0A() {
        return this.A00.A7N(A02());
    }

    public final InterfaceC2238nS A0B() {
        return this.A00.A9d(A02());
    }

    public final String A0C() {
        return this.A01.get();
    }

    public final void A0D(String r3) {
        this.A01.set(r3);
    }
}
