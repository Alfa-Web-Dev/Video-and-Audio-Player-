package androidx.webkit.internal;

import java.util.List;
import org.chromium.support_lib_boundary.WebViewCookieManagerBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public class CookieManagerAdapter {
    private final WebViewCookieManagerBoundaryInterface mBoundaryInterface;

    public CookieManagerAdapter(WebViewCookieManagerBoundaryInterface r3) {
        this.mBoundaryInterface = r3;
    }

    public List<String> getCookieInfo(String r3) {
        return this.mBoundaryInterface.getCookieInfo(r3);
    }
}
