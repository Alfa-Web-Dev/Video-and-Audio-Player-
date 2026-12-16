package com.mbridge.msdk.video.signal.impl;

import android.content.res.Configuration;
import android.util.Base64;
import android.webkit.WebView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class i extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebView f58292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58293b;

    public i(WebView r3) {
        this.f58293b = 0;
        this.f58292a = r3;
    }

    @Override // com.mbridge.msdk.video.signal.impl.b, com.mbridge.msdk.video.signal.b
    public void a(Configuration r4) {
        super.a(r4);
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L7
        if (r4.orientation != 2) goto L9;
        r3.put("orientation", "landscape");     // Catch: Exception -> L7
    L10:
        String r5 = Base64.encodeToString(r3.toString().getBytes(), 2);     // Catch: Exception -> L7
        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.f58292a, "orientation", r5);     // Catch: Exception -> L7
        return;
    L9:
        r3.put("orientation", "portrait");     // Catch: Exception -> L7
    L7:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // com.mbridge.msdk.video.signal.impl.b, com.mbridge.msdk.video.signal.b
    public void b() {
        super.b();
        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.f58292a, "onSystemDestory", "");
    }

    @Override // com.mbridge.msdk.video.signal.impl.b, com.mbridge.msdk.video.signal.b
    public void d() {
        super.d();
        this.f58293b = 0;
        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.f58292a, "onSystemResume", "");
    }

    @Override // com.mbridge.msdk.video.signal.impl.b, com.mbridge.msdk.video.signal.b
    public void e() {
        super.e();
        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.f58292a, "onSystemBackPressed", "");
    }

    @Override // com.mbridge.msdk.video.signal.impl.b, com.mbridge.msdk.video.signal.b
    public void g() {
        super.g();
        this.f58293b = 1;
        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.f58292a, "onSystemPause", "");
    }

    @Override // com.mbridge.msdk.video.signal.impl.b, com.mbridge.msdk.video.signal.b
    public void a(int r3) {
        super.a(r3);
        this.f58293b = r3;
    }

    @Override // com.mbridge.msdk.video.signal.impl.b, com.mbridge.msdk.video.signal.b
    public int a() {
        return this.f58293b;
    }
}
