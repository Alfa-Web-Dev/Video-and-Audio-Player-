package androidx.webkit;

import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewMediaIntegrityApiStatusConfig {
    public static final int WEBVIEW_MEDIA_INTEGRITY_API_DISABLED = 0;
    public static final int WEBVIEW_MEDIA_INTEGRITY_API_ENABLED = 2;
    public static final int WEBVIEW_MEDIA_INTEGRITY_API_ENABLED_WITHOUT_APP_IDENTITY = 1;
    private final int mDefaultStatus;
    private final Map<String, Integer> mOverrideRules;

    public static final class Builder {
        private final int mDefaultStatus;
        private Map<String, Integer> mOverrideRules;

        public Builder(int r3) {
            this.mDefaultStatus = r3;
            this.mOverrideRules = new HashMap();
        }

        static /* bridge */ /* synthetic */ int a(Builder r3) {
            return r3.mDefaultStatus;
        }

        static /* bridge */ /* synthetic */ Map b(Builder r3) {
            return r3.mOverrideRules;
        }

        public Builder addOverrideRule(String r3, int r4) {
            this.mOverrideRules.put(r3, Integer.valueOf(r4));
            return this;
        }

        public WebViewMediaIntegrityApiStatusConfig build() {
            return new WebViewMediaIntegrityApiStatusConfig(this);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public Builder setOverrideRules(Map<String, Integer> r3) {
            this.mOverrideRules = r3;
            return this;
        }
    }

    public WebViewMediaIntegrityApiStatusConfig(Builder r3) {
        this.mDefaultStatus = Builder.a(r3);
        this.mOverrideRules = Builder.b(r3);
    }

    public int getDefaultStatus() {
        return this.mDefaultStatus;
    }

    public Map<String, Integer> getOverrideRules() {
        return this.mOverrideRules;
    }
}
