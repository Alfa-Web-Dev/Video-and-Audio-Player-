package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "AuthenticatorAnnotatedDataCreator")
public final class zzu extends zzbz {
    public static final Parcelable.Creator<zzu> CREATOR = null;
    private static final HashMap zzc = null;

    @SafeParcelable.Indicator
    final Set zza;

    @SafeParcelable.VersionField(id = 1)
    final int zzb;

    @SafeParcelable.Field(getter = "getInfo", id = 2)
    private zzw zzd;

    @SafeParcelable.Field(getter = "getSignature", id = 3)
    private String zze;

    @SafeParcelable.Field(getter = "getPackageName", id = 4)
    private String zzf;

    @SafeParcelable.Field(getter = "getId", id = 5)
    private String zzg;

    static {
        CREATOR = new zzv();
        HashMap r3 = new HashMap();
        zzc = r3;
        r3.put("authenticatorInfo", FastJsonResponse.Field.forConcreteType("authenticatorInfo", 2, zzw.class));
        r3.put(InAppPurchaseMetaData.KEY_SIGNATURE, FastJsonResponse.Field.forString(InAppPurchaseMetaData.KEY_SIGNATURE, 3));
        r3.put("package", FastJsonResponse.Field.forString("package", 4));
    }

    public zzu() {
        this.zza = new HashSet(3);
        this.zzb = 1;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void addConcreteTypeInternal(FastJsonResponse.Field r3, String r4, FastJsonResponse r5) {
        int r6 = r3.getSafeParcelableFieldId();
        if (r6 != 2) goto L7;
        this.zzd = (zzw) r5;
        this.zza.add(Integer.valueOf(r6));
        return;
    L7:
        throw new IllegalArgumentException(String.format("Field with id=%d is not a known custom type. Found %s", new Object[]{Integer.valueOf(r6), r5.getClass().getCanonicalName()}));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ Map getFieldMappings() {
        return zzc;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final Object getFieldValue(FastJsonResponse.Field r4) {
        int r3 = r4.getSafeParcelableFieldId();
        if (r3 == 1) goto L19;
        if (r3 == 2) goto L17;
        if (r3 == 3) goto L15;
        if (r3 != 4) goto L13;
        return this.zzf;
    L13:
        throw new IllegalStateException("Unknown SafeParcelable id=" + r4.getSafeParcelableFieldId());
    L15:
        return this.zze;
    L17:
        return this.zzd;
    L19:
        return Integer.valueOf(this.zzb);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean isFieldSet(FastJsonResponse.Field r3) {
        return this.zza.contains(Integer.valueOf(r3.getSafeParcelableFieldId()));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setStringInternal(FastJsonResponse.Field r3, String r4, String r5) {
        int r6 = r3.getSafeParcelableFieldId();
        if (r6 != 3) goto L5;
        this.zze = r5;
    L10:
        this.zza.add(Integer.valueOf(r6));
        return;
    L5:
        if (r6 != 4) goto L8;
        this.zzf = r5;
        goto L10
    L8:
        throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string.", new Object[]{Integer.valueOf(r6)}));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r3 = SafeParcelWriter.beginObjectHeader(r6);
        Set r4 = this.zza;
        if (r4.contains(1) == false) goto L6;
        SafeParcelWriter.writeInt(r6, 1, this.zzb);
    L6:
        if (r4.contains(2) == false) goto L9;
        SafeParcelWriter.writeParcelable(r6, 2, this.zzd, r7, true);
    L9:
        if (r4.contains(3) == false) goto L12;
        SafeParcelWriter.writeString(r6, 3, this.zze, true);
    L12:
        if (r4.contains(4) == false) goto L15;
        SafeParcelWriter.writeString(r6, 4, this.zzf, true);
    L15:
        if (r4.contains(5) == false) goto L17;
        SafeParcelWriter.writeString(r6, 5, this.zzg, true);
    L17:
        SafeParcelWriter.finishObjectHeader(r6, r3);
    }

    @SafeParcelable.Constructor
    zzu(@SafeParcelable.Indicator Set r3, @SafeParcelable.Param(id = 1) int r4, @SafeParcelable.Param(id = 2) zzw r5, @SafeParcelable.Param(id = 3) String r6, @SafeParcelable.Param(id = 4) String r7, @SafeParcelable.Param(id = 5) String r8) {
        this.zza = r3;
        this.zzb = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
    }
}
