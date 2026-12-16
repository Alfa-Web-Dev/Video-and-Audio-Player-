package com.facebook.ads.androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1412Zw;
import com.facebook.ads.redexgen.X.N1;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ChapterFrame extends Id3Frame {
    public static byte[] A06;
    public static String[] A07;
    public static final Parcelable.Creator<ChapterFrame> CREATOR = null;
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final String A04;
    public final Id3Frame[] A05;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 19);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A06 = new byte[]{20, 31, 22, 7};
    }

    static {
        A07 = new String[]{"O8v7hbAlgqy5g86CmEHOaCN1Mzo5s3wF", "JGnQ2Ula0uMSNB5LjbkI16HJ9gF1NLGm", "L", "h0rsWri2qKKCw4wgrGo", "MpCYdBbioeiM9ki8ot1EFjPE8YyVS", "cMWHrHd5y", "A88iZ2PXqdQgWTyON6VxkjWIPV0pgFwu", "UKTxahcD7KMH8UAnDy"};
        A01();
        CREATOR = new C1412Zw();
    }

    public ChapterFrame(Parcel r5) {
        super(A00(0, 4, 68));
        this.A04 = (String) N1.A0f(r5.readString());
        this.A01 = r5.readInt();
        this.A00 = r5.readInt();
        this.A03 = r5.readLong();
        this.A02 = r5.readLong();
        int r3 = r5.readInt();
        this.A05 = new Id3Frame[r3];
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        this.A05[r4] = (Id3Frame) r5.readParcelable(Id3Frame.class.getClassLoader());
        r4 = r4 + 1;
        goto L3
    }

    public ChapterFrame(String r4, int r5, int r6, long r7, long r9, Id3Frame[] r11) {
        super(A00(0, 4, 68));
        this.A04 = r4;
        this.A01 = r5;
        this.A00 = r6;
        this.A03 = r7;
        this.A02 = r9;
        this.A05 = r11;
    }

    @Override // com.facebook.ads.androidx.media3.extractor.metadata.id3.Id3Frame, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L5;
        return true;
    L5:
        String[] r3 = A07;
        String r4 = r3[3];
        String r5 = r3[5];
        if (r4.length() == r5.length()) goto L31;
        String[] r6 = A07;
        r6[3] = "7ySVPocPOH4GSSGYIH3";
        r6[5] = "OPfOhl1dq";
        if (r7 != null) goto L10;
    L11:
        return false;
    L10:
        if (getClass() != r7.getClass()) goto L11;
        ChapterFrame r8 = (ChapterFrame) r7;
        int r9 = this.A01;
        int r10 = r8.A01;
        String[] r11 = A07;
        String r12 = r11[6];
        String r13 = r11[0];
        if (r12.charAt(1) != r13.charAt(1)) goto L15;
        A07[4] = "5V0fDszHokAWirM87HL4xfLReJAzT";
        if (r9 == r10) goto L19;
    L29:
        return false;
    L19:
        if (this.A00 != r8.A00) goto L29;
        if (this.A03 != r8.A03) goto L29;
        if (this.A02 != r8.A02) goto L29;
        if (N1.A1E(this.A04, r8.A04) == false) goto L29;
        if (Arrays.equals(this.A05, r8.A05) == false) goto L29;
        return true;
    L15:
        throw new RuntimeException();
    L31:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = this.A01;
        int r3 = ((((17 * 31) + result) * 31) + this.A00) * 31;
        int result2 = (int) this.A03;
        int result3 = (((r3 + result2) * 31) + ((int) this.A02)) * 31;
        if (this.A04 == null) goto L7;
        int result4 = this.A04.hashCode();
    L6:
        return result3 + result4;
    L7:
        result4 = 0;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        r6.writeString(this.A04);
        r6.writeInt(this.A01);
        r6.writeInt(this.A00);
        r6.writeLong(this.A03);
        r6.writeLong(this.A02);
        r6.writeInt(this.A05.length);
        Id3Frame[] r4 = this.A05;
        int r3 = r4.length;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r6.writeParcelable(r4[r5], 0);
        r5 = r5 + 1;
        goto L3
    }
}
