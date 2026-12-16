package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes4.dex */
public class RemoteMessageCreator implements Parcelable.Creator<RemoteMessage> {
    public RemoteMessageCreator() {
    }

    static void c(RemoteMessage r3, Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeBundle(r4, 2, r3.f44267f, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    public RemoteMessage a(Parcel r6) {
        int r3 = SafeParcelReader.validateObjectHeader(r6);
        Bundle r4 = null;
    L4:
        if (r6.dataPosition() >= r3) goto L9;
        int r5 = SafeParcelReader.readHeader(r6);
        if (SafeParcelReader.getFieldId(r5) != 2) goto L7;
        r4 = SafeParcelReader.createBundle(r6, r5);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r6, r5);
        goto L4
    L9:
        SafeParcelReader.ensureAtEnd(r6, r3);
        return new RemoteMessage(r4);
    }

    public RemoteMessage[] b(int r3) {
        return new RemoteMessage[r3];
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ RemoteMessage createFromParcel(Parcel r3) {
        return a(r3);
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ RemoteMessage[] newArray(int r3) {
        return b(r3);
    }
}
