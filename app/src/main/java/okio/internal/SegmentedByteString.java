package okio.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.C3590SegmentedByteString;

/* JADX INFO: renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "", "value", "fromIndex", "toIndex", "a", "([IIII)I", "Lokio/SegmentedByteString;", "pos", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lokio/SegmentedByteString;I)I", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class SegmentedByteString {
    public static final int a(int[] r3, int r4, int r5, int r6) {
        Intrinsics.h(r3, "<this>");
        int r7 = r6 - 1;
    L3:
        if (r5 > r7) goto L11;
        int r8 = (r5 + r7) >>> 1;
        int r9 = r3[r8];
        if (r9 < r4) goto L6;
        if (r9 <= r4) goto L9;
        r7 = r8 - 1;
        goto L3
    L9:
        return r8;
    L6:
        r5 = r8 + 1;
        goto L3
    L11:
        return (-r5) - 1;
    }

    public static final int b(C3590SegmentedByteString r3, int r4) {
        Intrinsics.h(r3, "<this>");
        int r5 = a(r3.b0(), r4 + 1, 0, r3.c0().length);
        if (r5 < 0) goto L6;
        return r5;
    L6:
        return ~r5;
    }
}
