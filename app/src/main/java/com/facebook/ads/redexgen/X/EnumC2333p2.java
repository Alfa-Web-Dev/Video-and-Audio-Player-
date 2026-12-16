package com.facebook.ads.redexgen.X;

import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.p2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2333p2 extends Enum<EnumC2333p2> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC2333p2[] A02 = null;
    public static final EnumC2333p2 A03 = null;
    public static final EnumC2333p2 A04 = null;
    public static final EnumC2333p2 A05 = null;
    public static final EnumC2333p2 A06 = null;
    public static final EnumC2333p2 A07 = null;
    public static final EnumC2333p2 A08 = null;
    public static final EnumC2333p2 A09 = null;
    public static final EnumC2333p2 A0A = null;
    public static final EnumC2333p2 A0B = null;
    public static final EnumC2333p2 A0C = null;
    public int A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 7);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{85, 93, 64, 68, 73, 79, 81, 83, 68, 89, 70, 89, 68, 89, 85, 67, 79, 66, 85, 86, 92, 85, 83, 68, 89, 95, 94, 38, 36, 47, 36, 51, 40, 34, 62, 36, 51, 51, 46, 51, 102, 107, 127, 100, 105, 98, 111, 120, 117, 108, 101, 127, 100, 110, 117, 107, 122, 99, 24, 27, 37, 40, 60, 39, 42, 33, 44, 59, 54, 47, 38, 60, 39, 45, 54, 59, 44, 47, 37, 44, 42, 61, 32, 38, 39, 59, 58, 42, 52, 54, 33, 60, 35, 60, 33, 44, 42, 38, 48, 39, 35, 60, 54, 48, 67, 66, 82, 65, 76, 88, 67, 78, 69, 72, 95, 82, 75, 66, 88, 67, 73, 82, 76, 93, 68, 63, 60, 32, 33, 49, 34, 47, 59, 32, 45, 38, 43, 60, 49, 40, 33, 59, 32, 42, 49, 60, 43, 40, 34, 43, 45, 58, 39, 33, 32, 91, 90, 74, 71, 64, 91, 91, 92, 91, 82, 74, 65, 84, 70, 94, 70, 102, 125, 100, 100, 119, 105, 107, 124, 97, 126, 97, 124, 97, 109, 123, 119, 122, 109, 110, 100, 109, 107, 124, 97, 103, 102, 72, 83, 74, 74, 89, 69, 73, 72, 82, 67, 94, 82};
    }

    static {
        A01();
        A04 = new EnumC2333p2(A00(27, 13, 102), 0, 0);
        A0C = new EnumC2333p2(A00(197, 12, 1), 1, 1);
        A07 = new EnumC2333p2(A00(85, 19, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE), 2, 2);
        A0A = new EnumC2333p2(A00(155, 16, 18), 3, 3);
        A08 = new EnumC2333p2(A00(104, 23, 10), 4, 4);
        A0B = new EnumC2333p2(A00(WebmConstants.MkvEbmlElement.PREV_SIZE, 26, 47), 5, 5);
        A03 = new EnumC2333p2(A00(0, 27, 23), 6, 6);
        A09 = new EnumC2333p2(A00(127, 28, 105), 7, 7);
        A05 = new EnumC2333p2(A00(40, 20, 45), 8, 8);
        A06 = new EnumC2333p2(A00(60, 25, 110), 9, 9);
        A02 = A02();
    }

    public EnumC2333p2(String r3, int r4, int r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC2333p2[] A02() {
        return new EnumC2333p2[]{A04, A0C, A07, A0A, A08, A0B, A03, A09, A05, A06};
    }

    public static EnumC2333p2 valueOf(String r3) {
        return (EnumC2333p2) Enum.valueOf(EnumC2333p2.class, r3);
    }

    public static EnumC2333p2[] values() {
        return (EnumC2333p2[]) A02.clone();
    }
}
