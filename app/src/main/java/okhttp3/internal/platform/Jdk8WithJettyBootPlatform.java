package okhttp3.internal.platform;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001d¨\u0006!"}, d2 = {"Lokhttp3/internal/platform/Jdk8WithJettyBootPlatform;", "Lokhttp3/internal/platform/Platform;", "Ljava/lang/reflect/Method;", "putMethod", "getMethod", "removeMethod", "Ljava/lang/Class;", "clientProviderClass", "serverProviderClass", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/Class;)V", "Ljavax/net/ssl/SSLSocket;", "sslSocket", "", "hostname", "", "Lokhttp3/Protocol;", "protocols", "", "e", "(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljavax/net/ssl/SSLSocket;)V", CmcdData.STREAMING_FORMAT_HLS, "(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;", "d", "Ljava/lang/reflect/Method;", "f", "g", "Ljava/lang/Class;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "AlpnProvider", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Jdk8WithJettyBootPlatform extends Platform {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Companion f97096i = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f97097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f97098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Method f97099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f97100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class f97101h;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J2\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u000f\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lokhttp3/internal/platform/Jdk8WithJettyBootPlatform$AlpnProvider;", "Ljava/lang/reflect/InvocationHandler;", "", "", "protocols", "<init>", "(Ljava/util/List;)V", "", "proxy", "Ljava/lang/reflect/Method;", "method", "", "args", "invoke", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "a", "Ljava/util/List;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", "setUnsupported", "(Z)V", "unsupported", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "setSelected", "(Ljava/lang/String;)V", "selected", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class AlpnProvider implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f97102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f97103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f97104c;

        public AlpnProvider(List r3) {
            Intrinsics.h(r3, "protocols");
            this.f97102a = r3;
        }

        public final String a() {
            return this.f97104c;
        }

        public final boolean b() {
            return this.f97103b;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object r7, Method r8, Object[] r9) {
            Intrinsics.h(r7, "proxy");
            Intrinsics.h(r8, "method");
            if (r9 != null) goto L5;
            r9 = new Object[0];
        L5:
            String r3 = r8.getName();
            Class<?> r4 = r8.getReturnType();
            if (Intrinsics.c(r3, "supports") == false) goto L12;
            if (Intrinsics.c(Boolean.TYPE, r4) == false) goto L12;
            return Boolean.TRUE;
        L12:
            if (Intrinsics.c(r3, "unsupported") == false) goto L18;
            if (Intrinsics.c(Void.TYPE, r4) == false) goto L18;
            this.f97103b = true;
            return null;
        L18:
            if (Intrinsics.c(r3, "protocols") == false) goto L24;
            if (r9.length != 0) goto L24;
            return this.f97102a;
        L24:
            if (Intrinsics.c(r3, "selectProtocol") == true) goto L28;
            if (Intrinsics.c(r3, "select") == true) goto L28;
        L45:
            if (Intrinsics.c(r3, "protocolSelected") == true) goto L49;
            if (Intrinsics.c(r3, "selected") == true) goto L49;
        L53:
            return r8.invoke(this, Arrays.copyOf(r9, r9.length));
        L49:
            if (r9.length != 1) goto L53;
            Object r10 = r9[0];
            Intrinsics.f(r10, "null cannot be cast to non-null type kotlin.String");
            this.f97104c = (String) r10;
            return null;
        L28:
            if (Intrinsics.c(String.class, r4) == false) goto L45;
            if (r9.length != 1) goto L45;
            Object r5 = r9[0];
            if ((r5 instanceof List) == false) goto L45;
            Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List r6 = (List) r5;
            int r11 = r6.size();
            if (r11 < 0) goto L42;
            int r12 = 0;
        L36:
            Object r13 = r6.get(r12);
            Intrinsics.f(r13, "null cannot be cast to non-null type kotlin.String");
            String r14 = (String) r13;
            if (this.f97102a.contains(r14) == true) goto L38;
            if (r12 == r11) goto L42;
            r12 = r12 + 1;
            goto L36
        L38:
            this.f97104c = r14;
            return r14;
        L42:
            String r15 = (String) this.f97102a.get(0);
            this.f97104c = r15;
            return r15;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/internal/platform/Jdk8WithJettyBootPlatform$Companion;", "", "<init>", "()V", "Lokhttp3/internal/platform/Platform;", "a", "()Lokhttp3/internal/platform/Platform;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Platform a() {
            String r3 = System.getProperty("java.specification.version", "unknown");
            Intrinsics.g(r3, "jvmVersion");     // Catch: NumberFormatException -> L11
            if (Integer.parseInt(r3) < 9) goto L12;
            return null;
        L12:
            Class<?> r4 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);     // Catch: Throwable -> L10
            Class<?> r5 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);     // Catch: Throwable -> L10
            Class<?> r11 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);     // Catch: Throwable -> L10
            Class<?> r12 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);     // Catch: Throwable -> L10
            Method r8 = r4.getMethod("put", new Class[]{SSLSocket.class, r5});     // Catch: Throwable -> L10
            Method r9 = r4.getMethod("get", new Class[]{SSLSocket.class});     // Catch: Throwable -> L10
            Method r10 = r4.getMethod("remove", new Class[]{SSLSocket.class});     // Catch: Throwable -> L10
            Intrinsics.g(r8, "putMethod");     // Catch: Throwable -> L10
            Intrinsics.g(r9, "getMethod");     // Catch: Throwable -> L10
            Intrinsics.g(r10, "removeMethod");     // Catch: Throwable -> L10
            Intrinsics.g(r11, "clientProviderClass");     // Catch: Throwable -> L10
            Intrinsics.g(r12, "serverProviderClass");     // Catch: Throwable -> L10
            return new Jdk8WithJettyBootPlatform(r8, r9, r10, r11, r12);
        L10:
            return null;
        }

        private Companion() {
        }
    }

    static {
        f97096i = new Companion(null);
    }

    public Jdk8WithJettyBootPlatform(Method r3, Method r4, Method r5, Class r6, Class r7) {
        Intrinsics.h(r3, "putMethod");
        Intrinsics.h(r4, "getMethod");
        Intrinsics.h(r5, "removeMethod");
        Intrinsics.h(r6, "clientProviderClass");
        Intrinsics.h(r7, "serverProviderClass");
        this.f97097d = r3;
        this.f97098e = r4;
        this.f97099f = r5;
        this.f97100g = r6;
        this.f97101h = r7;
    }

    @Override // okhttp3.internal.platform.Platform
    public void b(SSLSocket r4) {
        Intrinsics.h(r4, "sslSocket");
        this.f97099f.invoke(null, new Object[]{r4});     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L7
        return;
    L7:
        e = move-exception;
        throw new AssertionError("failed to remove ALPN", e);
    L5:
        e = move-exception;
        throw new AssertionError("failed to remove ALPN", e);
    }

    @Override // okhttp3.internal.platform.Platform
    public void e(SSLSocket r4, String r5, List r6) {
        Intrinsics.h(r4, "sslSocket");
        Intrinsics.h(r6, "protocols");
        List r7 = Platform.f97110a.b(r6);
        Object r8 = Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.f97100g, this.f97101h}, new AlpnProvider(r7));     // Catch: IllegalAccessException -> L5 InvocationTargetException -> L7
        this.f97097d.invoke(null, new Object[]{r4, r8});     // Catch: IllegalAccessException -> L5 InvocationTargetException -> L7
        return;
    L5:
        e = move-exception;
        throw new AssertionError("failed to set ALPN", e);
    L7:
        e = move-exception;
        throw new AssertionError("failed to set ALPN", e);
    }

    @Override // okhttp3.internal.platform.Platform
    public String h(SSLSocket r10) {
        Intrinsics.h(r10, "sslSocket");
        InvocationHandler r11 = Proxy.getInvocationHandler(this.f97098e.invoke(null, new Object[]{r10}));     // Catch: IllegalAccessException -> L9 InvocationTargetException -> L11
        Intrinsics.f(r11, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");     // Catch: IllegalAccessException -> L9 InvocationTargetException -> L11
        AlpnProvider r12 = (AlpnProvider) r11;     // Catch: IllegalAccessException -> L9 InvocationTargetException -> L11
        if (r12.b() == true) goto L14;
        if (r12.a() != null) goto L14;
        Platform.l(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);     // Catch: IllegalAccessException -> L9 InvocationTargetException -> L11
        return null;
    L14:
        if (r12.b() == false) goto L17;
        return null;
    L17:
        return r12.a();
    L9:
        e = move-exception;
        throw new AssertionError("failed to get ALPN selected protocol", e);
    L11:
        e = move-exception;
        throw new AssertionError("failed to get ALPN selected protocol", e);
    }
}
