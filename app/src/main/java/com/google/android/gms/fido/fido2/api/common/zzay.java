package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
public final enum zzay extends Enum<zzay> implements Parcelable {
    public static final Parcelable.Creator<zzay> CREATOR = null;
    public static final zzay zza = null;
    public static final zzay zzb = null;
    public static final zzay zzc = null;
    private static final /* synthetic */ zzay[] zzd = null;

    @NonNull
    private final String zze;

    static {
        zzay r3 = new zzay("USER_VERIFICATION_REQUIRED", 0, "required");
        zza = r3;
        zzay r4 = new zzay("USER_VERIFICATION_PREFERRED", 1, "preferred");
        zzb = r4;
        zzay r5 = new zzay("USER_VERIFICATION_DISCOURAGED", 2, "discouraged");
        zzc = r5;
        zzd = new zzay[]{r3, r4, r5};
        CREATOR = new zzaw();
    }

    private zzay(@NonNull String r3, int r4, String r5) {
        super(r3, r4);
        this.zze = r5;
    }

    public static zzay[] values() {
        return (zzay[]) zzd.clone();
    }

    public static zzay zza(String r5) throws zzax {
        zzay[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        zzay r7 = r3[r6];
        if (r5.equals(r7.zze) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        throw new zzax(r5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zze;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.zze);
    }
}
