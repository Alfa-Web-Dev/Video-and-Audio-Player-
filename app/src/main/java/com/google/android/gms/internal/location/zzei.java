package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "LocationRequestUpdateDataCreator")
@SafeParcelable.Reserved({1000})
@Deprecated
public final class zzei extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzei> CREATOR = null;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationRequestUpdateData.OPERATION_ADD", getter = "getOperation", id = 1)
    private final int zza;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getLocationRequest", id = 2)
    private final zzeg zzb;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getLocationListenerAsBinder", id = 3, type = "android.os.IBinder")
    private final com.google.android.gms.location.zzz zzc;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getLocationCallbackAsBinder", id = 5, type = "android.os.IBinder")
    private final com.google.android.gms.location.zzw zzd;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getPendingIntent", id = 4)
    private final PendingIntent zze;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getFusedLocationProviderCallbackAsBinder", id = 6, type = "android.os.IBinder")
    private final zzr zzf;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getListenerId", id = 8)
    private final String zzg;

    static {
        CREATOR = new zzej();
    }

    @SafeParcelable.Constructor
    zzei(@SafeParcelable.Param(id = 1) int r3, @Nullable @SafeParcelable.Param(id = 2) zzeg r4, @Nullable @SafeParcelable.Param(id = 3) IBinder r5, @Nullable @SafeParcelable.Param(id = 5) IBinder r6, @Nullable @SafeParcelable.Param(id = 4) PendingIntent r7, @Nullable @SafeParcelable.Param(id = 6) IBinder r8, @Nullable @SafeParcelable.Param(id = 8) String r9) {
        this.zza = r3;
        this.zzb = r4;
        zzr r10 = null;
        if (r5 == null) goto L5;
        com.google.android.gms.location.zzz r11 = com.google.android.gms.location.zzy.zzb(r5);
    L6:
        this.zzc = r11;
        this.zze = r7;
        if (r6 == null) goto L9;
        com.google.android.gms.location.zzw r12 = com.google.android.gms.location.zzv.zzb(r6);
    L10:
        this.zzd = r12;
        if (r8 == null) goto L16;
        IInterface r13 = r8.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
        if ((r13 instanceof zzr) == false) goto L15;
        r10 = (zzr) r13;
        goto L16
    L15:
        r10 = new zzp(r8);
    L16:
        this.zzf = r10;
        this.zzg = r9;
        return;
    L9:
        r12 = null;
        goto L10
    L5:
        r11 = null;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r3 = this.zza;
        int r4 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeInt(r6, 1, r3);
        SafeParcelWriter.writeParcelable(r6, 2, this.zzb, r7, false);
        com.google.android.gms.location.zzz r5 = this.zzc;
        IBinder r8 = null;
        if (r5 != null) goto L5;
        IBinder r9 = null;
    L6:
        SafeParcelWriter.writeIBinder(r6, 3, r9, false);
        SafeParcelWriter.writeParcelable(r6, 4, this.zze, r7, false);
        com.google.android.gms.location.zzw r10 = this.zzd;
        if (r10 != null) goto L9;
        IBinder r11 = null;
    L10:
        SafeParcelWriter.writeIBinder(r6, 5, r11, false);
        zzr r12 = this.zzf;
        if (r12 == null) goto L14;
        r8 = r12.asBinder();
    L14:
        SafeParcelWriter.writeIBinder(r6, 6, r8, false);
        SafeParcelWriter.writeString(r6, 8, this.zzg, false);
        SafeParcelWriter.finishObjectHeader(r6, r4);
        return;
    L9:
        r11 = r10.asBinder();
        goto L10
    L5:
        r9 = r5.asBinder();
        goto L6
    }
}
