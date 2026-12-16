package com.facebook.ads.androidx.media3.extractor.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.AnonymousClass36;
import com.facebook.ads.redexgen.X.C1278Uk;
import com.facebook.ads.redexgen.X.C1425a9;
import com.facebook.ads.redexgen.X.L3;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static byte[] A05;
    public static String[] A06;
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = null;
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 4);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A05 = new byte[]{57, 53, 101, 125, 122, 97, 122, 69, 103, 112, 102, 112, 123, 97, 116, 97, 124, 122, 123, 65, 124, 120, 112, 102, 97, 116, 120, 101, 64, 102, 40, 46, 34, 114, 106, 109, 118, 109, 81, 107, 120, 103, 63, 123, 119, 33, 62, 51, 50, 56, 4, 62, 45, 50, 106, 30, 18, 68, 91, 86, 87, 93, 97, 70, 83, 64, 70, 98, 93, 65, 91, 70, 91, 93, 92, 15, 67, 97, 122, 103, 97, 96, 46, 126, 102, 97, 122, 97, 46, 99, 107, 122, 111, 106, 111, 122, 111, 52, 46, 126, 102, 97, 122, 97, 93, 122, 111, 124, 122, 94, 97, 125, 103, 122, 103, 97, 96, 51};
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
        A06 = new String[]{"PNWawPj1L0QkIz8HpTht8", "OURlRWwitzRzM5nF", "CsT5G3pr2R90MC8uN", "jpyLjyHTo8YwccJDB", "6fZZYjUz7W2hOon3QwyXRukUwG2IfK1Y", "7CSpEmpA18RFiQsioQ2zv363ZnsXerIl", "UxZBsud08pgSboH6toO", "EwyfhpOfpzucV5WzlDKEZgsKZt0tosJq"};
        A01();
        CREATOR = new C1425a9();
    }

    public MotionPhotoMetadata(long r3, long r4, long r5, long r7, long r9) {
        this.A02 = r3;
        this.A01 = r4;
        this.A00 = r5;
        this.A04 = r7;
        this.A03 = r9;
    }

    public MotionPhotoMetadata(Parcel r3) {
        this.A02 = r3.readLong();
        this.A01 = r3.readLong();
        this.A00 = r3.readLong();
        this.A04 = r3.readLong();
        this.A03 = r3.readLong();
    }

    public /* synthetic */ MotionPhotoMetadata(Parcel r3, C1425a9 r4) {
        this(r3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L9;
        MotionPhotoMetadata r8 = (MotionPhotoMetadata) r7;
        if (this.A02 == r8.A02) goto L13;
    L23:
        return false;
    L13:
        if (this.A01 != r8.A01) goto L23;
        if (this.A00 != r8.A00) goto L23;
        if (this.A04 != r8.A04) goto L23;
        long r3 = this.A03;
        if (A06[7].charAt(15) == '2') goto L25;
        A06[0] = "5TjzSOxFV2Y86ArdDBmXi";
        if (r3 != r8.A03) goto L23;
        return true;
    L25:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = AnonymousClass36.A00(this.A02);
        int r3 = ((((17 * 31) + result) * 31) + AnonymousClass36.A00(this.A01)) * 31;
        int result2 = AnonymousClass36.A00(this.A00);
        int r4 = (((r3 + result2) * 31) + AnonymousClass36.A00(this.A04)) * 31;
        int result3 = AnonymousClass36.A00(this.A03);
        return r4 + result3;
    }

    public final String toString() {
        return A00(76, 42, 10) + this.A02 + A00(31, 12, 6) + this.A01 + A00(0, 31, 17) + this.A00 + A00(55, 21, 54) + this.A04 + A00(43, 12, 83) + this.A03;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.A02);
        r3.writeLong(this.A01);
        r3.writeLong(this.A00);
        r3.writeLong(this.A04);
        r3.writeLong(this.A03);
    }
}
