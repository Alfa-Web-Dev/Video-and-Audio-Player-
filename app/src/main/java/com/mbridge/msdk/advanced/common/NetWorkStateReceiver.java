package com.mbridge.msdk.advanced.common;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class NetWorkStateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f51385c = "NetWorkStateReceiver";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebView f51386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f51387b;

    static {
    }

    public NetWorkStateReceiver(WebView r3) {
        this.f51386a = r3;
    }

    public void a() {
        this.f51386a = null;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r4, Intent r5) {
        ConnectivityManager r6 = (ConnectivityManager) r4.getSystemService("connectivity");     // Catch: Throwable -> L6
        if (r6 != null) goto L9;
        a(this.f51386a, 0);     // Catch: Throwable -> L6
        return;
    L9:
        if (com.mbridge.msdk.foundation.same.a.f53782z == false) goto L29;
        NetworkInfo r7 = r6.getActiveNetworkInfo();     // Catch: Throwable -> L6
        if (r7 != null) goto L15;
        a(this.f51386a, 0);     // Catch: Throwable -> L6
        return;
    L15:
        if (r7.getState() != NetworkInfo.State.CONNECTING) goto L17;
        return;
    L17:
        if (r7.getState() != NetworkInfo.State.DISCONNECTING) goto L20;
        return;
    L20:
        if (r7.getType() != 1) goto L23;
        a(this.f51386a, 9);     // Catch: Throwable -> L6
        return;
    L23:
        TelephonyManager r8 = (TelephonyManager) r4.getSystemService("phone");     // Catch: Throwable -> L6
        if (r8 != null) goto L27;
        a(this.f51386a, 0);     // Catch: Throwable -> L6
        return;
    L27:
        int r9 = r8.getNetworkType();     // Catch: Throwable -> L6
        this.f51387b = r9;     // Catch: Throwable -> L6
        int r10 = m0.c(r9);     // Catch: Throwable -> L6
        this.f51387b = r10;     // Catch: Throwable -> L6
        a(this.f51386a, r10);     // Catch: Throwable -> L6
        return;
    L29:
        a(this.f51386a, 0);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        q0.a(f51385c, th.getMessage());
    }

    public void a(WebView r4, int r5) {
        if (r4 == null) goto L10;
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L5
        r3.put("netstat", r5);     // Catch: Throwable -> L5
        f.a().a(r4, "onNetstatChanged", Base64.encodeToString(r3.toString().getBytes(), 2));     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        q0.a(f51385c, th.getMessage());
        return;
    }
}
