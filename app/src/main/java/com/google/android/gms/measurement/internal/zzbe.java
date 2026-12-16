package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "EventParamsCreator")
@SafeParcelable.Reserved({1})
public final class zzbe extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzbe> CREATOR = null;

    @SafeParcelable.Field(getter = "z", id = 2)
    private final Bundle zza;

    static {
        CREATOR = new zzbf();
    }

    @SafeParcelable.Constructor
    zzbe(@SafeParcelable.Param(id = 2) Bundle r3) {
        this.zza = r3;
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new zzbd(this);
    }

    public final String toString() {
        return this.zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeBundle(r4, 2, zzf(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    final Object zza(String r3) {
        return this.zza.get(r3);
    }

    final Long zzb(String r3) {
        return Long.valueOf(this.zza.getLong(r3));
    }

    final Double zzc(String r3) {
        return Double.valueOf(this.zza.getDouble("value"));
    }

    final String zzd(String r3) {
        return this.zza.getString(r3);
    }

    public final int zze() {
        return this.zza.size();
    }

    public final Bundle zzf() {
        return new Bundle(this.zza);
    }

    final /* synthetic */ Bundle zzg() {
        return this.zza;
    }
}
