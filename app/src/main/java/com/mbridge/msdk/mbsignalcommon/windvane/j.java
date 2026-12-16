package com.mbridge.msdk.mbsignalcommon.windvane;

import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class j extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WindVaneWebView f55013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f55014b;

    public j(WindVaneWebView r3) {
        this.f55013a = r3;
    }

    public void a(c r3) {
        this.f55014b = r3;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage r8) {
        if (r8.messageLevel() != ConsoleMessage.MessageLevel.LOG) goto L5;
        b r3 = this.f55013a.getSignalCommunication();
        if (r3 == null) goto L20;
        String r4 = r8.message();
        if (TextUtils.isEmpty(r4) == false) goto L11;
    L18:
        return false;
    L11:
        if (r4.startsWith("mv://") == false) goto L18;
        q0.a("H5_ENTRY", "onConsoleMessage: message.length() = " + r4.length() + " " + r4);
        if (r4.contains("wv_hybrid:") == false) goto L20;
        if (r3.b("wv_hybrid:") == false) goto L20;
        String r9 = r4.substring(0, r4.lastIndexOf(" ") + 1);
        q0.a("H5_ENTRY", "message = " + r9);
        r3.a(r9);
        return true;
    L20:
        return super.onConsoleMessage(r8);
    L5:
        return super.onConsoleMessage(r8);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView r3, String r4, String r5, String r6, JsPromptResult r7) {
        q0.b("H5_ENTRY", r5 + "");
        b r8 = this.f55013a.getSignalCommunication();
        if (r8 == null) goto L9;
        if (r6 != null) goto L6;
        return false;
    L6:
        if (r8.b(r6) == false) goto L12;
        r8.a(r5);
        r7.confirm("");
        return true;
    L12:
        return false;
    L9:
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView r3, int r4) {
        super.onProgressChanged(r3, r4);
        c r5 = this.f55014b;
        if (r5 == null) goto L6;
        r5.onProgressChanged(r3, r4);
        return;
    }
}
