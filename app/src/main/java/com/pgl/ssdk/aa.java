package com.pgl.ssdk;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Display;
import com.facebook.internal.ServerProtocol;

/* JADX INFO: loaded from: classes5.dex */
public class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile DisplayManager.DisplayListener f58600a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f58601b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f58602c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f58603d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f58604e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile boolean f58605f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile boolean f58606g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static DisplayManager f58607h;

    static class a implements DisplayManager.DisplayListener {
        a() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int r3) {
            aa.a(r3, 1);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int r3) {
            aa.a(r3, 3);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int r3) {
            aa.a(r3, 2);
        }
    }

    static {
    }

    private static String a(int r3) {
        Display r4 = f58607h.getDisplay(r3);
        if (r4 != null) goto L5;
        return "pd";
    L5:
        return a(r4);
    }

    private static void b(int r3, int r4) {
        if (r3 == 0) goto L28;
        String r5 = a(r3);     // Catch: Throwable -> L22
        if (r4 == 1) goto L19;
        if (r4 == 2) goto L15;
        if (r4 == 3) goto L11;
        return;
    L11:
        if (r5.equals(f58604e) == true) goto L25;
        f58604e = r5;     // Catch: Throwable -> L22
        return;
    L25:
        return;
    L15:
        if (r5.equals(f58603d) == true) goto L26;
        f58603d = r5;     // Catch: Throwable -> L22
        return;
    L26:
        return;
    L19:
        if (r5.equals(f58602c) == true) goto L27;
        f58602c = r5;     // Catch: Throwable -> L22
        return;
    L27:
        return;
    L29:
        return;
    }

    private static String a(Display r7) {
        String r3 = r7.getName();
        boolean r4 = false;
        Object r5 = au.a(r7, r7.getClass(), "getType", new Class[0], new Object[0]);
        Object r6 = au.a(r7, r7.getClass(), "getOwnerPackageName", new Class[0], new Object[0]);
        Object r8 = au.a(null, r7.getClass(), "TYPE_VIRTUAL", null);
        if (r5 == null) goto L9;
        if (r8 == null) goto L9;
        if (((Integer) r5).intValue() != ((Integer) r8).intValue()) goto L9;
        r4 = true;
    L9:
        return String.format("%s#%s#%b", new Object[]{r6, r3, Boolean.valueOf(r4)});
    }

    public static void b(Context r3) {
        if (f58601b == false) goto L6;
        return;
    L6:
        if (f58600a != null) goto L9;
        f58600a = new a();
    L9:
        if (f58607h != null) goto L12;
        f58607h = (DisplayManager) r3.getSystemService(ServerProtocol.DIALOG_PARAM_DISPLAY);
    L12:
        if (f58607h == null) goto L20;
        Handler r4 = ar.b();
        if (r4 == null) goto L21;
        f58607h.registerDisplayListener(f58600a, r4);     // Catch: Exception -> L17
        f58601b = true;     // Catch: Exception -> L17
        return;
    L23:
        return;
    L21:
        return;
    }

    static /* synthetic */ void a(int r3, int r4) {
        b(r3, r4);
    }

    public static boolean a(Context r4) {
        if (f58601b == false) goto L12;
        if (f58602c == null) goto L7;
    L10:
        return true;
    L7:
        if (f58603d != null) goto L10;
        if (f58604e != null) goto L10;
    L12:
        if (f58601b == true) goto L14;
    L17:
        int r3 = 0;
        if (r4 != null) goto L21;
        return false;
    L21:
        if (f58607h != null) goto L23;
        f58607h = (DisplayManager) r4.getSystemService(ServerProtocol.DIALOG_PARAM_DISPLAY);
    L23:
        DisplayManager r5 = f58607h;
        if (r5 == null) goto L35;
        Display[] r6 = r5.getDisplays();
        if (r6 == null) goto L35;
        int r7 = r6.length;
    L28:
        if (r3 >= r7) goto L35;
        Display r8 = r6[r3];
        if (r8 == null) goto L34;
        if (r8.getDisplayId() == 0) goto L34;
        f58606g = true;
    L34:
        r3 = r3 + 1;
    L35:
        f58605f = true;
        return f58606g;
    L14:
        if (f58605f == false) goto L17;
        return f58606g;
    }
}
