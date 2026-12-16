package com.facebook.ads.androidx.media3.extractor.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.C1278Uk;
import com.facebook.ads.redexgen.X.C1407Zr;
import com.facebook.ads.redexgen.X.L3;
import com.facebook.ads.redexgen.X.N1;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class IcyHeaders implements Metadata.Entry {
    public static byte[] A06;
    public static String[] A07;
    public static final Parcelable.Creator<IcyHeaders> CREATOR = null;
    public final int A00;
    public final int A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A06, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] ^ r6) ^ 116);
        if (A07[6].length() != 29) goto L8;
        String[] r9 = A07;
        r9[0] = "8JA8MZTI0WIsqu6T3uF5melGPUyys";
        r9[5] = "qOom5UOYrwWd2zc5O0W3JqQ6ci33z";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A06 = new byte[]{106, 100, 104, 42, 33, 60, 58, 41, 60, 45, 117, 36, 42, 38, 97, 99, 104, 116, 99, 59, 36, 126, 114, 63, 55, 38, 51, 54, 51, 38, 51, 27, 60, 38, 55, 32, 36, 51, 62, 111, 65, 107, 113, 64, 109, 105, 108, 109, 122, 123, 50, 40, 102, 105, 101, 109, 53, 42};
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
        A07 = new String[]{"0IguTEw4U6C2NMcdViEhCLNrP1HBe", "yjHmTg2gQICt2PVTiETqFkORSp", "rZOgJCuyaxsYqLcXBTq4BDh2Xjgm", "fHfz63T2aeiVkvt9", "XnZuLu5RJoBgAGeNpl0P4Sbvu2", "fhjC2OfPeM4M2KScJ5GNV6JP3cG9r", "ix1hMeqSOqhtFJaBainpvHaLGDfTe", "LaCaPBF2"};
        A01();
        CREATOR = new C1407Zr();
    }

    public IcyHeaders(Parcel r3) {
        this.A00 = r3.readInt();
        this.A02 = r3.readString();
        this.A03 = r3.readString();
        this.A04 = r3.readString();
        this.A05 = N1.A1C(r3);
        this.A01 = r3.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if (r6 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r6.getClass()) goto L9;
        IcyHeaders r7 = (IcyHeaders) r6;
        if (this.A00 != r7.A00) goto L16;
        boolean r3 = N1.A1E(this.A02, r7.A02);
        if (A07[6].length() != 29) goto L15;
        String[] r4 = A07;
        r4[1] = "JpT9CTUxMPKPlvoxjRH7byhB25";
        r4[4] = "hAXsDCyi4RpVequHi7UEAwneWC";
        if (r3 == false) goto L16;
        boolean r5 = N1.A1E(this.A03, r7.A03);
        String[] r8 = A07;
        String r9 = r8[0];
        String r10 = r8[5];
        if (r9.length() == r10.length()) goto L34;
        A07[2] = "NVQ5SALKGdqVlmStLLDhWOO";
        if (r5 == false) goto L16;
    L23:
        boolean r11 = N1.A1E(this.A04, r7.A04);
        if (A07[2].length() == 25) goto L32;
        String[] r12 = A07;
        r12[1] = "4CCF8H7kr34MtfYiTjDNzJjNGh";
        r12[4] = "u0Grbcu5l5FMz4mkqOaA0zRQaQ";
        if (r11 == false) goto L16;
    L28:
        if (this.A05 != r7.A05) goto L16;
        if (this.A01 != r7.A01) goto L16;
        return true;
    L32:
        if (r11 == false) goto L16;
    L34:
        String[] r13 = A07;
        r13[0] = "hFCFlWjk6QqfprmCExCbZpsEchnUQ";
        r13[5] = "dZJ5theZhu30X0X0QULvdHaGEyEoC";
        if (r5 == false) goto L16;
    L15:
        throw new RuntimeException();
    L16:
        return false;
    }

    public final int hashCode() {
        int r3 = ((17 * 31) + this.A00) * 31;
        int r4 = 0;
        if (this.A02 == null) goto L16;
        int r5 = this.A02.hashCode();
    L5:
        int r6 = (r3 + r5) * 31;
        if (this.A03 == null) goto L15;
        int r7 = this.A03.hashCode();
    L8:
        int r8 = (r6 + r7) * 31;
        if (this.A04 == null) goto L11;
        r4 = this.A04.hashCode();
    L11:
        int r9 = (((r8 + r4) * 31) + (this.A05 ? 1 : 0)) * 31;
        String[] r10 = A07;
        String r11 = r10[0];
        String r12 = r10[5];
        if (r11.length() != r12.length()) goto L14;
        A07[2] = "jo4bIXacV69BRUxSfoYGijRE2uUlXO";
        return r9 + this.A01;
    L14:
        throw new RuntimeException();
    L15:
        r7 = 0;
        goto L8
    L16:
        r5 = 0;
        goto L5
    }

    public final String toString() {
        return A00(40, 18, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE) + this.A03 + A00(11, 10, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE) + this.A02 + A00(0, 11, 60) + this.A00 + A00(21, 19, 38) + this.A01;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.A00);
        r3.writeString(this.A02);
        r3.writeString(this.A03);
        r3.writeString(this.A04);
        N1.A0w(r3, this.A05);
        r3.writeInt(this.A01);
    }
}
