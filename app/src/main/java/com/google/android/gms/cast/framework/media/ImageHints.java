package com.google.android.gms.cast.framework.media;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ImageHintsCreator")
@SafeParcelable.Reserved({1})
public class ImageHints extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ImageHints> CREATOR = null;

    @SafeParcelable.Field(getter = "getType", id = 2)
    private final int zza;

    @SafeParcelable.Field(getter = "getWidthInPixels", id = 3)
    private final int zzb;

    @SafeParcelable.Field(getter = "getHeightInPixels", id = 4)
    private final int zzc;

    static {
        CREATOR = new zzh();
    }

    @ShowFirstParty
    @SafeParcelable.Constructor
    public ImageHints(@SafeParcelable.Param(id = 2) int r3, @SafeParcelable.Param(id = 3) int r4, @SafeParcelable.Param(id = 4) int r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    public int getHeightInPixels() {
        return this.zzc;
    }

    public int getType() {
        return this.zza;
    }

    public int getWidthInPixels() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r3, int r4) {
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 2, getType());
        SafeParcelWriter.writeInt(r3, 3, getWidthInPixels());
        SafeParcelWriter.writeInt(r3, 4, getHeightInPixels());
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }
}
