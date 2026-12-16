package org.apache.http.conn.scheme;

import java.util.Locale;
import org.apache.http.annotation.Immutable;
import org.apache.http.util.LangUtils;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public final class Scheme {
    private final int defaultPort;
    private final boolean layered;
    private final String name;
    private final SchemeSocketFactory socketFactory;
    private String stringRep;

    public Scheme(String r3, int r4, SchemeSocketFactory r5) {
        if (r3 == null) goto L15;
        if (r4 <= 0) goto L13;
        if (r4 > 65535) goto L13;
        if (r5 == null) goto L11;
        this.name = r3.toLowerCase(Locale.ENGLISH);
        this.socketFactory = r5;
        this.defaultPort = r4;
        this.layered = r5 instanceof LayeredSchemeSocketFactory;
        return;
    L11:
        throw new IllegalArgumentException("Socket factory may not be null");
    L13:
        throw new IllegalArgumentException("Port is invalid: " + r4);
    L15:
        throw new IllegalArgumentException("Scheme name may not be null");
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Scheme) == false) goto L14;
        Scheme r6 = (Scheme) r5;
        if (this.name.equals(r6.name) == false) goto L14;
        if (this.defaultPort != r6.defaultPort) goto L14;
        if (this.layered != r6.layered) goto L14;
        return true;
    L14:
        return false;
    }

    public final int getDefaultPort() {
        return this.defaultPort;
    }

    public final String getName() {
        return this.name;
    }

    public final SchemeSocketFactory getSchemeSocketFactory() {
        return this.socketFactory;
    }

    @Deprecated
    public final SocketFactory getSocketFactory() {
        SchemeSocketFactory r3 = this.socketFactory;
        if ((r3 instanceof SchemeSocketFactoryAdaptor) == false) goto L7;
        return ((SchemeSocketFactoryAdaptor) r3).getFactory();
    L7:
        if (this.layered == false) goto L11;
        return new LayeredSocketFactoryAdaptor((LayeredSchemeSocketFactory) r3);
    L11:
        return new SocketFactoryAdaptor(r3);
    }

    public int hashCode() {
        return LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(17, this.defaultPort), this.name), this.layered);
    }

    public final boolean isLayered() {
        return this.layered;
    }

    public final int resolvePort(int r3) {
        if (r3 <= 0) goto L4;
        return r3;
    L4:
        return this.defaultPort;
    }

    public final String toString() {
        if (this.stringRep != null) goto L6;
        this.stringRep = this.name + ':' + Integer.toString(this.defaultPort);
    L6:
        return this.stringRep;
    }

    @Deprecated
    public Scheme(String r3, SocketFactory r4, int r5) {
        if (r3 == null) goto L19;
        if (r4 == null) goto L17;
        if (r5 <= 0) goto L15;
        if (r5 > 65535) goto L15;
        this.name = r3.toLowerCase(Locale.ENGLISH);
        if ((r4 instanceof LayeredSocketFactory) == false) goto L11;
        this.socketFactory = new LayeredSchemeSocketFactoryAdaptor((LayeredSocketFactory) r4);
        this.layered = true;
    L12:
        this.defaultPort = r5;
        return;
    L11:
        this.socketFactory = new SchemeSocketFactoryAdaptor(r4);
        this.layered = false;
    L15:
        throw new IllegalArgumentException("Port is invalid: " + r5);
    L17:
        throw new IllegalArgumentException("Socket factory may not be null");
    L19:
        throw new IllegalArgumentException("Scheme name may not be null");
    }
}
