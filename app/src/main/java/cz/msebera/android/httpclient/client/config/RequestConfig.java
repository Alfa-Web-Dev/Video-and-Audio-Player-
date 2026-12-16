package cz.msebera.android.httpclient.client.config;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import java.net.InetAddress;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class RequestConfig implements Cloneable {
    public static final RequestConfig DEFAULT = null;
    private final boolean authenticationEnabled;
    private final boolean circularRedirectsAllowed;
    private final int connectTimeout;
    private final int connectionRequestTimeout;
    private final boolean contentCompressionEnabled;
    private final String cookieSpec;
    private final boolean expectContinueEnabled;
    private final InetAddress localAddress;
    private final int maxRedirects;
    private final boolean normalizeUri;
    private final HttpHost proxy;
    private final Collection<String> proxyPreferredAuthSchemes;
    private final boolean redirectsEnabled;
    private final boolean relativeRedirectsAllowed;
    private final int socketTimeout;
    private final boolean staleConnectionCheckEnabled;
    private final Collection<String> targetPreferredAuthSchemes;

    public static class Builder {
        private boolean authenticationEnabled;
        private boolean circularRedirectsAllowed;
        private int connectTimeout;
        private int connectionRequestTimeout;
        private boolean contentCompressionEnabled;
        private String cookieSpec;
        private boolean expectContinueEnabled;
        private InetAddress localAddress;
        private int maxRedirects;
        private boolean normalizeUri;
        private HttpHost proxy;
        private Collection<String> proxyPreferredAuthSchemes;
        private boolean redirectsEnabled;
        private boolean relativeRedirectsAllowed;
        private int socketTimeout;
        private boolean staleConnectionCheckEnabled;
        private Collection<String> targetPreferredAuthSchemes;

        Builder() {
            this.staleConnectionCheckEnabled = false;
            this.redirectsEnabled = true;
            this.maxRedirects = 50;
            this.relativeRedirectsAllowed = true;
            this.authenticationEnabled = true;
            this.connectionRequestTimeout = -1;
            this.connectTimeout = -1;
            this.socketTimeout = -1;
            this.contentCompressionEnabled = true;
            this.normalizeUri = true;
        }

        public RequestConfig build() {
            return new RequestConfig(this.expectContinueEnabled, this.proxy, this.localAddress, this.staleConnectionCheckEnabled, this.cookieSpec, this.redirectsEnabled, this.relativeRedirectsAllowed, this.circularRedirectsAllowed, this.maxRedirects, this.authenticationEnabled, this.targetPreferredAuthSchemes, this.proxyPreferredAuthSchemes, this.connectionRequestTimeout, this.connectTimeout, this.socketTimeout, this.contentCompressionEnabled, this.normalizeUri);
        }

        public Builder setAuthenticationEnabled(boolean r3) {
            this.authenticationEnabled = r3;
            return this;
        }

        public Builder setCircularRedirectsAllowed(boolean r3) {
            this.circularRedirectsAllowed = r3;
            return this;
        }

        public Builder setConnectTimeout(int r3) {
            this.connectTimeout = r3;
            return this;
        }

        public Builder setConnectionRequestTimeout(int r3) {
            this.connectionRequestTimeout = r3;
            return this;
        }

        public Builder setContentCompressionEnabled(boolean r3) {
            this.contentCompressionEnabled = r3;
            return this;
        }

        public Builder setCookieSpec(String r3) {
            this.cookieSpec = r3;
            return this;
        }

        @Deprecated
        public Builder setDecompressionEnabled(boolean r3) {
            this.contentCompressionEnabled = r3;
            return this;
        }

        public Builder setExpectContinueEnabled(boolean r3) {
            this.expectContinueEnabled = r3;
            return this;
        }

        public Builder setLocalAddress(InetAddress r3) {
            this.localAddress = r3;
            return this;
        }

        public Builder setMaxRedirects(int r3) {
            this.maxRedirects = r3;
            return this;
        }

        public Builder setNormalizeUri(boolean r3) {
            this.normalizeUri = r3;
            return this;
        }

        public Builder setProxy(HttpHost r3) {
            this.proxy = r3;
            return this;
        }

        public Builder setProxyPreferredAuthSchemes(Collection<String> r3) {
            this.proxyPreferredAuthSchemes = r3;
            return this;
        }

        public Builder setRedirectsEnabled(boolean r3) {
            this.redirectsEnabled = r3;
            return this;
        }

        public Builder setRelativeRedirectsAllowed(boolean r3) {
            this.relativeRedirectsAllowed = r3;
            return this;
        }

        public Builder setSocketTimeout(int r3) {
            this.socketTimeout = r3;
            return this;
        }

        @Deprecated
        public Builder setStaleConnectionCheckEnabled(boolean r3) {
            this.staleConnectionCheckEnabled = r3;
            return this;
        }

        public Builder setTargetPreferredAuthSchemes(Collection<String> r3) {
            this.targetPreferredAuthSchemes = r3;
            return this;
        }
    }

    static {
        DEFAULT = new Builder().build();
    }

    protected RequestConfig() {
        this(false, null, null, false, null, false, false, false, 0, false, null, null, 0, 0, 0, true, true);
    }

    public static Builder copy(RequestConfig r3) {
        return new Builder().setExpectContinueEnabled(r3.isExpectContinueEnabled()).setProxy(r3.getProxy()).setLocalAddress(r3.getLocalAddress()).setStaleConnectionCheckEnabled(r3.isStaleConnectionCheckEnabled()).setCookieSpec(r3.getCookieSpec()).setRedirectsEnabled(r3.isRedirectsEnabled()).setRelativeRedirectsAllowed(r3.isRelativeRedirectsAllowed()).setCircularRedirectsAllowed(r3.isCircularRedirectsAllowed()).setMaxRedirects(r3.getMaxRedirects()).setAuthenticationEnabled(r3.isAuthenticationEnabled()).setTargetPreferredAuthSchemes(r3.getTargetPreferredAuthSchemes()).setProxyPreferredAuthSchemes(r3.getProxyPreferredAuthSchemes()).setConnectionRequestTimeout(r3.getConnectionRequestTimeout()).setConnectTimeout(r3.getConnectTimeout()).setSocketTimeout(r3.getSocketTimeout()).setDecompressionEnabled(r3.isDecompressionEnabled()).setContentCompressionEnabled(r3.isContentCompressionEnabled());
    }

    public static Builder custom() {
        return new Builder();
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    protected /* bridge */ /* synthetic */ Object m331clone() throws CloneNotSupportedException {
        return clone();
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public int getConnectionRequestTimeout() {
        return this.connectionRequestTimeout;
    }

    public String getCookieSpec() {
        return this.cookieSpec;
    }

    public InetAddress getLocalAddress() {
        return this.localAddress;
    }

    public int getMaxRedirects() {
        return this.maxRedirects;
    }

    public HttpHost getProxy() {
        return this.proxy;
    }

    public Collection<String> getProxyPreferredAuthSchemes() {
        return this.proxyPreferredAuthSchemes;
    }

    public int getSocketTimeout() {
        return this.socketTimeout;
    }

    public Collection<String> getTargetPreferredAuthSchemes() {
        return this.targetPreferredAuthSchemes;
    }

    public boolean isAuthenticationEnabled() {
        return this.authenticationEnabled;
    }

    public boolean isCircularRedirectsAllowed() {
        return this.circularRedirectsAllowed;
    }

    public boolean isContentCompressionEnabled() {
        return this.contentCompressionEnabled;
    }

    @Deprecated
    public boolean isDecompressionEnabled() {
        return this.contentCompressionEnabled;
    }

    public boolean isExpectContinueEnabled() {
        return this.expectContinueEnabled;
    }

    public boolean isNormalizeUri() {
        return this.normalizeUri;
    }

    public boolean isRedirectsEnabled() {
        return this.redirectsEnabled;
    }

    public boolean isRelativeRedirectsAllowed() {
        return this.relativeRedirectsAllowed;
    }

    @Deprecated
    public boolean isStaleConnectionCheckEnabled() {
        return this.staleConnectionCheckEnabled;
    }

    public String toString() {
        return "[expectContinueEnabled=" + this.expectContinueEnabled + ", proxy=" + this.proxy + ", localAddress=" + this.localAddress + ", cookieSpec=" + this.cookieSpec + ", redirectsEnabled=" + this.redirectsEnabled + ", relativeRedirectsAllowed=" + this.relativeRedirectsAllowed + ", maxRedirects=" + this.maxRedirects + ", circularRedirectsAllowed=" + this.circularRedirectsAllowed + ", authenticationEnabled=" + this.authenticationEnabled + ", targetPreferredAuthSchemes=" + this.targetPreferredAuthSchemes + ", proxyPreferredAuthSchemes=" + this.proxyPreferredAuthSchemes + ", connectionRequestTimeout=" + this.connectionRequestTimeout + ", connectTimeout=" + this.connectTimeout + ", socketTimeout=" + this.socketTimeout + ", contentCompressionEnabled=" + this.contentCompressionEnabled + ", normalizeUri=" + this.normalizeUri + "]";
    }

    RequestConfig(boolean r3, HttpHost r4, InetAddress r5, boolean r6, String r7, boolean r8, boolean r9, boolean r10, int r11, boolean r12, Collection<String> r13, Collection<String> r14, int r15, int r16, int r17, boolean r18, boolean r19) {
        this.expectContinueEnabled = r3;
        this.proxy = r4;
        this.localAddress = r5;
        this.staleConnectionCheckEnabled = r6;
        this.cookieSpec = r7;
        this.redirectsEnabled = r8;
        this.relativeRedirectsAllowed = r9;
        this.circularRedirectsAllowed = r10;
        this.maxRedirects = r11;
        this.authenticationEnabled = r12;
        this.targetPreferredAuthSchemes = r13;
        this.proxyPreferredAuthSchemes = r14;
        this.connectionRequestTimeout = r15;
        this.connectTimeout = r16;
        this.socketTimeout = r17;
        this.contentCompressionEnabled = r18;
        this.normalizeUri = r19;
    }

    protected RequestConfig clone() throws CloneNotSupportedException {
        return (RequestConfig) super.clone();
    }
}
