package com.google.android.gms.location;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.location.zzek;

/* JADX INFO: loaded from: classes4.dex */
public interface Geofence {
    public static final int GEOFENCE_TRANSITION_DWELL = 4;
    public static final int GEOFENCE_TRANSITION_ENTER = 1;
    public static final int GEOFENCE_TRANSITION_EXIT = 2;
    public static final long NEVER_EXPIRE = -1;

    public static final class Builder {
        private String zza;

        @TransitionTypes
        private int zzb;
        private long zzc;
        private short zzd;
        private double zze;
        private double zzf;
        private float zzg;
        private int zzh;
        private int zzi;

        public Builder() {
            this.zza = null;
            this.zzb = 3;
            this.zzc = -1;
            this.zzd = -1;
            this.zzh = 0;
            this.zzi = -1;
        }

        @NonNull
        public Geofence build() {
            if (this.zza == null) goto L30;
            int r3 = this.zzb;
            if (r3 == 0) goto L28;
            if ((r3 & 4) == 0) goto L14;
            if (this.zzi >= 0) goto L14;
            throw new IllegalArgumentException("Non-negative loitering delay needs to be set when transition types include GEOFENCE_TRANSITION_DWELL.");
        L14:
            if (this.zzc == Long.MIN_VALUE) goto L26;
            if (this.zzd == (-1)) goto L24;
            if (this.zzh < 0) goto L22;
            return new zzek(this.zza, this.zzb, 1, this.zze, this.zzf, this.zzg, this.zzc, this.zzh, this.zzi);
        L22:
            throw new IllegalArgumentException("Notification responsiveness should be nonnegative.");
        L24:
            throw new IllegalArgumentException("Geofence region not set.");
        L26:
            throw new IllegalArgumentException("Expiration not set.");
        L28:
            throw new IllegalArgumentException("Transitions types not set.");
        L30:
            throw new IllegalArgumentException("Request ID not set.");
        }

        @NonNull
        public Builder setCircularRegion(@FloatRange(from = -90.0d, to = 90.0d) double r6, @FloatRange(from = -180.0d, to = 180.0d) double r8, @FloatRange(from = 0.0d, fromInclusive = false) float r10) {
            boolean r3 = false;
            if (r6 >= (-90.0d)) goto L5;
        L7:
            boolean r4 = false;
        L8:
            StringBuilder r5 = new StringBuilder(String.valueOf(r6).length() + 18);
            r5.append("Invalid latitude: ");
            r5.append(r6);
            Preconditions.checkArgument(r4, r5.toString());
            if (r8 >= (-180.0d)) goto L11;
        L13:
            boolean r7 = false;
        L14:
            StringBuilder r9 = new StringBuilder(String.valueOf(r8).length() + 19);
            r9.append("Invalid longitude: ");
            r9.append(r8);
            Preconditions.checkArgument(r7, r9.toString());
            if (r10 <= 0.0f) goto L17;
            r3 = true;
        L17:
            StringBuilder r11 = new StringBuilder(String.valueOf(r10).length() + 16);
            r11.append("Invalid radius: ");
            r11.append(r10);
            Preconditions.checkArgument(r3, r11.toString());
            this.zzd = 1;
            this.zze = r6;
            this.zzf = r8;
            this.zzg = r10;
            return this;
        L11:
            if (r8 > 180.0d) goto L13;
            r7 = true;
            goto L14
        L5:
            if (r6 > 90.0d) goto L7;
            r4 = true;
            goto L8
        }

        @NonNull
        public Builder setExpirationDuration(long r3) {
            if (r3 >= 0) goto L6;
            this.zzc = -1;
            return this;
        L6:
            this.zzc = DefaultClock.getInstance().elapsedRealtime() + r3;
            return this;
        }

        @NonNull
        public Builder setLoiteringDelay(int r3) {
            this.zzi = r3;
            return this;
        }

        @NonNull
        public Builder setNotificationResponsiveness(@IntRange(from = 0) int r3) {
            this.zzh = r3;
            return this;
        }

        @NonNull
        public Builder setRequestId(@NonNull String r3) {
            this.zza = (String) Preconditions.checkNotNull(r3, "Request ID can't be set to null");
            return this;
        }

        @NonNull
        public Builder setTransitionTypes(@TransitionTypes int r3) {
            this.zzb = r3;
            return this;
        }
    }

    public @interface GeofenceTransition {
    }

    public @interface TransitionTypes {
    }

    long getExpirationTime();

    double getLatitude();

    int getLoiteringDelay();

    double getLongitude();

    int getNotificationResponsiveness();

    float getRadius();

    @NonNull
    String getRequestId();

    @TransitionTypes
    int getTransitionTypes();
}
