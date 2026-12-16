package io.ktor.client.plugins;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\n\b\u0000\u0010\u0001 \u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "TConfig", "TPlugin", "", "a", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 6, 0})
final class HttpClientPlugin$prepare$1 extends Lambda implements Function1<Object, Unit> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HttpClientPlugin$prepare$1 f82671i = null;

    static {
        f82671i = new HttpClientPlugin$prepare$1();
    }

    HttpClientPlugin$prepare$1() {
        super(1);
    }

    public final void a(Object r3) {
        Intrinsics.h(r3, "$this$null");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        a(r3);
        return Unit.f86163a;
    }
}
