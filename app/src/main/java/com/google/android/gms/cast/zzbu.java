package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "JoinOptionsCreator")
@SafeParcelable.Reserved({1})
public final class zzbu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbu> CREATOR = null;

    @SafeParcelable.Field(getter = "getConnectionType", id = 2)
    private final int zza;

    static {
        CREATOR = new zzbv();
    }

    public zzbu() {
        this.zza = 0;
    }

    public final boolean equals(@Nullable Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof zzbu) == true) goto L9;
        return false;
    L9:
        if (this.zza != ((zzbu) r4).zza) goto L11;
        return true;
    L11:
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza)});
    }

    public final String toString() {
        int r3 = this.zza;
        if (r3 != 0) goto L5;
        String r4 = "STRONG";
    L10:
        return String.format("joinOptions(connectionType=%s)", new Object[]{r4});
    L5:
        if (r3 == 2) goto L7;
        r4 = "UNKNOWN";
        goto L10
    L7:
        r4 = "INVISIBLE";
        goto L10
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 2, this.zza);
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }

    @SafeParcelable.Constructor
    zzbu(@SafeParcelable.Param(id = 2) int r3) {
        this.zza = r3;
    }
}
