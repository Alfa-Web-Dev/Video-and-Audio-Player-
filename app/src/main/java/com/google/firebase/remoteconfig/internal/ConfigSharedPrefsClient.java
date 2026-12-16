package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigInfo;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ConfigSharedPrefsClient {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Date f44603f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final Date f44604g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f44605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f44606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f44607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f44608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f44609e;

    static class BackoffMetadata {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f44610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Date f44611b;

        BackoffMetadata(int r3, Date r4) {
            this.f44610a = r3;
            this.f44611b = r4;
        }

        Date a() {
            return this.f44611b;
        }

        int b() {
            return this.f44610a;
        }
    }

    public static class RealtimeBackoffMetadata {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f44612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Date f44613b;

        public RealtimeBackoffMetadata(int r3, Date r4) {
            this.f44612a = r3;
            this.f44613b = r4;
        }

        Date a() {
            return this.f44613b;
        }

        int b() {
            return this.f44612a;
        }
    }

    static {
        f44603f = new Date(-1);
        f44604g = new Date(-1);
    }

    public ConfigSharedPrefsClient(SharedPreferences r3) {
        this.f44605a = r3;
        this.f44606b = new Object();
        this.f44607c = new Object();
        this.f44608d = new Object();
        this.f44609e = new Object();
    }

    BackoffMetadata a() {
        Object r3 = this.f44607c;
        monitor-enter(r3);
        BackoffMetadata r4 = new BackoffMetadata(this.f44605a.getInt("num_failed_fetches", 0), new Date(this.f44605a.getLong("backoff_end_time_in_millis", -1)));     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public Map b() {
        JSONObject r3 = new JSONObject(this.f44605a.getString("customSignals", "{}"));     // Catch: JSONException -> L9
        HashMap r4 = new HashMap();     // Catch: JSONException -> L9
        Iterator<String> r5 = r3.keys();     // Catch: JSONException -> L9
    L5:
        if (r5.hasNext() == false) goto L8;
        String r6 = r5.next();     // Catch: JSONException -> L9
        r4.put(r6, r3.optString(r6));     // Catch: JSONException -> L9
    L8:
        return r4;
    L10:
        return new HashMap();
    }

    public long c() {
        return this.f44605a.getLong("fetch_timeout_in_seconds", 60);
    }

    public FirebaseRemoteConfigInfo d() {
        Object r3 = this.f44606b;
        monitor-enter(r3);
        long r4 = this.f44605a.getLong("last_fetch_time_in_millis", -1);     // Catch: Throwable -> L7
        int r5 = this.f44605a.getInt("last_fetch_status", 0);     // Catch: Throwable -> L7
        FirebaseRemoteConfigSettings r6 = new FirebaseRemoteConfigSettings.Builder().d(this.f44605a.getLong("fetch_timeout_in_seconds", 60)).e(this.f44605a.getLong("minimum_fetch_interval_in_seconds", ConfigFetchHandler.f44534j)).c();     // Catch: Throwable -> L7
        FirebaseRemoteConfigInfoImpl r7 = FirebaseRemoteConfigInfoImpl.b().c(r5).d(r4).b(r6).a();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r7;
    L7:
        th = move-exception;
        throw th;
    }

    String e() {
        return this.f44605a.getString("last_fetch_etag", null);
    }

    Date f() {
        return new Date(this.f44605a.getLong("last_fetch_time_in_millis", -1));
    }

    long g() {
        return this.f44605a.getLong("last_template_version", 0);
    }

    public long h() {
        return this.f44605a.getLong("minimum_fetch_interval_in_seconds", ConfigFetchHandler.f44534j);
    }

    public RealtimeBackoffMetadata i() {
        Object r3 = this.f44608d;
        monitor-enter(r3);
        RealtimeBackoffMetadata r4 = new RealtimeBackoffMetadata(this.f44605a.getInt("num_failed_realtime_streams", 0), new Date(this.f44605a.getLong("realtime_backoff_end_time_in_millis", -1)));     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    void j() {
        l(0, f44604g);
    }

    void k() {
        q(0, f44604g);
    }

    void l(int r5, Date r6) {
        Object r3 = this.f44607c;
        monitor-enter(r3);
        this.f44605a.edit().putInt("num_failed_fetches", r5).putLong("backoff_end_time_in_millis", r6.getTime()).apply();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void m(FirebaseRemoteConfigSettings r6) {
        Object r3 = this.f44606b;
        monitor-enter(r3);
        this.f44605a.edit().putLong("fetch_timeout_in_seconds", r6.a()).putLong("minimum_fetch_interval_in_seconds", r6.b()).commit();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void n(String r4) {
        Object r3 = this.f44606b;
        monitor-enter(r3);
        this.f44605a.edit().putString("last_fetch_etag", r4).apply();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void o(long r4) {
        Object r3 = this.f44606b;
        monitor-enter(r3);
        this.f44605a.edit().putLong("last_template_version", r4).apply();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void p(Date r6) {
        Object r3 = this.f44608d;
        monitor-enter(r3);
        this.f44605a.edit().putLong("realtime_backoff_end_time_in_millis", r6.getTime()).apply();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void q(int r5, Date r6) {
        Object r3 = this.f44608d;
        monitor-enter(r3);
        this.f44605a.edit().putInt("num_failed_realtime_streams", r5).putLong("realtime_backoff_end_time_in_millis", r6.getTime()).apply();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void r() {
        Object r3 = this.f44606b;
        monitor-enter(r3);
        this.f44605a.edit().putInt("last_fetch_status", 1).apply();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void s(Date r6) {
        Object r3 = this.f44606b;
        monitor-enter(r3);
        this.f44605a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", r6.getTime()).apply();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void t() {
        Object r3 = this.f44606b;
        monitor-enter(r3);
        this.f44605a.edit().putInt("last_fetch_status", 2).apply();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
