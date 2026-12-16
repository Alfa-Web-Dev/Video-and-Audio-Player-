package kotlin.comparisons;

import androidx.media3.muxer.WebmConstants;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
@SourceDebugExtension
public final class ComparisonsKt__ComparisonsKt$compareByDescending$2<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Comparator f86354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Function1 f86355b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        Comparator r5 = this.f86354a;
        Function1 r6 = this.f86355b;
        return r5.compare(r6.invoke(r4), r6.invoke(r3));
    }
}
