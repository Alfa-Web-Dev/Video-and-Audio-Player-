package okhttp3;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0002-.B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010$R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\u0019\u0010)\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8G¢\u0006\u0006\u001a\u0004\b%\u0010(R\u0019\u0010,\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010&8G¢\u0006\u0006\u001a\u0004\b+\u0010(¨\u0006/"}, d2 = {"Lokhttp3/ConnectionSpec;", "", "", "isTls", "supportsTlsExtensions", "", "", "cipherSuitesAsString", "tlsVersionsAsString", "<init>", "(ZZ[Ljava/lang/String;[Ljava/lang/String;)V", "Ljavax/net/ssl/SSLSocket;", "sslSocket", "isFallback", "g", "(Ljavax/net/ssl/SSLSocket;Z)Lokhttp3/ConnectionSpec;", "", "c", "(Ljavax/net/ssl/SSLSocket;Z)V", "socket", "e", "(Ljavax/net/ssl/SSLSocket;)Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Z", "f", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CmcdData.STREAMING_FORMAT_HLS, "[Ljava/lang/String;", "d", "", "Lokhttp3/CipherSuite;", "()Ljava/util/List;", "cipherSuites", "Lokhttp3/TlsVersion;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "tlsVersions", "Builder", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class ConnectionSpec {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f96340e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final CipherSuite[] f96341f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final CipherSuite[] f96342g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ConnectionSpec f96343h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ConnectionSpec f96344i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ConnectionSpec f96345j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ConnectionSpec f96346k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f96347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f96348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f96349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f96350d;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ!\u0010\f\u001a\u00020\u00002\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u00002\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\t\"\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\t\"\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\t\"\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0010J\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0005R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\"\u0010\u0016\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010\u0005¨\u0006("}, d2 = {"Lokhttp3/ConnectionSpec$Builder;", "", "", "tls", "<init>", "(Z)V", "Lokhttp3/ConnectionSpec;", "connectionSpec", "(Lokhttp3/ConnectionSpec;)V", "", "Lokhttp3/CipherSuite;", "cipherSuites", "c", "([Lokhttp3/CipherSuite;)Lokhttp3/ConnectionSpec$Builder;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([Ljava/lang/String;)Lokhttp3/ConnectionSpec$Builder;", "Lokhttp3/TlsVersion;", "tlsVersions", "f", "([Lokhttp3/TlsVersion;)Lokhttp3/ConnectionSpec$Builder;", "e", "supportsTlsExtensions", "d", "(Z)Lokhttp3/ConnectionSpec$Builder;", "a", "()Lokhttp3/ConnectionSpec;", "Z", "getTls$okhttp", "()Z", "setTls$okhttp", "[Ljava/lang/String;", "getCipherSuites$okhttp", "()[Ljava/lang/String;", "setCipherSuites$okhttp", "([Ljava/lang/String;)V", "getTlsVersions$okhttp", "setTlsVersions$okhttp", "getSupportsTlsExtensions$okhttp", "setSupportsTlsExtensions$okhttp", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f96351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String[] f96352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String[] f96353c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f96354d;

        public Builder(boolean r3) {
            this.f96351a = r3;
        }

        public final ConnectionSpec a() {
            return new ConnectionSpec(this.f96351a, this.f96354d, this.f96352b, this.f96353c);
        }

        public final Builder b(String... r3) {
            Intrinsics.h(r3, "cipherSuites");
            if (this.f96351a == false) goto L14;
            if (r3.length != 0) goto L7;
            boolean r4 = true;
        L8:
            if (r4 == true) goto L12;
            this.f96352b = (String[]) r3.clone();
            return this;
        L12:
            throw new IllegalArgumentException("At least one cipher suite is required");
        L7:
            r4 = false;
            goto L8
        L14:
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }

        public final Builder c(CipherSuite... r6) {
            Intrinsics.h(r6, "cipherSuites");
            if (this.f96351a == false) goto L10;
            ArrayList r3 = new ArrayList(r6.length);
            int r4 = r6.length;
            int r5 = 0;
        L5:
            if (r5 >= r4) goto L7;
            r3.add(r6[r5].c());
            r5 = r5 + 1;
            goto L5
        L7:
            String[] r7 = (String[]) r3.toArray(new String[0]);
            return b((String[]) Arrays.copyOf(r7, r7.length));
        L10:
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }

        public final Builder d(boolean r3) {
            if (this.f96351a == false) goto L7;
            this.f96354d = r3;
            return this;
        L7:
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }

        public final Builder e(String... r3) {
            Intrinsics.h(r3, "tlsVersions");
            if (this.f96351a == false) goto L14;
            if (r3.length != 0) goto L7;
            boolean r4 = true;
        L8:
            if (r4 == true) goto L12;
            this.f96353c = (String[]) r3.clone();
            return this;
        L12:
            throw new IllegalArgumentException("At least one TLS version is required");
        L7:
            r4 = false;
            goto L8
        L14:
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }

        public final Builder f(TlsVersion... r6) {
            Intrinsics.h(r6, "tlsVersions");
            if (this.f96351a == false) goto L10;
            ArrayList r3 = new ArrayList(r6.length);
            int r4 = r6.length;
            int r5 = 0;
        L5:
            if (r5 >= r4) goto L7;
            r3.add(r6[r5].h());
            r5 = r5 + 1;
            goto L5
        L7:
            String[] r7 = (String[]) r3.toArray(new String[0]);
            return e((String[]) Arrays.copyOf(r7, r7.length));
        L10:
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }

        public Builder(ConnectionSpec r3) {
            Intrinsics.h(r3, "connectionSpec");
            this.f96351a = r3.f();
            this.f96352b = ConnectionSpec.a(r3);
            this.f96353c = ConnectionSpec.b(r3);
            this.f96354d = r3.h();
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lokhttp3/ConnectionSpec$Companion;", "", "()V", "APPROVED_CIPHER_SUITES", "", "Lokhttp3/CipherSuite;", "[Lokhttp3/CipherSuite;", "CLEARTEXT", "Lokhttp3/ConnectionSpec;", "COMPATIBLE_TLS", "MODERN_TLS", "RESTRICTED_CIPHER_SUITES", "RESTRICTED_TLS", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f96340e = new Companion(null);
        CipherSuite r3 = CipherSuite.f96311o1;
        CipherSuite r4 = CipherSuite.f96314p1;
        CipherSuite r5 = CipherSuite.f96317q1;
        CipherSuite r6 = CipherSuite.f96269a1;
        CipherSuite r7 = CipherSuite.f96281e1;
        CipherSuite r8 = CipherSuite.f96272b1;
        CipherSuite r9 = CipherSuite.f96284f1;
        CipherSuite r10 = CipherSuite.f96302l1;
        CipherSuite r11 = CipherSuite.f96299k1;
        CipherSuite[] r12 = {r3, r4, r5, r6, r7, r8, r9, r10, r11};
        f96341f = r12;
        CipherSuite[] r13 = {r3, r4, r5, r6, r7, r8, r9, r10, r11, CipherSuite.L0, CipherSuite.M0, CipherSuite.f96295j0, CipherSuite.f96298k0, CipherSuite.H, CipherSuite.L, CipherSuite.f96300l};
        f96342g = r13;
        Builder r14 = new Builder(true).c((CipherSuite[]) Arrays.copyOf(r12, r12.length));
        TlsVersion r15 = TlsVersion.f96583c;
        TlsVersion r16 = TlsVersion.f96584d;
        f96343h = r14.f(new TlsVersion[]{r15, r16}).d(true).a();
        f96344i = new Builder(true).c((CipherSuite[]) Arrays.copyOf(r13, r13.length)).f(new TlsVersion[]{r15, r16}).d(true).a();
        f96345j = new Builder(true).c((CipherSuite[]) Arrays.copyOf(r13, r13.length)).f(new TlsVersion[]{r15, r16, TlsVersion.f96585e, TlsVersion.f96586f}).d(true).a();
        f96346k = new Builder(false).a();
    }

    public ConnectionSpec(boolean r3, boolean r4, String[] r5, String[] r6) {
        this.f96347a = r3;
        this.f96348b = r4;
        this.f96349c = r5;
        this.f96350d = r6;
    }

    public static final /* synthetic */ String[] a(ConnectionSpec r3) {
        return r3.f96349c;
    }

    public static final /* synthetic */ String[] b(ConnectionSpec r3) {
        return r3.f96350d;
    }

    private final ConnectionSpec g(SSLSocket r5, boolean r6) {
        if (this.f96349c == null) goto L5;
        String[] r3 = r5.getEnabledCipherSuites();
        Intrinsics.g(r3, "sslSocket.enabledCipherSuites");
        String[] r4 = Util.E(r3, this.f96349c, CipherSuite.f96270b.c());
    L7:
        if (this.f96350d == null) goto L9;
        String[] r7 = r5.getEnabledProtocols();
        Intrinsics.g(r7, "sslSocket.enabledProtocols");
        String[] r8 = Util.E(r7, this.f96350d, ComparisonsKt.g());
    L10:
        String[] r9 = r5.getSupportedCipherSuites();
        Intrinsics.g(r9, "supportedCipherSuites");
        int r10 = Util.x(r9, "TLS_FALLBACK_SCSV", CipherSuite.f96270b.c());
        if (r6 == true) goto L13;
    L15:
        Builder r11 = new Builder(this);
        Intrinsics.g(r4, "cipherSuitesIntersection");
        Builder r12 = r11.b((String[]) Arrays.copyOf(r4, r4.length));
        Intrinsics.g(r8, "tlsVersionsIntersection");
        return r12.e((String[]) Arrays.copyOf(r8, r8.length)).a();
    L13:
        if (r10 == (-1)) goto L15;
        Intrinsics.g(r4, "cipherSuitesIntersection");
        String r13 = r9[r10];
        Intrinsics.g(r13, "supportedCipherSuites[indexOfFallbackScsv]");
        r4 = Util.o(r4, r13);
        goto L15
    L9:
        r8 = r5.getEnabledProtocols();
        goto L10
    L5:
        r4 = r5.getEnabledCipherSuites();
        goto L7
    }

    public final void c(SSLSocket r3, boolean r4) {
        Intrinsics.h(r3, "sslSocket");
        ConnectionSpec r5 = g(r3, r4);
        if (r5.i() == null) goto L6;
        r3.setEnabledProtocols(r5.f96350d);
    L6:
        if (r5.d() == null) goto L9;
        r3.setEnabledCipherSuites(r5.f96349c);
        return;
    }

    public final List d() {
        String[] r3 = this.f96349c;
        if (r3 == null) goto L9;
        ArrayList r4 = new ArrayList(r3.length);
        int r5 = r3.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L8;
        String r7 = r3[r6];
        r4.add(CipherSuite.f96270b.b(r7));
        r6 = r6 + 1;
        goto L5
    L8:
        return CollectionsKt.j1(r4);
    L9:
        return null;
    }

    public final boolean e(SSLSocket r5) {
        Intrinsics.h(r5, "socket");
        if (this.f96347a == true) goto L5;
        return false;
    L5:
        String[] r3 = this.f96350d;
        if (r3 != null) goto L8;
    L10:
        String[] r4 = this.f96349c;
        if (r4 != null) goto L13;
        return true;
    L13:
        if (Util.u(r4, r5.getEnabledCipherSuites(), CipherSuite.f96270b.c()) == true) goto L17;
        return false;
    L17:
        return true;
    L8:
        if (Util.u(r3, r5.getEnabledProtocols(), ComparisonsKt.g()) == true) goto L10;
        return false;
    }

    public boolean equals(Object r5) {
        if ((r5 instanceof ConnectionSpec) == true) goto L6;
        return false;
    L6:
        if (r5 != this) goto L8;
        return true;
    L8:
        boolean r3 = this.f96347a;
        ConnectionSpec r6 = (ConnectionSpec) r5;
        if (r3 == r6.f96347a) goto L11;
        return false;
    L11:
        if (r3 == true) goto L13;
    L21:
        return true;
    L13:
        if (Arrays.equals(this.f96349c, r6.f96349c) == true) goto L16;
        return false;
    L16:
        if (Arrays.equals(this.f96350d, r6.f96350d) == true) goto L19;
        return false;
    L19:
        if (this.f96348b == r6.f96348b) goto L21;
        return false;
    }

    public final boolean f() {
        return this.f96347a;
    }

    public final boolean h() {
        return this.f96348b;
    }

    public int hashCode() {
        if (this.f96347a == false) goto L13;
        String[] r3 = this.f96349c;
        int r4 = 0;
        if (r3 == null) goto L7;
        int r5 = Arrays.hashCode(r3);
    L8:
        int r6 = (527 + r5) * 31;
        String[] r7 = this.f96350d;
        if (r7 == null) goto L12;
        r4 = Arrays.hashCode(r7);
    L12:
        return ((r6 + r4) * 31) + (!this.f96348b ? 1 : 0);
    L7:
        r5 = 0;
        goto L8
    L13:
        return 17;
    }

    public final List i() {
        String[] r3 = this.f96350d;
        if (r3 == null) goto L9;
        ArrayList r4 = new ArrayList(r3.length);
        int r5 = r3.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L8;
        String r7 = r3[r6];
        r4.add(TlsVersion.f96582b.a(r7));
        r6 = r6 + 1;
        goto L5
    L8:
        return CollectionsKt.j1(r4);
    L9:
        return null;
    }

    public String toString() {
        if (this.f96347a == true) goto L7;
        return "ConnectionSpec()";
    L7:
        return "ConnectionSpec(cipherSuites=" + Objects.toString(d(), "[all enabled]") + ", tlsVersions=" + Objects.toString(i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f96348b + ')';
    }
}
