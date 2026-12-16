package com.google.firebase.database.logging;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultLogger implements Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f43610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Logger.Level f43611b;

    /* JADX INFO: renamed from: com.google.firebase.database.logging.DefaultLogger$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f43612a = null;

        static {
            int[] r3 = new int[Logger.Level.values().length];
            f43612a = r3;
            r3[Logger.Level.f43619d.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            f43612a[Logger.Level.f43618c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            f43612a[Logger.Level.f43617b.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            f43612a[Logger.Level.f43616a.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public DefaultLogger(Logger.Level r3, List r4) {
        if (r4 == null) goto L5;
        this.f43610a = new HashSet(r4);
    L6:
        this.f43611b = r3;
        return;
    L5:
        this.f43610a = null;
        goto L6
    }

    @Override // com.google.firebase.database.logging.Logger
    public void a(Logger.Level r3, String r4, String r5, long r6) {
        if (f(r3, r4) == false) goto L23;
        String r7 = b(r3, r4, r5, r6);
        int r8 = AnonymousClass1.f43612a[r3.ordinal()];
        if (r8 != 1) goto L7;
        d(r4, r7);
        return;
    L7:
        if (r8 != 2) goto L9;
        g(r4, r7);
        return;
    L9:
        if (r8 != 3) goto L11;
        e(r4, r7);
        return;
    L11:
        if (r8 != 4) goto L15;
        c(r4, r7);
        return;
    L15:
        throw new RuntimeException("Should not reach here!");
    }

    protected String b(Logger.Level r3, String r4, String r5, long r6) {
        return new Date(r6).toString() + " [" + r3 + "] " + r4 + ": " + r5;
    }

    protected void c(String r3, String r4) {
        System.out.println(r4);
    }

    protected void d(String r3, String r4) {
        System.err.println(r4);
    }

    protected void e(String r3, String r4) {
        System.out.println(r4);
    }

    protected boolean f(Logger.Level r3, String r4) {
        if (r3.ordinal() >= this.f43611b.ordinal()) goto L5;
        return false;
    L5:
        if (this.f43610a != null) goto L7;
        return true;
    L7:
        if (r3.ordinal() <= Logger.Level.f43616a.ordinal()) goto L9;
        return true;
    L9:
        if (this.f43610a.contains(r4) == false) goto L16;
        return true;
    L16:
        return false;
    }

    protected void g(String r3, String r4) {
        System.out.println(r4);
    }

    @Override // com.google.firebase.database.logging.Logger
    public Logger.Level getLogLevel() {
        return this.f43611b;
    }
}
