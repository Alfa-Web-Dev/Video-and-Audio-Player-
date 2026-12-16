package com.google.android.play.core.splitinstall;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzaa implements SplitInstallManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzbc f34846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzx f34847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zzs f34848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zzbe f34849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f34850e;

    zzaa(zzbc r3, zzx r4, zzs r5, zzbe r6) {
        this.f34850e = new Handler(Looper.getMainLooper());
        this.f34846a = r3;
        this.f34847b = r4;
        this.f34848c = r5;
        this.f34849d = r6;
    }

    static /* bridge */ /* synthetic */ zzx e(zzaa r3) {
        return r3.f34847b;
    }

    static /* bridge */ /* synthetic */ List f(List r3) {
        return g(r3);
    }

    private static List g(List r3) {
        ArrayList r4 = new ArrayList(r3.size());
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add(((Locale) r5.next()).toLanguageTag());
        goto L4
    L6:
        return r4;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task a(SplitInstallRequest r6) {
        com.google.android.play.core.splitinstall.internal.zzn r3 = new com.google.android.play.core.splitinstall.internal.zzn();
        r3.b(1);
        r6.a().isEmpty();
        List r4 = r6.a();
        if (r4.isEmpty() == true) goto L13;
        Set r5 = this.f34848c.d();
        if (r5 == null) goto L13;
        HashSet r7 = new HashSet();
        Iterator r8 = r4.iterator();
    L9:
        if (r8.hasNext() == false) goto L12;
        r7.add(((Locale) r8.next()).getLanguage());
        goto L9
    L12:
        if (r5.containsAll(r7) == true) goto L13;
    L20:
        this.f34849d.c(r6.b());
        return this.f34846a.c(r6.b(), g(r6.a()), r3);
    L13:
        List r9 = r6.b();
        if (this.f34848c.c().containsAll(r9) == false) goto L20;
        if (Collections.disjoint(r6.b(), this.f34849d.a()) == false) goto L20;
        this.f34850e.post(new zzy(this, r6));
        return Tasks.forResult(0);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final synchronized void b(SplitInstallStateUpdatedListener r3) {
        monitor-enter(this);
        this.f34847b.d(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final synchronized void c(SplitInstallStateUpdatedListener r3) {
        monitor-enter(this);
        this.f34847b.b(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Set d() {
        return this.f34848c.c();
    }
}
