package com.facebook.ads.androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1419a3;
import com.facebook.ads.redexgen.X.N1;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class MlltFrame extends Id3Frame {
    public static byte[] A05;
    public static String[] A06;
    public static final Parcelable.Creator<MlltFrame> CREATOR = null;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int[] A03;
    public final int[] A04;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 48);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {15, 14, 14, 22};
        if (A06[1].charAt(29) != 'o') goto L5;
        A06[1] = "Kvp8llCvXTXRNC5jXNCNcZIXjFkrSoDE";
        A05 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A06 = new String[]{"xYFlZ2jS9gdgYlP7fB1066ejsTaRsBVf", "hXNB9WeVAfJWbZ5Wgd6mFyTEJ5hP0oNw", "j2ArwGb6aNcAkwvPV8Cc7f0SAg1G02YR", "CTqJPuvhjiMIQpbN4efAD99PtL8FpJOg", "k51rOGYjjPjBPp4SMMDQM0lrDITAlfxG", "9KqPh05aG07fimLEj4sqoz9DCkbPdJew", "T4ZO1YhxkBMqg4zq80SCRW5ofZZyB6jn", "57dFbvcRjFcqgbOWAa9xngOC33aKhfYa"};
        A01();
        CREATOR = new C1419a3();
    }

    public MlltFrame(int r4, int r5, int r6, int[] r7, int[] r8) {
        super(A00(0, 4, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE));
        this.A02 = r4;
        this.A00 = r5;
        this.A01 = r6;
        this.A03 = r7;
        this.A04 = r8;
    }

    public MlltFrame(Parcel r4) {
        super(A00(0, 4, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE));
        this.A02 = r4.readInt();
        this.A00 = r4.readInt();
        this.A01 = r4.readInt();
        this.A03 = (int[]) N1.A0f(r4.createIntArray());
        this.A04 = (int[]) N1.A0f(r4.createIntArray());
    }

    @Override // com.facebook.ads.androidx.media3.extractor.metadata.id3.Id3Frame, android.os.Parcelable
    public final int describeContents() {
        return 0;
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
        MlltFrame r6 = (MlltFrame) r5;
        if (this.A02 == r6.A02) goto L13;
    L21:
        return false;
    L13:
        if (this.A00 != r6.A00) goto L21;
        if (this.A01 != r6.A01) goto L21;
        if (Arrays.equals(this.A03, r6.A03) == false) goto L21;
        if (Arrays.equals(this.A04, r6.A04) == false) goto L21;
        return true;
    }

    public final int hashCode() {
        int result = this.A02;
        int result2 = ((((17 * 31) + result) * 31) + this.A00) * 31;
        int result3 = this.A01;
        int result4 = (((result2 + result3) * 31) + Arrays.hashCode(this.A03)) * 31;
        int result5 = Arrays.hashCode(this.A04);
        return result4 + result5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.A02);
        r3.writeInt(this.A00);
        r3.writeInt(this.A01);
        r3.writeIntArray(this.A03);
        r3.writeIntArray(this.A04);
    }
}
