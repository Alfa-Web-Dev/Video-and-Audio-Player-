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
@SafeParcelable.Class(creator = "SleepSegmentEventCreator")
@SafeParcelable.Reserved({1000})
public class SleepSegmentEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepSegmentEvent> CREATOR = null;
    public static final int STATUS_MISSING_DATA = 1;
    public static final int STATUS_NOT_DETECTED = 2;
    public static final int STATUS_SUCCESSFUL = 0;

    @SafeParcelable.Field(getter = "getStartTimeMillis", id = 1)
    private final long zza;

    @SafeParcelable.Field(getter = "getEndTimeMillis", id = 2)
    private final long zzb;

    @SafeParcelable.Field(getter = "getStatus", id = 3)
    private final int zzc;

    @SafeParcelable.Field(getter = "getMissingDataDurationMinutes", id = 4)
    private final int zzd;

    @SafeParcelable.Field(getter = "getNinetiethPctConfidence", id = 5)
    private final int zze;

    static {
        CREATOR = new zzap();
    }

    @ShowFirstParty
    @SafeParcelable.Constructor
    public SleepSegmentEvent(@SafeParcelable.Param(id = 1) long r3, @SafeParcelable.Param(id = 2) long r5, @SafeParcelable.Param(id = 3) int r7, @SafeParcelable.Param(id = 4) int r8, @SafeParcelable.Param(id = 5) int r9) {
        if (r3 > r5) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.checkArgument(r4, "endTimeMillis must be greater than or equal to startTimeMillis");
        this.zza = r3;
        this.zzb = r5;
        this.zzc = r7;
        this.zzd = r8;
        this.zze = r9;
        return;
    L5:
        r4 = false;
        goto L6
    }

    @NonNull
    public static List<SleepSegmentEvent> extractEvents(@NonNull Intent r5) {
        Preconditions.checkNotNull(r5);
        if (hasEvents(r5) == false) goto L5;
        ArrayList r6 = (ArrayList) r5.getSerializableExtra("com.google.android.location.internal.EXTRA_SLEEP_SEGMENT_RESULT");
        if (r6 == null) goto L9;
        ArrayList r3 = new ArrayList(r6.size());
        int r4 = r6.size();
        int r7 = 0;
    L11:
        if (r7 >= r4) goto L14;
        byte[] r8 = (byte[]) r6.get(r7);
        Preconditions.checkNotNull(r8);
        r3.add((SleepSegmentEvent) SafeParcelableSerializer.deserializeFromBytes(r8, CREATOR));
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
        return r3.hasExtra("com.google.android.location.internal.EXTRA_SLEEP_SEGMENT_RESULT");
    }

    public boolean equals(@Nullable Object r7) {
        if ((r7 instanceof SleepSegmentEvent) == false) goto L16;
        SleepSegmentEvent r8 = (SleepSegmentEvent) r7;
        if (this.zza != r8.getStartTimeMillis()) goto L16;
        if (this.zzb != r8.getEndTimeMillis()) goto L16;
        if (this.zzc != r8.getStatus()) goto L16;
        if (this.zzd != r8.zzd) goto L16;
        if (this.zze != r8.zze) goto L16;
        return true;
    L16:
        return false;
    }

    public long getEndTimeMillis() {
        return this.zzb;
    }

    public long getSegmentDurationMillis() {
        return this.zzb - this.zza;
    }

    public long getStartTimeMillis() {
        return this.zza;
    }

    public int getStatus() {
        return this.zzc;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.zza), Long.valueOf(this.zzb), Integer.valueOf(this.zzc)});
    }

    @NonNull
    public String toString() {
        long r3 = this.zza;
        int r4 = String.valueOf(r3).length();
        long r5 = this.zzb;
        int r6 = String.valueOf(r5).length();
        int r7 = this.zzc;
        int r8 = ((r4 + 24) + r6) + 9;
        StringBuilder r9 = new StringBuilder(r8 + String.valueOf(r7).length());
        r9.append("startMillis=");
        r9.append(r3);
        r9.append(", endMillis=");
        r9.append(r5);
        r9.append(", status=");
        r9.append(r7);
        return r9.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        Preconditions.checkNotNull(r4);
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeLong(r4, 1, getStartTimeMillis());
        SafeParcelWriter.writeLong(r4, 2, getEndTimeMillis());
        SafeParcelWriter.writeInt(r4, 3, getStatus());
        SafeParcelWriter.writeInt(r4, 4, this.zzd);
        SafeParcelWriter.writeInt(r4, 5, this.zze);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
