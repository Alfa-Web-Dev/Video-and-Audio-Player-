package io.ktor.client;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.util.KtorDsl;
import io.ktor.util.PlatformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@KtorDsl
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005JP\u0010\u000e\u001a\u00020\u000b\"\b\b\u0001\u0010\u0006*\u00020\u0003\"\b\b\u0002\u0010\u0007*\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b2\u0019\b\u0002\u0010\r\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001a\u001a\u00020\u000b2\u000e\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0000H\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u001bR0\u0010 \u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000b0\n0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR5\u0010\"\u001a#\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR,\u0010$\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000b0\n0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fR3\u0010*\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b#\u0010'\"\u0004\b(\u0010)R\"\u00101\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.\"\u0004\b/\u00100R\"\u00104\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010-\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\"\u00106\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010-\u001a\u0004\b%\u0010.\"\u0004\b5\u00100R\"\u00108\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010-\u001a\u0004\b!\u0010.\"\u0004\b7\u00100¨\u00069"}, d2 = {"Lio/ktor/client/HttpClientConfig;", "Lio/ktor/client/engine/HttpClientEngineConfig;", "T", "", "<init>", "()V", "TBuilder", "TPlugin", "Lio/ktor/client/plugins/HttpClientPlugin;", "plugin", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "configure", CmcdData.STREAMING_FORMAT_HLS, "(Lio/ktor/client/plugins/HttpClientPlugin;Lkotlin/jvm/functions/Function1;)V", "", "key", "Lio/ktor/client/HttpClient;", "block", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "client", "g", "(Lio/ktor/client/HttpClient;)V", "other", CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/client/HttpClientConfig;)V", "", "Lio/ktor/util/AttributeKey;", "a", "Ljava/util/Map;", "plugins", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "pluginConfigurations", "c", "customInterceptors", "d", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "setEngineConfig$ktor_client_core", "(Lkotlin/jvm/functions/Function1;)V", "engineConfig", "", "e", "Z", "()Z", CmcdData.STREAM_TYPE_LIVE, "(Z)V", "followRedirects", "f", "setUseDefaultTransformers", "useDefaultTransformers", "setExpectSuccess", "expectSuccess", "setDevelopmentMode", "developmentMode", "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HttpClientConfig<T extends HttpClientEngineConfig> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f82426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f82427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f82428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Function1 f82429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f82430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f82431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f82432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f82433h;

    public HttpClientConfig() {
        this.f82426a = new LinkedHashMap();
        this.f82427b = new LinkedHashMap();
        this.f82428c = new LinkedHashMap();
        this.f82429d = HttpClientConfig$engineConfig$1.f82436i;
        this.f82430e = true;
        this.f82431f = true;
        this.f82433h = PlatformUtils.f83923a.b();
    }

    public static final /* synthetic */ Map a(HttpClientConfig r3) {
        return r3.f82427b;
    }

    public static /* synthetic */ void j(HttpClientConfig r3, HttpClientPlugin r4, Function1 r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L5;
        r5 = HttpClientConfig$install$1.f82437i;
    L5:
        r3.h(r4, r5);
    }

    public final boolean b() {
        return this.f82433h;
    }

    public final Function1 c() {
        return this.f82429d;
    }

    public final boolean d() {
        return this.f82432g;
    }

    public final boolean e() {
        return this.f82430e;
    }

    public final boolean f() {
        return this.f82431f;
    }

    public final void g(HttpClient r3) {
        Intrinsics.h(r3, "client");
        Iterator r4 = this.f82426a.values().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((Function1) r4.next()).invoke(r3);
        goto L4
    L6:
        Iterator r5 = this.f82428c.values().iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        ((Function1) r5.next()).invoke(r3);
        goto L8
    }

    public final void h(final HttpClientPlugin r5, final Function1 r6) {
        Intrinsics.h(r5, "plugin");
        Intrinsics.h(r6, "configure");
        final Function1 r3 = (Function1) this.f82427b.get(r5.getKey());
        this.f82427b.put(r5.getKey(), new HttpClientConfig$install$2(r3, r6));
        if (this.f82426a.containsKey(r5.getKey()) == false) goto L5;
        return;
    L5:
        this.f82426a.put(r5.getKey(), new HttpClientConfig$install$3(r5));
    }

    public final void i(String r3, Function1 r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "block");
        this.f82428c.put(r3, r4);
    }

    public final void k(HttpClientConfig r3) {
        Intrinsics.h(r3, "other");
        this.f82430e = r3.f82430e;
        this.f82431f = r3.f82431f;
        this.f82432g = r3.f82432g;
        this.f82426a.putAll(r3.f82426a);
        this.f82427b.putAll(r3.f82427b);
        this.f82428c.putAll(r3.f82428c);
    }

    public final void l(boolean r3) {
        this.f82430e = r3;
    }
}
