package io.ktor.client;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
final class HttpClientJvmKt$HttpClient$1 extends Lambda implements Function1<HttpClientConfig<?>, Unit> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HttpClientJvmKt$HttpClient$1 f82444i = null;

    static {
        f82444i = new HttpClientJvmKt$HttpClient$1();
    }

    HttpClientJvmKt$HttpClient$1() {
        super(1);
    }

    public final void a(HttpClientConfig r3) {
        Intrinsics.h(r3, "$this$null");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        a((HttpClientConfig) r3);
        return Unit.f86163a;
    }
}
