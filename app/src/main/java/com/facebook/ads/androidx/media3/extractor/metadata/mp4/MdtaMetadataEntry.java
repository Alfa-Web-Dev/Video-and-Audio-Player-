package com.facebook.ads.androidx.media3.extractor.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.C1278Uk;
import com.facebook.ads.redexgen.X.C1424a8;
import com.facebook.ads.redexgen.X.L3;
import com.facebook.ads.redexgen.X.N1;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static byte[] A04;
    public static String[] A05;
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = null;
    public final int A00;
    public final int A01;
    public final String A02;
    public final byte[] A03;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 106);
        if (A05[1].length() == 20) goto L9;
        A05[6] = "KEjdsINDUWMURIGA7X1xzrcJ3tXs8gqI";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A04 = new byte[]{83, 74, 90, 71, 32, 6, 81, 75, 95, 35};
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
        A05 = new String[]{"TKz69VIN8JoZrrOZP8V0pla6pABFeU3D", "TYrnOpTSx2BLyyx", "IFft2hj8ocKMfmGdOQdlBiTCg2VR", "zXeA8qiLLlL1F8AkHX1xSr1mTg7UG8ZT", "DqVR1NzpoIJLVxRFW66qkdez9oWr3PU7", "zhBLudd8EFE4Q71OnygrqSkVNrgbenQf", "AYLuOjzh3dktCTh8pk3CJZDQiauqWzeG", "7j79Ec3H4UsmfYXxwvnjo4vaSQgAyTVE"};
        A01();
        CREATOR = new C1424a8();
    }

    public MdtaMetadataEntry(Parcel r3) {
        this.A02 = (String) N1.A0f(r3.readString());
        this.A03 = (byte[]) N1.A0f(r3.createByteArray());
        this.A00 = r3.readInt();
        this.A01 = r3.readInt();
    }

    public /* synthetic */ MdtaMetadataEntry(Parcel r3, C1424a8 r4) {
        this(r3);
    }

    public MdtaMetadataEntry(String r3, byte[] r4, int r5, int r6) {
        this.A02 = r3;
        this.A03 = r4;
        this.A00 = r5;
        this.A01 = r6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if (A05[2].length() == 2) goto L23;
        A05[0] = "2DGGST2lP0V1TBHQI2FqYcflIlk8wrMX";
        if (r6 != null) goto L10;
    L11:
        return false;
    L10:
        if (getClass() != r6.getClass()) goto L11;
        MdtaMetadataEntry r7 = (MdtaMetadataEntry) r6;
        if (this.A02.equals(r7.A02) == true) goto L15;
    L21:
        return false;
    L15:
        if (Arrays.equals(this.A03, r7.A03) == false) goto L21;
        if (this.A00 != r7.A00) goto L21;
        if (this.A01 != r7.A01) goto L21;
        return true;
    L23:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = this.A02.hashCode();
        int result2 = ((((17 * 31) + result) * 31) + Arrays.hashCode(this.A03)) * 31;
        int result3 = this.A00;
        return ((result2 + result3) * 31) + this.A01;
    }

    public final String toString() {
        return A00(0, 10, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE) + this.A02;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A02);
        r3.writeByteArray(this.A03);
        r3.writeInt(this.A00);
        r3.writeInt(this.A01);
    }
}
