package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcg implements Parcelable.Creator {
    public zzcg() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r13) {
        int r3 = SafeParcelReader.validateObjectHeader(r13);
        double r10 = 0.0d;
        String r7 = null;
        ArrayList r8 = null;
        ArrayList r9 = null;
        int r6 = 0;
    L4:
        if (r13.dataPosition() >= r3) goto L21;
        int r4 = SafeParcelReader.readHeader(r13);
        int r5 = SafeParcelReader.getFieldId(r4);
        if (r5 != 2) goto L8;
        r6 = SafeParcelReader.readInt(r13, r4);
        goto L4
    L8:
        if (r5 != 3) goto L10;
        r7 = SafeParcelReader.createString(r13, r4);
        goto L4
    L10:
        if (r5 != 4) goto L12;
        r8 = SafeParcelReader.createTypedList(r13, r4, MediaMetadata.CREATOR);
        goto L4
    L12:
        if (r5 != 5) goto L14;
        r9 = SafeParcelReader.createTypedList(r13, r4, WebImage.CREATOR);
        goto L4
    L14:
        if (r5 != 6) goto L15;
        r10 = SafeParcelReader.readDouble(r13, r4);
        goto L4
    L15:
        SafeParcelReader.skipUnknownField(r13, r4);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r13, r3);
        return new MediaQueueContainerMetadata(r6, r7, r8, r9, r10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new MediaQueueContainerMetadata[r3];
    }
}
