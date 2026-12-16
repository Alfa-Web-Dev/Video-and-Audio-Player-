package com.facebook.ads.androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.AbstractC1062Ln;
import com.facebook.ads.redexgen.X.C1421a5;
import com.facebook.ads.redexgen.X.N1;
import com.facebook.ads.redexgen.X.XC;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class TextInformationFrame extends Id3Frame {
    public static byte[] A03;
    public static String[] A04;
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = null;
    public final String A00;

    @Deprecated
    public final String A01;

    @MetaExoPlayerCustomization
    public final List<String> A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 96);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{-96, -122, -54, -53, -39, -55, -40, -49, -42, -38, -49, -43, -44, -93, -42, -68, 18, -3, 8, 17, 1, 15, -39};
    }

    static {
        A04 = new String[]{"wNScEC4qAJaZzFb8", "UQxIBz39VFAJ6j3lhkmRZRSBZ07hSJ", "Pk8", "lhg9rTwGXxW51MCuXh5BBtSY", "x5ISPJ", "1YVIvhhIBbjfD0acDSCEOl7eVe4dgicW", "yHu1MJV6LoHV8GiNNlmjmOGMwkFzDIDO", "XXWcFsLZCiPyQQ72jwCsYw2IkeayHk9O"};
        A01();
        CREATOR = new C1421a5();
    }

    @MetaExoPlayerCustomization
    public TextInformationFrame(Parcel r4) {
        this((String) AbstractC1062Ln.A01(r4.readString()), r4.readString(), XC.A02((String[]) AbstractC1062Ln.A01(r4.createStringArray())));
    }

    public /* synthetic */ TextInformationFrame(Parcel r3, C1421a5 r4) {
        this(r3);
    }

    @MetaExoPlayerCustomization
    public TextInformationFrame(String r3, String r4, List<String> values) {
        super(r3);
        AbstractC1062Ln.A07(!values.isEmpty());
        this.A00 = r4;
        this.A02 = XC.A02((String[]) values.toArray(new String[0]));
        this.A01 = this.A02.get(0);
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
        TextInformationFrame r8 = (TextInformationFrame) r7;
        if (N1.A1E(this.A00, r8.A00) == true) goto L13;
    L18:
        return false;
    L13:
        if (N1.A1E(this.A00, r8.A00) == false) goto L18;
        List<String> r4 = this.A02;
        List<String> r3 = r8.A02;
        if (A04[1].length() != 30) goto L17;
        A04[4] = "OPmEWPU2ORI6BeXayKKXvp";
        if (r4.equals(r3) == false) goto L18;
        return true;
    L17:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = this.A00.hashCode();
        int result2 = ((17 * 31) + result) * 31;
        if (this.A00 == null) goto L7;
        int r3 = this.A00.hashCode();
    L5:
        int result3 = (result2 + r3) * 31;
        int result4 = this.A02.hashCode();
        return result3 + result4;
    L7:
        r3 = 0;
        goto L5
    }

    @Override // com.facebook.ads.androidx.media3.extractor.metadata.id3.Id3Frame
    public final String toString() {
        return this.A00 + A00(0, 14, 6) + this.A00 + A00(14, 9, 60) + this.A02;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A00);
        r3.writeString(this.A00);
        r3.writeStringArray((String[]) this.A02.toArray(new String[0]));
    }
}
