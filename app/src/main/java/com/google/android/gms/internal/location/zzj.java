package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "DeviceOrientationRequestUpdateDataCreator")
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = null;

    @SafeParcelable.Field(defaultValueUnchecked = "DeviceOrientationRequestUpdateData.OPERATION_ADD", id = 1)
    final int zza;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", id = 2)
    final zzh zzb;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getDeviceOrientationListenerBinder", id = 3, type = "android.os.IBinder")
    final com.google.android.gms.location.zzt zzc;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getFusedLocationProviderCallbackBinder", id = 4, type = "android.os.IBinder")
    final zzr zzd;

    static {
        CREATOR = new zzk();
    }

    @SafeParcelable.Constructor
    zzj(@SafeParcelable.Param(id = 1) int r3, @Nullable @SafeParcelable.Param(id = 2) zzh r4, @SafeParcelable.Param(id = 3) IBinder r5, @Nullable @SafeParcelable.Param(id = 4) IBinder r6) {
        this.zza = r3;
        this.zzb = r4;
        zzr r7 = null;
        if (r5 != null) goto L5;
        com.google.android.gms.location.zzt r8 = null;
    L6:
        this.zzc = r8;
        if (r6 == null) goto L13;
        IInterface r9 = r6.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
        if ((r9 instanceof zzr) == false) goto L12;
        r7 = (zzr) r9;
        goto L13
    L12:
        r7 = new zzp(r6);
    L13:
        this.zzd = r7;
        return;
    L5:
        r8 = com.google.android.gms.location.zzs.zzb(r5);
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, this.zza);
        SafeParcelWriter.writeParcelable(r5, 2, this.zzb, r6, false);
        com.google.android.gms.location.zzt r7 = this.zzc;
        IBinder r4 = null;
        if (r7 != null) goto L5;
        IBinder r8 = null;
    L6:
        SafeParcelWriter.writeIBinder(r5, 3, r8, false);
        zzr r9 = this.zzd;
        if (r9 == null) goto L10;
        r4 = r9.asBinder();
    L10:
        SafeParcelWriter.writeIBinder(r5, 4, r4, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
        return;
    L5:
        r8 = r7.asBinder();
        goto L6
    }
}
