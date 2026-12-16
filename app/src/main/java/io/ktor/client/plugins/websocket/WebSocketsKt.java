package io.ktor.client.plugins.websocket;

import io.ktor.util.AttributeKey;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\"$\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lio/ktor/util/AttributeKey;", "", "Lio/ktor/websocket/WebSocketExtension;", "a", "Lio/ktor/util/AttributeKey;", "REQUEST_EXTENSIONS_KEY", "ktor-client-core"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class WebSocketsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f83122a = null;

    static {
        f83122a = new AttributeKey("Websocket extensions");
    }

    public static final /* synthetic */ AttributeKey a() {
        return f83122a;
    }
}
