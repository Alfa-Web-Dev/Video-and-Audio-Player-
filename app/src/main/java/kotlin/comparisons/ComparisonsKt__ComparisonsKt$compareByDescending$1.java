package kotlin.comparisons;

import androidx.media3.muxer.WebmConstants;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
@SourceDebugExtension
public final class ComparisonsKt__ComparisonsKt$compareByDescending$1<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Function1 f86353a;

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        Function1 r5 = this.f86353a;
        return ComparisonsKt__ComparisonsKt.d((Comparable) r5.invoke(r4), (Comparable) r5.invoke(r3));
    }
}
