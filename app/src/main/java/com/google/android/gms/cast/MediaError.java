package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "MediaErrorCreator")
@SafeParcelable.Reserved({1})
public class MediaError extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<MediaError> CREATOR = null;

    @NonNull
    public static final String ERROR_REASON_APP_ERROR = "APP_ERROR";

    @NonNull
    public static final String ERROR_REASON_AUTHENTICATION_EXPIRED = "AUTHENTICATION_EXPIRED";

    @NonNull
    public static final String ERROR_REASON_CONCURRENT_STREAM_LIMIT = "CONCURRENT_STREAM_LIMIT";

    @NonNull
    public static final String ERROR_REASON_CONTENT_ALREADY_PLAYING = "CONTENT_ALREADY_PLAYING";

    @NonNull
    public static final String ERROR_REASON_CONTENT_FILTERED = "CONTENT_FILTERED";

    @NonNull
    public static final String ERROR_REASON_DUPLICATE_REQUEST_ID = "DUPLICATE_REQUEST_ID";

    @NonNull
    public static final String ERROR_REASON_END_OF_QUEUE = "END_OF_QUEUE";

    @NonNull
    public static final String ERROR_REASON_GENERIC_LOAD_ERROR = "GENERIC_LOAD_ERROR";

    @NonNull
    public static final String ERROR_REASON_INVALID_COMMAND = "INVALID_COMMAND";

    @NonNull
    public static final String ERROR_REASON_INVALID_MEDIA_SESSION_ID = "INVALID_MEDIA_SESSION_ID";

    @NonNull
    public static final String ERROR_REASON_INVALID_PARAMS = "INVALID_PARAMS";

    @NonNull
    public static final String ERROR_REASON_INVALID_REQUEST = "INVALID_REQUEST";

    @NonNull
    public static final String ERROR_REASON_LANGUAGE_NOT_SUPPORTED = "LANGUAGE_NOT_SUPPORTED";

    @NonNull
    public static final String ERROR_REASON_NOT_AVAILABLE_IN_REGION = "NOT_AVAILABLE_IN_REGION";

    @NonNull
    public static final String ERROR_REASON_NOT_SUPPORTED = "NOT_SUPPORTED";

    @NonNull
    public static final String ERROR_REASON_PARENTAL_CONTROL_RESTRICTED = "PARENTAL_CONTROL_RESTRICTED";

    @NonNull
    public static final String ERROR_REASON_PREMIUM_ACCOUNT_REQUIRED = "PREMIUM_ACCOUNT_REQUIRED";

    @NonNull
    public static final String ERROR_REASON_SKIP_LIMIT_REACHED = "SKIP_LIMIT_REACHED";

    @NonNull
    public static final String ERROR_REASON_VIDEO_DEVICE_REQUIRED = "VIDEO_DEVICE_REQUIRED";

    @NonNull
    public static final String ERROR_TYPE_ERROR = "ERROR";

    @NonNull
    public static final String ERROR_TYPE_INVALID_PLAYER_STATE = "INVALID_PLAYER_STATE";

    @NonNull
    public static final String ERROR_TYPE_INVALID_REQUEST = "INVALID_REQUEST";

    @NonNull
    public static final String ERROR_TYPE_LOAD_CANCELLED = "LOAD_CANCELLED";

    @NonNull
    public static final String ERROR_TYPE_LOAD_FAILED = "LOAD_FAILED";

    @Nullable
    @SafeParcelable.Field(id = 6)
    String zza;

    @Nullable
    @SafeParcelable.Field(getter = "getType", id = 2)
    private String zzb;

    @SafeParcelable.Field(getter = "getRequestId", id = 3)
    private long zzc;

    @Nullable
    @DetailedErrorCode
    @SafeParcelable.Field(getter = "getDetailedErrorCode", id = 4)
    private final Integer zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getReason", id = 5)
    private final String zze;

    @Nullable
    private final JSONObject zzf;

    public static class Builder {

        @Nullable
        private Integer zza;
        private long zzb;

        @Nullable
        private String zzc;

        @Nullable
        private JSONObject zzd;

        @Nullable
        private String zze;

        public Builder() {
            this.zze = MediaError.ERROR_TYPE_ERROR;
        }

        @NonNull
        public MediaError build() {
            String r3 = this.zze;
            if (r3 != null) goto L6;
            r3 = MediaError.ERROR_TYPE_ERROR;
        L6:
            return new MediaError(r3, this.zzb, this.zza, this.zzc, this.zzd);
        }

        @NonNull
        public Builder setCustomData(@Nullable JSONObject r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        public Builder setDetailedErrorCode(@Nullable Integer r3) {
            this.zza = r3;
            return this;
        }

        @NonNull
        public Builder setReason(@Nullable String r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        @KeepForSdk
        public Builder setRequestId(long r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setType(@Nullable String r3) {
            this.zze = r3;
            return this;
        }
    }

    public @interface DetailedErrorCode {
        public static final int APP = 900;
        public static final int BREAK_CLIP_LOADING_ERROR = 901;
        public static final int BREAK_SEEK_INTERCEPTOR_ERROR = 902;
        public static final int DASH_INVALID_SEGMENT_INFO = 423;
        public static final int DASH_MANIFEST_NO_MIMETYPE = 422;
        public static final int DASH_MANIFEST_NO_PERIODS = 421;
        public static final int DASH_MANIFEST_UNKNOWN = 420;
        public static final int DASH_NETWORK = 321;
        public static final int DASH_NO_INIT = 322;
        public static final int GENERIC = 999;
        public static final int HLS_MANIFEST_MASTER = 411;
        public static final int HLS_MANIFEST_PLAYLIST = 412;
        public static final int HLS_NETWORK_INVALID_SEGMENT = 315;
        public static final int HLS_NETWORK_KEY_LOAD = 314;
        public static final int HLS_NETWORK_MASTER_PLAYLIST = 311;
        public static final int HLS_NETWORK_NO_KEY_RESPONSE = 313;
        public static final int HLS_NETWORK_PLAYLIST = 312;
        public static final int HLS_SEGMENT_PARSING = 316;
        public static final int IMAGE_ERROR = 903;
        public static final int LOAD_FAILED = 905;
        public static final int LOAD_INTERRUPTED = 904;
        public static final int MANIFEST_UNKNOWN = 400;
        public static final int MEDIAKEYS_NETWORK = 201;
        public static final int MEDIAKEYS_UNKNOWN = 200;
        public static final int MEDIAKEYS_UNSUPPORTED = 202;
        public static final int MEDIAKEYS_WEBCRYPTO = 203;
        public static final int MEDIA_ABORTED = 101;
        public static final int MEDIA_DECODE = 102;
        public static final int MEDIA_ERROR_MESSAGE = 906;
        public static final int MEDIA_NETWORK = 103;
        public static final int MEDIA_SRC_NOT_SUPPORTED = 104;
        public static final int MEDIA_UNKNOWN = 100;
        public static final int NETWORK_UNKNOWN = 300;
        public static final int SEGMENT_NETWORK = 301;
        public static final int SEGMENT_UNKNOWN = 500;
        public static final int SMOOTH_MANIFEST = 431;
        public static final int SMOOTH_NETWORK = 331;
        public static final int SMOOTH_NO_MEDIA_DATA = 332;
        public static final int SOURCE_BUFFER_FAILURE = 110;
        public static final int TEXT_UNKNOWN = 600;
    }

    static {
        CREATOR = new zzbx();
    }

    @KeepForSdk
    public MediaError(@Nullable String r3, long r4, @Nullable Integer r5, @Nullable String r6, @Nullable JSONObject r7) {
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
    }

    @NonNull
    public static MediaError zza(@NonNull JSONObject r9) {
        String r3 = r9.optString("type", ERROR_TYPE_ERROR);
        long r4 = r9.optLong("requestId");
        JSONObject r5 = null;
        if (r9.has("detailedErrorCode") == false) goto L5;
        Integer r6 = Integer.valueOf(r9.optInt("detailedErrorCode"));
    L6:
        String r7 = CastUtils.optStringOrNull(r9, "reason");
        if (r9.has("customData") == false) goto L10;
        r5 = r9.optJSONObject("customData");
    L10:
        return new MediaError(r3, r4, r6, r7, r5);
    L5:
        r6 = null;
        goto L6
    }

    @Nullable
    public JSONObject getCustomData() {
        return this.zzf;
    }

    @Nullable
    public Integer getDetailedErrorCode() {
        return this.zzd;
    }

    @Nullable
    public String getReason() {
        return this.zze;
    }

    @KeepForSdk
    public long getRequestId() {
        return this.zzc;
    }

    @Nullable
    public String getType() {
        return this.zzb;
    }

    @KeepForSdk
    public void setRequestId(long r3) {
        this.zzc = r3;
    }

    @KeepForSdk
    public void setType(@Nullable String r3) {
        this.zzb = r3;
    }

    @NonNull
    @KeepForSdk
    public JSONObject toJson() {
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L7
        r3.put("requestId", this.zzc);     // Catch: JSONException -> L7
        r3.putOpt("detailedErrorCode", this.zzd);     // Catch: JSONException -> L7
        r3.putOpt("reason", this.zze);     // Catch: JSONException -> L7
        r3.put("customData", this.zzf);     // Catch: JSONException -> L7
        String r4 = this.zzb;     // Catch: JSONException -> L7
        if (r4 != null) goto L5;
        r4 = ERROR_TYPE_ERROR;
    L5:
        r3.putOpt("type", r4);     // Catch: JSONException -> L7
        return r3;
    L8:
        return new JSONObject();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r6, int r7) {
        JSONObject r8 = this.zzf;
        if (r8 != null) goto L5;
        String r9 = null;
    L6:
        this.zza = r9;
        int r10 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeString(r6, 2, getType(), false);
        SafeParcelWriter.writeLong(r6, 3, getRequestId());
        SafeParcelWriter.writeIntegerObject(r6, 4, getDetailedErrorCode(), false);
        SafeParcelWriter.writeString(r6, 5, getReason(), false);
        SafeParcelWriter.writeString(r6, 6, this.zza, false);
        SafeParcelWriter.finishObjectHeader(r6, r10);
        return;
    L5:
        r9 = r8.toString();
        goto L6
    }
}
