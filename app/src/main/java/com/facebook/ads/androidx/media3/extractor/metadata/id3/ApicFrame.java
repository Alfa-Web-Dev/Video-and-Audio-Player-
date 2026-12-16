package com.facebook.ads.androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1410Zu;
import com.facebook.ads.redexgen.X.N1;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ApicFrame extends Id3Frame {
    public static byte[] A04;
    public static final Parcelable.Creator<ApicFrame> CREATOR = null;
    public final int A00;
    public final String A01;
    public final String A02;
    public final byte[] A03;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A04 = new byte[]{88, 84, 16, 17, 7, 23, 6, 29, 4, 0, 29, 27, 26, 73, 23, 13, 64, 68, 64, 72, 121, 84, 93, 72, 16, 105, 120, 97, 107};
    }

    static {
        A01();
        CREATOR = new C1410Zu();
    }

    public ApicFrame(Parcel r4) {
        super(A00(25, 4, 88));
        this.A02 = (String) N1.A0f(r4.readString());
        this.A01 = r4.readString();
        this.A00 = r4.readInt();
        this.A03 = (byte[]) N1.A0f(r4.createByteArray());
    }

    public ApicFrame(String r4, String r5, int r6, byte[] r7) {
        super(A00(25, 4, 88));
        this.A02 = r4;
        this.A01 = r5;
        this.A00 = r6;
        this.A03 = r7;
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
        ApicFrame r6 = (ApicFrame) r5;
        if (this.A00 == r6.A00) goto L13;
    L19:
        return false;
    L13:
        if (N1.A1E(this.A02, r6.A02) == false) goto L19;
        if (N1.A1E(this.A01, r6.A01) == false) goto L19;
        if (Arrays.equals(this.A03, r6.A03) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        int result = this.A00;
        int result2 = ((17 * 31) + result) * 31;
        int r3 = 0;
        if (this.A02 == null) goto L10;
        int result3 = this.A02.hashCode();
    L5:
        int result4 = (result2 + result3) * 31;
        if (this.A01 == null) goto L9;
        r3 = this.A01.hashCode();
    L9:
        return ((result4 + r3) * 31) + Arrays.hashCode(this.A03);
    L10:
        result3 = 0;
        goto L5
    }

    @Override // com.facebook.ads.androidx.media3.extractor.metadata.id3.Id3Frame
    public final String toString() {
        return this.A00 + A00(14, 11, 93) + this.A02 + A00(0, 14, 4) + this.A01;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A02);
        r3.writeString(this.A01);
        r3.writeInt(this.A00);
        r3.writeByteArray(this.A03);
    }
}
