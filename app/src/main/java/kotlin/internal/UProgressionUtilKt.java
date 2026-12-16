package kotlin.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.ULong;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a'\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0004\u001a'\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0002\u0010\u0006\u001a'\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\u0004\u001a'\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0003\u0010\u0006¨\u0006\r"}, d2 = {"Lkotlin/UInt;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "(III)I", "Lkotlin/ULong;", "(JJJ)J", "start", "end", "", "step", "d", "", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class UProgressionUtilKt {
    private static final int a(int r3, int r4, int r5) {
        int r6 = b.a(r3, r5);
        int r7 = b.a(r4, r5);
        int r8 = a.a(r6, r7);
        int r9 = UInt.b(r6 - r7);
        if (r8 < 0) goto L6;
        return r9;
    L6:
        return UInt.b(r9 + r5);
    }

    private static final long b(long r3, long r4, long r5) {
        long r6 = c.a(r3, r5);
        long r7 = c.a(r4, r5);
        int r8 = androidx.collection.a.a(r6, r7);
        long r9 = ULong.b(r6 - r7);
        if (r8 < 0) goto L6;
        return r9;
    L6:
        return ULong.b(r9 + r5);
    }

    public static final long c(long r8, long r10, long r12) {
        if (r12 <= 0) goto L10;
        if (androidx.collection.a.a(r8, r10) < 0) goto L8;
        return r10;
    L8:
        return ULong.b(r10 - b(r10, r8, ULong.b(r12)));
    L10:
        if (r12 >= 0) goto L17;
        if (androidx.collection.a.a(r8, r10) > 0) goto L15;
        return r10;
    L15:
        return ULong.b(r10 + b(r8, r10, ULong.b(-r12)));
    L17:
        throw new IllegalArgumentException("Step is zero.");
    }

    public static final int d(int r3, int r4, int r5) {
        if (r5 > 0) goto L4;
        if (r5 >= 0) goto L15;
        if (a.a(r3, r4) > 0) goto L13;
    L11:
        return r4;
    L13:
        return UInt.b(r4 + a(r3, r4, UInt.b(-r5)));
    L15:
        throw new IllegalArgumentException("Step is zero.");
    L4:
        if (a.a(r3, r4) >= 0) goto L11;
        return UInt.b(r4 - a(r4, r3, UInt.b(r5)));
    }
}
