package kotlinx.coroutines.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a3\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "propertyName", "", "defaultValue", "d", "(Ljava/lang/String;Z)Z", "", "minValue", "maxValue", "a", "(Ljava/lang/String;III)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;JJJ)J", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/internal/SystemPropsKt")
final /* synthetic */ class SystemPropsKt__SystemProps_commonKt {
    public static final int a(String r7, int r8, int r9, int r10) {
        return (int) SystemPropsKt.c(r7, r8, r9, r10);
    }

    public static final long b(String r4, long r5, long r7, long r9) {
        String r3 = SystemPropsKt.d(r4);
        if (r3 != null) goto L5;
        return r5;
    L5:
        Long r6 = StringsKt.A(r3);
        if (r6 == null) goto L15;
        long r8 = r6.longValue();
        if (r7 > r8) goto L13;
        if (r8 > r9) goto L13;
        return r8;
    L13:
        throw new IllegalStateException(("System property '" + r4 + "' should be in range " + r7 + ".." + r9 + ", but is '" + r8 + '\'').toString());
    L15:
        throw new IllegalStateException(("System property '" + r4 + "' has unrecognized value '" + r3 + '\'').toString());
    }

    public static final String c(String r3, String r4) {
        String r5 = SystemPropsKt.d(r3);
        if (r5 != null) goto L5;
        return r4;
    L5:
        return r5;
    }

    public static final boolean d(String r3, boolean r4) {
        String r5 = SystemPropsKt.d(r3);
        if (r5 != null) goto L5;
        return r4;
    L5:
        return Boolean.parseBoolean(r5);
    }

    public static /* synthetic */ int e(String r3, int r4, int r5, int r6, int r7, Object r8) {
        if ((r7 & 4) == 0) goto L6;
        r5 = 1;
    L6:
        if ((r7 & 8) == 0) goto L9;
        r6 = Integer.MAX_VALUE;
    L9:
        return SystemPropsKt.b(r3, r4, r5, r6);
    }

    public static /* synthetic */ long f(String r7, long r8, long r10, long r12, int r14, Object r15) {
        if ((r14 & 4) == 0) goto L5;
        r10 = 1;
    L5:
        long r3 = r10;
        if ((r14 & 8) == 0) goto L9;
        r12 = Long.MAX_VALUE;
    L9:
        return SystemPropsKt.c(r7, r8, r3, r12);
    }
}
