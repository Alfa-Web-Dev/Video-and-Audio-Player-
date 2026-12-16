package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.WorkSourceUtil;
import com.google.android.gms.internal.location.zzeo;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "LocationRequestCreator")
@SafeParcelable.Reserved({4, 5, 14, 1000})
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = null;

    @Deprecated
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 102;

    @Deprecated
    public static final int PRIORITY_HIGH_ACCURACY = 100;

    @Deprecated
    public static final int PRIORITY_LOW_POWER = 104;

    @Deprecated
    public static final int PRIORITY_NO_POWER = 105;

    @SafeParcelable.Field(defaultValueUnchecked = "Priority.PRIORITY_BALANCED_POWER_ACCURACY", getter = "getPriority", id = 1)
    private int zza;

    @SafeParcelable.Field(defaultValue = "3600000", getter = "getIntervalMillis", id = 2)
    private long zzb;

    @SafeParcelable.Field(defaultValue = "600000", getter = "getMinUpdateIntervalMillis", id = 3)
    private long zzc;

    @SafeParcelable.Field(defaultValue = "0", getter = "getMaxUpdateDelayMillis", id = 8)
    private long zzd;

    @SafeParcelable.Field(defaultValueUnchecked = "Long.MAX_VALUE", getter = "getDurationMillis", id = 10)
    private long zze;

    @SafeParcelable.Field(defaultValueUnchecked = "Integer.MAX_VALUE", getter = "getMaxUpdates", id = 6)
    private int zzf;

    @SafeParcelable.Field(defaultValue = "0", getter = "getMinUpdateDistanceMeters", id = 7)
    private float zzg;

    @SafeParcelable.Field(defaultValue = "false", getter = "isWaitForAccurateLocation", id = 9)
    private boolean zzh;

    @SafeParcelable.Field(defaultValueUnchecked = "-1", getter = "getMaxUpdateAgeMillis", id = 11)
    private long zzi;

    @SafeParcelable.Field(defaultValueUnchecked = "Granularity.GRANULARITY_PERMISSION_LEVEL", getter = "getGranularity", id = 12)
    private final int zzj;

    @SafeParcelable.Field(defaultValueUnchecked = "ThrottleBehavior.THROTTLE_BACKGROUND", getter = "getThrottleBehavior", id = 13)
    private final int zzk;

    @SafeParcelable.Field(defaultValue = "false", getter = "isBypass", id = 15)
    private final boolean zzl;

    @SafeParcelable.Field(defaultValueUnchecked = "new android.os.WorkSource()", getter = "getWorkSource", id = 16)
    private final WorkSource zzm;

    @Nullable
    @SafeParcelable.Field(getter = "getImpersonation", id = 17)
    private final com.google.android.gms.internal.location.zze zzn;

    public static final class Builder {
        public static final long IMPLICIT_MAX_UPDATE_AGE = -1;
        public static final long IMPLICIT_MIN_UPDATE_INTERVAL = -1;
        private int zza;
        private long zzb;
        private long zzc;
        private long zzd;
        private long zze;
        private int zzf;
        private float zzg;
        private boolean zzh;
        private long zzi;
        private int zzj;
        private int zzk;
        private boolean zzl;

        @Nullable
        private WorkSource zzm;

        @Nullable
        private com.google.android.gms.internal.location.zze zzn;

        public Builder(int r3, long r4) {
            this(r4);
            setPriority(r3);
        }

        @NonNull
        public LocationRequest build() {
            int r3 = this.zza;
            long r4 = this.zzb;
            long r5 = this.zzc;
            if (r5 != (-1)) goto L6;
            r5 = r4;
        L9:
            long r9 = Math.max(this.zzd, this.zzb);
            long r11 = this.zze;
            int r13 = this.zzf;
            float r14 = this.zzg;
            boolean r15 = this.zzh;
            long r7 = this.zzi;
            if (r7 != (-1)) goto L13;
            r7 = this.zzb;
        L13:
            return new LocationRequest(r3, r4, r5, r9, Long.MAX_VALUE, r11, r13, r14, r15, r7, this.zzj, this.zzk, this.zzl, new WorkSource(this.zzm), this.zzn);
        L6:
            if (r3 == 105) goto L9;
            r5 = Math.min(r5, r4);
            goto L9
        }

        @NonNull
        public Builder setDurationMillis(long r3) {
            if (r3 <= 0) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.checkArgument(r4, "durationMillis must be greater than 0");
            this.zze = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }

        @NonNull
        public Builder setGranularity(int r3) {
            zzq.zza(r3);
            this.zzj = r3;
            return this;
        }

        @NonNull
        public Builder setIntervalMillis(long r3) {
            if (r3 < 0) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.checkArgument(r4, "intervalMillis must be greater than or equal to 0");
            this.zzb = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }

        @NonNull
        public Builder setMaxUpdateAgeMillis(long r5) {
            boolean r3 = true;
            if (r5 != (-1)) goto L5;
        L8:
            Preconditions.checkArgument(r3, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
            this.zzi = r5;
            return this;
        L5:
            if (r5 >= 0) goto L8;
            r3 = false;
            goto L8
        }

        @NonNull
        public Builder setMaxUpdateDelayMillis(long r3) {
            if (r3 < 0) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.checkArgument(r4, "maxUpdateDelayMillis must be greater than or equal to 0");
            this.zzd = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }

        @NonNull
        public Builder setMaxUpdates(int r3) {
            if (r3 <= 0) goto L4;
            boolean r4 = true;
        L5:
            Preconditions.checkArgument(r4, "maxUpdates must be greater than 0");
            this.zzf = r3;
            return this;
        L4:
            r4 = false;
            goto L5
        }

        @NonNull
        public Builder setMinUpdateDistanceMeters(float r3) {
            if (r3 < 0.0f) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.checkArgument(r4, "minUpdateDistanceMeters must be greater than or equal to 0");
            this.zzg = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }

        @NonNull
        public Builder setMinUpdateIntervalMillis(long r5) {
            boolean r3 = true;
            if (r5 != (-1)) goto L5;
        L8:
            Preconditions.checkArgument(r3, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL");
            this.zzc = r5;
            return this;
        L5:
            if (r5 >= 0) goto L8;
            r3 = false;
            goto L8
        }

        @NonNull
        public Builder setPriority(int r3) {
            zzan.zza(r3);
            this.zza = r3;
            return this;
        }

        @NonNull
        public Builder setWaitForAccurateLocation(boolean r3) {
            this.zzh = r3;
            return this;
        }

        @NonNull
        public final Builder zza(int r3) {
            zzar.zza(r3);
            this.zzk = r3;
            return this;
        }

        @NonNull
        @RequiresPermission(anyOf = {"android.permission.WRITE_SECURE_SETTINGS", "android.permission.LOCATION_BYPASS"})
        public final Builder zzb(boolean r3) {
            this.zzl = r3;
            return this;
        }

        @NonNull
        @RequiresPermission("android.permission.UPDATE_DEVICE_STATS")
        public final Builder zzc(@Nullable WorkSource r3) {
            this.zzm = r3;
            return this;
        }

        public Builder(long r5) {
            this.zza = 102;
            this.zzc = -1;
            this.zzd = 0;
            this.zze = Long.MAX_VALUE;
            this.zzf = Integer.MAX_VALUE;
            this.zzg = 0.0f;
            this.zzh = true;
            this.zzi = -1;
            this.zzj = 0;
            this.zzk = 0;
            this.zzl = false;
            this.zzm = null;
            this.zzn = null;
            setIntervalMillis(r5);
        }

        public Builder(@NonNull LocationRequest r4) {
            this(r4.getPriority(), r4.getIntervalMillis());
            setMinUpdateIntervalMillis(r4.getMinUpdateIntervalMillis());
            setMaxUpdateDelayMillis(r4.getMaxUpdateDelayMillis());
            setDurationMillis(r4.getDurationMillis());
            setMaxUpdates(r4.getMaxUpdates());
            setMinUpdateDistanceMeters(r4.getMinUpdateDistanceMeters());
            setWaitForAccurateLocation(r4.isWaitForAccurateLocation());
            setMaxUpdateAgeMillis(r4.getMaxUpdateAgeMillis());
            setGranularity(r4.getGranularity());
            int r3 = r4.zza();
            zzar.zza(r3);
            this.zzk = r3;
            this.zzl = r4.zzb();
            this.zzm = r4.zzc();
            com.google.android.gms.internal.location.zze r5 = r4.zzd();
            boolean r6 = true;
            if (r5 != null) goto L5;
        L8:
            Preconditions.checkArgument(r6);
            this.zzn = r5;
            return;
        L5:
            if (r5.zza() == false) goto L8;
            r6 = false;
            goto L8
        }
    }

    static {
        CREATOR = new zzaf();
    }

    @Deprecated
    public LocationRequest() {
        this(102, 3600000, 600000, 0, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000, 0, 0, false, new WorkSource(), null);
    }

    @NonNull
    @Deprecated
    public static LocationRequest create() {
        return new LocationRequest(102, 3600000, 600000, 0, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000, 0, 0, false, new WorkSource(), null);
    }

    private static String zze(long r3) {
        if (r3 != Long.MAX_VALUE) goto L7;
        return "∞";
    L7:
        return zzeo.zzb(r3);
    }

    public boolean equals(@Nullable Object r7) {
        if ((r7 instanceof LocationRequest) == false) goto L38;
        LocationRequest r8 = (LocationRequest) r7;
        if (this.zza != r8.zza) goto L38;
        if (isPassive() == true) goto L11;
        if (this.zzb != r8.zzb) goto L38;
    L11:
        if (this.zzc != r8.zzc) goto L38;
        if (isBatched() != r8.isBatched()) goto L38;
        if (isBatched() == false) goto L19;
        if (this.zzd != r8.zzd) goto L38;
    L19:
        if (this.zze != r8.zze) goto L38;
        if (this.zzf != r8.zzf) goto L38;
        if (this.zzg != r8.zzg) goto L38;
        if (this.zzh != r8.zzh) goto L38;
        if (this.zzj != r8.zzj) goto L38;
        if (this.zzk != r8.zzk) goto L38;
        if (this.zzl != r8.zzl) goto L38;
        if (this.zzm.equals(r8.zzm) == false) goto L38;
        if (Objects.equal(this.zzn, r8.zzn) == false) goto L38;
        return true;
    L38:
        return false;
    }

    @Pure
    public long getDurationMillis() {
        return this.zze;
    }

    @Deprecated
    @Pure
    public long getExpirationTime() {
        long r3 = SystemClock.elapsedRealtime();
        long r4 = this.zze;
        long r5 = r3 + r4;
        if (((r3 ^ r5) & (r4 ^ r5)) >= 0) goto L6;
        return Long.MAX_VALUE;
    L6:
        return r5;
    }

    @Deprecated
    @Pure
    public long getFastestInterval() {
        return getMinUpdateIntervalMillis();
    }

    @Pure
    public int getGranularity() {
        return this.zzj;
    }

    @Deprecated
    @Pure
    public long getInterval() {
        return getIntervalMillis();
    }

    @Pure
    public long getIntervalMillis() {
        return this.zzb;
    }

    @Pure
    public long getMaxUpdateAgeMillis() {
        return this.zzi;
    }

    @Pure
    public long getMaxUpdateDelayMillis() {
        return this.zzd;
    }

    @Pure
    public int getMaxUpdates() {
        return this.zzf;
    }

    @Deprecated
    @Pure
    public long getMaxWaitTime() {
        return Math.max(this.zzd, this.zzb);
    }

    @Pure
    public float getMinUpdateDistanceMeters() {
        return this.zzg;
    }

    @Pure
    public long getMinUpdateIntervalMillis() {
        return this.zzc;
    }

    @Deprecated
    @Pure
    public int getNumUpdates() {
        return getMaxUpdates();
    }

    @Pure
    public int getPriority() {
        return this.zza;
    }

    @Deprecated
    @Pure
    public float getSmallestDisplacement() {
        return getMinUpdateDistanceMeters();
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza), Long.valueOf(this.zzb), Long.valueOf(this.zzc), this.zzm});
    }

    @Pure
    public boolean isBatched() {
        long r3 = this.zzd;
        if (r3 > 0) goto L5;
        return false;
    L5:
        if ((r3 >> 1) < this.zzb) goto L9;
        return true;
    L9:
        return false;
    }

    @Deprecated
    @Pure
    public boolean isFastestIntervalExplicitlySet() {
        return true;
    }

    @Pure
    public boolean isPassive() {
        if (this.zza != 105) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isWaitForAccurateLocation() {
        return this.zzh;
    }

    @NonNull
    @Deprecated
    public LocationRequest setExpirationDuration(long r3) {
        if (r3 <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.checkArgument(r4, "durationMillis must be greater than 0");
        this.zze = r3;
        return this;
    L5:
        r4 = false;
        goto L6
    }

    @NonNull
    @Deprecated
    public LocationRequest setExpirationTime(long r3) {
        this.zze = Math.max(1, r3 - SystemClock.elapsedRealtime());
        return this;
    }

    @NonNull
    @Deprecated
    public LocationRequest setFastestInterval(long r4) {
        Object[] r3 = {Long.valueOf(r4)};
        if (r4 < 0) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.checkArgument(r5, "illegal fastest interval: %d", r3);
        this.zzc = r4;
        return this;
    L5:
        r5 = false;
        goto L6
    }

    @NonNull
    @Deprecated
    public LocationRequest setInterval(long r9) {
        if (r9 < 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.checkArgument(r3, "intervalMillis must be greater than or equal to 0");
        long r4 = this.zzc;
        long r5 = this.zzb;
        if (r4 != (r5 / 6)) goto L10;
        this.zzc = r9 / 6;
    L10:
        if (this.zzi != r5) goto L12;
        this.zzi = r9;
    L12:
        this.zzb = r9;
        return this;
    L5:
        r3 = false;
        goto L6
    }

    @NonNull
    @Deprecated
    public LocationRequest setMaxWaitTime(long r4) {
        Object[] r3 = {Long.valueOf(r4)};
        if (r4 < 0) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.checkArgument(r5, "illegal max wait time: %d", r3);
        this.zzd = r4;
        return this;
    L5:
        r5 = false;
        goto L6
    }

    @NonNull
    @Deprecated
    public LocationRequest setNumUpdates(int r4) {
        if (r4 <= 0) goto L5;
        this.zzf = r4;
        return this;
    L5:
        StringBuilder r3 = new StringBuilder(String.valueOf(r4).length() + 20);
        r3.append("invalid numUpdates: ");
        r3.append(r4);
        throw new IllegalArgumentException(r3.toString());
    }

    @NonNull
    @Deprecated
    public LocationRequest setPriority(int r3) {
        zzan.zza(r3);
        this.zza = r3;
        return this;
    }

    @NonNull
    @Deprecated
    public LocationRequest setSmallestDisplacement(float r4) {
        if (r4 < 0.0f) goto L6;
        this.zzg = r4;
        return this;
    L6:
        StringBuilder r3 = new StringBuilder(String.valueOf(r4).length() + 22);
        r3.append("invalid displacement: ");
        r3.append(r4);
        throw new IllegalArgumentException(r3.toString());
    }

    @NonNull
    @Deprecated
    public LocationRequest setWaitForAccurateLocation(boolean r3) {
        this.zzh = r3;
        return this;
    }

    @NonNull
    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("Request[");
        if (isPassive() == false) goto L7;
        r3.append(zzan.zzb(this.zza));
        if (this.zzd <= 0) goto L13;
        r3.append("/");
        zzeo.zzc(this.zzd, r3);
    L13:
        if (isPassive() == false) goto L15;
    L16:
        r3.append(", minUpdateInterval=");
        r3.append(zze(this.zzc));
    L18:
        if (this.zzg <= 0.0d) goto L21;
        r3.append(", minUpdateDistance=");
        r3.append(this.zzg);
    L21:
        if (isPassive() == false) goto L26;
        if (this.zzi == Long.MAX_VALUE) goto L29;
    L27:
        r3.append(", maxUpdateAge=");
        r3.append(zze(this.zzi));
    L29:
        if (this.zze == Long.MAX_VALUE) goto L32;
        r3.append(", duration=");
        zzeo.zzc(this.zze, r3);
    L32:
        if (this.zzf == Integer.MAX_VALUE) goto L35;
        r3.append(", maxUpdates=");
        r3.append(this.zzf);
    L35:
        if (this.zzk == 0) goto L38;
        r3.append(", ");
        r3.append(zzar.zzb(this.zzk));
    L38:
        if (this.zzj == 0) goto L41;
        r3.append(", ");
        r3.append(zzq.zzb(this.zzj));
    L41:
        if (this.zzh == false) goto L44;
        r3.append(", waitForAccurateLocation");
    L44:
        if (this.zzl == false) goto L47;
        r3.append(", bypass");
    L47:
        if (WorkSourceUtil.isEmpty(this.zzm) == true) goto L50;
        r3.append(", ");
        r3.append(this.zzm);
    L50:
        if (this.zzn == null) goto L52;
        r3.append(", impersonation=");
        r3.append(this.zzn);
    L52:
        r3.append(']');
        return r3.toString();
    L26:
        if (this.zzi == this.zzb) goto L29;
    L15:
        if (this.zzc == this.zzb) goto L18;
    L7:
        r3.append("@");
        if (isBatched() == false) goto L10;
        zzeo.zzc(this.zzb, r3);
        r3.append("/");
        zzeo.zzc(this.zzd, r3);
    L11:
        r3.append(" ");
        r3.append(zzan.zzb(this.zza));
        goto L13
    L10:
        zzeo.zzc(this.zzb, r3);
        goto L11
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, getPriority());
        SafeParcelWriter.writeLong(r5, 2, getIntervalMillis());
        SafeParcelWriter.writeLong(r5, 3, getMinUpdateIntervalMillis());
        SafeParcelWriter.writeInt(r5, 6, getMaxUpdates());
        SafeParcelWriter.writeFloat(r5, 7, getMinUpdateDistanceMeters());
        SafeParcelWriter.writeLong(r5, 8, getMaxUpdateDelayMillis());
        SafeParcelWriter.writeBoolean(r5, 9, isWaitForAccurateLocation());
        SafeParcelWriter.writeLong(r5, 10, getDurationMillis());
        SafeParcelWriter.writeLong(r5, 11, getMaxUpdateAgeMillis());
        SafeParcelWriter.writeInt(r5, 12, getGranularity());
        SafeParcelWriter.writeInt(r5, 13, this.zzk);
        SafeParcelWriter.writeBoolean(r5, 15, this.zzl);
        SafeParcelWriter.writeParcelable(r5, 16, this.zzm, r6, false);
        SafeParcelWriter.writeParcelable(r5, 17, this.zzn, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    @Pure
    public final int zza() {
        return this.zzk;
    }

    @Pure
    public final boolean zzb() {
        return this.zzl;
    }

    @NonNull
    @Pure
    public final WorkSource zzc() {
        return this.zzm;
    }

    @Nullable
    @Pure
    public final com.google.android.gms.internal.location.zze zzd() {
        return this.zzn;
    }

    @SafeParcelable.Constructor
    LocationRequest(@SafeParcelable.Param(id = 1) int r4, @SafeParcelable.Param(id = 2) long r5, @SafeParcelable.Param(id = 3) long r7, @SafeParcelable.Param(id = 8) long r9, @SafeParcelable.RemovedParam(defaultValueUnchecked = "Long.MAX_VALUE", id = 5) long r11, @SafeParcelable.Param(id = 10) long r13, @SafeParcelable.Param(id = 6) int r15, @SafeParcelable.Param(id = 7) float r16, @SafeParcelable.Param(id = 9) boolean r17, @SafeParcelable.Param(id = 11) long r18, @SafeParcelable.Param(id = 12) int r20, @SafeParcelable.Param(id = 13) int r21, @SafeParcelable.Param(id = 15) boolean r22, @SafeParcelable.Param(id = 16) WorkSource r23, @Nullable @SafeParcelable.Param(id = 17) com.google.android.gms.internal.location.zze r24) {
        this.zza = r4;
        if (r4 != 105) goto L5;
        this.zzb = Long.MAX_VALUE;
    L6:
        this.zzc = r7;
        this.zzd = r9;
        if (r11 != Long.MAX_VALUE) goto L9;
        long r8 = r13;
    L10:
        this.zze = r8;
        this.zzf = r15;
        this.zzg = r16;
        this.zzh = r17;
        if (r18 == (-1)) goto L13;
        r5 = r18;
    L13:
        this.zzi = r5;
        this.zzj = r20;
        this.zzk = r21;
        this.zzl = r22;
        this.zzm = r23;
        this.zzn = r24;
        return;
    L9:
        r8 = Math.min(Math.max(1, r11 - SystemClock.elapsedRealtime()), r13);
        goto L10
    L5:
        this.zzb = r5;
        goto L6
    }
}
