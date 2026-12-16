package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdkWithMembers
@SafeParcelable.Class(creator = "ProxyResponseCreator")
public class ProxyResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ProxyResponse> CREATOR = null;
    public static final int STATUS_CODE_NO_CONNECTION = -1;

    @NonNull
    @SafeParcelable.Field(id = 5)
    public final byte[] body;

    @SafeParcelable.Field(id = 1)
    public final int googlePlayServicesStatusCode;

    @NonNull
    @SafeParcelable.Field(id = 2)
    public final PendingIntent recoveryAction;

    @SafeParcelable.Field(id = 3)
    public final int statusCode;

    @SafeParcelable.VersionField(id = 1000)
    final int zza;

    @SafeParcelable.Field(id = 4)
    final Bundle zzb;

    static {
        CREATOR = new zzb();
    }

    @SafeParcelable.Constructor
    ProxyResponse(@SafeParcelable.Param(id = 1000) int r3, @SafeParcelable.Param(id = 1) int r4, @SafeParcelable.Param(id = 2) PendingIntent r5, @SafeParcelable.Param(id = 3) int r6, @SafeParcelable.Param(id = 4) Bundle r7, @SafeParcelable.Param(id = 5) byte[] r8) {
        this.zza = r3;
        this.googlePlayServicesStatusCode = r4;
        this.statusCode = r6;
        this.zzb = r7;
        this.body = r8;
        this.recoveryAction = r5;
    }

    @NonNull
    public static ProxyResponse createErrorProxyResponse(int r7, @NonNull PendingIntent r8, int r9, @NonNull Map<String, String> r10, @NonNull byte[] r11) {
        return new ProxyResponse(1, r7, r8, r9, zza(r10), r11);
    }

    private static Bundle zza(Map r3) {
        Bundle r4 = new Bundle();
        if (r3 == null) goto L9;
        Iterator r5 = r3.entrySet().iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        Map.Entry r6 = (Map.Entry) r5.next();
        r4.putString((String) r6.getKey(), (String) r6.getValue());
    L9:
        return r4;
    }

    @NonNull
    public Map<String, String> getHeaders() {
        if (this.zzb == null) goto L5;
        HashMap r3 = new HashMap();
        Iterator<String> r4 = this.zzb.keySet().iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        String r5 = r4.next();
        r3.put(r5, this.zzb.getString(r5));
        goto L8
    L10:
        return r3;
    L5:
        return Collections.EMPTY_MAP;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, this.googlePlayServicesStatusCode);
        SafeParcelWriter.writeParcelable(r5, 2, this.recoveryAction, r6, false);
        SafeParcelWriter.writeInt(r5, 3, this.statusCode);
        SafeParcelWriter.writeBundle(r5, 4, this.zzb, false);
        SafeParcelWriter.writeByteArray(r5, 5, this.body, false);
        SafeParcelWriter.writeInt(r5, 1000, this.zza);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    public ProxyResponse(int r8, @NonNull PendingIntent r9, int r10, @NonNull Bundle r11, @NonNull byte[] r12) {
        this(1, r8, r9, r10, r11, r12);
    }

    public ProxyResponse(int r8, @NonNull Map<String, String> r9, @NonNull byte[] r10) {
        this(1, 0, null, r8, zza(r9), r10);
    }
}
