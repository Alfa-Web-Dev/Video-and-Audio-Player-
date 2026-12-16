package okhttp3;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00018BC\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0016\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00172\u000e\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0007¢\u0006\f\n\u0004\b\u0010\u0010+\u001a\u0004\b \u0010,R*\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\u00010\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\b'\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00100R\u0011\u00105\u001a\u0002028F¢\u0006\u0006\u001a\u0004\b3\u00104R\u0011\u00107\u001a\u00020/8G¢\u0006\u0006\u001a\u0004\b$\u00106¨\u00069"}, d2 = {"Lokhttp3/Request;", "", "Lokhttp3/HttpUrl;", "url", "", "method", "Lokhttp3/Headers;", "headers", "Lokhttp3/RequestBody;", "body", "", "Ljava/lang/Class;", "tags", "<init>", "(Lokhttp3/HttpUrl;Ljava/lang/String;Lokhttp3/Headers;Lokhttp3/RequestBody;Ljava/util/Map;)V", "name", "d", "(Ljava/lang/String;)Ljava/lang/String;", "", "e", "(Ljava/lang/String;)Ljava/util/List;", "j", "()Ljava/lang/Object;", "T", "type", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/Class;)Ljava/lang/Object;", "Lokhttp3/Request$Builder;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lokhttp3/Request$Builder;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Lokhttp3/HttpUrl;", CmcdData.STREAM_TYPE_LIVE, "()Lokhttp3/HttpUrl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "c", "Lokhttp3/Headers;", "f", "()Lokhttp3/Headers;", "Lokhttp3/RequestBody;", "()Lokhttp3/RequestBody;", "Ljava/util/Map;", "()Ljava/util/Map;", "Lokhttp3/CacheControl;", "Lokhttp3/CacheControl;", "lazyCacheControl", "", "g", "()Z", "isHttps", "()Lokhttp3/CacheControl;", "cacheControl", "Builder", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpUrl f96526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f96527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Headers f96528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RequestBody f96529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f96530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CacheControl f96531f;

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\rJ\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0000H\u0016¢\u0006\u0004\b!\u0010 J\u0017\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b*\u0010+J/\u0010/\u001a\u00020\u0000\"\u0004\b\u0000\u0010,2\u000e\u0010.\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000-2\b\u0010)\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u00102R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010&\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\u0018\u001a\u00020=8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010#\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR2\u0010N\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030-\u0012\u0004\u0012\u00020\u00010H8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lokhttp3/Request$Builder;", "", "<init>", "()V", "Lokhttp3/Request;", "request", "(Lokhttp3/Request;)V", "Lokhttp3/HttpUrl;", "url", "o", "(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)Lokhttp3/Request$Builder;", "Ljava/net/URL;", "n", "(Ljava/net/URL;)Lokhttp3/Request$Builder;", "name", "value", "f", "(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;", "a", "j", "Lokhttp3/Headers;", "headers", "g", "(Lokhttp3/Headers;)Lokhttp3/Request$Builder;", "Lokhttp3/CacheControl;", "cacheControl", "c", "(Lokhttp3/CacheControl;)Lokhttp3/Request$Builder;", "d", "()Lokhttp3/Request$Builder;", "e", "Lokhttp3/RequestBody;", "body", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;", "method", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;", ViewHierarchyConstants.TAG_KEY, CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/Object;)Lokhttp3/Request$Builder;", "T", "Ljava/lang/Class;", "type", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/Class;Ljava/lang/Object;)Lokhttp3/Request$Builder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lokhttp3/Request;", "Lokhttp3/HttpUrl;", "getUrl$okhttp", "()Lokhttp3/HttpUrl;", "setUrl$okhttp", "(Lokhttp3/HttpUrl;)V", "Ljava/lang/String;", "getMethod$okhttp", "()Ljava/lang/String;", "setMethod$okhttp", "(Ljava/lang/String;)V", "Lokhttp3/Headers$Builder;", "Lokhttp3/Headers$Builder;", "getHeaders$okhttp", "()Lokhttp3/Headers$Builder;", "setHeaders$okhttp", "(Lokhttp3/Headers$Builder;)V", "Lokhttp3/RequestBody;", "getBody$okhttp", "()Lokhttp3/RequestBody;", "setBody$okhttp", "(Lokhttp3/RequestBody;)V", "", "Ljava/util/Map;", "getTags$okhttp", "()Ljava/util/Map;", "setTags$okhttp", "(Ljava/util/Map;)V", "tags", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HttpUrl f96532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f96533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Headers.Builder f96534c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private RequestBody f96535d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f96536e;

        public Builder() {
            this.f96536e = new LinkedHashMap();
            this.f96533b = "GET";
            this.f96534c = new Headers.Builder();
        }

        public Builder a(String r3, String r4) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, "value");
            this.f96534c.a(r3, r4);
            return this;
        }

        public Request b() {
            HttpUrl r3 = this.f96532a;
            if (r3 == null) goto L7;
            return new Request(r3, this.f96533b, this.f96534c.e(), this.f96535d, Util.W(this.f96536e));
        L7:
            throw new IllegalStateException("url == null");
        }

        public Builder c(CacheControl r3) {
            Intrinsics.h(r3, "cacheControl");
            String r4 = r3.toString();
            if (r4.length() != 0) goto L7;
            return j("Cache-Control");
        L7:
            return f("Cache-Control", r4);
        }

        public Builder d() {
            return h("GET", null);
        }

        public Builder e() {
            return h("HEAD", null);
        }

        public Builder f(String r3, String r4) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, "value");
            this.f96534c.i(r3, r4);
            return this;
        }

        public Builder g(Headers r3) {
            Intrinsics.h(r3, "headers");
            this.f96534c = r3.e();
            return this;
        }

        public Builder h(String r3, RequestBody r4) {
            Intrinsics.h(r3, "method");
            if (r3.length() <= 0) goto L18;
            if (r4 != null) goto L12;
            if (HttpMethod.e(r3) == true) goto L10;
        L13:
            this.f96533b = r3;
            this.f96535d = r4;
            return this;
        L10:
            throw new IllegalArgumentException(("method " + r3 + " must have a request body.").toString());
        L12:
            if (HttpMethod.b(r3) == true) goto L13;
            throw new IllegalArgumentException(("method " + r3 + " must not have a request body.").toString());
        L18:
            throw new IllegalArgumentException("method.isEmpty() == true");
        }

        public Builder i(RequestBody r3) {
            Intrinsics.h(r3, "body");
            return h("POST", r3);
        }

        public Builder j(String r3) {
            Intrinsics.h(r3, "name");
            this.f96534c.h(r3);
            return this;
        }

        public Builder k(Class r3, Object r4) {
            Intrinsics.h(r3, "type");
            if (r4 != null) goto L7;
            this.f96536e.remove(r3);
            return this;
        L7:
            if (this.f96536e.isEmpty() == false) goto L9;
            this.f96536e = new LinkedHashMap();
        L9:
            Map r5 = this.f96536e;
            Object r6 = r3.cast(r4);
            Intrinsics.e(r6);
            r5.put(r3, r6);
            return this;
        }

        public Builder l(Object r3) {
            return k(Object.class, r3);
        }

        public Builder m(String r4) {
            Intrinsics.h(r4, "url");
            if (StringsKt.Y(r4, "ws:", true) == false) goto L6;
            StringBuilder r3 = new StringBuilder();
            r3.append("http:");
            String r5 = r4.substring(3);
            Intrinsics.g(r5, "this as java.lang.String).substring(startIndex)");
            r3.append(r5);
            r4 = r3.toString();
        L9:
            return o(HttpUrl.f96403k.d(r4));
        L6:
            if (StringsKt.Y(r4, "wss:", true) == false) goto L9;
            StringBuilder r6 = new StringBuilder();
            r6.append("https:");
            String r7 = r4.substring(4);
            Intrinsics.g(r7, "this as java.lang.String).substring(startIndex)");
            r6.append(r7);
            r4 = r6.toString();
            goto L9
        }

        public Builder n(URL r3) {
            Intrinsics.h(r3, "url");
            HttpUrl.Companion r4 = HttpUrl.f96403k;
            String r5 = r3.toString();
            Intrinsics.g(r5, "url.toString()");
            return o(r4.d(r5));
        }

        public Builder o(HttpUrl r3) {
            Intrinsics.h(r3, "url");
            this.f96532a = r3;
            return this;
        }

        public Builder(Request r3) {
            Intrinsics.h(r3, "request");
            this.f96536e = new LinkedHashMap();
            this.f96532a = r3.l();
            this.f96533b = r3.h();
            this.f96535d = r3.a();
            if (r3.c().isEmpty() == false) goto L5;
            Map r4 = new LinkedHashMap();
        L6:
            this.f96536e = r4;
            this.f96534c = r3.f().e();
            return;
        L5:
            r4 = MapsKt.C(r3.c());
            goto L6
        }
    }

    public Request(HttpUrl r3, String r4, Headers r5, RequestBody r6, Map r7) {
        Intrinsics.h(r3, "url");
        Intrinsics.h(r4, "method");
        Intrinsics.h(r5, "headers");
        Intrinsics.h(r7, "tags");
        this.f96526a = r3;
        this.f96527b = r4;
        this.f96528c = r5;
        this.f96529d = r6;
        this.f96530e = r7;
    }

    public final RequestBody a() {
        return this.f96529d;
    }

    public final CacheControl b() {
        CacheControl r3 = this.f96531f;
        if (r3 != null) goto L6;
        CacheControl r4 = CacheControl.f96231n.b(this.f96528c);
        this.f96531f = r4;
        return r4;
    L6:
        return r3;
    }

    public final Map c() {
        return this.f96530e;
    }

    public final String d(String r3) {
        Intrinsics.h(r3, "name");
        return this.f96528c.a(r3);
    }

    public final List e(String r3) {
        Intrinsics.h(r3, "name");
        return this.f96528c.i(r3);
    }

    public final Headers f() {
        return this.f96528c;
    }

    public final boolean g() {
        return this.f96526a.j();
    }

    public final String h() {
        return this.f96527b;
    }

    public final Builder i() {
        return new Builder(this);
    }

    public final Object j() {
        return k(Object.class);
    }

    public final Object k(Class r3) {
        Intrinsics.h(r3, "type");
        return r3.cast(this.f96530e.get(r3));
    }

    public final HttpUrl l() {
        return this.f96526a;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("Request{method=");
        r3.append(this.f96527b);
        r3.append(", url=");
        r3.append(this.f96526a);
        if (this.f96528c.size() == 0) goto L16;
        r3.append(", headers=[");
        Iterator<Pair<? extends String, ? extends String>> r4 = this.f96528c.iterator();
        int r5 = 0;
    L6:
        if (r4.hasNext() == false) goto L14;
        Pair<? extends String, ? extends String> r6 = r4.next();
        int r7 = r5 + 1;
        if (r5 >= 0) goto L10;
        CollectionsKt.x();
    L10:
        Pair<? extends String, ? extends String> r8 = r6;
        String r9 = (String) r8.d();
        String r10 = (String) r8.g();
        if (r5 <= 0) goto L13;
        r3.append(", ");
    L13:
        r3.append(r9);
        r3.append(':');
        r3.append(r10);
        r5 = r7;
        goto L6
    L14:
        r3.append(']');
    L16:
        if (this.f96530e.isEmpty() == true) goto L18;
        r3.append(", tags=");
        r3.append(this.f96530e);
    L18:
        r3.append('}');
        String r11 = r3.toString();
        Intrinsics.g(r11, "StringBuilder().apply(builderAction).toString()");
        return r11;
    }
}
