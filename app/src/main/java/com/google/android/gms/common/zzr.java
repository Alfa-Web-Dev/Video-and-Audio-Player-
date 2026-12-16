package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "GoogleCertificatesLookupResponseCreator")
@SafeParcelable.Reserved({6})
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = null;

    @SafeParcelable.Field(getter = "getResult", id = 1)
    private final boolean zza;

    @Nullable
    @SafeParcelable.Field(getter = "getErrorMessage", id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getStatusValue", id = 3)
    private final int zzc;

    @SafeParcelable.Field(getter = "getFirstPartyStatusValue", id = 4)
    private final int zzd;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getSourceStampTimestampSeconds", id = 5)
    private final long zze;

    static {
        CREATOR = new zzs();
    }

    @SafeParcelable.Constructor
    zzr(@SafeParcelable.Param(id = 1) boolean r3, @SafeParcelable.Param(id = 2) String r4, @SafeParcelable.Param(id = 3) int r5, @SafeParcelable.Param(id = 4) int r6, @SafeParcelable.Param(id = 5) long r7) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = zzz.zza(r5) - 1;
        this.zzd = zzc.zza(r6) - 1;
        this.zze = r7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeBoolean(r4, 1, this.zza);
        SafeParcelWriter.writeString(r4, 2, this.zzb, false);
        SafeParcelWriter.writeInt(r4, 3, this.zzc);
        SafeParcelWriter.writeInt(r4, 4, this.zzd);
        SafeParcelWriter.writeLong(r4, 5, this.zze);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    public final boolean zza() {
        return this.zza;
    }

    @Nullable
    public final String zzb() {
        return this.zzb;
    }

    public final long zzc() {
        return this.zze;
    }

    public final int zzd() {
        return zzz.zza(this.zzc);
    }

    public final int zze() {
        return zzc.zza(this.zzd);
    }
}
