package com.mbridge.msdk.dycreator.baseview.webview.client;

import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.mbridge.msdk.dycreator.baseview.webview.communicator.WebCommunicator;
import com.mbridge.msdk.dycreator.baseview.webview.listener.WebViewEventListener;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class MBWebChromeClient extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f53153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebViewEventListener f53154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WebCommunicator f53155c;

    public MBWebChromeClient() {
        this.f53153a = "MBWebChromeClient";
    }

    private boolean a(String r7) {
    L8:
        th = move-exception;
        q0.b("MBWebChromeClient", th.getMessage());
    L21:
        return false;
    L4:
        if (r7.startsWith("mv:") == true) goto L12;
        if (r7.startsWith("mraid:") == false) goto L21;
    L12:
        if (r7.contains("wv_hybrid:") == false) goto L14;
        r7 = r7.substring(0, r7.lastIndexOf(" ") + 1);     // Catch: Throwable -> L8
    L14:
        q0.a("MBWebChromeClient", "onConsoleMessage: message.length() = " + r7.length() + " " + r7);     // Catch: Throwable -> L8
        if (TextUtils.isEmpty(r7) == true) goto L19;
        WebCommunicator r3 = this.f53155c;     // Catch: Throwable -> L8
        if (r3 == null) goto L19;
        r3.onCommunication(r7);     // Catch: Throwable -> L8
    L19:
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage r3) {
        if (r3.messageLevel() == ConsoleMessage.MessageLevel.LOG) goto L7;
        return super.onConsoleMessage(r3);
    L7:
        if (TextUtils.isEmpty(r3.message()) == true) goto L13;
        if (a(r3.message()) == false) goto L13;
        return true;
    L13:
        return super.onConsoleMessage(r3);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView r3, String r4, String r5, String r6, JsPromptResult r7) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return false;
    L5:
        if (a(r5) == false) goto L10;
        r7.confirm("");
        return true;
    L10:
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView r3, int r4) {
        super.onProgressChanged(r3, r4);
        WebViewEventListener r5 = this.f53154b;
        if (r5 == null) goto L6;
        r5.onProgressChanged(r3, r4);
        return;
    }

    public void setCommunicator(WebCommunicator r3) {
        this.f53155c = r3;
    }

    public void setWebViewEventListener(WebViewEventListener r3) {
        this.f53154b = r3;
    }
}
