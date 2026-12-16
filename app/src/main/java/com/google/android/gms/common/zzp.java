package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "GoogleCertificatesLookupQueryCreator")
@SafeParcelable.Reserved({7})
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = null;

    @SafeParcelable.Field(getter = "getCallingPackage", id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getAllowTestKeys", id = 2)
    private final boolean zzb;

    @SafeParcelable.Field(defaultValue = "false", getter = "getIgnoreTestKeysOverride", id = 3)
    private final boolean zzc;

    @SafeParcelable.Field(getter = "getCallingContextBinder", id = 4, type = "android.os.IBinder")
    private final Context zzd;

    @SafeParcelable.Field(getter = "getIsChimeraPackage", id = 5)
    private final boolean zze;

    @SafeParcelable.Field(getter = "getIncludeHashesInErrorMessage", id = 6)
    private final boolean zzf;

    @SafeParcelable.Field(defaultValue = "false", getter = "getShouldFetchSourceStampTimestamp", id = 8)
    private final boolean zzg;

    static {
        CREATOR = new zzq();
    }

    @SafeParcelable.Constructor
    zzp(@SafeParcelable.Param(id = 1) String r3, @SafeParcelable.Param(id = 2) boolean r4, @SafeParcelable.Param(id = 3) boolean r5, @SafeParcelable.Param(id = 4) IBinder r6, @SafeParcelable.Param(id = 5) boolean r7, @SafeParcelable.Param(id = 6) boolean r8, @SafeParcelable.Param(id = 8) boolean r9) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = (Context) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(r6));
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, com.google.android.gms.dynamic.IObjectWrapper] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        String r6 = this.zza;
        int r3 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, r6, false);
        SafeParcelWriter.writeBoolean(r4, 2, this.zzb);
        SafeParcelWriter.writeBoolean(r4, 3, this.zzc);
        SafeParcelWriter.writeIBinder(r4, 4, ObjectWrapper.wrap(this.zzd), false);
        SafeParcelWriter.writeBoolean(r4, 5, this.zze);
        SafeParcelWriter.writeBoolean(r4, 6, this.zzf);
        SafeParcelWriter.writeBoolean(r4, 8, this.zzg);
        SafeParcelWriter.finishObjectHeader(r4, r3);
    }
}
