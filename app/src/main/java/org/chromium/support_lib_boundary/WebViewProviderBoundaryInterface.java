package org.chromium.support_lib_boundary;

import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.jspecify.annotations.NullMarked;

/* JADX INFO: loaded from: classes7.dex */
@NullMarked
public interface WebViewProviderBoundaryInterface {

    @Retention(RetentionPolicy.SOURCE)
    public @interface JavaScriptInjectionTime {
        public static final int DOCUMENT_END = 1;
        public static final int DOCUMENT_START = 0;
    }

    InvocationHandler addDocumentStartJavaScript(String r3, String[] r4);

    InvocationHandler addJavaScriptOnEvent(String r3, String[] r4, int r5, String r6);

    void addWebMessageListener(String r3, String[] r4, InvocationHandler r5);

    void addWebMessageListener(String r3, String[] r4, InvocationHandler r5, String r6);

    void addWebViewNavigationListener(Executor r3, InvocationHandler r4);

    InvocationHandler[] createWebMessageChannel();

    int getJavaScriptWorld(String r3);

    InvocationHandler getProfile();

    WebChromeClient getWebChromeClient();

    WebViewClient getWebViewClient();

    InvocationHandler getWebViewNavigationClient();

    InvocationHandler getWebViewRenderer();

    InvocationHandler getWebViewRendererClient();

    void insertVisualStateCallback(long r3, InvocationHandler r4);

    boolean isAudioMuted();

    InvocationHandler navigate(String r3, InvocationHandler r4);

    void postMessageToMainFrame(InvocationHandler r3, Uri r4);

    void prerenderUrl(String r3, CancellationSignal r4, Executor r5, ValueCallback<Void> r6, ValueCallback<Throwable> r7);

    void prerenderUrl(String r3, CancellationSignal r4, Executor r5, InvocationHandler r6, ValueCallback<Void> r7, ValueCallback<Throwable> r8);

    void removeWebMessageListener(String r3);

    void removeWebMessageListener(String r3, String r4);

    void removeWebViewNavigationListener(InvocationHandler r3);

    void saveState(Bundle r3, int r4, boolean r5);

    void setAudioMuted(boolean r3);

    void setProfile(String r3);

    void setWebViewNavigationClient(InvocationHandler r3);

    void setWebViewRendererClient(InvocationHandler r3);
}
