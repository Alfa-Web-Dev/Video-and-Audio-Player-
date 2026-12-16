package kotlin.comparisons;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a[\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u000026\u0010\u0006\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u00040\u0003\"\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0004¢\u0006\u0004\b\b\u0010\t\u001aG\u0010\n\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u00002 \u0010\u0006\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u00040\u0003H\u0002¢\u0006\u0004\b\n\u0010\t\u001a/\u0010\u000b\u001a\u00020\u0007\"\f\b\u0000\u0010\u0000*\u0006\u0012\u0002\b\u00030\u00052\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00028\u00000\rj\b\u0012\u0004\u0012\u00028\u0000`\u000e\"\u0004\b\u0000\u0010\u000026\u0010\u0006\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u00040\u0003\"\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0002\u0010\u000f\u001a-\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00028\u00000\rj\b\u0012\u0004\u0012\u00028\u0000`\u000e\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00028\u00000\rj\b\u0012\u0004\u0012\u00028\u0000`\u000e\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"T", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Lkotlin/Function1;", "", "selectors", "", "e", "(Ljava/lang/Object;Ljava/lang/Object;[Lkotlin/jvm/functions/Function1;)I", "f", "d", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)I", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "([Lkotlin/jvm/functions/Function1;)Ljava/util/Comparator;", "g", "()Ljava/util/Comparator;", CmcdData.STREAMING_FORMAT_HLS, "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/comparisons/ComparisonsKt")
class ComparisonsKt__ComparisonsKt {
    public static /* synthetic */ int a(Function1[] r3, Object r4, Object r5) {
        return c(r3, r4, r5);
    }

    public static Comparator b(final Function1... r3) {
        Intrinsics.h(r3, "selectors");
        if (r3.length <= 0) goto L7;
        return new a(r3);
    L7:
        throw new IllegalArgumentException("Failed requirement.");
    }

    private static final int c(Function1[] r3, Object r4, Object r5) {
        return f(r4, r5, r3);
    }

    public static int d(Comparable r3, Comparable r4) {
        if (r3 != r4) goto L5;
        return 0;
    L5:
        if (r3 != null) goto L8;
        return -1;
    L8:
        if (r4 != null) goto L12;
        return 1;
    L12:
        return r3.compareTo(r4);
    }

    public static int e(Object r3, Object r4, Function1... r5) {
        Intrinsics.h(r5, "selectors");
        if (r5.length <= 0) goto L7;
        return f(r3, r4, r5);
    L7:
        throw new IllegalArgumentException("Failed requirement.");
    }

    private static final int f(Object r5, Object r6, Function1[] r7) {
        int r3 = r7.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        Function1 r8 = r7[r4];
        int r9 = d((Comparable) r8.invoke(r5), (Comparable) r8.invoke(r6));
        if (r9 != 0) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r9;
    L8:
        return 0;
    }

    public static Comparator g() {
        NaturalOrderComparator r3 = NaturalOrderComparator.f86368a;
        Intrinsics.f(r3, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder>");
        return r3;
    }

    public static Comparator h() {
        ReverseOrderComparator r3 = ReverseOrderComparator.f86369a;
        Intrinsics.f(r3, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reverseOrder>");
        return r3;
    }
}
