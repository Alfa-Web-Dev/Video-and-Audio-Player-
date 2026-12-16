package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "AppMetadataCreator")
@SafeParcelable.Reserved({1, 13, 17, 19, 20, 24, 33})
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = null;

    @SafeParcelable.Field(id = 34)
    public final long zzA;

    @Nullable
    @SafeParcelable.Field(id = 35)
    public final String zzB;

    @SafeParcelable.Field(defaultValue = "", id = 36)
    public final String zzC;

    @SafeParcelable.Field(id = 37)
    public final long zzD;

    @SafeParcelable.Field(id = 38)
    public final int zzE;

    @Nullable
    @SafeParcelable.Field(id = 2)
    public final String zza;

    @Nullable
    @SafeParcelable.Field(id = 3)
    public final String zzb;

    @Nullable
    @SafeParcelable.Field(id = 4)
    public final String zzc;

    @Nullable
    @SafeParcelable.Field(id = 5)
    public final String zzd;

    @SafeParcelable.Field(id = 6)
    public final long zze;

    @SafeParcelable.Field(id = 7)
    public final long zzf;

    @Nullable
    @SafeParcelable.Field(id = 8)
    public final String zzg;

    @SafeParcelable.Field(defaultValue = "true", id = 9)
    public final boolean zzh;

    @SafeParcelable.Field(id = 10)
    public final boolean zzi;

    @SafeParcelable.Field(defaultValueUnchecked = "Integer.MIN_VALUE", id = 11)
    public final long zzj;

    @Nullable
    @SafeParcelable.Field(id = 12)
    public final String zzk;

    @SafeParcelable.Field(id = 14)
    public final long zzl;

    @SafeParcelable.Field(id = 15)
    public final int zzm;

    @SafeParcelable.Field(defaultValue = "true", id = 16)
    public final boolean zzn;

    @SafeParcelable.Field(id = 18)
    public final boolean zzo;

    @Nullable
    @SafeParcelable.Field(id = 21)
    public final Boolean zzp;

    @SafeParcelable.Field(id = 22)
    public final long zzq;

    @Nullable
    @SafeParcelable.Field(id = 23)
    public final List zzr;

    @SafeParcelable.Field(defaultValue = "", id = 25)
    public final String zzs;

    @SafeParcelable.Field(defaultValue = "", id = 26)
    public final String zzt;

    @Nullable
    @SafeParcelable.Field(id = 27)
    public final String zzu;

    @SafeParcelable.Field(defaultValue = "false", id = 28)
    public final boolean zzv;

    @SafeParcelable.Field(id = 29)
    public final long zzw;

    @SafeParcelable.Field(defaultValue = StatisticData.ERROR_CODE_NOT_FOUND, id = 30)
    public final int zzx;

    @SafeParcelable.Field(defaultValue = "", id = 31)
    public final String zzy;

    @SafeParcelable.Field(id = 32)
    public final int zzz;

    static {
        CREATOR = new zzs();
    }

    zzr(@Nullable String r3, @Nullable String r4, @Nullable String r5, long r6, @Nullable String r7, long r8, long r10, @Nullable String r12, boolean r13, boolean r14, @Nullable String r15, long r16, int r18, boolean r19, boolean r20, @Nullable Boolean r21, long r22, @Nullable List r24, String r25, String r26, @Nullable String r27, boolean r28, long r29, int r31, String r32, int r33, long r34, @Nullable String r36, String r37, long r38, int r40) {
        Preconditions.checkNotEmpty(r3);
        this.zza = r3;
        if (true != TextUtils.isEmpty(r4)) goto L5;
        r4 = null;
    L5:
        this.zzb = r4;
        this.zzc = r5;
        this.zzj = r6;
        this.zzd = r7;
        this.zze = r8;
        this.zzf = r10;
        this.zzg = r12;
        this.zzh = r13;
        this.zzi = r14;
        this.zzk = r15;
        this.zzl = r16;
        this.zzm = r18;
        this.zzn = r19;
        this.zzo = r20;
        this.zzp = r21;
        this.zzq = r22;
        this.zzr = r24;
        this.zzs = r25;
        this.zzt = r26;
        this.zzu = r27;
        this.zzv = r28;
        this.zzw = r29;
        this.zzx = r31;
        this.zzy = r32;
        this.zzz = r33;
        this.zzA = r34;
        this.zzB = r36;
        this.zzC = r37;
        this.zzD = r38;
        this.zzE = r40;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        String r8 = this.zza;
        int r3 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeString(r6, 2, r8, false);
        SafeParcelWriter.writeString(r6, 3, this.zzb, false);
        SafeParcelWriter.writeString(r6, 4, this.zzc, false);
        SafeParcelWriter.writeString(r6, 5, this.zzd, false);
        SafeParcelWriter.writeLong(r6, 6, this.zze);
        SafeParcelWriter.writeLong(r6, 7, this.zzf);
        SafeParcelWriter.writeString(r6, 8, this.zzg, false);
        SafeParcelWriter.writeBoolean(r6, 9, this.zzh);
        SafeParcelWriter.writeBoolean(r6, 10, this.zzi);
        SafeParcelWriter.writeLong(r6, 11, this.zzj);
        SafeParcelWriter.writeString(r6, 12, this.zzk, false);
        SafeParcelWriter.writeLong(r6, 14, this.zzl);
        SafeParcelWriter.writeInt(r6, 15, this.zzm);
        SafeParcelWriter.writeBoolean(r6, 16, this.zzn);
        SafeParcelWriter.writeBoolean(r6, 18, this.zzo);
        SafeParcelWriter.writeBooleanObject(r6, 21, this.zzp, false);
        SafeParcelWriter.writeLong(r6, 22, this.zzq);
        SafeParcelWriter.writeStringList(r6, 23, this.zzr, false);
        SafeParcelWriter.writeString(r6, 25, this.zzs, false);
        SafeParcelWriter.writeString(r6, 26, this.zzt, false);
        SafeParcelWriter.writeString(r6, 27, this.zzu, false);
        SafeParcelWriter.writeBoolean(r6, 28, this.zzv);
        SafeParcelWriter.writeLong(r6, 29, this.zzw);
        SafeParcelWriter.writeInt(r6, 30, this.zzx);
        SafeParcelWriter.writeString(r6, 31, this.zzy, false);
        SafeParcelWriter.writeInt(r6, 32, this.zzz);
        SafeParcelWriter.writeLong(r6, 34, this.zzA);
        SafeParcelWriter.writeString(r6, 35, this.zzB, false);
        SafeParcelWriter.writeString(r6, 36, this.zzC, false);
        SafeParcelWriter.writeLong(r6, 37, this.zzD);
        SafeParcelWriter.writeInt(r6, 38, this.zzE);
        SafeParcelWriter.finishObjectHeader(r6, r3);
    }

    @SafeParcelable.Constructor
    zzr(@Nullable @SafeParcelable.Param(id = 2) String r3, @Nullable @SafeParcelable.Param(id = 3) String r4, @Nullable @SafeParcelable.Param(id = 4) String r5, @Nullable @SafeParcelable.Param(id = 5) String r6, @SafeParcelable.Param(id = 6) long r7, @SafeParcelable.Param(id = 7) long r8, @Nullable @SafeParcelable.Param(id = 8) String r9, @SafeParcelable.Param(id = 9) boolean r10, @SafeParcelable.Param(id = 10) boolean r11, @SafeParcelable.Param(id = 11) long r12, @Nullable @SafeParcelable.Param(id = 12) String r14, @SafeParcelable.Param(id = 14) long r15, @SafeParcelable.Param(id = 15) int r17, @SafeParcelable.Param(id = 16) boolean r18, @SafeParcelable.Param(id = 18) boolean r19, @Nullable @SafeParcelable.Param(id = 21) Boolean r20, @SafeParcelable.Param(id = 22) long r21, @Nullable @SafeParcelable.Param(id = 23) List r23, @SafeParcelable.Param(id = 25) String r24, @SafeParcelable.Param(id = 26) String r25, @SafeParcelable.Param(id = 27) String r26, @SafeParcelable.Param(id = 28) boolean r27, @SafeParcelable.Param(id = 29) long r28, @SafeParcelable.Param(id = 30) int r30, @SafeParcelable.Param(id = 31) String r31, @SafeParcelable.Param(id = 32) int r32, @SafeParcelable.Param(id = 34) long r33, @Nullable @SafeParcelable.Param(id = 35) String r35, @SafeParcelable.Param(id = 36) String r36, @SafeParcelable.Param(id = 37) long r37, @SafeParcelable.Param(id = 38) int r39) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzj = r12;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r11;
        this.zzk = r14;
        this.zzl = r15;
        this.zzm = r17;
        this.zzn = r18;
        this.zzo = r19;
        this.zzp = r20;
        this.zzq = r21;
        this.zzr = r23;
        this.zzs = r24;
        this.zzt = r25;
        this.zzu = r26;
        this.zzv = r27;
        this.zzw = r28;
        this.zzx = r30;
        this.zzy = r31;
        this.zzz = r32;
        this.zzA = r33;
        this.zzB = r35;
        this.zzC = r36;
        this.zzD = r37;
        this.zzE = r39;
    }
}
