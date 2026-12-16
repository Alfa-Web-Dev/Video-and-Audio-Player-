package com.facebook.ads.androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1411Zv;
import com.facebook.ads.redexgen.X.N1;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class BinaryFrame extends Id3Frame {
    public static final Parcelable.Creator<BinaryFrame> CREATOR = null;
    public final byte[] A00;

    static {
        CREATOR = new C1411Zv();
    }

    public BinaryFrame(Parcel r3) {
        super((String) N1.A0f(r3.readString()));
        this.A00 = (byte[]) N1.A0f(r3.createByteArray());
    }

    public BinaryFrame(String r3, byte[] r4) {
        super(r3);
        this.A00 = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        BinaryFrame r6 = (BinaryFrame) r5;
        if (this.A00.equals(r6.A00) == true) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.A00, r6.A00) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        int result = this.A00.hashCode();
        return (((17 * 31) + result) * 31) + Arrays.hashCode(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A00);
        r3.writeByteArray(this.A00);
    }
}
