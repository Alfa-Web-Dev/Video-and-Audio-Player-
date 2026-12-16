package com.mbridge.msdk.mbsignalcommon.communication;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f54928a = "a";

    static {
    }

    public a() {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void a(Object r3, String r4) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void b(Object r4, String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        d.a(r4, "params is null");
        return;
    L6:
        Context r3 = com.mbridge.msdk.foundation.controller.c.n().d();
        if (TextUtils.isEmpty(r5) == true) goto L30;
        if (r3 != null) goto L15;
        if ((r4 instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) == false) goto L15;
        WindVaneWebView r6 = ((com.mbridge.msdk.mbsignalcommon.windvane.a) r4).f54975b;     // Catch: Exception -> L25
        if (r6 == null) goto L15;
        r3 = r6.getContext();     // Catch: Exception -> L25
    L15:
        if (r3 != null) goto L26;
        f.a().b(r4, d.a(1));
        return;
    L26:
        JSONObject r7 = new JSONObject();     // Catch: Throwable -> L23
        r7.put("netstat", m0.s(r3));     // Catch: Throwable -> L23
        String r8 = r7.toString();     // Catch: Throwable -> L23
        if (TextUtils.isEmpty(r8) == true) goto L21;
        r8 = Base64.encodeToString(r8.getBytes(), 2);     // Catch: Throwable -> L23
    L21:
        f.a().b(r4, r8);     // Catch: Throwable -> L23
        return;
    L23:
        f.a().b(r4, d.a(1));
        return;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void c(Object r3, String r4) {
    L6:
        th = move-exception;
        q0.b(f54928a, "onSignalCommunication", th);
        return;
    L3:
        if ((r3 instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) == false) goto L8;
        f.a().a(((com.mbridge.msdk.mbsignalcommon.windvane.a) r3).f54975b);     // Catch: Throwable -> L6
        return;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void handlerH5Exception(Object r3, String r4) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void increaseOfferFrequence(Object r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        d.a(r3, "params is null");
        return;
    L7:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        d.a(r3, new JSONObject(r4));     // Catch: Throwable -> L10
        return;
    L14:
        return;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void install(Object r3, String r4) {
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void openURL(Object r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        d.a(r3, "params is null");
        return;
    L6:
        Context r5 = com.mbridge.msdk.foundation.controller.c.n().d();
        if (TextUtils.isEmpty(r4) == true) goto L30;
        if (r5 == null) goto L25;
    L14:
        if (r5 == null) goto L31;
        JSONObject r6 = new JSONObject(r4);     // Catch: Throwable -> L24
        String r7 = r6.optString("url");     // Catch: Throwable -> L24
        int r8 = r6.optInt("type");     // Catch: Throwable -> L24
        if (r8 != 1) goto L20;
        com.mbridge.msdk.click.c.c(r5, r7);     // Catch: Throwable -> L24
    L27:
        return;
    L20:
        if (r8 != 2) goto L27;
        com.mbridge.msdk.click.c.e(r5, r7);     // Catch: Throwable -> L24
    L32:
        return;
    L31:
        return;
    L25:
        if ((r3 instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) == false) goto L14;
        WindVaneWebView r9 = ((com.mbridge.msdk.mbsignalcommon.windvane.a) r3).f54975b;     // Catch: Exception -> L23
        if (r9 == null) goto L14;
        r5 = r9.getContext();     // Catch: Exception -> L23
        goto L14
    }
}
