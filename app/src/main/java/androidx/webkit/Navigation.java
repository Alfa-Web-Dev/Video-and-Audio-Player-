package androidx.webkit;

import androidx.annotation.RestrictTo;
import androidx.webkit.internal.WebResourceErrorImpl;
import androidx.webkit.internal.WebViewFeatureInternal;
import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebViewNavigationBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class Navigation {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final WebViewNavigationBoundaryInterface mNavigationImpl;
    Page mPage;

    static {
    }

    private Navigation(WebViewNavigationBoundaryInterface r3) {
        this.mNavigationImpl = r3;
    }

    public static /* synthetic */ Object a(WebViewNavigationBoundaryInterface r3) {
        return new Navigation(r3);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Navigation forInvocationHandler(InvocationHandler r3) {
        final WebViewNavigationBoundaryInterface r4 = (WebViewNavigationBoundaryInterface) BoundaryInterfaceReflectionUtil.a(WebViewNavigationBoundaryInterface.class, r3);
        Object r5 = r4.getOrCreatePeer(new a(r4));
        Objects.requireNonNull(r5);
        return (Navigation) r5;
    }

    public boolean didCommit() {
        return this.mNavigationImpl.didCommit();
    }

    public boolean didCommitErrorPage() {
        return this.mNavigationImpl.didCommitErrorPage();
    }

    public Page getPage() {
        if (this.mNavigationImpl.getPage() != null) goto L7;
        return null;
    L7:
        if (this.mPage != null) goto L10;
        this.mPage = Page.forInvocationHandler(this.mNavigationImpl.getPage());
    L10:
        return this.mPage;
    }

    public int getStatusCode() {
        return this.mNavigationImpl.getStatusCode();
    }

    public String getUrl() {
        return this.mNavigationImpl.getUrl();
    }

    public WebResourceErrorCompat getWebResourceError() {
        if (WebViewFeatureInternal.NAVIGATION_GET_WEB_RESOURCE_ERROR.isSupportedByWebView() == false) goto L11;
        if (this.mNavigationImpl.getWebResourceError() != null) goto L9;
        return null;
    L9:
        return new WebResourceErrorImpl(this.mNavigationImpl.getWebResourceError());
    L11:
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public boolean isBack() {
        return this.mNavigationImpl.isBack();
    }

    public boolean isForward() {
        return this.mNavigationImpl.isForward();
    }

    public boolean isHistory() {
        return this.mNavigationImpl.isHistory();
    }

    public boolean isReload() {
        return this.mNavigationImpl.isReload();
    }

    public boolean isRestore() {
        return this.mNavigationImpl.isRestore();
    }

    public boolean isSameDocument() {
        return this.mNavigationImpl.isSameDocument();
    }

    public boolean wasInitiatedByPage() {
        return this.mNavigationImpl.wasInitiatedByPage();
    }
}
