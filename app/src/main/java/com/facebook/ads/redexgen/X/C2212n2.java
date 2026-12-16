package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2212n2 {
    public final View A00;
    public final C0951Hb A01;
    public final InterfaceC2226nG A02;
    public final String A03;
    public final HashMap<String, String> A04;
    public final boolean A05;
    public final boolean A06;

    public C2212n2(C0951Hb r3, View r4, String r5, boolean r6, boolean r7) {
        this.A03 = r5;
        this.A01 = r3;
        this.A02 = r3.A0A();
        this.A00 = r4;
        this.A05 = r7;
        this.A04 = new HashMap();
        this.A06 = r6;
    }

    public final View A00() {
        return this.A00;
    }

    public final C0951Hb A01() {
        return this.A01;
    }

    public final InterfaceC2226nG A02() {
        return this.A02;
    }

    public final String A03() {
        return this.A03;
    }

    public final Map<String, String> A04() {
        return Collections.unmodifiableMap(this.A04);
    }

    public final boolean A05() {
        return this.A05;
    }

    public final boolean A06() {
        return this.A06;
    }
}
