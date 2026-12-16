package kotlin.time;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import cz.msebera.android.httpclient.message.TokenParser;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b(\b\u0087@\u0018\u0000 [2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\\B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0018\u0010\u0012\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0013J\u0018\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001cH\u0086\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\r\u0010 \u001a\u00020\u000b¢\u0006\u0004\b \u0010\u000fJ\r\u0010!\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\u000fJ\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010\u000fJ\r\u0010#\u001a\u00020\u000b¢\u0006\u0004\b#\u0010\u000fJ\u0018\u0010$\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J?\u00106\u001a\u000205*\u00060/j\u0002`02\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00062\u0006\u0010'\u001a\u00020,2\u0006\u00104\u001a\u00020\u000bH\u0002¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020,¢\u0006\u0004\b8\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0005R\u0014\u0010>\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0011\u0010@\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b?\u0010\u0005R\u001a\u0010E\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bC\u0010D\u001a\u0004\bA\u0010BR\u001a\u0010H\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bG\u0010D\u001a\u0004\bF\u0010BR\u001a\u0010K\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bJ\u0010D\u001a\u0004\bI\u0010BR\u001a\u0010N\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bM\u0010D\u001a\u0004\bL\u0010BR\u0011\u0010P\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bO\u0010\u0005R\u0011\u0010R\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bQ\u0010\u0005R\u0011\u0010T\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bS\u0010\u0005R\u0011\u0010V\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bU\u0010\u0005R\u0011\u0010X\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bW\u0010\u0005R\u0011\u0010Z\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bY\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006]"}, d2 = {"Lkotlin/time/Duration;", "", "", "rawValue", "p", "(J)J", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "O", "(J)Z", "N", "c0", "T", "(JJ)J", "thisMillis", "otherNanos", CmcdData.STREAMING_FORMAT_HLS, "(JJJ)J", ExifInterface.LATITUDE_SOUTH, "scale", ExifInterface.LONGITUDE_WEST, "(JI)J", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(JD)J", CmcdData.STREAMING_FORMAT_SS, "Q", "R", "P", "L", "o", "(JJ)I", "Lkotlin/time/DurationUnit;", "unit", "X", "(JLkotlin/time/DurationUnit;)D", "Z", "(JLkotlin/time/DurationUnit;)J", "", "b0", "(J)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "whole", "fractional", "fractionalSize", "isoZeroes", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V", "Y", "a", "J", "value", "I", "(J)Lkotlin/time/DurationUnit;", "storageUnit", "v", "absoluteValue", "w", "(J)I", "getHoursComponent$annotations", "()V", "hoursComponent", "F", "getMinutesComponent$annotations", "minutesComponent", "H", "getSecondsComponent$annotations", "secondsComponent", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "getNanosecondsComponent$annotations", "nanosecondsComponent", "x", "inWholeDays", "z", "inWholeHours", "C", "inWholeMinutes", ExifInterface.LONGITUDE_EAST, "inWholeSeconds", "B", "inWholeMilliseconds", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "inWholeMicroseconds", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
@SourceDebugExtension
public final class Duration implements Comparable<Duration> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f90994b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f90995c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f90996d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f90997e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f90998a;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u000f\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lkotlin/time/Duration$Companion;", "", "<init>", "()V", "", "value", "Lkotlin/time/Duration;", "d", "(Ljava/lang/String;)J", "ZERO", "J", "c", "()J", "INFINITE", "a", "NEG_INFINITE", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final long a() {
            return Duration.d();
        }

        public final long b() {
            return Duration.e();
        }

        public final long c() {
            return Duration.f();
        }

        public final long d(String r5) {
            Intrinsics.h(r5, "value");
            return DurationKt.h(r5, true);
        L5:
            e = move-exception;
            throw new IllegalArgumentException("Invalid ISO duration string format: '" + r5 + "'.", e);
        }

        private Companion() {
        }
    }

    static {
        f90994b = new Companion(null);
        f90995c = p(0);
        f90996d = DurationKt.b(4611686018427387903L);
        f90997e = DurationKt.b(-4611686018427387903L);
    }

    private /* synthetic */ Duration(long r3) {
        this.f90998a = r3;
    }

    public static final long A(long r3) {
        return Z(r3, DurationUnit.f91002c);
    }

    public static final long B(long r3) {
        if (N(r3) == false) goto L9;
        if (L(r3) == false) goto L9;
        return J(r3);
    L9:
        return Z(r3, DurationUnit.f91003d);
    }

    public static final long C(long r3) {
        return Z(r3, DurationUnit.f91005f);
    }

    public static final long E(long r3) {
        return Z(r3, DurationUnit.f91004e);
    }

    public static final int F(long r3) {
        if (P(r3) == false) goto L7;
        return 0;
    L7:
        return (int) (C(r3) % ((long) 60));
    }

    public static final int G(long r3) {
        if (P(r3) == false) goto L7;
        return 0;
    L7:
        if (N(r3) == false) goto L11;
        long r4 = DurationKt.f(J(r3) % ((long) 1000));
    L10:
        return (int) r4;
    L11:
        r4 = J(r3) % ((long) 1000000000);
        goto L10
    }

    public static final int H(long r3) {
        if (P(r3) == false) goto L7;
        return 0;
    L7:
        return (int) (E(r3) % ((long) 60));
    }

    private static final DurationUnit I(long r3) {
        if (O(r3) == false) goto L7;
        return DurationUnit.f91001b;
    L7:
        return DurationUnit.f91003d;
    }

    private static final long J(long r3) {
        return r3 >> 1;
    }

    public static int K(long r3) {
        return Long.hashCode(r3);
    }

    public static final boolean L(long r3) {
        return !P(r3);
    }

    private static final boolean N(long r3) {
        if ((((int) r3) & 1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    private static final boolean O(long r3) {
        if ((((int) r3) & 1) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean P(long r3) {
        if (r3 != f90996d) goto L5;
        return true;
    L5:
        if (r3 == f90997e) goto L11;
        return false;
    L11:
        return true;
    }

    public static final boolean Q(long r3) {
        if (r3 >= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean R(long r3) {
        if (r3 <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final long S(long r3, long r4) {
        return T(r3, c0(r4));
    }

    public static final long T(long r7, long r9) {
        if (P(r7) == false) goto L13;
        if (L(r9) == false) goto L7;
    L11:
        return r7;
    L7:
        if ((r9 ^ r7) >= 0) goto L11;
        throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
    L13:
        if (P(r9) == false) goto L16;
        return r9;
    L16:
        if ((((int) r7) & 1) != (((int) r9) & 1)) goto L24;
        long r3 = J(r7) + J(r9);
        if (O(r7) == false) goto L22;
        return DurationKt.e(r3);
    L22:
        return DurationKt.c(r3);
    L24:
        if (N(r7) == false) goto L28;
        return h(r7, J(r7), J(r9));
    L28:
        return h(r7, J(r9), J(r7));
    }

    public static final long V(long r3, double r5) {
        int r4 = MathKt.c(r5);
        if (r4 == r5) goto L5;
        DurationUnit r6 = I(r3);
        return DurationKt.r(X(r3, r6) * r5, r6);
    L5:
        return W(r3, r4);
    }

    public static final long W(long r12, int r14) {
        if (P(r12) == false) goto L11;
        if (r14 == 0) goto L10;
        if (r14 <= 0) goto L8;
        return r12;
    L8:
        return c0(r12);
    L10:
        throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
    L11:
        if (r14 == 0) goto L13;
        long r3 = J(r12);
        long r4 = r14;
        long r5 = r3 * r4;
        if (O(r12) == false) goto L39;
        if ((-2147483647L) > r3) goto L23;
        if (r3 >= 2147483648L) goto L23;
        return DurationKt.d(r5);
    L23:
        if ((r5 / r4) == r3) goto L25;
        long r13 = DurationKt.g(r3);
        long r10 = r13 * r4;
        long r6 = DurationKt.g((r3 - DurationKt.f(r13)) * r4) + r10;
        if ((r10 / r4) != r13) goto L33;
        if ((r6 ^ r10) < 0) goto L33;
        return DurationKt.b(RangesKt.o(r6, new LongRange(-4611686018427387903L, 4611686018427387903L)));
    L33:
        if ((MathKt.b(r3) * MathKt.a(r14)) <= 0) goto L37;
        return f90996d;
    L37:
        return f90997e;
    L25:
        return DurationKt.e(r5);
    L39:
        if ((r5 / r4) != r3) goto L43;
        return DurationKt.b(RangesKt.o(r5, new LongRange(-4611686018427387903L, 4611686018427387903L)));
    L43:
        if ((MathKt.b(r3) * MathKt.a(r14)) <= 0) goto L47;
        return f90996d;
    L47:
        return f90997e;
    L13:
        return f90995c;
    }

    public static final double X(long r3, DurationUnit r4) {
        Intrinsics.h(r4, "unit");
        if (r3 != f90996d) goto L7;
        return Double.POSITIVE_INFINITY;
    L7:
        if (r3 != f90997e) goto L11;
        return Double.NEGATIVE_INFINITY;
    L11:
        return DurationUnitKt__DurationUnitJvmKt.a(J(r3), I(r3), r4);
    }

    public static final String Y(long r10) {
        StringBuilder r3 = new StringBuilder();
        if (Q(r10) == false) goto L5;
        r3.append('-');
    L5:
        r3.append("PT");
        long r4 = v(r10);
        long r5 = z(r4);
        int r6 = F(r4);
        int r7 = H(r4);
        int r8 = G(r4);
        if (P(r10) == false) goto L8;
        long r9 = 9999999999999L;
    L9:
        boolean r11 = false;
        if (r9 == 0) goto L12;
        boolean r12 = true;
    L13:
        if (r7 != 0) goto L17;
        if (r8 != 0) goto L17;
        boolean r13 = false;
    L18:
        if (r6 != 0) goto L21;
        if (r13 == false) goto L22;
        if (r12 == true) goto L21;
    L22:
        if (r12 == false) goto L24;
        r3.append(r9);
        r3.append('H');
    L24:
        if (r11 == false) goto L26;
        r3.append(r6);
        r3.append('M');
    L26:
        if (r13 == true) goto L29;
        if (r12 == true) goto L31;
        if (r11 == false) goto L29;
    L31:
        return r3.toString();
    L29:
        i(r10, r3, r7, r8, 9, ExifInterface.LATITUDE_SOUTH, true);
    L21:
        r11 = true;
    L17:
        r13 = true;
        goto L18
    L12:
        r12 = false;
        goto L13
    L8:
        r9 = r5;
        goto L9
    }

    public static final long Z(long r3, DurationUnit r4) {
        Intrinsics.h(r4, "unit");
        if (r3 != f90996d) goto L7;
        return Long.MAX_VALUE;
    L7:
        if (r3 != f90997e) goto L11;
        return Long.MIN_VALUE;
    L11:
        return DurationUnitKt__DurationUnitJvmKt.b(J(r3), I(r3), r4);
    }

    public static String b0(long r14) {
        if (r14 != 0) goto L7;
        return "0s";
    L7:
        if (r14 != f90996d) goto L11;
        return "Infinity";
    L11:
        if (r14 != f90997e) goto L14;
        return "-Infinity";
    L14:
        boolean r3 = Q(r14);
        StringBuilder r5 = new StringBuilder();
        if (r3 == false) goto L17;
        r5.append('-');
    L17:
        long r4 = v(r14);
        long r6 = x(r4);
        int r8 = w(r4);
        int r9 = F(r4);
        int r7 = H(r4);
        int r10 = G(r4);
        int r11 = 0;
        if (r6 == 0) goto L20;
        boolean r12 = true;
    L21:
        if (r8 == 0) goto L23;
        boolean r13 = true;
    L24:
        if (r9 == 0) goto L26;
        boolean r15 = true;
    L27:
        if (r7 != 0) goto L31;
        if (r10 != 0) goto L31;
        boolean r16 = false;
    L32:
        if (r12 == false) goto L35;
        r5.append(r6);
        r5.append('d');
        r11 = 1;
    L35:
        if (r13 == true) goto L39;
        if (r12 == false) goto L43;
        if (r15 == true) goto L39;
        if (r16 == true) goto L39;
    L43:
        if (r15 == true) goto L47;
        if (r16 == false) goto L51;
        if (r13 == true) goto L47;
        if (r12 == true) goto L47;
    L51:
        if (r16 == false) goto L69;
        int r17 = r11 + 1;
        if (r11 <= 0) goto L55;
        r5.append(TokenParser.SP);
    L55:
        if (r7 != 0) goto L67;
        if (r12 == true) goto L67;
        if (r13 == true) goto L67;
        if (r15 == true) goto L67;
        if (r10 < 1000000) goto L64;
        i(r14, r5, r10 / PlaybackException.CUSTOM_ERROR_CODE_BASE, r10 % PlaybackException.CUSTOM_ERROR_CODE_BASE, 6, "ms", false);
    L68:
        r11 = r17;
        goto L69
    L64:
        if (r10 < 1000) goto L66;
        i(r14, r5, r10 / 1000, r10 % 1000, 3, "us", false);
        goto L68
    L66:
        r5.append(r10);
        r5.append("ns");
    L67:
        i(r14, r5, r7, r10, 9, CmcdData.STREAMING_FORMAT_SS, false);
    L69:
        if (r3 == false) goto L73;
        if (r11 <= 1) goto L73;
        r5.insert(1, '(').append(')');
    L73:
        return r5.toString();
    L47:
        int r18 = r11 + 1;
        if (r11 <= 0) goto L50;
        r5.append(TokenParser.SP);
    L50:
        r5.append(r9);
        r5.append('m');
        r11 = r18;
    L39:
        int r19 = r11 + 1;
        if (r11 <= 0) goto L42;
        r5.append(TokenParser.SP);
    L42:
        r5.append(r8);
        r5.append('h');
        r11 = r19;
    L31:
        r16 = true;
        goto L32
    L26:
        r15 = false;
        goto L27
    L23:
        r13 = false;
        goto L24
    L20:
        r12 = false;
        goto L21
    }

    public static final long c0(long r3) {
        return DurationKt.a(-J(r3), ((int) r3) & 1);
    }

    public static final /* synthetic */ long d() {
        return f90996d;
    }

    public static final /* synthetic */ long e() {
        return f90997e;
    }

    public static final /* synthetic */ long f() {
        return f90995c;
    }

    private static final long h(long r6, long r8, long r10) {
        long r7 = DurationKt.g(r10);
        long r3 = r8 + r7;
        if ((-4611686018426L) > r3) goto L9;
        if (r3 >= 4611686018427L) goto L9;
        long r11 = r10 - DurationKt.f(r7);
        return DurationKt.d(DurationKt.f(r3) + r11);
    L9:
        return DurationKt.b(RangesKt.n(r3, -4611686018427387903L, 4611686018427387903L));
    }

    private static final void i(long r3, StringBuilder r4, int r5, int r6, int r7, String r8, boolean r9) {
        r4.append(r5);
        if (r6 == 0) goto L17;
        r4.append('.');
        String r10 = StringsKt.G0(String.valueOf(r6), r7, '0');
        int r11 = -1;
        int r12 = r10.length() - 1;
        if (r12 < 0) goto L12;
    L6:
        int r13 = r12 - 1;
        if (r10.charAt(r12) != '0') goto L8;
        if (r13 < 0) goto L12;
        r12 = r13;
        goto L6
    L8:
        r11 = r12;
    L12:
        int r14 = r11 + 1;
        if (r9 == true) goto L16;
        if (r14 >= 3) goto L16;
        r4.append(r10, 0, r14);
        Intrinsics.g(r4, "append(...)");
    L16:
        r4.append(r10, 0, ((r11 + 3) / 3) * 3);
        Intrinsics.g(r4, "append(...)");
    L17:
        r4.append(r8);
    }

    public static final /* synthetic */ Duration k(long r3) {
        return new Duration(r3);
    }

    public static int o(long r4, long r6) {
        long r3 = r4 ^ r6;
        if (r3 < 0) goto L13;
        if ((((int) r3) & 1) == 0) goto L13;
        int r5 = (((int) r4) & 1) - (((int) r6) & 1);
        if (Q(r4) == true) goto L10;
        return r5;
    L10:
        return -r5;
    L13:
        return Intrinsics.k(r4, r6);
    }

    public static long p(long r4) {
        if (DurationJvmKt.a() == true) goto L5;
        return r4;
    L5:
        if (O(r4) == false) goto L13;
        long r3 = J(r4);
        if ((-4611686018426999999L) > r3) goto L12;
        if (r3 >= 4611686018427000000L) goto L12;
        return r4;
    L12:
        throw new AssertionError(J(r4) + " ns is out of nanoseconds range");
    L13:
        long r5 = J(r4);
        if ((-4611686018427387903L) > r5) goto L26;
        if (r5 >= 4611686018427387904L) goto L26;
        long r6 = J(r4);
        if ((-4611686018426L) <= r6) goto L20;
        return r4;
    L20:
        if (r6 < 4611686018427L) goto L23;
        return r4;
    L23:
        throw new AssertionError(J(r4) + " ms is denormalized");
    L26:
        throw new AssertionError(J(r4) + " ms is out of milliseconds range");
    }

    public static final long s(long r6, int r8) {
        if (r8 != 0) goto L14;
        if (R(r6) == false) goto L8;
        return f90996d;
    L8:
        if (Q(r6) == false) goto L12;
        return f90997e;
    L12:
        throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
    L14:
        if (O(r6) == false) goto L18;
        return DurationKt.d(J(r6) / ((long) r8));
    L18:
        if (P(r6) == true) goto L20;
        long r3 = r8;
        long r4 = J(r6) / r3;
        if ((-4611686018426L) > r4) goto L28;
        if (r4 >= 4611686018427L) goto L28;
        return DurationKt.d(DurationKt.f(r4) + (DurationKt.f(J(r6) - (r4 * r3)) / r3));
    L28:
        return DurationKt.b(r4);
    L20:
        return W(r6, MathKt.a(r8));
    }

    public static boolean t(long r4, Object r6) {
        if ((r6 instanceof Duration) == true) goto L6;
        return false;
    L6:
        if (r4 == ((Duration) r6).d0()) goto L8;
        return false;
    L8:
        return true;
    }

    public static final boolean u(long r3, long r4) {
        if (r3 != r4) goto L6;
        return true;
    L6:
        return false;
    }

    public static final long v(long r3) {
        if (Q(r3) == true) goto L5;
        return r3;
    L5:
        return c0(r3);
    }

    public static final int w(long r3) {
        if (P(r3) == false) goto L7;
        return 0;
    L7:
        return (int) (z(r3) % ((long) 24));
    }

    public static final long x(long r3) {
        return Z(r3, DurationUnit.f91007h);
    }

    public static final long z(long r3) {
        return Z(r3, DurationUnit.f91006g);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Duration r3) {
        return l(r3.d0());
    }

    public final /* synthetic */ long d0() {
        return this.f90998a;
    }

    public boolean equals(Object r3) {
        return t(this.f90998a, r3);
    }

    public int hashCode() {
        return K(this.f90998a);
    }

    public int l(long r3) {
        return o(this.f90998a, r3);
    }

    public String toString() {
        return b0(this.f90998a);
    }
}
