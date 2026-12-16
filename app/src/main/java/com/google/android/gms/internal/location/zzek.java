package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.location.Geofence;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ParcelableGeofenceCreator")
@SafeParcelable.Reserved({1000})
public final class zzek extends AbstractSafeParcelable implements Geofence {
    public static final Parcelable.Creator<zzek> CREATOR = null;

    @SafeParcelable.Field(getter = "getRequestId", id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getExpirationTime", id = 2)
    private final long zzb;

    @SafeParcelable.Field(getter = "getType", id = 3)
    private final short zzc;

    @SafeParcelable.Field(getter = "getLatitude", id = 4)
    private final double zzd;

    @SafeParcelable.Field(getter = "getLongitude", id = 5)
    private final double zze;

    @SafeParcelable.Field(getter = "getRadius", id = 6)
    private final float zzf;

    @SafeParcelable.Field(getter = "getTransitionTypes", id = 7)
    private final int zzg;

    @SafeParcelable.Field(defaultValue = "0", getter = "getNotificationResponsiveness", id = 8)
    private final int zzh;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getLoiteringDelay", id = 9)
    private final int zzi;

    static {
        CREATOR = new zzel();
    }

    @SafeParcelable.Constructor
    public zzek(@SafeParcelable.Param(id = 1) String r3, @SafeParcelable.Param(id = 7) int r4, @SafeParcelable.Param(id = 3) short r5, @SafeParcelable.Param(id = 4) double r6, @SafeParcelable.Param(id = 5) double r8, @SafeParcelable.Param(id = 6) float r10, @SafeParcelable.Param(id = 2) long r11, @SafeParcelable.Param(id = 8) int r13, @SafeParcelable.Param(id = 9) int r14) {
        if (r3 == null) goto L29;
        if (r3.length() > 100) goto L29;
        if (r10 > 0.0f) goto L9;
        StringBuilder r7 = new StringBuilder(String.valueOf(r10).length() + 16);
        r7.append("invalid radius: ");
        r7.append(r10);
        throw new IllegalArgumentException(r7.toString());
    L9:
        if (r6 <= 90.0d) goto L11;
    L24:
        StringBuilder r9 = new StringBuilder(String.valueOf(r6).length() + 18);
        r9.append("invalid latitude: ");
        r9.append(r6);
        throw new IllegalArgumentException(r9.toString());
    L11:
        if (r6 < (-90.0d)) goto L24;
        if (r8 <= 180.0d) goto L15;
    L22:
        StringBuilder r12 = new StringBuilder(String.valueOf(r8).length() + 19);
        r12.append("invalid longitude: ");
        r12.append(r8);
        throw new IllegalArgumentException(r12.toString());
    L15:
        if (r8 < (-180.0d)) goto L22;
        int r15 = r4 & 7;
        if (r15 == 0) goto L20;
        this.zzc = r5;
        this.zza = r3;
        this.zzd = r6;
        this.zze = r8;
        this.zzf = r10;
        this.zzb = r11;
        this.zzg = r15;
        this.zzh = r13;
        this.zzi = r14;
        return;
    L20:
        StringBuilder r16 = new StringBuilder(String.valueOf(r4).length() + 35);
        r16.append("No supported transition specified: ");
        r16.append(r4);
        throw new IllegalArgumentException(r16.toString());
    L29:
        throw new IllegalArgumentException("requestId is null or too long: ".concat(String.valueOf(r3)));
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzek) == false) goto L18;
        zzek r9 = (zzek) r8;
        if (this.zzf != r9.zzf) goto L18;
        if (this.zzd != r9.zzd) goto L18;
        if (this.zze != r9.zze) goto L18;
        if (this.zzc != r9.zzc) goto L18;
        if (this.zzg != r9.zzg) goto L18;
        return true;
    L18:
        return false;
    }

    @Override // com.google.android.gms.location.Geofence
    public final long getExpirationTime() {
        return this.zzb;
    }

    @Override // com.google.android.gms.location.Geofence
    public final double getLatitude() {
        return this.zzd;
    }

    @Override // com.google.android.gms.location.Geofence
    public final int getLoiteringDelay() {
        return this.zzi;
    }

    @Override // com.google.android.gms.location.Geofence
    public final double getLongitude() {
        return this.zze;
    }

    @Override // com.google.android.gms.location.Geofence
    public final int getNotificationResponsiveness() {
        return this.zzh;
    }

    @Override // com.google.android.gms.location.Geofence
    public final float getRadius() {
        return this.zzf;
    }

    @Override // com.google.android.gms.location.Geofence
    public final String getRequestId() {
        return this.zza;
    }

    @Override // com.google.android.gms.location.Geofence
    public final int getTransitionTypes() {
        return this.zzg;
    }

    public final int hashCode() {
        long r3 = Double.doubleToLongBits(this.zzd);
        long r4 = r3 ^ (r3 >>> 32);
        long r5 = Double.doubleToLongBits(this.zze);
        return ((((((((((int) r4) + 31) * 31) + ((int) (r5 ^ (r5 >>> 32)))) * 31) + Float.floatToIntBits(this.zzf)) * 31) + this.zzc) * 31) + this.zzg;
    }

    public final String toString() {
        short r3 = this.zzc;
        Locale r4 = Locale.US;
        if (r3 != (-1)) goto L5;
        String r5 = "INVALID";
    L7:
        String r6 = r5;
        return String.format(r4, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", new Object[]{r6, this.zza.replaceAll("\\p{C}", "?"), Integer.valueOf(this.zzg), Double.valueOf(this.zzd), Double.valueOf(this.zze), Float.valueOf(this.zzf), Integer.valueOf(this.zzh / 1000), Integer.valueOf(this.zzi), Long.valueOf(this.zzb)});
    L5:
        if (r3 == 1) goto L8;
        r5 = "UNKNOWN";
        goto L7
    L8:
        r5 = "CIRCLE";
        goto L7
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        String r6 = this.zza;
        int r3 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, r6, false);
        SafeParcelWriter.writeLong(r4, 2, this.zzb);
        SafeParcelWriter.writeShort(r4, 3, this.zzc);
        SafeParcelWriter.writeDouble(r4, 4, this.zzd);
        SafeParcelWriter.writeDouble(r4, 5, this.zze);
        SafeParcelWriter.writeFloat(r4, 6, this.zzf);
        SafeParcelWriter.writeInt(r4, 7, this.zzg);
        SafeParcelWriter.writeInt(r4, 8, this.zzh);
        SafeParcelWriter.writeInt(r4, 9, this.zzi);
        SafeParcelWriter.finishObjectHeader(r4, r3);
    }
}
