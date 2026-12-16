package com.facebook.ads.androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1418a2;
import com.facebook.ads.redexgen.X.N1;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class InternalFrame extends Id3Frame {
    public static byte[] A03;
    public static String[] A04;
    public static final Parcelable.Creator<InternalFrame> CREATOR = null;
    public final String A00;
    public final String A01;
    public final String A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 100);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{22, 26, 94, 95, 73, 89, 72, 83, 74, 78, 83, 85, 84, 7, 109, 109, 109, 109, 46, 52, 112, 123, 121, 117, 125, 122, 41};
    }

    static {
        A04 = new String[]{"FEFdZAZJLRwRZ9Tnd1FzdQgLItHhxCkV", "2iQPTvL37AovlZI0gNAz0exRfsRK8kRZ", "pcIvPesOxwh16lW8UBjTWmoGq9j", "K0HN", "vFA7MBWtYHYxsPNkzgYH72RJcteArwVB", "w8J54IF3qcH4TMzPnnQ2YcpTMxC7RphN", "Hp1WO5lF0rk8QzEkJHRQlbWFPPCQIIBg", "RAWQ"};
        A01();
        CREATOR = new C1418a2();
    }

    public InternalFrame(Parcel r4) {
        super(A00(14, 4, 36));
        this.A01 = (String) N1.A0f(r4.readString());
        this.A00 = (String) N1.A0f(r4.readString());
        this.A02 = (String) N1.A0f(r4.readString());
    }

    public InternalFrame(String r4, String r5, String r6) {
        super(A00(14, 4, 36));
        this.A01 = r4;
        this.A00 = r5;
        this.A02 = r6;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L13;
        Class<?> r4 = getClass();
        Class<?> r3 = r8.getClass();
        String[] r5 = A04;
        String r6 = r5[1];
        String r7 = r5[0];
        if (r6.charAt(19) != r7.charAt(19)) goto L10;
        String[] r9 = A04;
        r9[7] = "CSM0";
        r9[3] = "ijam";
        if (r4 != r3) goto L13;
        InternalFrame r10 = (InternalFrame) r8;
        if (N1.A1E(this.A00, r10.A00) == true) goto L17;
    L21:
        return false;
    L17:
        if (N1.A1E(this.A01, r10.A01) == false) goto L21;
        if (N1.A1E(this.A02, r10.A02) == false) goto L21;
        return true;
    L10:
        throw new RuntimeException();
    L13:
        return false;
    }

    public final int hashCode() {
        int r3 = 17 * 31;
        int r4 = 0;
        if (this.A01 == null) goto L14;
        int result = this.A01.hashCode();
    L5:
        int result2 = (r3 + result) * 31;
        if (this.A00 == null) goto L13;
        int r5 = this.A00.hashCode();
    L8:
        int result3 = (result2 + r5) * 31;
        if (this.A02 == null) goto L12;
        r4 = this.A02.hashCode();
    L12:
        return result3 + r4;
    L13:
        r5 = 0;
        goto L8
    L14:
        result = 0;
        goto L5
    }

    @Override // com.facebook.ads.androidx.media3.extractor.metadata.id3.Id3Frame
    public final String toString() {
        return this.A00 + A00(18, 9, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE) + this.A01 + A00(0, 14, 94) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A00);
        r3.writeString(this.A01);
        r3.writeString(this.A02);
    }
}
