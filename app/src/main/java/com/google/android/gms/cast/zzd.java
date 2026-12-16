package com.google.android.gms.cast;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd implements Parcelable.Creator {
    public zzd() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r12) {
        int r3 = SafeParcelReader.validateObjectHeader(r12);
        String r4 = null;
        String r5 = null;
        ArrayList r6 = null;
        ArrayList<String> r7 = null;
        String r8 = null;
        Uri r9 = null;
        String r10 = null;
        String r11 = null;
    L4:
        if (r12.dataPosition() >= r3) goto L16;
        int r13 = SafeParcelReader.readHeader(r12);
        switch(SafeParcelReader.getFieldId(r13)) {
            case 2: goto L15;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L11;
            case 7: goto L10;
            case 8: goto L9;
            case 9: goto L8;
            default: goto L7;
        };
    L8:
        r11 = SafeParcelReader.createString(r12, r13);
        goto L4
    L9:
        r10 = SafeParcelReader.createString(r12, r13);
        goto L4
    L10:
        r9 = (Uri) SafeParcelReader.createParcelable(r12, r13, Uri.CREATOR);
        goto L4
    L11:
        r8 = SafeParcelReader.createString(r12, r13);
        goto L4
    L12:
        r7 = SafeParcelReader.createStringList(r12, r13);
        goto L4
    L13:
        r6 = SafeParcelReader.createTypedList(r12, r13, WebImage.CREATOR);
        goto L4
    L14:
        r5 = SafeParcelReader.createString(r12, r13);
        goto L4
    L15:
        r4 = SafeParcelReader.createString(r12, r13);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r12, r13);
        goto L4
    L16:
        SafeParcelReader.ensureAtEnd(r12, r3);
        return new ApplicationMetadata(r4, r5, r6, r7, r8, r9, r10, r11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new ApplicationMetadata[r3];
    }
}
