package okhttp3.internal.tls;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R&\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00140\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015¨\u0006\u0017"}, d2 = {"Lokhttp3/internal/tls/BasicTrustRootIndex;", "Lokhttp3/internal/tls/TrustRootIndex;", "", "Ljava/security/cert/X509Certificate;", "caCerts", "<init>", "([Ljava/security/cert/X509Certificate;)V", "cert", "a", "(Ljava/security/cert/X509Certificate;)Ljava/security/cert/X509Certificate;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "Ljavax/security/auth/x500/X500Principal;", "", "Ljava/util/Map;", "subjectToCaCerts", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class BasicTrustRootIndex implements TrustRootIndex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f97145a;

    public BasicTrustRootIndex(X509Certificate... r7) {
        Intrinsics.h(r7, "caCerts");
        LinkedHashMap r3 = new LinkedHashMap();
        int r4 = r7.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L8;
        X509Certificate r6 = r7[r5];
        X500Principal r8 = r6.getSubjectX500Principal();
        Intrinsics.g(r8, "caCert.subjectX500Principal");
        Object r9 = r3.get(r8);
        if (r9 != null) goto L7;
        r9 = new LinkedHashSet();
        r3.put(r8, r9);
    L7:
        ((Set) r9).add(r6);
        r5 = r5 + 1;
        goto L3
    L8:
        this.f97145a = r3;
    }

    @Override // okhttp3.internal.tls.TrustRootIndex
    public X509Certificate a(X509Certificate r5) {
        Intrinsics.h(r5, "cert");
        X500Principal r3 = r5.getIssuerX500Principal();
        Set r4 = (Set) this.f97145a.get(r3);
        Object r6 = null;
        if (r4 != null) goto L5;
        return null;
    L5:
        Iterator r7 = r4.iterator();
    L7:
        if (r7.hasNext() == false) goto L12;
        Object r8 = r7.next();
        r5.verify(((X509Certificate) r8).getPublicKey());     // Catch: Exception -> L13
        r6 = r8;
    L12:
        return (X509Certificate) r6;
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L4;
        return true;
    L4:
        if ((r3 instanceof BasicTrustRootIndex) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(((BasicTrustRootIndex) r3).f97145a, this.f97145a) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public int hashCode() {
        return this.f97145a.hashCode();
    }
}
