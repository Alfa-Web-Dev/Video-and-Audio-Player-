package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.JsonUtils;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "MediaLoadRequestDataCreator")
@SafeParcelable.Reserved({1})
public class MediaLoadRequestData extends AbstractSafeParcelable implements RequestData {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<MediaLoadRequestData> CREATOR = null;
    public static final double PLAYBACK_RATE_MAX = 2.0d;
    public static final double PLAYBACK_RATE_MIN = 0.5d;
    public static final long PLAY_POSITION_UNASSIGNED = -1;
    private static final Logger zzb = null;

    @Nullable
    @SafeParcelable.Field(id = 8)
    String zza;

    @Nullable
    @SafeParcelable.Field(getter = "getMediaInfo", id = 2)
    private final MediaInfo zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getQueueData", id = 3)
    private final MediaQueueData zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getAutoplay", id = 4)
    private final Boolean zze;

    @SafeParcelable.Field(getter = "getCurrentTime", id = 5)
    private final long zzf;

    @SafeParcelable.Field(getter = "getPlaybackRate", id = 6)
    private final double zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getActiveTrackIds", id = 7)
    private final long[] zzh;

    @Nullable
    private final JSONObject zzi;

    @Nullable
    @SafeParcelable.Field(getter = "getCredentials", id = 9)
    private final String zzj;

    @Nullable
    @SafeParcelable.Field(getter = "getCredentialsType", id = 10)
    private final String zzk;

    @Nullable
    @SafeParcelable.Field(getter = "getAtvCredentials", id = 11)
    private final String zzl;

    @Nullable
    @SafeParcelable.Field(getter = "getAtvCredentialsType", id = 12)
    private final String zzm;

    @SafeParcelable.Field(getter = "getRequestId", id = 13)
    private long zzn;

    public static class Builder {

        @Nullable
        private MediaInfo zza;

        @Nullable
        private MediaQueueData zzb;

        @Nullable
        private Boolean zzc;
        private long zzd;
        private double zze;

        @Nullable
        private long[] zzf;

        @Nullable
        private JSONObject zzg;

        @Nullable
        private String zzh;

        @Nullable
        private String zzi;

        @Nullable
        private String zzj;

        @Nullable
        private String zzk;
        private long zzl;

        public Builder() {
            this.zzc = Boolean.TRUE;
            this.zzd = -1;
            this.zze = 1.0d;
        }

        @NonNull
        public MediaLoadRequestData build() {
            return new MediaLoadRequestData(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, null);
        }

        @NonNull
        public Builder setActiveTrackIds(@Nullable long[] r3) {
            this.zzf = r3;
            return this;
        }

        @NonNull
        public Builder setAtvCredentials(@Nullable String r3) {
            this.zzj = r3;
            return this;
        }

        @NonNull
        public Builder setAtvCredentialsType(@Nullable String r3) {
            this.zzk = r3;
            return this;
        }

        @NonNull
        public Builder setAutoplay(@Nullable Boolean r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setCredentials(@Nullable String r3) {
            this.zzh = r3;
            return this;
        }

        @NonNull
        public Builder setCredentialsType(@Nullable String r3) {
            this.zzi = r3;
            return this;
        }

        @NonNull
        public Builder setCurrentTime(long r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        public Builder setCustomData(@Nullable JSONObject r3) {
            this.zzg = r3;
            return this;
        }

        @NonNull
        public Builder setMediaInfo(@Nullable MediaInfo r3) {
            this.zza = r3;
            return this;
        }

        @NonNull
        public Builder setPlaybackRate(double r3) {
            if (Double.compare(r3, 2.0d) > 0) goto L9;
            if (Double.compare(r3, 0.5d) < 0) goto L9;
            this.zze = r3;
            return this;
        L9:
            throw new IllegalArgumentException("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
        }

        @NonNull
        public Builder setQueueData(@Nullable MediaQueueData r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        public final Builder zza(long r3) {
            this.zzl = r3;
            return this;
        }

        public Builder(@NonNull MediaLoadRequestData r3) {
            this.zzc = Boolean.TRUE;
            this.zzd = -1;
            this.zze = 1.0d;
            this.zza = r3.getMediaInfo();
            this.zzb = r3.getQueueData();
            this.zzc = r3.getAutoplay();
            this.zzd = r3.getCurrentTime();
            this.zze = r3.getPlaybackRate();
            this.zzf = r3.getActiveTrackIds();
            this.zzg = r3.getCustomData();
            this.zzh = r3.getCredentials();
            this.zzi = r3.getCredentialsType();
            this.zzj = r3.zza();
            this.zzk = r3.zzb();
            this.zzl = r3.getRequestId();
        }
    }

    static {
        zzb = new Logger("MediaLoadRequestData");
        CREATOR = new zzcc();
    }

    /* synthetic */ MediaLoadRequestData(MediaInfo r3, MediaQueueData r4, Boolean r5, long r6, double r7, long[] r8, JSONObject r9, String r10, String r11, String r12, String r13, long r14, zzcb r16) {
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    }

    @NonNull
    @KeepForSdk
    public static MediaLoadRequestData fromJson(@NonNull JSONObject r7) {
        Builder r4 = new Builder();
        if (r7.has("media") == false) goto L7;
        r4.setMediaInfo(new MediaInfo(r7.getJSONObject("media")));     // Catch: JSONException -> L26
    L7:
        if (r7.has("queueData") == false) goto L10;
        MediaQueueData.Builder r3 = new MediaQueueData.Builder();     // Catch: JSONException -> L26
        r3.zza(r7.getJSONObject("queueData"));     // Catch: JSONException -> L26
        r4.setQueueData(r3.build());     // Catch: JSONException -> L26
    L10:
        if (r7.has("autoplay") == false) goto L12;
        r4.setAutoplay(Boolean.valueOf(r7.getBoolean("autoplay")));     // Catch: JSONException -> L26
    L14:
        if (r7.has("currentTime") == false) goto L16;
        r4.setCurrentTime(CastUtils.secToMillisec(r7.getDouble("currentTime")));     // Catch: JSONException -> L26
    L17:
        r4.setPlaybackRate(r7.optDouble("playbackRate", 1.0d));     // Catch: JSONException -> L26
        r4.setCredentials(CastUtils.optStringOrNull(r7, "credentials"));     // Catch: JSONException -> L26
        r4.setCredentialsType(CastUtils.optStringOrNull(r7, "credentialsType"));     // Catch: JSONException -> L26
        r4.setAtvCredentials(CastUtils.optStringOrNull(r7, "atvCredentials"));     // Catch: JSONException -> L26
        r4.setAtvCredentialsType(CastUtils.optStringOrNull(r7, "atvCredentialsType"));     // Catch: JSONException -> L26
        r4.zza(r7.optLong("requestId"));     // Catch: JSONException -> L26
        JSONArray r5 = r7.optJSONArray("activeTrackIds");     // Catch: JSONException -> L26
        if (r5 == null) goto L24;
        long[] r6 = new long[r5.length()];     // Catch: JSONException -> L26
        int r8 = 0;
    L21:
        if (r8 >= r5.length()) goto L23;
        r6[r8] = r5.getLong(r8);     // Catch: JSONException -> L26
        r8 = r8 + 1;     // Catch: JSONException -> L26
        goto L21
    L23:
        r4.setActiveTrackIds(r6);     // Catch: JSONException -> L26
    L24:
        r4.setCustomData(r7.optJSONObject("customData"));     // Catch: JSONException -> L26
        return r4.build();
    L16:
        r4.setCurrentTime(-1);     // Catch: JSONException -> L26
        goto L17
    L12:
        r4.setAutoplay(null);     // Catch: JSONException -> L26
    L27:
        return r4.build();
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof MediaLoadRequestData) == true) goto L8;
        return false;
    L8:
        MediaLoadRequestData r9 = (MediaLoadRequestData) r8;
        if (JsonUtils.areJsonValuesEquivalent(this.zzi, r9.zzi) == true) goto L12;
        return false;
    L12:
        if (Objects.equal(this.zzc, r9.zzc) == true) goto L14;
    L34:
        return false;
    L14:
        if (Objects.equal(this.zzd, r9.zzd) == false) goto L34;
        if (Objects.equal(this.zze, r9.zze) == false) goto L34;
        if (this.zzf != r9.zzf) goto L34;
        if (this.zzg != r9.zzg) goto L34;
        if (Arrays.equals(this.zzh, r9.zzh) == false) goto L34;
        if (Objects.equal(this.zzj, r9.zzj) == false) goto L34;
        if (Objects.equal(this.zzk, r9.zzk) == false) goto L34;
        if (Objects.equal(this.zzl, r9.zzl) == false) goto L34;
        if (Objects.equal(this.zzm, r9.zzm) == false) goto L34;
        if (this.zzn != r9.zzn) goto L34;
        return true;
    }

    @Nullable
    public long[] getActiveTrackIds() {
        return this.zzh;
    }

    @Nullable
    public Boolean getAutoplay() {
        return this.zze;
    }

    @Nullable
    public String getCredentials() {
        return this.zzj;
    }

    @Nullable
    public String getCredentialsType() {
        return this.zzk;
    }

    public long getCurrentTime() {
        return this.zzf;
    }

    @Override // com.google.android.gms.cast.RequestData
    @Nullable
    public JSONObject getCustomData() {
        return this.zzi;
    }

    @Nullable
    public MediaInfo getMediaInfo() {
        return this.zzc;
    }

    public double getPlaybackRate() {
        return this.zzg;
    }

    @Nullable
    public MediaQueueData getQueueData() {
        return this.zzd;
    }

    @Override // com.google.android.gms.cast.RequestData
    @KeepForSdk
    public long getRequestId() {
        return this.zzn;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zzc, this.zzd, this.zze, Long.valueOf(this.zzf), Double.valueOf(this.zzg), this.zzh, String.valueOf(this.zzi), this.zzj, this.zzk, this.zzl, this.zzm, Long.valueOf(this.zzn)});
    }

    @KeepForSdk
    public void setRequestId(long r3) {
        this.zzn = r3;
    }

    @NonNull
    @KeepForSdk
    public JSONObject toJson() {
        JSONObject r3 = new JSONObject();
        MediaInfo r4 = this.zzc;     // Catch: JSONException -> L6
        if (r4 == null) goto L8;
        r3.put("media", r4.zza());     // Catch: JSONException -> L6
    L8:
        MediaQueueData r5 = this.zzd;     // Catch: JSONException -> L6
        if (r5 == null) goto L11;
        r3.put("queueData", r5.zza());     // Catch: JSONException -> L6
    L11:
        r3.putOpt("autoplay", this.zze);     // Catch: JSONException -> L6
        long r6 = this.zzf;     // Catch: JSONException -> L6
        if (r6 == (-1)) goto L14;
        r3.put("currentTime", CastUtils.millisecToSec(r6));     // Catch: JSONException -> L6
    L14:
        r3.put("playbackRate", this.zzg);     // Catch: JSONException -> L6
        r3.putOpt("credentials", this.zzj);     // Catch: JSONException -> L6
        r3.putOpt("credentialsType", this.zzk);     // Catch: JSONException -> L6
        r3.putOpt("atvCredentials", this.zzl);     // Catch: JSONException -> L6
        r3.putOpt("atvCredentialsType", this.zzm);     // Catch: JSONException -> L6
        if (this.zzh == null) goto L21;
        JSONArray r7 = new JSONArray();     // Catch: JSONException -> L6
        int r8 = 0;
    L17:
        long[] r9 = this.zzh;     // Catch: JSONException -> L6
        if (r8 >= r9.length) goto L20;
        r7.put(r8, r9[r8]);     // Catch: JSONException -> L6
        r8 = r8 + 1;     // Catch: JSONException -> L6
        goto L17
    L20:
        r3.put("activeTrackIds", r7);     // Catch: JSONException -> L6
    L21:
        r3.putOpt("customData", this.zzi);     // Catch: JSONException -> L6
        r3.put("requestId", this.zzn);     // Catch: JSONException -> L6
        return r3;
    L6:
        e = move-exception;
        zzb.e("Error transforming MediaLoadRequestData into JSONObject", new Object[]{e});
        return new JSONObject();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        JSONObject r3 = this.zzi;
        if (r3 != null) goto L5;
        String r4 = null;
    L6:
        this.zza = r4;
        int r7 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, getMediaInfo(), r6, false);
        SafeParcelWriter.writeParcelable(r5, 3, getQueueData(), r6, false);
        SafeParcelWriter.writeBooleanObject(r5, 4, getAutoplay(), false);
        SafeParcelWriter.writeLong(r5, 5, getCurrentTime());
        SafeParcelWriter.writeDouble(r5, 6, getPlaybackRate());
        SafeParcelWriter.writeLongArray(r5, 7, getActiveTrackIds(), false);
        SafeParcelWriter.writeString(r5, 8, this.zza, false);
        SafeParcelWriter.writeString(r5, 9, getCredentials(), false);
        SafeParcelWriter.writeString(r5, 10, getCredentialsType(), false);
        SafeParcelWriter.writeString(r5, 11, this.zzl, false);
        SafeParcelWriter.writeString(r5, 12, this.zzm, false);
        SafeParcelWriter.writeLong(r5, 13, getRequestId());
        SafeParcelWriter.finishObjectHeader(r5, r7);
        return;
    L5:
        r4 = r3.toString();
        goto L6
    }

    @Nullable
    public final String zza() {
        return this.zzl;
    }

    @Nullable
    public final String zzb() {
        return this.zzm;
    }

    @SafeParcelable.Constructor
    MediaLoadRequestData(@Nullable @SafeParcelable.Param(id = 2) MediaInfo r17, @Nullable @SafeParcelable.Param(id = 3) MediaQueueData r18, @Nullable @SafeParcelable.Param(id = 4) Boolean r19, @SafeParcelable.Param(id = 5) long r20, @SafeParcelable.Param(id = 6) double r22, @Nullable @SafeParcelable.Param(id = 7) long[] r24, @Nullable @SafeParcelable.Param(id = 8) String r25, @Nullable @SafeParcelable.Param(id = 9) String r26, @Nullable @SafeParcelable.Param(id = 10) String r27, @Nullable @SafeParcelable.Param(id = 11) String r28, @Nullable @SafeParcelable.Param(id = 12) String r29, @SafeParcelable.Param(id = 13) long r30) {
        this(r17, r18, r19, r20, r22, r24, CastUtils.jsonStringToJsonObject(r25), r26, r27, r28, r29, r30);
    }

    private MediaLoadRequestData(@Nullable MediaInfo r3, @Nullable MediaQueueData r4, @Nullable Boolean r5, long r6, double r7, @Nullable long[] r8, @Nullable JSONObject r9, @Nullable String r10, @Nullable String r11, @Nullable String r12, @Nullable String r13, long r14) {
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
        this.zzk = r11;
        this.zzl = r12;
        this.zzm = r13;
        this.zzn = r14;
    }
}
