package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes4.dex */
public class DynamicLinkDataCreator implements Parcelable.Creator<DynamicLinkData> {
    public DynamicLinkDataCreator() {
    }

    static void c(DynamicLinkData r6, Parcel r7, int r8) {
        int r3 = SafeParcelWriter.beginObjectHeader(r7);
        SafeParcelWriter.writeString(r7, 1, r6.p(), false);
        SafeParcelWriter.writeString(r7, 2, r6.l(), false);
        SafeParcelWriter.writeInt(r7, 3, r6.H());
        SafeParcelWriter.writeLong(r7, 4, r6.k());
        SafeParcelWriter.writeBundle(r7, 5, r6.y(), false);
        SafeParcelWriter.writeParcelable(r7, 6, r6.I(), r8, false);
        SafeParcelWriter.finishObjectHeader(r7, r3);
    }

    public DynamicLinkData a(Parcel r14) {
        int r3 = SafeParcelReader.validateObjectHeader(r14);
        String r6 = null;
        String r7 = null;
        Bundle r11 = null;
        Uri r12 = null;
        int r8 = 0;
        long r9 = 0;
    L4:
        if (r14.dataPosition() >= r3) goto L14;
        int r4 = SafeParcelReader.readHeader(r14);
        switch(SafeParcelReader.getFieldId(r4)) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            default: goto L7;
        };
    L8:
        r12 = (Uri) SafeParcelReader.createParcelable(r14, r4, Uri.CREATOR);
        goto L4
    L9:
        r11 = SafeParcelReader.createBundle(r14, r4);
        goto L4
    L10:
        r9 = SafeParcelReader.readLong(r14, r4);
        goto L4
    L11:
        r8 = SafeParcelReader.readInt(r14, r4);
        goto L4
    L12:
        r7 = SafeParcelReader.createString(r14, r4);
        goto L4
    L13:
        r6 = SafeParcelReader.createString(r14, r4);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r14, r4);
        goto L4
    L14:
        SafeParcelReader.ensureAtEnd(r14, r3);
        return new DynamicLinkData(r6, r7, r8, r9, r11, r12);
    }

    public DynamicLinkData[] b(int r3) {
        return new DynamicLinkData[r3];
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ DynamicLinkData createFromParcel(Parcel r3) {
        return a(r3);
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ DynamicLinkData[] newArray(int r3) {
        return b(r3);
    }
}
