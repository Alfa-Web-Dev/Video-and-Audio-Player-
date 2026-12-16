package androidx.webkit;

import android.webkit.WebView;
import androidx.annotation.RestrictTo;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class JavaScriptExecutionWorld {
    public static final String PAGE_WORLD_NAME = "";
    private final String mName;
    private final WebView mWebView;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public JavaScriptExecutionWorld(String r3, WebView r4) {
        this.mName = r3;
        this.mWebView = r4;
    }

    void checkWebviewRegistration(WebView r3) {
        if (this.mWebView != r3) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("The world is not associated with the webview");
    }

    public boolean equals(Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (this != r5) goto L9;
        return true;
    L9:
        if ((r5 instanceof JavaScriptExecutionWorld) == false) goto L15;
        JavaScriptExecutionWorld r6 = (JavaScriptExecutionWorld) r5;
        if (Objects.equals(this.mName, r6.mName) == false) goto L15;
        if (Objects.equals(this.mWebView, r6.mWebView) == false) goto L15;
        return true;
    L15:
        return false;
    }

    String getName() {
        return this.mName;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.mName, this.mWebView});
    }
}
