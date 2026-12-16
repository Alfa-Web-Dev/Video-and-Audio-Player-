package org.apache.http.conn.ssl;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.http.annotation.ThreadSafe;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.conn.scheme.HostNameResolver;
import org.apache.http.conn.scheme.LayeredSchemeSocketFactory;
import org.apache.http.conn.scheme.LayeredSocketFactory;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
public class SSLSocketFactory implements LayeredSchemeSocketFactory, LayeredSocketFactory {
    public static final X509HostnameVerifier ALLOW_ALL_HOSTNAME_VERIFIER = null;
    public static final X509HostnameVerifier BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = null;
    public static final String SSL = "SSL";
    public static final String SSLV2 = "SSLv2";
    public static final X509HostnameVerifier STRICT_HOSTNAME_VERIFIER = null;
    public static final String TLS = "TLS";
    private volatile X509HostnameVerifier hostnameVerifier;
    private final HostNameResolver nameResolver;
    private final javax.net.ssl.SSLSocketFactory socketfactory;

    static {
        ALLOW_ALL_HOSTNAME_VERIFIER = new AllowAllHostnameVerifier();
        BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = new BrowserCompatHostnameVerifier();
        STRICT_HOSTNAME_VERIFIER = new StrictHostnameVerifier();
    }

    @Deprecated
    public SSLSocketFactory(String r7, KeyStore r8, String r9, KeyStore r10, SecureRandom r11, HostNameResolver r12) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
        this(createSSLContext(r7, r8, r9, r10, r11, null), r12);
    }

    private static SSLContext createDefaultSSLContext() {
        return createSSLContext("TLS", null, null, null, null, null);
    L4:
        e = move-exception;
        throw new IllegalStateException("Failure initializing default SSL context", e);
    }

    private static SSLContext createSSLContext(String r3, KeyStore r4, String r5, KeyStore r6, SecureRandom r7, TrustStrategy r8) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException, KeyManagementException {
        if (r3 != null) goto L4;
        r3 = "TLS";
    L4:
        KeyManagerFactory r9 = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        if (r5 == null) goto L7;
        char[] r10 = r5.toCharArray();
    L8:
        r9.init(r4, r10);
        KeyManager[] r11 = r9.getKeyManagers();
        TrustManagerFactory r12 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        r12.init(r6);
        TrustManager[] r13 = r12.getTrustManagers();
        if (r13 == null) goto L18;
        if (r8 == null) goto L18;
        int r14 = 0;
    L13:
        if (r14 >= r13.length) goto L18;
        TrustManager r15 = r13[r14];
        if ((r15 instanceof X509TrustManager) == false) goto L17;
        r13[r14] = new TrustManagerDecorator((X509TrustManager) r15, r8);
    L17:
        r14 = r14 + 1;
    L18:
        SSLContext r16 = SSLContext.getInstance(r3);
        r16.init(r11, r13, r7);
        return r16;
    L7:
        r10 = null;
        goto L8
    }

    public static SSLSocketFactory getSocketFactory() {
        return new SSLSocketFactory();
    }

    @Override // org.apache.http.conn.scheme.SchemeSocketFactory
    public Socket connectSocket(Socket r3, InetSocketAddress r4, InetSocketAddress r5, HttpParams r6) throws IOException, UnknownHostException, ConnectTimeoutException {
        if (r4 == null) goto L31;
        if (r6 == null) goto L29;
        if (r3 != null) goto L7;
        r3 = new Socket();
    L7:
        if (r5 == null) goto L9;
        r3.setReuseAddress(HttpConnectionParams.getSoReuseaddr(r6));
        r3.bind(r5);
    L9:
        int r7 = HttpConnectionParams.getConnectionTimeout(r6);
        r3.setSoTimeout(HttpConnectionParams.getSoTimeout(r6));     // Catch: SocketTimeoutException -> L26
        r3.connect(r4, r7);     // Catch: SocketTimeoutException -> L26
        String r8 = r4.toString();
        int r9 = r4.getPort();
        String r10 = ":" + r9;
        if (r8.endsWith(r10) == false) goto L15;
        r8 = r8.substring(0, r8.length() - r10.length());
    L15:
        if ((r3 instanceof SSLSocket) == false) goto L17;
        SSLSocket r11 = (SSLSocket) r3;
    L19:
        if (this.hostnameVerifier != null) goto L35;
        return r11;
    L35:
        this.hostnameVerifier.verify(r8, r11);     // Catch: IOException -> L22
        return r11;
    L22:
        e = move-exception;
        r11.close();     // Catch: Exception -> L32
    L24:
        throw e;
    L17:
        r11 = (SSLSocket) this.socketfactory.createSocket(r3, r8, r9, true);
    L27:
        throw new ConnectTimeoutException("Connect to " + r4 + " timed out");
    L29:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    L31:
        throw new IllegalArgumentException("Remote address may not be null");
    }

    @Override // org.apache.http.conn.scheme.LayeredSchemeSocketFactory
    public Socket createLayeredSocket(Socket r3, String r4, int r5, boolean r6) throws IOException, UnknownHostException {
        SSLSocket r7 = (SSLSocket) this.socketfactory.createSocket(r3, r4, r5, r6);
        if (this.hostnameVerifier == null) goto L5;
        this.hostnameVerifier.verify(r4, r7);
    L5:
        return r7;
    }

    @Override // org.apache.http.conn.scheme.SchemeSocketFactory
    public Socket createSocket(HttpParams r3) throws IOException {
        return this.socketfactory.createSocket();
    }

    public X509HostnameVerifier getHostnameVerifier() {
        return this.hostnameVerifier;
    }

    @Override // org.apache.http.conn.scheme.SchemeSocketFactory
    public boolean isSecure(Socket r3) throws IllegalArgumentException {
        if (r3 == null) goto L14;
        if ((r3 instanceof SSLSocket) == false) goto L12;
        if (r3.isClosed() == true) goto L10;
        return true;
    L10:
        throw new IllegalArgumentException("Socket is closed");
    L12:
        throw new IllegalArgumentException("Socket not created by this factory");
    L14:
        throw new IllegalArgumentException("Socket may not be null");
    }

    @Deprecated
    public void setHostnameVerifier(X509HostnameVerifier r3) {
        if (r3 == null) goto L6;
        this.hostnameVerifier = r3;
        return;
    L6:
        throw new IllegalArgumentException("Hostname verifier may not be null");
    }

    public SSLSocketFactory(String r7, KeyStore r8, String r9, KeyStore r10, SecureRandom r11, X509HostnameVerifier r12) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
        this(createSSLContext(r7, r8, r9, r10, r11, null), r12);
    }

    @Deprecated
    public Socket createSocket() throws IOException {
        return this.socketfactory.createSocket();
    }

    public SSLSocketFactory(String r3, KeyStore r4, String r5, KeyStore r6, SecureRandom r7, TrustStrategy r8, X509HostnameVerifier r9) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
        this(createSSLContext(r3, r4, r5, r6, r7, r8), r9);
    }

    @Deprecated
    public Socket createSocket(Socket r3, String r4, int r5, boolean r6) throws IOException, UnknownHostException {
        return createLayeredSocket(r3, r4, r5, r6);
    }

    public SSLSocketFactory(KeyStore r9, String r10, KeyStore r11) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
        this("TLS", r9, r10, r11, null, null, BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    public SSLSocketFactory(KeyStore r9, String r10) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
        this("TLS", r9, r10, null, null, null, BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    public SSLSocketFactory(KeyStore r9) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
        this("TLS", null, null, r9, null, null, BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    public SSLSocketFactory(TrustStrategy r9, X509HostnameVerifier r10) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
        this("TLS", null, null, null, null, r9, r10);
    }

    public SSLSocketFactory(TrustStrategy r9) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
        this("TLS", null, null, null, null, r9, BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    public SSLSocketFactory(SSLContext r3) {
        this(r3, BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    @Deprecated
    public SSLSocketFactory(SSLContext r3, HostNameResolver r4) {
        this.socketfactory = r3.getSocketFactory();
        this.hostnameVerifier = BROWSER_COMPATIBLE_HOSTNAME_VERIFIER;
        this.nameResolver = r4;
    }

    public SSLSocketFactory(SSLContext r3, X509HostnameVerifier r4) {
        this.socketfactory = r3.getSocketFactory();
        this.hostnameVerifier = r4;
        this.nameResolver = null;
    }

    private SSLSocketFactory() {
        this(createDefaultSSLContext());
    }

    @Override // org.apache.http.conn.scheme.SocketFactory
    @Deprecated
    public Socket connectSocket(Socket r3, String r4, int r5, InetAddress r6, int r7, HttpParams r8) throws IOException, UnknownHostException, ConnectTimeoutException {
        if (r6 != null) goto L6;
        if (r7 > 0) goto L6;
        InetSocketAddress r9 = null;
    L9:
        HostNameResolver r10 = this.nameResolver;
        if (r10 == null) goto L12;
        InetAddress r11 = r10.resolve(r4);
    L14:
        return connectSocket(r3, new InetSocketAddress(r11, r5), r9, r8);
    L12:
        r11 = InetAddress.getByName(r4);
    L6:
        if (r7 >= 0) goto L8;
        r7 = 0;
    L8:
        r9 = new InetSocketAddress(r6, r7);
        goto L9
    }
}
