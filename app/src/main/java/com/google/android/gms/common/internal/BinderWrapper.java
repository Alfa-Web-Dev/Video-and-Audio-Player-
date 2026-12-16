package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@KeepName
public final class BinderWrapper implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<BinderWrapper> CREATOR = null;
    private final IBinder zza;

    static {
        CREATOR = new zzh();
    }

    @KeepForSdk
    public BinderWrapper(@NonNull IBinder r3) {
        this.zza = r3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r3, int r4) {
        r3.writeStrongBinder(this.zza);
    }

    /* synthetic */ BinderWrapper(Parcel r3, byte[] r4) {
        this.zza = r3.readStrongBinder();
    }
}
