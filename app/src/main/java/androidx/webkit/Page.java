package androidx.webkit;

import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebViewPageBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class Page {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final WebViewPageBoundaryInterface mPageImpl;

    static {
    }

    private Page(WebViewPageBoundaryInterface r3) {
        this.mPageImpl = r3;
    }

    public static /* synthetic */ Object a(WebViewPageBoundaryInterface r3) {
        return new Page(r3);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Page forInvocationHandler(InvocationHandler r3) {
        final WebViewPageBoundaryInterface r4 = (WebViewPageBoundaryInterface) BoundaryInterfaceReflectionUtil.a(WebViewPageBoundaryInterface.class, r3);
        Object r5 = r4.getOrCreatePeer(new c(r4));
        Objects.requireNonNull(r5);
        return (Page) r5;
    }

    public String getUrl() {
        return this.mPageImpl.getUrl();
    }
}
