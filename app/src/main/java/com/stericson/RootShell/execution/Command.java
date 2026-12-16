package com.stericson.RootShell.execution;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.stericson.RootShell.RootShell;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class Command {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f79614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Context f79615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f79616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f79617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ExecutionMonitor f79618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Handler f79619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f79620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f79621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String[] f79622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f79623j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f79624k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f79625l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f79626m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f79627n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f79628o;

    /* JADX INFO: renamed from: com.stericson.RootShell.execution.Command$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class CommandHandler extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Command f79629a;

        private CommandHandler(Command r3) {
            this.f79629a = r3;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message r3) {
            int r4 = r3.getData().getInt("action");
            String r5 = r3.getData().getString("text");
            if (r4 != 1) goto L5;
            Command r6 = this.f79629a;
            r6.c(r6.f79627n, r5);
            return;
        L5:
            if (r4 != 2) goto L7;
            Command r7 = this.f79629a;
            r7.a(r7.f79627n, r7.f79626m);
            return;
        L7:
            if (r4 == 3) goto L9;
            return;
        L9:
            Command r8 = this.f79629a;
            r8.d(r8.f79627n, r5);
        }

        /* synthetic */ CommandHandler(Command r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    private class ExecutionMonitor extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Command f79630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Command f79631b;

        public ExecutionMonitor(Command r3, Command r4) {
            this.f79631b = r3;
            this.f79630a = r4;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Command r3 = this.f79630a;
            if (r3.f79628o <= 0) goto L18;
            monitor-enter(r3);
            RootShell.m("Command " + this.f79630a.f79627n + " is waiting for: " + this.f79630a.f79628o);     // Catch: Throwable -> L7 InterruptedException -> L9
            Command r4 = this.f79630a;     // Catch: Throwable -> L7 InterruptedException -> L9
            r4.wait((long) r4.f79628o);     // Catch: Throwable -> L7 InterruptedException -> L9
        L12:
            if (this.f79630a.i() == true) goto L14;
            RootShell.m("Timeout Exception has occurred for command: " + this.f79630a.f79627n + ".");     // Catch: Throwable -> L7
            this.f79631b.m("Timeout Exception");     // Catch: Throwable -> L7
        L14:
            monitor-exit(r3);     // Catch: Throwable -> L7
            return;
        L9:
            e = move-exception;
            RootShell.m("Exception: " + e);     // Catch: Throwable -> L7
        L7:
            th = move-exception;
            throw th;
        }
    }

    public Command(int r3, String... r4) {
        this.f79614a = false;
        this.f79615b = null;
        this.f79616c = 0;
        this.f79617d = 0;
        this.f79618e = null;
        this.f79619f = null;
        this.f79620g = false;
        this.f79621h = false;
        this.f79622i = new String[0];
        this.f79623j = false;
        this.f79624k = false;
        this.f79625l = true;
        this.f79626m = -1;
        this.f79627n = 0;
        this.f79628o = RootShell.f79596c;
        this.f79622i = r4;
        this.f79627n = r3;
        e(RootShell.f79595b);
    }

    private void e(boolean r3) {
        this.f79625l = r3;
        if (Looper.myLooper() == null) goto L7;
        if (r3 == false) goto L7;
        RootShell.m("CommandHandler created");
        this.f79619f = new CommandHandler(this, null);
        return;
    L7:
        RootShell.m("CommandHandler not created");
    }

    public void a(int r3, int r4) {
    }

    protected final void b() {
        if (this.f79624k == true) goto L18;
        monitor-enter(this);
        Handler r3 = this.f79619f;     // Catch: Throwable -> L10
        if (r3 != null) goto L8;
    L12:
        a(this.f79627n, this.f79626m);     // Catch: Throwable -> L10
    L13:
        RootShell.m("Command " + this.f79627n + " finished.");     // Catch: Throwable -> L10
        f();     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L8:
        if (this.f79625l == false) goto L12;
        Message r4 = r3.obtainMessage();     // Catch: Throwable -> L10
        Bundle r5 = new Bundle();     // Catch: Throwable -> L10
        r5.putInt("action", 2);     // Catch: Throwable -> L10
        r4.setData(r5);     // Catch: Throwable -> L10
        this.f79619f.sendMessage(r4);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public void c(int r3, String r4) {
        RootShell.o("Command", "ID: " + r3 + ", " + r4);
        this.f79617d = this.f79617d + 1;
    }

    public void d(int r3, String r4) {
    }

    protected final void f() {
        this.f79621h = false;
        this.f79623j = true;
        notifyAll();
    }

    public final String g() {
        StringBuilder r3 = new StringBuilder();
        int r4 = 0;
        if (this.f79614a == false) goto L8;
        String r5 = this.f79615b.getFilesDir().getPath();
    L6:
        if (r4 >= this.f79622i.length) goto L12;
        r3.append("export CLASSPATH=" + r5 + "/anbuild.dex; app_process /system/bin " + this.f79622i[r4]);
        r3.append('\n');
        r4 = r4 + 1;
    L12:
        return r3.toString();
    L8:
        String[] r6 = this.f79622i;
        if (r4 >= r6.length) goto L12;
        r3.append(r6[r4]);
        r3.append('\n');
        r4 = r4 + 1;
        goto L8
    }

    public final boolean h() {
        return this.f79621h;
    }

    public final boolean i() {
        return this.f79623j;
    }

    protected final void j(int r4, String r5) {
        this.f79616c++;
        Handler r3 = this.f79619f;
        if (r3 != null) goto L5;
    L8:
        c(r4, r5);
        return;
    L5:
        if (this.f79625l == false) goto L8;
        Message r6 = r3.obtainMessage();
        Bundle r7 = new Bundle();
        r7.putInt("action", 1);
        r7.putString("text", r5);
        r6.setData(r7);
        this.f79619f.sendMessage(r6);
    }

    protected final void k(int r3) {
        monitor-enter(this);
        this.f79626m = r3;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    protected final void l() {
        this.f79620g = true;
        ExecutionMonitor r3 = new ExecutionMonitor(this, this);
        this.f79618e = r3;
        r3.setPriority(1);
        this.f79618e.start();
        this.f79621h = true;
    }

    protected final void m(String r3) {
        Shell.z();     // Catch: IOException -> L4
        RootShell.m("Terminating all shells.");     // Catch: IOException -> L4
        n(r3);     // Catch: IOException -> L4
        return;
    }

    protected final void n(String r5) {
        monitor-enter(this);
        Handler r3 = this.f79619f;     // Catch: Throwable -> L8
        if (r3 != null) goto L6;
    L10:
        d(this.f79627n, r5);     // Catch: Throwable -> L8
    L11:
        RootShell.m("Command " + this.f79627n + " did not finish because it was terminated. Termination reason: " + r5);     // Catch: Throwable -> L8
        k(-1);     // Catch: Throwable -> L8
        this.f79624k = true;     // Catch: Throwable -> L8
        f();     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L6:
        if (this.f79625l == false) goto L10;
        Message r4 = r3.obtainMessage();     // Catch: Throwable -> L8
        Bundle r6 = new Bundle();     // Catch: Throwable -> L8
        r6.putInt("action", 3);     // Catch: Throwable -> L8
        r6.putString("text", r5);     // Catch: Throwable -> L8
        r4.setData(r6);     // Catch: Throwable -> L8
        this.f79619f.sendMessage(r4);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public Command(int r3, boolean r4, String... r5) {
        this.f79614a = false;
        this.f79615b = null;
        this.f79616c = 0;
        this.f79617d = 0;
        this.f79618e = null;
        this.f79619f = null;
        this.f79620g = false;
        this.f79621h = false;
        this.f79622i = new String[0];
        this.f79623j = false;
        this.f79624k = false;
        this.f79625l = true;
        this.f79626m = -1;
        this.f79627n = 0;
        this.f79628o = RootShell.f79596c;
        this.f79622i = r5;
        this.f79627n = r3;
        e(r4);
    }

    public Command(int r3, int r4, String... r5) {
        this.f79614a = false;
        this.f79615b = null;
        this.f79616c = 0;
        this.f79617d = 0;
        this.f79618e = null;
        this.f79619f = null;
        this.f79620g = false;
        this.f79621h = false;
        this.f79622i = new String[0];
        this.f79623j = false;
        this.f79624k = false;
        this.f79625l = true;
        this.f79626m = -1;
        this.f79627n = 0;
        boolean r6 = RootShell.f79594a;
        this.f79622i = r5;
        this.f79627n = r3;
        this.f79628o = r4;
        e(RootShell.f79595b);
    }
}
