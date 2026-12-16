package io.ktor.client.plugins;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.HttpClient;
import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.util.AttributeKey;
import io.ktor.util.KtorDsl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u000f2\u00020\u0001:\u0002\u0010\u0011B'\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0012"}, d2 = {"Lio/ktor/client/plugins/HttpTimeout;", "", "", "requestTimeoutMillis", "connectTimeoutMillis", "socketTimeoutMillis", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "", "f", "()Z", "a", "Ljava/lang/Long;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "HttpTimeoutCapabilityConfiguration", "Plugin", "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HttpTimeout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Plugin f82795d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AttributeKey f82796e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f82797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f82798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Long f82799c;

    @KtorDsl
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001!B-\b\u0016\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R(\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u001b\"\u0004\b\u001e\u0010\u001dR(\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006\""}, d2 = {"Lio/ktor/client/plugins/HttpTimeout$HttpTimeoutCapabilityConfiguration;", "", "", "requestTimeoutMillis", "connectTimeoutMillis", "socketTimeoutMillis", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Long;)Ljava/lang/Long;", "Lio/ktor/client/plugins/HttpTimeout;", "a", "()Lio/ktor/client/plugins/HttpTimeout;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/Long;", "_requestTimeoutMillis", "_connectTimeoutMillis", "c", "_socketTimeoutMillis", "d", "()Ljava/lang/Long;", "g", "(Ljava/lang/Long;)V", "f", "e", CmcdData.STREAMING_FORMAT_HLS, "Companion", "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class HttpTimeoutCapabilityConfiguration {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Companion f82800d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final AttributeKey f82801e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f82802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f82803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f82804c;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/HttpTimeout$HttpTimeoutCapabilityConfiguration$Companion;", "", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            private Companion() {
            }
        }

        static {
            f82800d = new Companion(null);
            f82801e = new AttributeKey("TimeoutConfiguration");
        }

        public /* synthetic */ HttpTimeoutCapabilityConfiguration(Long r3, Long r4, Long r5, int r6, DefaultConstructorMarker r7) {
            if ((r6 & 1) == 0) goto L6;
            r3 = null;
        L6:
            if ((r6 & 2) == 0) goto L9;
            r4 = null;
        L9:
            if ((r6 & 4) == 0) goto L11;
            r5 = null;
        L11:
            this(r3, r4, r5);
        }

        private final Long b(Long r5) {
            if (r5 != null) goto L4;
        L8:
            return r5;
        L4:
            if (r5.longValue() > 0) goto L8;
            throw new IllegalArgumentException("Only positive timeout values are allowed, for infinite timeout use HttpTimeout.INFINITE_TIMEOUT_MS");
        }

        public final HttpTimeout a() {
            return new HttpTimeout(d(), c(), e(), null);
        }

        public final Long c() {
            return this.f82803b;
        }

        public final Long d() {
            return this.f82802a;
        }

        public final Long e() {
            return this.f82804c;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L20:
            return false;
        L8:
            if (Intrinsics.c(Reflection.b(HttpTimeoutCapabilityConfiguration.class), Reflection.b(r5.getClass())) == false) goto L20;
            HttpTimeoutCapabilityConfiguration r6 = (HttpTimeoutCapabilityConfiguration) r5;
            if (Intrinsics.c(this.f82802a, r6.f82802a) == true) goto L14;
            return false;
        L14:
            if (Intrinsics.c(this.f82803b, r6.f82803b) == true) goto L17;
            return false;
        L17:
            if (Intrinsics.c(this.f82804c, r6.f82804c) == true) goto L19;
            return false;
        L19:
            return true;
        }

        public final void f(Long r3) {
            this.f82803b = b(r3);
        }

        public final void g(Long r3) {
            this.f82802a = b(r3);
        }

        public final void h(Long r3) {
            this.f82804c = b(r3);
        }

        public int hashCode() {
            Long r3 = this.f82802a;
            int r4 = 0;
            if (r3 == null) goto L5;
            int r5 = r3.hashCode();
        L6:
            int r6 = r5 * 31;
            Long r7 = this.f82803b;
            if (r7 == null) goto L9;
            int r8 = r7.hashCode();
        L10:
            int r9 = (r6 + r8) * 31;
            Long r10 = this.f82804c;
            if (r10 == null) goto L14;
            r4 = r10.hashCode();
        L14:
            return r9 + r4;
        L9:
            r8 = 0;
            goto L10
        L5:
            r5 = 0;
            goto L6
        }

        public HttpTimeoutCapabilityConfiguration(Long r3, Long r4, Long r5) {
            this.f82802a = 0L;
            this.f82803b = 0L;
            this.f82804c = 0L;
            g(r3);
            f(r4);
            h(r5);
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00020\u0004B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\u000b\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lio/ktor/client/plugins/HttpTimeout$Plugin;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/HttpTimeout$HttpTimeoutCapabilityConfiguration;", "Lio/ktor/client/plugins/HttpTimeout;", "Lio/ktor/client/engine/HttpClientEngineCapability;", "<init>", "()V", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "d", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/plugins/HttpTimeout;", "plugin", "Lio/ktor/client/HttpClient;", "scope", "c", "(Lio/ktor/client/plugins/HttpTimeout;Lio/ktor/client/HttpClient;)V", "Lio/ktor/util/AttributeKey;", "key", "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;", "", "INFINITE_TIMEOUT_MS", "J", "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Plugin implements HttpClientPlugin<HttpTimeoutCapabilityConfiguration, HttpTimeout>, HttpClientEngineCapability<HttpTimeoutCapabilityConfiguration> {
        public /* synthetic */ Plugin(DefaultConstructorMarker r3) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public /* bridge */ /* synthetic */ Object a(Function1 r3) {
            return d(r3);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public /* bridge */ /* synthetic */ void b(Object r3, HttpClient r4) {
            c((HttpTimeout) r3, r4);
        }

        public void c(HttpTimeout r5, HttpClient r6) {
            Intrinsics.h(r5, "plugin");
            Intrinsics.h(r6, "scope");
            r6.p().l(HttpRequestPipeline.f83196h.a(), new HttpTimeout$Plugin$install$1(r5, r6, null));
        }

        public HttpTimeout d(Function1 r8) {
            Intrinsics.h(r8, "block");
            Long r3 = null;
            Long r4 = null;
            Long r5 = null;
            HttpTimeoutCapabilityConfiguration r6 = new HttpTimeoutCapabilityConfiguration(r3, r4, r5, 7, null);
            r8.invoke(r6);
            return r6.a();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public AttributeKey getKey() {
            return HttpTimeout.b();
        }

        private Plugin() {
        }
    }

    static {
        f82795d = new Plugin(null);
        f82796e = new AttributeKey("TimeoutPlugin");
    }

    public /* synthetic */ HttpTimeout(Long r3, Long r4, Long r5, DefaultConstructorMarker r6) {
        this(r3, r4, r5);
    }

    public static final /* synthetic */ Long a(HttpTimeout r3) {
        return r3.f82798b;
    }

    public static final /* synthetic */ AttributeKey b() {
        return f82796e;
    }

    public static final /* synthetic */ Long c(HttpTimeout r3) {
        return r3.f82797a;
    }

    public static final /* synthetic */ Long d(HttpTimeout r3) {
        return r3.f82799c;
    }

    public static final /* synthetic */ boolean e(HttpTimeout r3) {
        return r3.f();
    }

    private final boolean f() {
        if (this.f82797a == null) goto L5;
        return true;
    L5:
        if (this.f82798b == null) goto L7;
        return true;
    L7:
        if (this.f82799c != null) goto L14;
        return false;
    L14:
        return true;
    }

    private HttpTimeout(Long r3, Long r4, Long r5) {
        this.f82797a = r3;
        this.f82798b = r4;
        this.f82799c = r5;
    }
}
