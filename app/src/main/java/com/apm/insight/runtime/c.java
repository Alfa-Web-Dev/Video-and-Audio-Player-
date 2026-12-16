package com.apm.insight.runtime;

import androidx.annotation.NonNull;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ICrashCallback> f24271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ICrashCallback> f24272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<ICrashCallback> f24273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<ICrashCallback> f24274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<IOOMCallback> f24275e;

    /* JADX INFO: renamed from: com.apm.insight.runtime.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24276a = null;

        static {
            int[] r3 = new int[CrashType.values().length];
            f24276a = r3;
            r3[CrashType.ALL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            f24276a[CrashType.ANR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            f24276a[CrashType.JAVA.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            f24276a[CrashType.LAUNCH.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            f24276a[CrashType.NATIVE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    public c() {
        this.f24271a = new CopyOnWriteArrayList();
        this.f24272b = new CopyOnWriteArrayList();
        this.f24273c = new CopyOnWriteArrayList();
        this.f24274d = new CopyOnWriteArrayList();
        this.f24275e = new CopyOnWriteArrayList();
    }

    final void a(ICrashCallback r3, CrashType r4) {
        int r5 = AnonymousClass1.f24276a[r4.ordinal()];
        if (r5 != 1) goto L5;
        this.f24271a.add(r3);
        this.f24272b.add(r3);
        this.f24273c.add(r3);
        this.f24274d.add(r3);
        return;
    L5:
        if (r5 != 2) goto L7;
        this.f24274d.add(r3);
        return;
    L7:
        if (r5 != 3) goto L9;
        this.f24272b.add(r3);
        return;
    L9:
        if (r5 != 4) goto L11;
        this.f24271a.add(r3);
        return;
    L11:
        if (r5 == 5) goto L13;
        return;
    L13:
        this.f24273c.add(r3);
    }

    final void b(ICrashCallback r3, CrashType r4) {
        int r5 = AnonymousClass1.f24276a[r4.ordinal()];
        if (r5 != 1) goto L5;
        this.f24271a.remove(r3);
        this.f24272b.remove(r3);
        this.f24273c.remove(r3);
        this.f24274d.remove(r3);
        return;
    L5:
        if (r5 != 2) goto L7;
        this.f24274d.remove(r3);
        return;
    L7:
        if (r5 != 3) goto L9;
        this.f24272b.remove(r3);
        return;
    L9:
        if (r5 != 4) goto L11;
        this.f24271a.remove(r3);
        return;
    L11:
        if (r5 == 5) goto L13;
        return;
    L13:
        this.f24273c.remove(r3);
    }

    @NonNull
    public final List<ICrashCallback> c() {
        return this.f24272b;
    }

    @NonNull
    public final List<ICrashCallback> d() {
        return this.f24273c;
    }

    @NonNull
    public final List<ICrashCallback> e() {
        return this.f24274d;
    }

    final void a(IOOMCallback r3) {
        this.f24275e.add(r3);
    }

    final void b(IOOMCallback r3) {
        this.f24275e.remove(r3);
    }

    @NonNull
    public final List<IOOMCallback> a() {
        return this.f24275e;
    }

    @NonNull
    public final List<ICrashCallback> b() {
        return this.f24271a;
    }
}
