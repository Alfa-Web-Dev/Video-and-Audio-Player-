package com.google.common.math;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.vungle.ads.internal.protos.Sdk;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class LongMath {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[] f37694a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long[] f37695b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long[] f37696c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final long[] f37697d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[] f37698e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int[] f37699f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long[][] f37700g = null;

    /* JADX INFO: renamed from: com.google.common.math.LongMath$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f37701a = null;

        static {
            int[] r3 = new int[RoundingMode.values().length];
            f37701a = r3;
            r3[RoundingMode.UNNECESSARY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L20:
            f37701a[RoundingMode.DOWN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L24:
            f37701a[RoundingMode.FLOOR.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L34:
            f37701a[RoundingMode.UP.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L22:
            f37701a[RoundingMode.CEILING.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L26:
            f37701a[RoundingMode.HALF_DOWN.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L28:
            f37701a[RoundingMode.HALF_UP.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L30:
            f37701a[RoundingMode.HALF_EVEN.ordinal()] = 8;     // Catch: NoSuchFieldError -> L19
            return;
        }
    }

    private static abstract enum MillerRabinTester extends Enum<MillerRabinTester> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final MillerRabinTester f37702a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final MillerRabinTester f37703b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ MillerRabinTester[] f37704c = null;

        static {
            final String r3 = "SMALL";
            final int r4 = 0;
            f37702a = new AnonymousClass1(r3, r4);
            final String r5 = "LARGE";
            final int r6 = 1;
            f37703b = new AnonymousClass2(r5, r6);
            f37704c = d();
        }

        private MillerRabinTester(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ MillerRabinTester[] d() {
            return new MillerRabinTester[]{f37702a, f37703b};
        }

        public static MillerRabinTester valueOf(String r3) {
            return (MillerRabinTester) Enum.valueOf(MillerRabinTester.class, r3);
        }

        public static MillerRabinTester[] values() {
            return (MillerRabinTester[]) f37704c.clone();
        }

        /* synthetic */ MillerRabinTester(String r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }
    }

    static {
        f37694a = new byte[]{19, 18, 18, 18, 18, 17, 17, 17, 16, 16, 16, 15, 15, 15, 15, 14, 14, 14, 13, 13, 13, 12, 12, 12, 12, 11, 11, 11, 10, 10, 10, 9, 9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0};
        f37695b = new long[]{1, 10, 100, 1000, 10000, SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US, 1000000, 10000000, 100000000, 1000000000, 10000000000L, 100000000000L, 1000000000000L, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L};
        f37696c = new long[]{3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, 3162277660L, 31622776601L, 316227766016L, 3162277660168L, 31622776601683L, 316227766016837L, 3162277660168379L, 31622776601683793L, 316227766016837933L, 3162277660168379331L};
        f37697d = new long[]{1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600, 6227020800L, 87178291200L, 1307674368000L, 20922789888000L, 355687428096000L, 6402373705728000L, 121645100408832000L, 2432902008176640000L};
        f37698e = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 3810779, 121977, 16175, 4337, 1733, 887, 534, 361, 265, 206, 169, 143, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 111, 101, 94, 88, 83, 79, 76, 74, 72, 70, 69, 68, 67, 67, 66, 66, 66, 66};
        f37699f = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 2642246, 86251, 11724, 3218, 1313, 684, 419, MBSupportMuteAdType.INTERSTITIAL_VIDEO, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 169, 139, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 105, 95, 87, 81, 76, 73, 70, 68, 66, 64, 63, 62, 62, 61, 61, 61};
        f37700g = new long[][]{new long[]{291830, 126401071349994536L}, new long[]{885594168, 725270293939359937L, 3569819667048198375L}, new long[]{273919523040L, 15, 7363882082L, 992620450144556L}, new long[]{47636622961200L, 2, 2570940, 211991001, 3749873356L}, new long[]{7999252175582850L, 2, 4130806001517L, 149795463772692060L, 186635894390467037L, 3967304179347715805L}, new long[]{585226005592931976L, 2, 123635709730000L, 9233062284813009L, 43835965440333360L, 761179012939631437L, 1263739024124850375L}, new long[]{Long.MAX_VALUE, 2, 325, 9375, 28178, 450775, 9780504, 1795265022}};
    }

    public static long a(long r10, long r12) {
        long r3 = r10 + r12;
        boolean r4 = false;
        if ((r10 ^ r12) >= 0) goto L5;
        boolean r5 = true;
    L7:
        if ((r10 ^ r3) < 0) goto L9;
        r4 = true;
    L9:
        MathPreconditions.c(r5 | r4, "checkedAdd", r10, r12);
        return r3;
    L5:
        r5 = false;
        goto L7
    }

    public static long b(long r9, long r11, RoundingMode r13) {
        Preconditions.t(r13);
        long r3 = r9 / r11;
        long r4 = r9 - (r11 * r3);
        if (r4 != 0) goto L5;
        return r3;
    L5:
        boolean r10 = true;
        int r12 = ((int) ((r9 ^ r11) >> 63)) | 1;
        switch(AnonymousClass1.f37701a[r13.ordinal()]) {
            case 1: goto L28;
            case 2: goto L32;
            case 3: goto L25;
            case 4: goto L27;
            case 5: goto L22;
            case 6: goto L9;
            case 7: goto L9;
            case 8: goto L9;
            default: goto L8;
        };
    L9:
        long r5 = Math.abs(r4);
        long r6 = r5 - (Math.abs(r11) - r5);
        if (r6 == 0) goto L12;
        if (r6 > 0) goto L27;
        return r3;
    L12:
        if (r13 == RoundingMode.HALF_UP) goto L27;
        if (r13 == RoundingMode.HALF_EVEN) goto L16;
    L18:
        return r3;
    L16:
        if ((1 & r3) == 0) goto L18;
    L22:
        if (r12 > 0) goto L27;
        return r3;
    L25:
        if (r12 < 0) goto L27;
        return r3;
    L28:
        if (r4 == 0) goto L31;
        r10 = false;
    L31:
        MathPreconditions.h(r10);
    L32:
        return r3;
    L8:
        throw new AssertionError();
    L27:
        return r3 + ((long) r12);
    }

    public static long c(long r4, long r6) {
        MathPreconditions.f("a", r4);
        MathPreconditions.f(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, r6);
        if (r4 != 0) goto L6;
        return r6;
    L6:
        if (r6 != 0) goto L8;
        return r4;
    L8:
        int r3 = Long.numberOfTrailingZeros(r4);
        long r5 = r4 >> r3;
        int r7 = Long.numberOfTrailingZeros(r6);
        long r8 = r6 >> r7;
    L10:
        if (r5 == r8) goto L13;
        long r9 = r5 - r8;
        long r10 = (r9 >> 63) & r9;
        long r11 = (r9 - r10) - r10;
        r8 = r8 + r10;
        r5 = r11 >> Long.numberOfTrailingZeros(r11);
        goto L10
    L13:
        return r5 << Math.min(r3, r7);
    }

    public static long d(long r5, long r7) {
        long r3 = r5 + r7;
        boolean r8 = false;
        if ((r7 ^ r5) >= 0) goto L5;
        boolean r9 = true;
    L7:
        if ((r5 ^ r3) < 0) goto L10;
        r8 = true;
    L10:
        if ((r9 | r8) == false) goto L13;
        return r3;
    L13:
        return ((r3 >>> 63) ^ 1) + Long.MAX_VALUE;
    L5:
        r9 = false;
        goto L7
    }

    public static long e(long r9, long r11) {
        int r3 = ((Long.numberOfLeadingZeros(r9) + Long.numberOfLeadingZeros(~r9)) + Long.numberOfLeadingZeros(r11)) + Long.numberOfLeadingZeros(~r11);
        if (r3 > 65) goto L5;
        long r4 = ((r9 ^ r11) >>> 63) + Long.MAX_VALUE;
        boolean r5 = false;
        if (r3 >= 64) goto L9;
        boolean r6 = true;
    L11:
        if (r9 >= 0) goto L13;
        boolean r7 = true;
    L15:
        if (r11 != Long.MIN_VALUE) goto L18;
        r5 = true;
    L18:
        if ((r6 | (r5 & r7)) == true) goto L25;
        long r8 = r9 * r11;
        if (r9 != 0) goto L23;
    L26:
        return r8;
    L23:
        if ((r8 / r9) == r11) goto L26;
    L25:
        return r4;
    L13:
        r7 = false;
        goto L15
    L9:
        r6 = false;
        goto L11
    L5:
        return r9 * r11;
    }

    public static long f(long r5, long r7) {
        long r3 = r5 - r7;
        boolean r8 = false;
        if ((r7 ^ r5) < 0) goto L5;
        boolean r9 = true;
    L7:
        if ((r5 ^ r3) < 0) goto L10;
        r8 = true;
    L10:
        if ((r9 | r8) == false) goto L13;
        return r3;
    L13:
        return ((r3 >>> 63) ^ 1) + Long.MAX_VALUE;
    L5:
        r9 = false;
        goto L7
    }
}
