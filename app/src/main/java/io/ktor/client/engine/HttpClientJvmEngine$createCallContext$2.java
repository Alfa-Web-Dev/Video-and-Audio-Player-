package io.ktor.client.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class HttpClientJvmEngine$createCallContext$2 extends Lambda implements Function1<Throwable, Unit> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ DisposableHandle f82525i;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        invoke((Throwable) r3);
        return Unit.f86163a;
    }

    public final void invoke(Throwable r3) {
        DisposableHandle r4 = this.f82525i;
        if (r4 == null) goto L6;
        r4.dispose();
        return;
    }
}
