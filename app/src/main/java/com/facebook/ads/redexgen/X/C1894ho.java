package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ho, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1894ho implements Comparator<View> {
    public C1894ho() {
    }

    private final int A00(View r5, View r6) {
        C1888hi r3 = (C1888hi) r5.getLayoutParams();
        C1888hi r4 = (C1888hi) r6.getLayoutParams();
        if (r3.A05 == r4.A05) goto L10;
        if (r3.A05 == false) goto L8;
        return 1;
    L8:
        return -1;
    L10:
        return r3.A02 - r4.A02;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(View r3, View r4) {
        return A00(r3, r4);
    }
}
