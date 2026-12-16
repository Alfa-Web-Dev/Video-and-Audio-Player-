package com.facebook.ads.androidx.media3.extractor.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.C1029Ke;
import com.facebook.ads.redexgen.X.C1278Uk;
import com.facebook.ads.redexgen.X.C1401Zl;
import com.facebook.ads.redexgen.X.N1;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class EventMessage implements Metadata.Entry {
    public static byte[] A06;
    public static String[] A07;
    public static final C1278Uk A08 = null;
    public static final C1278Uk A09 = null;
    public static final Parcelable.Creator<EventMessage> CREATOR = null;
    public int A00;
    public final long A01;
    public final long A02;
    public final String A03;
    public final String A04;
    public final byte[] A05;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 51);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A06 = new byte[]{116, 104, -84, -67, -70, -87, -68, -79, -73, -74, -107, -69, -123, -123, 121, -62, -67, -106, 99, 87, -83, -104, -93, -84, -100, 116, -66, -58, -52, -64, -77, -103, -20, -36, -31, -34, -26, -34, -74, -107, -92, -92, -96, -99, -105, -107, -88, -99, -93, -94, 99, -99, -104, 103, -104, -89, -89, -93, -96, -102, -104, -85, -96, -90, -91, 102, -81, 100, -86, -102, -85, -100, 106, 108, -61, -49, -49, -53, -50, -107, -118, -118, -68, -54, -56, -64, -65, -60, -68, -119, -54, -51, -62, -118, -64, -56, -50, -62, -118, -92, -97, -114, -99, -87, -87, -91, -88, 111, 100, 100, -103, -102, -85, -102, -95, -92, -91, -102, -89, 99, -106, -91, -91, -95, -102, 99, -104, -92, -94, 100, -88, -87, -89, -102, -106, -94, -98, -93, -100, 100, -102, -94, -88, -100, 98, -98, -103, 104, 30, 27, 23, -29, 28, 12, 29, 14, -29, 28, 12, 29, 14, -36, -34, -29, -37, -39, -38, -35, -29, 11, 18, 23};
    }

    static {
        A07 = new String[]{"6rghh63x9BsYHCvlUifZzHDjJXWwGgNX", "A3Acvw5DT5dFcBIoDBC0ZN8fHwcs2g", "g", "D", "sNHbQbtKTZ7RwSsMgOajnJhXkLoZoliL", "8pMXNTeZG0lsloNtly", "cetMnY6s5u", "HqVYgjQTcrdad8ZHEMcqG7WsZ37zSWio"};
        A01();
        A08 = new C1029Ke().A11(A00(39, 15, 1)).A14();
        A09 = new C1029Ke().A11(A00(54, 20, 4)).A14();
        CREATOR = new C1401Zl();
    }

    public EventMessage(Parcel r3) {
        this.A03 = (String) N1.A0f(r3.readString());
        this.A04 = (String) N1.A0f(r3.readString());
        this.A01 = r3.readLong();
        this.A02 = r3.readLong();
        this.A05 = (byte[]) N1.A0f(r3.createByteArray());
    }

    public EventMessage(String r3, String r4, long r5, long r6, byte[] r7) {
        this.A03 = r3;
        this.A04 = r4;
        this.A01 = r5;
        this.A02 = r6;
        this.A05 = r7;
    }

    @Override // com.facebook.ads.androidx.media3.common.Metadata.Entry
    public final byte[] AAE() {
        if (AAF() != null) goto L5;
        return null;
    L5:
        return this.A05;
    }

    @Override // com.facebook.ads.androidx.media3.common.Metadata.Entry
    public final C1278Uk AAF() {
        String r3 = this.A03;
        switch(r3.hashCode()) {
            case -1468477611: goto L16;
            case -795945609: goto L12;
            case 1303648457: goto L9;
            default: goto L4;
        };
    L4:
        byte r4 = -1;
    L5:
        switch(r4) {
            case 0: goto L27;
            case 1: goto L27;
            case 2: goto L25;
            default: goto L6;
        };
    L6:
        return null;
    L25:
        return A09;
    L27:
        return A08;
    L16:
        String[] r5 = A07;
        String r6 = r5[7];
        String r7 = r5[4];
        if (r6.charAt(30) != r7.charAt(30)) goto L19;
        A07[0] = "DsjgDjWiKlUGwWEYGsFY9OFngWok7FQT";
        if (r3.equals(A00(148, 24, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE)) == false) goto L4;
    L20:
        r4 = 2;
        goto L5
    L19:
        if (r3.equals(A00(148, 24, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE)) == false) goto L4;
    L9:
        if (r3.equals(A00(102, 46, 2)) == false) goto L4;
        r4 = 1;
        goto L5
    L12:
        if (A07[0].charAt(5) == 's') goto L29;
        A07[6] = "ZMa8hlbdw5";
        if (r3.equals(A00(74, 28, 40)) == false) goto L4;
        r4 = 0;
        goto L5
    L29:
        throw new RuntimeException();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r8.getClass()) goto L9;
        EventMessage r9 = (EventMessage) r8;
        long r4 = this.A01;
        long r3 = r9.A01;
        if (A07[0].charAt(5) == 's') goto L25;
        A07[5] = "aARxli5s";
        if (r4 == r3) goto L15;
    L23:
        return false;
    L15:
        if (this.A02 != r9.A02) goto L23;
        if (N1.A1E(this.A03, r9.A03) == false) goto L23;
        if (N1.A1E(this.A04, r9.A04) == false) goto L23;
        if (Arrays.equals(this.A05, r9.A05) == false) goto L23;
        return true;
    L25:
        throw new RuntimeException();
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L16;
        String[] r3 = A07;
        String r4 = r3[7];
        String r5 = r3[4];
        if (r4.charAt(30) != r5.charAt(30)) goto L7;
        String[] r6 = A07;
        r6[7] = "jcxP5CMtnax37K9i7DR8QD7rWf4ctBit";
        r6[4] = "MILL79REnQnNPq3Yw4mhMHVt7D8058iQ";
        int r7 = 17 * 31;
        int r8 = 0;
        if (this.A03 == null) goto L17;
        int result = this.A03.hashCode();
    L11:
        int result2 = (r7 + result) * 31;
        if (this.A04 == null) goto L14;
        r8 = this.A04.hashCode();
    L14:
        int r9 = (result2 + r8) * 31;
        int result3 = (int) (this.A01 ^ (this.A01 >>> 32));
        int result4 = (((r9 + result3) * 31) + ((int) (this.A02 ^ (this.A02 >>> 32)))) * 31;
        int result5 = Arrays.hashCode(this.A05);
        this.A00 = result4 + result5;
        goto L16
    L17:
        result = 0;
        goto L11
    L7:
        throw new RuntimeException();
    L16:
        return this.A00;
    }

    public final String toString() {
        return A00(26, 13, 70) + this.A03 + A00(13, 5, 38) + this.A02 + A00(0, 13, 21) + this.A01 + A00(18, 8, 4) + this.A04;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A03);
        r3.writeString(this.A04);
        r3.writeLong(this.A01);
        r3.writeLong(this.A02);
        r3.writeByteArray(this.A05);
    }
}
