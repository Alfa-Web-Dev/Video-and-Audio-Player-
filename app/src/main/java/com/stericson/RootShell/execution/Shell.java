package com.stericson.RootShell.execution;

import com.stericson.RootShell.RootShell;
import com.stericson.RootShell.exceptions.RootDeniedException;
import java.io.BufferedReader;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public class Shell {
    public static ShellContext A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static Shell f79632w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static Shell f79633x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static Shell f79634y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static String[] f79635z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f79636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ShellType f79637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ShellContext f79638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f79639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Process f79640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BufferedReader f79641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BufferedReader f79642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final OutputStreamWriter f79643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f79644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f79645j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f79646k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f79647l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f79648m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f79649n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f79650o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f79651p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f79652q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f79653r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f79654s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f79655t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Runnable f79656u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Runnable f79657v;

    public static final enum ShellContext extends Enum<ShellContext> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ShellContext f79661b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ShellContext f79662c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ShellContext f79663d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ShellContext f79664e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final ShellContext f79665f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final ShellContext f79666g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final ShellContext f79667h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ ShellContext[] f79668i = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f79669a;

        static {
            ShellContext r3 = new ShellContext("NORMAL", 0, "normal");
            f79661b = r3;
            ShellContext r4 = new ShellContext("SHELL", 1, "u:r:shell:s0");
            f79662c = r4;
            ShellContext r5 = new ShellContext("SYSTEM_SERVER", 2, "u:r:system_server:s0");
            f79663d = r5;
            ShellContext r6 = new ShellContext("SYSTEM_APP", 3, "u:r:system_app:s0");
            f79664e = r6;
            ShellContext r7 = new ShellContext("PLATFORM_APP", 4, "u:r:platform_app:s0");
            f79665f = r7;
            ShellContext r8 = new ShellContext("UNTRUSTED_APP", 5, "u:r:untrusted_app:s0");
            f79666g = r8;
            ShellContext r9 = new ShellContext("RECOVERY", 6, "u:r:recovery:s0");
            f79667h = r9;
            f79668i = new ShellContext[]{r3, r4, r5, r6, r7, r8, r9};
        }

        private ShellContext(String r3, int r4, String r5) {
            super(r3, r4);
            this.f79669a = r5;
        }

        public static ShellContext valueOf(String r3) {
            return (ShellContext) Enum.valueOf(ShellContext.class, r3);
        }

        public static ShellContext[] values() {
            return (ShellContext[]) f79668i.clone();
        }

        public String d() {
            return this.f79669a;
        }
    }

    public static final enum ShellType extends Enum<ShellType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ShellType f79670a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ShellType f79671b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ShellType f79672c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ ShellType[] f79673d = null;

        static {
            ShellType r3 = new ShellType("NORMAL", 0);
            f79670a = r3;
            ShellType r4 = new ShellType("ROOT", 1);
            f79671b = r4;
            ShellType r5 = new ShellType("CUSTOM", 2);
            f79672c = r5;
            f79673d = new ShellType[]{r3, r4, r5};
        }

        private ShellType(String r3, int r4) {
            super(r3, r4);
        }

        public static ShellType valueOf(String r3) {
            return (ShellType) Enum.valueOf(ShellType.class, r3);
        }

        public static ShellType[] values() {
            return (ShellType[]) f79673d.clone();
        }
    }

    protected static class Worker extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f79674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Shell f79675b;

        /* synthetic */ Worker(Shell r3, AnonymousClass1 r4) {
            this(r3);
        }

        private void a() {
            Class<?> r3 = Shell.f(this.f79675b).getClass();     // Catch: Exception -> L5
            Field r4 = r3.getDeclaredField("pid");     // Catch: Exception -> L5 NoSuchFieldException -> L7
        L8:
            r4.setAccessible(true);     // Catch: Exception -> L5
            int r5 = ((Integer) r4.get(Shell.f(this.f79675b))).intValue();     // Catch: Exception -> L5
            Shell.t(this.f79675b).write("(echo -17 > /proc/" + r5 + "/oom_adj) &> /dev/null\n");     // Catch: Exception -> L5
            Shell.t(this.f79675b).write("(echo -17 > /proc/$$/oom_adj) &> /dev/null\n");     // Catch: Exception -> L5
            Shell.t(this.f79675b).flush();     // Catch: Exception -> L5
            return;
        L7:
            r4 = r3.getDeclaredField("id");     // Catch: Exception -> L5
        L5:
            e = move-exception;
            e.printStackTrace();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Shell.t(this.f79675b).write("echo Started\n");     // Catch: IOException -> L12
            Shell.t(this.f79675b).flush();     // Catch: IOException -> L12
        L3:
            String r3 = Shell.c(this.f79675b).readLine();     // Catch: IOException -> L12
            if (r3 == null) goto L16;
            if ("".equals(r3) == true) goto L3;
            if ("Started".equals(r3) == true) goto L10;
            Shell.i(this.f79675b, "unknown error occurred.");     // Catch: IOException -> L12
            goto L3
        L10:
            this.f79674a = 1;     // Catch: IOException -> L12
            a();     // Catch: IOException -> L12
            return;
        L16:
            throw new EOFException();     // Catch: IOException -> L12
        L12:
            e = move-exception;
            this.f79674a = -42;
            if (e.getMessage() == null) goto L20;
            Shell.i(this.f79675b, e.getMessage());
            return;
        L20:
            Shell.i(this.f79675b, "RootAccess denied?.");
        }

        private Worker(Shell r3) {
            this.f79674a = -911;
            this.f79675b = r3;
        }
    }

    static {
        f79635z = new String[]{null, null};
        A = ShellContext.f79661b;
    }

    private Shell(String r6, ShellType r7, ShellContext r8, int r9) {
        this.f79636a = 25000;
        AnonymousClass1 r3 = null;
        this.f79637b = null;
        ShellContext r4 = ShellContext.f79661b;
        this.f79638c = r4;
        this.f79639d = "";
        this.f79644i = new ArrayList();
        this.f79645j = false;
        this.f79646k = null;
        this.f79647l = false;
        this.f79648m = false;
        this.f79649n = false;
        this.f79650o = 5000;
        this.f79651p = 0;
        this.f79652q = 0;
        this.f79653r = 0;
        this.f79654s = 0;
        this.f79655t = false;
        this.f79656u = new AnonymousClass1(this);
        this.f79657v = new AnonymousClass3(this);
        RootShell.m("Starting shell: " + r6);
        RootShell.m("Context: " + r8.d());
        RootShell.m("Timeout: " + r9);
        this.f79637b = r7;
        if (r9 > 0) goto L6;
        r9 = this.f79636a;
    L6:
        this.f79636a = r9;
        this.f79638c = r8;
        if (r8 != r4) goto L9;
        this.f79640e = Runtime.getRuntime().exec(r6);
    L20:
        this.f79641f = new BufferedReader(new InputStreamReader(this.f79640e.getInputStream(), "UTF-8"));
        this.f79642g = new BufferedReader(new InputStreamReader(this.f79640e.getErrorStream(), "UTF-8"));
        this.f79643h = new OutputStreamWriter(this.f79640e.getOutputStream(), "UTF-8");
        Worker r10 = new Worker(this, r3);
        r10.start();
        r10.join(this.f79636a);     // Catch: InterruptedException -> L33
        int r11 = r10.f79674a;     // Catch: InterruptedException -> L33
        if (r11 != (-911)) goto L24;
        this.f79640e.destroy();     // Catch: Exception -> L36
    L31:
        B(this.f79641f);     // Catch: InterruptedException -> L33
        B(this.f79642g);     // Catch: InterruptedException -> L33
        C(this.f79643h);     // Catch: InterruptedException -> L33
        throw new TimeoutException(this.f79639d);     // Catch: InterruptedException -> L33
    L24:
        if (r11 == (-42)) goto L37;
        Thread r12 = new Thread(this.f79656u, "Shell Input");     // Catch: InterruptedException -> L33
        r12.setPriority(5);     // Catch: InterruptedException -> L33
        r12.start();     // Catch: InterruptedException -> L33
        Thread r13 = new Thread(this.f79657v, "Shell Output");     // Catch: InterruptedException -> L33
        r13.setPriority(5);     // Catch: InterruptedException -> L33
        r13.start();     // Catch: InterruptedException -> L33
        return;
    L37:
        this.f79640e.destroy();     // Catch: Exception -> L35
    L28:
        B(this.f79641f);     // Catch: InterruptedException -> L33
        B(this.f79642g);     // Catch: InterruptedException -> L33
        C(this.f79643h);     // Catch: InterruptedException -> L33
        throw new RootDeniedException("Root Access Denied");     // Catch: InterruptedException -> L33
    L33:
        r10.interrupt();
        Thread.currentThread().interrupt();
        throw new TimeoutException();
    L9:
        String r14 = H(false);
        String r15 = H(true);
        if (I() == false) goto L18;
        if (r14 == null) goto L18;
        if (r15 == null) goto L18;
        if (r14.endsWith("SUPERSU") == false) goto L18;
        if (Integer.valueOf(r15).intValue() < 190) goto L18;
        r6 = r6 + " --context " + this.f79638c.d();
    L19:
        this.f79640e = Runtime.getRuntime().exec(r6);
    L18:
        RootShell.m("Su binary --context switch not supported!");
        RootShell.m("Su binary display version: " + r14);
        RootShell.m("Su binary internal version: " + r15);
        RootShell.m("SELinuxEnforcing: " + I());
        goto L19
    }

    public static void A() {
        RootShell.m("Request to close custom shell!");
        Shell r3 = f79634y;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.y();
    }

    private void B(Reader r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: Exception -> L5
        return;
    L9:
        return;
    }

    private void C(Writer r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: Exception -> L5
        return;
    L9:
        return;
    }

    public static void D() {
        RootShell.m("Request to close root shell!");
        Shell r3 = f79632w;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.y();
    }

    public static void E() {
        RootShell.m("Request to close normal shell!");
        Shell r3 = f79633x;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.y();
    }

    private synchronized String H(boolean r8) {
        monitor-enter(this);
        int r3 = !r8 ? 1 : 0;
    L10:
        th = move-exception;
        throw th;
    L5:
        if (f79635z[r3] != null) goto L42;
        String r4 = null;
        Runtime r5 = Runtime.getRuntime();     // Catch: Throwable -> L10 InterruptedException -> L12 IOException -> L14
        if (r8 == false) goto L16;
        String r6 = "su -V";
    L17:
        Process r7 = r5.exec(r6, null);     // Catch: Throwable -> L10 InterruptedException -> L12 IOException -> L14
        r7.waitFor();     // Catch: Throwable -> L10 InterruptedException -> L12 IOException -> L14
        ArrayList r9 = new ArrayList();     // Catch: Throwable -> L10
        BufferedReader r10 = new BufferedReader(new InputStreamReader(r7.getInputStream()));     // Catch: Throwable -> L10
    L53:
        String r11 = r10.readLine();     // Catch: Throwable -> L10 IOException -> L47
        if (r11 == null) goto L51;
        r9.add(r11);     // Catch: Throwable -> L10 IOException -> L47
    L51:
        r10.close();     // Catch: Throwable -> L10 IOException -> L48
    L24:
        r7.destroy();     // Catch: Throwable -> L10
        Iterator r12 = r9.iterator();     // Catch: Throwable -> L10
    L26:
        if (r12.hasNext() == false) goto L35;
        String r13 = (String) r12.next();     // Catch: Throwable -> L10
        if (r8 == false) goto L30;
        if (Integer.parseInt(r13) <= 0) goto L26;
    L34:
        r4 = r13;
        goto L35
    L30:
        if (r13.contains(".") == false) goto L26;
    L35:
        f79635z[r3] = r4;     // Catch: Throwable -> L10
        goto L42
    L16:
        r6 = "su -v";
    L14:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L10
        return null;
    L12:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L10
        return null;
    L42:
        String r14 = f79635z[r3];     // Catch: Throwable -> L10
        monitor-exit(this);
        return r14;
    }

    public static Shell L() {
        return M(0, 3);
    }

    public static Shell M(int r3, int r4) {
        return N(r3, A, r4);
    }

    public static Shell N(int r4, ShellContext r5, int r6) {
        Shell r3 = f79632w;
        if (r3 != null) goto L31;
        RootShell.m("Starting Root Shell!");
        int r7 = 0;
    L6:
        if (f79632w != null) goto L54;
        RootShell.m("Trying to open Root Shell, attempt #" + r7);     // Catch: TimeoutException -> L9 RootDeniedException -> L11 IOException -> L13
        f79632w = new Shell("su", ShellType.f79671b, r5, r4);     // Catch: TimeoutException -> L9 RootDeniedException -> L11 IOException -> L13
    L11:
        e = move-exception;
        int r8 = r7 + 1;
        if (r7 >= r6) goto L23;
    L17:
        r7 = r8;
        goto L6
    L23:
        RootShell.m("RootDeniedException, could not start shell");
        throw e;
    L13:
        e = move-exception;
        r8 = r7 + 1;
        if (r7 < r6) goto L17;
        RootShell.m("IOException, could not start shell");
        throw e;
    L9:
        e = move-exception;
        r8 = r7 + 1;
        if (r7 < r6) goto L17;
        RootShell.m("TimeoutException, could not start shell");
        throw e;
    L54:
        return f79632w;
    L31:
        if (r3.f79638c != r5) goto L55;
        RootShell.m("Using Existing Root Shell!");
        goto L54
    L55:
        RootShell.m("Context is different than open shell, switching context... " + f79632w.f79638c + " VS " + r5);     // Catch: TimeoutException -> L34 RootDeniedException -> L36 IOException -> L38
        f79632w.P(r5);     // Catch: TimeoutException -> L34 RootDeniedException -> L36 IOException -> L38
    L36:
        e = move-exception;
        if (r6 > 0) goto L54;
        RootShell.m("RootDeniedException, could not switch context!");
        throw e;
    L38:
        e = move-exception;
        if (r6 > 0) goto L54;
        RootShell.m("IOException, could not switch context!");
        throw e;
    L34:
        e = move-exception;
        if (r6 > 0) goto L54;
        RootShell.m("TimeoutException, could not switch context!");
        throw e;
    }

    public static Shell O(int r4) {
        if (f79633x != null) goto L5;
        RootShell.m("Starting Shell!");     // Catch: RootDeniedException -> L8
        f79633x = new Shell("/system/bin/sh", ShellType.f79670a, ShellContext.f79661b, r4);     // Catch: RootDeniedException -> L8
    L6:
        return f79633x;
    L5:
        RootShell.m("Using Existing Shell!");     // Catch: RootDeniedException -> L8
    L9:
        throw new IOException();
    }

    static /* synthetic */ List a(Shell r3) {
        return r3.f79644i;
    }

    static /* synthetic */ void b(Shell r3, Writer r4) {
        r3.C(r4);
    }

    static /* synthetic */ BufferedReader c(Shell r3) {
        return r3.f79641f;
    }

    static /* synthetic */ int d(Shell r3) {
        return r3.f79654s;
    }

    static /* synthetic */ int e(Shell r3) {
        int r4 = r3.f79654s;
        r3.f79654s = r4 + 1;
        return r4;
    }

    static /* synthetic */ Process f(Shell r3) {
        return r3.f79640e;
    }

    static /* synthetic */ BufferedReader g(Shell r3) {
        return r3.f79642g;
    }

    static /* synthetic */ void h(Shell r3, Reader r4) {
        r3.B(r4);
    }

    static /* synthetic */ String i(Shell r3, String r4) {
        r3.f79639d = r4;
        return r4;
    }

    static /* synthetic */ boolean j(Shell r3) {
        return r3.f79645j;
    }

    static /* synthetic */ int k(Shell r3) {
        return r3.f79652q;
    }

    static /* synthetic */ int l(Shell r3, int r4) {
        r3.f79652q = r4;
        return r4;
    }

    static /* synthetic */ int m(Shell r3) {
        int r4 = r3.f79652q;
        r3.f79652q = r4 + 1;
        return r4;
    }

    static /* synthetic */ int n(Shell r3) {
        return r3.f79650o;
    }

    static /* synthetic */ int o(Shell r3) {
        return r3.f79651p;
    }

    static /* synthetic */ int p(Shell r3, int r4) {
        r3.f79651p = r4;
        return r4;
    }

    static /* synthetic */ int q(Shell r3) {
        int r4 = r3.f79651p;
        r3.f79651p = r4 + 1;
        return r4;
    }

    static /* synthetic */ void r(Shell r3) {
        r3.x();
    }

    static /* synthetic */ ShellContext s(Shell r3) {
        return r3.f79638c;
    }

    static /* synthetic */ OutputStreamWriter t(Shell r3) {
        return r3.f79643h;
    }

    static /* synthetic */ int u(Shell r3) {
        return r3.f79653r;
    }

    static /* synthetic */ int v(Shell r3) {
        int r4 = r3.f79653r;
        r3.f79653r = r4 + 1;
        return r4;
    }

    private void x() {
        this.f79655t = true;
        int r3 = this.f79650o;
        int r4 = Math.abs(r3 - (r3 / 4));
        RootShell.m("Cleaning up: " + r4);
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        this.f79644i.remove(0);
        r5 = r5 + 1;
        goto L3
    L5:
        this.f79651p = this.f79644i.size() - 1;
        this.f79652q = this.f79644i.size() - 1;
        this.f79655t = false;
    }

    public static void z() {
        RootShell.m("Request to close all shells!");
        E();
        D();
        A();
    }

    public int F(Command r3) {
        return this.f79644i.indexOf(r3);
    }

    public String G(Command r3) {
        return "Command is in position " + F(r3) + " currently executing command at position " + this.f79652q + " and the number of commands is " + this.f79644i.size();
    }

    public synchronized boolean I() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.f79646k == null) goto L6;
    L23:
        boolean r3 = this.f79646k.booleanValue();     // Catch: Throwable -> L15
        monitor-exit(this);
        return r3;
    L6:
        Boolean r4 = null;
        if (new File("/sys/fs/selinux/enforce").exists() == true) goto L31;
    L20:
        if (r4 != null) goto L22;
        r4 = true;     // Catch: Throwable -> L15
    L22:
        this.f79646k = r4;     // Catch: Throwable -> L15
        goto L23
    L31:
        FileInputStream r5 = new FileInputStream("/sys/fs/selinux/enforce");     // Catch: Throwable -> L15 Exception -> L28
    L17:
        th = move-exception;
        r5.close();     // Catch: Throwable -> L15 Exception -> L28
        throw th;     // Catch: Throwable -> L15 Exception -> L28
    L10:
        if (r5.read() != 49) goto L12;
        boolean r6 = true;
    L13:
        r4 = Boolean.valueOf(r6);     // Catch: Throwable -> L17
        r5.close();     // Catch: Throwable -> L15 Exception -> L28
        goto L20
    L12:
        r6 = false;
        goto L13
    }

    protected void J() {
        new AnonymousClass2(this).start();
    }

    public void K(Command r3) {
    L15:
    L10:
        e = move-exception;
        RootShell.n(e.getMessage(), RootShell.LogLevel.f79605b, e);
        return;
    L3:
        if (this.f79642g.ready() == false) goto L21;
        if (r3 == null) goto L22;
        String r4 = this.f79642g.readLine();     // Catch: Exception -> L10
        if (r4 == null) goto L12;
        r3.j(r3.f79627n, r4);     // Catch: Exception -> L10
        goto L15
    L12:
        return;
    L22:
        return;
    }

    public Shell P(ShellContext r3) {
        if (this.f79637b == ShellType.f79671b) goto L11;
        RootShell.m("Can only switch context on a root shell!");
        return this;
    L11:
        D();     // Catch: Exception -> L6
    L8:
        return N(this.f79636a, r3, 3);
    L6:
        RootShell.m("Problem closing shell while trying to switch context...");
        goto L8
    }

    public Command w(Command r3) {
        if (this.f79645j == true) goto L14;
        if (r3.f79620g == true) goto L12;
    L7:
        if (this.f79655t == true) goto L7;
        this.f79644i.add(r3);
        J();
        return r3;
    L12:
        throw new IllegalStateException("This command has already been executed. (Don't re-use command instances.)");
    L14:
        throw new IllegalStateException("Unable to add commands to a closed shell");
    }

    public void y() {
        RootShell.m("Request to close shell!");
        int r3 = 0;
    L4:
        if (this.f79647l == false) goto L7;
        RootShell.m("Waiting on shell to finish executing before closing...");
        r3 = r3 + 1;
        if (r3 <= 10000) goto L4;
    L7:
        List r4 = this.f79644i;
        monitor-enter(r4);
        this.f79645j = true;     // Catch: Throwable -> L23
        J();     // Catch: Throwable -> L23
        monitor-exit(r4);     // Catch: Throwable -> L23
        RootShell.m("Shell Closed!");
        if (this != f79632w) goto L16;
        f79632w = null;
        return;
    L16:
        if (this != f79633x) goto L20;
        f79633x = null;
        return;
    L20:
        if (this != f79634y) goto L31;
        f79634y = null;
        return;
    L31:
        return;
    L23:
        th = move-exception;
        throw th;
    }
}
