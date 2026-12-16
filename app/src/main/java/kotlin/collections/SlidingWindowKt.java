package kotlin.collections;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001aO\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u0007\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "size", "step", "", "a", "(II)V", "T", "", "iterator", "", "partialWindows", "reuseBuffer", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/Iterator;IIZZ)Ljava/util/Iterator;", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SlidingWindowKt {
    public static final void a(int r3, int r4) {
        if (r3 <= 0) goto L6;
        if (r4 <= 0) goto L6;
        return;
    L6:
        if (r3 == r4) goto L8;
        String r5 = "Both size " + r3 + " and step " + r4 + " must be greater than zero.";
    L10:
        throw new IllegalArgumentException(r5.toString());
    L8:
        r5 = "size " + r3 + " must be greater than zero.";
        goto L10
    }

    public static final Iterator b(Iterator r7, int r8, int r9, boolean r10, boolean r11) {
        Intrinsics.h(r7, "iterator");
        if (r7.hasNext() == true) goto L7;
        return EmptyIterator.f86248a;
    L7:
        return SequencesKt.a(new SlidingWindowKt$windowedIterator$1(r8, r9, r7, r11, r10, null));
    }
}
