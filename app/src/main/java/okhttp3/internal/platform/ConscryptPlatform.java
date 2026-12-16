package okhttp3.internal.platform;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.conscrypt.Conscrypt;
import org.conscrypt.ConscryptHostnameVerifier;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0002\u001f B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ4\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0011\u0010\u0011\u001a\r\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u00100\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lokhttp3/internal/platform/ConscryptPlatform;", "Lokhttp3/internal/platform/Platform;", "<init>", "()V", "Ljavax/net/ssl/SSLContext;", "n", "()Ljavax/net/ssl/SSLContext;", "Ljavax/net/ssl/X509TrustManager;", "p", "()Ljavax/net/ssl/X509TrustManager;", "Ljavax/net/ssl/SSLSocket;", "sslSocket", "", "hostname", "", "Lokhttp3/Protocol;", "Lkotlin/jvm/JvmSuppressWildcards;", "protocols", "", "e", "(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V", CmcdData.STREAMING_FORMAT_HLS, "(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;", "trustManager", "Ljavax/net/ssl/SSLSocketFactory;", "o", "(Ljavax/net/ssl/X509TrustManager;)Ljavax/net/ssl/SSLSocketFactory;", "Ljava/security/Provider;", "d", "Ljava/security/Provider;", "provider", "Companion", "DisabledHostnameVerifier", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class ConscryptPlatform extends Platform {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f97092e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f97093f = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f97094d;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/platform/ConscryptPlatform$Companion;", "", "<init>", "()V", "Lokhttp3/internal/platform/ConscryptPlatform;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lokhttp3/internal/platform/ConscryptPlatform;", "", "major", "minor", "patch", "", "a", "(III)Z", "isSupported", "Z", "c", "()Z", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final boolean a(int r5, int r6, int r7) {
            Conscrypt.Version r3 = Conscrypt.version();
            if (r3.major() == r5) goto L9;
            if (r3.major() <= r5) goto L7;
            return true;
        L7:
            return false;
        L9:
            if (r3.minor() == r6) goto L15;
            if (r3.minor() <= r6) goto L13;
            return true;
        L13:
            return false;
        L15:
            if (r3.patch() < r7) goto L17;
            return true;
        L17:
            return false;
        }

        public final ConscryptPlatform b() {
            DefaultConstructorMarker r3 = null;
            if (c() == true) goto L5;
            return null;
        L5:
            return new ConscryptPlatform(r3);
        }

        public final boolean c() {
            return ConscryptPlatform.q();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lokhttp3/internal/platform/ConscryptPlatform$DisabledHostnameVerifier;", "Lorg/conscrypt/ConscryptHostnameVerifier;", "<init>", "()V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class DisabledHostnameVerifier implements ConscryptHostnameVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final DisabledHostnameVerifier f97095a = null;

        static {
            f97095a = new DisabledHostnameVerifier();
        }

        private DisabledHostnameVerifier() {
        }
    }

    static {
        Companion r3 = new Companion(null);
        f97092e = r3;
        boolean r4 = false;
        Class.forName("org.conscrypt.Conscrypt$Version", false, r3.getClass().getClassLoader());     // Catch: Throwable -> L10
        if (Conscrypt.isAvailable() == false) goto L8;
        if (r3.a(2, 1, 0) == false) goto L8;
        r4 = true;
    L8:
        f97093f = r4;
    }

    public /* synthetic */ ConscryptPlatform(DefaultConstructorMarker r3) {
        this();
    }

    public static final /* synthetic */ boolean q() {
        return f97093f;
    }

    @Override // okhttp3.internal.platform.Platform
    public void e(SSLSocket r3, String r4, List r5) {
        Intrinsics.h(r3, "sslSocket");
        Intrinsics.h(r5, "protocols");
        if (Conscrypt.isConscrypt(r3) == false) goto L6;
        Conscrypt.setUseSessionTickets(r3, true);
        Conscrypt.setApplicationProtocols(r3, (String[]) Platform.f97110a.b(r5).toArray(new String[0]));
        return;
    L6:
        super.e(r3, r4, r5);
    }

    @Override // okhttp3.internal.platform.Platform
    public String h(SSLSocket r3) {
        Intrinsics.h(r3, "sslSocket");
        if (Conscrypt.isConscrypt(r3) == false) goto L7;
        return Conscrypt.getApplicationProtocol(r3);
    L7:
        return super.h(r3);
    }

    @Override // okhttp3.internal.platform.Platform
    public SSLContext n() {
        SSLContext r3 = SSLContext.getInstance("TLS", this.f97094d);
        Intrinsics.g(r3, "getInstance(\"TLS\", provider)");
        return r3;
    }

    @Override // okhttp3.internal.platform.Platform
    public SSLSocketFactory o(X509TrustManager r4) {
        Intrinsics.h(r4, "trustManager");
        SSLContext r3 = n();
        r3.init(null, new TrustManager[]{r4}, null);
        SSLSocketFactory r5 = r3.getSocketFactory();
        Intrinsics.g(r5, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return r5;
    }

    @Override // okhttp3.internal.platform.Platform
    public X509TrustManager p() {
        TrustManagerFactory r3 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        r3.init(null);
        TrustManager[] r4 = r3.getTrustManagers();
        Intrinsics.e(r4);
        if (r4.length != 1) goto L8;
        TrustManager r5 = r4[0];
        if ((r5 instanceof X509TrustManager) == false) goto L8;
        Intrinsics.f(r5, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        X509TrustManager r6 = (X509TrustManager) r5;
        Conscrypt.setHostnameVerifier(r6, DisabledHostnameVerifier.f97095a);
        return r6;
    L8:
        StringBuilder r7 = new StringBuilder();
        r7.append("Unexpected default trust managers: ");
        String r8 = Arrays.toString(r4);
        Intrinsics.g(r8, "toString(this)");
        r7.append(r8);
        throw new IllegalStateException(r7.toString().toString());
    }

    private ConscryptPlatform() {
        Provider r3 = Conscrypt.newProvider();
        Intrinsics.g(r3, "newProvider()");
        this.f97094d = r3;
    }
}
