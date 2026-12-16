package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "AdBreakStatusCreator")
@SafeParcelable.Reserved({1})
public class AdBreakStatus extends AbstractSafeParcelable {

    @Deprecated
    public static final int AD_BREAK_CLIP_NOT_SKIPPABLE = -1;

    @NonNull
    public static final Parcelable.Creator<AdBreakStatus> CREATOR = null;
    private static final Logger zza = null;

    @SafeParcelable.Field(getter = "getCurrentBreakTimeInMs", id = 2)
    private final long zzb;

    @SafeParcelable.Field(getter = "getCurrentBreakClipTimeInMs", id = 3)
    private final long zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getBreakId", id = 4)
    private final String zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getBreakClipId", id = 5)
    private final String zze;

    @SafeParcelable.Field(getter = "getWhenSkippableInMs", id = 6)
    private final long zzf;

    public static class Builder {
        private long zza;
        private long zzb;
        private String zzc;
        private String zzd;
        private long zze;

        public Builder() {
            this.zze = -1;
        }

        @NonNull
        public AdBreakStatus build() {
            return new AdBreakStatus(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
        }

        @NonNull
        public Builder setBreakClipId(@NonNull String r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        public Builder setBreakId(@NonNull String r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setCurrentBreakClipTimeInMs(long r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setCurrentBreakTimeInMs(long r3) {
            this.zza = r3;
            return this;
        }

        @NonNull
        public Builder setWhenSkippableInMs(long r3) {
            this.zze = r3;
            return this;
        }
    }

    static {
        zza = new Logger("AdBreakStatus");
        CREATOR = new zzc();
    }

    @SafeParcelable.Constructor
    AdBreakStatus(@SafeParcelable.Param(id = 2) long r3, @SafeParcelable.Param(id = 3) long r4, @Nullable @SafeParcelable.Param(id = 4) String r5, @Nullable @SafeParcelable.Param(id = 5) String r6, @SafeParcelable.Param(id = 6) long r7) {
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
    }

    @Nullable
    static AdBreakStatus zza(@Nullable JSONObject r14) {
        if (r14 != null) goto L6;
        return null;
    L6:
        if (r14.has("currentBreakTime") == true) goto L8;
    L19:
        return null;
    L8:
        if (r14.has("currentBreakClipTime") == false) goto L19;
        long r6 = CastUtils.secToMillisec(r14.getLong("currentBreakTime"));     // Catch: JSONException -> L14
        long r8 = CastUtils.secToMillisec(r14.getLong("currentBreakClipTime"));     // Catch: JSONException -> L14
        String r10 = CastUtils.optStringOrNull(r14, "breakId");     // Catch: JSONException -> L14
        String r11 = CastUtils.optStringOrNull(r14, "breakClipId");     // Catch: JSONException -> L14
        long r4 = r14.optLong("whenSkippable", -1);     // Catch: JSONException -> L14
        if (r4 == (-1)) goto L16;
        r4 = CastUtils.secToMillisec(r4);     // Catch: JSONException -> L14
    L16:
        return new AdBreakStatus(r6, r8, r10, r11, r4);
    L14:
        e = move-exception;
        zza.e(e, "Error while creating an AdBreakClipInfo from JSON", new Object[0]);
        goto L19
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof AdBreakStatus) == true) goto L8;
        return false;
    L8:
        AdBreakStatus r9 = (AdBreakStatus) r8;
        if (this.zzb == r9.zzb) goto L11;
    L19:
        return false;
    L11:
        if (this.zzc != r9.zzc) goto L19;
        if (CastUtils.zze(this.zzd, r9.zzd) == false) goto L19;
        if (CastUtils.zze(this.zze, r9.zze) == false) goto L19;
        if (this.zzf != r9.zzf) goto L19;
        return true;
    }

    @Nullable
    public String getBreakClipId() {
        return this.zze;
    }

    @Nullable
    public String getBreakId() {
        return this.zzd;
    }

    public long getCurrentBreakClipTimeInMs() {
        return this.zzc;
    }

    public long getCurrentBreakTimeInMs() {
        return this.zzb;
    }

    public long getWhenSkippableInMs() {
        return this.zzf;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.zzb), Long.valueOf(this.zzc), this.zzd, this.zze, Long.valueOf(this.zzf)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeLong(r4, 2, getCurrentBreakTimeInMs());
        SafeParcelWriter.writeLong(r4, 3, getCurrentBreakClipTimeInMs());
        SafeParcelWriter.writeString(r4, 4, getBreakId(), false);
        SafeParcelWriter.writeString(r4, 5, getBreakClipId(), false);
        SafeParcelWriter.writeLong(r4, 6, getWhenSkippableInMs());
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    final JSONObject zzb() {
        JSONObject r3 = new JSONObject();
        r3.put("currentBreakTime", CastUtils.millisecToSec(this.zzb));     // Catch: JSONException -> L7
        r3.put("currentBreakClipTime", CastUtils.millisecToSec(this.zzc));     // Catch: JSONException -> L7
        r3.putOpt("breakId", this.zzd);     // Catch: JSONException -> L7
        r3.putOpt("breakClipId", this.zze);     // Catch: JSONException -> L7
        long r4 = this.zzf;     // Catch: JSONException -> L7
        if (r4 == (-1)) goto L9;
        r3.put("whenSkippable", CastUtils.millisecToSec(r4));     // Catch: JSONException -> L7
        return r3;
    L9:
        return r3;
    L7:
        e = move-exception;
        zza.e(e, "Error transforming AdBreakStatus into JSONObject", new Object[0]);
        return new JSONObject();
    }
}
