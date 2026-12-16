package com.mbridge.msdk.mbsignalcommon.commonwebview;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class a extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<WebChromeClient> f54923a;

    public a() {
        this.f54923a = new CopyOnWriteArrayList();
    }

    public void a(WebChromeClient r3) {
        this.f54923a.add(r3);
    }

    public void b(WebChromeClient r3) {
        this.f54923a.remove(r3);
    }

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        return super.getDefaultVideoPoster();
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        return super.getVideoLoadingProgressView();
    }

    @Override // android.webkit.WebChromeClient
    public void getVisitedHistory(ValueCallback<String[]> r3) {
        super.getVisitedHistory(r3);
    }

    @Override // android.webkit.WebChromeClient
    public void onCloseWindow(WebView r3) {
        Iterator<WebChromeClient> r4 = this.f54923a.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().onCloseWindow(r3);
        goto L4
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public void onConsoleMessage(String r3, int r4, String r5) {
        Iterator<WebChromeClient> r6 = this.f54923a.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r6.next().onConsoleMessage(r3, r4, r5);
        goto L4
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView r4, boolean r5, boolean r6, Message r7) {
        Iterator<WebChromeClient> r3 = this.f54923a.iterator();
        boolean r8 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r8 = r3.next().onCreateWindow(r4, r5, r6, r7);
        goto L4
    L6:
        return r8;
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public void onExceededDatabaseQuota(String r13, String r14, long r15, long r17, long r19, WebStorage.QuotaUpdater r21) {
        Iterator<WebChromeClient> r3 = this.f54923a.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().onExceededDatabaseQuota(r13, r14, r15, r17, r19, r21);
        goto L4
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsHidePrompt() {
        Iterator<WebChromeClient> r3 = this.f54923a.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().onGeolocationPermissionsHidePrompt();
        goto L4
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String r3, GeolocationPermissions.Callback r4) {
        Iterator<WebChromeClient> r5 = this.f54923a.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().onGeolocationPermissionsShowPrompt(r3, r4);
        goto L4
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        Iterator<WebChromeClient> r3 = this.f54923a.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().onHideCustomView();
        goto L4
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView r4, String r5, String r6, JsResult r7) {
        Iterator<WebChromeClient> r3 = this.f54923a.iterator();
        boolean r8 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r8 = r3.next().onJsAlert(r4, r5, r6, r7);
        goto L4
    L6:
        return r8;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView r4, String r5, String r6, JsResult r7) {
        Iterator<WebChromeClient> r3 = this.f54923a.iterator();
        boolean r8 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r8 = r3.next().onJsBeforeUnload(r4, r5, r6, r7);
        goto L4
    L6:
        return r8;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView r4, String r5, String r6, JsResult r7) {
        Iterator<WebChromeClient> r3 = this.f54923a.iterator();
        boolean r8 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r8 = r3.next().onJsConfirm(r4, r5, r6, r7);
        goto L4
    L6:
        return r8;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView r9, String r10, String r11, String r12, JsPromptResult r13) {
        Iterator<WebChromeClient> r3 = this.f54923a.iterator();
        boolean r4 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r4 = r3.next().onJsPrompt(r9, r10, r11, r12, r13);
        goto L4
    L6:
        return r4;
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public boolean onJsTimeout() {
        Iterator<WebChromeClient> r3 = this.f54923a.iterator();
        boolean r4 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r4 = r3.next().onJsTimeout();
        goto L4
    L6:
        return r4;
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest r3) {
        Iterator<WebChromeClient> r4 = this.f54923a.iterator();     // Catch: Exception -> L7
    L4:
        if (r4.hasNext() == false) goto L9;
        r4.next().onPermissionRequest(r3);     // Catch: Exception -> L7
        goto L4
    L9:
        return;
    L7:
        e = move-exception;
        q0.b("CommonWebChromeClient", e.getMessage());
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequestCanceled(PermissionRequest r3) {
        Iterator<WebChromeClient> r4 = this.f54923a.iterator();     // Catch: Exception -> L7
    L4:
        if (r4.hasNext() == false) goto L9;
        r4.next().onPermissionRequestCanceled(r3);     // Catch: Exception -> L7
        goto L4
    L9:
        return;
    L7:
        e = move-exception;
        q0.b("CommonWebChromeClient", e.getMessage());
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView r3, int r4) {
        Iterator<WebChromeClient> r5 = this.f54923a.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().onProgressChanged(r3, r4);
        goto L4
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedIcon(WebView r3, Bitmap r4) {
        Iterator<WebChromeClient> r5 = this.f54923a.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().onReceivedIcon(r3, r4);
        goto L4
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView r3, String r4) {
        Iterator<WebChromeClient> r5 = this.f54923a.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().onReceivedTitle(r3, r4);
        goto L4
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTouchIconUrl(WebView r3, String r4, boolean r5) {
        Iterator<WebChromeClient> r6 = this.f54923a.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r6.next().onReceivedTouchIconUrl(r3, r4, r5);
        goto L4
    }

    @Override // android.webkit.WebChromeClient
    public void onRequestFocus(WebView r3) {
        Iterator<WebChromeClient> r4 = this.f54923a.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r4.next().onRequestFocus(r3);
        goto L4
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View r3, WebChromeClient.CustomViewCallback r4) {
        Iterator<WebChromeClient> r5 = this.f54923a.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().onShowCustomView(r3, r4);
        goto L4
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView r4, ValueCallback<Uri[]> r5, WebChromeClient.FileChooserParams r6) {
        boolean r3 = false;
        Iterator<WebChromeClient> r7 = this.f54923a.iterator();     // Catch: Exception -> L8
    L5:
        if (r7.hasNext() == false) goto L10;
        r3 = r7.next().onShowFileChooser(r4, r5, r6);     // Catch: Exception -> L8
        goto L5
    L10:
        return r3;
    L8:
        e = move-exception;
        q0.b("CommonWebChromeClient", e.getMessage());
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage r4) {
        Iterator<WebChromeClient> r3 = this.f54923a.iterator();
        boolean r5 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r5 = r3.next().onConsoleMessage(r4);
        goto L4
    L6:
        return r5;
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public void onShowCustomView(View r3, int r4, WebChromeClient.CustomViewCallback r5) {
        Iterator<WebChromeClient> r6 = this.f54923a.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r6.next().onShowCustomView(r3, r4, r5);
        goto L4
    }
}
