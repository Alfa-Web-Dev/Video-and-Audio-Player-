package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "AdBreakInfoCreator")
@SafeParcelable.Reserved({1})
public class AdBreakInfo extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AdBreakInfo> CREATOR = null;

    @SafeParcelable.Field(getter = "getPlaybackPositionInMs", id = 2)
    private final long zza;

    @SafeParcelable.Field(getter = "getId", id = 3)
    private final String zzb;

    @SafeParcelable.Field(getter = "getDurationInMs", id = 4)
    private final long zzc;

    @SafeParcelable.Field(getter = "isWatched", id = 5)
    private final boolean zzd;

    @SafeParcelable.Field(getter = "getBreakClipIds", id = 6)
    private final String[] zze;

    @SafeParcelable.Field(getter = "isEmbedded", id = 7)
    private final boolean zzf;

    @SafeParcelable.Field(getter = "isExpanded", id = 8)
    private final boolean zzg;

    public static class Builder {
        private final long zza;
        private String zzb;
        private long zzc;
        private boolean zzd;
        private boolean zze;
        private String[] zzf;
        private boolean zzg;

        public Builder(long r3) {
            this.zza = r3;
        }

        @NonNull
        public AdBreakInfo build() {
            return new AdBreakInfo(this.zza, this.zzb, this.zzc, this.zzd, this.zzf, this.zze, this.zzg);
        }

        @NonNull
        public Builder setBreakClipIds(@NonNull String[] r3) {
            this.zzf = r3;
            return this;
        }

        @NonNull
        public Builder setDurationInMs(long r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setId(@NonNull String r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setIsEmbedded(boolean r3) {
            this.zze = r3;
            return this;
        }

        @NonNull
        @KeepForSdk
        public Builder setIsExpanded(boolean r3) {
            this.zzg = r3;
            return this;
        }

        @NonNull
        public Builder setIsWatched(boolean r3) {
            this.zzd = r3;
            return this;
        }
    }

    static {
        CREATOR = new zzb();
    }

    @SafeParcelable.Constructor
    public AdBreakInfo(@SafeParcelable.Param(id = 2) long r3, @NonNull @SafeParcelable.Param(id = 3) String r4, @SafeParcelable.Param(id = 4) long r5, @SafeParcelable.Param(id = 5) boolean r6, @NonNull @SafeParcelable.Param(id = 6) String[] r7, @SafeParcelable.Param(id = 7) boolean r8, @SafeParcelable.Param(id = 8) boolean r9) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof AdBreakInfo) == true) goto L8;
        return false;
    L8:
        AdBreakInfo r9 = (AdBreakInfo) r8;
        if (CastUtils.zze(this.zzb, r9.zzb) == true) goto L11;
    L23:
        return false;
    L11:
        if (this.zza != r9.zza) goto L23;
        if (this.zzc != r9.zzc) goto L23;
        if (this.zzd != r9.zzd) goto L23;
        if (Arrays.equals(this.zze, r9.zze) == false) goto L23;
        if (this.zzf != r9.zzf) goto L23;
        if (this.zzg != r9.zzg) goto L23;
        return true;
    }

    @NonNull
    public String[] getBreakClipIds() {
        return this.zze;
    }

    public long getDurationInMs() {
        return this.zzc;
    }

    @NonNull
    public String getId() {
        return this.zzb;
    }

    public long getPlaybackPositionInMs() {
        return this.zza;
    }

    public int hashCode() {
        return this.zzb.hashCode();
    }

    public boolean isEmbedded() {
        return this.zzf;
    }

    @KeepForSdk
    public boolean isExpanded() {
        return this.zzg;
    }

    public boolean isWatched() {
        return this.zzd;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r6, int r7) {
        int r8 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeLong(r6, 2, getPlaybackPositionInMs());
        SafeParcelWriter.writeString(r6, 3, getId(), false);
        SafeParcelWriter.writeLong(r6, 4, getDurationInMs());
        SafeParcelWriter.writeBoolean(r6, 5, isWatched());
        SafeParcelWriter.writeStringArray(r6, 6, getBreakClipIds(), false);
        SafeParcelWriter.writeBoolean(r6, 7, isEmbedded());
        SafeParcelWriter.writeBoolean(r6, 8, isExpanded());
        SafeParcelWriter.finishObjectHeader(r6, r8);
    }

    @NonNull
    public final JSONObject zza() {
        JSONObject r3 = new JSONObject();
        r3.put("id", this.zzb);     // Catch: JSONException -> L10
        r3.put("position", CastUtils.millisecToSec(this.zza));     // Catch: JSONException -> L10
        r3.put("isWatched", this.zzd);     // Catch: JSONException -> L10
        r3.put("isEmbedded", this.zzf);     // Catch: JSONException -> L10
        r3.put(TypedValues.TransitionType.S_DURATION, CastUtils.millisecToSec(this.zzc));     // Catch: JSONException -> L10
        r3.put("expanded", this.zzg);     // Catch: JSONException -> L10
        if (this.zze == null) goto L9;
        JSONArray r4 = new JSONArray();     // Catch: JSONException -> L10
        String[] r5 = this.zze;     // Catch: JSONException -> L10
        int r6 = r5.length;     // Catch: JSONException -> L10
        int r7 = 0;
    L6:
        if (r7 >= r6) goto L8;
        r4.put(r5[r7]);     // Catch: JSONException -> L10
        r7 = r7 + 1;     // Catch: JSONException -> L10
        goto L6
    L8:
        r3.put("breakClipIds", r4);     // Catch: JSONException -> L10
    L9:
        return r3;
    }
}
