package com.mbridge.msdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.f1;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.foundation.webview.b;

/* JADX INFO: loaded from: classes5.dex */
public class DomainMBCommonActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f51370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BrowserView.e f51371b;
    protected BrowserView browserView;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CampaignEx f51372c;

    class a implements BrowserView.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DomainMBCommonActivity f51373a;

        a(DomainMBCommonActivity r3) {
            this.f51373a = r3;
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
        public void a(WebView r3, String r4) {
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
        public void onPageFinished(WebView r3, String r4) {
            q0.b("MBCommonActivity", "onPageFinished  " + r4);
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
        public void onPageStarted(WebView r3, String r4, Bitmap r5) {
            q0.b("MBCommonActivity", "onPageStarted  " + r4);
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
        public void onReceivedError(WebView r3, int r4, String r5, String r6) {
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
        public boolean shouldOverrideUrlLoading(WebView r3, String r4) {
            q0.b("MBCommonActivity", "shouldOverrideUrlLoading  " + r4);
            if (u0.a.b(r4) == false) goto L8;
            if (u0.a.a(this.f51373a, r4, null) == false) goto L8;
            this.f51373a.finish();
        L8:
            return DomainMBCommonActivity.a(this.f51373a, r3, r4);
        }

        @Override // com.mbridge.msdk.foundation.webview.BrowserView.e
        public void a() {
            this.f51373a.finish();
        }
    }

    public DomainMBCommonActivity() {
        this.f51370a = "";
        this.f51371b = new a(this);
    }

    static /* synthetic */ boolean a(DomainMBCommonActivity r3, WebView r4, String r5) {
        return r3.a(r4, r5);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle r3) {
        super.onCreate(r3);
        requestWindowFeature(1);     // Catch: Throwable -> L5
    L8:
        if (c.n().d() != null) goto L10;
        c.n().b(getApplicationContext());
    L10:
        c.n().a(this);
        a();
        return;
    L5:
        th = move-exception;
        q0.b("MBCommonActivity", th.getMessage());
        goto L8
    }

    private void a() {
        String r3 = getIntent().getStringExtra("url");
        this.f51370a = r3;
        if (TextUtils.isEmpty(r3) == true) goto L14;
        this.f51372c = (CampaignEx) getIntent().getSerializableExtra("mvcommon");
        if (b.f54331a.containsKey(this.f51370a) == false) goto L9;
        BrowserView r4 = b.f54331a.get(this.f51370a);
        this.browserView = r4;
        if (r4 == null) goto L10;
        r4.setListener(this.f51371b);
    L10:
        BrowserView r5 = this.browserView;
        if (r5 == null) goto L16;
        f1.a(r5);
        setContentView(this.browserView);
        return;
    L16:
        return;
    L9:
        BrowserView r6 = new BrowserView(this, this.f51372c);
        this.browserView = r6;
        r6.setListener(this.f51371b);
        this.browserView.loadUrl(this.f51370a);
        goto L10
    L14:
        Toast.makeText(this, "Error: no data", 0).show();
    }

    private boolean a(WebView r10, String r11) {
        boolean r4 = false;
    L17:
        th = move-exception;
        q0.b("MBCommonActivity", th.getMessage());
        return false;
    L4:
        if (TextUtils.isEmpty(r11) == false) goto L6;
        return false;
    L6:
        Uri r5 = Uri.parse(r11);     // Catch: Throwable -> L17
        if (r5.getScheme().equals("http") == false) goto L9;
    L70:
        return false;
    L9:
        if (r5.getScheme().equals("https") == true) goto L70;
        if (r5.getScheme().equals("intent") == false) goto L15;
    L19:
        String r6 = null;
        if (r5.getScheme().equals("intent") == false) goto L23;
        Intent r3 = Intent.parseUri(r11, 1);     // Catch: Throwable -> L17
    L26:
        if (r3 == null) goto L28;
        r3.setComponent(null);     // Catch: Throwable -> L17
        r3.setSelector(null);     // Catch: Throwable -> L17
    L28:
        if (r3 != null) goto L74;
        String r7 = "";
    L34:
        if (TextUtils.isEmpty(r7) == false) goto L36;
    L42:
        if (r3 == null) goto L47;
        r6 = r3.getStringExtra("browser_fallback_url");     // Catch: Throwable -> L44
    L44:
        th = move-exception;
        q0.b("MBCommonActivity", th.getMessage());     // Catch: Throwable -> L17
    L58:
        if (com.mbridge.msdk.click.c.d(this, r11) == false) goto L62;
        q0.b("MBCommonActivity", "openDeepLink");     // Catch: Throwable -> L17
        finish();     // Catch: Throwable -> L17
        return true;
    L62:
        if (TextUtils.isEmpty(r11) == true) goto L70;
        if (r11.startsWith("http") == false) goto L66;
    L67:
        r4 = true;
    L69:
        return !r4;
    L66:
        if (r11.startsWith("https") == false) goto L69;
    L47:
        if (TextUtils.isEmpty(r6) == true) goto L58;
        Uri r8 = Uri.parse(r11);     // Catch: Throwable -> L44
        if (r8.getScheme().equals("http") == false) goto L51;
    L54:
        r10.loadUrl(r6);     // Catch: Throwable -> L44
        return false;
    L51:
        if (r8.getScheme().equals("https") == true) goto L54;
        r11 = r6;
        goto L58
    L36:
        if (getPackageManager().getLaunchIntentForPackage(r7) == null) goto L42;
        if (r3 == null) goto L39;
        r3.setFlags(268435456);     // Catch: Throwable -> L30
    L39:
        startActivityForResult(r3, 0);     // Catch: Throwable -> L30
        finish();     // Catch: Throwable -> L30
        return true;
    L30:
        th = move-exception;
        q0.b("MBCommonActivity", th.getMessage());     // Catch: Throwable -> L17
        goto L42
    L74:
        r7 = r3.getPackage();     // Catch: Throwable -> L30
        goto L34
    L23:
        if (r5.getScheme().equals("android-app") == false) goto L25;
        r3 = Intent.parseUri(r11, 2);     // Catch: Throwable -> L17
        goto L26
    L25:
        r3 = null;
        goto L26
    L15:
        if (r5.getScheme().equals("android-app") == false) goto L58;
        goto L19
    }
}
