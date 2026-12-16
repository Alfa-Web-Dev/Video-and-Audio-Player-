package com.google.android.gms.cast;

import android.annotation.TargetApi;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.internal.cast.zzfh;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "MediaTrackCreator")
@SafeParcelable.Reserved({1})
public final class MediaTrack extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<MediaTrack> CREATOR = null;

    @NonNull
    public static final String ROLE_ALTERNATE = "alternate";

    @NonNull
    public static final String ROLE_CAPTION = "caption";

    @NonNull
    public static final String ROLE_COMMENTARY = "commentary";

    @NonNull
    public static final String ROLE_DESCRIPTION = "description";

    @NonNull
    public static final String ROLE_DUB = "dub";

    @NonNull
    public static final String ROLE_EMERGENCY = "emergency";

    @NonNull
    public static final String ROLE_FORCED_SUBTITLE = "forced_subtitle";

    @NonNull
    public static final String ROLE_MAIN = "main";

    @NonNull
    public static final String ROLE_SIGN = "sign";

    @NonNull
    public static final String ROLE_SUBTITLE = "subtitle";

    @NonNull
    public static final String ROLE_SUPPLEMENTARY = "supplementary";
    public static final int SUBTYPE_CAPTIONS = 2;
    public static final int SUBTYPE_CHAPTERS = 4;
    public static final int SUBTYPE_DESCRIPTIONS = 3;
    public static final int SUBTYPE_METADATA = 5;
    public static final int SUBTYPE_NONE = 0;
    public static final int SUBTYPE_SUBTITLES = 1;
    public static final int SUBTYPE_UNKNOWN = -1;
    public static final int TYPE_AUDIO = 2;
    public static final int TYPE_TEXT = 1;
    public static final int TYPE_UNKNOWN = 0;
    public static final int TYPE_VIDEO = 3;

    @Nullable
    @SafeParcelable.Field(id = 10)
    String zza;

    @SafeParcelable.Field(getter = "getId", id = 2)
    private final long zzb;

    @SafeParcelable.Field(getter = "getType", id = 3)
    private final int zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getContentId", id = 4)
    private String zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getContentType", id = 5)
    private String zze;

    @Nullable
    @SafeParcelable.Field(getter = "getName", id = 6)
    private final String zzf;

    @Nullable
    @SafeParcelable.Field(getter = "getLanguage", id = 7)
    private final String zzg;

    @SafeParcelable.Field(getter = "getSubtype", id = 8)
    private final int zzh;

    @Nullable
    @SafeParcelable.Field(getter = "getRoles", id = 9)
    private final List zzi;

    @Nullable
    private final JSONObject zzj;

    public static class Builder {
        private final long zza;
        private final int zzb;

        @Nullable
        private String zzc;

        @Nullable
        private String zzd;

        @Nullable
        private String zze;

        @Nullable
        private String zzf;
        private int zzg;

        @Nullable
        private List zzh;

        @Nullable
        private JSONObject zzi;

        public Builder(long r3, int r4) throws IllegalArgumentException {
            this.zzg = 0;
            this.zza = r3;
            this.zzb = r4;
        }

        @NonNull
        public MediaTrack build() {
            return new MediaTrack(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
        }

        @NonNull
        public Builder setContentId(@Nullable String r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setContentType(@Nullable String r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        public Builder setCustomData(@Nullable JSONObject r3) {
            this.zzi = r3;
            return this;
        }

        @NonNull
        public Builder setLanguage(@Nullable String r3) {
            this.zzf = r3;
            return this;
        }

        @NonNull
        public Builder setName(@Nullable String r3) {
            this.zze = r3;
            return this;
        }

        @NonNull
        public Builder setRoles(@Nullable List<String> r3) {
            if (r3 == null) goto L4;
            r3 = zzfh.zzj(r3);
        L4:
            this.zzh = r3;
            return this;
        }

        @NonNull
        public Builder setSubtype(int r4) throws IllegalArgumentException {
            if (r4 < (-1)) goto L15;
            if (r4 > 5) goto L15;
            if (r4 != 0) goto L8;
        L12:
            this.zzg = r4;
            return this;
        L8:
            if (this.zzb == 1) goto L12;
            throw new IllegalArgumentException("subtypes are only valid for text tracks");
        L15:
            throw new IllegalArgumentException("invalid subtype " + r4);
        }

        @NonNull
        public Builder setLanguage(@NonNull Locale r3) {
            this.zzf = CastUtils.zzb(r3);
            return this;
        }
    }

    static {
        CREATOR = new zzcn();
    }

    MediaTrack(long r3, int r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, int r9, @Nullable List r10, @Nullable JSONObject r11) {
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
        this.zzh = r9;
        this.zzi = r10;
        this.zzj = r11;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof MediaTrack) == true) goto L8;
        return false;
    L8:
        MediaTrack r9 = (MediaTrack) r8;
        JSONObject r3 = this.zzj;
        if (r3 == null) goto L11;
        boolean r4 = false;
    L12:
        JSONObject r5 = r9.zzj;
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
        if (this.zzb == r9.zzb) goto L27;
    L41:
        return false;
    L27:
        if (this.zzc != r9.zzc) goto L41;
        if (CastUtils.zze(this.zzd, r9.zzd) == false) goto L41;
        if (CastUtils.zze(this.zze, r9.zze) == false) goto L41;
        if (CastUtils.zze(this.zzf, r9.zzf) == false) goto L41;
        if (CastUtils.zze(this.zzg, r9.zzg) == false) goto L41;
        if (this.zzh != r9.zzh) goto L41;
        if (CastUtils.zze(this.zzi, r9.zzi) == false) goto L41;
        return true;
    L15:
        r6 = true;
        goto L16
    L11:
        r4 = true;
        goto L12
    }

    @Nullable
    public String getContentId() {
        return this.zzd;
    }

    @Nullable
    public String getContentType() {
        return this.zze;
    }

    @Nullable
    public JSONObject getCustomData() {
        return this.zzj;
    }

    public long getId() {
        return this.zzb;
    }

    @Nullable
    public String getLanguage() {
        return this.zzg;
    }

    @Nullable
    @TargetApi(21)
    public Locale getLanguageLocale() {
        if (TextUtils.isEmpty(this.zzg) == false) goto L7;
        return null;
    L7:
        if (PlatformVersion.isAtLeastLollipop() == true) goto L9;
        String[] r3 = this.zzg.split("-", -1);
        if (r3.length != 1) goto L15;
        return new Locale(r3[0]);
    L15:
        return new Locale(r3[0], r3[1]);
    L9:
        return Locale.forLanguageTag(this.zzg);
    }

    @Nullable
    public String getName() {
        return this.zzf;
    }

    @Nullable
    public List<String> getRoles() {
        return this.zzi;
    }

    public int getSubtype() {
        return this.zzh;
    }

    public int getType() {
        return this.zzc;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.zzb), Integer.valueOf(this.zzc), this.zzd, this.zze, this.zzf, this.zzg, Integer.valueOf(this.zzh), this.zzi, String.valueOf(this.zzj)});
    }

    public void setContentId(@Nullable String r3) {
        this.zzd = r3;
    }

    public void setContentType(@Nullable String r3) {
        this.zze = r3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        JSONObject r6 = this.zzj;
        if (r6 != null) goto L5;
        String r7 = null;
    L6:
        this.zza = r7;
        int r8 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeLong(r4, 2, getId());
        SafeParcelWriter.writeInt(r4, 3, getType());
        SafeParcelWriter.writeString(r4, 4, getContentId(), false);
        SafeParcelWriter.writeString(r4, 5, getContentType(), false);
        SafeParcelWriter.writeString(r4, 6, getName(), false);
        SafeParcelWriter.writeString(r4, 7, getLanguage(), false);
        SafeParcelWriter.writeInt(r4, 8, getSubtype());
        SafeParcelWriter.writeStringList(r4, 9, getRoles(), false);
        SafeParcelWriter.writeString(r4, 10, this.zza, false);
        SafeParcelWriter.finishObjectHeader(r4, r8);
        return;
    L5:
        r7 = r6.toString();
        goto L6
    }

    @NonNull
    public final JSONObject zza() {
        JSONObject r3 = new JSONObject();
        r3.put("trackId", this.zzb);     // Catch: JSONException -> L46
        int r4 = this.zzc;     // Catch: JSONException -> L46
        if (r4 == 1) goto L11;
        if (r4 == 2) goto L10;
        if (r4 != 3) goto L12;
        r3.put("type", SmartPlaylistEntity.FIXED_TYPE_VIDEO);     // Catch: JSONException -> L46
    L12:
        String r5 = this.zzd;     // Catch: JSONException -> L46
        if (r5 == null) goto L15;
        r3.put("trackContentId", r5);     // Catch: JSONException -> L46
    L15:
        String r6 = this.zze;     // Catch: JSONException -> L46
        if (r6 == null) goto L18;
        r3.put("trackContentType", r6);     // Catch: JSONException -> L46
    L18:
        String r7 = this.zzf;     // Catch: JSONException -> L46
        if (r7 == null) goto L22;
        r3.put("name", r7);     // Catch: JSONException -> L46
    L22:
        if (TextUtils.isEmpty(this.zzg) == true) goto L24;
        r3.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, this.zzg);     // Catch: JSONException -> L46
    L24:
        int r8 = this.zzh;     // Catch: JSONException -> L46
        if (r8 == 1) goto L38;
        if (r8 == 2) goto L37;
        if (r8 != 3) goto L30;
        r3.put("subtype", "DESCRIPTIONS");     // Catch: JSONException -> L46
    L40:
        if (this.zzi == null) goto L42;
        r3.put("roles", new JSONArray(this.zzi));     // Catch: JSONException -> L46
    L42:
        JSONObject r9 = this.zzj;     // Catch: JSONException -> L46
        if (r9 == null) goto L45;
        r3.put("customData", r9);     // Catch: JSONException -> L46
        goto L45
    L30:
        if (r8 != 4) goto L32;
        r3.put("subtype", "CHAPTERS");     // Catch: JSONException -> L46
        goto L40
    L32:
        if (r8 != 5) goto L40;
        r3.put("subtype", "METADATA");     // Catch: JSONException -> L46
        goto L40
    L37:
        r3.put("subtype", "CAPTIONS");     // Catch: JSONException -> L46
        goto L40
    L38:
        r3.put("subtype", "SUBTITLES");     // Catch: JSONException -> L46
        goto L40
    L10:
        r3.put("type", "AUDIO");     // Catch: JSONException -> L46
        goto L12
    L11:
        r3.put("type", "TEXT");     // Catch: JSONException -> L46
    L45:
        return r3;
    }
}
