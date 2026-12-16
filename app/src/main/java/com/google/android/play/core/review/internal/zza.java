package com.google.android.play.core.review.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public class zza implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f34595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34596b;

    protected zza(IBinder r3, String r4) {
        this.f34595a = r3;
        this.f34596b = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";
    }

    protected final Parcel N() {
        Parcel r3 = Parcel.obtain();
        r3.writeInterfaceToken(this.f34596b);
        return r3;
    }

    protected final void O(int r4, Parcel r5) {
        this.f34595a.transact(2, r5, null, 1);     // Catch: Throwable -> L5
        r5.recycle();
        return;
    L5:
        th = move-exception;
        r5.recycle();
        throw th;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f34595a;
    }
}
