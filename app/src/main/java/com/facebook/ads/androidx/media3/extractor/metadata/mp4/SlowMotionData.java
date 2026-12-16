package com.facebook.ads.androidx.media3.extractor.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.A5;
import com.facebook.ads.redexgen.X.AbstractC1062Ln;
import com.facebook.ads.redexgen.X.AbstractC1308Vq;
import com.facebook.ads.redexgen.X.C1278Uk;
import com.facebook.ads.redexgen.X.C1426aA;
import com.facebook.ads.redexgen.X.C1427aB;
import com.facebook.ads.redexgen.X.C1428aC;
import com.facebook.ads.redexgen.X.L3;
import com.facebook.ads.redexgen.X.N1;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import org.chromium.net.NetError;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class SlowMotionData implements Metadata.Entry {
    public static byte[] A01;
    public static String[] A02;
    public static final Parcelable.Creator<SlowMotionData> CREATOR = null;
    public final List<Segment> A00;

    public static final class Segment implements Parcelable {
        public static byte[] A03;
        public static final Comparator<Segment> A04 = null;
        public static final Parcelable.Creator<Segment> CREATOR = null;
        public final int A00;
        public final long A01;
        public final long A02;

        public static String A01(int r3, int r4, int r5) {
            byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
            int r7 = 0;
        L4:
            if (r7 >= r6.length) goto L7;
            r6[r7] = (byte) ((r6[r7] ^ r5) ^ 20);
            r7 = r7 + 1;
            goto L4
        L7:
            return new String(r6);
        }

        public static void A02() {
            A03 = new byte[]{11, 61, 63, 53, 61, 54, 44, 98, 120, 43, 44, 57, 42, 44, 12, 49, 53, 61, 21, 43, 101, 125, 60, 116, 120, 61, 54, 60, 12, 49, 53, 61, 21, 43, 101, 125, 60, 116, 120, 43, 40, 61, 61, 60, 28, 49, 46, 49, 43, 55, 42, 101, 125, 60};
        }

        static {
            A02();
            A04 = new C1427aB();
            CREATOR = new C1428aC();
        }

        public Segment(long r3, long r4, int r6) {
            if (r3 >= r4) goto L7;
            boolean r5 = true;
        L5:
            AbstractC1062Ln.A07(r5);
            this.A02 = r3;
            this.A01 = r4;
            this.A00 = r6;
            return;
        L7:
            r5 = false;
            goto L5
        }

        public static /* synthetic */ int A00(Segment r5, Segment r6) {
            return AbstractC1308Vq.A01().A07(r5.A02, r6.A02).A07(r5.A01, r6.A01).A06(r5.A00, r6.A00).A05();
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
            Segment r8 = (Segment) r7;
            if (this.A02 == r8.A02) goto L13;
        L17:
            return false;
        L13:
            if (this.A01 != r8.A01) goto L17;
            if (this.A00 != r8.A00) goto L17;
            return true;
        }

        public final int hashCode() {
            return A5.A00(new Object[]{Long.valueOf(this.A02), Long.valueOf(this.A01), Integer.valueOf(this.A00)});
        }

        public final String toString() {
            return N1.A0n(A01(0, 54, 76), new Object[]{Long.valueOf(this.A02), Long.valueOf(this.A01), Integer.valueOf(this.A00)});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel r3, int r4) {
            r3.writeLong(this.A02);
            r3.writeLong(this.A01);
            r3.writeInt(this.A00);
        }
    }

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A02[4].length() != 8) goto L6;
        A02[5] = "KLycsjpkvsjMD5X8";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] - r6) + NetError.ERR_TUNNEL_CONNECTION_FAILED);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A01 = new byte[]{47, 72, 75, 83, 41, 75, 80, 69, 75, 74, 22, -4, 79, 65, 67, 73, 65, 74, 80, 79, 25};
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
        A02 = new String[]{"4Hx7OvDSSY6Qn1Dlb29M9", "IjalnB", "VfpXP03MgioH1ypmjAoNGAx3WvRNgJFY", "x0bd", "ZPU15yp6", "jkdOWxrankEP9khq", "gTJFwo", "xvbGWmtrtKgtEhgKRff6QL0k8Z6vwV14"};
        A01();
        CREATOR = new C1426aA();
    }

    public SlowMotionData(List<Segment> segments) {
        this.A00 = segments;
        AbstractC1062Ln.A07(!A02(segments));
    }

    public static boolean A02(List<Segment> segments) {
        if (segments.isEmpty() == false) goto L5;
        return false;
    L5:
        long r3 = segments.get(0).A01;
        int r5 = 1;
    L6:
        int i3 = segments.size();
        if (r5 >= i3) goto L17;
        if (segments.get(r5).A02 < r3) goto L11;
        r3 = segments.get(r5).A01;
        r5 = r5 + 1;
        goto L6
    L11:
        if (A02[4].length() != 8) goto L13;
        A02[5] = "ZRcff976jmehsSMZ";
        return true;
    L13:
        throw new RuntimeException();
    L17:
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (getClass() == r3.getClass()) goto L11;
        return false;
    L11:
        return this.A00.equals(((SlowMotionData) r3).A00);
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }

    public final String toString() {
        return A00(0, 21, 109) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeList(this.A00);
    }
}
