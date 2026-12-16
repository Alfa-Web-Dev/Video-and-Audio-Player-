package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f34895a;

    public zzbe(Context r3) {
        this.f34895a = r3;
    }

    private final SharedPreferences d() {
        return this.f34895a.getSharedPreferences("playcore_split_install_internal", 0);
    }

    public final Set a() {
        monitor-enter(zzbe.class);
        Set<String> r3 = d().getStringSet("modules_to_uninstall_if_emulated", new HashSet());     // Catch: Throwable -> L8 Exception -> L10
        if (r3 != null) goto L11;
        r3 = new HashSet();     // Catch: Throwable -> L8 Exception -> L10
    L11:
        monitor-exit(zzbe.class);     // Catch: Throwable -> L8
        return r3;
    L10:
        r3 = new HashSet();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public final void b() {
        monitor-enter(zzbe.class);
        d().edit().putStringSet("modules_to_uninstall_if_emulated", new HashSet()).apply();     // Catch: Throwable -> L7
        monitor-exit(zzbe.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    final void c(Collection r7) {
        monitor-enter(zzbe.class);
        Set r3 = a();     // Catch: Throwable -> L12
        HashSet r4 = new HashSet();     // Catch: Throwable -> L12
        Iterator r5 = r3.iterator();     // Catch: Throwable -> L12
        boolean r6 = false;
    L6:
        if (r5.hasNext() == false) goto L14;
        String r8 = (String) r5.next();     // Catch: Throwable -> L12
        if (r7.contains(r8) == true) goto L9;
        r4.add(r8);     // Catch: Throwable -> L12
        goto L6
    L9:
        r6 = true;
        goto L6
    L14:
        if (r6 == true) goto L21;
    L16:
        monitor-exit(zzbe.class);     // Catch: Throwable -> L12
        return;
    L21:
        d().edit().putStringSet("modules_to_uninstall_if_emulated", r4).apply();     // Catch: Throwable -> L12 Exception -> L20
    L12:
        th = move-exception;
        throw th;
    }
}
