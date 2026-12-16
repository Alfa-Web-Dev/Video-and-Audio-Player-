package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.JsonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "SessionStateCreator")
@SafeParcelable.Reserved({1})
public class SessionState extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SessionState> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(id = 3)
    String zza;

    @Nullable
    @SafeParcelable.Field(getter = "getLoadRequestData", id = 2)
    private final MediaLoadRequestData zzb;

    @Nullable
    private final JSONObject zzc;

    public static class Builder {

        @Nullable
        private MediaLoadRequestData zza;

        @Nullable
        private JSONObject zzb;

        public Builder() {
        }

        @NonNull
        public SessionState build() {
            return new SessionState(this.zza, this.zzb);
        }

        @NonNull
        public Builder setCustomData(@Nullable JSONObject r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setLoadRequestData(@Nullable MediaLoadRequestData r3) {
            this.zza = r3;
            return this;
        }
    }

    static {
        CREATOR = new zzdr();
    }

    SessionState(@Nullable MediaLoadRequestData r3, @Nullable JSONObject r4) {
        this.zzb = r3;
        this.zzc = r4;
    }

    @NonNull
    @KeepForSdk
    public static SessionState fromJson(@NonNull JSONObject r3) {
        JSONObject r4 = r3.optJSONObject("loadRequestData");
        if (r4 == null) goto L5;
        MediaLoadRequestData r5 = MediaLoadRequestData.fromJson(r4);
    L7:
        return new SessionState(r5, r3.optJSONObject("customData"));
    L5:
        r5 = null;
        goto L7
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof SessionState) == true) goto L8;
        return false;
    L8:
        SessionState r5 = (SessionState) r4;
        if (JsonUtils.areJsonValuesEquivalent(this.zzc, r5.zzc) == true) goto L12;
        return false;
    L12:
        return Objects.equal(this.zzb, r5.zzb);
    }

    @Nullable
    public JSONObject getCustomData() {
        return this.zzc;
    }

    @Nullable
    public MediaLoadRequestData getLoadRequestData() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zzb, String.valueOf(this.zzc)});
    }

    @Nullable
    @KeepForSdk
    public JSONObject toJson() {
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L7
        MediaLoadRequestData r4 = this.zzb;     // Catch: JSONException -> L7
        if (r4 == null) goto L5;
        r3.put("loadRequestData", r4.toJson());     // Catch: JSONException -> L7
    L5:
        r3.put("customData", this.zzc);     // Catch: JSONException -> L7
        return r3;
    L7:
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        JSONObject r3 = this.zzc;
        if (r3 != null) goto L5;
        String r4 = null;
    L6:
        this.zza = r4;
        int r7 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, getLoadRequestData(), r6, false);
        SafeParcelWriter.writeString(r5, 3, this.zza, false);
        SafeParcelWriter.finishObjectHeader(r5, r7);
        return;
    L5:
        r4 = r3.toString();
        goto L6
    }
}
