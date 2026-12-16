package com.mbridge.msdk.foundation.same.net;

import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.k0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class Aa {
    private static final String C_END = "_mv_end";
    private static final String C_START = "mv_channel_";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f53851a = "";

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.killProcess(Process.myPid());     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            th.printStackTrace();
        }
    }

    static {
    }

    public Aa() {
    }

    public static String a() {
        return f53851a;
    }

    public static String b() {
        return null;
    }

    private static Integer c(String r5) {
        if (r5 == null) goto L20;
        int r3 = r5.indexOf(C_START);
        int r4 = r5.indexOf(C_END);
        if (r3 == (-1)) goto L20;
        if (r4 == (-1)) goto L20;
        if (r4 <= r3) goto L20;
        Integer r6 = Integer.valueOf(r5.substring(r3 + 11, r4));     // Catch: Throwable -> L16
        if (r6.intValue() <= 0) goto L13;
        return r6;
    L13:
        return null;
    L14:
        Throwable th = th;
    L18:
        th.printStackTrace();
        return r6;
    L16:
        th = move-exception;
        th = th;
        r6 = null;
    L20:
        return null;
    }

    private static void g() {
        new Handler().postDelayed(new a(), 500);
    }

    private static void b(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L23;
        String r4 = k0.a(r3);     // Catch: Throwable -> L6
    L9:
        if (TextUtils.isEmpty(r4) == true) goto L18;
        if (r4.startsWith(C_START) == false) goto L18;
        if (r4.endsWith(C_END) == false) goto L18;
        Integer r5 = c(r4);
        if (r5 == null) goto L18;
        f53851a = String.valueOf(r5);
    L18:
        if (MBridgeConstans.DEBUG == true) goto L20;
        f53851a = "";
        goto L23
    L20:
        g();
        throw new RuntimeException("please don't update this value");
    L6:
        th = move-exception;
        th.printStackTrace();
        r4 = null;
    L23:
        if (com.mbridge.msdk.config.manager.a.c().d() == false) goto L28;
        HashMap r6 = new HashMap();
        r6.put("channel", a());
        com.mbridge.msdk.config.manager.a.c().b(com.mbridge.msdk.config.component.common.util.c.a(), "c22", r6);
        return;
    }
}
