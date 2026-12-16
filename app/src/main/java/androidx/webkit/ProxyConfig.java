package androidx.webkit;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ProxyConfig {
    private static final String BYPASS_RULE_REMOVE_IMPLICIT = "<-loopback>";
    private static final String BYPASS_RULE_SIMPLE_NAMES = "<local>";
    private static final String DIRECT = "direct://";
    public static final String MATCH_ALL_SCHEMES = "*";
    public static final String MATCH_HTTP = "http";
    public static final String MATCH_HTTPS = "https";
    private final List<String> mBypassRules;
    private final List<ProxyRule> mProxyRules;
    private final boolean mReverseBypass;

    public static final class Builder {
        private final List<String> mBypassRules;
        private final List<ProxyRule> mProxyRules;
        private boolean mReverseBypass;

        public Builder() {
            this.mReverseBypass = false;
            this.mProxyRules = new ArrayList();
            this.mBypassRules = new ArrayList();
        }

        private List<String> bypassRules() {
            return this.mBypassRules;
        }

        private List<ProxyRule> proxyRules() {
            return this.mProxyRules;
        }

        private boolean reverseBypass() {
            return this.mReverseBypass;
        }

        public Builder addBypassRule(String r3) {
            this.mBypassRules.add(r3);
            return this;
        }

        public Builder addDirect(String r4) {
            this.mProxyRules.add(new ProxyRule(r4, ProxyConfig.DIRECT));
            return this;
        }

        public Builder addProxyRule(String r3) {
            this.mProxyRules.add(new ProxyRule(r3));
            return this;
        }

        public ProxyConfig build() {
            return new ProxyConfig(proxyRules(), bypassRules(), reverseBypass());
        }

        public Builder bypassSimpleHostnames() {
            return addBypassRule(ProxyConfig.BYPASS_RULE_SIMPLE_NAMES);
        }

        public Builder removeImplicitRules() {
            return addBypassRule(ProxyConfig.BYPASS_RULE_REMOVE_IMPLICIT);
        }

        public Builder setReverseBypassEnabled(boolean r3) {
            this.mReverseBypass = r3;
            return this;
        }

        public Builder addDirect() {
            return addDirect(ProxyConfig.MATCH_ALL_SCHEMES);
        }

        public Builder addProxyRule(String r3, String r4) {
            this.mProxyRules.add(new ProxyRule(r4, r3));
            return this;
        }

        public Builder(ProxyConfig r3) {
            this.mReverseBypass = false;
            this.mProxyRules = r3.getProxyRules();
            this.mBypassRules = r3.getBypassRules();
            this.mReverseBypass = r3.isReverseBypassEnabled();
        }
    }

    public static final class ProxyRule {
        private final String mSchemeFilter;
        private final String mUrl;

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public ProxyRule(String r3, String r4) {
            this.mSchemeFilter = r3;
            this.mUrl = r4;
        }

        public String getSchemeFilter() {
            return this.mSchemeFilter;
        }

        public String getUrl() {
            return this.mUrl;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public ProxyRule(String r3) {
            this(ProxyConfig.MATCH_ALL_SCHEMES, r3);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ProxyScheme {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProxyConfig(List<ProxyRule> r3, List<String> r4, boolean r5) {
        this.mProxyRules = r3;
        this.mBypassRules = r4;
        this.mReverseBypass = r5;
    }

    public List<String> getBypassRules() {
        return Collections.unmodifiableList(this.mBypassRules);
    }

    public List<ProxyRule> getProxyRules() {
        return Collections.unmodifiableList(this.mProxyRules);
    }

    public boolean isReverseBypassEnabled() {
        return this.mReverseBypass;
    }
}
