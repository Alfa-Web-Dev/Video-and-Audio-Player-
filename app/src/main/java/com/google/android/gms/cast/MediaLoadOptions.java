package com.google.android.gms.cast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MediaLoadOptions {
    public static final double PLAYBACK_RATE_MAX = 2.0d;
    public static final double PLAYBACK_RATE_MIN = 0.5d;
    private final boolean zza;
    private final long zzb;
    private final double zzc;

    @Nullable
    private final long[] zzd;

    @Nullable
    private final JSONObject zze;

    @Nullable
    private final String zzf;

    @Nullable
    private final String zzg;

    public static class Builder {
        private boolean zza;
        private long zzb;
        private double zzc;
        private long[] zzd;

        @Nullable
        private JSONObject zze;

        @Nullable
        private String zzf;

        @Nullable
        private String zzg;

        public Builder() {
            this.zza = true;
            this.zzb = -1;
            this.zzc = 1.0d;
        }

        @NonNull
        public MediaLoadOptions build() {
            return new MediaLoadOptions(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, null);
        }

        @NonNull
        public Builder setActiveTrackIds(@NonNull long[] r3) {
            this.zzd = r3;
            return this;
        }

        @NonNull
        public Builder setAutoplay(boolean r3) {
            this.zza = r3;
            return this;
        }

        @NonNull
        public Builder setCredentials(@Nullable String r3) {
            this.zzf = r3;
            return this;
        }

        @NonNull
        public Builder setCredentialsType(@Nullable String r3) {
            this.zzg = r3;
            return this;
        }

        @NonNull
        public Builder setCustomData(@Nullable JSONObject r3) {
            this.zze = r3;
            return this;
        }

        @NonNull
        public Builder setPlayPosition(long r3) {
            this.zzb = r3;
            return this;
        }

        @NonNull
        public Builder setPlaybackRate(double r3) {
            if (Double.compare(r3, 2.0d) > 0) goto L9;
            if (Double.compare(r3, 0.5d) < 0) goto L9;
            this.zzc = r3;
            return this;
        L9:
            throw new IllegalArgumentException("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
        }
    }

    /* synthetic */ MediaLoadOptions(boolean r3, long r4, double r5, long[] r6, JSONObject r7, String r8, String r9, zzca r10) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
    }

    @Nullable
    public long[] getActiveTrackIds() {
        return this.zzd;
    }

    public boolean getAutoplay() {
        return this.zza;
    }

    @Nullable
    public String getCredentials() {
        return this.zzf;
    }

    @Nullable
    public String getCredentialsType() {
        return this.zzg;
    }

    @Nullable
    public JSONObject getCustomData() {
        return this.zze;
    }

    public long getPlayPosition() {
        return this.zzb;
    }

    public double getPlaybackRate() {
        return this.zzc;
    }
}
