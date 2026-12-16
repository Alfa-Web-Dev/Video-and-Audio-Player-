package io.ktor.http;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import cz.msebera.android.httpclient.client.methods.HttpPatch;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0014"}, d2 = {"Lio/ktor/http/HttpMethod;", "", "", "value", "<init>", "(Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HttpMethod {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f83572b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HttpMethod f83573c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HttpMethod f83574d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HttpMethod f83575e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HttpMethod f83576f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final HttpMethod f83577g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final HttpMethod f83578h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final HttpMethod f83579i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final List f83580j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83581a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lio/ktor/http/HttpMethod$Companion;", "", "<init>", "()V", "Lio/ktor/http/HttpMethod;", "Get", "Lio/ktor/http/HttpMethod;", "a", "()Lio/ktor/http/HttpMethod;", "Post", "c", "Head", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final HttpMethod a() {
            return HttpMethod.a();
        }

        public final HttpMethod b() {
            return HttpMethod.b();
        }

        public final HttpMethod c() {
            return HttpMethod.c();
        }

        private Companion() {
        }
    }

    static {
        f83572b = new Companion(null);
        HttpMethod r3 = new HttpMethod("GET");
        f83573c = r3;
        HttpMethod r4 = new HttpMethod("POST");
        f83574d = r4;
        HttpMethod r5 = new HttpMethod("PUT");
        f83575e = r5;
        HttpMethod r6 = new HttpMethod(HttpPatch.METHOD_NAME);
        f83576f = r6;
        HttpMethod r7 = new HttpMethod("DELETE");
        f83577g = r7;
        HttpMethod r8 = new HttpMethod("HEAD");
        f83578h = r8;
        HttpMethod r9 = new HttpMethod("OPTIONS");
        f83579i = r9;
        f83580j = CollectionsKt.q(new HttpMethod[]{r3, r4, r5, r6, r7, r8, r9});
    }

    public HttpMethod(String r3) {
        Intrinsics.h(r3, "value");
        this.f83581a = r3;
    }

    public static final /* synthetic */ HttpMethod a() {
        return f83573c;
    }

    public static final /* synthetic */ HttpMethod b() {
        return f83578h;
    }

    public static final /* synthetic */ HttpMethod c() {
        return f83574d;
    }

    public final String d() {
        return this.f83581a;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof HttpMethod) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f83581a, ((HttpMethod) r4).f83581a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.f83581a.hashCode();
    }

    public String toString() {
        return "HttpMethod(value=" + this.f83581a + ')';
    }
}
