package com.google.android.play.core.splitinstall.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbm extends zzk implements zzbo {
    zzbm(IBinder r3) {
        super(r3, "com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void H(String r3, List r4, Bundle r5, zzbq r6) {
        Parcel r7 = N();
        r7.writeString(r3);
        r7.writeTypedList(r4);
        zzm.c(r7, r5);
        r7.writeStrongBinder(r6);
        O(7, r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void J(String r3, List r4, Bundle r5, zzbq r6) {
        Parcel r7 = N();
        r7.writeString(r3);
        r7.writeTypedList(r4);
        zzm.c(r7, r5);
        r7.writeStrongBinder(r6);
        O(2, r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void b(String r3, int r4, Bundle r5, zzbq r6) {
        Parcel r7 = N();
        r7.writeString(r3);
        r7.writeInt(r4);
        zzm.c(r7, r5);
        r7.writeStrongBinder(r6);
        O(4, r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void g(String r3, zzbq r4) {
        Parcel r5 = N();
        r5.writeString(r3);
        int r6 = zzm.f34742b;
        r5.writeStrongBinder(r4);
        O(6, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void h(String r3, int r4, zzbq r5) {
        Parcel r6 = N();
        r6.writeString(r3);
        r6.writeInt(r4);
        int r7 = zzm.f34742b;
        r6.writeStrongBinder(r5);
        O(5, r6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void m(String r3, List r4, Bundle r5, zzbq r6) {
        Parcel r7 = N();
        r7.writeString(r3);
        r7.writeTypedList(r4);
        zzm.c(r7, r5);
        r7.writeStrongBinder(r6);
        O(8, r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void n(String r3, List r4, Bundle r5, zzbq r6) {
        Parcel r7 = N();
        r7.writeString(r3);
        r7.writeTypedList(r4);
        zzm.c(r7, r5);
        r7.writeStrongBinder(r6);
        O(14, r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void p(String r3, List r4, Bundle r5, zzbq r6) {
        Parcel r7 = N();
        r7.writeString(r3);
        r7.writeTypedList(r4);
        zzm.c(r7, r5);
        r7.writeStrongBinder(r6);
        O(13, r7);
    }
}
