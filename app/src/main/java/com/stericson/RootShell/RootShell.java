package com.stericson.RootShell;

import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.stericson.RootShell.execution.Command;
import com.stericson.RootShell.execution.Shell;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class RootShell {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f79594a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f79595b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f79596c = 20000;

    /* JADX INFO: renamed from: com.stericson.RootShell.RootShell$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f79603a = null;

        static {
            int[] r3 = new int[LogLevel.values().length];
            f79603a = r3;
            r3[LogLevel.f79604a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            f79603a[LogLevel.f79605b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            f79603a[LogLevel.f79606c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            f79603a[LogLevel.f79607d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public static final enum LogLevel extends Enum<LogLevel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final LogLevel f79604a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final LogLevel f79605b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final LogLevel f79606c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final LogLevel f79607d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ LogLevel[] f79608e = null;

        static {
            LogLevel r3 = new LogLevel("VERBOSE", 0);
            f79604a = r3;
            LogLevel r4 = new LogLevel(MediaError.ERROR_TYPE_ERROR, 1);
            f79605b = r4;
            LogLevel r5 = new LogLevel("DEBUG", 2);
            f79606c = r5;
            LogLevel r6 = new LogLevel("WARN", 3);
            f79607d = r6;
            f79608e = new LogLevel[]{r3, r4, r5, r6};
        }

        private LogLevel(String r3, int r4) {
            super(r3, r4);
        }

        public static LogLevel valueOf(String r3) {
            return (LogLevel) Enum.valueOf(LogLevel.class, r3);
        }

        public static LogLevel[] values() {
            return (LogLevel[]) f79608e.clone();
        }
    }

    static {
    }

    public static void a() {
        Shell.z();
    }

    private static void b(Shell r3, Command r4) {
    L3:
        if (r4.i() == true) goto L31;
        o("RootShell v1.6", r3.G(r4));
        o("RootShell v1.6", "Processed " + r4.f79617d + " of " + r4.f79616c + " output from command.");
        monitor-enter(r4);
        if (r4.i() == true) goto L14;
        r4.wait(2000);     // Catch: Throwable -> L10 InterruptedException -> L12
    L14:
        monitor-exit(r4);     // Catch: Throwable -> L10
        if (r4.h() == true) goto L3;
        if (r4.i() == true) goto L3;
        boolean r5 = r3.f79647l;
        if (r5 == true) goto L24;
        if (r3.f79648m == true) goto L24;
        o("RootShell v1.6", "Waiting for a command to be executed in a shell that is not executing and not reading! \n\n Command: " + r4.g());
        Exception r6 = new Exception();
        r6.setStackTrace(Thread.currentThread().getStackTrace());
        r6.printStackTrace();
    L24:
        if (r5 == false) goto L28;
        if (r3.f79648m == true) goto L28;
        o("RootShell v1.6", "Waiting for a command to be executed in a shell that is executing but not reading! \n\n Command: " + r4.g());
        Exception r7 = new Exception();
        r7.setStackTrace(Thread.currentThread().getStackTrace());
        r7.printStackTrace();
    L28:
        o("RootShell v1.6", "Waiting for a command to be executed in a shell that is not reading! \n\n Command: " + r4.g());
        Exception r8 = new Exception();
        r8.setStackTrace(Thread.currentThread().getStackTrace());
        r8.printStackTrace();
    L12:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public static boolean c(String r3) {
        return d(r3, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(String r6, boolean r7) {
        final ArrayList r3 = new ArrayList();
        StringBuilder r4 = new StringBuilder();
        r4.append("ls ");
        if (r7 == false) goto L5;
        String r8 = "-d ";
    L6:
        r4.append(r8);
        String r9 = r4.toString();
        final String[] r5 = {r9 + r6};
        final int r10 = 0;
        Object[] r11 = 0;
        Object[] r12 = 0;
        final Object[] r13 = 0 == true ? 1 : 0;
        Command r14 = new AnonymousClass1(r10, r13, r5, r3);
        h(false).w(r14);     // Catch: Exception -> L26
        b(h(false), r14);     // Catch: Exception -> L26
        Iterator r15 = r3.iterator();
    L10:
        if (r15.hasNext() == false) goto L14;
        if (((String) r15.next()).trim().equals(r6) == false) goto L10;
        return true;
    L14:
        r3.clear();
        final String[] r16 = {r9 + r6};
        final Object[] r17 = r12 == true ? 1 : 0;
        final Object[] r18 = r11 == true ? 1 : 0;
        Command r19 = new AnonymousClass2(r17, r18, r16, r3);
        h(true).w(r19);     // Catch: Exception -> L23
        b(h(true), r19);     // Catch: Exception -> L23
        ArrayList r20 = new ArrayList();
        r20.addAll(r3);
        Iterator r21 = r20.iterator();
    L18:
        if (r21.hasNext() == false) goto L22;
        if (((String) r21.next()).trim().equals(r6) == false) goto L18;
        return true;
    L22:
        return false;
    L23:
        e = move-exception;
        m("Exception: " + e);
        return false;
    L26:
        e = move-exception;
        m("Exception: " + e);
        return false;
    L5:
        r8 = " ";
        goto L6
    }

    public static List e(String r10, List r11, boolean r12) {
        final ArrayList r6 = new ArrayList();
        if (r11 != null) goto L5;
        r11 = g();
    L5:
        m("Checking for " + r10);
        boolean r8 = false;
        Iterator r9 = r11.iterator();     // Catch: Exception -> L13
    L7:
        if (r9.hasNext() == false) goto L21;
        String r3 = (String) r9.next();     // Catch: Exception -> L13
        if (r3.endsWith("/") == true) goto L12;
        r3 = r3 + "/";     // Catch: Exception -> L13
    L12:
        final String r7 = r3;
        final String[] r4 = {"stat " + r7 + r10};     // Catch: Exception -> L13
        final int r5 = 0;
        final boolean r13 = false;
        final String r14 = r10;
        b(h(false), h(false).w(new AnonymousClass3(r5, r13, r4, r14, r6, r7)));     // Catch: Exception -> L41
        if (r6.size() <= 0) goto L20;
        if (r12 == false) goto L20;
    L22:
        r8 = !r6.isEmpty();
    L25:
        if (r8 == true) goto L39;
        m("Trying second method");
        Iterator r15 = r11.iterator();
    L28:
        if (r15.hasNext() == false) goto L39;
        String r16 = (String) r15.next();
        if (r16.endsWith("/") == true) goto L33;
        r16 = r16 + "/";
    L33:
        if (c(r16 + r14) == true) goto L34;
        m(r14 + " was NOT found here: " + r16);
        goto L28
    L34:
        m(r14 + " was found here: " + r16);
        r6.add(r16);
        if (r6.size() <= 0) goto L28;
        if (r12 == false) goto L28;
    L39:
        Collections.reverse(r6);
        return r6;
    L20:
        r10 = r14;
    L24:
        m(r14 + " was not found, more information MAY be available with Debugging on.");
        goto L25
    L21:
        r14 = r10;
    L13:
        r14 = r10;
        goto L24
    }

    public static List f(String r3, boolean r4) {
        return e(r3, null, r4);
    }

    public static List g() {
        return Arrays.asList(System.getenv(AndroidStaticDeviceInfoDataSource.ENVIRONMENT_VARIABLE_PATH).split(":"));
    }

    public static Shell h(boolean r3) {
        return i(r3, 0);
    }

    public static Shell i(boolean r3, int r4) {
        return j(r3, r4, Shell.A, 3);
    }

    public static Shell j(boolean r3, int r4, Shell.ShellContext r5, int r6) {
        if (r3 == false) goto L6;
        return Shell.N(r4, r5, r6);
    L6:
        return Shell.O(r4);
    }

    public static boolean k(int r5, int r6) {
        final HashSet r3 = new HashSet();
        final boolean r4 = false;
        m("Checking for Root access");     // Catch: Exception -> L11
        final String[] r7 = {"id"};     // Catch: Exception -> L11
        final int r8 = 158;
        Command r9 = new AnonymousClass4(r8, r4, r7, r3);     // Catch: Exception -> L11
        Shell r10 = Shell.M(r5, r6);     // Catch: Exception -> L11
        r10.w(r9);     // Catch: Exception -> L11
        b(r10, r9);     // Catch: Exception -> L11
        Iterator r11 = r3.iterator();     // Catch: Exception -> L11
    L5:
        if (r11.hasNext() == false) goto L13;
        String r12 = (String) r11.next();     // Catch: Exception -> L11
        m(r12);     // Catch: Exception -> L11
        if (r12.toLowerCase().contains("uid=0") == false) goto L5;
        m("Access Given");     // Catch: Exception -> L11
        return true;
    L13:
        return false;
    L11:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public static boolean l() {
        if (f("su", true).size() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static void m(String r3) {
        p(null, r3, LogLevel.f79606c, null);
    }

    public static void n(String r3, LogLevel r4, Exception r5) {
        p(null, r3, r4, r5);
    }

    public static void o(String r3, String r4) {
        p(r3, r4, LogLevel.f79606c, null);
    }

    public static void p(String r3, String r4, LogLevel r5, Exception r6) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.equals("") == false) goto L6;
        return;
    L6:
        if (f79594a == false) goto L28;
        if (r3 != null) goto L9;
        r3 = "RootShell v1.6";
    L9:
        int r7 = AnonymousClass5.f79603a[r5.ordinal()];
        if (r7 != 1) goto L12;
        Log.v(r3, r4);
        return;
    L12:
        if (r7 != 2) goto L14;
        Log.e(r3, r4, r6);
        return;
    L14:
        if (r7 != 3) goto L16;
        Log.d(r3, r4);
        return;
    L16:
        if (r7 != 4) goto L29;
        Log.w(r3, r4);
        return;
    L29:
        return;
    }
}
