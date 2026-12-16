package io.ktor.client.plugins.cache;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.ktor.http.URLProtocol;
import io.ktor.http.content.OutgoingContent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aU\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/ktor/http/content/OutgoingContent;", HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, "Lkotlin/Function1;", "", "headerExtractor", "", "allHeadersExtractor", "d", "(Lio/ktor/http/content/OutgoingContent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "Lio/ktor/http/URLProtocol;", "", "c", "(Lio/ktor/http/URLProtocol;)Z", "ktor-client-core"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class HttpCacheKt {
    public static final /* synthetic */ boolean a(URLProtocol r3) {
        return c(r3);
    }

    public static final /* synthetic */ Function1 b(OutgoingContent r3, Function1 r4, Function1 r5) {
        return d(r3, r4, r5);
    }

    private static final boolean c(URLProtocol r3) {
        if (Intrinsics.c(r3.f(), "http") == false) goto L5;
        return true;
    L5:
        if (Intrinsics.c(r3.f(), "https") == true) goto L11;
        return false;
    L11:
        return true;
    }

    private static final Function1 d(final OutgoingContent r3, final Function1 r4, final Function1 r5) {
        return new HttpCacheKt$mergedHeadersLookup$1(r3, r4, r5);
    }
}
