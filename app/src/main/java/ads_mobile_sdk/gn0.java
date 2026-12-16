package ads_mobile_sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class gn0 implements Parcelable.Creator {
    public gn0() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r6) {
        int r3 = SafeParcelReader.validateObjectHeader(r6);
        String r4 = null;
    L4:
        if (r6.dataPosition() >= r3) goto L9;
        int r5 = SafeParcelReader.readHeader(r6);
        if (SafeParcelReader.getFieldId(r5) != 1) goto L7;
        r4 = SafeParcelReader.createString(r6, r5);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r6, r5);
        goto L4
    L9:
        SafeParcelReader.ensureAtEnd(r6, r3);
        return new fn0(r4);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r3) {
        return new fn0[r3];
    }
}
