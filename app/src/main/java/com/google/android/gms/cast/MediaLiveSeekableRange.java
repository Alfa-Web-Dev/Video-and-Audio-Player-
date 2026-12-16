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
@SafeParcelable.Class(creator = "MediaLiveSeekableRangeCreator")
@SafeParcelable.Reserved({1})
public class MediaLiveSeekableRange extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MediaLiveSeekableRange> CREATOR = null;
    private static final Logger zza = null;

    @SafeParcelable.Field(getter = "getStartTime", id = 2)
    private final long zzb;

    @SafeParcelable.Field(getter = "getEndTime", id = 3)
    private final long zzc;

    @SafeParcelable.Field(getter = "isMovingWindow", id = 4)
    private final boolean zzd;

    @SafeParcelable.Field(getter = "isLiveDone", id = 5)
    private final boolean zze;

    public static class Builder {
        private long zza;
        private long zzb;
        private boolean zzc;
        private boolean zzd;

        public Builder() {
        }

        @NonNull
        public MediaLiveSeekableRange build() {
            return new MediaLiveSeekableRange(this.zza, this.zzb, this.zzc, this.zzd);
        }

        @NonNull
        public Builder setEndTime(long r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setIsLiveDone(boolean r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        public Builder setIsMovingWindow(boolean r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setStartTime(long r3) {
            this.zza = r3;
            return this;
        }
    }

    static {
        zza = new Logger("MediaLiveSeekableRange");
        CREATOR = new zzbz();
    }

    @SafeParcelable.Constructor
    MediaLiveSeekableRange(@SafeParcelable.Param(id = 2) long r3, @SafeParcelable.Param(id = 3) long r5, @SafeParcelable.Param(id = 4) boolean r7, @SafeParcelable.Param(id = 5) boolean r8) {
        this.zzb = Math.max(r3, 0);
        this.zzc = Math.max(r5, 0);
        this.zzd = r7;
        this.zze = r8;
    }

    @Nullable
    static MediaLiveSeekableRange zza(@Nullable JSONObject r12) {
        if (r12 != null) goto L6;
        return null;
    L6:
        if (r12.has("start") == true) goto L8;
    L13:
        return null;
    L8:
        if (r12.has("end") == false) goto L13;
        return new MediaLiveSeekableRange(CastUtils.secToMillisec(r12.getDouble("start")), CastUtils.secToMillisec(r12.getDouble("end")), r12.optBoolean("isMovingWindow"), r12.optBoolean("isLiveDone"));
    L12:
        zza.e("Ignoring Malformed MediaLiveSeekableRange: ".concat(r12.toString()), new Object[0]);
        goto L13
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof MediaLiveSeekableRange) == true) goto L8;
        return false;
    L8:
        MediaLiveSeekableRange r9 = (MediaLiveSeekableRange) r8;
        if (this.zzb == r9.zzb) goto L11;
    L17:
        return false;
    L11:
        if (this.zzc != r9.zzc) goto L17;
        if (this.zzd != r9.zzd) goto L17;
        if (this.zze != r9.zze) goto L17;
        return true;
    }

    public long getEndTime() {
        return this.zzc;
    }

    public long getStartTime() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.zzb), Long.valueOf(this.zzc), Boolean.valueOf(this.zzd), Boolean.valueOf(this.zze)});
    }

    public boolean isLiveDone() {
        return this.zze;
    }

    public boolean isMovingWindow() {
        return this.zzd;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeLong(r4, 2, getStartTime());
        SafeParcelWriter.writeLong(r4, 3, getEndTime());
        SafeParcelWriter.writeBoolean(r4, 4, isMovingWindow());
        SafeParcelWriter.writeBoolean(r4, 5, isLiveDone());
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    final JSONObject zzb() {
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L4
        r3.put("start", CastUtils.millisecToSec(this.zzb));     // Catch: JSONException -> L4
        r3.put("end", CastUtils.millisecToSec(this.zzc));     // Catch: JSONException -> L4
        r3.put("isMovingWindow", this.zzd);     // Catch: JSONException -> L4
        r3.put("isLiveDone", this.zze);     // Catch: JSONException -> L4
        return r3;
    L4:
        zza.e("Error transforming MediaLiveSeekableRange into JSONObject", new Object[0]);
        return new JSONObject();
    }
}
