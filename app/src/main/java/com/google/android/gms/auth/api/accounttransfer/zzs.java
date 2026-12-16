package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.facebook.GraphResponse;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "AccountTransferProgressCreator")
public final class zzs extends zzbz {
    public static final Parcelable.Creator<zzs> CREATOR = null;
    private static final ArrayMap zzb = null;

    @SafeParcelable.VersionField(id = 1)
    final int zza;

    @SafeParcelable.Field(getter = "getRegisteredAccountTypes", id = 2)
    private List zzc;

    @SafeParcelable.Field(getter = "getInProgressAccountTypes", id = 3)
    private List zzd;

    @SafeParcelable.Field(getter = "getSuccessAccountTypes", id = 4)
    private List zze;

    @SafeParcelable.Field(getter = "getFailedAccountTypes", id = 5)
    private List zzf;

    @SafeParcelable.Field(getter = "getEscrowedAccountTypes", id = 6)
    private List zzg;

    static {
        CREATOR = new zzt();
        ArrayMap r3 = new ArrayMap();
        zzb = r3;
        r3.put("registered", FastJsonResponse.Field.forStrings("registered", 2));
        r3.put("in_progress", FastJsonResponse.Field.forStrings("in_progress", 3));
        r3.put(GraphResponse.SUCCESS_KEY, FastJsonResponse.Field.forStrings(GraphResponse.SUCCESS_KEY, 4));
        r3.put("failed", FastJsonResponse.Field.forStrings("failed", 5));
        r3.put("escrowed", FastJsonResponse.Field.forStrings("escrowed", 6));
    }

    public zzs() {
        this.zza = 1;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map getFieldMappings() {
        return zzb;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final Object getFieldValue(FastJsonResponse.Field r4) {
        switch(r4.getSafeParcelableFieldId()) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            default: goto L5;
        };
    L5:
        throw new IllegalStateException("Unknown SafeParcelable id=" + r4.getSafeParcelableFieldId());
    L7:
        return this.zzg;
    L9:
        return this.zzf;
    L11:
        return this.zze;
    L13:
        return this.zzd;
    L15:
        return this.zzc;
    L17:
        return Integer.valueOf(this.zza);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean isFieldSet(FastJsonResponse.Field r3) {
        return true;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setStringsInternal(FastJsonResponse.Field r3, String r4, ArrayList r5) {
        int r6 = r3.getSafeParcelableFieldId();
        if (r6 != 2) goto L5;
        this.zzc = r5;
        return;
    L5:
        if (r6 != 3) goto L7;
        this.zzd = r5;
        return;
    L7:
        if (r6 != 4) goto L9;
        this.zze = r5;
        return;
    L9:
        if (r6 != 5) goto L11;
        this.zzf = r5;
        return;
    L11:
        if (r6 != 6) goto L15;
        this.zzg = r5;
        return;
    L15:
        throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string list.", new Object[]{Integer.valueOf(r6)}));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, this.zza);
        SafeParcelWriter.writeStringList(r4, 2, this.zzc, false);
        SafeParcelWriter.writeStringList(r4, 3, this.zzd, false);
        SafeParcelWriter.writeStringList(r4, 4, this.zze, false);
        SafeParcelWriter.writeStringList(r4, 5, this.zzf, false);
        SafeParcelWriter.writeStringList(r4, 6, this.zzg, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @SafeParcelable.Constructor
    zzs(@SafeParcelable.Param(id = 1) int r3, @Nullable @SafeParcelable.Param(id = 2) List r4, @Nullable @SafeParcelable.Param(id = 3) List r5, @Nullable @SafeParcelable.Param(id = 4) List r6, @Nullable @SafeParcelable.Param(id = 5) List r7, @Nullable @SafeParcelable.Param(id = 6) List r8) {
        this.zza = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
    }
}
