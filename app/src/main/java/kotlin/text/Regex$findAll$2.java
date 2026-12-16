package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class Regex$findAll$2 extends FunctionReferenceImpl implements Function1<MatchResult, MatchResult> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Regex$findAll$2 f90940b = null;

    static {
        f90940b = new Regex$findAll$2();
    }

    Regex$findAll$2() {
        super(1, MatchResult.class, "next", "next()Lkotlin/text/MatchResult;", 0);
    }

    public final MatchResult a(MatchResult r3) {
        Intrinsics.h(r3, "p0");
        return r3.next();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((MatchResult) r3);
    }
}
