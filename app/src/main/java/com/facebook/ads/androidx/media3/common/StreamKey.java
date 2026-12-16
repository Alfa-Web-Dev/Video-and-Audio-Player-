package com.facebook.ads.androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.LU;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static byte[] A04;
    public static final Parcelable.Creator<StreamKey> CREATOR = null;
    public final int A00;
    public final int A01;
    public final int A02;

    @Deprecated
    public final int A03;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 78);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A04 = new byte[]{-117};
    }

    static {
        A02();
        CREATOR = new LU();
    }

    public StreamKey(int r3, int r4, int r5) {
        this.A01 = r3;
        this.A00 = r4;
        this.A02 = r5;
        this.A03 = r5;
    }

    public StreamKey(Parcel r3) {
        this.A01 = r3.readInt();
        this.A00 = r3.readInt();
        this.A02 = r3.readInt();
        this.A03 = this.A02;
    }

    private final int A00(StreamKey r3) {
        int r4 = this.A01 - r3.A01;
        if (r4 != 0) goto L8;
        int r5 = this.A00;
        int result = r3.A00;
        int r6 = r5 - result;
        if (r6 != 0) goto L9;
        int r7 = this.A02;
        int result2 = r3.A02;
        return r7 - result2;
    L9:
        return r6;
    L8:
        return r4;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(StreamKey r3) {
        return A00(r3);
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
        StreamKey r6 = (StreamKey) r5;
        if (this.A01 == r6.A01) goto L13;
    L17:
        return false;
    L13:
        if (this.A00 != r6.A00) goto L17;
        if (this.A02 != r6.A02) goto L17;
        return true;
    }

    public final int hashCode() {
        int result = this.A01;
        int r3 = result * 31;
        int result2 = this.A00;
        return ((r3 + result2) * 31) + this.A02;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder().append(this.A01);
        String r4 = A01(0, 1, 15);
        return r3.append(r4).append(this.A00).append(r4).append(this.A02).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.A01);
        r3.writeInt(this.A00);
        r3.writeInt(this.A02);
    }
}
