package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "VastAdsRequestCreator")
@SafeParcelable.Reserved({1})
public class VastAdsRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<VastAdsRequest> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(getter = "getAdTagUrl", id = 2)
    private final String zza;

    @Nullable
    @SafeParcelable.Field(getter = "getAdsResponse", id = 3)
    private final String zzb;

    public static class Builder {
        private String zza;
        private String zzb;

        public Builder() {
        }

        @NonNull
        public VastAdsRequest build() {
            return new VastAdsRequest(this.zza, this.zzb);
        }

        @NonNull
        public Builder setAdTagUrl(@NonNull String r3) {
            this.zza = r3;
            return this;
        }

        @NonNull
        public Builder setAdsResponse(@NonNull String r3) {
            this.zzb = r3;
            return this;
        }
    }

    static {
        CREATOR = new zzdt();
    }

    @SafeParcelable.Constructor
    VastAdsRequest(@Nullable @SafeParcelable.Param(id = 2) String r3, @Nullable @SafeParcelable.Param(id = 3) String r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    @Nullable
    public static VastAdsRequest fromJson(@Nullable JSONObject r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return new VastAdsRequest(CastUtils.optStringOrNull(r3, "adTagUrl"), CastUtils.optStringOrNull(r3, "adsResponse"));
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof VastAdsRequest) == true) goto L8;
        return false;
    L8:
        VastAdsRequest r6 = (VastAdsRequest) r5;
        if (CastUtils.zze(this.zza, r6.zza) == true) goto L11;
    L13:
        return false;
    L11:
        if (CastUtils.zze(this.zzb, r6.zzb) == false) goto L13;
        return true;
    }

    @Nullable
    public String getAdTagUrl() {
        return this.zza;
    }

    @Nullable
    public String getAdsResponse() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 2, getAdTagUrl(), false);
        SafeParcelWriter.writeString(r4, 3, getAdsResponse(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @NonNull
    public final JSONObject zza() {
        JSONObject r3 = new JSONObject();
        String r4 = this.zza;     // Catch: JSONException -> L10
        if (r4 == null) goto L6;
        r3.put("adTagUrl", r4);     // Catch: JSONException -> L10
    L6:
        String r5 = this.zzb;     // Catch: JSONException -> L10
        if (r5 == null) goto L9;
        r3.put("adsResponse", r5);     // Catch: JSONException -> L10
    L9:
        return r3;
    }
}
