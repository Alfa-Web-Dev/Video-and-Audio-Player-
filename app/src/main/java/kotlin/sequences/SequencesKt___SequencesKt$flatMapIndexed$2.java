package kotlin.sequences;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class SequencesKt___SequencesKt$flatMapIndexed$2 extends FunctionReferenceImpl implements Function1<Sequence<Object>, Iterator<Object>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SequencesKt___SequencesKt$flatMapIndexed$2 f90736b = null;

    static {
        f90736b = new SequencesKt___SequencesKt$flatMapIndexed$2();
    }

    SequencesKt___SequencesKt$flatMapIndexed$2() {
        super(1, Sequence.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
    }

    public final Iterator a(Sequence r3) {
        Intrinsics.h(r3, "p0");
        return r3.iterator();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((Sequence) r3);
    }
}
