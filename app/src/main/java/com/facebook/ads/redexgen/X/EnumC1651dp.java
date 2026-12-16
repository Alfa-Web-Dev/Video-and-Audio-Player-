package com.facebook.ads.redexgen.X;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import org.chromium.net.NetError;
import org.jaudiotagger.audio.mp3.MPEGFrameHeader;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1651dp extends Enum<EnumC1651dp> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC1651dp[] A02 = null;
    public static final EnumC1651dp A03 = null;
    public static final EnumC1651dp A04 = null;
    public static final EnumC1651dp A05 = null;
    public static final EnumC1651dp A06 = null;
    public static final EnumC1651dp A07 = null;
    public static final EnumC1651dp A08 = null;
    public static final EnumC1651dp A09 = null;
    public static final EnumC1651dp A0A = null;
    public static final EnumC1651dp A0B = null;
    public static final EnumC1651dp A0C = null;
    public String A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_HOST_RESOLVER_QUEUE_TOO_LARGE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{44, -4, -17, 1, -21, -4, -18, -17, -18, 9, 0, -13, -18, -17, -7, 9, -21, -19, -2, -13, 0, -13, -2, 3, 9, -18, -17, -3, -2, -4, -7, 3, -17, -18, 25, 12, 30, 8, 25, 11, 12, 11, 38, 29, 16, 11, 12, 22, 38, 8, 11, 38, 10, 19, 16, 10, 18, 10, -3, 15, -7, 10, -4, -3, -4, 23, 14, 1, -4, -3, 7, 23, -5, 4, 7, 11, -3, -4, 44, 31, 49, 27, 44, 30, 31, 30, 57, 48, 35, 30, 31, 41, 57, 29, 41, 39, 42, 38, 31, 46, 31, 39, 26, 44, 22, 39, 25, 26, 25, 52, 43, 30, 25, 26, 36, 52, 24, 36, 34, 37, 33, 26, 41, 26, 52, 44, 30, 41, 29, 36, 42, 41, 52, 39, 26, 44, 22, 39, 25, 28, 15, 33, 11, 28, 14, 15, 14, 41, 32, 19, 14, 15, 25, 41, 15, 24, 14, 41, 11, 13, 30, 19, 32, 19, 30, 35, 4, -9, 9, -13, 4, -10, -9, -10, 17, 8, -5, -10, -9, 1, 17, -9, 4, 4, 1, 4, 60, 47, 65, 43, 60, 46, 47, 46, 73, 64, 51, 46, 47, 57, 73, 51, 55, 58, 60, 47, 61, 61, 51, 57, 56, 45, 32, 50, 28, 45, 31, 58, 46, 32, 45, 49, 32, 45, 58, 33, 28, 36, 39, 32, 31, 33, 20, 38, 16, 33, 19, 46, 34, 20, 33, 37, 20, 33, 46, 34, 36, 18, 18, 20, 34, 34, -30, -18, -20, -83, -27, -32, -30, -28, -31, -18, -18, -22, -83, -32, -29, -14, -83, -15, -28, -10, -32, -15, -29, -28, -29, -34, -11, -24, -29, -28, -18, -83, -32, -30, -13, -24, -11, -24, -13, -8, -34, -29, -28, -14, -13, -15, -18, -8, -28, -29, 24, 36, 34, -29, 27, 22, 24, 26, 23, 36, 36, 32, -29, 22, 25, 40, -29, 39, 26, 44, 22, 39, 25, 26, 25, 20, 43, 30, 25, 26, 36, -29, 22, 25, 20, 24, 33, 30, 24, 32, 50, 62, 60, -3, 53, 48, 50, 52, 49, 62, 62, 58, -3, 48, 51, 66, -3, 65, 52, 70, 48, 65, 51, 52, 51, 46, 69, 56, 51, 52, 62, -3, 48, 51, 46, 56, 60, 63, 65, 52, 66, 66, 56, 62, 61, 22, 34, 32, -31, 25, 20, 22, 24, 21, 34, 34, 30, -31, 20, 23, 38, -31, 37, 24, 42, 20, 37, 23, 24, 23, 18, 41, 28, 23, 24, 34, -31, 22, 31, 34, 38, 24, 23, 12, 24, 22, -41, 15, 10, 12, 14, 11, 24, 24, 20, -41, 10, 13, 28, -41, 27, 14, 32, 10, 27, 13, 14, 13, 8, 31, 18, 13, 14, 24, -41, 12, 24, 22, 25, 21, 14, 29, 14, 13, 23, 35, 33, -30, 26, 21, 23, 25, 22, 35, 35, 31, -30, 21, 24, 39, -30, 38, 25, 43, 21, 38, 24, 25, 24, 19, 42, 29, 24, 25, 35, -30, 23, 35, 33, 36, 32, 25, 40, 25, 24, -30, 43, 29, 40, 28, 35, 41, 40, -30, 38, 25, 43, 21, 38, 24, -9, 3, 1, -62, -6, -11, -9, -7, -10, 3, 3, -1, -62, -11, -8, 7, -62, 6, -7, 11, -11, 6, -8, -7, -8, -13, 10, -3, -8, -7, 3, -62, -7, 2, -8, -13, -11, -9, 8, -3, 10, -3, 8, 13, -25, -13, -15, -78, -22, -27, -25, -23, -26, -13, -13, -17, -78, -27, -24, -9, -78, -10, -23, -5, -27, -10, -24, -23, -24, -29, -6, -19, -24, -23, -13, -78, -23, -10, -10, -13, -10, -28, -16, -18, -81, -25, -30, -28, -26, -29, -16, -16, -20, -81, -30, -27, -12, -81, -13, -26, -8, -30, -13, -27, -26, -27, -32, -9, -22, -27, -26, -16, -81, -12, -26, -13, -9, -26, -13, -32, -13, -26, -8, -30, -13, -27, -32, -25, -30, -22, -19, -26, -27, 83, 95, 93, 30, 86, 81, 83, 85, 82, 95, 95, 91, 30, 81, 84, 99, 30, 98, 85, 103, 81, 98, 84, 85, 84, 79, 102, 89, 84, 85, 95, 30, 99, 85, 98, 102, 85, 98, 79, 98, 85, 103, 81, 98, 84, 79, 99, 101, 83, 83, 85, 99, 99};
    }

    static {
        A01();
        String r3 = A00(TypedValues.CycleType.TYPE_WAVE_PHASE, 41, 50);
        A06 = new EnumC1651dp(A00(78, 23, 99), 0, r3);
        String r4 = A00(466, 56, 61);
        A07 = new EnumC1651dp(A00(101, 38, 94), 1, r4);
        String r5 = A00(522, 44, 29);
        A08 = new EnumC1651dp(A00(139, 27, 83), 2, r5);
        String r6 = A00(566, 37, 13);
        A09 = new EnumC1651dp(A00(WebmConstants.MkvEbmlElement.BLOCK_MORE, 20, 59), 3, r6);
        String r7 = A00(302, 40, 62);
        A04 = new EnumC1651dp(A00(34, 23, 80), 4, r7);
        String r8 = A00(342, 45, 88);
        A0A = new EnumC1651dp(A00(WebmConstants.MkvEbmlElement.PIXEL_HEIGHT, 25, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE), 5, r8);
        String r9 = A00(387, 38, 60);
        A05 = new EnumC1651dp(A00(57, 21, 65), 6, r9);
        String r10 = A00(655, 53, Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        A0C = new EnumC1651dp(A00(WebmConstants.MkvEbmlElement.TIMESTAMP, 21, 88), 7, r10);
        String r11 = A00(TypedValues.MotionType.TYPE_EASING, 52, 10);
        A0B = new EnumC1651dp(A00(211, 20, 100), 8, r11);
        String r12 = A00(MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, 50, 8);
        A03 = new EnumC1651dp(A00(1, 33, 51), 9, r12);
        A02 = A02();
    }

    public EnumC1651dp(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC1651dp[] A02() {
        return new EnumC1651dp[]{A06, A07, A08, A09, A04, A0A, A05, A0C, A0B, A03};
    }

    public final String A03() {
        return this.A00;
    }

    public final String A04(String r5) {
        return this.A00 + A00(0, 1, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) + r5;
    }

    public static EnumC1651dp valueOf(String r3) {
        return (EnumC1651dp) Enum.valueOf(EnumC1651dp.class, r3);
    }

    public static EnumC1651dp[] values() {
        return (EnumC1651dp[]) A02.clone();
    }
}
