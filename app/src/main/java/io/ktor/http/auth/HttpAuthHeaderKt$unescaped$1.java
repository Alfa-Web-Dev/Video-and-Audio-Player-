package io.ktor.http.auth;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/text/MatchResult;", "it", "", "a", "(Lkotlin/text/MatchResult;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 6, 0})
final class HttpAuthHeaderKt$unescaped$1 extends Lambda implements Function1<MatchResult, CharSequence> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HttpAuthHeaderKt$unescaped$1 f83715i = null;

    static {
        f83715i = new HttpAuthHeaderKt$unescaped$1();
    }

    HttpAuthHeaderKt$unescaped$1() {
        super(1);
    }

    public final CharSequence a(MatchResult r3) {
        Intrinsics.h(r3, "it");
        return StringsKt.M1(r3.getValue(), 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((MatchResult) r3);
    }
}
