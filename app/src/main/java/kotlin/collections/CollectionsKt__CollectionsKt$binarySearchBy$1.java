package kotlin.collections;

import androidx.media3.muxer.WebmConstants;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = WebmConstants.MkvEbmlElement.PIXEL_WIDTH)
@SourceDebugExtension
public final class CollectionsKt__CollectionsKt$binarySearchBy$1 implements Function1<Object, Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Function1 f86241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Comparable f86242b;

    public final Integer a(Object r3) {
        return Integer.valueOf(ComparisonsKt.d((Comparable) this.f86241a.invoke(r3), this.f86242b));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a(r3);
    }
}
