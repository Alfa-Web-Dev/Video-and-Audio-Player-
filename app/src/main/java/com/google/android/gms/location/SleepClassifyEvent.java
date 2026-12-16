package com.google.android.gms.location;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "SleepClassifyEventCreator")
public class SleepClassifyEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepClassifyEvent> CREATOR = null;

    @SafeParcelable.Field(getter = "getTimestampSec", id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getConfidence", id = 2)
    private final int zzb;

    @SafeParcelable.Field(getter = "getMotion", id = 3)
    private final int zzc;

    @SafeParcelable.Field(getter = "getLight", id = 4)
    private final int zzd;

    @SafeParcelable.Field(getter = "getNoise", id = 5)
    private final int zze;

    @SafeParcelable.Field(getter = "getLightDiff", id = 6)
    private final int zzf;

    @SafeParcelable.Field(getter = "getNightOrDay", id = 7)
    private final int zzg;

    @SafeParcelable.Field(getter = "getConfidenceOverwrittenByAlarmClockTrigger", id = 8)
    private final boolean zzh;

    @SafeParcelable.Field(getter = "getPresenceConfidence", id = 9)
    private final int zzi;

    static {
        CREATOR = new zzao();
    }

    @ShowFirstParty
    @SafeParcelable.Constructor
    public SleepClassifyEvent(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) int r4, @SafeParcelable.Param(id = 3) int r5, @SafeParcelable.Param(id = 4) int r6, @SafeParcelable.Param(id = 5) int r7, @SafeParcelable.Param(id = 6) int r8, @SafeParcelable.Param(id = 7) int r9, @SafeParcelable.Param(id = 8) boolean r10, @SafeParcelable.Param(id = 9) int r11) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r11;
    }

    @NonNull
    public static List<SleepClassifyEvent> extractEvents(@NonNull Intent r5) {
        Preconditions.checkNotNull(r5);
        if (hasEvents(r5) == false) goto L5;
        ArrayList r6 = (ArrayList) r5.getSerializableExtra("com.google.android.location.internal.EXTRA_SLEEP_CLASSIFY_RESULT");
        if (r6 == null) goto L9;
        ArrayList r3 = new ArrayList(r6.size());
        int r4 = r6.size();
        int r7 = 0;
    L11:
        if (r7 >= r4) goto L14;
        byte[] r8 = (byte[]) r6.get(r7);
        Preconditions.checkNotNull(r8);
        r3.add((SleepClassifyEvent) SafeParcelableSerializer.deserializeFromBytes(r8, CREATOR));
        r7 = r7 + 1;
        goto L11
    L14:
        return Collections.unmodifiableList(r3);
    L9:
        return Collections.EMPTY_LIST;
    L5:
        return Collections.EMPTY_LIST;
    }

    public static boolean hasEvents(@Nullable Intent r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        return r3.hasExtra("com.google.android.location.internal.EXTRA_SLEEP_CLASSIFY_RESULT");
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SleepClassifyEvent) == true) goto L8;
        return false;
    L8:
        SleepClassifyEvent r6 = (SleepClassifyEvent) r5;
        if (this.zza == r6.zza) goto L11;
    L13:
        return false;
    L11:
        if (this.zzb != r6.zzb) goto L13;
        return true;
    }

    public int getConfidence() {
        return this.zzb;
    }

    public int getLight() {
        return this.zzd;
    }

    public int getMotion() {
        return this.zzc;
    }

    public long getTimestampMillis() {
        return ((long) this.zza) * 1000;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza), Integer.valueOf(this.zzb)});
    }

    @NonNull
    public String toString() {
        int r3 = this.zza;
        int r4 = String.valueOf(r3).length();
        int r5 = this.zzb;
        int r6 = String.valueOf(r5).length();
        int r7 = this.zzc;
        int r8 = String.valueOf(r7).length();
        int r9 = this.zzd;
        int r10 = ((((r4 + 6) + r6) + 8) + r8) + 7;
        StringBuilder r11 = new StringBuilder(r10 + String.valueOf(r9).length());
        r11.append(r3);
        r11.append(" Conf:");
        r11.append(r5);
        r11.append(" Motion:");
        r11.append(r7);
        r11.append(" Light:");
        r11.append(r9);
        return r11.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        Preconditions.checkNotNull(r3);
        int r5 = this.zza;
        int r6 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 1, r5);
        SafeParcelWriter.writeInt(r3, 2, getConfidence());
        SafeParcelWriter.writeInt(r3, 3, getMotion());
        SafeParcelWriter.writeInt(r3, 4, getLight());
        SafeParcelWriter.writeInt(r3, 5, this.zze);
        SafeParcelWriter.writeInt(r3, 6, this.zzf);
        SafeParcelWriter.writeInt(r3, 7, this.zzg);
        SafeParcelWriter.writeBoolean(r3, 8, this.zzh);
        SafeParcelWriter.writeInt(r3, 9, this.zzi);
        SafeParcelWriter.finishObjectHeader(r3, r6);
    }
}
