package androidx.webkit.internal;

import android.os.Build;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ApiFeature implements ConditionallySupportedFeature {
    private static final Set<ApiFeature> sValues = null;
    private final String mInternalFeatureValue;
    private final String mPublicFeatureValue;

    private static class LAZY_HOLDER {
        static final Set<String> WEBVIEW_APK_FEATURES = null;

        static {
            WEBVIEW_APK_FEATURES = new HashSet(Arrays.asList(WebViewGlueCommunicator.getFactory().getWebViewFeatures()));
        }

        private LAZY_HOLDER() {
        }
    }

    public static class M extends ApiFeature {
        M(String r3, String r4) {
            super(r3, r4);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean isSupportedByFramework() {
            return true;
        }
    }

    public static class N extends ApiFeature {
        N(String r3, String r4) {
            super(r3, r4);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean isSupportedByFramework() {
            return true;
        }
    }

    public static class NoFramework extends ApiFeature {
        NoFramework(String r3, String r4) {
            super(r3, r4);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean isSupportedByFramework() {
            return false;
        }
    }

    public static class NoFrameworkInternal extends ApiFeature {
        private static final String PUBLIC_NAME = "IMPLEMENTATION_ONLY_FEATURE";

        NoFrameworkInternal(String r3) {
            super(PUBLIC_NAME, r3);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean isSupportedByFramework() {
            return false;
        }
    }

    public static class O extends ApiFeature {
        O(String r3, String r4) {
            super(r3, r4);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean isSupportedByFramework() {
            if (Build.VERSION.SDK_INT < 26) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public static class O_MR1 extends ApiFeature {
        O_MR1(String r3, String r4) {
            super(r3, r4);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean isSupportedByFramework() {
            if (Build.VERSION.SDK_INT < 27) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public static class P extends ApiFeature {
        P(String r3, String r4) {
            super(r3, r4);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean isSupportedByFramework() {
            if (Build.VERSION.SDK_INT < 28) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public static class Q extends ApiFeature {
        Q(String r3, String r4) {
            super(r3, r4);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean isSupportedByFramework() {
            if (Build.VERSION.SDK_INT < 29) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public static class T extends ApiFeature {
        T(String r3, String r4) {
            super(r3, r4);
        }

        @Override // androidx.webkit.internal.ApiFeature
        public final boolean isSupportedByFramework() {
            if (Build.VERSION.SDK_INT < 33) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        sValues = new HashSet();
    }

    ApiFeature(String r3, String r4) {
        this.mPublicFeatureValue = r3;
        this.mInternalFeatureValue = r4;
        sValues.add(this);
    }

    @VisibleForTesting
    public static Set<String> getWebViewApkFeaturesForTesting() {
        return LAZY_HOLDER.WEBVIEW_APK_FEATURES;
    }

    public static Set<ApiFeature> values() {
        return Collections.unmodifiableSet(sValues);
    }

    @Override // androidx.webkit.internal.ConditionallySupportedFeature
    public String getPublicFeatureName() {
        return this.mPublicFeatureValue;
    }

    @Override // androidx.webkit.internal.ConditionallySupportedFeature
    public boolean isSupported() {
        if (isSupportedByFramework() == false) goto L5;
        return true;
    L5:
        if (isSupportedByWebView() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public abstract boolean isSupportedByFramework();

    public boolean isSupportedByWebView() {
        return BoundaryInterfaceReflectionUtil.b(LAZY_HOLDER.WEBVIEW_APK_FEATURES, this.mInternalFeatureValue);
    }
}
