package org.jsoup.helper;

import java.security.cert.X509Certificate;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.X509TrustManager;
import org.jsoup.Connection;

/* JADX INFO: loaded from: classes6.dex */
public class HttpConnection implements Connection {

    /* JADX INFO: renamed from: org.jsoup.helper.HttpConnection$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static abstract class Base<T extends Connection.Base> implements Connection.Base<T> {
    }

    public static class KeyVal implements Connection.KeyVal {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f98979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f98980b;

        public String toString() {
            return this.f98979a + "=" + this.f98980b;
        }
    }

    public static class Request extends Base<Connection.Request> implements Connection.Request {
    }

    public static class Response extends Base<Connection.Response> implements Connection.Response {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Pattern f98981a = null;

        /* JADX INFO: renamed from: org.jsoup.helper.HttpConnection$Response$1, reason: invalid class name */
        class AnonymousClass1 implements HostnameVerifier {
            @Override // javax.net.ssl.HostnameVerifier
            public boolean verify(String r3, SSLSession r4) {
                return true;
            }
        }

        /* JADX INFO: renamed from: org.jsoup.helper.HttpConnection$Response$2, reason: invalid class name */
        class AnonymousClass2 implements X509TrustManager {
            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] r3, String r4) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] r3, String r4) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                return null;
            }
        }

        static {
            f98981a = Pattern.compile("(application|text)/\\w*\\+?xml.*");
        }
    }
}
