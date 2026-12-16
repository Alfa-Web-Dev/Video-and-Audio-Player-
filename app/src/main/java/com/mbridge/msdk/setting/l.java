package com.mbridge.msdk.setting;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class l extends c {
    public l() {
    }

    public static l N() {
        return new l();
    }

    public static l h(String r3) {
        l r4 = new l();
        r4.e(r3);     // Catch: Exception -> L5
        r4.r(1);     // Catch: Exception -> L5
        r4.x(1);     // Catch: Exception -> L5
        r4.z(5);     // Catch: Exception -> L5
        r4.b(1);     // Catch: Exception -> L5
        r4.c(1);     // Catch: Exception -> L5
        return r4;
    L5:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L9;
        q0.b("UnitSetting", e.getMessage());
    L9:
        return r4;
    }

    public static l i(String r5) {
        l r3 = new l();
        ArrayList r4 = new ArrayList();
        r4.add(1);
        ArrayList r6 = new ArrayList();
        r6.add(8);
        r6.add(8);
        r3.r(1);
        r3.e(r5);
        r3.a(r4);
        r3.b(r6);
        r3.x(1);
        r3.b(-2);
        r3.c(-2);
        r3.z(5);
        r3.d(3600);
        r3.k(2);
        r3.d(1);
        r3.u(100);
        r3.g(0);
        r3.i(1);
        r3.m(0);
        r3.v(60);
        r3.p(10);
        r3.q(60);
        return r3;
    }

    public static l j(String r4) {
        l r3 = new l();
        ArrayList r5 = new ArrayList();     // Catch: Exception -> L5
        r5.add(1);     // Catch: Exception -> L5
        r3.a(r5);     // Catch: Exception -> L5
        ArrayList r6 = new ArrayList();     // Catch: Exception -> L5
        r6.add(30);     // Catch: Exception -> L5
        r3.b(r6);     // Catch: Exception -> L5
        r3.e(r4);     // Catch: Exception -> L5
        r3.r(1);     // Catch: Exception -> L5
        r3.x(1);     // Catch: Exception -> L5
        r3.b(-2);     // Catch: Exception -> L5
        r3.c(-2);     // Catch: Exception -> L5
        r3.z(5);     // Catch: Exception -> L5
        r3.d(3600);     // Catch: Exception -> L5
        r3.k(2);     // Catch: Exception -> L5
        r3.d(3);     // Catch: Exception -> L5
        return r3;
    L5:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L9;
        q0.b("UnitSetting", e.getMessage());
    L9:
        return r3;
    }

    public static l k(String r3) {
        l r4 = N();
        r4.d(0);
        return r4;
    }

    public static l l(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L12;
        return null;
    L12:
        return c.a(new JSONObject(r3));
    L7:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L11;
        q0.b("UnitSetting", "parseSetting", e);
    L11:
        return null;
    }
}
