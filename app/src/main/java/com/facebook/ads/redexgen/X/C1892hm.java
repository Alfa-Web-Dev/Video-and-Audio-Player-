package com.facebook.ads.redexgen.X;

import android.database.DataSetObserver;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1892hm extends DataSetObserver {
    public final /* synthetic */ C1895hp A00;

    public C1892hm(C1895hp r3) {
        this.A00 = r3;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        this.A00.A0g();
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.A00.A0g();
    }
}
