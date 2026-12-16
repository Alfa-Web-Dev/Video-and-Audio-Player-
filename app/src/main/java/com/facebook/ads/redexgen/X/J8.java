package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class J8 implements InterfaceC1913i7 {
    public final /* synthetic */ C7S A00;
    public final /* synthetic */ C1908i2 A01;

    public J8(C7S r3, C1908i2 r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1913i7
    public final Object A5p(int r3) {
        C1906i0 compatInfo = this.A01.A00(r3);
        if (compatInfo != null) goto L7;
        return null;
    L7:
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1913i7
    public final List<Object> A77(String r6, int r7) {
        List<C1906i0> r4 = this.A01.A03(r6, r7);
        if (r4 != null) goto L6;
        return null;
    L6:
        ArrayList r3 = new ArrayList();
        int infoCount = r4.size();
        int r5 = 0;
    L7:
        if (r5 >= infoCount) goto L9;
        r3.add(r4.get(r5).A0M());
        r5 = r5 + 1;
        goto L7
    L9:
        return r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1913i7
    public final Object A78(int r3) {
        C1906i0 compatInfo = this.A01.A01(r3);
        if (compatInfo != null) goto L7;
        return null;
    L7:
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1913i7
    public final boolean AI9(int r3, int r4, Bundle r5) {
        return this.A01.A04(r3, r4, r5);
    }
}
