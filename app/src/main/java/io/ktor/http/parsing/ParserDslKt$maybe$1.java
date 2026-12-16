package io.ktor.http.parsing;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lio/ktor/http/parsing/Grammar;", "d", "()Lio/ktor/http/parsing/Grammar;"}, k = 3, mv = {1, 6, 0})
final class ParserDslKt$maybe$1 extends Lambda implements Function0<Grammar> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Function1 f83796i;

    public final Grammar d() {
        GrammarBuilder r3 = new GrammarBuilder();
        this.f83796i.invoke(r3);
        return ParserDslKt.b(r3.a());
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return d();
    }
}
