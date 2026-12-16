package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ScopeCreator")
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Scope> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zza;

    @SafeParcelable.Field(getter = "getScopeUri", id = 2)
    private final String zzb;

    static {
        CREATOR = new zzd();
    }

    @SafeParcelable.Constructor
    Scope(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) String r4) {
        Preconditions.checkNotEmpty(r4, "scopeUri must not be null or empty");
        this.zza = r3;
        this.zzb = r4;
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof Scope) == true) goto L10;
        return false;
    L10:
        return this.zzb.equals(((Scope) r3).zzb);
    }

    @NonNull
    @KeepForSdk
    public String getScopeUri() {
        return this.zzb;
    }

    public int hashCode() {
        return this.zzb.hashCode();
    }

    @NonNull
    public String toString() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = this.zza;
        int r3 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, r6);
        SafeParcelWriter.writeString(r4, 2, getScopeUri(), false);
        SafeParcelWriter.finishObjectHeader(r4, r3);
    }

    public Scope(@NonNull String r3) {
        this(1, r3);
    }
}
