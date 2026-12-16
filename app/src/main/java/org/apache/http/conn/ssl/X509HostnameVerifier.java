package org.apache.http.conn.ssl;

import java.io.IOException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes7.dex */
public interface X509HostnameVerifier extends HostnameVerifier {
    void verify(String r3, X509Certificate r4) throws SSLException;

    void verify(String r3, SSLSocket r4) throws IOException;

    void verify(String r3, String[] r4, String[] r5) throws SSLException;
}
