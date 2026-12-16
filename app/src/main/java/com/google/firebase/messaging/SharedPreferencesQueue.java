package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class SharedPreferencesQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f44277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f44279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ArrayDeque f44280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f44281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f44282f;

    private SharedPreferencesQueue(SharedPreferences r3, String r4, String r5, Executor r6) {
        this.f44280d = new ArrayDeque();
        this.f44282f = false;
        this.f44277a = r3;
        this.f44278b = r4;
        this.f44279c = r5;
        this.f44281e = r6;
    }

    public static /* synthetic */ void a(SharedPreferencesQueue r3) {
        r3.i();
    }

    private boolean c(boolean r3) {
        if (r3 == true) goto L4;
    L6:
        return r3;
    L4:
        if (this.f44282f == true) goto L6;
        j();
        goto L6
    }

    static SharedPreferencesQueue d(SharedPreferences r3, String r4, String r5, Executor r6) {
        SharedPreferencesQueue r7 = new SharedPreferencesQueue(r3, r4, r5, r6);
        r7.e();
        return r7;
    }

    private void e() {
        ArrayDeque r3 = this.f44280d;
        monitor-enter(r3);
        this.f44280d.clear();     // Catch: Throwable -> L12
        String r4 = this.f44277a.getString(this.f44278b, "");     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r4) == false) goto L7;
    L22:
        monitor-exit(r3);     // Catch: Throwable -> L12
        return;
    L7:
        if (r4.contains(this.f44279c) == false) goto L22;
        String[] r5 = r4.split(this.f44279c, -1);     // Catch: Throwable -> L12
        if (r5.length != 0) goto L14;
        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");     // Catch: Throwable -> L12
    L14:
        int r6 = r5.length;     // Catch: Throwable -> L12
        int r7 = 0;
    L15:
        if (r7 >= r6) goto L20;
        String r8 = r5[r7];     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r8) == true) goto L19;
        this.f44280d.add(r8);     // Catch: Throwable -> L12
    L19:
        r7 = r7 + 1;     // Catch: Throwable -> L12
        goto L15
    L20:
        monitor-exit(r3);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    private void i() {
        ArrayDeque r3 = this.f44280d;
        monitor-enter(r3);
        this.f44277a.edit().putString(this.f44278b, h()).commit();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void j() {
        this.f44281e.execute(new c0(this));
    }

    public boolean b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        if (r3.contains(this.f44279c) == true) goto L19;
        ArrayDeque r4 = this.f44280d;
        monitor-enter(r4);
        boolean r5 = c(this.f44280d.add(r3));     // Catch: Throwable -> L12
        monitor-exit(r4);     // Catch: Throwable -> L12
        return r5;
    L12:
        th = move-exception;
        throw th;
    L19:
        return false;
    }

    public String f() {
        ArrayDeque r3 = this.f44280d;
        monitor-enter(r3);
        String r4 = (String) this.f44280d.peek();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean g(Object r3) {
        ArrayDeque r4 = this.f44280d;
        monitor-enter(r4);
        boolean r5 = c(this.f44280d.remove(r3));     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public String h() {
        StringBuilder r3 = new StringBuilder();
        Iterator r4 = this.f44280d.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        r3.append((String) r4.next());
        r3.append(this.f44279c);
        goto L4
    L7:
        return r3.toString();
    }
}
