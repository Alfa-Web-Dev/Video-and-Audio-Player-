package com.facebook.ads.redexgen.X;

import android.database.Cursor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1215Rx implements InterfaceC1244Ta {
    public final Cursor A00;

    public final /* synthetic */ boolean A01() {
        return TZ.A00(this);
    }

    public C1215Rx(Cursor r3) {
        this.A00 = r3;
    }

    public /* synthetic */ C1215Rx(Cursor r3, TT r4) {
        this(r3);
    }

    public final TW A00() {
        return C8t.A03(this.A00);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.A00.close();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1244Ta
    public final int getPosition() {
        return this.A00.getPosition();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1244Ta
    public final boolean moveToPosition(int r3) {
        return this.A00.moveToPosition(r3);
    }
}
