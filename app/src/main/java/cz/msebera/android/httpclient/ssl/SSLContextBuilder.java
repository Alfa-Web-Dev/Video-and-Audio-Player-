package cz.msebera.android.httpclient.ssl;

import cz.msebera.android.httpclient.util.Args;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Security;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes6.dex */
public class SSLContextBuilder {
    static final String TLS = "TLS";
    private String keyManagerFactoryAlgorithm;
    private final Set<KeyManager> keyManagers;
    private String keyStoreType;
    private String protocol;
    private Provider provider;
    private SecureRandom secureRandom;
    private String trustManagerFactoryAlgorithm;
    private final Set<TrustManager> trustManagers;

    static class KeyManagerDelegate extends X509ExtendedKeyManager {
        private final PrivateKeyStrategy aliasStrategy;
        private final X509ExtendedKeyManager keyManager;

        KeyManagerDelegate(X509ExtendedKeyManager r3, PrivateKeyStrategy r4) {
            this.keyManager = r3;
            this.aliasStrategy = r4;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseClientAlias(String[] r3, Principal[] r4, Socket r5) {
            Map<String, PrivateKeyDetails> r6 = getClientAliasMap(r3, r4);
            return this.aliasStrategy.chooseAlias(r6, r5);
        }

        @Override // javax.net.ssl.X509ExtendedKeyManager
        public String chooseEngineClientAlias(String[] r3, Principal[] r4, SSLEngine r5) {
            Map<String, PrivateKeyDetails> r6 = getClientAliasMap(r3, r4);
            return this.aliasStrategy.chooseAlias(r6, null);
        }

        @Override // javax.net.ssl.X509ExtendedKeyManager
        public String chooseEngineServerAlias(String r3, Principal[] r4, SSLEngine r5) {
            Map<String, PrivateKeyDetails> r6 = getServerAliasMap(r3, r4);
            return this.aliasStrategy.chooseAlias(r6, null);
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseServerAlias(String r3, Principal[] r4, Socket r5) {
            Map<String, PrivateKeyDetails> r6 = getServerAliasMap(r3, r4);
            return this.aliasStrategy.chooseAlias(r6, r5);
        }

        @Override // javax.net.ssl.X509KeyManager
        public X509Certificate[] getCertificateChain(String r3) {
            return this.keyManager.getCertificateChain(r3);
        }

        public Map<String, PrivateKeyDetails> getClientAliasMap(String[] r12, Principal[] r13) {
            HashMap r3 = new HashMap();
            int r4 = r12.length;
            int r5 = 0;
        L3:
            if (r5 >= r4) goto L10;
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
        L10:
            return r3;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String[] getClientAliases(String r3, Principal[] r4) {
            return this.keyManager.getClientAliases(r3, r4);
        }

        @Override // javax.net.ssl.X509KeyManager
        public PrivateKey getPrivateKey(String r3) {
            return this.keyManager.getPrivateKey(r3);
        }

        public Map<String, PrivateKeyDetails> getServerAliasMap(String r7, Principal[] r8) {
            HashMap r3 = new HashMap();
            String[] r9 = this.keyManager.getServerAliases(r7, r8);
            if (r9 == null) goto L7;
            int r4 = r9.length;
            int r5 = 0;
        L5:
            if (r5 >= r4) goto L7;
            String r6 = r9[r5];
            r3.put(r6, new PrivateKeyDetails(r7, this.keyManager.getCertificateChain(r6)));
            r5 = r5 + 1;
        L7:
            return r3;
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
        this.keyManagerFactoryAlgorithm = KeyManagerFactory.getDefaultAlgorithm();
        this.keyStoreType = KeyStore.getDefaultType();
        this.trustManagerFactoryAlgorithm = TrustManagerFactory.getDefaultAlgorithm();
        this.keyManagers = new LinkedHashSet();
        this.trustManagers = new LinkedHashSet();
    }

    public static SSLContextBuilder create() {
        return new SSLContextBuilder();
    }

    public SSLContext build() throws NoSuchAlgorithmException, KeyManagementException {
        String r3 = this.protocol;
        if (r3 != null) goto L6;
        r3 = "TLS";
    L6:
        Provider r4 = this.provider;
        if (r4 == null) goto L9;
        SSLContext r5 = SSLContext.getInstance(r3, r4);
    L10:
        initSSLContext(r5, this.keyManagers, this.trustManagers, this.secureRandom);
        return r5;
    L9:
        r5 = SSLContext.getInstance(r3);
        goto L10
    }

    protected void initSSLContext(SSLContext r3, Collection<KeyManager> r4, Collection<TrustManager> r5, SecureRandom r6) throws KeyManagementException {
        TrustManager[] r7 = null;
        if (r4.isEmpty() == true) goto L5;
        KeyManager[] r8 = (KeyManager[]) r4.toArray(new KeyManager[r4.size()]);
    L7:
        if (r5.isEmpty() == true) goto L9;
        r7 = (TrustManager[]) r5.toArray(new TrustManager[r5.size()]);
    L9:
        r3.init(r8, r7, r6);
        return;
    L5:
        r8 = null;
        goto L7
    }

    public SSLContextBuilder loadKeyMaterial(KeyStore r4, char[] r5, PrivateKeyStrategy r6) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException {
        String r3 = this.keyManagerFactoryAlgorithm;
        if (r3 != null) goto L5;
        r3 = KeyManagerFactory.getDefaultAlgorithm();
    L5:
        KeyManagerFactory r7 = KeyManagerFactory.getInstance(r3);
        r7.init(r4, r5);
        KeyManager[] r8 = r7.getKeyManagers();
        if (r8 == null) goto L19;
        int r9 = 0;
        if (r6 == null) goto L16;
        int r10 = 0;
    L11:
        if (r10 >= r8.length) goto L16;
        KeyManager r11 = r8[r10];
        if ((r11 instanceof X509ExtendedKeyManager) == false) goto L15;
        r8[r10] = new KeyManagerDelegate((X509ExtendedKeyManager) r11, r6);
    L15:
        r10 = r10 + 1;
    L16:
        int r12 = r8.length;
    L17:
        if (r9 >= r12) goto L19;
        this.keyManagers.add(r8[r9]);
        r9 = r9 + 1;
    L19:
        return this;
    }

    public SSLContextBuilder loadTrustMaterial(KeyStore r5, TrustStrategy r6) throws NoSuchAlgorithmException, KeyStoreException {
        String r3 = this.trustManagerFactoryAlgorithm;
        if (r3 != null) goto L5;
        r3 = TrustManagerFactory.getDefaultAlgorithm();
    L5:
        TrustManagerFactory r4 = TrustManagerFactory.getInstance(r3);
        r4.init(r5);
        TrustManager[] r7 = r4.getTrustManagers();
        if (r7 == null) goto L19;
        int r8 = 0;
        if (r6 == null) goto L16;
        int r9 = 0;
    L11:
        if (r9 >= r7.length) goto L16;
        TrustManager r10 = r7[r9];
        if ((r10 instanceof X509TrustManager) == false) goto L15;
        r7[r9] = new TrustManagerDelegate((X509TrustManager) r10, r6);
    L15:
        r9 = r9 + 1;
    L16:
        int r11 = r7.length;
    L17:
        if (r8 >= r11) goto L19;
        this.trustManagers.add(r7[r8]);
        r8 = r8 + 1;
    L19:
        return this;
    }

    public SSLContextBuilder setKeyManagerFactoryAlgorithm(String r3) {
        this.keyManagerFactoryAlgorithm = r3;
        return this;
    }

    public SSLContextBuilder setKeyStoreType(String r3) {
        this.keyStoreType = r3;
        return this;
    }

    public SSLContextBuilder setProtocol(String r3) {
        this.protocol = r3;
        return this;
    }

    public SSLContextBuilder setProvider(Provider r3) {
        this.provider = r3;
        return this;
    }

    public SSLContextBuilder setSecureRandom(SecureRandom r3) {
        this.secureRandom = r3;
        return this;
    }

    public SSLContextBuilder setTrustManagerFactoryAlgorithm(String r3) {
        this.trustManagerFactoryAlgorithm = r3;
        return this;
    }

    public String toString() {
        return "[provider=" + this.provider + ", protocol=" + this.protocol + ", keyStoreType=" + this.keyStoreType + ", keyManagerFactoryAlgorithm=" + this.keyManagerFactoryAlgorithm + ", keyManagers=" + this.keyManagers + ", trustManagerFactoryAlgorithm=" + this.trustManagerFactoryAlgorithm + ", trustManagers=" + this.trustManagers + ", secureRandom=" + this.secureRandom + "]";
    }

    @Deprecated
    public SSLContextBuilder useProtocol(String r3) {
        this.protocol = r3;
        return this;
    }

    public SSLContextBuilder setProvider(String r3) {
        this.provider = Security.getProvider(r3);
        return this;
    }

    public SSLContextBuilder loadKeyMaterial(KeyStore r3, char[] r4) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException {
        return loadKeyMaterial(r3, r4, null);
    }

    public SSLContextBuilder loadTrustMaterial(TrustStrategy r3) throws NoSuchAlgorithmException, KeyStoreException {
        return loadTrustMaterial(null, r3);
    }

    public SSLContextBuilder loadKeyMaterial(File r3, char[] r4, char[] r5, PrivateKeyStrategy r6) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException {
        Args.notNull(r3, "Keystore file");
        KeyStore r7 = KeyStore.getInstance(this.keyStoreType);
        FileInputStream r8 = new FileInputStream(r3);
        r7.load(r8, r4);     // Catch: Throwable -> L6
        r8.close();
        return loadKeyMaterial(r7, r5, r6);
    L6:
        th = move-exception;
        r8.close();
        throw th;
    }

    public SSLContextBuilder loadTrustMaterial(File r3, char[] r4, TrustStrategy r5) throws NoSuchAlgorithmException, KeyStoreException, CertificateException, IOException {
        Args.notNull(r3, "Truststore file");
        KeyStore r6 = KeyStore.getInstance(this.keyStoreType);
        FileInputStream r7 = new FileInputStream(r3);
        r6.load(r7, r4);     // Catch: Throwable -> L6
        r7.close();
        return loadTrustMaterial(r6, r5);
    L6:
        th = move-exception;
        r7.close();
        throw th;
    }

    public SSLContextBuilder loadKeyMaterial(File r3, char[] r4, char[] r5) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException {
        return loadKeyMaterial(r3, r4, r5, null);
    }

    public SSLContextBuilder loadTrustMaterial(File r3, char[] r4) throws NoSuchAlgorithmException, KeyStoreException, CertificateException, IOException {
        return loadTrustMaterial(r3, r4, null);
    }

    public SSLContextBuilder loadKeyMaterial(URL r3, char[] r4, char[] r5, PrivateKeyStrategy r6) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException {
        Args.notNull(r3, "Keystore URL");
        KeyStore r7 = KeyStore.getInstance(this.keyStoreType);
        InputStream r8 = r3.openStream();
        r7.load(r8, r4);     // Catch: Throwable -> L6
        r8.close();
        return loadKeyMaterial(r7, r5, r6);
    L6:
        th = move-exception;
        r8.close();
        throw th;
    }

    public SSLContextBuilder loadTrustMaterial(File r3) throws NoSuchAlgorithmException, KeyStoreException, CertificateException, IOException {
        return loadTrustMaterial(r3, null);
    }

    public SSLContextBuilder loadTrustMaterial(URL r3, char[] r4, TrustStrategy r5) throws NoSuchAlgorithmException, KeyStoreException, CertificateException, IOException {
        Args.notNull(r3, "Truststore URL");
        KeyStore r6 = KeyStore.getInstance(this.keyStoreType);
        InputStream r7 = r3.openStream();
        r6.load(r7, r4);     // Catch: Throwable -> L6
        r7.close();
        return loadTrustMaterial(r6, r5);
    L6:
        th = move-exception;
        r7.close();
        throw th;
    }

    public SSLContextBuilder loadKeyMaterial(URL r3, char[] r4, char[] r5) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException, CertificateException, IOException {
        return loadKeyMaterial(r3, r4, r5, null);
    }

    public SSLContextBuilder loadTrustMaterial(URL r3, char[] r4) throws NoSuchAlgorithmException, KeyStoreException, CertificateException, IOException {
        return loadTrustMaterial(r3, r4, null);
    }
}
