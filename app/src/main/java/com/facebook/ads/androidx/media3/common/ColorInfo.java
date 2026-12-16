package com.facebook.ads.androidx.media3.common;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.muxer.WebmConstants;
import com.facebook.ads.redexgen.X.C1285Us;
import com.facebook.ads.redexgen.X.InterfaceC1017Js;
import com.facebook.ads.redexgen.X.InterfaceC1018Jt;
import com.facebook.ads.redexgen.X.KO;
import com.facebook.ads.redexgen.X.KP;
import com.facebook.ads.redexgen.X.N1;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ColorInfo implements InterfaceC1018Jt, Parcelable {
    public static byte[] A05;
    public static String[] A06;
    public static final Parcelable.Creator<ColorInfo> A07 = null;
    public static final InterfaceC1017Js<ColorInfo> A08 = null;
    public static final ColorInfo A09 = null;
    public static final ColorInfo A0A = null;
    public int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final byte[] A04;

    public static String A07(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 53);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A08() {
        A05 = new byte[]{27, 95, 83, 102, 112, 22, 20, 22, 20, 66, 84, 54, 48, 49, 54, 32, 67, 68, 77, 5, 41, 42, 41, 52, 15, 40, 32, 41, 110, 79, 124, 101, 101, 41, 123, 104, 103, 110, 108, 17, 55, 59, 59, 55, 118, 100, 120, 100, 98, 102, 109, 106, 79, 75, 79, 82, 67, 66, 6, 84, 71, 72, 65, 67, 12, 41, 46, 37, 33, 50, 9, 30, 8, 122, 9, 23, 10, 14, 31, 122, 107, 109, 106, 23, 82, 85, 51, 49, 57, 53, 33, 81, 80, 1, 58, 48, 49, 50, 61, 58, 49, 48, 116, 55, 59, 56, 59, 38, 116, 38, 53, 58, 51, 49, 17, 42, 32, 33, 34, 45, 42, 33, 32, 100, 39, 43, 40, 43, 54, 100, 55, 52, 37, 39, 33, 44, 23, 29, 28, 31, 16, 23, 28, 29, 89, 26, 22, 21, 22, 11, 89, 13, 11, 24, 23, 10, 31, 28, 11, 26, 33, 60, 42, 59, 111, 44, 32, 35, 32, 61, 111, 61, 46, 33, 40, 42, 97, 90, 71, 81, 64, 20, 87, 91, 88, 91, 70, 20, 71, 68, 85, 87, 81, 20, 47, 50, 36, 53, 97, 34, 46, 45, 46, 51, 97, 53, 51, 32, 47, 50, 39, 36, 51, 62, 31, 10, 15};
    }

    static {
        A06 = new String[]{"LF3qlrwHmlqaMCDZexiPj7odj5jzplw2", "2uKC", "zTs3CzDNUqEu8v9iPIAn2Ntd8EUyS5OH", "KWTH", "CXJ4DpF2fEii12q2BB1IcYgOntWlzn47", "GNA8Ip7ULkCAngwkl8oSSpasKS1zENNp", "1F2IL3SoeNmyxlpVtmF30A6VPcuW9", "wxGuyiNvlDM2D2pbOLdXQBN6UF3NT5tw"};
        A08();
        A09 = new ColorInfo(1, 2, 3, null);
        A0A = new KP().A01(1).A00(1).A02(2).A03();
        A07 = new KO();
        A08 = new C1285Us();
    }

    public ColorInfo(int r3, int r4, int r5, byte[] r6) {
        this.A02 = r3;
        this.A01 = r4;
        this.A03 = r5;
        this.A04 = r6;
    }

    public ColorInfo(Parcel r3) {
        this.A02 = r3.readInt();
        this.A01 = r3.readInt();
        this.A03 = r3.readInt();
        boolean hasHdrStaticInfo = N1.A1C(r3);
        if (hasHdrStaticInfo == false) goto L7;
        byte[] r4 = r3.createByteArray();
    L5:
        this.A04 = r4;
        return;
    L7:
        r4 = null;
        goto L5
    }

    @Pure
    public static int A00(int r3) {
        switch(r3) {
            case 1: goto L9;
            case 2: goto L3;
            case 3: goto L3;
            case 4: goto L7;
            case 5: goto L7;
            case 6: goto L7;
            case 7: goto L7;
            case 8: goto L3;
            case 9: goto L5;
            default: goto L3;
        };
    L3:
        return -1;
    L5:
        return 6;
    L7:
        return 2;
    L9:
        return 1;
    }

    @Pure
    public static int A01(int r3) {
        switch(r3) {
            case 1: goto L13;
            case 4: goto L11;
            case 6: goto L13;
            case 7: goto L13;
            case 13: goto L9;
            case 16: goto L7;
            case 18: goto L5;
            default: goto L3;
        };
    L3:
        return -1;
    L5:
        return 7;
    L7:
        return 6;
    L9:
        return 2;
    L11:
        return 10;
    L13:
        return 3;
    }

    public static /* synthetic */ ColorInfo A02(Bundle r5) {
        return new ColorInfo(r5.getInt(A06(0), -1), r5.getInt(A06(1), -1), r5.getInt(A06(2), -1), r5.getByteArray(A06(3)));
    }

    public static String A03(int r4) {
        switch(r4) {
            case -1: goto L14;
            case 0: goto L4;
            case 1: goto L12;
            case 2: goto L5;
            default: goto L4;
        };
    L5:
        String[] r3 = A06;
        String r5 = r3[5];
        String r6 = r3[2];
        if (r5.charAt(13) == r6.charAt(13)) goto L10;
        A06[7] = "7f9Tc3OFirgY2iR2l5WZAaNDLAMOT4ey";
        return A07(51, 13, 19);
    L10:
        throw new RuntimeException();
    L4:
        return A07(93, 21, 97);
    L12:
        return A07(29, 10, 60);
    L14:
        return A07(WebmConstants.MkvEbmlElement.CHANNELS, 17, 122);
    }

    public static String A04(int r3) {
        switch(r3) {
            case -1: goto L12;
            case 0: goto L4;
            case 1: goto L10;
            case 2: goto L8;
            case 3: goto L4;
            case 4: goto L4;
            case 5: goto L4;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return A07(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 21, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE);
    L6:
        return A07(3, 6, 17);
    L8:
        return A07(9, 5, 53);
    L10:
        return A07(14, 5, 65);
    L12:
        return A07(WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 17, 1);
    }

    public static String A05(int r3) {
        switch(r3) {
            case -1: goto L18;
            case 0: goto L4;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L4;
            case 5: goto L4;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L4;
            case 9: goto L4;
            case 10: goto L6;
            default: goto L4;
        };
    L4:
        return A07(135, 24, 76);
    L6:
        return A07(39, 9, 99);
    L8:
        return A07(48, 3, 31);
    L10:
        return A07(84, 9, 52);
    L12:
        return A07(70, 14, 111);
    L14:
        return A07(Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 4, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL);
    L16:
        return A07(64, 6, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
    L18:
        return A07(193, 20, 116);
    }

    public static String A06(int r3) {
        return Integer.toString(r3, 36);
    }

    public static boolean A09(ColorInfo r3) {
        if (r3 != null) goto L4;
    L9:
        return false;
    L4:
        if (r3.A03 != 7) goto L6;
    L7:
        return true;
    L6:
        if (r3.A03 != 6) goto L9;
        goto L7
    }

    public final KP A0A() {
        return new KP(this, null);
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
        ColorInfo r6 = (ColorInfo) r5;
        if (this.A02 == r6.A02) goto L13;
    L19:
        return false;
    L13:
        if (this.A01 != r6.A01) goto L19;
        if (this.A03 != r6.A03) goto L19;
        if (Arrays.equals(this.A04, r6.A04) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L5;
        int result = this.A02;
        int result2 = ((((17 * 31) + result) * 31) + this.A01) * 31;
        int result3 = this.A03;
        this.A00 = ((result2 + result3) * 31) + Arrays.hashCode(this.A04);
    L5:
        int result4 = this.A00;
        return result4;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder().append(A07(19, 10, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE)).append(A04(this.A02));
        String r4 = A07(1, 2, 70);
        StringBuilder r5 = r3.append(r4).append(A03(this.A01)).append(r4).append(A05(this.A03)).append(r4);
        if (this.A04 == null) goto L7;
        boolean r6 = true;
    L6:
        return r5.append(r6).append(A07(0, 1, 7)).toString();
    L7:
        r6 = false;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.A02);
        r3.writeInt(this.A01);
        r3.writeInt(this.A03);
        if (this.A04 == null) goto L9;
        boolean r5 = true;
    L5:
        N1.A0w(r3, r5);
        if (this.A04 == null) goto L10;
        r3.writeByteArray(this.A04);
        return;
    L10:
        return;
    L9:
        r5 = false;
        goto L5
    }
}
