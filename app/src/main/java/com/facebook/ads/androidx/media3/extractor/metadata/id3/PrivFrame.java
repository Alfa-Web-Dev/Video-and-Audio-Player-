package com.facebook.ads.androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1420a4;
import com.facebook.ads.redexgen.X.N1;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class PrivFrame extends Id3Frame {
    public static byte[] A02;
    public static final Parcelable.Creator<PrivFrame> CREATOR = null;
    public final String A00;
    public final byte[] A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 87);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{2, 24, 87, 79, 86, 93, 74, 5, 69, 71, 92, 67};
    }

    static {
        A01();
        CREATOR = new C1420a4();
    }

    public PrivFrame(Parcel r4) {
        super(A00(8, 4, 66));
        this.A00 = (String) N1.A0f(r4.readString());
        this.A01 = (byte[]) N1.A0f(r4.createByteArray());
    }

    public PrivFrame(String r4, byte[] r5) {
        super(A00(8, 4, 66));
        this.A00 = r4;
        this.A01 = r5;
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
        PrivFrame r6 = (PrivFrame) r5;
        if (N1.A1E(this.A00, r6.A00) == true) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.A01, r6.A01) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        int r3 = 17 * 31;
        if (this.A00 == null) goto L7;
        int result = this.A00.hashCode();
    L6:
        return ((r3 + result) * 31) + Arrays.hashCode(this.A01);
    L7:
        result = 0;
        goto L6
    }

    @Override // com.facebook.ads.androidx.media3.extractor.metadata.id3.Id3Frame
    public final String toString() {
        return this.A00 + A00(0, 8, 111) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A00);
        r3.writeByteArray(this.A01);
    }
}
