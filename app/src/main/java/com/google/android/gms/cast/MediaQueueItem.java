package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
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
@SafeParcelable.Class(creator = "MediaQueueItemCreator")
@SafeParcelable.Reserved({1})
public class MediaQueueItem extends AbstractSafeParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<MediaQueueItem> CREATOR = null;
    public static final double DEFAULT_PLAYBACK_DURATION = Double.POSITIVE_INFINITY;
    public static final int INVALID_ITEM_ID = 0;

    @Nullable
    @SafeParcelable.Field(id = 9)
    String zza;

    @Nullable
    @SafeParcelable.Field(getter = "getMedia", id = 2)
    private MediaInfo zzb;

    @SafeParcelable.Field(getter = "getItemId", id = 3)
    private int zzc;

    @SafeParcelable.Field(getter = "getAutoplay", id = 4)
    private boolean zzd;

    @SafeParcelable.Field(getter = "getStartTime", id = 5)
    private double zze;

    @SafeParcelable.Field(getter = "getPlaybackDuration", id = 6)
    private double zzf;

    @SafeParcelable.Field(getter = "getPreloadTime", id = 7)
    private double zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getActiveTrackIds", id = 8)
    private long[] zzh;

    @Nullable
    private JSONObject zzi;
    private final Writer zzj;

    public static class Builder {
        private final MediaQueueItem zza;

        public Builder(@NonNull MediaInfo r3) throws IllegalArgumentException {
            this.zza = new MediaQueueItem(r3, null);
        }

        @NonNull
        public MediaQueueItem build() {
            this.zza.zzi();
            return this.zza;
        }

        @NonNull
        public Builder clearItemId() {
            this.zza.getWriter().setItemId(0);
            return this;
        }

        @NonNull
        public Builder setActiveTrackIds(@NonNull long[] r3) {
            this.zza.getWriter().setActiveTrackIds(r3);
            return this;
        }

        @NonNull
        public Builder setAutoplay(boolean r3) {
            this.zza.getWriter().setAutoplay(r3);
            return this;
        }

        @NonNull
        public Builder setCustomData(@NonNull JSONObject r3) {
            this.zza.getWriter().setCustomData(r3);
            return this;
        }

        @NonNull
        public Builder setItemId(int r3) {
            this.zza.getWriter().setItemId(r3);
            return this;
        }

        @NonNull
        public Builder setPlaybackDuration(double r3) {
            this.zza.getWriter().setPlaybackDuration(r3);
            return this;
        }

        @NonNull
        public Builder setPreloadTime(double r3) throws IllegalArgumentException {
            this.zza.getWriter().setPreloadTime(r3);
            return this;
        }

        @NonNull
        public Builder setStartTime(double r3) throws IllegalArgumentException {
            this.zza.getWriter().setStartTime(r3);
            return this;
        }

        public Builder(@NonNull MediaQueueItem r3) throws IllegalArgumentException {
            this.zza = new MediaQueueItem(r3, null);
        }

        public Builder(@NonNull JSONObject r3) throws JSONException {
            this.zza = new MediaQueueItem(r3);
        }
    }

    @KeepForSdk
    public class Writer {
        final /* synthetic */ MediaQueueItem zza;

        public Writer(MediaQueueItem r3) {
            this.zza = r3;
        }

        @KeepForSdk
        public void setActiveTrackIds(@Nullable long[] r3) {
            MediaQueueItem.zza(this.zza, r3);
        }

        @KeepForSdk
        public void setAutoplay(boolean r3) {
            MediaQueueItem.zzb(this.zza, r3);
        }

        @KeepForSdk
        public void setCustomData(@Nullable JSONObject r3) {
            MediaQueueItem.zzc(this.zza, r3);
        }

        @KeepForSdk
        public void setItemId(int r3) {
            MediaQueueItem.zzd(this.zza, r3);
        }

        @KeepForSdk
        public void setMedia(@Nullable MediaInfo r3) {
            MediaQueueItem.zze(this.zza, r3);
        }

        @KeepForSdk
        public void setPlaybackDuration(double r3) {
            if (Double.isNaN(r3) == true) goto L7;
            MediaQueueItem.zzf(this.zza, r3);
            return;
        L7:
            throw new IllegalArgumentException("playbackDuration cannot be NaN.");
        }

        @KeepForSdk
        public void setPreloadTime(double r3) {
            if (Double.isNaN(r3) == true) goto L9;
            if (r3 < 0.0d) goto L9;
            MediaQueueItem.zzg(this.zza, r3);
            return;
        L9:
            throw new IllegalArgumentException("preloadTime cannot be negative or NaN.");
        }

        @KeepForSdk
        public void setStartTime(double r3) {
            if (Double.isNaN(r3) == false) goto L5;
        L9:
            MediaQueueItem.zzh(this.zza, r3);
            return;
        L5:
            if (r3 >= 0.0d) goto L9;
            throw new IllegalArgumentException("startTime cannot be negative.");
        }
    }

    static {
        CREATOR = new zzck();
    }

    @SafeParcelable.Constructor
    MediaQueueItem(@Nullable @SafeParcelable.Param(id = 2) MediaInfo r3, @SafeParcelable.Param(id = 3) int r4, @SafeParcelable.Param(id = 4) boolean r5, @SafeParcelable.Param(id = 5) double r6, @SafeParcelable.Param(id = 6) double r8, @SafeParcelable.Param(id = 7) double r10, @Nullable @SafeParcelable.Param(id = 8) long[] r12, @Nullable @SafeParcelable.Param(id = 9) String r13) {
        this.zze = Double.NaN;
        this.zzj = new Writer(this);
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r8;
        this.zzg = r10;
        this.zzh = r12;
        this.zza = r13;
        if (r13 != null) goto L10;
        this.zzi = null;
        return;
    L10:
        this.zzi = new JSONObject(this.zza);     // Catch: JSONException -> L6
        return;
    L6:
        this.zzi = null;
        this.zza = null;
    }

    static /* bridge */ /* synthetic */ void zza(MediaQueueItem r3, long[] r4) {
        r3.zzh = r4;
    }

    static /* bridge */ /* synthetic */ void zzb(MediaQueueItem r3, boolean r4) {
        r3.zzd = r4;
    }

    static /* bridge */ /* synthetic */ void zzc(MediaQueueItem r3, JSONObject r4) {
        r3.zzi = r4;
    }

    static /* bridge */ /* synthetic */ void zzd(MediaQueueItem r3, int r4) {
        r3.zzc = r4;
    }

    static /* bridge */ /* synthetic */ void zze(MediaQueueItem r3, MediaInfo r4) {
        r3.zzb = r4;
    }

    static /* bridge */ /* synthetic */ void zzf(MediaQueueItem r3, double r4) {
        r3.zzf = r4;
    }

    static /* bridge */ /* synthetic */ void zzg(MediaQueueItem r3, double r4) {
        r3.zzg = r4;
    }

    static /* bridge */ /* synthetic */ void zzh(MediaQueueItem r3, double r4) {
        r3.zze = r4;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof MediaQueueItem) == true) goto L8;
        return false;
    L8:
        MediaQueueItem r9 = (MediaQueueItem) r8;
        JSONObject r3 = this.zzi;
        if (r3 == null) goto L11;
        boolean r4 = false;
    L12:
        JSONObject r5 = r9.zzi;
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
        if (CastUtils.zze(this.zzb, r9.zzb) == true) goto L27;
    L43:
        return false;
    L27:
        if (this.zzc != r9.zzc) goto L43;
        if (this.zzd != r9.zzd) goto L43;
        if (Double.isNaN(this.zze) == false) goto L35;
        if (Double.isNaN(r9.zze) == false) goto L35;
    L37:
        if (this.zzf != r9.zzf) goto L43;
        if (this.zzg != r9.zzg) goto L43;
        if (Arrays.equals(this.zzh, r9.zzh) == false) goto L43;
        return true;
    L35:
        if (this.zze != r9.zze) goto L43;
    L15:
        r6 = true;
        goto L16
    L11:
        r4 = true;
        goto L12
    }

    @KeepForSdk
    public boolean fromJson(@NonNull JSONObject r12) throws JSONException {
        boolean r3 = false;
        if (r12.has("media") == false) goto L5;
        this.zzb = new MediaInfo(r12.getJSONObject("media"));
        boolean r4 = true;
    L7:
        if (r12.has("itemId") == false) goto L12;
        int r5 = r12.getInt("itemId");
        if (this.zzc == r5) goto L12;
        this.zzc = r5;
        r4 = true;
    L12:
        if (r12.has("autoplay") == false) goto L16;
        boolean r6 = r12.getBoolean("autoplay");
        if (this.zzd == r6) goto L16;
        this.zzd = r6;
        r4 = true;
    L16:
        double r7 = r12.optDouble("startTime");
        if (Double.isNaN(r7) == Double.isNaN(this.zze)) goto L20;
    L23:
        this.zze = r7;
        r4 = true;
    L25:
        if (r12.has("playbackDuration") == false) goto L30;
        double r8 = r12.getDouble("playbackDuration");
        if (Math.abs(r8 - this.zzf) <= 1.0E-7d) goto L30;
        this.zzf = r8;
        r4 = true;
    L30:
        if (r12.has("preloadTime") == false) goto L35;
        double r9 = r12.getDouble("preloadTime");
        if (Math.abs(r9 - this.zzg) <= 1.0E-7d) goto L35;
        this.zzg = r9;
        r4 = true;
    L35:
        if (r12.has("activeTrackIds") == false) goto L51;
        JSONArray r10 = r12.getJSONArray("activeTrackIds");
        int r11 = r10.length();
        long[] r13 = new long[r11];
        int r14 = 0;
    L37:
        if (r14 >= r11) goto L39;
        r13[r14] = r10.getLong(r14);
        r14 = r14 + 1;
        goto L37
    L39:
        long[] r15 = this.zzh;
        if (r15 != null) goto L43;
    L41:
        r3 = true;
    L52:
        if (r3 == false) goto L55;
        this.zzh = r13;
        r4 = true;
    L55:
        if (r12.has("customData") == false) goto L58;
        this.zzi = r12.getJSONObject("customData");
        return true;
    L58:
        return r4;
    L43:
        if (r15.length != r11) goto L41;
        int r16 = 0;
    L46:
        if (r16 >= r11) goto L52;
        if (this.zzh[r16] != r13[r16]) goto L41;
        r16 = r16 + 1;
        goto L46
    L51:
        r13 = null;
        goto L52
    L20:
        if (Double.isNaN(r7) == true) goto L25;
        if (Math.abs(r7 - this.zze) <= 1.0E-7d) goto L25;
    L5:
        r4 = false;
        goto L7
    }

    @Nullable
    public long[] getActiveTrackIds() {
        return this.zzh;
    }

    public boolean getAutoplay() {
        return this.zzd;
    }

    @Nullable
    public JSONObject getCustomData() {
        return this.zzi;
    }

    public int getItemId() {
        return this.zzc;
    }

    @Nullable
    public MediaInfo getMedia() {
        return this.zzb;
    }

    public double getPlaybackDuration() {
        return this.zzf;
    }

    public double getPreloadTime() {
        return this.zzg;
    }

    public double getStartTime() {
        return this.zze;
    }

    @NonNull
    @KeepForSdk
    public Writer getWriter() {
        return this.zzj;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zzb, Integer.valueOf(this.zzc), Boolean.valueOf(this.zzd), Double.valueOf(this.zze), Double.valueOf(this.zzf), Double.valueOf(this.zzg), Integer.valueOf(Arrays.hashCode(this.zzh)), String.valueOf(this.zzi)});
    }

    @NonNull
    @KeepForSdk
    public JSONObject toJson() {
        JSONObject r3 = new JSONObject();
        MediaInfo r4 = this.zzb;     // Catch: JSONException -> L25
        if (r4 == null) goto L6;
        r3.put("media", r4.zza());     // Catch: JSONException -> L25
    L6:
        int r5 = this.zzc;     // Catch: JSONException -> L25
        if (r5 == 0) goto L9;
        r3.put("itemId", r5);     // Catch: JSONException -> L25
    L9:
        r3.put("autoplay", this.zzd);     // Catch: JSONException -> L25
        if (Double.isNaN(this.zze) == true) goto L12;
        r3.put("startTime", this.zze);     // Catch: JSONException -> L25
    L12:
        double r6 = this.zzf;     // Catch: JSONException -> L25
        if (r6 == Double.POSITIVE_INFINITY) goto L15;
        r3.put("playbackDuration", r6);     // Catch: JSONException -> L25
    L15:
        r3.put("preloadTime", this.zzg);     // Catch: JSONException -> L25
        if (this.zzh == null) goto L21;
        JSONArray r7 = new JSONArray();     // Catch: JSONException -> L25
        long[] r8 = this.zzh;     // Catch: JSONException -> L25
        int r9 = r8.length;     // Catch: JSONException -> L25
        int r10 = 0;
    L18:
        if (r10 >= r9) goto L20;
        r7.put(r8[r10]);     // Catch: JSONException -> L25
        r10 = r10 + 1;     // Catch: JSONException -> L25
        goto L18
    L20:
        r3.put("activeTrackIds", r7);     // Catch: JSONException -> L25
    L21:
        JSONObject r11 = this.zzi;     // Catch: JSONException -> L25
        if (r11 == null) goto L24;
        r3.put("customData", r11);     // Catch: JSONException -> L25
    L24:
        return r3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        JSONObject r3 = this.zzi;
        if (r3 != null) goto L5;
        String r4 = null;
    L6:
        this.zza = r4;
        int r7 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, getMedia(), r6, false);
        SafeParcelWriter.writeInt(r5, 3, getItemId());
        SafeParcelWriter.writeBoolean(r5, 4, getAutoplay());
        SafeParcelWriter.writeDouble(r5, 5, getStartTime());
        SafeParcelWriter.writeDouble(r5, 6, getPlaybackDuration());
        SafeParcelWriter.writeDouble(r5, 7, getPreloadTime());
        SafeParcelWriter.writeLongArray(r5, 8, getActiveTrackIds(), false);
        SafeParcelWriter.writeString(r5, 9, this.zza, false);
        SafeParcelWriter.finishObjectHeader(r5, r7);
        return;
    L5:
        r4 = r3.toString();
        goto L6
    }

    final void zzi() throws IllegalArgumentException {
        if (this.zzb == null) goto L23;
        if (Double.isNaN(this.zze) == true) goto L12;
        if (this.zze >= 0.0d) goto L12;
        throw new IllegalArgumentException("startTime cannot be negative or NaN.");
    L12:
        if (Double.isNaN(this.zzf) == true) goto L21;
        if (Double.isNaN(this.zzg) == true) goto L19;
        if (this.zzg < 0.0d) goto L19;
        return;
    L19:
        throw new IllegalArgumentException("preloadTime cannot be negative or Nan.");
    L21:
        throw new IllegalArgumentException("playbackDuration cannot be NaN.");
    L23:
        throw new IllegalArgumentException("media cannot be null.");
    }

    /* synthetic */ MediaQueueItem(MediaInfo r13, zzcj r14) {
        this(r13, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (r13 == null) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("media cannot be null.");
    }

    /* synthetic */ MediaQueueItem(MediaQueueItem r13, zzcj r14) {
        this(r13.getMedia(), r13.getItemId(), r13.getAutoplay(), r13.getStartTime(), r13.getPlaybackDuration(), r13.getPreloadTime(), r13.getActiveTrackIds(), null);
        if (this.zzb == null) goto L7;
        this.zzi = r13.getCustomData();
        return;
    L7:
        throw new IllegalArgumentException("media cannot be null.");
    }

    @KeepForSdk
    public MediaQueueItem(@NonNull JSONObject r13) throws JSONException {
        this(null, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        fromJson(r13);
    }
}
