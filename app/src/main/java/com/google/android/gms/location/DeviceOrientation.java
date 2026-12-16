package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.location.zzer;
import java.util.Arrays;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "DeviceOrientationCreator")
@SafeParcelable.Reserved({2, 3})
public class DeviceOrientation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<DeviceOrientation> CREATOR = null;

    @SafeParcelable.Field(getter = "getAttitude", id = 1)
    private final float[] zza;

    @SafeParcelable.Field(getter = "getHeadingDegrees", id = 4)
    private final float zzb;

    @SafeParcelable.Field(getter = "getHeadingErrorDegrees", id = 5)
    private final float zzc;

    @SafeParcelable.Field(getter = "getElapsedRealtimeNs", id = 6)
    private final long zzd;

    @SafeParcelable.Field(getter = "getFieldMask", id = 7)
    private final byte zze;

    @SafeParcelable.Field(getter = "getConservativeHeadingErrorVonMisesKappa", id = 8)
    private final float zzf;

    @SafeParcelable.Field(getter = "getConservativeHeadingErrorDegrees", id = 9)
    private final float zzg;

    public static final class Builder {
        private final float[] zza;
        private float zzb;
        private float zzc;
        private long zzd;
        private byte zze;
        private float zzf;
        private float zzg;

        public Builder(@NonNull DeviceOrientation r3) {
            this.zze = 0;
            DeviceOrientation.zzb(r3.zzc());
            this.zza = Arrays.copyOf(r3.zzc(), r3.zzc().length);
            setHeadingDegrees(r3.zzd());
            setHeadingErrorDegrees(r3.zze());
            setConservativeHeadingErrorDegrees(r3.zzi());
            setElapsedRealtimeNs(r3.zzf());
            this.zzf = r3.zzh();
            this.zze = r3.zzg();
        }

        @NonNull
        public DeviceOrientation build() {
            return new DeviceOrientation(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg);
        }

        @NonNull
        public Builder clearConservativeHeadingErrorDegrees() {
            this.zzg = 180.0f;
            int r3 = this.zze & (-65);
            this.zzf = 0.0f;
            this.zze = (byte) (((byte) r3) & (-33));
            return this;
        }

        @NonNull
        public Builder setAttitude(@NonNull float[] r4) {
            DeviceOrientation.zzb(r4);
            int r3 = r4.length;
            System.arraycopy(r4, 0, this.zza, 0, r3);
            return this;
        }

        @NonNull
        public Builder setConservativeHeadingErrorDegrees(float r5) {
            float r3 = 0.0f;
            boolean r4 = false;
            if (r5 >= 0.0f) goto L5;
        L7:
            zzer.zzb(r4, "conservativeHeadingErrorDegrees should be between 0 and 180.");
            this.zzg = r5;
            this.zze = (byte) (this.zze | 64);
            Parcelable.Creator<DeviceOrientation> r6 = DeviceOrientation.CREATOR;
            if (r5 >= 180.0f) goto L11;
            r3 = (float) (2.0d / (1.0d - Math.cos(Math.toRadians(r5))));
        L11:
            this.zzf = r3;
            this.zze = (byte) (this.zze | 32);
            return this;
        L5:
            if (r5 > 180.0f) goto L7;
            r4 = true;
            goto L7
        }

        @NonNull
        public Builder setElapsedRealtimeNs(long r3) {
            if (r3 < 0) goto L5;
            boolean r4 = true;
        L6:
            zzer.zzb(r4, "elapsedRealtimeNs should be greater than or equal to 0.");
            this.zzd = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }

        @NonNull
        public Builder setHeadingDegrees(float r3) {
            boolean r4 = false;
            if (r3 >= 0.0f) goto L5;
        L7:
            zzer.zzb(r4, "headingDegrees should be greater than or equal to 0 and less than 360.");
            this.zzb = r3;
            return this;
        L5:
            if (r3 >= 360.0f) goto L7;
            r4 = true;
            goto L7
        }

        @NonNull
        public Builder setHeadingErrorDegrees(float r3) {
            boolean r4 = false;
            if (r3 >= 0.0f) goto L5;
        L7:
            zzer.zzb(r4, "headingErrorDegrees should be between 0 and 180.");
            this.zzc = r3;
            return this;
        L5:
            if (r3 > 180.0f) goto L7;
            r4 = true;
            goto L7
        }

        public Builder(@NonNull float[] r3, float r4, float r5, long r6) {
            this.zze = 0;
            DeviceOrientation.zzb(r3);
            this.zza = Arrays.copyOf(r3, r3.length);
            setHeadingDegrees(r4);
            setHeadingErrorDegrees(r5);
            setElapsedRealtimeNs(r6);
            this.zzf = 0.0f;
            this.zzg = 180.0f;
            this.zze = 0;
        }
    }

    static {
        CREATOR = new zzm();
    }

    @SafeParcelable.Constructor
    DeviceOrientation(@SafeParcelable.Param(id = 1) float[] r6, @SafeParcelable.Param(id = 4) float r7, @SafeParcelable.Param(id = 5) float r8, @SafeParcelable.Param(id = 6) long r9, @SafeParcelable.Param(id = 7) byte r11, @SafeParcelable.Param(id = 8) float r12, @SafeParcelable.Param(id = 9) float r13) {
        zzj(r6);
        boolean r3 = true;
        if (r7 >= 0.0f) goto L5;
    L7:
        boolean r4 = false;
    L8:
        zzer.zza(r4);
        if (r8 >= 0.0f) goto L11;
    L13:
        boolean r5 = false;
    L14:
        zzer.zza(r5);
        if (r13 >= 0.0f) goto L17;
    L19:
        boolean r10 = false;
    L20:
        zzer.zza(r10);
        if (r9 >= 0) goto L24;
        r3 = false;
    L24:
        zzer.zza(r3);
        this.zza = r6;
        this.zzb = r7;
        this.zzc = r8;
        this.zzf = r12;
        this.zzg = r13;
        this.zzd = r9;
        this.zze = (byte) (((byte) (((byte) (r11 | 16)) | 4)) | 8);
        return;
    L17:
        if (r13 > 180.0f) goto L19;
        r10 = true;
        goto L20
    L11:
        if (r8 > 180.0f) goto L13;
        r5 = true;
        goto L14
    L5:
        if (r7 >= 360.0f) goto L7;
        r4 = true;
        goto L8
    }

    static /* synthetic */ void zzb(float[] r3) {
        zzj(r3);
    }

    private static void zzj(float[] r4) {
        boolean r3 = true;
        if (r4 != null) goto L5;
    L7:
        boolean r5 = false;
    L8:
        zzer.zzb(r5, "Input attitude array should be of length 4.");
        if (Float.isNaN(r4[0]) == false) goto L11;
    L17:
        r3 = false;
    L18:
        zzer.zzb(r3, "Input attitude cannot contain NaNs.");
        return;
    L11:
        if (Float.isNaN(r4[1]) == true) goto L17;
        if (Float.isNaN(r4[2]) == true) goto L17;
        if (Float.isNaN(r4[3]) == true) goto L17;
    L5:
        if (r4.length != 4) goto L7;
        r5 = true;
        goto L8
    }

    @Pure
    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof DeviceOrientation) == true) goto L8;
        return false;
    L8:
        DeviceOrientation r9 = (DeviceOrientation) r8;
        if (zza() == r9.zza()) goto L11;
    L15:
        boolean r3 = false;
    L17:
        if (hasConservativeHeadingErrorDegrees() == r9.hasConservativeHeadingErrorDegrees()) goto L19;
    L23:
        boolean r4 = false;
    L25:
        if (Float.compare(this.zzb, r9.zzb) == 0) goto L27;
    L35:
        return false;
    L27:
        if (Float.compare(this.zzc, r9.zzc) != 0) goto L35;
        if (r3 == false) goto L35;
        if (r4 == false) goto L35;
        if (this.zzd != r9.zzd) goto L35;
        if (Arrays.equals(this.zza, r9.zza) == false) goto L35;
        return true;
    L19:
        if (hasConservativeHeadingErrorDegrees() == true) goto L21;
    L22:
        r4 = true;
        goto L25
    L21:
        if (Float.compare(getConservativeHeadingErrorDegrees(), r9.getConservativeHeadingErrorDegrees()) != 0) goto L23;
    L11:
        if (zza() == true) goto L13;
    L14:
        r3 = true;
        goto L17
    L13:
        if (Float.compare(this.zzf, r9.zzf) != 0) goto L15;
        goto L14
    }

    @NonNull
    @Pure
    public float[] getAttitude() {
        return (float[]) this.zza.clone();
    }

    @Pure
    public float getConservativeHeadingErrorDegrees() {
        return this.zzg;
    }

    @Pure
    public long getElapsedRealtimeNs() {
        return this.zzd;
    }

    @Pure
    public float getHeadingDegrees() {
        return this.zzb;
    }

    @Pure
    public float getHeadingErrorDegrees() {
        return this.zzc;
    }

    @Pure
    public boolean hasConservativeHeadingErrorDegrees() {
        if ((this.zze & 64) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Pure
    public int hashCode() {
        return Objects.hashCode(new Object[]{Float.valueOf(this.zzb), Float.valueOf(this.zzc), Float.valueOf(this.zzg), Long.valueOf(this.zzd), this.zza, Byte.valueOf(this.zze)});
    }

    @NonNull
    @Pure
    public String toString() {
        StringBuilder r3 = new StringBuilder("DeviceOrientation[");
        r3.append("attitude=");
        r3.append(Arrays.toString(this.zza));
        r3.append(", headingDegrees=");
        r3.append(this.zzb);
        r3.append(", headingErrorDegrees=");
        r3.append(this.zzc);
        if (hasConservativeHeadingErrorDegrees() == false) goto L5;
        r3.append(", conservativeHeadingErrorDegrees=");
        r3.append(this.zzg);
    L5:
        r3.append(", elapsedRealtimeNs=");
        r3.append(this.zzd);
        r3.append(']');
        return r3.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeFloatArray(r4, 1, getAttitude(), false);
        SafeParcelWriter.writeFloat(r4, 4, getHeadingDegrees());
        SafeParcelWriter.writeFloat(r4, 5, getHeadingErrorDegrees());
        SafeParcelWriter.writeLong(r4, 6, getElapsedRealtimeNs());
        SafeParcelWriter.writeByte(r4, 7, this.zze);
        SafeParcelWriter.writeFloat(r4, 8, this.zzf);
        SafeParcelWriter.writeFloat(r4, 9, getConservativeHeadingErrorDegrees());
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @Pure
    public final boolean zza() {
        if ((this.zze & 32) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    final /* synthetic */ float[] zzc() {
        return this.zza;
    }

    final /* synthetic */ float zzd() {
        return this.zzb;
    }

    final /* synthetic */ float zze() {
        return this.zzc;
    }

    final /* synthetic */ long zzf() {
        return this.zzd;
    }

    final /* synthetic */ byte zzg() {
        return this.zze;
    }

    final /* synthetic */ float zzh() {
        return this.zzf;
    }

    final /* synthetic */ float zzi() {
        return this.zzg;
    }
}
