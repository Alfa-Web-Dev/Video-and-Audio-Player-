package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;

/* JADX INFO: loaded from: classes3.dex */
public final class zbt implements Parcelable.Creator {
    public zbt() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r13) {
        int r3 = SafeParcelReader.validateObjectHeader(r13);
        String r4 = null;
        String r5 = null;
        String r6 = null;
        String r7 = null;
        Uri r8 = null;
        String r9 = null;
        String r10 = null;
        String r11 = null;
        PublicKeyCredential r12 = null;
    L4:
        if (r13.dataPosition() >= r3) goto L17;
        int r14 = SafeParcelReader.readHeader(r13);
        switch(SafeParcelReader.getFieldId(r14)) {
            case 1: goto L16;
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
        r12 = (PublicKeyCredential) SafeParcelReader.createParcelable(r13, r14, PublicKeyCredential.CREATOR);
        goto L4
    L9:
        r11 = SafeParcelReader.createString(r13, r14);
        goto L4
    L10:
        r10 = SafeParcelReader.createString(r13, r14);
        goto L4
    L11:
        r9 = SafeParcelReader.createString(r13, r14);
        goto L4
    L12:
        r8 = (Uri) SafeParcelReader.createParcelable(r13, r14, Uri.CREATOR);
        goto L4
    L13:
        r7 = SafeParcelReader.createString(r13, r14);
        goto L4
    L14:
        r6 = SafeParcelReader.createString(r13, r14);
        goto L4
    L15:
        r5 = SafeParcelReader.createString(r13, r14);
        goto L4
    L16:
        r4 = SafeParcelReader.createString(r13, r14);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r13, r14);
        goto L4
    L17:
        SafeParcelReader.ensureAtEnd(r13, r3);
        return new SignInCredential(r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r3) {
        return new SignInCredential[r3];
    }
}
