package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "FeatureCreator")
public class Feature extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Feature> CREATOR = null;

    @SafeParcelable.Field(getter = "getName", id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getOldVersion", id = 2)
    @Deprecated
    private final int zzb;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getVersion", id = 3)
    private final long zzc;

    @SafeParcelable.Field(defaultValue = "false", getter = "getIsFullyRolledOut", id = 4)
    private final boolean zzd;

    static {
        CREATOR = new zzb();
    }

    @SafeParcelable.Constructor
    public Feature(@NonNull @SafeParcelable.Param(id = 1) String r3, @SafeParcelable.Param(id = 2) int r4, @SafeParcelable.Param(id = 3) long r5, @SafeParcelable.Param(id = 4) boolean r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }

    public final boolean equals(@Nullable Object r7) {
        if ((r7 instanceof Feature) == false) goto L12;
        Feature r8 = (Feature) r7;
        if (Objects.equal(getName(), r8.getName()) == false) goto L12;
        if (getVersion() != r8.getVersion()) goto L12;
        if (getIsFullyRolledOut() != r8.getIsFullyRolledOut()) goto L12;
        return true;
    L12:
        return false;
    }

    @KeepForSdk
    public boolean getIsFullyRolledOut() {
        return this.zzd;
    }

    @NonNull
    @KeepForSdk
    public String getName() {
        return this.zza;
    }

    @KeepForSdk
    public long getVersion() {
        long r3 = this.zzc;
        if (r3 == (-1)) goto L5;
        return r3;
    L5:
        return this.zzb;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{getName(), Long.valueOf(getVersion()), Boolean.valueOf(getIsFullyRolledOut())});
    }

    @NonNull
    public final String toString() {
        Objects.ToStringHelper r3 = Objects.toStringHelper(this);
        r3.add("name", getName());
        r3.add("version", Long.valueOf(getVersion()));
        r3.add("is_fully_rolled_out", Boolean.valueOf(getIsFullyRolledOut()));
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, getName(), false);
        SafeParcelWriter.writeInt(r4, 2, this.zzb);
        SafeParcelWriter.writeLong(r4, 3, getVersion());
        SafeParcelWriter.writeBoolean(r4, 4, getIsFullyRolledOut());
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @KeepForSdk
    public Feature(@NonNull String r7, int r8, long r9) {
        this(r7, r8, r9, false);
    }

    @KeepForSdk
    public Feature(@NonNull String r7, long r8) {
        this(r7, -1, r8, false);
    }

    @KeepForSdk
    public Feature(@NonNull String r7, long r8, boolean r10) {
        this(r7, -1, r8, r10);
    }
}
