package kotlin.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\t\u001a'\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0002\u0010\n\u001a'\u0010\b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "(II)I", "", "f", "(JJ)J", "c", "(III)I", "(JJJ)J", "start", "end", "step", "d", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ProgressionUtilKt {
    private static final int a(int r3, int r4, int r5) {
        return e(e(r3, r5) - e(r4, r5), r5);
    }

    private static final long b(long r3, long r4, long r5) {
        return f(f(r3, r5) - f(r4, r5), r5);
    }

    public static final int c(int r3, int r4, int r5) {
        if (r5 <= 0) goto L7;
        if (r3 < r4) goto L6;
    L9:
        return r4;
    L6:
        return r4 - a(r4, r3, r5);
    L7:
        if (r5 >= 0) goto L13;
        if (r3 <= r4) goto L9;
        return r4 + a(r3, r4, -r5);
    L13:
        throw new IllegalArgumentException("Step is zero.");
    }

    public static final long d(long r4, long r6, long r8) {
        if (r8 <= 0) goto L10;
        if (r4 < r6) goto L8;
        return r6;
    L8:
        return r6 - b(r6, r4, r8);
    L10:
        if (r8 >= 0) goto L17;
        if (r4 > r6) goto L15;
        return r6;
    L15:
        return r6 + b(r4, r6, -r8);
    L17:
        throw new IllegalArgumentException("Step is zero.");
    }

    private static final int e(int r3, int r4) {
        int r5 = r3 % r4;
        if (r5 < 0) goto L6;
        return r5;
    L6:
        return r5 + r4;
    }

    private static final long f(long r3, long r4) {
        long r5 = r3 % r4;
        if (r5 < 0) goto L6;
        return r5;
    L6:
        return r5 + r4;
    }
}
