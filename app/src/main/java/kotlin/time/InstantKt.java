package kotlin.time;

import androidx.media3.common.PlaybackException;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\t\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0007\"\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007\"\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0007¨\u0006\u000e"}, d2 = {"Lkotlin/time/Instant;", "instant", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/time/Instant;)Ljava/lang/String;", "", "a", "[I", "POWERS_OF_TEN", "asciiDigitPositionsInIsoStringAfterYear", "c", "colonsInIsoOffsetString", "d", "asciiDigitsInIsoOffsetString", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class InstantKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f91019a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f91020b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f91021c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f91022d = null;

    static {
        f91019a = new int[]{1, 10, 100, 1000, 10000, 100000, PlaybackException.CUSTOM_ERROR_CODE_BASE, 10000000, 100000000, 1000000000};
        f91020b = new int[]{1, 2, 4, 5, 7, 8, 10, 11, 13, 14};
        f91021c = new int[]{3, 6};
        f91022d = new int[]{1, 2, 4, 5, 7, 8};
    }

    public static final /* synthetic */ String a(Instant r3) {
        return b(r3);
    }

    private static final String b(Instant r7) {
        StringBuilder r3 = new StringBuilder();
        UnboundLocalDateTime r8 = UnboundLocalDateTime.f91034h.a(r7);
        int r4 = r8.g();
        int r5 = 0;
        if (Math.abs(r4) >= 1000) goto L9;
        StringBuilder r6 = new StringBuilder();
        if (r4 < 0) goto L7;
        r6.append(r4 + 10000);
        Intrinsics.g(r6.deleteCharAt(0), "deleteCharAt(...)");
    L8:
        r3.append(r6);
    L12:
        r3.append('-');
        c(r3, r3, r8.d());
        r3.append('-');
        c(r3, r3, r8.a());
        r3.append('T');
        c(r3, r3, r8.b());
        r3.append(':');
        c(r3, r3, r8.c());
        r3.append(':');
        c(r3, r3, r8.f());
        if (r8.e() == 0) goto L19;
        r3.append('.');
    L15:
        int r9 = r8.e();
        int[] r10 = f91019a;
        int r11 = r5 + 1;
        if ((r9 % r10[r11]) != 0) goto L18;
        r5 = r11;
        goto L15
    L18:
        int r12 = r5 - (r5 % 3);
        String r13 = String.valueOf((r8.e() / r10[r12]) + r10[9 - r12]);
        Intrinsics.f(r13, "null cannot be cast to non-null type java.lang.String");
        String r14 = r13.substring(1);
        Intrinsics.g(r14, "substring(...)");
        r3.append(r14);
    L19:
        r3.append('Z');
        return r3.toString();
    L7:
        r6.append(r4 - 10000);
        Intrinsics.g(r6.deleteCharAt(1), "deleteCharAt(...)");
        goto L8
    L9:
        if (r4 < 10000) goto L11;
        r3.append('+');
    L11:
        r3.append(r4);
        goto L12
    }

    private static final void c(Appendable r3, StringBuilder r4, int r5) {
        if (r5 >= 10) goto L5;
        r3.append('0');
    L5:
        r4.append(r5);
    }
}
