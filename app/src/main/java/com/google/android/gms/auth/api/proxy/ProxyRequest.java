package com.google.android.gms.auth.api.proxy;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Patterns;
import androidx.annotation.NonNull;
import androidx.media3.common.C;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdkWithMembers
@SafeParcelable.Class(creator = "ProxyRequestCreator")
public class ProxyRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ProxyRequest> CREATOR = null;
    public static final int HTTP_METHOD_DELETE = 0;
    public static final int HTTP_METHOD_GET = 0;
    public static final int HTTP_METHOD_HEAD = 0;
    public static final int HTTP_METHOD_OPTIONS = 0;
    public static final int HTTP_METHOD_PATCH = 0;
    public static final int HTTP_METHOD_POST = 0;
    public static final int HTTP_METHOD_PUT = 0;
    public static final int HTTP_METHOD_TRACE = 0;
    public static final int LAST_CODE = 0;
    public static final int VERSION_CODE = 2;

    @NonNull
    @SafeParcelable.Field(id = 4)
    public final byte[] body;

    @SafeParcelable.Field(id = 2)
    public final int httpMethod;

    @SafeParcelable.Field(id = 3)
    public final long timeoutMillis;

    @NonNull
    @SafeParcelable.Field(id = 1)
    public final String url;

    @SafeParcelable.VersionField(id = 1000)
    final int zza;

    @SafeParcelable.Field(id = 5)
    final Bundle zzb;

    @ShowFirstParty
    @KeepForSdkWithMembers
    public static class Builder {
        private final String zza;
        private int zzb;
        private long zzc;
        private byte[] zzd;
        private final Bundle zze;

        public Builder(@NonNull String r4) {
            this.zzb = ProxyRequest.HTTP_METHOD_GET;
            this.zzc = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
            this.zzd = new byte[0];
            this.zze = new Bundle();
            Preconditions.checkNotEmpty(r4);
            if (Patterns.WEB_URL.matcher(r4).matches() == false) goto L7;
            this.zza = r4;
            return;
        L7:
            throw new IllegalArgumentException("The supplied url [ " + r4 + "] is not match Patterns.WEB_URL!");
        }

        @NonNull
        public ProxyRequest build() {
            if (this.zzd != null) goto L6;
            this.zzd = new byte[0];
        L6:
            return new ProxyRequest(2, this.zza, this.zzb, this.zzc, this.zzd, this.zze);
        }

        @NonNull
        public Builder putHeader(@NonNull String r3, @NonNull String r4) {
            Preconditions.checkNotEmpty(r3, "Header name cannot be null or empty!");
            Bundle r5 = this.zze;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r5.putString(r3, r4);
            return this;
        }

        @NonNull
        public Builder setBody(@NonNull byte[] r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        public Builder setHttpMethod(int r3) {
            boolean r4 = false;
            if (r3 >= 0) goto L5;
        L7:
            Preconditions.checkArgument(r4, "Unrecognized http method code.");
            this.zzb = r3;
            return this;
        L5:
            if (r3 > ProxyRequest.LAST_CODE) goto L7;
            r4 = true;
            goto L7
        }

        @NonNull
        public Builder setTimeoutMillis(long r3) {
            if (r3 < 0) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.checkArgument(r4, "The specified timeout must be non-negative.");
            this.zzc = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }
    }

    static {
        CREATOR = new zza();
        HTTP_METHOD_GET = 0;
        HTTP_METHOD_POST = 1;
        HTTP_METHOD_PUT = 2;
        HTTP_METHOD_DELETE = 3;
        HTTP_METHOD_HEAD = 4;
        HTTP_METHOD_OPTIONS = 5;
        HTTP_METHOD_TRACE = 6;
        HTTP_METHOD_PATCH = 7;
        LAST_CODE = 7;
    }

    @SafeParcelable.Constructor
    ProxyRequest(@SafeParcelable.Param(id = 1000) int r3, @SafeParcelable.Param(id = 1) String r4, @SafeParcelable.Param(id = 2) int r5, @SafeParcelable.Param(id = 3) long r6, @SafeParcelable.Param(id = 4) byte[] r7, @SafeParcelable.Param(id = 5) Bundle r8) {
        this.zza = r3;
        this.url = r4;
        this.httpMethod = r5;
        this.timeoutMillis = r6;
        this.body = r7;
        this.zzb = r8;
    }

    @NonNull
    public Map<String, String> getHeaderMap() {
        LinkedHashMap r3 = new LinkedHashMap(this.zzb.size());
        Iterator<String> r4 = this.zzb.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        String r5 = r4.next();
        String r6 = this.zzb.getString(r5);
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        r3.put(r5, r6);
        goto L4
    L10:
        return Collections.unmodifiableMap(r3);
    }

    @NonNull
    public String toString() {
        return "ProxyRequest[ url: " + this.url + ", method: " + this.httpMethod + " ]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r6, int r7) {
        int r8 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeString(r6, 1, this.url, false);
        SafeParcelWriter.writeInt(r6, 2, this.httpMethod);
        SafeParcelWriter.writeLong(r6, 3, this.timeoutMillis);
        SafeParcelWriter.writeByteArray(r6, 4, this.body, false);
        SafeParcelWriter.writeBundle(r6, 5, this.zzb, false);
        SafeParcelWriter.writeInt(r6, 1000, this.zza);
        SafeParcelWriter.finishObjectHeader(r6, r8);
    }
}
