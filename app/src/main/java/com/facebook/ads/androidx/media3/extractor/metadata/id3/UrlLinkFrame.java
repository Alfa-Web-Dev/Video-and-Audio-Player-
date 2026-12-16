package com.facebook.ads.androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1422a6;
import com.facebook.ads.redexgen.X.N1;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class UrlLinkFrame extends Id3Frame {
    public static byte[] A02;
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = null;
    public final String A00;
    public final String A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 74);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{-34, -60, 25, 22, 16, -31};
    }

    static {
        A01();
        CREATOR = new C1422a6();
    }

    public UrlLinkFrame(Parcel r3) {
        super((String) N1.A0f(r3.readString()));
        this.A00 = r3.readString();
        this.A01 = (String) N1.A0f(r3.readString());
    }

    public UrlLinkFrame(String r3, String r4, String r5) {
        super(r3);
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
        UrlLinkFrame r6 = (UrlLinkFrame) r5;
        if (this.A00.equals(r6.A00) == true) goto L13;
    L17:
        return false;
    L13:
        if (N1.A1E(this.A00, r6.A00) == false) goto L17;
        if (N1.A1E(this.A01, r6.A01) == false) goto L17;
        return true;
    }

    public final int hashCode() {
        int result = this.A00.hashCode();
        int result2 = ((17 * 31) + result) * 31;
        int r3 = 0;
        if (this.A00 == null) goto L10;
        int r4 = this.A00.hashCode();
    L5:
        int result3 = (result2 + r4) * 31;
        if (this.A01 == null) goto L9;
        r3 = this.A01.hashCode();
    L9:
        return result3 + r3;
    L10:
        r4 = 0;
        goto L5
    }

    @Override // com.facebook.ads.androidx.media3.extractor.metadata.id3.Id3Frame
    public final String toString() {
        return this.A00 + A00(0, 6, 90) + this.A01;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A00);
        r3.writeString(this.A00);
        r3.writeString(this.A01);
    }
}
