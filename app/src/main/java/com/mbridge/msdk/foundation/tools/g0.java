package com.mbridge.msdk.foundation.tools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.media3.common.C;
import com.mbridge.msdk.foundation.same.broadcast.NetWorkChangeReceiver;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f54168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.setting.j f54169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f54170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BroadcastReceiver f54171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    IntentFilter f54172e;

    static /* synthetic */ class a {
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g0 f54173a = null;

        static {
            f54173a = new g0(null);
        }
    }

    /* synthetic */ g0(a r3) {
        this();
    }

    public static g0 a() {
        return b.f54173a;
    }

    public String b() {
    L6:
        e = move-exception;
        q0.b("NetAddressManager", e.getMessage());
        return "";
    L4:
        if (this.f54168a != null) goto L10;
        this.f54168a = new JSONObject();     // Catch: Exception -> L6
    L10:
        if (this.f54168a.length() < 2) goto L37;
    L19:
        String r3 = this.f54168a.optString("KEY_INFO");     // Catch: Exception -> L6
        if (TextUtils.isEmpty(r3) == false) goto L22;
        return "";
    L22:
        com.mbridge.msdk.setting.g r4 = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.n().b());     // Catch: Exception -> L6
        if (r4 == null) goto L25;
        long r5 = r4.S();     // Catch: Exception -> L6
    L26:
        long r6 = this.f54168a.optLong("KEY_TIME");     // Catch: Exception -> L6
        if ((System.currentTimeMillis() - r6) <= (r5 * 1000)) goto L39;
        return "";
    L39:
        return r3;
    L25:
        r5 = 3600;
        goto L26
    L37:
        String r7 = (String) d.a(com.mbridge.msdk.foundation.controller.c.n().d(), "KEY_INFO", "");     // Catch: Exception -> L13
        this.f54168a.put("KEY_INFO", r7);     // Catch: Exception -> L13
    L35:
        long r8 = ((Long) d.a(com.mbridge.msdk.foundation.controller.c.n().d(), "KEY_TIME", 0L)).longValue();     // Catch: Exception -> L17
        this.f54168a.put("KEY_TIME", r8);     // Catch: Exception -> L17
    L17:
        e = move-exception;
        q0.b("NetAddressManager", e.getMessage());     // Catch: Exception -> L6
        goto L19
    L13:
        e = move-exception;
        q0.b("NetAddressManager", e.getMessage());     // Catch: Exception -> L6
        goto L35
    }

    public void c() {
    L8:
        e = move-exception;
        q0.b("NetAddressManager", e.getMessage());
        return;
    L3:
        if (com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.n().b()).T() != 1) goto L10;
        Context r3 = com.mbridge.msdk.foundation.controller.c.n().d();     // Catch: Exception -> L8
        if (r3 == null) goto L15;
        IntentFilter r4 = new IntentFilter();     // Catch: Exception -> L8
        this.f54172e = r4;     // Catch: Exception -> L8
        r4.addAction("android.net.conn.CONNECTIVITY_CHANGE");     // Catch: Exception -> L8
        r3.registerReceiver(this.f54171d, this.f54172e);     // Catch: Exception -> L8
        return;
    L15:
        return;
    }

    public void d() {
        long r3 = System.currentTimeMillis();
        if ((r3 - this.f54170c) > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) goto L5;
        return;
    L5:
        if (this.f54169b != null) goto L7;
        this.f54169b = new com.mbridge.msdk.setting.j();
    L7:
        this.f54169b.c(com.mbridge.msdk.foundation.controller.c.n().d(), com.mbridge.msdk.foundation.controller.c.n().b(), com.mbridge.msdk.foundation.controller.c.n().c());
        this.f54170c = r3;
    }

    public void e() {
        Context r3 = com.mbridge.msdk.foundation.controller.c.n().d();
        if (r3 == null) goto L11;
        r3.unregisterReceiver(this.f54171d);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        q0.b("NetAddressManager", e.getMessage());
        return;
    }

    private g0() {
        this.f54168a = new JSONObject();
        this.f54171d = new NetWorkChangeReceiver();
        IntentFilter r3 = new IntentFilter();
        this.f54172e = r3;
        r3.addAction("android.net.conn.CONNECTIVITY_CHANGE");
    }

    public void a(String r6) {
        if (this.f54168a != null) goto L18;
        this.f54168a = new JSONObject();
    L18:
    L9:
        e = move-exception;
        q0.b("NetAddressManager", e.getMessage());
    L20:
    L15:
        e = move-exception;
        q0.b("NetAddressManager", e.getMessage());
        return;
    L12:
        if (TextUtils.isEmpty(r6) == true) goto L22;
        long r3 = System.currentTimeMillis();     // Catch: Exception -> L15
        this.f54168a.put("KEY_TIME", r3);     // Catch: Exception -> L15
        d.b(com.mbridge.msdk.foundation.controller.c.n().d(), "KEY_TIME", Long.valueOf(r3));     // Catch: Exception -> L15
        return;
    L22:
        return;
    L6:
        if (this.f54168a.optString("KEY_INFO", "").equals(r6) == true) goto L20;
        this.f54168a.put("KEY_INFO", r6);     // Catch: Exception -> L9
        d.b(com.mbridge.msdk.foundation.controller.c.n().d(), "KEY_INFO", r6);     // Catch: Exception -> L9
        goto L20
    }
}
