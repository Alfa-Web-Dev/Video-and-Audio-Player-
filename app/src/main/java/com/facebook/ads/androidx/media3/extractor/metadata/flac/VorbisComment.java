package com.facebook.ads.androidx.media3.extractor.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.C1278Uk;
import com.facebook.ads.redexgen.X.C1405Zp;
import com.facebook.ads.redexgen.X.L3;
import com.facebook.ads.redexgen.X.N1;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public static byte[] A02;
    public static final Parcelable.Creator<VorbisComment> CREATOR = null;
    public final String A00;
    public final String A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 34);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{-65, -54, -73, -82, -108};
    }

    @Override // com.facebook.ads.androidx.media3.common.Metadata.Entry
    public final /* synthetic */ byte[] AAE() {
        return L3.A01(this);
    }

    @Override // com.facebook.ads.androidx.media3.common.Metadata.Entry
    public final /* synthetic */ C1278Uk AAF() {
        return L3.A00(this);
    }

    static {
        A01();
        CREATOR = new C1405Zp();
    }

    public VorbisComment(Parcel r3) {
        this.A00 = (String) N1.A0f(r3.readString());
        this.A01 = (String) N1.A0f(r3.readString());
    }

    public VorbisComment(String r3, String r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // android.os.Parcelable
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
        VorbisComment r6 = (VorbisComment) r5;
        if (this.A00.equals(r6.A00) == true) goto L13;
    L15:
        return false;
    L13:
        if (this.A01.equals(r6.A01) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        int result = this.A00.hashCode();
        return (((17 * 31) + result) * 31) + this.A01.hashCode();
    }

    public final String toString() {
        return A00(1, 4, 82) + this.A00 + A00(0, 1, 96) + this.A01;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A00);
        r3.writeString(this.A01);
    }
}
