package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.internal.cast.zzfe;
import com.google.android.gms.internal.cast.zzfh;
import com.rareprob.adsengine.ListAdTypeShortCode;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "MediaInfoCreator")
@SafeParcelable.Reserved({1})
public class MediaInfo extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<MediaInfo> CREATOR = null;
    public static final int STREAM_TYPE_BUFFERED = 1;
    public static final int STREAM_TYPE_INVALID = -1;
    public static final int STREAM_TYPE_LIVE = 2;
    public static final int STREAM_TYPE_NONE = 0;
    public static final long UNKNOWN_DURATION = -1;
    public static final long UNKNOWN_START_ABSOLUTE_TIME = -1;
    public static final long zza = 0;

    @Nullable
    @SafeParcelable.Field(id = 9)
    String zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getContentId", id = 2)
    private String zzc;

    @SafeParcelable.Field(getter = "getStreamType", id = 3)
    private int zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getContentType", id = 4)
    private String zze;

    @Nullable
    @SafeParcelable.Field(getter = "getMetadata", id = 5)
    private MediaMetadata zzf;

    @SafeParcelable.Field(getter = "getStreamDuration", id = 6)
    private long zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getMediaTracks", id = 7)
    private List zzh;

    @Nullable
    @SafeParcelable.Field(getter = "getTextTrackStyle", id = 8)
    private TextTrackStyle zzi;

    @Nullable
    @SafeParcelable.Field(getter = "getAdBreaks", id = 10)
    private List zzj;

    @Nullable
    @SafeParcelable.Field(getter = "getAdBreakClips", id = 11)
    private List zzk;

    @Nullable
    @SafeParcelable.Field(getter = "getEntity", id = 12)
    private String zzl;

    @Nullable
    @SafeParcelable.Field(getter = "getVmapAdsRequest", id = 13)
    private VastAdsRequest zzm;

    @SafeParcelable.Field(getter = "getStartAbsoluteTime", id = 14)
    private long zzn;

    @Nullable
    @SafeParcelable.Field(getter = "getAtvEntity", id = 15)
    private String zzo;

    @Nullable
    @SafeParcelable.Field(getter = "getContentUrl", id = 16)
    private String zzp;

    @Nullable
    @HlsSegmentFormat
    @SafeParcelable.Field(getter = "getHlsSegmentFormat", id = 17)
    private String zzq;

    @Nullable
    @HlsVideoSegmentFormat
    @SafeParcelable.Field(getter = "getHlsVideoSegmentFormat", id = 18)
    private String zzr;

    @Nullable
    private JSONObject zzs;
    private final Writer zzt;

    public static class Builder {

        @Nullable
        private String zza;
        private int zzb;

        @Nullable
        private String zzc;

        @Nullable
        private MediaMetadata zzd;
        private long zze;

        @Nullable
        private List zzf;

        @Nullable
        private TextTrackStyle zzg;

        @Nullable
        private String zzh;

        @Nullable
        private List zzi;

        @Nullable
        private List zzj;

        @Nullable
        private String zzk;

        @Nullable
        private VastAdsRequest zzl;

        @Nullable
        private String zzm;

        @Nullable
        private String zzn;

        @Nullable
        @HlsSegmentFormat
        private String zzo;

        @Nullable
        @HlsVideoSegmentFormat
        private String zzp;

        public Builder() {
            this.zzb = -1;
            this.zze = -1;
        }

        @NonNull
        public MediaInfo build() {
            return new MediaInfo(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, -1, this.zzm, this.zzn, this.zzo, this.zzp);
        }

        @NonNull
        public Builder setAdBreakClips(@Nullable List<AdBreakClipInfo> r3) {
            this.zzj = r3;
            return this;
        }

        @NonNull
        public Builder setAdBreaks(@Nullable List<AdBreakInfo> r3) {
            this.zzi = r3;
            return this;
        }

        @NonNull
        public Builder setAtvEntity(@NonNull String r3) {
            this.zzm = r3;
            return this;
        }

        @NonNull
        public Builder setContentType(@Nullable String r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setContentUrl(@NonNull String r3) {
            this.zzn = r3;
            return this;
        }

        @NonNull
        public Builder setCustomData(@Nullable JSONObject r3) {
            if (r3 != null) goto L4;
            String r4 = null;
        L5:
            this.zzh = r4;
            return this;
        L4:
            r4 = r3.toString();
            goto L5
        }

        @NonNull
        public Builder setEntity(@NonNull String r3) {
            this.zzk = r3;
            return this;
        }

        @NonNull
        public Builder setHlsSegmentFormat(@Nullable @HlsSegmentFormat String r3) {
            this.zzo = r3;
            return this;
        }

        @NonNull
        public Builder setHlsVideoSegmentFormat(@Nullable @HlsVideoSegmentFormat String r3) {
            this.zzp = r3;
            return this;
        }

        @NonNull
        public Builder setMediaTracks(@Nullable List<MediaTrack> r3) {
            this.zzf = r3;
            return this;
        }

        @NonNull
        public Builder setMetadata(@Nullable MediaMetadata r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        public Builder setStreamDuration(long r3) {
            if (r3 < 0) goto L5;
        L9:
            this.zze = r3;
            return this;
        L5:
            if (r3 == (-1)) goto L9;
            throw new IllegalArgumentException("Invalid stream duration");
        }

        @NonNull
        public Builder setStreamType(int r3) {
            if (r3 < (-1)) goto L9;
            if (r3 > 2) goto L9;
            this.zzb = r3;
            return this;
        L9:
            throw new IllegalArgumentException("invalid stream type");
        }

        @NonNull
        public Builder setTextTrackStyle(@Nullable TextTrackStyle r3) {
            this.zzg = r3;
            return this;
        }

        @NonNull
        public Builder setVmapAdsRequest(@Nullable VastAdsRequest r3) {
            this.zzl = r3;
            return this;
        }

        public Builder(@NonNull String r3) {
            this.zzb = -1;
            this.zze = -1;
            this.zza = r3;
        }

        public Builder(@NonNull String r3, @Nullable String r4) {
            this.zzb = -1;
            this.zze = -1;
            this.zza = r3;
            this.zzk = r4;
        }
    }

    @KeepForSdk
    public class Writer {
        final /* synthetic */ MediaInfo zza;

        public Writer(MediaInfo r3) {
            this.zza = r3;
        }

        @KeepForSdk
        public void setAdBreakClips(@Nullable List<AdBreakClipInfo> r3) {
            MediaInfo.zzb(this.zza, r3);
        }

        @KeepForSdk
        public void setAdBreaks(@Nullable List<AdBreakInfo> r3) {
            MediaInfo.zzc(this.zza, r3);
        }

        @KeepForSdk
        public void setContentId(@NonNull String r3) {
            MediaInfo.zzd(this.zza, r3);
        }

        @KeepForSdk
        public void setContentType(@Nullable String r3) {
            MediaInfo.zze(this.zza, r3);
        }

        @KeepForSdk
        public void setContentUrl(@Nullable String r3) {
            MediaInfo.zzf(this.zza, r3);
        }

        @KeepForSdk
        public void setCustomData(@Nullable JSONObject r3) {
            MediaInfo.zzg(this.zza, r3);
        }

        @KeepForSdk
        public void setEntity(@Nullable String r3) {
            MediaInfo.zzh(this.zza, r3);
        }

        @KeepForSdk
        public void setHlsSegmentFormat(@Nullable @HlsSegmentFormat String r3) {
            MediaInfo.zzi(this.zza, r3);
        }

        @KeepForSdk
        public void setHlsVideoSegmentFormat(@Nullable @HlsVideoSegmentFormat String r3) {
            MediaInfo.zzj(this.zza, r3);
        }

        @KeepForSdk
        public void setMediaTracks(@Nullable List<MediaTrack> r3) {
            MediaInfo.zzl(this.zza, r3);
        }

        @KeepForSdk
        public void setMetadata(@Nullable MediaMetadata r3) {
            MediaInfo.zzk(this.zza, r3);
        }

        @KeepForSdk
        public void setStartAbsoluteTime(long r3) {
            if (r3 < 0) goto L5;
        L9:
            MediaInfo.zzm(this.zza, r3);
            return;
        L5:
            if (r3 == (-1)) goto L9;
            throw new IllegalArgumentException("Invalid start absolute time");
        }

        @KeepForSdk
        public void setStreamDuration(long r3) {
            if (r3 < 0) goto L5;
        L9:
            MediaInfo.zzn(this.zza, r3);
            return;
        L5:
            if (r3 == (-1)) goto L9;
            throw new IllegalArgumentException("Invalid stream duration");
        }

        @KeepForSdk
        public void setStreamType(int r3) {
            if (r3 < (-1)) goto L9;
            if (r3 > 2) goto L9;
            MediaInfo.zzo(this.zza, r3);
            return;
        L9:
            throw new IllegalArgumentException("invalid stream type");
        }

        @KeepForSdk
        public void setTextTrackStyle(@Nullable TextTrackStyle r3) {
            MediaInfo.zzp(this.zza, r3);
        }

        @KeepForSdk
        public void setVmapAdsRequest(@Nullable VastAdsRequest r3) {
            MediaInfo.zzq(this.zza, r3);
        }
    }

    static {
        zza = CastUtils.secToMillisec(-1);
        CREATOR = new zzby();
    }

    @SafeParcelable.Constructor
    MediaInfo(@Nullable @SafeParcelable.Param(id = 2) String r3, @SafeParcelable.Param(id = 3) int r4, @Nullable @SafeParcelable.Param(id = 4) String r5, @Nullable @SafeParcelable.Param(id = 5) MediaMetadata r6, @SafeParcelable.Param(id = 6) long r7, @Nullable @SafeParcelable.Param(id = 7) List r9, @Nullable @SafeParcelable.Param(id = 8) TextTrackStyle r10, @Nullable @SafeParcelable.Param(id = 9) String r11, @Nullable @SafeParcelable.Param(id = 10) List r12, @Nullable @SafeParcelable.Param(id = 11) List r13, @Nullable @SafeParcelable.Param(id = 12) String r14, @Nullable @SafeParcelable.Param(id = 13) VastAdsRequest r15, @SafeParcelable.Param(id = 14) long r16, @Nullable @SafeParcelable.Param(id = 15) String r18, @Nullable @SafeParcelable.Param(id = 16) String r19, @Nullable @HlsSegmentFormat @SafeParcelable.Param(id = 17) String r20, @Nullable @SafeParcelable.Param(id = 18) @HlsVideoSegmentFormat String r21) {
        this.zzt = new Writer(this);
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r9;
        this.zzi = r10;
        this.zzb = r11;
        if (r11 != null) goto L16;
        this.zzs = null;
    L8:
        this.zzj = r12;
        this.zzk = r13;
        this.zzl = r14;
        this.zzm = r15;
        this.zzn = r16;
        this.zzo = r18;
        this.zzp = r19;
        this.zzq = r20;
        this.zzr = r21;
        if (this.zzc != null) goto L15;
        if (r19 != null) goto L18;
        if (r14 == null) goto L14;
        return;
    L14:
        throw new IllegalArgumentException("Either contentID or contentUrl or entity should be set");
    L18:
        return;
    L15:
        return;
    L16:
        this.zzs = new JSONObject(this.zzb);     // Catch: JSONException -> L6
    L6:
        this.zzs = null;
        this.zzb = null;
        goto L8
    }

    static /* bridge */ /* synthetic */ void zzb(MediaInfo r3, List r4) {
        r3.zzk = r4;
    }

    static /* bridge */ /* synthetic */ void zzc(MediaInfo r3, List r4) {
        r3.zzj = r4;
    }

    static /* bridge */ /* synthetic */ void zzd(MediaInfo r3, String r4) {
        r3.zzc = r4;
    }

    static /* bridge */ /* synthetic */ void zze(MediaInfo r3, String r4) {
        r3.zze = r4;
    }

    static /* bridge */ /* synthetic */ void zzf(MediaInfo r3, String r4) {
        r3.zzp = r4;
    }

    static /* bridge */ /* synthetic */ void zzg(MediaInfo r3, JSONObject r4) {
        r3.zzs = r4;
    }

    static /* bridge */ /* synthetic */ void zzh(MediaInfo r3, String r4) {
        r3.zzl = r4;
    }

    static /* bridge */ /* synthetic */ void zzi(MediaInfo r3, String r4) {
        r3.zzq = r4;
    }

    static /* bridge */ /* synthetic */ void zzj(MediaInfo r3, String r4) {
        r3.zzr = r4;
    }

    static /* bridge */ /* synthetic */ void zzk(MediaInfo r3, MediaMetadata r4) {
        r3.zzf = r4;
    }

    static /* bridge */ /* synthetic */ void zzl(MediaInfo r3, List r4) {
        r3.zzh = r4;
    }

    static /* bridge */ /* synthetic */ void zzm(MediaInfo r3, long r4) {
        r3.zzn = r4;
    }

    static /* bridge */ /* synthetic */ void zzn(MediaInfo r3, long r4) {
        r3.zzg = r4;
    }

    static /* bridge */ /* synthetic */ void zzo(MediaInfo r3, int r4) {
        r3.zzd = r4;
    }

    static /* bridge */ /* synthetic */ void zzp(MediaInfo r3, TextTrackStyle r4) {
        r3.zzi = r4;
    }

    static /* bridge */ /* synthetic */ void zzq(MediaInfo r3, VastAdsRequest r4) {
        r3.zzm = r4;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof MediaInfo) == true) goto L8;
        return false;
    L8:
        MediaInfo r9 = (MediaInfo) r8;
        JSONObject r3 = this.zzs;
        if (r3 == null) goto L11;
        boolean r4 = false;
    L12:
        JSONObject r5 = r9.zzs;
        if (r5 == null) goto L15;
        boolean r6 = false;
    L16:
        if (r4 == r6) goto L18;
        return false;
    L18:
        if (r3 == null) goto L25;
        if (r5 == null) goto L25;
        if (JsonUtils.areJsonValuesEquivalent(r3, r5) == true) goto L25;
        return false;
    L25:
        if (CastUtils.zze(this.zzc, r9.zzc) == true) goto L27;
    L57:
        return false;
    L27:
        if (this.zzd != r9.zzd) goto L57;
        if (CastUtils.zze(this.zze, r9.zze) == false) goto L57;
        if (CastUtils.zze(this.zzf, r9.zzf) == false) goto L57;
        if (this.zzg != r9.zzg) goto L57;
        if (CastUtils.zze(this.zzh, r9.zzh) == false) goto L57;
        if (CastUtils.zze(this.zzi, r9.zzi) == false) goto L57;
        if (CastUtils.zze(this.zzj, r9.zzj) == false) goto L57;
        if (CastUtils.zze(this.zzk, r9.zzk) == false) goto L57;
        if (CastUtils.zze(this.zzl, r9.zzl) == false) goto L57;
        if (CastUtils.zze(this.zzm, r9.zzm) == false) goto L57;
        if (this.zzn != r9.zzn) goto L57;
        if (CastUtils.zze(this.zzo, r9.zzo) == false) goto L57;
        if (CastUtils.zze(this.zzp, r9.zzp) == false) goto L57;
        if (CastUtils.zze(this.zzq, r9.zzq) == false) goto L57;
        if (CastUtils.zze(this.zzr, r9.zzr) == false) goto L57;
        return true;
    L15:
        r6 = true;
        goto L16
    L11:
        r4 = true;
        goto L12
    }

    @Nullable
    public List<AdBreakClipInfo> getAdBreakClips() {
        List r3 = this.zzk;
        if (r3 != null) goto L7;
        return null;
    L7:
        return Collections.unmodifiableList(r3);
    }

    @Nullable
    public List<AdBreakInfo> getAdBreaks() {
        List r3 = this.zzj;
        if (r3 != null) goto L7;
        return null;
    L7:
        return Collections.unmodifiableList(r3);
    }

    @NonNull
    public String getContentId() {
        String r3 = this.zzc;
        if (r3 != null) goto L6;
        return "";
    L6:
        return r3;
    }

    @Nullable
    public String getContentType() {
        return this.zze;
    }

    @Nullable
    public String getContentUrl() {
        return this.zzp;
    }

    @Nullable
    public JSONObject getCustomData() {
        return this.zzs;
    }

    @Nullable
    public String getEntity() {
        return this.zzl;
    }

    @Nullable
    @HlsSegmentFormat
    public String getHlsSegmentFormat() {
        return this.zzq;
    }

    @Nullable
    @HlsVideoSegmentFormat
    public String getHlsVideoSegmentFormat() {
        return this.zzr;
    }

    @Nullable
    public List<MediaTrack> getMediaTracks() {
        return this.zzh;
    }

    @Nullable
    public MediaMetadata getMetadata() {
        return this.zzf;
    }

    public long getStartAbsoluteTime() {
        return this.zzn;
    }

    public long getStreamDuration() {
        return this.zzg;
    }

    public int getStreamType() {
        return this.zzd;
    }

    @Nullable
    public TextTrackStyle getTextTrackStyle() {
        return this.zzi;
    }

    @Nullable
    public VastAdsRequest getVmapAdsRequest() {
        return this.zzm;
    }

    @NonNull
    @KeepForSdk
    public Writer getWriter() {
        return this.zzt;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zzc, Integer.valueOf(this.zzd), this.zze, this.zzf, Long.valueOf(this.zzg), String.valueOf(this.zzs), this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, Long.valueOf(this.zzn), this.zzo, this.zzq, this.zzr});
    }

    public void setTextTrackStyle(@NonNull TextTrackStyle r3) {
        this.zzi = r3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r7, int r8) {
        JSONObject r3 = this.zzs;
        if (r3 != null) goto L5;
        String r4 = null;
    L6:
        this.zzb = r4;
        int r5 = SafeParcelWriter.beginObjectHeader(r7);
        SafeParcelWriter.writeString(r7, 2, getContentId(), false);
        SafeParcelWriter.writeInt(r7, 3, getStreamType());
        SafeParcelWriter.writeString(r7, 4, getContentType(), false);
        SafeParcelWriter.writeParcelable(r7, 5, getMetadata(), r8, false);
        SafeParcelWriter.writeLong(r7, 6, getStreamDuration());
        SafeParcelWriter.writeTypedList(r7, 7, getMediaTracks(), false);
        SafeParcelWriter.writeParcelable(r7, 8, getTextTrackStyle(), r8, false);
        SafeParcelWriter.writeString(r7, 9, this.zzb, false);
        SafeParcelWriter.writeTypedList(r7, 10, getAdBreaks(), false);
        SafeParcelWriter.writeTypedList(r7, 11, getAdBreakClips(), false);
        SafeParcelWriter.writeString(r7, 12, getEntity(), false);
        SafeParcelWriter.writeParcelable(r7, 13, getVmapAdsRequest(), r8, false);
        SafeParcelWriter.writeLong(r7, 14, getStartAbsoluteTime());
        SafeParcelWriter.writeString(r7, 15, this.zzo, false);
        SafeParcelWriter.writeString(r7, 16, getContentUrl(), false);
        SafeParcelWriter.writeString(r7, 17, getHlsSegmentFormat(), false);
        SafeParcelWriter.writeString(r7, 18, getHlsVideoSegmentFormat(), false);
        SafeParcelWriter.finishObjectHeader(r7, r5);
        return;
    L5:
        r4 = r3.toString();
        goto L6
    }

    @NonNull
    public final JSONObject zza() {
        JSONObject r3 = new JSONObject();
        r3.put("contentId", this.zzc);     // Catch: JSONException -> L64
        r3.putOpt("contentUrl", this.zzp);     // Catch: JSONException -> L64
        int r4 = this.zzd;     // Catch: JSONException -> L64
        if (r4 != 1) goto L6;
        String r5 = "BUFFERED";
    L10:
        r3.put("streamType", r5);     // Catch: JSONException -> L64
        String r6 = this.zze;     // Catch: JSONException -> L64
        if (r6 == null) goto L13;
        r3.put(DataTypes.OBJ_CONTENT_TYPE, r6);     // Catch: JSONException -> L64
    L13:
        MediaMetadata r7 = this.zzf;     // Catch: JSONException -> L64
        if (r7 == null) goto L16;
        r3.put("metadata", r7.zza());     // Catch: JSONException -> L64
    L16:
        long r8 = this.zzg;     // Catch: JSONException -> L64
        if (r8 > (-1)) goto L20;
        r3.put(TypedValues.TransitionType.S_DURATION, JSONObject.NULL);     // Catch: JSONException -> L64
    L22:
        if (this.zzh == null) goto L28;
        JSONArray r9 = new JSONArray();     // Catch: JSONException -> L64
        Iterator r10 = this.zzh.iterator();     // Catch: JSONException -> L64
    L25:
        if (r10.hasNext() == false) goto L27;
        r9.put(((MediaTrack) r10.next()).zza());     // Catch: JSONException -> L64
        goto L25
    L27:
        r3.put("tracks", r9);     // Catch: JSONException -> L64
    L28:
        TextTrackStyle r11 = this.zzi;     // Catch: JSONException -> L64
        if (r11 == null) goto L31;
        r3.put("textTrackStyle", r11.zza());     // Catch: JSONException -> L64
    L31:
        JSONObject r12 = this.zzs;     // Catch: JSONException -> L64
        if (r12 == null) goto L34;
        r3.put("customData", r12);     // Catch: JSONException -> L64
    L34:
        String r13 = this.zzl;     // Catch: JSONException -> L64
        if (r13 == null) goto L38;
        r3.put("entity", r13);     // Catch: JSONException -> L64
    L38:
        if (this.zzj == null) goto L45;
        JSONArray r14 = new JSONArray();     // Catch: JSONException -> L64
        Iterator r15 = this.zzj.iterator();     // Catch: JSONException -> L64
    L41:
        if (r15.hasNext() == false) goto L43;
        r14.put(((AdBreakInfo) r15.next()).zza());     // Catch: JSONException -> L64
        goto L41
    L43:
        r3.put("breaks", r14);     // Catch: JSONException -> L64
    L45:
        if (this.zzk == null) goto L51;
        JSONArray r16 = new JSONArray();     // Catch: JSONException -> L64
        Iterator r17 = this.zzk.iterator();     // Catch: JSONException -> L64
    L48:
        if (r17.hasNext() == false) goto L50;
        r16.put(((AdBreakClipInfo) r17.next()).zza());     // Catch: JSONException -> L64
        goto L48
    L50:
        r3.put("breakClips", r16);     // Catch: JSONException -> L64
    L51:
        VastAdsRequest r18 = this.zzm;     // Catch: JSONException -> L64
        if (r18 == null) goto L54;
        r3.put("vmapAdsRequest", r18.zza());     // Catch: JSONException -> L64
    L54:
        long r19 = this.zzn;     // Catch: JSONException -> L64
        if (r19 == (-1)) goto L57;
        r3.put("startAbsoluteTime", CastUtils.millisecToSec(r19));     // Catch: JSONException -> L64
    L57:
        r3.putOpt("atvEntity", this.zzo);     // Catch: JSONException -> L64
        String r20 = this.zzq;     // Catch: JSONException -> L64
        if (r20 == null) goto L60;
        r3.put("hlsSegmentFormat", r20);     // Catch: JSONException -> L64
    L60:
        String r21 = this.zzr;     // Catch: JSONException -> L64
        if (r21 == null) goto L63;
        r3.put("hlsVideoSegmentFormat", r21);     // Catch: JSONException -> L64
        goto L63
    L20:
        r3.put(TypedValues.TransitionType.S_DURATION, CastUtils.millisecToSec(r8));     // Catch: JSONException -> L64
        goto L22
    L6:
        if (r4 == 2) goto L8;
        r5 = ListAdTypeShortCode.NONE;
        goto L10
    L8:
        r5 = "LIVE";
    L63:
        return r3;
    }

    final void zzr(JSONObject r26) throws JSONException {
        int r7 = 0;
        if (r26.has("breaks") == false) goto L31;
        JSONArray r4 = r26.getJSONArray("breaks");
        ArrayList r9 = new ArrayList(r4.length());
        int r10 = 0;
    L6:
        if (r10 >= r4.length()) goto L29;
        JSONObject r3 = r4.getJSONObject(r10);
        Parcelable.Creator<AdBreakInfo> r11 = AdBreakInfo.CREATOR;
        if (r3 != null) goto L11;
    L9:
        AdBreakInfo r13 = null;
    L26:
        if (r13 == null) goto L28;
        r9.add(r13);
        r10 = r10 + 1;
        r7 = 0;
        goto L6
    L28:
        r9.clear();
        goto L29
    L11:
        if (r3.has("id") == false) goto L9;
        if (r3.has("position") == false) goto L9;
        String r16 = r3.getString("id");     // Catch: JSONException -> L21
        long r14 = CastUtils.secToMillisec(r3.getLong("position"));     // Catch: JSONException -> L21
        boolean r19 = r3.optBoolean("isWatched");     // Catch: JSONException -> L21
        long r17 = CastUtils.secToMillisec(r3.optLong(TypedValues.TransitionType.S_DURATION));     // Catch: JSONException -> L21
        JSONArray r12 = r3.optJSONArray("breakClipIds");     // Catch: JSONException -> L21
        String[] r15 = new String[r7];     // Catch: JSONException -> L21
        if (r12 == null) goto L23;
        r15 = new String[r12.length()];     // Catch: JSONException -> L21
        int r18 = r7;
    L19:
        if (r18 >= r12.length()) goto L23;
        r15[r18] = r12.getString(r18);     // Catch: JSONException -> L21
        r18 = r18 + 1;     // Catch: JSONException -> L21
    L23:
        r13 = new AdBreakInfo(r14, r16, r17, r19, r15, r3.optBoolean("isEmbedded"), r3.optBoolean("expanded"));     // Catch: JSONException -> L21
    L21:
        e = move-exception;
        Log.d("AdBreakInfo", String.format(Locale.ROOT, "Error while creating an AdBreakInfo from JSON: %s", new Object[]{e.getMessage()}));
    L29:
        this.zzj = new ArrayList(r9);
    L31:
        if (r26.has("breakClips") == false) goto L75;
        JSONArray r5 = r26.getJSONArray("breakClips");
        ArrayList r6 = new ArrayList(r5.length());
        int r8 = 0;
    L34:
        if (r8 >= r5.length()) goto L64;
        JSONObject r20 = r5.getJSONObject(r8);
        Parcelable.Creator<AdBreakClipInfo> r21 = AdBreakClipInfo.CREATOR;
        if (r20 != null) goto L39;
    L37:
        AdBreakClipInfo r110 = null;
    L61:
        if (r110 == null) goto L63;
        r6.add(r110);
        r8 = r8 + 1;
        goto L34
    L63:
        r6.clear();
        goto L64
    L39:
        if (r20.has("id") == false) goto L37;
        String r111 = r20.getString("id");     // Catch: JSONException -> L45
        long r112 = CastUtils.secToMillisec(r20.optLong(TypedValues.TransitionType.S_DURATION));     // Catch: JSONException -> L45
        String r113 = CastUtils.optStringOrNull(r20, "clickThroughUrl");     // Catch: JSONException -> L45
        String r114 = CastUtils.optStringOrNull(r20, "contentUrl");     // Catch: JSONException -> L45
        String r22 = CastUtils.optStringOrNull(r20, "mimeType");     // Catch: JSONException -> L45
        if (r22 != null) goto L44;
        r22 = CastUtils.optStringOrNull(r20, DataTypes.OBJ_CONTENT_TYPE);     // Catch: JSONException -> L45
    L44:
        String r115 = r22;
        String r116 = CastUtils.optStringOrNull(r20, "title");     // Catch: JSONException -> L45
        JSONObject r23 = r20.optJSONObject("customData");     // Catch: JSONException -> L45
        String r117 = CastUtils.optStringOrNull(r20, "contentId");     // Catch: JSONException -> L45
        String r24 = CastUtils.optStringOrNull(r20, "posterUrl");     // Catch: JSONException -> L45
        if (r20.has("whenSkippable") == false) goto L51;
        long r25 = CastUtils.secToMillisec(((Integer) r20.get("whenSkippable")).intValue());     // Catch: JSONException -> L45
    L50:
        long r27 = r25;
        String r28 = CastUtils.optStringOrNull(r20, "hlsSegmentFormat");     // Catch: JSONException -> L45
        VastAdsRequest r29 = VastAdsRequest.fromJson(r20.optJSONObject("vastAdsRequest"));     // Catch: JSONException -> L45
        if (r23 != 0) goto L55;
    L56:
        String r118 = null;
    L58:
        r110 = new AdBreakClipInfo(r111, r116, r112, r114, r115, r113, r118, r117, r24, r27, r28, r29);     // Catch: JSONException -> L45
        goto L61
    L55:
        if (r23.length() == 0) goto L56;
        r118 = r23.toString();     // Catch: JSONException -> L45
        goto L58
    L51:
        r25 = -1;
    L45:
        e = move-exception;
        Log.d("AdBreakClipInfo", String.format(Locale.ROOT, "Error while creating an AdBreakClipInfo from JSON: %s", new Object[]{e.getMessage()}));
    L64:
        this.zzk = new ArrayList(r6);
        return;
    }

    MediaInfo(JSONObject r27) throws JSONException {
        this(r27.optString("contentId"), -1, null, null, -1, null, null, null, null, null, null, null, -1, null, null, null, null);
        String r3 = r27.optString("streamType", ListAdTypeShortCode.NONE);
        int r5 = 2;
        if (ListAdTypeShortCode.NONE.equals(r3) == false) goto L6;
        this.zzd = 0;
    L12:
        this.zze = CastUtils.optStringOrNull(r27, DataTypes.OBJ_CONTENT_TYPE);
        if (r27.has("metadata") == false) goto L15;
        JSONObject r4 = r27.getJSONObject("metadata");
        MediaMetadata r8 = new MediaMetadata(r4.getInt("metadataType"));
        this.zzf = r8;
        r8.zzc(r4);
    L15:
        this.zzg = -1;
        if (this.zzd == 2) goto L29;
        if (r27.has(TypedValues.TransitionType.S_DURATION) == false) goto L29;
        if (r27.isNull(TypedValues.TransitionType.S_DURATION) == true) goto L29;
        double r6 = r27.optDouble(TypedValues.TransitionType.S_DURATION, 0.0d);
        if (Double.isNaN(r6) == true) goto L29;
        if (Double.isInfinite(r6) == true) goto L29;
        if (r6 < 0.0d) goto L29;
        this.zzg = CastUtils.secToMillisec(r6);
    L29:
        if (r27.has("tracks") == false) goto L73;
        ArrayList r7 = new ArrayList();
        JSONArray r9 = r27.getJSONArray("tracks");
        int r12 = 0;
    L32:
        if (r12 >= r9.length()) goto L72;
        JSONObject r13 = r9.getJSONObject(r12);
        String r14 = MediaTrack.ROLE_ALTERNATE;
        long r16 = r13.getLong("trackId");
        String r15 = r13.optString("type");
        int r18 = 3;
        if ("TEXT".equals(r15) == false) goto L37;
        r18 = 1;
    L43:
        String r19 = CastUtils.optStringOrNull(r13, "trackContentId");
        String r20 = CastUtils.optStringOrNull(r13, "trackContentType");
        String r21 = CastUtils.optStringOrNull(r13, "name");
        String r22 = CastUtils.optStringOrNull(r13, IjkMediaMeta.IJKM_KEY_LANGUAGE);
        if (r13.has("subtype") == false) goto L62;
        String r17 = r13.getString("subtype");
        if ("SUBTITLES".equals(r17) == false) goto L49;
        int r23 = 1;
    L64:
        if (r13.has("roles") == false) goto L70;
        zzfe r110 = new zzfe();
        JSONArray r10 = r13.getJSONArray("roles");
        int r111 = 0;
    L67:
        if (r111 >= r10.length()) goto L69;
        r110.zzb(r10.optString(r111));
        r111 = r111 + 1;
        goto L67
    L69:
        zzfh r24 = r110.zzc();
    L71:
        r7.add(new MediaTrack(r16, r18, r19, r20, r21, r22, r23, r24, r13.optJSONObject("customData")));
        r12 = r12 + 1;
        r5 = 2;
        goto L32
    L70:
        r24 = null;
        goto L71
    L49:
        if ("CAPTIONS".equals(r17) == false) goto L52;
        r23 = r5;
        goto L64
    L52:
        if ("DESCRIPTIONS".equals(r17) == false) goto L55;
        r23 = 3;
        goto L64
    L55:
        if ("CHAPTERS".equals(r17) == false) goto L59;
        int r11 = 4;
    L57:
        r23 = r11;
        goto L64
    L59:
        if ("METADATA".equals(r17) == false) goto L61;
        r11 = 5;
        goto L57
    L61:
        r23 = -1;
        goto L64
    L62:
        r23 = 0;
        goto L64
    L37:
        if ("AUDIO".equals(r15) == false) goto L40;
        r18 = r5;
        goto L43
    L40:
        if (SmartPlaylistEntity.FIXED_TYPE_VIDEO.equals(r15) == true) goto L43;
        r18 = 0;
        goto L43
    L72:
        this.zzh = new ArrayList(r7);
    L75:
        if (r27.has("textTrackStyle") == false) goto L77;
        JSONObject r25 = r27.getJSONObject("textTrackStyle");
        TextTrackStyle r26 = new TextTrackStyle();
        r26.fromJson(r25);
        this.zzi = r26;
    L78:
        zzr(r27);
        this.zzs = r27.optJSONObject("customData");
        this.zzl = CastUtils.optStringOrNull(r27, "entity");
        this.zzo = CastUtils.optStringOrNull(r27, "atvEntity");
        this.zzm = VastAdsRequest.fromJson(r27.optJSONObject("vmapAdsRequest"));
        if (r27.has("startAbsoluteTime") == false) goto L90;
        if (r27.isNull("startAbsoluteTime") == true) goto L90;
        double r28 = r27.optDouble("startAbsoluteTime");
        if (Double.isNaN(r28) == true) goto L90;
        if (Double.isInfinite(r28) == true) goto L90;
        if (r28 < 0.0d) goto L90;
        this.zzn = CastUtils.secToMillisec(r28);
    L90:
        if (r27.has("contentUrl") == false) goto L92;
        this.zzp = r27.optString("contentUrl");
    L92:
        this.zzq = CastUtils.optStringOrNull(r27, "hlsSegmentFormat");
        this.zzr = CastUtils.optStringOrNull(r27, "hlsVideoSegmentFormat");
        return;
    L77:
        this.zzi = null;
        goto L78
    L73:
        this.zzh = null;
        goto L75
    L6:
        if ("BUFFERED".equals(r3) == false) goto L9;
        this.zzd = 1;
        goto L12
    L9:
        if ("LIVE".equals(r3) == false) goto L11;
        this.zzd = 2;
        goto L12
    L11:
        this.zzd = -1;
        goto L12
    }
}
