package com.facebook.ads.androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1415Zz;
import com.facebook.ads.redexgen.X.N1;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class GeobFrame extends Id3Frame {
    public static byte[] A04;
    public static String[] A05;
    public static final Parcelable.Creator<GeobFrame> CREATOR = null;
    public final String A00;
    public final String A01;
    public final String A02;
    public final byte[] A03;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_WINSOCK_UNEXPECTED_WRITTEN_BYTES);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {-50, -62, 6, 7, 21, 5, 20, 11, 18, 22, 11, 17, 16, -33, -19, -31, 39, 42, 45, 38, 47, 34, 46, 38, -2, -12, -38, 39, 35, 39, 31, 14, 51, 42, 31, -9, -3, -5, 5, -8};
        if (A05[3].charAt(10) == 'k') goto L7;
        A05[3] = "dTFcQP1Jtz13qPJouOIyfgNERD63vnNj";
        A04 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A05 = new String[]{"E27OPP", "LQtXMc51IH9cBDSQz4x", "ss0SR7FhOoQBIuQTZ6Qztcjw9jR9hSj2", "nME9IqysYduOLHQ4sDt0IwkSmHeOH0Nr", "Q", "LA", "bdhCKpdRxreOwFGHy8iEphp80sQOO86R", "v"};
        A01();
        CREATOR = new C1415Zz();
    }

    public GeobFrame(Parcel r4) {
        super(A00(36, 4, 58));
        this.A02 = (String) N1.A0f(r4.readString());
        this.A01 = (String) N1.A0f(r4.readString());
        this.A00 = (String) N1.A0f(r4.readString());
        this.A03 = (byte[]) N1.A0f(r4.createByteArray());
    }

    public GeobFrame(String r4, String r5, String r6, byte[] r7) {
        super(A00(36, 4, 58));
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
        GeobFrame r6 = (GeobFrame) r5;
        if (N1.A1E(this.A02, r6.A02) == true) goto L13;
    L19:
        return false;
    L13:
        if (N1.A1E(this.A01, r6.A01) == false) goto L19;
        if (N1.A1E(this.A00, r6.A00) == false) goto L19;
        if (Arrays.equals(this.A03, r6.A03) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        int r3 = 17 * 31;
        int r4 = 0;
        if (this.A02 == null) goto L15;
        int result = this.A02.hashCode();
    L5:
        int result2 = (r3 + result) * 31;
        if (this.A01 == null) goto L14;
        int result3 = this.A01.hashCode();
    L8:
        int r5 = (result2 + result3) * 31;
        if (this.A00 == null) goto L17;
        String r6 = this.A00;
        String[] r7 = A05;
        String r8 = r7[7];
        String r9 = r7[4];
        int r10 = r8.length();
        int result4 = r9.length();
        if (r10 != result4) goto L13;
        A05[2] = "LQfWiwlA0VVt21qytm8GIpYwcSmoc9LN";
        r4 = r6.hashCode();
        goto L17
    L13:
        throw new RuntimeException();
    L17:
        int result5 = (r5 + r4) * 31;
        return result5 + Arrays.hashCode(this.A03);
    L14:
        result3 = 0;
        goto L8
    L15:
        result = 0;
        goto L5
    }

    @Override // com.facebook.ads.androidx.media3.extractor.metadata.id3.Id3Frame
    public final String toString() {
        return this.A00 + A00(25, 11, 62) + this.A02 + A00(14, 11, 69) + this.A01 + A00(0, 14, 38) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A02);
        r3.writeString(this.A01);
        r3.writeString(this.A00);
        r3.writeByteArray(this.A03);
    }
}
