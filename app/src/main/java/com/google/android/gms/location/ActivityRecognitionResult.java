package com.google.android.gms.location;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "ActivityRecognitionResultCreator")
@SafeParcelable.Reserved({1000})
public class ActivityRecognitionResult extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityRecognitionResult> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    List zza;

    @SafeParcelable.Field(id = 2)
    long zzb;

    @SafeParcelable.Field(id = 3)
    long zzc;

    @SafeParcelable.Field(id = 4)
    int zzd;

    @Nullable
    @SafeParcelable.Field(id = 5)
    Bundle zze;

    static {
        CREATOR = new zzd();
    }

    @VisibleForTesting
    public ActivityRecognitionResult(@NonNull DetectedActivity r9, long r10, long r12) {
        this(Collections.singletonList(r9), r10, r12, 0, null);
    }

    @Nullable
    public static ActivityRecognitionResult extractResult(@NonNull Intent r3) {
        if (hasResult(r3) == true) goto L5;
    L4:
        ActivityRecognitionResult r4 = null;
    L14:
        if (r4 == null) goto L16;
        return r4;
    L16:
        List r5 = zza(r3);
        if (r5 != null) goto L19;
    L23:
        return null;
    L19:
        if (r5.isEmpty() == true) goto L23;
        return (ActivityRecognitionResult) r5.get(r5.size() - 1);
    L5:
        Bundle r6 = r3.getExtras();
        if (r6 == null) goto L4;
        Object r7 = r6.get("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT");
        if ((r7 instanceof byte[]) == false) goto L12;
        r4 = (ActivityRecognitionResult) SafeParcelableSerializer.deserializeFromBytes((byte[]) r7, CREATOR);
        goto L14
    L12:
        if ((r7 instanceof ActivityRecognitionResult) == false) goto L4;
        r4 = (ActivityRecognitionResult) r7;
        goto L14
    }

    public static boolean hasResult(@Nullable Intent r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT") == false) goto L8;
        return true;
    L8:
        List r4 = zza(r3);
        if (r4 != null) goto L11;
    L13:
        return false;
    L11:
        if (r4.isEmpty() == true) goto L13;
        return true;
    }

    @Nullable
    public static List zza(@NonNull Intent r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST") == true) goto L7;
        return null;
    L7:
        return SafeParcelableSerializer.deserializeIterableFromIntentExtra(r3, "com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST", CREATOR);
    }

    private static boolean zzb(@Nullable Bundle r9, @Nullable Bundle r10) {
        if (r9 != null) goto L7;
        if (r10 != null) goto L6;
        return true;
    L6:
        return false;
    L7:
        if (r10 != null) goto L10;
        return false;
    L10:
        if (r9.size() == r10.size()) goto L12;
        return false;
    L12:
        Iterator<String> r3 = r9.keySet().iterator();
    L14:
        if (r3.hasNext() == false) goto L45;
        String r4 = r3.next();
        if (r10.containsKey(r4) == false) goto L17;
        Object r5 = r9.get(r4);
        Object r6 = r10.get(r4);
        if (r5 == null) goto L20;
        if ((r5 instanceof Bundle) == true) goto L25;
        if (r5.getClass().isArray() == true) goto L29;
        if (r5.equals(r6) == true) goto L14;
        return false;
    L29:
        if (r6 == null) goto L41;
        if (r6.getClass().isArray() == false) goto L41;
        int r7 = Array.getLength(r5);
        if (r7 != Array.getLength(r6)) goto L41;
        int r8 = 0;
    L36:
        if (r8 >= r7) goto L14;
        if (Objects.equal(Array.get(r5, r8), Array.get(r6, r8)) == false) goto L41;
        r8 = r8 + 1;
    L41:
        return false;
    L25:
        if (zzb(r9.getBundle(r4), r10.getBundle(r4)) == true) goto L14;
        return false;
    L20:
        if (r6 == null) goto L14;
        return false;
    L17:
        return false;
    L45:
        return true;
    }

    @ShowFirstParty
    public final boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L21:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L21;
        ActivityRecognitionResult r8 = (ActivityRecognitionResult) r7;
        if (this.zzb != r8.zzb) goto L21;
        if (this.zzc != r8.zzc) goto L21;
        if (this.zzd != r8.zzd) goto L21;
        if (Objects.equal(this.zza, r8.zza) == false) goto L21;
        if (zzb(this.zze, r8.zze) == false) goto L21;
        return true;
    }

    public int getActivityConfidence(int r4) {
        Iterator r3 = this.zza.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        DetectedActivity r5 = (DetectedActivity) r3.next();
        if (r5.getType() != r4) goto L4;
        return r5.getConfidence();
    L9:
        return 0;
    }

    public long getElapsedRealtimeMillis() {
        return this.zzc;
    }

    @NonNull
    public DetectedActivity getMostProbableActivity() {
        return (DetectedActivity) this.zza.get(0);
    }

    @NonNull
    public List<DetectedActivity> getProbableActivities() {
        return this.zza;
    }

    public long getTime() {
        return this.zzb;
    }

    @ShowFirstParty
    public final int hashCode() {
        return Objects.hashCode(new Object[]{Long.valueOf(this.zzb), Long.valueOf(this.zzc), Integer.valueOf(this.zzd), this.zza, this.zze});
    }

    @NonNull
    public String toString() {
        String r3 = String.valueOf(this.zza);
        long r4 = this.zzb;
        long r5 = this.zzc;
        int r6 = r3.length();
        int r7 = String.valueOf(r4).length();
        int r8 = ((r6 + 59) + r7) + 24;
        StringBuilder r9 = new StringBuilder((r8 + String.valueOf(r5).length()) + 1);
        r9.append("ActivityRecognitionResult [probableActivities=");
        r9.append(r3);
        r9.append(", timeMillis=");
        r9.append(r4);
        r9.append(", elapsedRealtimeMillis=");
        r9.append(r5);
        r9.append("]");
        return r9.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r6, int r7) {
        int r8 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeTypedList(r6, 1, this.zza, false);
        SafeParcelWriter.writeLong(r6, 2, this.zzb);
        SafeParcelWriter.writeLong(r6, 3, this.zzc);
        SafeParcelWriter.writeInt(r6, 4, this.zzd);
        SafeParcelWriter.writeBundle(r6, 5, this.zze, false);
        SafeParcelWriter.finishObjectHeader(r6, r8);
    }

    public ActivityRecognitionResult(@NonNull List<DetectedActivity> r9, long r10, long r12) {
        this(r9, r10, r12, 0, null);
    }

    @ShowFirstParty
    @SafeParcelable.Constructor
    public ActivityRecognitionResult(@NonNull @SafeParcelable.Param(id = 1) List r6, @SafeParcelable.Param(id = 2) long r7, @SafeParcelable.Param(id = 3) long r9, @SafeParcelable.Param(id = 4) int r11, @Nullable @SafeParcelable.Param(id = 5) Bundle r12) {
        boolean r3 = true;
        if (r6 != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        Preconditions.checkArgument(r4, "Must have at least 1 detected activity");
        if (r7 > 0) goto L11;
    L13:
        r3 = false;
    L14:
        Preconditions.checkArgument(r3, "Must set times");
        this.zza = r6;
        this.zzb = r7;
        this.zzc = r9;
        this.zzd = r11;
        this.zze = r12;
        return;
    L11:
        if (r9 <= 0) goto L13;
    L5:
        if (r6.isEmpty() == true) goto L7;
        r4 = true;
        goto L8
    }
}
