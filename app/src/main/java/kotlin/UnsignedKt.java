package kotlin;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "v1", "v2", "a", "(II)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JJ)I", "value", TtmlNode.RUBY_BASE, "", "c", "(JI)Ljava/lang/String;", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName
public final class UnsignedKt {
    public static final int a(int r3, int r4) {
        return Intrinsics.j(r3 ^ Integer.MIN_VALUE, r4 ^ Integer.MIN_VALUE);
    }

    public static final int b(long r3, long r4) {
        return Intrinsics.k(r3 ^ Long.MIN_VALUE, r4 ^ Long.MIN_VALUE);
    }

    public static final String c(long r8, int r10) {
        if (r8 < 0) goto L6;
        String r9 = Long.toString(r8, CharsKt.a(r10));
        Intrinsics.g(r9, "toString(...)");
        return r9;
    L6:
        long r4 = r10;
        long r3 = ((r8 >>> 1) / r4) << 1;
        long r11 = r8 - (r3 * r4);
        if (r11 < r4) goto L9;
        r11 = r11 - r4;
        r3 = r3 + 1;
    L9:
        StringBuilder r5 = new StringBuilder();
        String r6 = Long.toString(r3, CharsKt.a(r10));
        Intrinsics.g(r6, "toString(...)");
        r5.append(r6);
        String r12 = Long.toString(r11, CharsKt.a(r10));
        Intrinsics.g(r12, "toString(...)");
        r5.append(r12);
        return r5.toString();
    }
}
