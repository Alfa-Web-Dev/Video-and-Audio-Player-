package com.facebook.ads.redexgen.X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class S1 implements TL {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 20);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-72, -86, -88, -70, -73, -86, 114, -75, -79, -90, -66, -89, -90, -88, -80, -115, -128, 123, 124, -122, 70, 120, -115, 122};
    }

    public S1() {
    }

    public /* synthetic */ S1(TI r3) {
        this();
    }

    @Override // com.facebook.ads.redexgen.X.TL
    public final int A80() {
        return MediaCodecList.getCodecCount();
    }

    @Override // com.facebook.ads.redexgen.X.TL
    public final MediaCodecInfo A81(int r3) {
        return MediaCodecList.getCodecInfoAt(r3);
    }

    @Override // com.facebook.ads.redexgen.X.TL
    public final boolean AB9(String r3, String r4, MediaCodecInfo.CodecCapabilities r5) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.TL
    public final boolean ABA(String r4, String r5, MediaCodecInfo.CodecCapabilities r6) {
        if (A00(0, 15, 49).equals(r4) == true) goto L5;
    L8:
        return false;
    L5:
        if (A00(15, 9, 3).equals(r5) == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.TL
    public final boolean AKN() {
        return false;
    }
}
