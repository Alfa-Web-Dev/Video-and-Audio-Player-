package com.mbridge.msdk.config.component.info.provider.subprovider;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static String f52056d = "UserAgentProvider";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile e f52057e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f52058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f52059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AtomicBoolean f52060c;

    static {
    }

    private e() {
        this.f52058a = "";
        this.f52059b = "";
        this.f52060c = new AtomicBoolean(false);
    }

    public static /* synthetic */ void a(e r3, Context r4) {
        r3.b(r4);
    }

    public static /* synthetic */ void b(e r3, com.mbridge.msdk.config.component.info.provider.listener.a r4) {
        r3.b(r4);
    }

    private String c() {
        String r3 = Build.VERSION.RELEASE;
        String r4 = Build.MODEL;
        String r5 = Build.DISPLAY;
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return "Mozilla/5.0 (Linux; Android 4.0.4; Galaxy Nexus Build/IMM76B) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        StringBuilder r6 = new StringBuilder();
        r6.append("Mozilla/5.0 (Linux; Android ");
        r6.append(r3);
        r6.append("; ");
        r6.append(r4);
        r6.append(" Build/");
        if (TextUtils.isEmpty(r5) == false) goto L9;
        r5 = "";
    L9:
        r6.append(r5);
        r6.append(") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19");
        return r6.toString();
    L13:
        return "Mozilla/5.0 (Linux; Android 4.0.4; Galaxy Nexus Build/IMM76B) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
    }

    public static e d() {
        if (f52057e != null) goto L16;
        monitor-enter(e.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f52057e != null) goto L11;
        f52057e = new e();     // Catch: Throwable -> L9
    L11:
        monitor-exit(e.class);     // Catch: Throwable -> L9
    L16:
        return f52057e;
    }

    private String f() {
        return WebSettings.getDefaultUserAgent(com.mbridge.msdk.foundation.controller.c.n().d());
    L4:
        th = move-exception;
        q0.b(f52056d, th.getMessage(), th);
        return "";
    }

    public String e() {
        if (TextUtils.isEmpty(this.f52058a) == false) goto L9;
        if (TextUtils.isEmpty(this.f52059b) == false) goto L9;
        return c();
    L9:
        if (TextUtils.isEmpty(this.f52058a) == false) goto L17;
        if (TextUtils.isEmpty(this.f52059b) == false) goto L15;
        return "";
    L15:
        return this.f52059b;
    L17:
        return this.f52058a;
    }

    private /* synthetic */ void b(com.mbridge.msdk.config.component.info.provider.listener.a r4) {
        this.f52058a = f();
        b();
        if (TextUtils.isEmpty(this.f52058a) == true) goto L6;
        a(this.f52058a);
    L6:
        if (TextUtils.isEmpty(this.f52058a) == false) goto L8;
        this.f52058a = c();
        a(com.mbridge.msdk.foundation.controller.c.n().d());
    L8:
        if (r4 == null) goto L10;
        HashMap r3 = new HashMap();
        r3.put("userAgent", this.f52058a);
        r4.a(r3);
    L10:
        this.f52060c.set(true);
    }

    public void a(final com.mbridge.msdk.config.component.info.provider.listener.a r3) {
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new h(this, r3));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        q0.b(f52056d, th.getMessage(), th);
    }

    public String a() {
        String r3 = f();     // Catch: Throwable -> L5
        this.f52058a = r3;     // Catch: Throwable -> L5
        if (TextUtils.isEmpty(r3) == true) goto L7;
        a(this.f52058a);     // Catch: Throwable -> L5
    L9:
        if (TextUtils.isEmpty(this.f52058a) == false) goto L11;
        this.f52058a = c();     // Catch: Throwable -> L5
    L11:
        this.f52060c.set(true);     // Catch: Throwable -> L5
    L15:
        return c();
    L7:
        b();     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        q0.b(f52056d, th.getMessage(), th);
        goto L15
    }

    private void a(final Context r3) {
        if (TextUtils.isEmpty(this.f52058a) == true) goto L5;
        return;
    L5:
        com.mbridge.msdk.foundation.same.threadpool.a.c().post(new i(this, r3));
    }

    private /* synthetic */ void b(Context r3) {
        this.f52058a = new WebView(r3).getSettings().getUserAgentString();     // Catch: Throwable -> L4
    L7:
        if (TextUtils.isEmpty(this.f52058a) == false) goto L9;
        this.f52058a = c();
        return;
    L9:
        a(this.f52058a);
        return;
    L4:
        th = move-exception;
        q0.b(f52056d, th.getMessage(), th);
        goto L7
    }

    private void a(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L10;
        Context r4 = com.mbridge.msdk.foundation.controller.c.n().d();
        if (r4 != null) goto L8;
        return;
    L8:
        com.mbridge.msdk.config.component.common.util.b.a(r4).b("userAgent", r3);
        return;
    }

    private void b() {
        Context r3 = com.mbridge.msdk.foundation.controller.c.n().d();
        if (r3 != null) goto L5;
        return;
    L5:
        this.f52059b = com.mbridge.msdk.config.component.common.util.b.a(r3).a("userAgent", c());
    }
}
