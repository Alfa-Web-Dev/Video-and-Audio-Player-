package okhttp3.internal.platform;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ4\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0011\u0010\u0011\u001a\r\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u00100\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lokhttp3/internal/platform/BouncyCastlePlatform;", "Lokhttp3/internal/platform/Platform;", "<init>", "()V", "Ljavax/net/ssl/SSLContext;", "n", "()Ljavax/net/ssl/SSLContext;", "Ljavax/net/ssl/X509TrustManager;", "p", "()Ljavax/net/ssl/X509TrustManager;", "Ljavax/net/ssl/SSLSocket;", "sslSocket", "", "hostname", "", "Lokhttp3/Protocol;", "Lkotlin/jvm/JvmSuppressWildcards;", "protocols", "", "e", "(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V", CmcdData.STREAMING_FORMAT_HLS, "(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;", "Ljava/security/Provider;", "d", "Ljava/security/Provider;", "provider", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class BouncyCastlePlatform extends Platform {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f97089e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f97090f = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f97091d;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lokhttp3/internal/platform/BouncyCastlePlatform$Companion;", "", "<init>", "()V", "Lokhttp3/internal/platform/BouncyCastlePlatform;", "a", "()Lokhttp3/internal/platform/BouncyCastlePlatform;", "", "isSupported", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final BouncyCastlePlatform a() {
            DefaultConstructorMarker r3 = null;
            if (b() == true) goto L5;
            return null;
        L5:
            return new BouncyCastlePlatform(r3);
        }

        public final boolean b() {
            return BouncyCastlePlatform.q();
        }

        private Companion() {
        }
    }

    static {
        Companion r3 = new Companion(null);
        f97089e = r3;
        boolean r4 = false;
        Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, r3.getClass().getClassLoader());     // Catch: ClassNotFoundException -> L7
        r4 = true;
    L5:
        f97090f = r4;
    }

    public /* synthetic */ BouncyCastlePlatform(DefaultConstructorMarker r3) {
        this();
    }

    public static final /* synthetic */ boolean q() {
        return f97090f;
    }

    @Override // okhttp3.internal.platform.Platform
    public void e(SSLSocket r3, String r4, List r5) {
        Intrinsics.h(r3, "sslSocket");
        Intrinsics.h(r5, "protocols");
        super.e(r3, r4, r5);
    }

    @Override // okhttp3.internal.platform.Platform
    public String h(SSLSocket r3) {
        Intrinsics.h(r3, "sslSocket");
        return super.h(r3);
    }

    @Override // okhttp3.internal.platform.Platform
    public SSLContext n() {
        SSLContext r3 = SSLContext.getInstance("TLS", this.f97091d);
        Intrinsics.g(r3, "getInstance(\"TLS\", provider)");
        return r3;
    }

    @Override // okhttp3.internal.platform.Platform
    public X509TrustManager p() {
        TrustManagerFactory r3 = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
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

    private BouncyCastlePlatform() {
        this.f97091d = new BouncyCastleJsseProvider();
    }
}
