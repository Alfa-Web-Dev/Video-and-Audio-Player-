package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "ConfigType", "Lio/ktor/websocket/WebSocketExtension;", "d", "()Lio/ktor/websocket/WebSocketExtension;"}, k = 3, mv = {1, 6, 0})
final class WebSocketExtensionsConfig$install$2 extends Lambda implements Function0<WebSocketExtension<?>> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ WebSocketExtensionFactory f85232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ Function1 f85233j;

    public final WebSocketExtension d() {
        return this.f85232i.a(this.f85233j);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return d();
    }
}
