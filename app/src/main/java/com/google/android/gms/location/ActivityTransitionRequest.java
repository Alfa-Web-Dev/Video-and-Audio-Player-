package com.google.android.gms.location;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "ActivityTransitionRequestCreator")
@SafeParcelable.Reserved({1000})
public class ActivityTransitionRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionRequest> CREATOR = null;

    @NonNull
    public static final Comparator<ActivityTransition> IS_SAME_TRANSITION = null;

    @SafeParcelable.Field(getter = "getActivityTransitions", id = 1)
    private final List zza;

    @Nullable
    @SafeParcelable.Field(getter = "getTag", id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getClients", id = 3)
    private final List zzc;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getContextAttributionTag", id = 4)
    private String zzd;

    static {
        CREATOR = new zzh();
        IS_SAME_TRANSITION = new zzg();
    }

    public ActivityTransitionRequest(@NonNull List<ActivityTransition> r3) {
        this(r3, null, null, null);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L19;
        ActivityTransitionRequest r6 = (ActivityTransitionRequest) r5;
        if (Objects.equal(this.zza, r6.zza) == false) goto L19;
        if (Objects.equal(this.zzb, r6.zzb) == false) goto L19;
        if (Objects.equal(this.zzd, r6.zzd) == false) goto L19;
        if (Objects.equal(this.zzc, r6.zzc) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r3 = this.zza.hashCode() * 31;
        String r4 = this.zzb;
        int r5 = 0;
        if (r4 == null) goto L5;
        int r6 = r4.hashCode();
    L6:
        int r7 = (r3 + r6) * 31;
        List r8 = this.zzc;
        if (r8 == null) goto L9;
        int r9 = r8.hashCode();
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.zzd;
        if (r11 == null) goto L14;
        r5 = r11.hashCode();
    L14:
        return r10 + r5;
    L9:
        r9 = 0;
        goto L10
    L5:
        r6 = 0;
        goto L6
    }

    public void serializeToIntentExtra(@NonNull Intent r3) {
        Preconditions.checkNotNull(r3);
        SafeParcelableSerializer.serializeToIntentExtra(this, r3, "com.google.android.location.internal.EXTRA_ACTIVITY_TRANSITION_REQUEST");
    }

    @NonNull
    public String toString() {
        List r3 = this.zzc;
        String r4 = String.valueOf(this.zza);
        String r5 = String.valueOf(r3);
        String r6 = this.zzd;
        int r7 = r4.length();
        String r8 = this.zzb;
        int r9 = String.valueOf(r8).length();
        int r10 = r5.length();
        int r11 = ((((r7 + 48) + r9) + 12) + r10) + 18;
        StringBuilder r12 = new StringBuilder((r11 + String.valueOf(r6).length()) + 1);
        r12.append("ActivityTransitionRequest [mTransitions=");
        r12.append(r4);
        r12.append(", mTag='");
        r12.append(r8);
        r12.append("', mClients=");
        r12.append(r5);
        r12.append(", mAttributionTag=");
        r12.append(r6);
        r12.append("]");
        return r12.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        Preconditions.checkNotNull(r4);
        List r6 = this.zza;
        int r3 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeTypedList(r4, 1, r6, false);
        SafeParcelWriter.writeString(r4, 2, this.zzb, false);
        SafeParcelWriter.writeTypedList(r4, 3, this.zzc, false);
        SafeParcelWriter.writeString(r4, 4, this.zzd, false);
        SafeParcelWriter.finishObjectHeader(r4, r3);
    }

    @NonNull
    public final ActivityTransitionRequest zza(@Nullable String r3) {
        this.zzd = r3;
        return this;
    }

    @SafeParcelable.Constructor
    public ActivityTransitionRequest(@NonNull @SafeParcelable.Param(id = 1) List r6, @Nullable @SafeParcelable.Param(id = 2) String r7, @Nullable @SafeParcelable.Param(id = 3) List r8, @Nullable @SafeParcelable.Param(id = 4) String r9) {
        Preconditions.checkNotNull(r6, "transitions can't be null");
        Preconditions.checkArgument(!r6.isEmpty(), "transitions can't be empty.");
        Preconditions.checkNotNull(r6);
        TreeSet r3 = new TreeSet(IS_SAME_TRANSITION);
        Iterator r4 = r6.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ActivityTransition r5 = (ActivityTransition) r4.next();
        Preconditions.checkArgument(r3.add(r5), String.format("Found duplicated transition: %s.", new Object[]{r5}));
        goto L4
    L6:
        this.zza = Collections.unmodifiableList(r6);
        this.zzb = r7;
        if (r8 != null) goto L9;
        List r10 = Collections.EMPTY_LIST;
    L10:
        this.zzc = r10;
        this.zzd = r9;
        return;
    L9:
        r10 = Collections.unmodifiableList(r8);
        goto L10
    }
}
