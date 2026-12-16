package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "WakeLockEventCreator")
@Deprecated
public final class WakeLockEvent extends StatsEvent {

    @NonNull
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zza;

    @SafeParcelable.Field(getter = "getTimeMillis", id = 2)
    private final long zzb;

    @SafeParcelable.Field(getter = "getEventType", id = 11)
    private final int zzc;

    @SafeParcelable.Field(getter = "getWakeLockName", id = 4)
    private final String zzd;

    @SafeParcelable.Field(getter = "getSecondaryWakeLockName", id = 10)
    private final String zze;

    @SafeParcelable.Field(getter = "getCodePackage", id = 17)
    private final String zzf;

    @SafeParcelable.Field(getter = "getWakeLockType", id = 5)
    private final int zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getCallingPackages", id = 6)
    private final List zzh;

    @SafeParcelable.Field(getter = "getEventKey", id = 12)
    private final String zzi;

    @SafeParcelable.Field(getter = "getElapsedRealtime", id = 8)
    private final long zzj;

    @SafeParcelable.Field(getter = "getDeviceState", id = 14)
    private final int zzk;

    @SafeParcelable.Field(getter = "getHostPackage", id = 13)
    private final String zzl;

    @SafeParcelable.Field(getter = "getBeginPowerPercentage", id = 15)
    private final float zzm;

    @SafeParcelable.Field(getter = "getTimeout", id = 16)
    private final long zzn;

    @SafeParcelable.Field(getter = "getAcquiredWithTimeout", id = 18)
    private final boolean zzo;

    static {
        CREATOR = new zza();
    }

    @SafeParcelable.Constructor
    WakeLockEvent(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) long r4, @SafeParcelable.Param(id = 11) int r5, @SafeParcelable.Param(id = 4) String r6, @SafeParcelable.Param(id = 5) int r7, @SafeParcelable.Param(id = 6) @Nullable List r8, @SafeParcelable.Param(id = 12) String r9, @SafeParcelable.Param(id = 8) long r10, @SafeParcelable.Param(id = 14) int r11, @SafeParcelable.Param(id = 10) String r12, @SafeParcelable.Param(id = 13) String r13, @SafeParcelable.Param(id = 15) float r14, @SafeParcelable.Param(id = 16) long r15, @SafeParcelable.Param(id = 17) String r17, @SafeParcelable.Param(id = 18) boolean r18) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r12;
        this.zzf = r17;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
        this.zzk = r11;
        this.zzl = r13;
        this.zzm = r14;
        this.zzn = r15;
        this.zzo = r18;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r6, int r7) {
        int r8 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeInt(r6, 1, this.zza);
        SafeParcelWriter.writeLong(r6, 2, this.zzb);
        SafeParcelWriter.writeString(r6, 4, this.zzd, false);
        SafeParcelWriter.writeInt(r6, 5, this.zzg);
        SafeParcelWriter.writeStringList(r6, 6, this.zzh, false);
        SafeParcelWriter.writeLong(r6, 8, this.zzj);
        SafeParcelWriter.writeString(r6, 10, this.zze, false);
        SafeParcelWriter.writeInt(r6, 11, this.zzc);
        SafeParcelWriter.writeString(r6, 12, this.zzi, false);
        SafeParcelWriter.writeString(r6, 13, this.zzl, false);
        SafeParcelWriter.writeInt(r6, 14, this.zzk);
        SafeParcelWriter.writeFloat(r6, 15, this.zzm);
        SafeParcelWriter.writeLong(r6, 16, this.zzn);
        SafeParcelWriter.writeString(r6, 17, this.zzf, false);
        SafeParcelWriter.writeBoolean(r6, 18, this.zzo);
        SafeParcelWriter.finishObjectHeader(r6, r8);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    @NonNull
    public final String zzc() {
        List r3 = this.zzh;
        String r4 = "";
        if (r3 != null) goto L5;
        String r5 = "";
    L6:
        int r6 = this.zzk;
        String r7 = this.zze;
        String r8 = this.zzl;
        float r9 = this.zzm;
        String r10 = this.zzf;
        int r11 = this.zzg;
        String r12 = this.zzd;
        boolean r13 = this.zzo;
        int r14 = String.valueOf(r12).length();
        int r15 = (r14 + 2) + String.valueOf(r11).length();
        int r16 = String.valueOf(r5).length();
        int r17 = (((r15 + 1) + r16) + 1) + String.valueOf(r6).length();
        if (r7 != null) goto L9;
        r7 = "";
    L9:
        int r18 = ((r17 + 1) + r7.length()) + 1;
        if (r8 != null) goto L12;
        r8 = "";
    L12:
        int r19 = (((r18 + r8.length()) + 1) + String.valueOf(r9).length()) + 1;
        if (r10 == null) goto L16;
        r4 = r10;
    L16:
        StringBuilder r110 = new StringBuilder(((r19 + r4.length()) + 1) + String.valueOf(r13).length());
        r110.append("\t");
        r110.append(r12);
        r110.append("\t");
        r110.append(r11);
        r110.append("\t");
        r110.append(r5);
        r110.append("\t");
        r110.append(r6);
        r110.append("\t");
        r110.append(r7);
        r110.append("\t");
        r110.append(r8);
        r110.append("\t");
        r110.append(r9);
        r110.append("\t");
        r110.append(r4);
        r110.append("\t");
        r110.append(r13);
        return r110.toString();
    L5:
        r5 = TextUtils.join(",", r3);
        goto L6
    }
}
