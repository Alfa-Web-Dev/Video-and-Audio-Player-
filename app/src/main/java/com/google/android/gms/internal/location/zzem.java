package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "RemoveGeofencingRequestCreator")
@SafeParcelable.Reserved({1000})
public final class zzem extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzem> CREATOR = null;

    @SafeParcelable.Field(getter = "getGeofenceIds", id = 1)
    private final List zza;

    @Nullable
    @SafeParcelable.Field(getter = "getPendingIntent", id = 2)
    private final PendingIntent zzb;

    @SafeParcelable.Field(defaultValue = "", getter = "getTag", id = 3)
    private final String zzc;

    static {
        CREATOR = new zzen();
    }

    @SafeParcelable.Constructor
    zzem(@Nullable @SafeParcelable.Param(id = 1) List r3, @Nullable @SafeParcelable.Param(id = 2) PendingIntent r4, @SafeParcelable.Param(id = 3) String r5) {
        if (r3 != null) goto L5;
        zzex r6 = zzex.zzi();
    L6:
        this.zza = r6;
        this.zzb = r4;
        this.zzc = r5;
        return;
    L5:
        r6 = zzex.zzj(r3);
        goto L6
    }

    public static zzem zza(List r3) {
        Preconditions.checkNotNull(r3, "geofence can't be null.");
        Preconditions.checkArgument(!r3.isEmpty(), "Geofences must contains at least one id.");
        return new zzem(r3, null, "");
    }

    public static zzem zzb(PendingIntent r3) {
        Preconditions.checkNotNull(r3, "PendingIntent can not be null.");
        return new zzem(null, r3, "");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        List r3 = this.zza;
        int r4 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeStringList(r5, 1, r3, false);
        SafeParcelWriter.writeParcelable(r5, 2, this.zzb, r6, false);
        SafeParcelWriter.writeString(r5, 3, this.zzc, false);
        SafeParcelWriter.finishObjectHeader(r5, r4);
    }
}
