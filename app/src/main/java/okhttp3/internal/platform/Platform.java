package okhttp3.internal.platform;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.integrity.IntegrityManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.platform.android.AndroidLog;
import okhttp3.internal.tls.BasicCertificateChainCleaner;
import okhttp3.internal.tls.BasicTrustRootIndex;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;
import okio.Buffer;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 =2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ4\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0011\u0010\u0013\u001a\r\u0012\t\u0012\u00070\u0011¢\u0006\u0002\b\u00120\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010!\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J-\u0010'\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\u001f2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u0004\u0018\u00010\u00012\u0006\u0010,\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002092\u0006\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0004H\u0016¢\u0006\u0004\b<\u0010\u0006¨\u0006?"}, d2 = {"Lokhttp3/internal/platform/Platform;", "", "<init>", "()V", "", "g", "()Ljava/lang/String;", "Ljavax/net/ssl/SSLContext;", "n", "()Ljavax/net/ssl/SSLContext;", "Ljavax/net/ssl/X509TrustManager;", "p", "()Ljavax/net/ssl/X509TrustManager;", "Ljavax/net/ssl/SSLSocket;", "sslSocket", "hostname", "", "Lokhttp3/Protocol;", "Lkotlin/jvm/JvmSuppressWildcards;", "protocols", "", "e", "(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljavax/net/ssl/SSLSocket;)V", CmcdData.STREAMING_FORMAT_HLS, "(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;", "Ljava/net/Socket;", "socket", "Ljava/net/InetSocketAddress;", IntegrityManager.INTEGRITY_TYPE_ADDRESS, "", "connectTimeout", "f", "(Ljava/net/Socket;Ljava/net/InetSocketAddress;I)V", PglCryptUtils.KEY_MESSAGE, "level", "", "t", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;ILjava/lang/Throwable;)V", "", "j", "(Ljava/lang/String;)Z", "closer", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Ljava/lang/Object;", "stackTrace", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/Object;)V", "trustManager", "Lokhttp3/internal/tls/CertificateChainCleaner;", "c", "(Ljavax/net/ssl/X509TrustManager;)Lokhttp3/internal/tls/CertificateChainCleaner;", "Lokhttp3/internal/tls/TrustRootIndex;", "d", "(Ljavax/net/ssl/X509TrustManager;)Lokhttp3/internal/tls/TrustRootIndex;", "Ljavax/net/ssl/SSLSocketFactory;", "o", "(Ljavax/net/ssl/X509TrustManager;)Ljavax/net/ssl/SSLSocketFactory;", InAppPurchaseConstants.METHOD_TO_STRING, "a", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class Platform {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f97110a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Platform f97111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f97112c = null;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\u0006J!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u001c\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001fR\u001c\u0010#\u001a\n \"*\u0004\u0018\u00010!0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lokhttp3/internal/platform/Platform$Companion;", "", "<init>", "()V", "Lokhttp3/internal/platform/Platform;", "f", "()Lokhttp3/internal/platform/Platform;", "d", "e", "g", "", "Lokhttp3/Protocol;", "protocols", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)Ljava/util/List;", "", "c", "(Ljava/util/List;)[B", "", "j", "()Z", "isConscryptPreferred", CampaignEx.JSON_KEY_AD_K, "isOpenJSSEPreferred", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "isBouncyCastlePreferred", CmcdData.STREAMING_FORMAT_HLS, "isAndroid", "", "INFO", "I", "WARN", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "logger", "Ljava/util/logging/Logger;", "platform", "Lokhttp3/internal/platform/Platform;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ Platform a(Companion r3) {
            return r3.f();
        }

        private final Platform d() {
            AndroidLog.f97117a.b();
            Platform r3 = Android10Platform.f97080e.a();
            if (r3 != null) goto L6;
            Platform r4 = AndroidPlatform.f97083f.a();
            Intrinsics.e(r4);
            return r4;
        L6:
            return r3;
        }

        private final Platform e() {
            if (j() == false) goto L8;
            ConscryptPlatform r3 = ConscryptPlatform.f97092e.b();
            if (r3 == null) goto L8;
            return r3;
        L8:
            if (i() == false) goto L13;
            BouncyCastlePlatform r4 = BouncyCastlePlatform.f97089e.a();
            if (r4 == null) goto L13;
            return r4;
        L13:
            if (k() == false) goto L17;
            OpenJSSEPlatform r5 = OpenJSSEPlatform.f97107e.a();
            if (r5 == null) goto L17;
            return r5;
        L17:
            Jdk9Platform r6 = Jdk9Platform.f97105d.a();
            if (r6 == null) goto L20;
            return r6;
        L20:
            Platform r7 = Jdk8WithJettyBootPlatform.f97096i.a();
            if (r7 == null) goto L24;
            return r7;
        L24:
            return new Platform();
        }

        private final Platform f() {
            if (h() == false) goto L7;
            return d();
        L7:
            return e();
        }

        private final boolean i() {
            return Intrinsics.c("BC", Security.getProviders()[0].getName());
        }

        private final boolean j() {
            return Intrinsics.c("Conscrypt", Security.getProviders()[0].getName());
        }

        private final boolean k() {
            return Intrinsics.c("OpenJSSE", Security.getProviders()[0].getName());
        }

        public final List b(List r5) {
            Intrinsics.h(r5, "protocols");
            ArrayList r3 = new ArrayList();
            Iterator r6 = r5.iterator();
        L4:
            if (r6.hasNext() == false) goto L8;
            Object r4 = r6.next();
            if (((Protocol) r4) == Protocol.f96518c) goto L4;
            r3.add(r4);
            goto L4
        L8:
            ArrayList r7 = new ArrayList(CollectionsKt.y(r3, 10));
            Iterator r8 = r3.iterator();
        L10:
            if (r8.hasNext() == false) goto L12;
            r7.add(((Protocol) r8.next()).toString());
            goto L10
        L12:
            return r7;
        }

        public final byte[] c(List r4) {
            Intrinsics.h(r4, "protocols");
            Buffer r3 = new Buffer();
            Iterator r5 = b(r4).iterator();
        L4:
            if (r5.hasNext() == false) goto L7;
            String r6 = (String) r5.next();
            r3.M0(r6.length());
            r3.c1(r6);
            goto L4
        L7:
            return r3.G();
        }

        public final Platform g() {
            return Platform.a();
        }

        public final boolean h() {
            return Intrinsics.c("Dalvik", System.getProperty("java.vm.name"));
        }

        private Companion() {
        }
    }

    static {
        Companion r3 = new Companion(null);
        f97110a = r3;
        f97111b = Companion.a(r3);
        f97112c = Logger.getLogger(OkHttpClient.class.getName());
    }

    public Platform() {
    }

    public static final /* synthetic */ Platform a() {
        return f97111b;
    }

    public static /* synthetic */ void l(Platform r3, String r4, int r5, Throwable r6, int r7, Object r8) {
        if (r8 != null) goto L12;
        if ((r7 & 2) == 0) goto L7;
        r5 = 4;
    L7:
        if ((r7 & 4) == 0) goto L9;
        r6 = null;
    L9:
        r3.k(r4, r5, r6);
        return;
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
    }

    public void b(SSLSocket r3) {
        Intrinsics.h(r3, "sslSocket");
    }

    public CertificateChainCleaner c(X509TrustManager r3) {
        Intrinsics.h(r3, "trustManager");
        return new BasicCertificateChainCleaner(d(r3));
    }

    public TrustRootIndex d(X509TrustManager r3) {
        Intrinsics.h(r3, "trustManager");
        X509Certificate[] r4 = r3.getAcceptedIssuers();
        Intrinsics.g(r4, "trustManager.acceptedIssuers");
        return new BasicTrustRootIndex((X509Certificate[]) Arrays.copyOf(r4, r4.length));
    }

    public void e(SSLSocket r3, String r4, List r5) {
        Intrinsics.h(r3, "sslSocket");
        Intrinsics.h(r5, "protocols");
    }

    public void f(Socket r3, InetSocketAddress r4, int r5) {
        Intrinsics.h(r3, "socket");
        Intrinsics.h(r4, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        r3.connect(r4, r5);
    }

    public final String g() {
        return "OkHttp";
    }

    public String h(SSLSocket r3) {
        Intrinsics.h(r3, "sslSocket");
        return null;
    }

    public Object i(String r3) {
        Intrinsics.h(r3, "closer");
        if (f97112c.isLoggable(Level.FINE) == true) goto L5;
        return null;
    L5:
        return new Throwable(r3);
    }

    public boolean j(String r3) {
        Intrinsics.h(r3, "hostname");
        return true;
    }

    public void k(String r3, int r4, Throwable r5) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        if (r4 != 5) goto L5;
        Level r6 = Level.WARNING;
    L6:
        f97112c.log(r6, r3, r5);
        return;
    L5:
        r6 = Level.INFO;
        goto L6
    }

    public void m(String r3, Object r4) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        if (r4 != null) goto L5;
        r3 = r3 + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
    L5:
        k(r3, 5, (Throwable) r4);
    }

    public SSLContext n() {
        SSLContext r3 = SSLContext.getInstance("TLS");
        Intrinsics.g(r3, "getInstance(\"TLS\")");
        return r3;
    }

    public SSLSocketFactory o(X509TrustManager r4) {
        Intrinsics.h(r4, "trustManager");
        SSLContext r3 = n();     // Catch: GeneralSecurityException -> L5
        r3.init(null, new TrustManager[]{r4}, null);     // Catch: GeneralSecurityException -> L5
        SSLSocketFactory r5 = r3.getSocketFactory();     // Catch: GeneralSecurityException -> L5
        Intrinsics.g(r5, "newSSLContext().apply {\n…ll)\n      }.socketFactory");     // Catch: GeneralSecurityException -> L5
        return r5;
    L5:
        e = move-exception;
        throw new AssertionError("No System TLS: " + e, e);
    }

    public X509TrustManager p() {
        TrustManagerFactory r3 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        r3.init(null);
        TrustManager[] r4 = r3.getTrustManagers();
        Intrinsics.e(r4);
        if (r4.length != 1) goto L8;
        TrustManager r5 = r4[0];
        if ((r5 instanceof X509TrustManager) == false) goto L8;
        Intrinsics.f(r5, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        return (X509TrustManager) r5;
    L8:
        StringBuilder r6 = new StringBuilder();
        r6.append("Unexpected default trust managers: ");
        String r7 = Arrays.toString(r4);
        Intrinsics.g(r7, "toString(this)");
        r6.append(r7);
        throw new IllegalStateException(r6.toString().toString());
    }

    public String toString() {
        String r3 = getClass().getSimpleName();
        Intrinsics.g(r3, "javaClass.simpleName");
        return r3;
    }
}
