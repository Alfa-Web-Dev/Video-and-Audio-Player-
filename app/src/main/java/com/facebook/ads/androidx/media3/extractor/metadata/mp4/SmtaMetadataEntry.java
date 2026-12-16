package com.facebook.ads.androidx.media3.extractor.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.AnonymousClass19;
import com.facebook.ads.redexgen.X.C1278Uk;
import com.facebook.ads.redexgen.X.C1429aE;
import com.facebook.ads.redexgen.X.L3;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class SmtaMetadataEntry implements Metadata.Entry {
    public static byte[] A02;
    public static String[] A03;
    public static final Parcelable.Creator<SmtaMetadataEntry> CREATOR = null;
    public final float A00;
    public final int A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 58);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{-60, -72, 11, 14, -5, -20, -3, 5, 8, 7, 10, -7, 4, -28, -7, 17, -3, 10, -37, 7, 13, 6, 12, -43, -79, -85, -78, -97, 120, 94, -95, -97, -82, -78, -77, -80, -93, -124, -80, -97, -85, -93, -112, -97, -78, -93, 123};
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
        A03 = new String[]{"SzuhOgFsiCaRkUuGKktwTNtTDv", "rW70MU3fa2BPscOQeuWwpwlJ99UBK2rG", "J97HKmmLUGyBL9RmlRd0QZP27kKayuPA", "6qAJche5EZr0GDtBPVQHOIx0ErgXW92W", "VzkDnOJf7Xp424H6wlcAjtLHxcnXV1G5", "0HaeXAsqWuGRiJw427JvU7", "88BKVaaGAurNttZdaA", "mbltfkWJx4r4wMgOg7hCYZd0imnRQqGT"};
        A01();
        CREATOR = new C1429aE();
    }

    public SmtaMetadataEntry(float r3, int r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    public SmtaMetadataEntry(Parcel r3) {
        this.A00 = r3.readFloat();
        this.A01 = r3.readInt();
    }

    public /* synthetic */ SmtaMetadataEntry(Parcel r3, C1429aE r4) {
        this(r3);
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
        SmtaMetadataEntry r6 = (SmtaMetadataEntry) r5;
        if (A03[4].charAt(22) != 'L') goto L13;
        A03[6] = "hl2aXI9Koz6I";
        if (this.A00 == r6.A00) goto L17;
    L19:
        return false;
    L17:
        if (this.A01 != r6.A01) goto L19;
        return true;
    L13:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = AnonymousClass19.A00(this.A00);
        return (((17 * 31) + result) * 31) + this.A01;
    }

    public final String toString() {
        return A00(24, 23, 4) + this.A00 + A00(0, 24, 94) + this.A01;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeFloat(this.A00);
        r3.writeInt(this.A01);
    }
}
