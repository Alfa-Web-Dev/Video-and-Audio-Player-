package com.google.firebase.dynamiclinks.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes4.dex */
public class WarningImplCreator implements Parcelable.Creator<ShortDynamicLinkImpl.WarningImpl> {
    public WarningImplCreator() {
    }

    static void c(ShortDynamicLinkImpl.WarningImpl r3, Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 2, r3.k(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    public ShortDynamicLinkImpl.WarningImpl a(Parcel r6) {
        int r3 = SafeParcelReader.validateObjectHeader(r6);
        String r4 = null;
    L4:
        if (r6.dataPosition() >= r3) goto L9;
        int r5 = SafeParcelReader.readHeader(r6);
        if (SafeParcelReader.getFieldId(r5) != 2) goto L7;
        r4 = SafeParcelReader.createString(r6, r5);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r6, r5);
        goto L4
    L9:
        SafeParcelReader.ensureAtEnd(r6, r3);
        return new ShortDynamicLinkImpl.WarningImpl(r4);
    }

    public ShortDynamicLinkImpl.WarningImpl[] b(int r3) {
        return new ShortDynamicLinkImpl.WarningImpl[r3];
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ ShortDynamicLinkImpl.WarningImpl createFromParcel(Parcel r3) {
        return a(r3);
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ ShortDynamicLinkImpl.WarningImpl[] newArray(int r3) {
        return b(r3);
    }
}
