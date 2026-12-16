package com.facebook.ads.androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1414Zy;
import com.facebook.ads.redexgen.X.N1;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class CommentFrame extends Id3Frame {
    public static byte[] A03;
    public static final Parcelable.Creator<CommentFrame> CREATOR = null;
    public final String A00;
    public final String A01;
    public final String A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 45);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{97, 85, -103, -102, -88, -104, -89, -98, -91, -87, -98, -92, -93, 114, 123, 97, -83, -94, -81, -88, -74, -94, -88, -90, 126, -27, -15, -17, -17};
    }

    static {
        A01();
        CREATOR = new C1414Zy();
    }

    public CommentFrame(Parcel r4) {
        super(A00(25, 4, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE));
        this.A01 = (String) N1.A0f(r4.readString());
        this.A00 = (String) N1.A0f(r4.readString());
        this.A02 = (String) N1.A0f(r4.readString());
    }

    public CommentFrame(String r4, String r5, String r6) {
        super(A00(25, 4, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE));
        this.A01 = r4;
        this.A00 = r5;
        this.A02 = r6;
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
        CommentFrame r6 = (CommentFrame) r5;
        if (N1.A1E(this.A00, r6.A00) == true) goto L13;
    L17:
        return false;
    L13:
        if (N1.A1E(this.A01, r6.A01) == false) goto L17;
        if (N1.A1E(this.A02, r6.A02) == false) goto L17;
        return true;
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
        return this.A00 + A00(14, 11, 20) + this.A01 + A00(0, 14, 8) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A00);
        r3.writeString(this.A01);
        r3.writeString(this.A02);
    }
}
