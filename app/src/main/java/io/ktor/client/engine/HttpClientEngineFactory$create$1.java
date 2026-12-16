package io.ktor.client.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001 \u0001*\u00020\u0000*\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/ktor/client/engine/HttpClientEngineConfig;", "T", "", "a", "(Lio/ktor/client/engine/HttpClientEngineConfig;)V"}, k = 3, mv = {1, 6, 0})
final class HttpClientEngineFactory$create$1 extends Lambda implements Function1<HttpClientEngineConfig, Unit> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HttpClientEngineFactory$create$1 f82512i = null;

    static {
        f82512i = new HttpClientEngineFactory$create$1();
    }

    HttpClientEngineFactory$create$1() {
        super(1);
    }

    public final void a(HttpClientEngineConfig r3) {
        Intrinsics.h(r3, "$this$null");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        a((HttpClientEngineConfig) r3);
        return Unit.f86163a;
    }
}
