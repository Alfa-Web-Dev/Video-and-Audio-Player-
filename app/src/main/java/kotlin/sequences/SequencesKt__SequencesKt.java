package kotlin.sequences;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0005\"\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\t\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001aE\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0015\u0010\u000f\u001a-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\u00162\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001a\u001a?\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00018\u00002\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0011H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001aC\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\u00162\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00172\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0011¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"T", "", "Lkotlin/sequences/Sequence;", "g", "(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;", "", "elements", "t", "([Ljava/lang/Object;)Lkotlin/sequences/Sequence;", "element", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/Object;)Lkotlin/sequences/Sequence;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lkotlin/sequences/Sequence;", "j", "(Lkotlin/sequences/Sequence;)Lkotlin/sequences/Sequence;", "R", "Lkotlin/Function1;", "iterator", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;", CmcdData.STREAMING_FORMAT_HLS, "", "Lkotlin/Function0;", "nextFunction", "o", "(Lkotlin/jvm/functions/Function0;)Lkotlin/sequences/Sequence;", "seed", "n", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;", "seedFunction", "p", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/sequences/SequencesKt")
class SequencesKt__SequencesKt extends SequencesKt__SequencesJVMKt {
    public static /* synthetic */ Object c(Object r3) {
        return m(r3);
    }

    public static /* synthetic */ Object d(Object r3) {
        return r(r3);
    }

    public static /* synthetic */ Object e(Function0 r3, Object r4) {
        return q(r3, r4);
    }

    public static /* synthetic */ Iterator f(Sequence r3) {
        return l(r3);
    }

    public static Sequence g(final Iterator r3) {
        Intrinsics.h(r3, "<this>");
        return h(new SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1(r3));
    }

    public static Sequence h(Sequence r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof ConstrainedOnceSequence) == false) goto L6;
        return r3;
    L6:
        return new ConstrainedOnceSequence(r3);
    }

    public static Sequence i() {
        return EmptySequence.f90672a;
    }

    public static final Sequence j(Sequence r3) {
        Intrinsics.h(r3, "<this>");
        return k(r3, new c());
    }

    private static final Sequence k(Sequence r3, Function1 r4) {
        if ((r3 instanceof TransformingSequence) == false) goto L7;
        return ((TransformingSequence) r3).e(r4);
    L7:
        return new FlatteningSequence(r3, new d(), r4);
    }

    private static final Iterator l(Sequence r3) {
        Intrinsics.h(r3, "it");
        return r3.iterator();
    }

    private static final Object m(Object r3) {
        return r3;
    }

    public static Sequence n(final Object r3, Function1 r4) {
        Intrinsics.h(r4, "nextFunction");
        if (r3 != null) goto L7;
        return EmptySequence.f90672a;
    L7:
        return new GeneratorSequence(new a(r3), r4);
    }

    public static Sequence o(final Function0 r3) {
        Intrinsics.h(r3, "nextFunction");
        return h(new GeneratorSequence(r3, new b(r3)));
    }

    public static Sequence p(Function0 r3, Function1 r4) {
        Intrinsics.h(r3, "seedFunction");
        Intrinsics.h(r4, "nextFunction");
        return new GeneratorSequence(r3, r4);
    }

    private static final Object q(Function0 r3, Object r4) {
        Intrinsics.h(r4, "it");
        return r3.invoke();
    }

    private static final Object r(Object r3) {
        return r3;
    }

    public static final Sequence s(final Object r3) {
        return new SequencesKt__SequencesKt$sequenceOf$$inlined$Sequence$1(r3);
    }

    public static final Sequence t(Object... r3) {
        Intrinsics.h(r3, "elements");
        return ArraysKt.S(r3);
    }
}
