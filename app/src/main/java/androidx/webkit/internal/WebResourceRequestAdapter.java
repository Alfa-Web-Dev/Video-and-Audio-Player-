package androidx.webkit.internal;

import org.chromium.support_lib_boundary.WebResourceRequestBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public class WebResourceRequestAdapter {
    private final WebResourceRequestBoundaryInterface mBoundaryInterface;

    public WebResourceRequestAdapter(WebResourceRequestBoundaryInterface r3) {
        this.mBoundaryInterface = r3;
    }

    public boolean isRedirect() {
        return this.mBoundaryInterface.isRedirect();
    }
}
