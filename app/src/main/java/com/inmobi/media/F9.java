package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class F9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f46534a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f46535b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f46536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f46537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static JSONObject f46538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static JSONObject f46539f;

    static {
        f46534a = new Object();
        f46535b = new Object();
    }

    public static final void a(JSONObject r4) {
        Object r3 = f46535b;
        monitor-enter(r3);
        Objects.toString(f46539f);     // Catch: Throwable -> L9
        Objects.toString(r4);     // Catch: Throwable -> L9
        f46539f = r4;     // Catch: Throwable -> L9
        f46537d = true;     // Catch: Throwable -> L9
        Context r5 = Ji.f46860a;     // Catch: Throwable -> L9
        if (r5 == null) goto L12;
        ConcurrentHashMap r6 = Ea.f46485b;     // Catch: Throwable -> L9
        Ea r7 = Da.a(r5, "unified_id_info_store");     // Catch: Throwable -> L9
        JSONObject r8 = f46539f;     // Catch: Throwable -> L9
        if (r8 != null) goto L11;
        r7.a("publisher_provided_unified_id");     // Catch: Throwable -> L9
        goto L12
    L11:
        r7.a("publisher_provided_unified_id", String.valueOf(r8), false);     // Catch: Throwable -> L9
        Unit r9 = Unit.f86163a;     // Catch: Throwable -> L9
    L12:
        monitor-exit(r3);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public static final JSONObject b() {
        Object r3 = f46534a;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (f46536c == false) goto L12;
        JSONObject r4 = f46538e;     // Catch: Throwable -> L9
        monitor-exit(r3);
        return r4;
    L12:
        f46536c = true;     // Catch: Throwable -> L9
        Context r5 = Ji.f46860a;     // Catch: Throwable -> L9
        if (r5 == null) goto L24;
        ConcurrentHashMap r6 = Ea.f46485b;     // Catch: Throwable -> L9
        Ea r7 = Da.a(r5, "unified_id_info_store");     // Catch: Throwable -> L9
        Intrinsics.h("ufids", "key");     // Catch: Throwable -> L9
        String r8 = r7.f46486a.getString("ufids", null);     // Catch: Throwable -> L9
        if (r8 == null) goto L24;
        f46538e = new JSONObject(r8);     // Catch: Throwable -> L9 JSONException -> L19
    L21:
        JSONObject r9 = f46538e;     // Catch: Throwable -> L9
        monitor-exit(r3);
        return r9;
    L19:
        e = move-exception;
        e.getMessage();     // Catch: Throwable -> L9
    L24:
        monitor-exit(r3);
        return null;
    }

    public static final JSONObject a() {
        Object r3 = f46535b;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (f46537d == false) goto L12;
        Objects.toString(f46539f);     // Catch: Throwable -> L9
        JSONObject r4 = f46539f;     // Catch: Throwable -> L9
        monitor-exit(r3);
        return r4;
    L12:
        f46537d = true;     // Catch: Throwable -> L9
        Context r5 = Ji.f46860a;     // Catch: Throwable -> L9
        String r6 = null;
        if (r5 == null) goto L29;
        ConcurrentHashMap r7 = Ea.f46485b;     // Catch: Throwable -> L9
        Ea r8 = Da.a(r5, "unified_id_info_store");     // Catch: Throwable -> L9
        Intrinsics.h("publisher_provided_unified_id", "key");     // Catch: Throwable -> L9
        r6 = r8.f46486a.getString("publisher_provided_unified_id", null);     // Catch: Throwable -> L9
    L29:
        f46539f = new JSONObject(r6);     // Catch: Throwable -> L9 NullPointerException -> L17 JSONException -> L19
    L23:
        Objects.toString(f46539f);     // Catch: Throwable -> L9
        JSONObject r9 = f46539f;     // Catch: Throwable -> L9
        monitor-exit(r3);
        return r9;
    L19:
        e = move-exception;
        e.getMessage();     // Catch: Throwable -> L9
    L17:
        e = move-exception;
        e.getMessage();     // Catch: Throwable -> L9
        goto L23
    }

    public static final void b(JSONObject r5) {
        Object r3 = f46534a;
        monitor-enter(r3);
        f46538e = r5;     // Catch: Throwable -> L9
        f46536c = true;     // Catch: Throwable -> L9
        Context r6 = Ji.f46860a;     // Catch: Throwable -> L9
        if (r6 == null) goto L17;
        ConcurrentHashMap r4 = Ea.f46485b;     // Catch: Throwable -> L9
        Ea r7 = Da.a(r6, "unified_id_info_store");     // Catch: Throwable -> L9
        JSONObject r8 = f46538e;     // Catch: Throwable -> L9
        if (r8 != null) goto L11;
        r7.a("ufids");     // Catch: Throwable -> L9
    L12:
        SharedPreferences.Editor r9 = PreferenceManager.getDefaultSharedPreferences(r6).edit();     // Catch: Throwable -> L9
        JSONObject r10 = f46538e;     // Catch: Throwable -> L9
        if (r10 != null) goto L15;
        r9.remove("InMobi_unifiedId");     // Catch: Throwable -> L9
    L16:
        r9.apply();     // Catch: Throwable -> L9
        goto L17
    L15:
        r9.putString("InMobi_unifiedId", String.valueOf(r10));     // Catch: Throwable -> L9
        goto L16
    L11:
        r7.a("ufids", String.valueOf(r8), false);     // Catch: Throwable -> L9
    L17:
        monitor-exit(r3);
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
