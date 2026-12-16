package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ScionActivityInfoCreator")
public final class zzdf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdf> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final int zza;

    @Nullable
    @SafeParcelable.Field(id = 2)
    public final String zzb;

    @Nullable
    @SafeParcelable.Field(id = 3)
    public final Intent zzc;

    static {
        CREATOR = new zzdg();
    }

    @SafeParcelable.Constructor
    public zzdf(@SafeParcelable.Param(id = 1) int r3, @Nullable @SafeParcelable.Param(id = 2) String r4, @Nullable @SafeParcelable.Param(id = 3) Intent r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    public static zzdf zza(Activity r3) {
        return new zzdf(r3.hashCode(), r3.getClass().getCanonicalName(), r3.getIntent());
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzdf) == true) goto L8;
        return false;
    L8:
        zzdf r6 = (zzdf) r5;
        if (this.zza == r6.zza) goto L11;
    L15:
        return false;
    L11:
        if (Objects.equals(this.zzb, r6.zzb) == false) goto L15;
        if (Objects.equals(this.zzc, r6.zzc) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = this.zza;
        int r4 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, r3);
        SafeParcelWriter.writeString(r5, 2, this.zzb, false);
        SafeParcelWriter.writeParcelable(r5, 3, this.zzc, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r4);
    }
}
