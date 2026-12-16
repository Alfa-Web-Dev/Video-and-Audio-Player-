package okhttp3.internal.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001a¨\u0006\u001d"}, d2 = {"Lokhttp3/internal/tls/BasicCertificateChainCleaner;", "Lokhttp3/internal/tls/CertificateChainCleaner;", "Lokhttp3/internal/tls/TrustRootIndex;", "trustRootIndex", "<init>", "(Lokhttp3/internal/tls/TrustRootIndex;)V", "Ljava/security/cert/X509Certificate;", "toVerify", "signingCert", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/security/cert/X509Certificate;Ljava/security/cert/X509Certificate;)Z", "", "Ljava/security/cert/Certificate;", "chain", "", "hostname", "a", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lokhttp3/internal/tls/TrustRootIndex;", "c", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BasicCertificateChainCleaner extends CertificateChainCleaner {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f97143c = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TrustRootIndex f97144b;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/tls/BasicCertificateChainCleaner$Companion;", "", "()V", "MAX_SIGNERS", "", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f97143c = new Companion(null);
    }

    public BasicCertificateChainCleaner(TrustRootIndex r3) {
        Intrinsics.h(r3, "trustRootIndex");
        this.f97144b = r3;
    }

    private final boolean b(X509Certificate r3, X509Certificate r4) {
        if (Intrinsics.c(r3.getIssuerDN(), r4.getSubjectDN()) == true) goto L9;
        return false;
    L9:
        r3.verify(r4.getPublicKey());     // Catch: GeneralSecurityException -> L8
        return true;
    L8:
        return false;
    }

    @Override // okhttp3.internal.tls.CertificateChainCleaner
    public List a(List r8, String r9) {
        Intrinsics.h(r8, "chain");
        Intrinsics.h(r9, "hostname");
        ArrayDeque r10 = new ArrayDeque(r8);
        ArrayList r11 = new ArrayList();
        Object r3 = r10.removeFirst();
        Intrinsics.g(r3, "queue.removeFirst()");
        r11.add(r3);
        int r4 = 0;
        boolean r5 = false;
    L4:
        if (r4 >= 9) goto L28;
        Object r6 = r11.get(r11.size() - 1);
        Intrinsics.f(r6, "null cannot be cast to non-null type java.security.cert.X509Certificate");
        X509Certificate r7 = (X509Certificate) r6;
        X509Certificate r12 = this.f97144b.a(r7);
        if (r12 != null) goto L8;
        Iterator r13 = r10.iterator();
        Intrinsics.g(r13, "queue.iterator()");
    L18:
        if (r13.hasNext() == false) goto L23;
        Object r14 = r13.next();
        Intrinsics.f(r14, "null cannot be cast to non-null type java.security.cert.X509Certificate");
        X509Certificate r15 = (X509Certificate) r14;
        if (b(r7, r15) == false) goto L18;
        r13.remove();
        r11.add(r15);
    L22:
        r4 = r4 + 1;
        goto L4
    L23:
        if (r5 == false) goto L26;
    L24:
        return r11;
    L26:
        throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + r7);
    L8:
        if (r11.size() <= 1) goto L10;
    L11:
        r11.add(r12);
    L13:
        if (b(r12, r12) == true) goto L24;
        r5 = true;
        goto L22
    L10:
        if (Intrinsics.c(r7, r12) == true) goto L13;
    L28:
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + r11);
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof BasicCertificateChainCleaner) == true) goto L8;
        return false;
    L8:
        if (Intrinsics.c(((BasicCertificateChainCleaner) r3).f97144b, this.f97144b) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        return this.f97144b.hashCode();
    }
}
