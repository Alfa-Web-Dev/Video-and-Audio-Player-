package com.facebook.ads.redexgen.X;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1867hM {

    @Nullable
    public DataSetObserver A00;
    public final DataSetObservable A01;

    public abstract int A01();

    public abstract int A02(Object r3);

    public abstract Object A04(ViewGroup r3, int r4);

    public abstract void A07(ViewGroup r3, int r4, Object r5);

    public abstract boolean A08(View r3, Object r4);

    public AbstractC1867hM() {
        this.A01 = new DataSetObservable();
    }

    public final float A00(int r3) {
        return 1.0f;
    }

    @Nullable
    public final Parcelable A03() {
        return null;
    }

    public final void A05() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == null) goto L6;
        this.A00.onChanged();     // Catch: Throwable -> L9
    L6:
        monitor-exit(this);     // Catch: Throwable -> L9
        this.A01.notifyChanged();
    }

    public final void A06(DataSetObserver r3) {
        monitor-enter(this);
        this.A00 = r3;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
