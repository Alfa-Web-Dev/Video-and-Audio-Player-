package com.stericson.RootTools;

import android.util.Log;
import com.stericson.RootShell.RootShell;
import com.stericson.RootShell.execution.Shell;
import com.stericson.RootTools.containers.Permissions;
import com.stericson.RootTools.internal.Remounter;
import com.stericson.RootTools.internal.RootToolsInternalMethods;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class RootTools {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static RootToolsInternalMethods f79676a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f79677b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f79678c;

    static {
    }

    public static boolean a(String r3) {
        return j().a(r3);
    }

    public static void b() {
        RootShell.a();
    }

    public static boolean c(String r3) {
        return d(r3, false);
    }

    public static boolean d(String r3, boolean r4) {
        return RootShell.d(r3, r4);
    }

    public static boolean e(String[] r3) {
        return j().d(r3);
    }

    public static List f(String r3) {
        return j().e(r3);
    }

    public static String g(String r3) {
        return j().f(r3);
    }

    public static Permissions h(String r3) {
        return j().h(r3);
    }

    public static String i(String r3) {
        return j().i(r3);
    }

    private static final RootToolsInternalMethods j() {
        RootToolsInternalMethods r3 = f79676a;
        if (r3 != null) goto L6;
        RootToolsInternalMethods.j();
        return f79676a;
    L6:
        return r3;
    }

    public static ArrayList k() {
        return j().k();
    }

    public static List l() {
        return Arrays.asList(System.getenv(AndroidStaticDeviceInfoDataSource.ENVIRONMENT_VARIABLE_PATH).split(":"));
    }

    public static Shell m(boolean r3) {
        return n(r3, 0);
    }

    public static Shell n(boolean r3, int r4) {
        return o(r3, r4, Shell.A, 3);
    }

    public static Shell o(boolean r3, int r4, Shell.ShellContext r5, int r6) {
        return RootShell.j(r3, r4, r5, r6);
    }

    public static Shell p(boolean r3, Shell.ShellContext r4) {
        return o(r3, 0, r4, 3);
    }

    public static long q(String r3) {
        return j().m(r3);
    }

    public static String r(String r3) {
        return j().n(r3);
    }

    public static boolean s() {
        return RootShell.k(0, 3);
    }

    public static boolean t() {
        return RootShell.l();
    }

    public static void u(String r3) {
        w(null, r3, 3, null);
    }

    public static void v(String r3, String r4) {
        w(r3, r4, 3, null);
    }

    public static void w(String r3, String r4, int r5, Exception r6) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.equals("") == false) goto L6;
        return;
    L6:
        if (f79677b == false) goto L24;
        if (r3 != null) goto L10;
        r3 = "RootTools v5.1";
    L10:
        if (r5 != 1) goto L12;
        Log.v(r3, r4);
        return;
    L12:
        if (r5 != 2) goto L14;
        Log.e(r3, r4, r6);
        return;
    L14:
        if (r5 != 3) goto L25;
        Log.d(r3, r4);
        return;
    L25:
        return;
    }

    public static boolean x(String r3, String r4) {
        return new Remounter().c(r3, r4);
    }

    public static void y(RootToolsInternalMethods r3) {
        f79676a = r3;
    }
}
