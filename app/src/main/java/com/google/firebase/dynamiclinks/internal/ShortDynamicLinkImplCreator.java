package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class ShortDynamicLinkImplCreator implements Parcelable.Creator<ShortDynamicLinkImpl> {
    public ShortDynamicLinkImplCreator() {
    }

    static void c(ShortDynamicLinkImpl r4, Parcel r5, int r6) {
        int r3 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, r4.d(), r6, false);
        SafeParcelWriter.writeParcelable(r5, 2, r4.k(), r6, false);
        SafeParcelWriter.writeTypedList(r5, 3, r4.l(), false);
        SafeParcelWriter.finishObjectHeader(r5, r3);
    }

    public ShortDynamicLinkImpl a(Parcel r8) {
        int r3 = SafeParcelReader.validateObjectHeader(r8);
        Uri r4 = null;
        Uri r5 = null;
        ArrayList r6 = null;
    L4:
        if (r8.dataPosition() >= r3) goto L15;
        int r7 = SafeParcelReader.readHeader(r8);
        int r9 = SafeParcelReader.getFieldId(r7);
        if (r9 != 1) goto L8;
        r4 = (Uri) SafeParcelReader.createParcelable(r8, r7, Uri.CREATOR);
        goto L4
    L8:
        if (r9 != 2) goto L10;
        r5 = (Uri) SafeParcelReader.createParcelable(r8, r7, Uri.CREATOR);
        goto L4
    L10:
        if (r9 != 3) goto L11;
        r6 = SafeParcelReader.createTypedList(r8, r7, ShortDynamicLinkImpl.WarningImpl.CREATOR);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r7);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r3);
        return new ShortDynamicLinkImpl(r4, r5, r6);
    }

    public ShortDynamicLinkImpl[] b(int r3) {
        return new ShortDynamicLinkImpl[r3];
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ ShortDynamicLinkImpl createFromParcel(Parcel r3) {
        return a(r3);
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ ShortDynamicLinkImpl[] newArray(int r3) {
        return b(r3);
    }
}
