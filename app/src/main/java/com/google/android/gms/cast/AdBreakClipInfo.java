package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Locale;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "AdBreakClipInfoCreator")
@SafeParcelable.Reserved({1})
public class AdBreakClipInfo extends AbstractSafeParcelable {
    public static final long AD_BREAK_CLIP_NOT_SKIPPABLE = -1;

    @NonNull
    public static final Parcelable.Creator<AdBreakClipInfo> CREATOR = null;

    @SafeParcelable.Field(getter = "getId", id = 2)
    private final String zza;

    @Nullable
    @SafeParcelable.Field(getter = "getTitle", id = 3)
    private final String zzb;

    @SafeParcelable.Field(getter = "getDurationInMs", id = 4)
    private final long zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getContentUrl", id = 5)
    private final String zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getMimeType", id = 6)
    private final String zze;

    @Nullable
    @SafeParcelable.Field(getter = "getClickThroughUrl", id = 7)
    private final String zzf;

    @Nullable
    @SafeParcelable.Field(getter = "getCustomDataAsString", id = 8)
    private String zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getContentId", id = 9)
    private final String zzh;

    @Nullable
    @SafeParcelable.Field(getter = "getImageUrl", id = 10)
    private final String zzi;

    @SafeParcelable.Field(getter = "getWhenSkippableInMs", id = 11)
    private final long zzj;

    @Nullable
    @HlsSegmentFormat
    @SafeParcelable.Field(getter = "getHlsSegmentFormat", id = 12)
    private final String zzk;

    @Nullable
    @SafeParcelable.Field(getter = "getVastAdsRequest", id = 13)
    private final VastAdsRequest zzl;
    private JSONObject zzm;

    public static class Builder {
        private final String zza;
        private String zzb;
        private long zzc;
        private String zzd;
        private String zze;
        private String zzf;
        private String zzg;
        private String zzh;
        private String zzi;
        private long zzj;

        @HlsSegmentFormat
        private String zzk;
        private VastAdsRequest zzl;

        public Builder(@NonNull String r3) {
            this.zzj = -1;
            this.zza = r3;
        }

        @NonNull
        public AdBreakClipInfo build() {
            return new AdBreakClipInfo(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl);
        }

        @NonNull
        public Builder setClickThroughUrl(@NonNull String r3) {
            this.zzf = r3;
            return this;
        }

        @NonNull
        public Builder setContentId(@NonNull String r3) {
            this.zzh = r3;
            return this;
        }

        @NonNull
        public Builder setContentUrl(@NonNull String r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        public Builder setCustomDataJsonString(@NonNull String r3) {
            this.zzg = r3;
            return this;
        }

        @NonNull
        public Builder setDurationInMs(long r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setHlsSegmentFormat(@NonNull String r3) {
            this.zzk = r3;
            return this;
        }

        @NonNull
        public Builder setImageUrl(@NonNull String r3) {
            this.zzi = r3;
            return this;
        }

        @NonNull
        public Builder setMimeType(@NonNull String r3) {
            this.zze = r3;
            return this;
        }

        @NonNull
        public Builder setTitle(@NonNull String r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setVastAdsRequest(@NonNull VastAdsRequest r3) {
            this.zzl = r3;
            return this;
        }

        @NonNull
        public Builder setWhenSkippableInMs(long r3) {
            this.zzj = r3;
            return this;
        }
    }

    static {
        CREATOR = new zza();
    }

    @SafeParcelable.Constructor
    AdBreakClipInfo(@SafeParcelable.Param(id = 2) String r3, @Nullable @SafeParcelable.Param(id = 3) String r4, @SafeParcelable.Param(id = 4) long r5, @Nullable @SafeParcelable.Param(id = 5) String r6, @Nullable @SafeParcelable.Param(id = 6) String r7, @Nullable @SafeParcelable.Param(id = 7) String r8, @Nullable @SafeParcelable.Param(id = 8) String r9, @Nullable @SafeParcelable.Param(id = 9) String r10, @Nullable @SafeParcelable.Param(id = 10) String r11, @SafeParcelable.Param(id = 11) long r12, @Nullable @HlsSegmentFormat @SafeParcelable.Param(id = 12) String r13, @Nullable @SafeParcelable.Param(id = 13) VastAdsRequest r14) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r11;
        this.zzj = r12;
        this.zzk = r13;
        this.zzl = r14;
        if (TextUtils.isEmpty(r9) == false) goto L11;
        this.zzm = new JSONObject();
        return;
    L11:
        this.zzm = new JSONObject(this.zzg);     // Catch: JSONException -> L6
        return;
    L6:
        e = move-exception;
        Log.w("AdBreakClipInfo", String.format(Locale.ROOT, "Error creating AdBreakClipInfo: %s", new Object[]{e.getMessage()}));
        this.zzg = null;
        this.zzm = new JSONObject();
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof AdBreakClipInfo) == true) goto L8;
        return false;
    L8:
        AdBreakClipInfo r9 = (AdBreakClipInfo) r8;
        if (CastUtils.zze(this.zza, r9.zza) == true) goto L11;
    L33:
        return false;
    L11:
        if (CastUtils.zze(this.zzb, r9.zzb) == false) goto L33;
        if (this.zzc != r9.zzc) goto L33;
        if (CastUtils.zze(this.zzd, r9.zzd) == false) goto L33;
        if (CastUtils.zze(this.zze, r9.zze) == false) goto L33;
        if (CastUtils.zze(this.zzf, r9.zzf) == false) goto L33;
        if (CastUtils.zze(this.zzg, r9.zzg) == false) goto L33;
        if (CastUtils.zze(this.zzh, r9.zzh) == false) goto L33;
        if (CastUtils.zze(this.zzi, r9.zzi) == false) goto L33;
        if (this.zzj != r9.zzj) goto L33;
        if (CastUtils.zze(this.zzk, r9.zzk) == false) goto L33;
        if (CastUtils.zze(this.zzl, r9.zzl) == false) goto L33;
        return true;
    }

    @Nullable
    public String getClickThroughUrl() {
        return this.zzf;
    }

    @Nullable
    public String getContentId() {
        return this.zzh;
    }

    @Nullable
    public String getContentUrl() {
        return this.zzd;
    }

    @Nullable
    public JSONObject getCustomData() {
        return this.zzm;
    }

    public long getDurationInMs() {
        return this.zzc;
    }

    @Nullable
    public String getHlsSegmentFormat() {
        return this.zzk;
    }

    @NonNull
    public String getId() {
        return this.zza;
    }

    @Nullable
    public String getImageUrl() {
        return this.zzi;
    }

    @Nullable
    public String getMimeType() {
        return this.zze;
    }

    @Nullable
    public String getTitle() {
        return this.zzb;
    }

    @Nullable
    public VastAdsRequest getVastAdsRequest() {
        return this.zzl;
    }

    public long getWhenSkippableInMs() {
        return this.zzj;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb, Long.valueOf(this.zzc), this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, Long.valueOf(this.zzj), this.zzk, this.zzl});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r7, int r8) {
        int r3 = SafeParcelWriter.beginObjectHeader(r7);
        SafeParcelWriter.writeString(r7, 2, getId(), false);
        SafeParcelWriter.writeString(r7, 3, getTitle(), false);
        SafeParcelWriter.writeLong(r7, 4, getDurationInMs());
        SafeParcelWriter.writeString(r7, 5, getContentUrl(), false);
        SafeParcelWriter.writeString(r7, 6, getMimeType(), false);
        SafeParcelWriter.writeString(r7, 7, getClickThroughUrl(), false);
        SafeParcelWriter.writeString(r7, 8, this.zzg, false);
        SafeParcelWriter.writeString(r7, 9, getContentId(), false);
        SafeParcelWriter.writeString(r7, 10, getImageUrl(), false);
        SafeParcelWriter.writeLong(r7, 11, getWhenSkippableInMs());
        SafeParcelWriter.writeString(r7, 12, getHlsSegmentFormat(), false);
        SafeParcelWriter.writeParcelable(r7, 13, getVastAdsRequest(), r8, false);
        SafeParcelWriter.finishObjectHeader(r7, r3);
    }

    @NonNull
    public final JSONObject zza() {
        JSONObject r3 = new JSONObject();
        r3.put("id", this.zza);     // Catch: JSONException -> L34
        r3.put(TypedValues.TransitionType.S_DURATION, CastUtils.millisecToSec(this.zzc));     // Catch: JSONException -> L34
        long r4 = this.zzj;     // Catch: JSONException -> L34
        if (r4 == (-1)) goto L6;
        r3.put("whenSkippable", CastUtils.millisecToSec(r4));     // Catch: JSONException -> L34
    L6:
        String r5 = this.zzh;     // Catch: JSONException -> L34
        if (r5 == null) goto L9;
        r3.put("contentId", r5);     // Catch: JSONException -> L34
    L9:
        String r6 = this.zze;     // Catch: JSONException -> L34
        if (r6 == null) goto L12;
        r3.put(DataTypes.OBJ_CONTENT_TYPE, r6);     // Catch: JSONException -> L34
    L12:
        String r7 = this.zzb;     // Catch: JSONException -> L34
        if (r7 == null) goto L15;
        r3.put("title", r7);     // Catch: JSONException -> L34
    L15:
        String r8 = this.zzd;     // Catch: JSONException -> L34
        if (r8 == null) goto L18;
        r3.put("contentUrl", r8);     // Catch: JSONException -> L34
    L18:
        String r9 = this.zzf;     // Catch: JSONException -> L34
        if (r9 == null) goto L21;
        r3.put("clickThroughUrl", r9);     // Catch: JSONException -> L34
    L21:
        JSONObject r10 = this.zzm;     // Catch: JSONException -> L34
        if (r10 == null) goto L24;
        r3.put("customData", r10);     // Catch: JSONException -> L34
    L24:
        String r11 = this.zzi;     // Catch: JSONException -> L34
        if (r11 == null) goto L27;
        r3.put("posterUrl", r11);     // Catch: JSONException -> L34
    L27:
        String r12 = this.zzk;     // Catch: JSONException -> L34
        if (r12 == null) goto L30;
        r3.put("hlsSegmentFormat", r12);     // Catch: JSONException -> L34
    L30:
        VastAdsRequest r13 = this.zzl;     // Catch: JSONException -> L34
        if (r13 == null) goto L33;
        r3.put("vastAdsRequest", r13.zza());     // Catch: JSONException -> L34
    L33:
        return r3;
    }
}
