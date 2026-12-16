package com.apm.insight.b;

import android.os.SystemClock;
import android.util.Printer;
import androidx.annotation.Nullable;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f23909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Printer f23910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final CopyOnWriteArrayList<e> f23911c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile boolean f23912d;

    public interface a {
        @Nullable
        String a();

        String b();

        String c();
    }

    static {
        f23911c = new CopyOnWriteArrayList();
        f23912d = false;
    }

    public static void a() {
        if (f23909a == false) goto L5;
        return;
    L5:
        f23909a = true;
        f23910b = new AnonymousClass1();
        i.a();
        i.a(f23910b);
    }

    public static void a(e r3) {
        CopyOnWriteArrayList<e> r4 = f23911c;
        monitor-enter(r4);
        r4.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void a(boolean r4, String r5) {
        e.f23853a = System.nanoTime() / 1000000;
        e.f23854b = SystemClock.currentThreadTimeMillis();
        CopyOnWriteArrayList<e> r3 = f23911c;
        int r6 = 0;
    L4:
        if (r6 >= r3.size()) goto L21;
        e r7 = r3.get(r6);
        if (r7 != null) goto L8;
    L16:
        if (r4 == true) goto L20;
        if (r7.f23855c == false) goto L20;
        r7.b("");
    L20:
        r6 = r6 + 1;
        goto L4
    L8:
        if (r7.a() == false) goto L16;
        if (r4 == false) goto L14;
        if (r7.f23855c == true) goto L20;
        r7.a(r5);
        goto L20
    L14:
        if (r7.f23855c == false) goto L20;
        r7.b(r5);
        goto L20
    }
}
