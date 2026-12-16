package com.facebook.ads.redexgen.X;

import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.e4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final enum EnumC1666e4 extends Enum<EnumC1666e4> {
    public static byte[] A01;
    public static final /* synthetic */ InterfaceC05640p A02 = null;
    public static final /* synthetic */ EnumC1666e4[] A03 = null;
    public static final EnumC1666e4 A04 = null;
    public static final EnumC1666e4 A05 = null;
    public static final EnumC1666e4 A06 = null;
    public static final EnumC1666e4 A07 = null;
    public static final EnumC1666e4 A08 = null;
    public static final EnumC1666e4 A09 = null;
    public static final EnumC1666e4 A0A = null;
    public static final EnumC1666e4 A0B = null;
    public final int A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 79);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{9, 30, 1, 18, 5, 20, 15, 31, 4, 9, 18, 2, 3, 18, 9, 8, 30, 25, 31, 2, 20, 8, 31, 0, 19, 4, 21, 14, 30, 5, 8, 19, 31, 7, 5, 28, 38, 53, 44, 44, 51, 35, 50, 37, 37, 46, 63, 54, 41, 36, 37, 47, 63, 54, 41, 37, 55, 63, 47, 46, 63, 36, 37, 51, 52, 50, 47, 57, 89, 94, 68, 85, 66, 67, 68, 89, 68, 89, 81, 92, 79, 70, 89, 84, 85, 95, 79, 70, 89, 85, 71, 79, 84, 85, 67, 68, 66, 95, 73, 23, 28, 14, 6, 15, 16, 29, 28, 22, 6, 16, 23, 13, 28, 11, 10, 13, 16, 13, 16, 24, 21, 6, 23, 30, 13, 6, 27, 12, 13, 13, 22, 23, 80, 91, 73, 65, 72, 87, 90, 91, 81, 65, 87, 80, 74, 91, 76, 77, 74, 87, 74, 87, 95, 82, 65, 74, 81, 81, 82, 92, 95, 76, 65, 93, 82, 81, 77, 91, 65, 93, 82, 87, 93, 85, 91, 90, 86, 65, 83, 69, 86, 64, 65, 64, 91, 82, 77, 64, 65, 75, 91, 80, 75, 75, 72, 70, 69, 86, 91, 71, 72, 75, 87, 65, 91, 71, 72, 77, 71, 79, 65, 64, 40, 48, 50, 43, 36, 43, 55, 46, 60, 50, 53};
    }

    public static final /* synthetic */ EnumC1666e4[] A02() {
        return new EnumC1666e4[]{A07, A0A, A0B, A08, A09, A06, A05, A04};
    }

    public static EnumC1666e4 valueOf(String r3) {
        return (EnumC1666e4) Enum.valueOf(EnumC1666e4.class, r3);
    }

    public static EnumC1666e4[] values() {
        return (EnumC1666e4[]) A03.clone();
    }

    static {
        A01();
        A07 = new EnumC1666e4(A00(68, 31, 95), 0, 101);
        A0A = new EnumC1666e4(A00(WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 36, 75), 1, 102);
        A0B = new EnumC1666e4(A00(Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, 11, 52), 2, 103);
        A08 = new EnumC1666e4(A00(99, 33, 22), 3, 104);
        A09 = new EnumC1666e4(A00(132, 44, 81), 4, 105);
        A06 = new EnumC1666e4(A00(36, 32, 47), 5, 106);
        A05 = new EnumC1666e4(A00(21, 15, 3), 6, 107);
        A04 = new EnumC1666e4(A00(0, 21, 2), 7, 108);
        A03 = A02();
        A02 = C1p.A01(A03);
    }

    public EnumC1666e4(String r3, int r4, int r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public final int A03() {
        return this.A00;
    }
}
