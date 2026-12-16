package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "GetServiceRequestCreator")
@SafeParcelable.Reserved({9, 16})
public class GetServiceRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = null;
    static final Scope[] zza = null;
    static final Feature[] zzb = null;

    @SafeParcelable.VersionField(id = 1)
    final int zzc;

    @SafeParcelable.Field(id = 2)
    final int zzd;

    @SafeParcelable.Field(id = 3)
    final int zze;

    @SafeParcelable.Field(id = 4)
    String zzf;

    @Nullable
    @SafeParcelable.Field(id = 5)
    IBinder zzg;

    @SafeParcelable.Field(defaultValueUnchecked = "GetServiceRequest.EMPTY_SCOPES", id = 6)
    Scope[] zzh;

    @SafeParcelable.Field(defaultValueUnchecked = "new android.os.Bundle()", id = 7)
    Bundle zzi;

    @Nullable
    @SafeParcelable.Field(id = 8)
    Account zzj;

    @SafeParcelable.Field(defaultValueUnchecked = "GetServiceRequest.EMPTY_FEATURES", id = 10)
    Feature[] zzk;

    @SafeParcelable.Field(defaultValueUnchecked = "GetServiceRequest.EMPTY_FEATURES", id = 11)
    Feature[] zzl;

    @SafeParcelable.Field(id = 12)
    final boolean zzm;

    @SafeParcelable.Field(defaultValue = "0", id = 13)
    final int zzn;

    @SafeParcelable.Field(getter = "isRequestingTelemetryConfiguration", id = 14)
    boolean zzo;

    @Nullable
    @SafeParcelable.Field(getter = "getAttributionTag", id = 15)
    private final String zzp;

    static {
        CREATOR = new zzm();
        zza = new Scope[0];
        zzb = new Feature[0];
    }

    @SafeParcelable.Constructor
    GetServiceRequest(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) int r4, @SafeParcelable.Param(id = 3) int r5, @SafeParcelable.Param(id = 4) String r6, @Nullable @SafeParcelable.Param(id = 5) IBinder r7, @SafeParcelable.Param(id = 6) Scope[] r8, @SafeParcelable.Param(id = 7) Bundle r9, @Nullable @SafeParcelable.Param(id = 8) Account r10, @SafeParcelable.Param(id = 10) Feature[] r11, @SafeParcelable.Param(id = 11) Feature[] r12, @SafeParcelable.Param(id = 12) boolean r13, @SafeParcelable.Param(id = 13) int r14, @SafeParcelable.Param(id = 14) boolean r15, @Nullable @SafeParcelable.Param(id = 15) String r16) {
        if (r8 != null) goto L5;
        r8 = zza;
    L5:
        if (r9 != null) goto L7;
        r9 = new Bundle();
    L7:
        if (r11 != null) goto L9;
        r11 = zzb;
    L9:
        if (r12 != null) goto L11;
        r12 = zzb;
    L11:
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        if ("com.google.android.gms".equals(r6) == false) goto L14;
        this.zzf = "com.google.android.gms";
    L16:
        if (r3 >= 2) goto L21;
        if (r7 == null) goto L19;
        Account r17 = AccountAccessor.getAccountBinderSafe(IAccountAccessor.Stub.asInterface(r7));
    L20:
        this.zzj = r17;
    L22:
        this.zzh = r8;
        this.zzi = r9;
        this.zzk = r11;
        this.zzl = r12;
        this.zzm = r13;
        this.zzn = r14;
        this.zzo = r15;
        this.zzp = r16;
        return;
    L19:
        r17 = null;
        goto L20
    L21:
        this.zzg = r7;
        this.zzj = r10;
        goto L22
    L14:
        this.zzf = r6;
        goto L16
    }

    @Nullable
    @KeepForSdk
    public String getAttributionTag() {
        return this.zzp;
    }

    @NonNull
    @KeepForSdk
    public String getCallingPackage() {
        return this.zzf;
    }

    @NonNull
    @KeepForSdk
    public Feature[] getClientApiFeatures() {
        return this.zzl;
    }

    @KeepForSdk
    public int getClientLibraryVersion() {
        return this.zze;
    }

    @NonNull
    @KeepForSdk
    public Bundle getExtraArgs() {
        return this.zzi;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r3, int r4) {
        zzm.zza(this, r3, r4);
    }
}
