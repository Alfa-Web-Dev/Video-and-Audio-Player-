package io.ktor.http;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.CharsetKt;
import io.ktor.util.TextKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0018"}, d2 = {"Lio/ktor/http/URLProtocol;", "", "", "name", "", "defaultPort", "<init>", "(Ljava/lang/String;I)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "e", "c", "Companion", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class URLProtocol {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f83662c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final URLProtocol f83663d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final URLProtocol f83664e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final URLProtocol f83665f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final URLProtocol f83666g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final URLProtocol f83667h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map f83668i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f83670b;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lio/ktor/http/URLProtocol$Companion;", "", "<init>", "()V", "", "name", "Lio/ktor/http/URLProtocol;", "a", "(Ljava/lang/String;)Lio/ktor/http/URLProtocol;", "HTTP", "Lio/ktor/http/URLProtocol;", "c", "()Lio/ktor/http/URLProtocol;", "WS", "d", "WSS", "e", "", "byName", "Ljava/util/Map;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Map;", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final URLProtocol a(String r3) {
            Intrinsics.h(r3, "name");
            String r4 = TextKt.c(r3);
            URLProtocol r5 = (URLProtocol) URLProtocol.f83662c.b().get(r4);
            if (r5 == null) goto L5;
            return r5;
        L5:
            return new URLProtocol(r4, 0);
        }

        public final Map b() {
            return URLProtocol.a();
        }

        public final URLProtocol c() {
            return URLProtocol.b();
        }

        public final URLProtocol d() {
            return URLProtocol.c();
        }

        public final URLProtocol e() {
            return URLProtocol.d();
        }

        private Companion() {
        }
    }

    static {
        f83662c = new Companion(null);
        URLProtocol r3 = new URLProtocol("http", 80);
        f83663d = r3;
        URLProtocol r4 = new URLProtocol("https", 443);
        f83664e = r4;
        URLProtocol r5 = new URLProtocol("ws", 80);
        f83665f = r5;
        URLProtocol r6 = new URLProtocol("wss", 443);
        f83666g = r6;
        URLProtocol r7 = new URLProtocol("socks", 1080);
        f83667h = r7;
        List r8 = CollectionsKt.q(new URLProtocol[]{r3, r4, r5, r6, r7});
        LinkedHashMap r9 = new LinkedHashMap(kotlin.ranges.RangesKt.e(MapsKt.e(CollectionsKt.y(r8, 10)), 16));
        Iterator r10 = r8.iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        Object r11 = r10.next();
        r9.put(((URLProtocol) r11).f83669a, r11);
        goto L4
    L6:
        f83668i = r9;
    }

    public URLProtocol(String r3, int r4) {
        Intrinsics.h(r3, "name");
        this.f83669a = r3;
        this.f83670b = r4;
        int r5 = 0;
    L4:
        if (r5 >= r3.length()) goto L10;
        if (CharsetKt.a(r3.charAt(r5)) == false) goto L9;
        r5 = r5 + 1;
        goto L4
    L9:
        throw new IllegalArgumentException("All characters should be lower case");
    }

    public static final /* synthetic */ Map a() {
        return f83668i;
    }

    public static final /* synthetic */ URLProtocol b() {
        return f83663d;
    }

    public static final /* synthetic */ URLProtocol c() {
        return f83665f;
    }

    public static final /* synthetic */ URLProtocol d() {
        return f83666g;
    }

    public final int e() {
        return this.f83670b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof URLProtocol) == true) goto L8;
        return false;
    L8:
        URLProtocol r6 = (URLProtocol) r5;
        if (Intrinsics.c(this.f83669a, r6.f83669a) == true) goto L12;
        return false;
    L12:
        if (this.f83670b == r6.f83670b) goto L14;
        return false;
    L14:
        return true;
    }

    public final String f() {
        return this.f83669a;
    }

    public int hashCode() {
        return (this.f83669a.hashCode() * 31) + Integer.hashCode(this.f83670b);
    }

    public String toString() {
        return "URLProtocol(name=" + this.f83669a + ", defaultPort=" + this.f83670b + ')';
    }
}
