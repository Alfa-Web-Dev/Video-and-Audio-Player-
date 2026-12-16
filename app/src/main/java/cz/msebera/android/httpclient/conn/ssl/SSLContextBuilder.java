package cz.msebera.android.httpclient.conn.ssl;

import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class SSLContextBuilder {
    static final String SSL = "SSL";
    static final String TLS = "TLS";
    private final Set<KeyManager> keymanagers;
    private String protocol;
    private SecureRandom secureRandom;
    private final Set<TrustManager> trustmanagers;

    static class KeyManagerDelegate implements X509KeyManager {
        private final PrivateKeyStrategy aliasStrategy;
        private final X509KeyManager keyManager;

        KeyManagerDelegate(X509KeyManager r3, PrivateKeyStrategy r4) {
            this.keyManager = r3;
            this.aliasStrategy = r4;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseClientAlias(String[] r12, Principal[] r13, Socket r14) {
            HashMap r3 = new HashMap();
            int r4 = r12.length;
            int r5 = 0;
        L3:
            if (r5 >= r4) goto L11;
            String r6 = r12[r5];
            String[] r7 = this.keyManager.getClientAliases(r6, r13);
            if (r7 == null) goto L9;
            int r8 = r7.length;
            int r9 = 0;
        L7:
            if (r9 >= r8) goto L9;
            String r10 = r7[r9];
            r3.put(r10, new PrivateKeyDetails(r6, this.keyManager.getCertificateChain(r10)));
            r9 = r9 + 1;
        L9:
            r5 = r5 + 1;
            goto L3
        L11:
            return this.aliasStrategy.chooseAlias(r3, r14);
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseServerAlias(String r7, Principal[] r8, Socket r9) {
            HashMap r3 = new HashMap();
            String[] r10 = this.keyManager.getServerAliases(r7, r8);
            if (r10 == null) goto L8;
            int r4 = r10.length;
            int r5 = 0;
        L5:
            if (r5 >= r4) goto L8;
            String r6 = r10[r5];
            r3.put(r6, new PrivateKeyDetails(r7, this.keyManager.getCertificateChain(r6)));
            r5 = r5 + 1;
        L8:
            return this.aliasStrategy.chooseAlias(r3, r9);
        }

        @Override // javax.net.ssl.X509KeyManager
        public X509Certificate[] getCertificateChain(String r3) {
            return this.keyManager.getCertificateChain(r3);
        }

        @Override // javax.net.ssl.X509KeyManager
        public String[] getClientAliases(String r3, Principal[] r4) {
            return this.keyManager.getClientAliases(r3, r4);
        }

        @Override // javax.net.ssl.X509KeyManager
        public PrivateKey getPrivateKey(String r3) {
            return this.keyManager.getPrivateKey(r3);
        }

        @Override // javax.net.ssl.X509KeyManager
        public String[] getServerAliases(String r3, Principal[] r4) {
            return this.keyManager.getServerAliases(r3, r4);
        }
    }

    static class TrustManagerDelegate implements X509TrustManager {
        private final X509TrustManager trustManager;
        private final TrustStrategy trustStrategy;

        TrustManagerDelegate(X509TrustManager r3, TrustStrategy r4) {
            this.trustManager = r3;
            this.trustStrategy = r4;
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] r3, String r4) throws CertificateException {
            this.trustManager.checkClientTrusted(r3, r4);
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] r3, String r4) throws CertificateException {
            if (this.trustStrategy.isTrusted(r3, r4) == true) goto L6;
            this.trustManager.checkServerTrusted(r3, r4);
            return;
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return this.trustManager.getAcceptedIssuers();
        }
    }

    public SSLContextBuilder() {
        this.keymanagers = new LinkedHashSet();
        this.trustmanagers = new LinkedHashSet();
    }

    public SSLContext build() throws NoSuchAlgorithmException, KeyManagementException {
        String r3 = this.protocol;
        if (r3 != null) goto L6;
        r3 = "TLS";
    L6:
        SSLContext r4 = SSLContext.getInstance(r3);
        TrustManager[] r5 = null;
        if (this.keymanagers.isEmpty() == true) goto L9;
        Set<KeyManager> r6 = this.keymanagers;
        KeyManager[] r7 = (KeyManager[]) r6.toArray(new KeyManager[r6.size()]);
    L11:
        if (this.trustmanagers.isEmpty() == true) goto L13;
        Set<TrustManager> r8 = this.trustmanagers;
        r5 = (TrustManager[]) r8.toArray(new TrustManager[r8.size()]);
    L13:
        r4.init(r7, r5, this.secureRandom);
        return r4;
    L9:
        r7 = null;
        goto L11
    }

    public SSLContextBuilder loadKeyMaterial(KeyStore r3, char[] r4) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException {
        loadKeyMaterial(r3, r4, null);
        return this;
    }

    public SSLContextBuilder loadTrustMaterial(KeyStore r5, TrustStrategy r6) throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory r3 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        r3.init(r5);
        TrustManager[] r7 = r3.getTrustManagers();
        if (r7 == null) goto L16;
        int r4 = 0;
        if (r6 == null) goto L13;
        int r8 = 0;
    L8:
        if (r8 >= r7.length) goto L13;
        TrustManager r9 = r7[r8];
        if ((r9 instanceof X509TrustManager) == false) goto L12;
        r7[r8] = new TrustManagerDelegate((X509TrustManager) r9, r6);
    L12:
        r8 = r8 + 1;
    L13:
        int r10 = r7.length;
    L14:
        if (r4 >= r10) goto L16;
        this.trustmanagers.add(r7[r4]);
        r4 = r4 + 1;
    L16:
        return this;
    }

    public SSLContextBuilder setSecureRandom(SecureRandom r3) {
        this.secureRandom = r3;
        return this;
    }

    public SSLContextBuilder useProtocol(String r3) {
        this.protocol = r3;
        return this;
    }

    public SSLContextBuilder useSSL() {
        this.protocol = "SSL";
        return this;
    }

    public SSLContextBuilder useTLS() {
        this.protocol = "TLS";
        return this;
    }

    public SSLContextBuilder loadKeyMaterial(KeyStore r4, char[] r5, PrivateKeyStrategy r6) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException {
        KeyManagerFactory r3 = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        r3.init(r4, r5);
        KeyManager[] r7 = r3.getKeyManagers();
        if (r7 == null) goto L16;
        int r8 = 0;
        if (r6 == null) goto L13;
        int r9 = 0;
    L8:
        if (r9 >= r7.length) goto L13;
        KeyManager r10 = r7[r9];
        if ((r10 instanceof X509KeyManager) == false) goto L12;
        r7[r9] = new KeyManagerDelegate((X509KeyManager) r10, r6);
    L12:
        r9 = r9 + 1;
    L13:
        int r11 = r7.length;
    L14:
        if (r8 >= r11) goto L16;
        this.keymanagers.add(r7[r8]);
        r8 = r8 + 1;
    L16:
        return this;
    }

    public SSLContextBuilder loadTrustMaterial(KeyStore r3) throws NoSuchAlgorithmException, KeyStoreException {
        return loadTrustMaterial(r3, null);
    }
}
