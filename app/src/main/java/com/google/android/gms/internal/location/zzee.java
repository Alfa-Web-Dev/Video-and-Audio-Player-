package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "LocationReceiverCreator")
@SafeParcelable.Reserved({5})
public final class zzee extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzee> CREATOR = null;

    @SafeParcelable.Field(getter = "getType", id = 1)
    private final int zza;

    @Nullable
    @SafeParcelable.Field(getter = "getOldBinderReceiver", id = 2)
    private final IBinder zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getBinderReceiver", id = 3)
    private final IBinder zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getPendingIntentReceiver", id = 4)
    private final PendingIntent zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getListenerId", id = 6)
    private final String zze;

    static {
        CREATOR = new zzef();
    }

    @SafeParcelable.Constructor
    zzee(@SafeParcelable.Param(id = 1) int r3, @Nullable @SafeParcelable.Param(id = 2) IBinder r4, @Nullable @SafeParcelable.Param(id = 3) IBinder r5, @Nullable @SafeParcelable.Param(id = 4) PendingIntent r6, @Nullable @SafeParcelable.Param(id = 6) String r7) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.os.IBinder, com.google.android.gms.location.zzz] */
    public static zzee zza(@Nullable IInterface r6, com.google.android.gms.location.zzz r7, String r8) {
        if (r6 != null) goto L6;
        r6 = null;
    L6:
        return new zzee(1, r6, r7, null, r8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.os.IBinder, com.google.android.gms.location.zzw] */
    public static zzee zzb(@Nullable IInterface r6, com.google.android.gms.location.zzw r7, String r8) {
        if (r6 != null) goto L6;
        r6 = null;
    L6:
        return new zzee(2, r6, r7, null, r8);
    }

    public static zzee zzc(PendingIntent r6) {
        return new zzee(3, null, null, r6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzee zzd(zzz r6) {
        return new zzee(4, null, r6, null, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r3 = this.zza;
        int r4 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, r3);
        SafeParcelWriter.writeIBinder(r5, 2, this.zzb, false);
        SafeParcelWriter.writeIBinder(r5, 3, this.zzc, false);
        SafeParcelWriter.writeParcelable(r5, 4, this.zzd, r6, false);
        SafeParcelWriter.writeString(r5, 6, this.zze, false);
        SafeParcelWriter.finishObjectHeader(r5, r4);
    }
}
