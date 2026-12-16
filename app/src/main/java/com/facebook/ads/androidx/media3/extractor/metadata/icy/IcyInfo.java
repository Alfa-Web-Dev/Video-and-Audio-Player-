package com.facebook.ads.androidx.media3.extractor.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.AbstractC1062Ln;
import com.facebook.ads.redexgen.X.C1278Uk;
import com.facebook.ads.redexgen.X.C1408Zs;
import com.facebook.ads.redexgen.X.L3;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class IcyInfo implements Metadata.Entry {
    public static byte[] A03;
    public static String[] A04;
    public static final Parcelable.Creator<IcyInfo> CREATOR = null;
    public final String A00;
    public final String A01;
    public final byte[] A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_PROXY_AUTH_UNSUPPORTED);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{-36, -42, -20, -51, -77, 7, -4, 7, -1, -8, -48, -75, -72, 6, -75, -65, -77, 8, 5, -1, -48, -75, -72, 6, -75, -65, -77, 5, -12, 10, -32, -8, 7, -12, -9, -12, 7, -12, -63, -1, -8, 1, -6, 7, -5, -48, -75, -72, 6, -75};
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
        A04 = new String[]{"6a6rSOmOXyw4ywy1xBDXRK2P6sXHm2or", "G4NXaIpULYR1HjwIkzABY7subC82hnqV", "fXs5LAfEXlHLDy9dV1MDI", "SoAX0IHY7gWy9DrDyNZjN1hSf2KBtLWp", "QbBPQQYNDAtr2zpIWOHQFwlzIiZv", "2QBKKCt8l7EOsD3Pqlj0kWoOKBfJBlck", "5RwrAJLesOmOZZ9w96TNwnKt86fh334k", "AQO2jHwYMNWswfEV1za0C1FbQzbCwKf7"};
        A01();
        CREATOR = new C1408Zs();
    }

    public IcyInfo(Parcel r3) {
        this.A02 = (byte[]) AbstractC1062Ln.A01(r3.createByteArray());
        this.A00 = r3.readString();
        this.A01 = r3.readString();
    }

    public IcyInfo(byte[] r3, String r4, String r5) {
        this.A02 = r3;
        this.A00 = r4;
        this.A01 = r5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L5;
        return true;
    L5:
        if (r5 != null) goto L7;
    L8:
        String[] r3 = A04;
        String r4 = r3[6];
        String r6 = r3[5];
        if (r4.charAt(31) != r6.charAt(31)) goto L11;
        A04[2] = "HIgg2ExP";
        return false;
    L11:
        throw new RuntimeException();
    L7:
        if (getClass() != r5.getClass()) goto L8;
        return Arrays.equals(this.A02, ((IcyInfo) r5).A02);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.A02);
    }

    public final String toString() {
        return String.format(A00(0, 50, 32), new Object[]{this.A00, this.A01, Integer.valueOf(this.A02.length)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeByteArray(this.A02);
        r3.writeString(this.A00);
        r3.writeString(this.A01);
    }
}
