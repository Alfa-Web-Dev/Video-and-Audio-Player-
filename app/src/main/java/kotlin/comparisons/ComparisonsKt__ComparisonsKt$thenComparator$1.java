package kotlin.comparisons;

import androidx.media3.muxer.WebmConstants;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
@SourceDebugExtension
public final class ComparisonsKt__ComparisonsKt$thenComparator$1<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Comparator f86366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Function2 f86367b;

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        int r5 = this.f86366a.compare(r3, r4);
        if (r5 == 0) goto L6;
        return r5;
    L6:
        return ((Number) this.f86367b.invoke(r3, r4)).intValue();
    }
}
