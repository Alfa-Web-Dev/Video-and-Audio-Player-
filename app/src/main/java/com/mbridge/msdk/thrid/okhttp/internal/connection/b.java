package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.mbridge.msdk.thrid.okhttp.j;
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
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<j> f56394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f56395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f56396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f56397d;

    public b(List<j> r3) {
        this.f56395b = 0;
        this.f56394a = r3;
    }

    private boolean b(SSLSocket r3) {
        int r4 = this.f56395b;
    L4:
        if (r4 >= this.f56394a.size()) goto L10;
        if (this.f56394a.get(r4).a(r3) == true) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    public j a(SSLSocket r5) throws IOException {
        int r3 = this.f56395b;
        int r4 = this.f56394a.size();
    L3:
        if (r3 >= r4) goto L8;
        j r6 = this.f56394a.get(r3);
        if (r6.a(r5) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        this.f56395b = r3 + 1;
    L9:
        if (r6 == null) goto L13;
        this.f56396c = b(r5);
        com.mbridge.msdk.thrid.okhttp.internal.a.f56356a.a(r6, r5, this.f56397d);
        return r6;
    L13:
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f56397d + ", modes=" + this.f56394a + ", supported protocols=" + Arrays.toString(r5.getEnabledProtocols()));
    L8:
        r6 = null;
        goto L9
    }

    public boolean a(IOException r5) {
        this.f56397d = true;
        if (this.f56396c == true) goto L6;
        return false;
    L6:
        if ((r5 instanceof ProtocolException) == false) goto L9;
        return false;
    L9:
        if ((r5 instanceof InterruptedIOException) == false) goto L11;
        return false;
    L11:
        boolean r3 = r5 instanceof SSLHandshakeException;
        if (r3 == false) goto L17;
        if ((r5.getCause() instanceof CertificateException) == false) goto L17;
        return false;
    L17:
        if ((r5 instanceof SSLPeerUnverifiedException) == false) goto L19;
        return false;
    L19:
        if (r3 == false) goto L21;
    L26:
        return true;
    L21:
        if ((r5 instanceof SSLProtocolException) == true) goto L26;
        if ((r5 instanceof SSLException) == true) goto L26;
        return false;
    }
}
