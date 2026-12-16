package com.facebook.ads.androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1413Zx;
import com.facebook.ads.redexgen.X.N1;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static byte[] A05;
    public static String[] A06;
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = null;
    public final String A00;
    public final boolean A01;
    public final boolean A02;
    public final String[] A03;
    public final Id3Frame[] A04;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 32);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A05 = new byte[]{-64, -47, -52, -64};
    }

    static {
        A06 = new String[]{"l9so0EywYsAgJ7U6iEoN5cTm", "PoksZW504McDYS3dWP7J0Zaam7hrGGOe", "DVn0EfVMvxQVsUeXZ2APYEzzgDwMGiXR", "FVPWhp1Vr8L", "DJrQVL49kHYJd56nldqc9hqeztu2fbob", "BaxFqp7q7dwfva2zeTfjYByc26c", "MhBKOojE4hs1hmJH8d9CJjmIfE4PM0aK", "pRpLuOxJ3OttfcqchwNBTNaRCFG"};
        A01();
        CREATOR = new C1413Zx();
    }

    public ChapterTocFrame(Parcel r5) {
        super(A00(0, 4, 93));
        this.A00 = (String) N1.A0f(r5.readString());
        boolean r3 = false;
        if (r5.readByte() == 0) goto L11;
        boolean r4 = true;
    L5:
        this.A02 = r4;
        if (r5.readByte() == 0) goto L8;
        r3 = true;
    L8:
        this.A01 = r3;
        this.A03 = (String[]) N1.A0f(r5.createStringArray());
        int r6 = r5.readInt();
        this.A04 = new Id3Frame[r6];
        int r7 = 0;
    L9:
        if (r7 >= r6) goto L12;
        this.A04[r7] = (Id3Frame) r5.readParcelable(Id3Frame.class.getClassLoader());
        r7 = r7 + 1;
        goto L9
    L12:
        return;
    L11:
        r4 = false;
        goto L5
    }

    public ChapterTocFrame(String r4, boolean r5, boolean r6, String[] r7, Id3Frame[] r8) {
        super(A00(0, 4, 93));
        this.A00 = r4;
        this.A02 = r5;
        this.A01 = r6;
        this.A03 = r7;
        this.A04 = r8;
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
        ChapterTocFrame r7 = (ChapterTocFrame) r6;
        if (this.A02 != r7.A02) goto L23;
        boolean r3 = this.A01;
        if (A06[2].charAt(2) == 'V') goto L25;
        A06[1] = "kPVGDtBHWB0BOlp10FwVt1U0kFkiEzWl";
        if (r3 != r7.A01) goto L23;
        if (N1.A1E(this.A00, r7.A00) == false) goto L23;
        if (Arrays.equals(this.A03, r7.A03) == false) goto L23;
        if (Arrays.equals(this.A04, r7.A04) == false) goto L23;
        return true;
    L25:
        throw new RuntimeException();
    L23:
        return false;
    }

    public final int hashCode() {
        int r3 = ((((17 * 31) + (this.A02 ? 1 : 0)) * 31) + (this.A01 ? 1 : 0)) * 31;
        if (this.A00 == null) goto L7;
        int r4 = this.A00.hashCode();
    L6:
        return r3 + r4;
    L7:
        r4 = 0;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        r6.writeString(this.A00);
        r6.writeByte(this.A02 ? 1 : 0);
        r6.writeByte(this.A01 ? 1 : 0);
        r6.writeStringArray(this.A03);
        r6.writeInt(this.A04.length);
        Id3Frame[] r4 = this.A04;
        int r3 = r4.length;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r6.writeParcelable(r4[r5], 0);
        r5 = r5 + 1;
        goto L3
    }
}
