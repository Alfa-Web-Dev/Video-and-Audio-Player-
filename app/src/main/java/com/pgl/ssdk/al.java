package com.pgl.ssdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile al f58635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f58636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Integer> f58637c;

    static {
    }

    private al(Context r3) {
        this.f58636b = null;
        this.f58637c = new ArrayList();
        this.f58636b = r3;
    }

    public static al a(Context r3) {
        if (f58635a != null) goto L16;
        monitor-enter(al.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f58635a != null) goto L11;
        f58635a = new al(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(al.class);     // Catch: Throwable -> L9
    L16:
        return f58635a;
    }

    public int b() {
        Intent r3 = this.f58636b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.getIntExtra("plugged", 0);
    }

    public int c() {
        Intent r3 = this.f58636b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (r3 != null) goto L6;
        return 0;
    L6:
        return Math.round(((r3.getIntExtra("level", 0) / r3.getIntExtra("scale", 0)) * 100.0f) * 10.0f) / 10;
    }

    public synchronized String d() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f58637c.size() <= 0) goto L6;
        List<Integer> r3 = this.f58637c;     // Catch: Throwable -> L8
        String r4 = String.valueOf(r3.get(r3.size() - 1).intValue() % 10000);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r4;
    L6:
        monitor-exit(this);
        return "-1";
    }

    public synchronized String e() {
        monitor-enter(this);
        String r3 = new JSONArray(this.f58637c).toString();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @SuppressLint({"DefaultLocale"})
    public int f() {
        int r3 = 0;
        monitor-enter(this);     // Catch: Throwable -> L11 Exception -> L13
        r3 = b();     // Catch: Throwable -> L8
        int r4 = c();     // Catch: Throwable -> L8
        monitor-exit(this);
        return (r3 * 10000) + r4;
    L8:
        th = move-exception;
        throw th;     // Catch: Throwable -> L11 Exception -> L13
    L11:
        th = move-exception;
        throw th;
    L14:
        return r3 * 10000;
    }

    public void a() {
        int r3 = f();
        if (r3 == (-1)) goto L14;
        this.f58637c.add(Integer.valueOf(r3));
        int r4 = this.f58637c.size();     // Catch: Throwable -> L10
        if (r4 <= 20) goto L13;
        ArrayList r5 = new ArrayList(this.f58637c.subList(r4 - 10, r4));     // Catch: Throwable -> L10
        this.f58637c.clear();     // Catch: Throwable -> L10
        this.f58637c = r5;     // Catch: Throwable -> L10
        return;
    L13:
        return;
    L15:
        return;
    }
}
