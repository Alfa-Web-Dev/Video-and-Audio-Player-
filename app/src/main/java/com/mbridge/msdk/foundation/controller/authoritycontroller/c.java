package com.mbridge.msdk.foundation.controller.authoritycontroller;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;

/* JADX INFO: loaded from: classes5.dex */
public class c extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile c f53460j;

    private c() {
        h();
    }

    public static void c(boolean r3) {
    }

    public static boolean l() {
        return true;
    }

    public static c m() {
        if (f53460j != null) goto L16;
        monitor-enter(c.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53460j != null) goto L11;
        f53460j = new c();     // Catch: Throwable -> L9
    L11:
        monitor-exit(c.class);     // Catch: Throwable -> L9
    L16:
        return f53460j;
    }

    @Override // com.mbridge.msdk.foundation.controller.authoritycontroller.b
    public int a(g r3, String r4) {
        if (r3 != null) goto L5;
        r3 = h.b().a();
    L5:
        if (r4.equals(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L9;
        return r3.x0();
    L9:
        if (r4.equals(MBridgeConstans.AUTHORITY_DEVICE_ID) == false) goto L13;
        return r3.w0();
    L13:
        if (r4.equals(MBridgeConstans.AUTHORITY_SERIAL_ID) == true) goto L15;
        return -1;
    L15:
        return r3.y0();
    }

    public boolean c(String r8) {
        g r3 = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
        if (r3 != null) goto L5;
        r3 = h.b().a();
        boolean r4 = true;
    L6:
        int r5 = r3.l0();
        if (r5 == 0) goto L9;
        if (r5 == 1) goto L15;
    L17:
        boolean r6 = false;
    L19:
        if (r8.equals(MBridgeConstans.AUTHORITY_OTHER) == false) goto L25;
        if (a(r8) != 1) goto L23;
        r6 = true;
        goto L25
    L23:
        r6 = false;
    L25:
        if (r8.equals(MBridgeConstans.AUTHORITY_DEVICE_ID) == true) goto L27;
    L37:
        return r6;
    L27:
        if (m().e() != 2) goto L37;
        if (r3.I0() == true) goto L32;
        if (r4 == true) goto L32;
        if (a(r8) != 1) goto L36;
        return true;
    L36:
        return false;
    L32:
        return false;
    L15:
        if (a(r3, r8) != 1) goto L17;
    L16:
        r6 = true;
        goto L19
    L9:
        if (a(r8) != 1) goto L17;
        if (a(r3, r8) != 1) goto L17;
    L5:
        r4 = false;
        goto L6
    }
}
