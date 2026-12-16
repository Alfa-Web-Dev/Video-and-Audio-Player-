package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "UserPreferredSleepWindowCreator")
@SafeParcelable.Reserved({1000})
public final class zzas extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzas> CREATOR = null;

    @SafeParcelable.Field(getter = "getStartHour", id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getStartMinute", id = 2)
    private final int zzb;

    @SafeParcelable.Field(getter = "getEndHour", id = 3)
    private final int zzc;

    @SafeParcelable.Field(getter = "getEndMinute", id = 4)
    private final int zzd;

    static {
        CREATOR = new zzat();
    }

    @SafeParcelable.Constructor
    public zzas(@SafeParcelable.Param(id = 1) int r7, @SafeParcelable.Param(id = 2) int r8, @SafeParcelable.Param(id = 3) int r9, @SafeParcelable.Param(id = 4) int r10) {
        boolean r3 = true;
        if (r7 < 0) goto L6;
        if (r7 > 23) goto L6;
        boolean r4 = true;
    L7:
        Preconditions.checkState(r4, "Start hour must be in range [0, 23].");
        if (r8 < 0) goto L11;
        if (r8 > 59) goto L11;
        boolean r5 = true;
    L12:
        Preconditions.checkState(r5, "Start minute must be in range [0, 59].");
        if (r9 < 0) goto L16;
        if (r9 > 23) goto L16;
        boolean r6 = true;
    L17:
        Preconditions.checkState(r6, "End hour must be in range [0, 23].");
        if (r10 < 0) goto L21;
        if (r10 > 59) goto L21;
        boolean r11 = true;
    L22:
        Preconditions.checkState(r11, "End minute must be in range [0, 59].");
        if ((((r7 + r8) + r9) + r10) > 0) goto L26;
        r3 = false;
    L26:
        Preconditions.checkState(r3, "Parameters can't be all 0.");
        this.zza = r7;
        this.zzb = r8;
        this.zzc = r9;
        this.zzd = r10;
        return;
    L21:
        r11 = false;
    L16:
        r6 = false;
    L11:
        r5 = false;
    L6:
        r4 = false;
        goto L7
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzas) == true) goto L8;
        return false;
    L8:
        zzas r6 = (zzas) r5;
        if (this.zza == r6.zza) goto L11;
    L17:
        return false;
    L11:
        if (this.zzb != r6.zzb) goto L17;
        if (this.zzc != r6.zzc) goto L17;
        if (this.zzd != r6.zzd) goto L17;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd)});
    }

    public final String toString() {
        int r3 = this.zza;
        int r4 = String.valueOf(r3).length();
        int r5 = this.zzb;
        int r6 = String.valueOf(r5).length();
        int r7 = this.zzc;
        int r8 = String.valueOf(r7).length();
        int r9 = this.zzd;
        int r10 = ((((r4 + 50) + r6) + 10) + r8) + 12;
        StringBuilder r11 = new StringBuilder((r10 + String.valueOf(r9).length()) + 1);
        r11.append("UserPreferredSleepWindow [startHour=");
        r11.append(r3);
        r11.append(", startMinute=");
        r11.append(r5);
        r11.append(", endHour=");
        r11.append(r7);
        r11.append(", endMinute=");
        r11.append(r9);
        r11.append("]");
        return r11.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        Preconditions.checkNotNull(r3);
        int r5 = this.zza;
        int r6 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 1, r5);
        SafeParcelWriter.writeInt(r3, 2, this.zzb);
        SafeParcelWriter.writeInt(r3, 3, this.zzc);
        SafeParcelWriter.writeInt(r3, 4, this.zzd);
        SafeParcelWriter.finishObjectHeader(r3, r6);
    }
}
