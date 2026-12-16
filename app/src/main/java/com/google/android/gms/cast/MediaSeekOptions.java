package com.google.android.gms.cast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MediaSeekOptions {
    public static final int RESUME_STATE_PAUSE = 2;
    public static final int RESUME_STATE_PLAY = 1;
    public static final int RESUME_STATE_UNCHANGED = 0;
    private final long zza;
    private final int zzb;
    private final boolean zzc;

    @Nullable
    private final JSONObject zzd;

    public static class Builder {
        private long zza;
        private int zzb;
        private boolean zzc;

        @Nullable
        private JSONObject zzd;

        public Builder() {
            this.zzb = 0;
        }

        @NonNull
        public MediaSeekOptions build() {
            return new MediaSeekOptions(this.zza, this.zzb, this.zzc, this.zzd, null);
        }

        @NonNull
        public Builder setCustomData(@Nullable JSONObject r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        public Builder setIsSeekToInfinite(boolean r3) {
            this.zzc = r3;
            return this;
        }

        @NonNull
        public Builder setPosition(long r3) {
            this.zza = r3;
            return this;
        }

        @NonNull
        public Builder setResumeState(int r3) {
            this.zzb = r3;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ResumeState {
    }

    /* synthetic */ MediaSeekOptions(long r3, int r4, boolean r5, JSONObject r6, zzcl r7) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof MediaSeekOptions) == true) goto L8;
        return false;
    L8:
        MediaSeekOptions r9 = (MediaSeekOptions) r8;
        if (this.zza == r9.zza) goto L11;
    L17:
        return false;
    L11:
        if (this.zzb != r9.zzb) goto L17;
        if (this.zzc != r9.zzc) goto L17;
        if (Objects.equal(this.zzd, r9.zzd) == false) goto L17;
        return true;
    }

    @Nullable
    public JSONObject getCustomData() {
        return this.zzd;
    }

    public long getPosition() {
        return this.zza;
    }

    public int getResumeState() {
        return this.zzb;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.zza), Integer.valueOf(this.zzb), Boolean.valueOf(this.zzc), this.zzd});
    }

    public boolean isSeekToInfinite() {
        return this.zzc;
    }
}
