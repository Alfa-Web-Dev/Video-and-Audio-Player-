package io.ktor.client.plugins;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.util.AttributeKey;
import io.ktor.util.KtorDsl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \b2\u00020\u0001:\u0002\n\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lio/ktor/client/plugins/UserAgent;", "", "", "agent", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "Config", "Plugin", "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserAgent {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Plugin f82818b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AttributeKey f82819c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f82820a;

    @KtorDsl
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\n"}, d2 = {"Lio/ktor/client/plugins/UserAgent$Config;", "", "", "agent", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Config {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f82821a;

        public Config(String r3) {
            Intrinsics.h(r3, "agent");
            this.f82821a = r3;
        }

        public final String a() {
            return this.f82821a;
        }

        public final void b(String r3) {
            Intrinsics.h(r3, "<set-?>");
            this.f82821a = r3;
        }

        public /* synthetic */ Config(String r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L5;
            r3 = "Ktor http-client";
        L5:
            this(r3);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lio/ktor/client/plugins/UserAgent$Plugin;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/UserAgent$Config;", "Lio/ktor/client/plugins/UserAgent;", "<init>", "()V", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "d", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/plugins/UserAgent;", "plugin", "Lio/ktor/client/HttpClient;", "scope", "c", "(Lio/ktor/client/plugins/UserAgent;Lio/ktor/client/HttpClient;)V", "Lio/ktor/util/AttributeKey;", "key", "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;", "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Plugin implements HttpClientPlugin<Config, UserAgent> {
        public /* synthetic */ Plugin(DefaultConstructorMarker r3) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public /* bridge */ /* synthetic */ Object a(Function1 r3) {
            return d(r3);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public /* bridge */ /* synthetic */ void b(Object r3, HttpClient r4) {
            c((UserAgent) r3, r4);
        }

        public void c(UserAgent r4, HttpClient r5) {
            Intrinsics.h(r4, "plugin");
            Intrinsics.h(r5, "scope");
            r5.p().l(HttpRequestPipeline.f83196h.d(), new UserAgent$Plugin$install$1(r4, null));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public UserAgent d(Function1 r5) {
            Intrinsics.h(r5, "block");
            String r3 = null;
            Config r4 = new Config(r3, 1, 0 == true ? 1 : 0);
            r5.invoke(r4);
            return new UserAgent(r4.a(), 0 == true ? 1 : 0);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public AttributeKey getKey() {
            return UserAgent.a();
        }

        private Plugin() {
        }
    }

    static {
        f82818b = new Plugin(null);
        f82819c = new AttributeKey("UserAgent");
    }

    public /* synthetic */ UserAgent(String r3, DefaultConstructorMarker r4) {
        this(r3);
    }

    public static final /* synthetic */ AttributeKey a() {
        return f82819c;
    }

    public final String b() {
        return this.f82820a;
    }

    private UserAgent(String r3) {
        this.f82820a = r3;
    }
}
