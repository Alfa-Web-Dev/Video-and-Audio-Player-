package com.google.android.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes3.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f32801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32802b;

    protected a(IBinder r3) {
        this.f32801a = r3;
        this.f32802b = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";
    }

    protected final Parcel N() {
        Parcel r3 = Parcel.obtain();
        r3.writeInterfaceToken(this.f32802b);
        return r3;
    }

    protected final Parcel O(Parcel r5) {
        Parcel r3 = Parcel.obtain();
        this.f32801a.transact(1, r5, r3, 0);     // Catch: Throwable -> L6 RuntimeException -> L8
        r3.readException();     // Catch: Throwable -> L6 RuntimeException -> L8
        r5.recycle();
        return r3;
    L6:
        th = move-exception;
        r5.recycle();
        throw th;
    L8:
        e = move-exception;
        r3.recycle();     // Catch: Throwable -> L6
        throw e;     // Catch: Throwable -> L6
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f32801a;
    }
}
