package okhttp3.internal.connection;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ConnectionSpec;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, d2 = {"Lokhttp3/internal/connection/ConnectionSpecSelector;", "", "", "Lokhttp3/ConnectionSpec;", "connectionSpecs", "<init>", "(Ljava/util/List;)V", "Ljavax/net/ssl/SSLSocket;", "socket", "", "c", "(Ljavax/net/ssl/SSLSocket;)Z", "sslSocket", "a", "(Ljavax/net/ssl/SSLSocket;)Lokhttp3/ConnectionSpec;", "Ljava/io/IOException;", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/IOException;)Z", "Ljava/util/List;", "", "I", "nextModeIndex", "Z", "isFallbackPossible", "d", "isFallback", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ConnectionSpecSelector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f96724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f96725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f96726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f96727d;

    public ConnectionSpecSelector(List r3) {
        Intrinsics.h(r3, "connectionSpecs");
        this.f96724a = r3;
    }

    private final boolean c(SSLSocket r4) {
        int r3 = this.f96725b;
        int r5 = this.f96724a.size();
    L3:
        if (r3 >= r5) goto L9;
        if (((ConnectionSpec) this.f96724a.get(r3)).e(r4) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public final ConnectionSpec a(SSLSocket r5) {
        Intrinsics.h(r5, "sslSocket");
        int r3 = this.f96725b;
        int r4 = this.f96724a.size();
    L3:
        if (r3 >= r4) goto L8;
        ConnectionSpec r6 = (ConnectionSpec) this.f96724a.get(r3);
        if (r6.e(r5) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        this.f96725b = r3 + 1;
    L9:
        if (r6 == null) goto L12;
        this.f96726c = c(r5);
        r6.c(r5, this.f96727d);
        return r6;
    L12:
        StringBuilder r7 = new StringBuilder();
        r7.append("Unable to find acceptable protocols. isFallback=");
        r7.append(this.f96727d);
        r7.append(", modes=");
        r7.append(this.f96724a);
        r7.append(", supported protocols=");
        String[] r8 = r5.getEnabledProtocols();
        Intrinsics.e(r8);
        String r9 = Arrays.toString(r8);
        Intrinsics.g(r9, "toString(this)");
        r7.append(r9);
        throw new UnknownServiceException(r7.toString());
    L8:
        r6 = null;
        goto L9
    }

    public final boolean b(IOException r4) {
        Intrinsics.h(r4, "e");
        this.f96727d = true;
        if (this.f96726c == true) goto L6;
        return false;
    L6:
        if ((r4 instanceof ProtocolException) == false) goto L9;
        return false;
    L9:
        if ((r4 instanceof InterruptedIOException) == false) goto L12;
        return false;
    L12:
        if ((r4 instanceof SSLHandshakeException) == false) goto L17;
        if ((r4.getCause() instanceof CertificateException) == false) goto L17;
        return false;
    L17:
        if ((r4 instanceof SSLPeerUnverifiedException) == false) goto L20;
        return false;
    L20:
        if ((r4 instanceof SSLException) == false) goto L22;
        return true;
    L22:
        return false;
    }
}
