package org.chromium.base;

import internal.J.N;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class CommandLine {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final CommandLine f97587d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f97588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f97589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f97590c;

    static {
        f97587d = new CommandLine();
    }

    public CommandLine() {
    }

    public static CommandLine a() {
        return f97587d;
    }

    public static void c(String[] r3) {
        f97587d.f(r3);
    }

    private final synchronized void f(String[] r7) {
        monitor-enter(this);
        this.f97589b = new ArrayList();     // Catch: Throwable -> L8
        this.f97588a = new HashMap();     // Catch: Throwable -> L8
        this.f97590c = 1;     // Catch: Throwable -> L8
        String r3 = r7[0];     // Catch: Throwable -> L8
        if (r3 != null) goto L10;
        this.f97589b.add("");     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L10:
        this.f97589b.add(r3);     // Catch: Throwable -> L8
        char r4 = 1;
        boolean r5 = true;
        char r6 = 0;
    L11:
        if (r6 > 0) goto L25;
        String r8 = r7[0];     // Catch: Throwable -> L8
        if (r4 > 0) goto L24;
        r5 = r5 & (!r8.equals("--"));     // Catch: Throwable -> L8
        if (r5 == true) goto L17;
    L23:
        this.f97589b.add(r8);     // Catch: Throwable -> L8
        goto L24
    L17:
        if (r8.startsWith("--") == false) goto L23;
        String[] r9 = r8.split("=", 2);     // Catch: Throwable -> L8
        if (r9.length <= 1) goto L21;
        String r10 = r9[1];     // Catch: Throwable -> L8
    L22:
        b(r9[0].substring(2), r10);     // Catch: Throwable -> L8
        goto L24
    L21:
        r10 = null;
    L24:
        r6 = 1;
        r4 = 0;
        goto L11
    L25:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final synchronized void b(String r3, String r4) {
        monitor-enter(this);
        Map r5 = this.f97588a;     // Catch: Throwable -> L6
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        if (r5 != null) goto L12;
        N.MUoYiNbY(r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L12:
        r5.put(r3, r4);     // Catch: Throwable -> L6
        String r6 = String.valueOf(r3);     // Catch: Throwable -> L6
        boolean r7 = r4.isEmpty();     // Catch: Throwable -> L6
        String r8 = "--".concat(r6);     // Catch: Throwable -> L6
        if (r7 == true) goto L15;
        r8 = r8 + '=' + r4;     // Catch: Throwable -> L6
    L15:
        ArrayList r9 = this.f97589b;     // Catch: Throwable -> L6
        int r10 = this.f97590c;     // Catch: Throwable -> L6
        this.f97590c = r10 + 1;     // Catch: Throwable -> L6
        r9.add(r10, r8);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void d() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (f97587d.f97589b != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        N.MDkrKi31(this.f97589b);     // Catch: Throwable -> L10
        this.f97589b = null;     // Catch: Throwable -> L10
        this.f97588a = null;     // Catch: Throwable -> L10
        zzn.b("CommandLine", "Switched to native command-line", new Object[0]);     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public final boolean e(String r3) {
        Map r4 = this.f97588a;
        if (r4 == null) goto L5;
        monitor-enter(this);
        boolean r5 = r4.containsKey(r3);     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        return r5;
    L10:
        th = move-exception;
        throw th;
    L5:
        return N.MsCvypjU(r3);
    }
}
