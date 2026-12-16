package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "AccountTransferMsgCreator")
public final class zzo extends zzbz {
    public static final Parcelable.Creator<zzo> CREATOR = null;
    private static final HashMap zzc = null;

    @SafeParcelable.Indicator
    final Set zza;

    @SafeParcelable.VersionField(id = 1)
    final int zzb;

    @SafeParcelable.Field(getter = "getAuthenticatorDatas", id = 2)
    private ArrayList zzd;

    @SafeParcelable.Field(getter = "getRequestType", id = 3)
    private int zze;

    @SafeParcelable.Field(getter = "getProgress", id = 4)
    private zzs zzf;

    static {
        CREATOR = new zzp();
        HashMap r3 = new HashMap();
        zzc = r3;
        r3.put("authenticatorData", FastJsonResponse.Field.forConcreteTypeArray("authenticatorData", 2, zzu.class));
        r3.put("progress", FastJsonResponse.Field.forConcreteType("progress", 4, zzs.class));
    }

    public zzo() {
        this.zza = new HashSet(1);
        this.zzb = 1;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void addConcreteTypeArrayInternal(FastJsonResponse.Field r3, String r4, ArrayList r5) {
        int r6 = r3.getSafeParcelableFieldId();
        if (r6 != 2) goto L7;
        this.zzd = r5;
        this.zza.add(Integer.valueOf(r6));
        return;
    L7:
        throw new IllegalArgumentException(String.format("Field with id=%d is not a known ConcreteTypeArray type. Found %s", new Object[]{Integer.valueOf(r6), r5.getClass().getCanonicalName()}));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void addConcreteTypeInternal(FastJsonResponse.Field r3, String r4, FastJsonResponse r5) {
        int r6 = r3.getSafeParcelableFieldId();
        if (r6 != 4) goto L7;
        this.zzf = (zzs) r5;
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
        if (r3 == 1) goto L15;
        if (r3 == 2) goto L13;
        if (r3 != 4) goto L11;
        return this.zzf;
    L11:
        throw new IllegalStateException("Unknown SafeParcelable id=" + r4.getSafeParcelableFieldId());
    L13:
        return this.zzd;
    L15:
        return Integer.valueOf(this.zzb);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean isFieldSet(FastJsonResponse.Field r3) {
        return this.zza.contains(Integer.valueOf(r3.getSafeParcelableFieldId()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r3 = SafeParcelWriter.beginObjectHeader(r6);
        Set r4 = this.zza;
        if (r4.contains(1) == false) goto L6;
        SafeParcelWriter.writeInt(r6, 1, this.zzb);
    L6:
        if (r4.contains(2) == false) goto L9;
        SafeParcelWriter.writeTypedList(r6, 2, this.zzd, true);
    L9:
        if (r4.contains(3) == false) goto L12;
        SafeParcelWriter.writeInt(r6, 3, this.zze);
    L12:
        if (r4.contains(4) == false) goto L14;
        SafeParcelWriter.writeParcelable(r6, 4, this.zzf, r7, true);
    L14:
        SafeParcelWriter.finishObjectHeader(r6, r3);
    }

    @SafeParcelable.Constructor
    zzo(@SafeParcelable.Indicator Set r3, @SafeParcelable.Param(id = 1) int r4, @SafeParcelable.Param(id = 2) ArrayList r5, @SafeParcelable.Param(id = 3) int r6, @SafeParcelable.Param(id = 4) zzs r7) {
        this.zza = r3;
        this.zzb = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
    }
}
