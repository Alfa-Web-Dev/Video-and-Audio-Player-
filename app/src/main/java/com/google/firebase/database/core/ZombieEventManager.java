package com.google.firebase.database.core;

import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.QuerySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ZombieEventManager implements EventRegistrationZombieListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ZombieEventManager f43417b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final HashMap f43418a;

    static {
        f43417b = new ZombieEventManager();
    }

    private ZombieEventManager() {
        this.f43418a = new HashMap();
    }

    public static ZombieEventManager b() {
        return f43417b;
    }

    private void d(EventRegistration r7) {
        HashMap r3 = this.f43418a;
        monitor-enter(r3);
        List r4 = (List) this.f43418a.get(r7);     // Catch: Throwable -> L11
        boolean r5 = true;
        int r6 = 0;
        int r8 = 0;
        if (r4 != null) goto L7;
    L18:
        if (r8 == 0) goto L20;
    L23:
        Utilities.f(r5);     // Catch: Throwable -> L11
        if (r7.e().f() == true) goto L36;
        EventRegistration r9 = r7.a(QuerySpec.a(r7.e().e()));     // Catch: Throwable -> L11
        List r10 = (List) this.f43418a.get(r9);     // Catch: Throwable -> L11
        if (r10 == null) goto L36;
    L28:
        if (r6 >= r10.size()) goto L34;
        if (r10.get(r6) == r7) goto L31;
        r6 = r6 + 1;     // Catch: Throwable -> L11
        goto L28
    L31:
        r10.remove(r6);     // Catch: Throwable -> L11
    L34:
        if (r10.isEmpty() == false) goto L36;
        this.f43418a.remove(r9);     // Catch: Throwable -> L11
    L36:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L20:
        if (r7.g() == false) goto L23;
        r5 = false;
    L7:
        if (r8 >= r4.size()) goto L14;
        if (r4.get(r8) == r7) goto L10;
        r8 = r8 + 1;     // Catch: Throwable -> L11
        goto L7
    L10:
        r4.remove(r8);     // Catch: Throwable -> L11
        r8 = 1;
    L16:
        if (r4.isEmpty() == false) goto L18;
        this.f43418a.remove(r7);     // Catch: Throwable -> L11
        goto L18
    L14:
        r8 = 0;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.firebase.database.core.EventRegistrationZombieListener
    public void a(EventRegistration r3) {
        d(r3);
    }

    public void c(EventRegistration r5) {
        HashMap r3 = this.f43418a;
        monitor-enter(r3);
        List r4 = (List) this.f43418a.get(r5);     // Catch: Throwable -> L7
        if (r4 != null) goto L9;
        r4 = new ArrayList();     // Catch: Throwable -> L7
        this.f43418a.put(r5, r4);     // Catch: Throwable -> L7
    L9:
        r4.add(r5);     // Catch: Throwable -> L7
        if (r5.e().f() == true) goto L15;
        EventRegistration r6 = r5.a(QuerySpec.a(r5.e().e()));     // Catch: Throwable -> L7
        List r7 = (List) this.f43418a.get(r6);     // Catch: Throwable -> L7
        if (r7 != null) goto L14;
        r7 = new ArrayList();     // Catch: Throwable -> L7
        this.f43418a.put(r6, r7);     // Catch: Throwable -> L7
    L14:
        r7.add(r5);     // Catch: Throwable -> L7
    L15:
        r5.j(true);     // Catch: Throwable -> L7
        r5.k(this);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void e(EventRegistration r6) {
        HashMap r3 = this.f43418a;
        monitor-enter(r3);
        List r4 = (List) this.f43418a.get(r6);     // Catch: Throwable -> L15
        if (r4 != null) goto L7;
    L19:
        monitor-exit(r3);     // Catch: Throwable -> L15
        return;
    L7:
        if (r4.isEmpty() == true) goto L19;
        if (r6.e().f() == false) goto L18;
        HashSet r7 = new HashSet();     // Catch: Throwable -> L15
        int r5 = r4.size() - 1;     // Catch: Throwable -> L15
    L11:
        if (r5 < 0) goto L19;
        EventRegistration r8 = (EventRegistration) r4.get(r5);     // Catch: Throwable -> L15
        if (r7.contains(r8.e()) == true) goto L17;
        r7.add(r8.e());     // Catch: Throwable -> L15
        r8.l();     // Catch: Throwable -> L15
    L17:
        r5 = r5 - 1;     // Catch: Throwable -> L15
        goto L11
    L18:
        ((EventRegistration) r4.get(0)).l();     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }
}
