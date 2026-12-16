package com.facebook.ads.androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.AnonymousClass36;
import com.facebook.ads.redexgen.X.C1278Uk;
import com.facebook.ads.redexgen.X.L2;
import com.facebook.ads.redexgen.X.N1;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Metadata implements Parcelable {
    public static byte[] A02;
    public static String[] A03;
    public static final Parcelable.Creator<Metadata> CREATOR = null;
    public final long A00;
    public final Entry[] A01;

    public interface Entry extends Parcelable {
        byte[] AAE();

        C1278Uk AAF();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 66);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{-103, -115, -35, -33, -46, -32, -46, -37, -31, -50, -31, -42, -36, -37, -63, -42, -38, -46, -62, -32, -86, -23, -14, -8, -10, -19, -23, -9, -63};
    }

    static {
        A03 = new String[]{"txW6bhTTUfWnO88BrZFmK", "DA90VrcSzbNuD", "Bw2xU5fE9Wv8MWbQGZOhZSlbHvYEC7ws", "", "wv7x1oMBiVi2Soy7GaiCpHORAusJqgIn", "1azfimeoVN20c5i3OLuMVyg121kQUg8Y", "uYbMHz7ZeqFjmWLHf9CZh", "lGq7yaEiVvWauNdwQA2AZmkOvLqpCu8E"};
        A01();
        CREATOR = new L2();
    }

    public Metadata(long r3, Entry... r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    public Metadata(Parcel r4) {
        this.A01 = new Entry[r4.readInt()];
        int r3 = 0;
    L3:
        int i3 = this.A01.length;
        if (r3 >= i3) goto L6;
        this.A01[r3] = (Entry) r4.readParcelable(Entry.class.getClassLoader());
        r3 = r3 + 1;
        goto L3
    L6:
        this.A00 = r4.readLong();
    }

    public Metadata(List<? extends Entry> entries) {
        this((Entry[]) entries.toArray(new Entry[0]));
    }

    public Metadata(Entry... r3) {
        this(-9223372036854775807L, r3);
    }

    public final int A02() {
        return this.A01.length;
    }

    public final Entry A03(int r3) {
        return this.A01[r3];
    }

    public final Metadata A04(Metadata r3) {
        if (r3 != null) goto L5;
        return this;
    L5:
        return A05(r3.A01);
    }

    public final Metadata A05(Entry... r5) {
        if (r5.length != 0) goto L6;
        return this;
    L6:
        return new Metadata(this.A00, (Entry[]) N1.A1K(this.A01, r5));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L13;
        Class<?> r4 = getClass();
        Class<?> r3 = r8.getClass();
        if (A03[5].charAt(25) != '1') goto L10;
        A03[5] = "RTksvh4Gzdljx18GvdZYnA3RX11NfxpK";
        if (r4 != r3) goto L13;
        Metadata r9 = (Metadata) r8;
        if (Arrays.equals(this.A01, r9.A01) == true) goto L17;
    L19:
        return false;
    L17:
        if (this.A00 != r9.A00) goto L19;
        return true;
    L10:
        throw new RuntimeException();
    L13:
        return false;
    }

    public final int hashCode() {
        int result = Arrays.hashCode(this.A01);
        int r3 = result * 31;
        int result2 = AnonymousClass36.A00(this.A00);
        return r3 + result2;
    }

    public final String toString() {
        StringBuilder r4 = new StringBuilder().append(A00(21, 8, 66)).append(Arrays.toString(this.A01));
        if (this.A00 != (-9223372036854775807L)) goto L7;
        String r3 = A00(0, 0, 33);
    L6:
        return r4.append(r3).toString();
    L7:
        r3 = A00(0, 21, 43) + this.A00;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        r6.writeInt(this.A01.length);
        Entry[] r4 = this.A01;
        int r3 = r4.length;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r6.writeParcelable(r4[r5], 0);
        r5 = r5 + 1;
        goto L3
    L5:
        r6.writeLong(this.A00);
    }
}
