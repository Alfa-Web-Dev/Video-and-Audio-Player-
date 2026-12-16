package com.mbridge.msdk.config.component.info.provider.subprovider;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.j;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile b f52047f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConnectivityManager f52048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TelephonyManager f52049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f52050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f52051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f52052e;

    @RequiresApi(api = 31)
    public final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f52053a;

        public a(b r3) {
            this.f52053a = r3;
        }

        public void onDisplayInfoChanged(TelephonyDisplayInfo r3) {
            int r4 = j.a(r3);
            if (r4 != 1) goto L5;
        L14:
            this.f52053a.f52050c = 4;
            return;
        L5:
            if (r4 == 2) goto L14;
            if (r4 == 3) goto L12;
            if (r4 == 5) goto L10;
            return;
        L10:
            b r5 = this.f52053a;
            r5.f52050c = 5;
            r5.f52051d = "5G+";
            return;
        L12:
            b r6 = this.f52053a;
            r6.f52050c = 5;
            r6.f52051d = "5G NSA";
        }
    }

    private b() {
        this.f52050c = 0;
        this.f52051d = "UNKNOWN";
        this.f52052e = 0;
        a();
    }

    public static /* synthetic */ void a(b r3) {
        r3.f();
    }

    public static b e() {
        if (f52047f != null) goto L16;
        monitor-enter(b.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f52047f != null) goto L11;
        f52047f = new b();     // Catch: Throwable -> L9
    L11:
        monitor-exit(b.class);     // Catch: Throwable -> L9
    L16:
        return f52047f;
    }

    private void f() {
        Network r3 = this.f52048a.getActiveNetwork();
        NetworkCapabilities r4 = this.f52048a.getNetworkCapabilities(r3);
        if (r4 == null) goto L16;
        int r5 = 1;
        if (r4.hasTransport(1) == false) goto L8;
        this.f52050c = 9;
        this.f52051d = "WIFI";
    L8:
        if (r4.hasTransport(0) == false) goto L11;
        this.f52050c = c();
    L11:
        if (r4.hasTransport(4) == true) goto L14;
        r5 = g();
    L14:
        this.f52052e = r5;
        return;
    }

    public void b() {
        a();
        com.mbridge.msdk.foundation.same.threadpool.a.d().execute(new g(this));
    }

    @RequiresApi(api = 24)
    @SuppressLint({"MissingPermission"})
    public int c() {
        TelephonyManager r3 = this.f52049b;     // Catch: Throwable -> L6
        if (r3 == null) goto L12;
        int r4 = r3.getDataNetworkType();     // Catch: Throwable -> L6
        this.f52051d = String.valueOf(r4);     // Catch: Throwable -> L6
        return a(r4);
    L12:
        return 0;
    L6:
        th = move-exception;
        q0.b("NetworkStatusProvider", th.getMessage());
        return 0;
    }

    @SuppressLint({"MissingPermission"})
    public int d() {
        TelephonyManager r3 = this.f52049b;     // Catch: Throwable -> L6
        if (r3 == null) goto L12;
        int r4 = r3.getNetworkType();     // Catch: Throwable -> L6
        this.f52051d = String.valueOf(r4);     // Catch: Throwable -> L6
        return a(r4);
    L12:
        return 0;
    L6:
        th = move-exception;
        q0.b("NetworkStatusProvider", th.getMessage());
        return 0;
    }

    public int g() {
        String r3 = System.getProperty("http.proxyHost");     // Catch: Throwable -> L5
        String r4 = System.getProperty("http.proxyPort");     // Catch: Throwable -> L5
        if (TextUtils.isEmpty(r4) == false) goto L7;
        r4 = "-1";
    L7:
        int r5 = Integer.parseInt(r4);     // Catch: Throwable -> L5
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return 0;
    L10:
        if (r5 == (-1)) goto L19;
        return 2;
    L19:
        return 0;
    L5:
        th = move-exception;
        q0.b("NetworkStatusProvider", th.getMessage());
        return 0;
    }

    private int a(int r3) {
        switch(r3) {
            case 1: goto L11;
            case 2: goto L11;
            case 3: goto L9;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L9;
            case 7: goto L11;
            case 8: goto L9;
            case 9: goto L9;
            case 10: goto L9;
            case 11: goto L11;
            case 12: goto L9;
            case 13: goto L7;
            case 14: goto L9;
            case 15: goto L9;
            case 16: goto L11;
            case 17: goto L9;
            case 18: goto L7;
            case 19: goto L7;
            case 20: goto L5;
            default: goto L3;
        };
    L3:
        return 0;
    L5:
        return 5;
    L7:
        return 4;
    L9:
        return 3;
    L11:
        return 2;
    }

    private void a() {
        Context r3 = com.mbridge.msdk.foundation.controller.c.n().d();
        if (r3 != null) goto L6;
        this.f52050c = 0;
        this.f52051d = "UNKNOWN";
        this.f52052e = 0;
        return;
    L6:
        ConnectivityManager r4 = this.f52048a;
        if (r4 != null) goto L9;
    L11:
        if (r4 != null) goto L14;
        this.f52048a = (ConnectivityManager) r3.getSystemService("connectivity");
    L14:
        if (this.f52049b != null) goto L20;
        TelephonyManager r5 = (TelephonyManager) r3.getSystemService("phone");
        this.f52049b = r5;
        if (Build.VERSION.SDK_INT < 31) goto L21;
        if (r5 == null) goto L22;
        a r6 = new a(this);
        androidx.media3.common.util.h.a(this.f52049b, com.mbridge.msdk.foundation.same.threadpool.a.d(), r6);
        return;
    L22:
        return;
    L21:
        return;
    L20:
        return;
    L9:
        if (this.f52049b == null) goto L11;
    }
}
