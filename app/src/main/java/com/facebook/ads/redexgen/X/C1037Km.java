package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Km, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1037Km {
    public Uri A00;
    public List<Integer> A01;
    public Map<String, String> A02;
    public UUID A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public byte[] A07;

    @Deprecated
    public C1037Km() {
        this.A02 = Collections.emptyMap();
        this.A01 = Collections.emptyList();
    }

    public /* synthetic */ C1037Km(C1031Kg r3) {
        this();
    }

    public static /* synthetic */ Uri A00(C1037Km r3) {
        return r3.A00;
    }

    public static /* synthetic */ List A01(C1037Km r3) {
        return r3.A01;
    }

    public static /* synthetic */ Map A02(C1037Km r3) {
        return r3.A02;
    }

    public static /* synthetic */ UUID A03(C1037Km r3) {
        return r3.A03;
    }

    public static /* synthetic */ boolean A04(C1037Km r3) {
        return r3.A05;
    }

    public static /* synthetic */ boolean A05(C1037Km r3) {
        return r3.A06;
    }

    public static /* synthetic */ boolean A06(C1037Km r3) {
        return r3.A04;
    }

    public static /* synthetic */ byte[] A07(C1037Km r3) {
        return r3.A07;
    }

    public final C1038Kn A08() {
        return new C1038Kn(this, null);
    }
}
