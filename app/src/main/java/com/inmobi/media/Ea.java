package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Ea {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f46485b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f46486a;

    static {
        f46485b = new ConcurrentHashMap();
    }

    public Ea(Context r3, String r4) {
        this.f46486a = r3.getSharedPreferences(r4, 0);
    }

    public static void a(Ea r3, String r4, boolean r5) {
        Intrinsics.h(r4, "key");
        SharedPreferences.Editor r6 = r3.f46486a.edit();
        r6.putBoolean(r4, r5);
        r6.apply();
    }

    public final boolean a(String r3) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r3, "key");
        if (this.f46486a.contains(r3) == false) goto L6;
        SharedPreferences.Editor r4 = this.f46486a.edit();
        r4.remove(r3);
        r4.apply();
        return true;
    L6:
        return false;
    }

    public final void a(String r3, String r4, boolean r5) {
        Intrinsics.h(r3, "key");
        SharedPreferences.Editor r6 = this.f46486a.edit();
        r6.putString(r3, r4);
        if (r5 == false) goto L6;
        r6.commit();
        return;
    L6:
        r6.apply();
    }

    public final void a(String r3, int r4, boolean r5) {
        Intrinsics.h(r3, "key");
        SharedPreferences.Editor r6 = this.f46486a.edit();
        r6.putInt(r3, r4);
        if (r5 == false) goto L6;
        r6.commit();
        return;
    L6:
        r6.apply();
    }

    public final void a(String r3, long r4, boolean r5) {
        Intrinsics.h(r3, "key");
        SharedPreferences.Editor r6 = this.f46486a.edit();
        r6.putLong(r3, r4);
        if (r5 == false) goto L6;
        r6.commit();
        return;
    L6:
        r6.apply();
    }
}
