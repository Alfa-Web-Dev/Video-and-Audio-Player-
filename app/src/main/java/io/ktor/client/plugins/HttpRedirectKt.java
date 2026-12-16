package io.ktor.client.plugins;

import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lio/ktor/http/HttpStatusCode;", "", "c", "(Lio/ktor/http/HttpStatusCode;)Z", "", "Lio/ktor/http/HttpMethod;", "a", "Ljava/util/Set;", "ALLOWED_FOR_REDIRECT", "ktor-client-core"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class HttpRedirectKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f82709a = null;

    static {
        HttpMethod.Companion r3 = HttpMethod.f83572b;
        f82709a = SetsKt.j(new HttpMethod[]{r3.a(), r3.b()});
    }

    public static final /* synthetic */ Set a() {
        return f82709a;
    }

    public static final /* synthetic */ boolean b(HttpStatusCode r3) {
        return c(r3);
    }

    private static final boolean c(HttpStatusCode r3) {
        int r4 = r3.b0();
        HttpStatusCode.Companion r5 = HttpStatusCode.f83593c;
        if (r4 != r5.s().b0()) goto L6;
        return true;
    L6:
        if (r4 != r5.k().b0()) goto L9;
        return true;
    L9:
        if (r4 != r5.S().b0()) goto L12;
        return true;
    L12:
        if (r4 != r5.F().b0()) goto L15;
        return true;
    L15:
        if (r4 == r5.O().b0()) goto L23;
        return false;
    L23:
        return true;
    }
}
