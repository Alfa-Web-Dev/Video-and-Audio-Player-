package com.facebook.ads.androidx.media3.exoplayer.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.common.StreamKey;
import com.facebook.ads.redexgen.X.AbstractC1062Ln;
import com.facebook.ads.redexgen.X.C1263Tt;
import com.facebook.ads.redexgen.X.N1;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class DownloadRequest implements Parcelable {
    public static byte[] A07;
    public static String[] A08;
    public static final Parcelable.Creator<DownloadRequest> CREATOR = null;
    public final Uri A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final List<StreamKey> A04;
    public final byte[] A05;
    public final byte[] A06;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A07, r3, r3 + r4);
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
        A07 = new byte[]{-98, 28, 46, 44, 45, 40, 38, -4, 26, 28, 33, 30, 4, 30, 50, -39, 38, 46, 44, 45, -39, 27, 30, -39, 39, 46, 37, 37, -39, 31, 40, 43, -39, 45, 50, 41, 30, -13, -39};
    }

    static {
        A08 = new String[]{"Vqo9zw759cpxTduOo2Z0Z7InkPBt6OBk", "ny6Dk4DQUMwXbGiFNRI2DTFuzVWbQo8G", "0E2QVT0TlCtLFlH0W0gZvhyngrcGAUzY", "MAfrscJUPBnCT9wpEJdrUgEm3XJbWLH0", "XYw7sleH9bZdsN94gBaxVNgF7r5h8p7c", "2HXtB6dSgMvPuVCIL6BWemhEWtZU8aqk", "HsfwzJU7agHYvQi0HhqF3yOkoUC2Zgl9", "H4F7BsZQyfGN4sQg7EjITAj0pwcMbZv1"};
        A01();
        CREATOR = new C1263Tt();
    }

    public DownloadRequest(Parcel r5) {
        this.A02 = (String) N1.A0f(r5.readString());
        this.A00 = Uri.parse((String) N1.A0f(r5.readString()));
        this.A03 = r5.readString();
        int r3 = r5.readInt();
        ArrayList r4 = new ArrayList(r3);
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r4.add((StreamKey) r5.readParcelable(StreamKey.class.getClassLoader()));
        r6 = r6 + 1;
        goto L3
    L5:
        this.A04 = Collections.unmodifiableList(r4);
        this.A06 = r5.createByteArray();
        this.A01 = r5.readString();
        this.A05 = (byte[]) N1.A0f(r5.createByteArray());
    }

    public DownloadRequest(String r7, Uri r8, String r9, List<StreamKey> r10, byte[] r11, String r12, byte[] r13) {
        int r5 = N1.A0B(r8, r9);
        boolean r3 = true;
        if (r5 != 0) goto L5;
    L7:
        if (r12 != null) goto L19;
    L8:
        AbstractC1062Ln.A09(r3, A00(1, 38, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) + r5);
    L9:
        this.A02 = r7;
        this.A00 = r8;
        this.A03 = r9;
        ArrayList r4 = new ArrayList(r10);
        Collections.sort(r4);
        this.A04 = Collections.unmodifiableList(r4);
        if (r11 == null) goto L18;
        int contentType = r11.length;
        byte[] r6 = Arrays.copyOf(r11, contentType);
    L12:
        this.A06 = r6;
        this.A01 = r12;
        if (r13 == null) goto L17;
        int contentType2 = r13.length;
        byte[] r14 = Arrays.copyOf(r13, contentType2);
    L15:
        this.A05 = r14;
        return;
    L17:
        r14 = N1.A07;
        goto L15
    L18:
        r6 = null;
        goto L12
    L19:
        r3 = false;
        goto L8
    L5:
        if (r5 == 2) goto L7;
        if (r5 != 1) goto L9;
        goto L7
    }

    public /* synthetic */ DownloadRequest(String r3, Uri r4, String r5, List r6, byte[] r7, String r8, byte[] r9, C1263Tt r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    public final DownloadRequest A02(DownloadRequest r9) {
        AbstractC1062Ln.A07(this.A02.equals(r9.A02));
        if (this.A04.isEmpty() == false) goto L5;
    L6:
        List r4 = Collections.emptyList();
    L8:
        return new DownloadRequest(this.A02, r9.A00, r9.A03, r4, r9.A06, r9.A01, r9.A05);
    L5:
        if (r9.A04.isEmpty() == true) goto L6;
        r4 = new ArrayList(this.A04);
        int r3 = 0;
    L10:
        List<StreamKey> mergedKeys = r9.A04;
        if (r3 >= mergedKeys.size()) goto L8;
        List<StreamKey> mergedKeys2 = r9.A04;
        StreamKey r5 = mergedKeys2.get(r3);
        if (r4.contains(r5) == true) goto L15;
        r4.add(r5);
    L15:
        r3 = r3 + 1;
        goto L10
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof DownloadRequest) == true) goto L5;
        return false;
    L5:
        DownloadRequest r5 = (DownloadRequest) r4;
        if (this.A02.equals(r5.A02) == true) goto L8;
        return false;
    L8:
        if (this.A00.equals(r5.A00) == true) goto L10;
        return false;
    L10:
        if (N1.A1E(this.A03, r5.A03) == true) goto L12;
        return false;
    L12:
        if (this.A04.equals(r5.A04) == true) goto L14;
        return false;
    L14:
        if (Arrays.equals(this.A06, r5.A06) == true) goto L16;
        return false;
    L16:
        if (N1.A1E(this.A01, r5.A01) == true) goto L18;
        return false;
    L18:
        if (Arrays.equals(this.A05, r5.A05) == false) goto L27;
        return true;
    L27:
        return false;
    }

    public final int hashCode() {
        int result = this.A02.hashCode() * 31;
        int r3 = result * 31;
        int result2 = this.A00.hashCode();
        int result3 = (r3 + result2) * 31;
        int r4 = 0;
        if (this.A03 == null) goto L12;
        int r5 = this.A03.hashCode();
    L5:
        int result4 = (result3 + r5) * 31;
        int result5 = this.A04.hashCode();
        int result6 = (((result4 + result5) * 31) + Arrays.hashCode(this.A06)) * 31;
        if (this.A01 == null) goto L8;
        r4 = this.A01.hashCode();
    L8:
        int r6 = ((result6 + r4) * 31) + Arrays.hashCode(this.A05);
        String[] r7 = A08;
        String r8 = r7[3];
        String r9 = r7[6];
        int result7 = r8.charAt(2);
        if (result7 != r9.charAt(2)) goto L11;
        String[] r10 = A08;
        r10[4] = "DMTTUuQV7Q21AbNNMz2EOWd49d3N8IDv";
        r10[5] = "yDtNL7e6NrSC1f8BIfHCN2NKzvuU8XLO";
        return r6;
    L11:
        throw new RuntimeException();
    L12:
        r5 = 0;
        goto L5
    }

    public final String toString() {
        return this.A03 + A00(0, 1, 34) + this.A02;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        r4.writeString(this.A02);
        r4.writeString(this.A00.toString());
        r4.writeString(this.A03);
        r4.writeInt(this.A04.size());
        int r3 = 0;
    L3:
        int i3 = this.A04.size();
        if (r3 >= i3) goto L6;
        r4.writeParcelable(this.A04.get(r3), 0);
        r3 = r3 + 1;
        goto L3
    L6:
        r4.writeByteArray(this.A06);
        r4.writeString(this.A01);
        r4.writeByteArray(this.A05);
    }
}
