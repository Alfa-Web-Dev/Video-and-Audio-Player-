package okhttp3;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lokhttp3/TlsVersion;", "", "", "javaName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "c", "d", "e", "f", "g", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum TlsVersion extends Enum<TlsVersion> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f96582b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final TlsVersion f96583c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TlsVersion f96584d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TlsVersion f96585e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TlsVersion f96586f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TlsVersion f96587g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ TlsVersion[] f96588h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f96589a;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lokhttp3/TlsVersion$Companion;", "", "<init>", "()V", "", "javaName", "Lokhttp3/TlsVersion;", "a", "(Ljava/lang/String;)Lokhttp3/TlsVersion;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final TlsVersion a(String r4) {
            Intrinsics.h(r4, "javaName");
            int r3 = r4.hashCode();
            if (r3 == 79201641) goto L25;
            if (r3 == 79923350) goto L21;
            switch(r3) {
                case -503070503: goto L17;
                case -503070502: goto L13;
                case -503070501: goto L9;
                default: goto L29;
            };
        L9:
            if (r4.equals("TLSv1.3") == false) goto L29;
            return TlsVersion.f96583c;
        L13:
            if (r4.equals("TLSv1.2") == false) goto L29;
            return TlsVersion.f96584d;
        L17:
            if (r4.equals("TLSv1.1") == false) goto L29;
            return TlsVersion.f96585e;
        L29:
            throw new IllegalArgumentException("Unexpected TLS version: " + r4);
        L21:
            if (r4.equals("TLSv1") == false) goto L29;
            return TlsVersion.f96586f;
        L25:
            if (r4.equals("SSLv3") == false) goto L29;
            return TlsVersion.f96587g;
        }

        private Companion() {
        }
    }

    static {
        f96583c = new TlsVersion("TLS_1_3", 0, "TLSv1.3");
        f96584d = new TlsVersion("TLS_1_2", 1, "TLSv1.2");
        f96585e = new TlsVersion("TLS_1_1", 2, "TLSv1.1");
        f96586f = new TlsVersion("TLS_1_0", 3, "TLSv1");
        f96587g = new TlsVersion("SSL_3_0", 4, "SSLv3");
        f96588h = d();
        f96582b = new Companion(null);
    }

    private TlsVersion(String r3, int r4, String r5) {
        super(r3, r4);
        this.f96589a = r5;
    }

    private static final /* synthetic */ TlsVersion[] d() {
        return new TlsVersion[]{f96583c, f96584d, f96585e, f96586f, f96587g};
    }

    public static TlsVersion valueOf(String r3) {
        return (TlsVersion) Enum.valueOf(TlsVersion.class, r3);
    }

    public static TlsVersion[] values() {
        return (TlsVersion[]) f96588h.clone();
    }

    public final String h() {
        return this.f96589a;
    }
}
