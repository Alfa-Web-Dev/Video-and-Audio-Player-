package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "PrfExtensionCreator")
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(getter = "getEvaluationPoints", id = 1)
    private final byte[][] zza;

    static {
        CREATOR = new zzaj();
    }

    @SafeParcelable.Constructor
    public zzai(@NonNull @SafeParcelable.Param(id = 1) byte[][] r6) {
        if (r6 == null) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.checkArgument(r3);
        if (1 == ((r6.length & 1) ^ 1)) goto L9;
        boolean r4 = false;
    L10:
        Preconditions.checkArgument(r4);
        int r5 = 0;
    L12:
        if (r5 >= r6.length) goto L29;
        if (r5 != 0) goto L15;
    L16:
        boolean r7 = true;
    L18:
        Preconditions.checkArgument(r7);
        int r8 = r5 + 1;
        if (r6[r8] == null) goto L21;
        boolean r9 = true;
    L22:
        Preconditions.checkArgument(r9);
        int r10 = r6[r8].length;
        if (r10 != 32) goto L25;
    L26:
        boolean r11 = true;
    L28:
        Preconditions.checkArgument(r11);
        r5 = r5 + 2;
        goto L12
    L25:
        if (r10 == 64) goto L26;
        r11 = false;
        goto L28
    L21:
        r9 = false;
        goto L22
    L15:
        if (r6[r5] != null) goto L16;
        r7 = false;
        goto L18
    L29:
        this.zza = r6;
        return;
    L9:
        r4 = true;
        goto L10
    L5:
        r3 = false;
        goto L6
    }

    public final boolean equals(@Nullable Object r3) {
        if ((r3 instanceof zzai) == true) goto L7;
        return false;
    L7:
        return Arrays.deepEquals(this.zza, ((zzai) r3).zza);
    }

    public final int hashCode() {
        byte[][] r3 = this.zza;
        int r4 = r3.length;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r6 = r6 ^ Objects.hashCode(new Object[]{r3[r5]});
        r5 = r5 + 1;
        goto L3
    L5:
        return r6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeByteArrayArray(r4, 1, this.zza, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
