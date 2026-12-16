package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class u11 implements Parcelable.Creator {
    public u11() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r8) {
        int r3 = SafeParcelReader.validateObjectHeader(r8);
        int r4 = 0;
        String r5 = null;
        String r6 = null;
    L4:
        if (r8.dataPosition() >= r3) goto L15;
        int r7 = SafeParcelReader.readHeader(r8);
        int r9 = SafeParcelReader.getFieldId(r7);
        if (r9 != 1) goto L8;
        r4 = SafeParcelReader.readInt(r8, r7);
        goto L4
    L8:
        if (r9 != 2) goto L10;
        r5 = SafeParcelReader.createString(r8, r7);
        goto L4
    L10:
        if (r9 != 3) goto L11;
        r6 = SafeParcelReader.createString(r8, r7);
        goto L4
    L11:
        SafeParcelReader.skipUnknownField(r8, r7);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r8, r3);
        return new t11(r4, r5, r6);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r3) {
        return new t11[r3];
    }
}
