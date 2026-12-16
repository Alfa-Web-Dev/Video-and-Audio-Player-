package kotlin.comparisons;

import androidx.media3.muxer.WebmConstants;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
@SourceDebugExtension
public final class ComparisonsKt__ComparisonsKt$thenByDescending$2<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Comparator f86363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Comparator f86364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Function1 f86365c;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        int r5 = this.f86363a.compare(r3, r4);
        if (r5 == 0) goto L5;
        return r5;
    L5:
        Comparator r6 = this.f86364b;
        Function1 r7 = this.f86365c;
        return r6.compare(r7.invoke(r4), r7.invoke(r3));
    }
}
