package com.facebook.ads.androidx.media3.extractor.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.AbstractC1334Wt;
import com.facebook.ads.redexgen.X.C1084Mk;
import com.facebook.ads.redexgen.X.C1278Uk;
import com.facebook.ads.redexgen.X.C1404Zo;
import com.facebook.ads.redexgen.X.L3;
import com.facebook.ads.redexgen.X.N1;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class PictureFrame implements Metadata.Entry {
    public static byte[] A08;
    public static String[] A09;
    public static final Parcelable.Creator<PictureFrame> CREATOR = null;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final String A05;
    public final String A06;
    public final byte[] A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static PictureFrame A00(C1084Mk r10) {
        int r3 = r10.A0C();
        String r4 = r10.A0X(r10.A0C(), AbstractC1334Wt.A01);
        String r5 = r10.A0W(r10.A0C());
        int r6 = r10.A0C();
        int r7 = r10.A0C();
        int r8 = r10.A0C();
        int r9 = r10.A0C();
        int r11 = r10.A0C();
        byte[] r12 = new byte[r11];
        r10.A0k(r12, 0, r11);
        return new PictureFrame(r3, r4, r5, r6, r7, r8, r9, r12);
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A08, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 122);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A08 = new byte[]{123, 119, 51, 50, 36, 52, 37, 62, 39, 35, 62, 56, 57, 106, 100, 93, 87, 64, 65, 70, 81, 14, 20, 89, 93, 89, 81, 96, 77, 68, 81, 9};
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
        A09 = new String[]{"OEWQHdHKgPYFW4UmJZSs1wLaggTlFrxr", "waMbrcM8qoTtEkBApjN5p1a", "6yMPGZH96QR4WCbmqoKxMZQBNyhovrJB", "5yeh7Sv7kPdaa3Oy5ecN09YdxRbxfYFL", "MXpdZkCygbqmt6rHfkYXODdNuOw9k", "fSZnHaU1S5Mmg8xVkfiK", "T3Zede4S3mdTuD0u", "Jpu7xhrvK3O"};
        A02();
        CREATOR = new C1404Zo();
    }

    public PictureFrame(int r3, String r4, String r5, int r6, int r7, int r8, int r9, byte[] r10) {
        this.A03 = r3;
        this.A06 = r4;
        this.A05 = r5;
        this.A04 = r6;
        this.A02 = r7;
        this.A01 = r8;
        this.A00 = r9;
        this.A07 = r10;
    }

    public PictureFrame(Parcel r3) {
        this.A03 = r3.readInt();
        this.A06 = (String) N1.A0f(r3.readString());
        this.A05 = (String) N1.A0f(r3.readString());
        this.A04 = r3.readInt();
        this.A02 = r3.readInt();
        this.A01 = r3.readInt();
        this.A00 = r3.readInt();
        this.A07 = (byte[]) N1.A0f(r3.createByteArray());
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
        PictureFrame r7 = (PictureFrame) r6;
        if (this.A03 == r7.A03) goto L13;
    L22:
        return false;
    L13:
        if (this.A06.equals(r7.A06) == false) goto L22;
        if (this.A05.equals(r7.A05) == false) goto L22;
        if (this.A04 != r7.A04) goto L22;
        int r3 = this.A02;
        String[] r4 = A09;
        String r5 = r4[0];
        String r8 = r4[2];
        if (r5.charAt(6) != r8.charAt(6)) goto L21;
        String[] r9 = A09;
        r9[6] = "GknEvsfrVZFKueRf";
        r9[5] = "CjfRU2mA75Xxzw6IVfJg";
        if (r3 != r7.A02) goto L22;
        if (this.A01 != r7.A01) goto L22;
        if (this.A00 != r7.A00) goto L22;
        if (Arrays.equals(this.A07, r7.A07) == false) goto L22;
        return true;
    L21:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = this.A03;
        int result2 = ((((17 * 31) + result) * 31) + this.A06.hashCode()) * 31;
        int result3 = this.A05.hashCode();
        int result4 = (((result2 + result3) * 31) + this.A04) * 31;
        int result5 = this.A02;
        int result6 = (((result4 + result5) * 31) + this.A01) * 31;
        int result7 = this.A00;
        return ((result6 + result7) * 31) + Arrays.hashCode(this.A07);
    }

    public final String toString() {
        return A01(14, 18, 78) + this.A06 + A01(0, 14, 45) + this.A05;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.A03);
        r3.writeString(this.A06);
        r3.writeString(this.A05);
        r3.writeInt(this.A04);
        r3.writeInt(this.A02);
        r3.writeInt(this.A01);
        r3.writeInt(this.A00);
        r3.writeByteArray(this.A07);
    }
}
