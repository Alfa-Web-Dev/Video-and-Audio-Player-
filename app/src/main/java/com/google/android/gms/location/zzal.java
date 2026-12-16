package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "NetworkLocationStatusCreator")
@Deprecated
public final class zzal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzal> CREATOR = null;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationAvailability.STATUS_UNKNOWN", id = 1)
    public final int zza;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationAvailability.STATUS_UNKNOWN", id = 2)
    public final int zzb;

    @SafeParcelable.Field(defaultValueUnchecked = "NetworkLocationStatus.STATUS_INVALID_TIMESTAMP", id = 3)
    public final long zzc;

    @SafeParcelable.Field(defaultValueUnchecked = "NetworkLocationStatus.STATUS_INVALID_TIMESTAMP", id = 4)
    public final long zzd;

    static {
        CREATOR = new zzam();
    }

    @SafeParcelable.Constructor
    zzal(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) int r4, @SafeParcelable.Param(id = 3) long r5, @SafeParcelable.Param(id = 4) long r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }

    public final boolean equals(@Nullable Object r7) {
        if ((r7 instanceof zzal) == false) goto L14;
        zzal r8 = (zzal) r7;
        if (this.zza != r8.zza) goto L14;
        if (this.zzb != r8.zzb) goto L14;
        if (this.zzc != r8.zzc) goto L14;
        if (this.zzd != r8.zzd) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zzb), Integer.valueOf(this.zza), Long.valueOf(this.zzd), Long.valueOf(this.zzc)});
    }

    public final String toString() {
        int r3 = this.zza;
        int r4 = String.valueOf(r3).length();
        int r5 = this.zzb;
        int r6 = String.valueOf(r5).length();
        long r7 = this.zzd;
        int r8 = String.valueOf(r7).length();
        long r9 = this.zzc;
        int r10 = ((((r4 + 50) + r6) + 18) + r8) + 17;
        StringBuilder r11 = new StringBuilder(r10 + String.valueOf(r9).length());
        r11.append("NetworkLocationStatus: Wifi status: ");
        r11.append(r3);
        r11.append(" Cell status: ");
        r11.append(r5);
        r11.append(" elapsed time NS: ");
        r11.append(r7);
        r11.append(" system time ms: ");
        r11.append(r9);
        return r11.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = this.zza;
        int r3 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, r6);
        SafeParcelWriter.writeInt(r4, 2, this.zzb);
        SafeParcelWriter.writeLong(r4, 3, this.zzc);
        SafeParcelWriter.writeLong(r4, 4, this.zzd);
        SafeParcelWriter.finishObjectHeader(r4, r3);
    }
}
