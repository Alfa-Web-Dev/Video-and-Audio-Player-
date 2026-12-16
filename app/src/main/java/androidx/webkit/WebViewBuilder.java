package androidx.webkit;

import android.content.Context;
import android.webkit.WebView;
import androidx.annotation.RequiresOptIn;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.webkit.internal.WebViewFeatureInternal;
import androidx.webkit.internal.WebViewGlueCommunicator;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebViewBuilderBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
@Experimental
public final class WebViewBuilder {
    public static final int PRESET_LEGACY = 0;
    private final List<RestrictionAllowlist> mAllowLists;
    WebViewBuilderBoundaryInterface mBuilderStateBoundary;
    private String mProfileName;
    private boolean mRestrictJavascriptInterface;

    @Target({ElementType.METHOD, ElementType.TYPE, ElementType.FIELD})
    @RequiresOptIn(level = RequiresOptIn.Level.ERROR)
    @Retention(RetentionPolicy.CLASS)
    public @interface Experimental {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface Preset {
    }

    public WebViewBuilder(int r4) {
        this.mAllowLists = new ArrayList();
        if (r4 != 0) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Invalid preset: " + r4);
    }

    private WebViewBuilderBoundaryInterface getBuilderStateBoundary() {
        if (this.mBuilderStateBoundary != null) goto L6;
        this.mBuilderStateBoundary = WebViewGlueCommunicator.getFactory().getWebViewBuilder();
    L6:
        return this.mBuilderStateBoundary;
    }

    private WebViewBuilderBoundaryInterface.Config makeConfig() {
        WebViewBuilderBoundaryInterface.Config r3 = new WebViewBuilderBoundaryInterface.Config();
        r3.restrictJavascriptInterface = this.mRestrictJavascriptInterface;
        r3.profileName = this.mProfileName;
        Iterator<RestrictionAllowlist> r4 = this.mAllowLists.iterator();     // Catch: RuntimeException -> L8
    L5:
        if (r4.hasNext() == false) goto L10;
        r4.next().configure(r3);     // Catch: RuntimeException -> L8
        goto L5
    L10:
        return r3;
    L8:
        e = move-exception;
        throw new WebViewBuilderException(e);
    }

    public WebViewBuilder addAllowlist(RestrictionAllowlist r3) {
        this.mAllowLists.add(r3);
        return this;
    }

    @UiThread
    public <T extends WebView> T applyTo(T r3) {
        if (WebViewFeatureInternal.WEBVIEW_BUILDER_V2.isSupportedByWebView() == false) goto L13;
        getBuilderStateBoundary().applyTo(r3, makeConfig());     // Catch: RuntimeException -> L7 IllegalStateException -> L10
        return r3;
    L10:
        e = move-exception;
        throw e;
    L7:
        e = move-exception;
        throw new WebViewBuilderException(e);
    L13:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    @UiThread
    public WebView build(Context r3) {
        if (WebViewFeatureInternal.WEBVIEW_BUILDER_V1.isSupportedByWebView() == false) goto L11;
        return getBuilderStateBoundary().build(r3, makeConfig());
    L7:
        e = move-exception;
        throw new WebViewBuilderException(e);
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public WebViewBuilder restrictJavaScriptInterfaces() {
        this.mRestrictJavascriptInterface = true;
        return this;
    }

    public WebViewBuilder setProfile(String r3) {
        this.mProfileName = r3;
        return this;
    }
}
