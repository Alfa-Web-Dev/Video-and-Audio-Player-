package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.ArraySet;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "AuthenticatorTransferInfoCreator")
public final class zzw extends zzbz {
    public static final Parcelable.Creator<zzw> CREATOR = null;
    private static final HashMap zzc = null;

    @SafeParcelable.Indicator
    final Set zza;

    @SafeParcelable.VersionField(id = 1)
    final int zzb;

    @SafeParcelable.Field(getter = "getAccountType", id = 2)
    private String zzd;

    @SafeParcelable.Field(getter = "getStatus", id = 3)
    private int zze;

    @SafeParcelable.Field(getter = "getTransferBytes", id = 4)
    private byte[] zzf;

    @SafeParcelable.Field(getter = "getPendingIntent", id = 5)
    private PendingIntent zzg;

    @SafeParcelable.Field(getter = "getDeviceMetaData", id = 6)
    private DeviceMetaData zzh;

    static {
        CREATOR = new zzx();
        HashMap r3 = new HashMap();
        zzc = r3;
        r3.put("accountType", FastJsonResponse.Field.forString("accountType", 2));
        r3.put("status", FastJsonResponse.Field.forInteger("status", 3));
        r3.put("transferBytes", FastJsonResponse.Field.forBase64("transferBytes", 4));
    }

    public zzw() {
        this.zza = new ArraySet(3);
        this.zzb = 1;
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
        return Integer.valueOf(this.zze);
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
    protected final void setDecodedBytesInternal(FastJsonResponse.Field r3, String r4, byte[] r5) {
        int r6 = r3.getSafeParcelableFieldId();
        if (r6 != 4) goto L7;
        this.zzf = r5;
        this.zza.add(Integer.valueOf(r6));
        return;
    L7:
        throw new IllegalArgumentException("Field with id=" + r6 + " is not known to be a byte array.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setIntegerInternal(FastJsonResponse.Field r3, String r4, int r5) {
        int r6 = r3.getSafeParcelableFieldId();
        if (r6 != 3) goto L7;
        this.zze = r5;
        this.zza.add(Integer.valueOf(r6));
        return;
    L7:
        throw new IllegalArgumentException("Field with id=" + r6 + " is not known to be an int.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setStringInternal(FastJsonResponse.Field r3, String r4, String r5) {
        int r6 = r3.getSafeParcelableFieldId();
        if (r6 != 2) goto L7;
        this.zzd = r5;
        this.zza.add(Integer.valueOf(r6));
        return;
    L7:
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
        SafeParcelWriter.writeString(r6, 2, this.zzd, true);
    L9:
        if (r4.contains(3) == false) goto L12;
        SafeParcelWriter.writeInt(r6, 3, this.zze);
    L12:
        if (r4.contains(4) == false) goto L15;
        SafeParcelWriter.writeByteArray(r6, 4, this.zzf, true);
    L15:
        if (r4.contains(5) == false) goto L18;
        SafeParcelWriter.writeParcelable(r6, 5, this.zzg, r7, true);
    L18:
        if (r4.contains(6) == false) goto L20;
        SafeParcelWriter.writeParcelable(r6, 6, this.zzh, r7, true);
    L20:
        SafeParcelWriter.finishObjectHeader(r6, r3);
    }

    @SafeParcelable.Constructor
    zzw(@SafeParcelable.Indicator Set r3, @SafeParcelable.Param(id = 1) int r4, @SafeParcelable.Param(id = 2) String r5, @SafeParcelable.Param(id = 3) int r6, @SafeParcelable.Param(id = 4) byte[] r7, @SafeParcelable.Param(id = 5) PendingIntent r8, @SafeParcelable.Param(id = 6) DeviceMetaData r9) {
        this.zza = r3;
        this.zzb = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
        this.zzh = r9;
    }
}
