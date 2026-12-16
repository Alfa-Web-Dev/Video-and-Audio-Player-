package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.98, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class AnonymousClass98 implements T8 {
    public long A00;
    public Uri A01;
    public Map<String, List<String>> A02;
    public final T8 A03;

    public AnonymousClass98(T8 r3) {
        this.A03 = (T8) AbstractC1062Ln.A01(r3);
        this.A01 = Uri.EMPTY;
        this.A02 = Collections.emptyMap();
    }

    public final long A00() {
        return this.A00;
    }

    public final Uri A01() {
        return this.A01;
    }

    public final Map<String, List<String>> A02() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final void A4T(InterfaceC1108Ni r3) {
        AbstractC1062Ln.A01(r3);
        this.A03.A4T(r3);
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final Map<String, List<String>> A9W() {
        return this.A03.A9W();
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final Uri AA2() {
        return this.A03.AA2();
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final long AHw(NX r4) throws IOException {
        this.A01 = r4.A06;
        this.A02 = Collections.emptyMap();
        long r3 = this.A03.AHw(r4);
        this.A01 = (Uri) AbstractC1062Ln.A01(AA2());
        this.A02 = A9W();
        return r3;
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final void close() throws IOException {
        this.A03.close();
    }

    @Override // com.facebook.ads.redexgen.X.KR
    public final int read(byte[] r6, int r7, int r8) throws IOException {
        int r4 = this.A03.read(r6, r7, r8);
        if (r4 == (-1)) goto L5;
        this.A00 += (long) r4;
    L5:
        return r4;
    }
}
