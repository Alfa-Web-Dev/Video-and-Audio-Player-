package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "VideoInfoCreator")
@SafeParcelable.Reserved({1})
public final class VideoInfo extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<VideoInfo> CREATOR = null;
    public static final int HDR_TYPE_DV = 3;
    public static final int HDR_TYPE_HDR = 4;
    public static final int HDR_TYPE_HDR10 = 2;
    public static final int HDR_TYPE_SDR = 1;
    public static final int HDR_TYPE_UNKNOWN = 0;
    private static final Logger zza = null;

    @SafeParcelable.Field(getter = "getWidth", id = 2)
    private final int zzb;

    @SafeParcelable.Field(getter = "getHeight", id = 3)
    private final int zzc;

    @SafeParcelable.Field(getter = "getHdrType", id = 4)
    private final int zzd;

    public static class Builder {
        private int zza;
        private int zzb;
        private int zzc;

        public Builder() {
        }

        @NonNull
        public VideoInfo build() {
            return new VideoInfo(this.zza, this.zzb, this.zzc);
        }

        @NonNull
        public Builder setHdrType(int r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setHeight(int r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setWidth(int r3) {
            this.zza = r3;
            return this;
        }
    }

    static {
        zza = new Logger("VideoInfo");
        CREATOR = new zzdu();
    }

    @SafeParcelable.Constructor
    VideoInfo(@SafeParcelable.Param(id = 2) int r3, @SafeParcelable.Param(id = 3) int r4, @SafeParcelable.Param(id = 4) int r5) {
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
    }

    @Nullable
    static VideoInfo zza(@Nullable JSONObject r6) {
        if (r6 != null) goto L34;
        return null;
    L34:
        String r3 = r6.getString("hdrType");     // Catch: JSONException -> L31
        int r4 = r3.hashCode();     // Catch: JSONException -> L31
        if (r4 == 3218) goto L26;
        if (r4 == 103158) goto L23;
        if (r4 == 113729) goto L20;
        if (r4 == 99136405) goto L17;
    L28:
        zza.d("Unknown HDR type: %s", new Object[]{r3});     // Catch: JSONException -> L31
        int r5 = 0;
    L29:
        return new VideoInfo(r6.getInt("width"), r6.getInt("height"), r5);
    L17:
        if (r3.equals("hdr10") == false) goto L28;
        r5 = 2;
        goto L29
    L20:
        if (r3.equals("sdr") == false) goto L28;
        r5 = 1;
        goto L29
    L23:
        if (r3.equals("hdr") == false) goto L28;
        r5 = 4;
        goto L29
    L26:
        if (r3.equals("dv") == false) goto L28;
        r5 = 3;
    L31:
        e = move-exception;
        zza.d(e, "Error while creating a VideoInfo instance from JSON", new Object[0]);
        return null;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof VideoInfo) == true) goto L8;
        return false;
    L8:
        VideoInfo r6 = (VideoInfo) r5;
        if (this.zzc == r6.getHeight()) goto L11;
    L15:
        return false;
    L11:
        if (this.zzb != r6.getWidth()) goto L15;
        if (this.zzd != r6.getHdrType()) goto L15;
        return true;
    }

    public int getHdrType() {
        return this.zzd;
    }

    public int getHeight() {
        return this.zzc;
    }

    public int getWidth() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), Integer.valueOf(this.zzd)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 2, getWidth());
        SafeParcelWriter.writeInt(r3, 3, getHeight());
        SafeParcelWriter.writeInt(r3, 4, getHdrType());
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }

    final JSONObject zzb() {
        JSONObject r3 = new JSONObject();
        r3.put("width", this.zzb);     // Catch: JSONException -> L18
        r3.put("height", this.zzc);     // Catch: JSONException -> L18
        int r4 = this.zzd;     // Catch: JSONException -> L18
        if (r4 != 1) goto L6;
        String r5 = "sdr";
    L16:
        r3.put("hdrType", r5);     // Catch: JSONException -> L18
        return r3;
    L6:
        if (r4 != 2) goto L8;
        r5 = "hdr10";
        goto L16
    L8:
        if (r4 != 3) goto L10;
        r5 = "dv";
        goto L16
    L10:
        if (r4 == 4) goto L12;
        r5 = null;
        goto L16
    L12:
        r5 = "hdr";
    L18:
        zza.e("Failed to transform VideoInfo into Json", new Object[0]);
        return new JSONObject();
    }
}
