package com.pgl.ssdk.ces;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.appevents.UserDataStore;
import com.pgl.ssdk.ar;
import com.pgl.ssdk.aw;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f58679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f58680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0346b f58681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0346b f58682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0346b f58683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0346b f58684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f58685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f58686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f58687i;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f58688a;

        a(b r3) {
            this.f58688a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.a(this.f58688a);
        }
    }

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.b$b, reason: collision with other inner class name */
    private static final class C0346b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long[] f58689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f58690b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f58691c;

        C0346b(int r3, long r4) {
            this.f58689a = new long[r3];
            this.f58690b = new long[r3];
            this.f58691c = r4;
        }

        C0346b a() {
            long[] r3 = this.f58689a;
            long[] r4 = Arrays.copyOf(r3, r3.length);
            long[] r5 = this.f58690b;
            return new C0346b(r4, Arrays.copyOf(r5, r5.length), this.f58691c);
        }

        void b() {
            Arrays.fill(this.f58689a, 0);
            Arrays.fill(this.f58690b, 0);
        }

        long c(long r7) {
            long r8 = r7 / this.f58691c;
            long r3 = 0;
            int r4 = 0;
        L4:
            if (r4 >= this.f58689a.length) goto L9;
            if (a(this.f58690b[r4], r8) == false) goto L8;
            r3 = r3 + this.f58689a[r4];
        L8:
            r4 = r4 + 1;
            goto L4
        L9:
            return r3;
        }

        private C0346b(long[] r3, long[] r4, long r5) {
            this.f58689a = r3;
            this.f58690b = r4;
            this.f58691c = r5;
        }

        void a(JSONObject r3) {
            b();
            if (r3 != null) goto L5;
            return;
        L5:
            b.a(r3.optJSONArray(UserDataStore.CITY), this.f58689a);
            b.a(r3.optJSONArray("st"), this.f58690b);
        }

        boolean b(long r6) {
            long r7 = r6 / this.f58691c;
            long[] r3 = this.f58689a;
            int r4 = (int) (r7 % ((long) r3.length));
            long[] r5 = this.f58690b;
            if (r5[r4] == r7) goto L5;
            r5[r4] = r7;
            r3[r4] = 0;
        L5:
            r3[r4] = r3[r4] + 1;
            return true;
        }

        JSONObject c() {
            JSONObject r3 = new JSONObject();
            r3.put(UserDataStore.CITY, b.a(this.f58689a));
            r3.put("st", b.a(this.f58690b));
            return r3;
        }

        boolean a(long r8) {
            long r9 = r8 / this.f58691c;
            int r3 = 0;
            boolean r4 = false;
        L3:
            long[] r5 = this.f58689a;
            if (r3 >= r5.length) goto L13;
            if (r5[r3] != 0) goto L10;
            if (this.f58690b[r3] != 0) goto L10;
        L12:
            r3 = r3 + 1;
        L10:
            if (a(this.f58690b[r3], r9) == true) goto L12;
            this.f58689a[r3] = 0;
            this.f58690b[r3] = 0;
            r4 = true;
            goto L12
        L13:
            return r4;
        }

        private boolean a(long r3, long r5) {
            if (r3 > 0) goto L5;
            return false;
        L5:
            if (r5 >= r3) goto L7;
            return false;
        L7:
            if ((r5 - r3) >= this.f58689a.length) goto L13;
            return true;
        L13:
            return false;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0346b f58692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0346b f58693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C0346b f58694c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C0346b f58695d;

        c(C0346b r3, C0346b r4, C0346b r5, C0346b r6) {
            this.f58692a = r3;
            this.f58693b = r4;
            this.f58694c = r5;
            this.f58695d = r6;
        }

        String a() {
            JSONObject r3 = new JSONObject();
            r3.put("s1", this.f58692a.c());     // Catch: JSONException -> L11
            r3.put("s24", this.f58693b.c());     // Catch: JSONException -> L11
            r3.put("c1", this.f58694c.c());     // Catch: JSONException -> L11
            r3.put("c24", this.f58695d.c());     // Catch: JSONException -> L11
            return r3.toString();
        L11:
            return null;
        }
    }

    b(Context r8) {
        this.f58679a = new Object();
        this.f58681c = new C0346b(12, 300);
        this.f58682d = new C0346b(24, 3600);
        this.f58683e = new C0346b(12, 300);
        this.f58684f = new C0346b(24, 3600);
        this.f58680b = r8;
    }

    static /* synthetic */ JSONArray a(long[] r3) {
        return b(r3);
    }

    private static JSONArray b(long[] r5) {
        JSONArray r3 = new JSONArray();
        int r4 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r3.put(r5[r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    private void c() {
    L2:
        Object r3 = this.f58679a;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f58686h == false) goto L6;
        c r4 = new c(this.f58681c.a(), this.f58682d.a(), this.f58683e.a(), this.f58684f.a());     // Catch: Throwable -> L9
        this.f58686h = false;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        String r5 = r4.a();
        if (r5 == null) goto L15;
        aw.b(this.f58680b, "ss_ade_cache_v1", r5);
        goto L2
    L15:
        Object r6 = this.f58679a;
        monitor-enter(r6);
        this.f58686h = true;     // Catch: Throwable -> L21
        this.f58687i = false;     // Catch: Throwable -> L21
        monitor-exit(r6);     // Catch: Throwable -> L21
        return;
    L21:
        th = move-exception;
        throw th;
    L6:
        this.f58687i = false;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
    }

    private void d() {
        this.f58686h = true;
        if (this.f58687i == false) goto L5;
        return;
    L5:
        this.f58687i = true;
        ar.b(new a(this));
    }

    Map<String, Object> e() {
        Object r3 = this.f58679a;
        monitor-enter(r3);
        a();     // Catch: Throwable -> L7
        long r4 = System.currentTimeMillis() / 1000;     // Catch: Throwable -> L7
        if (a(r4) == false) goto L9;
        d();     // Catch: Throwable -> L7
    L9:
        HashMap r5 = new HashMap();     // Catch: Throwable -> L7
        r5.put("show_cnt_1h", Long.valueOf(this.f58681c.c(r4)));     // Catch: Throwable -> L7
        r5.put("click_cnt_1h", Long.valueOf(this.f58683e.c(r4)));     // Catch: Throwable -> L7
        r5.put("show_cnt_1d", Long.valueOf(this.f58682d.c(r4)));     // Catch: Throwable -> L7
        r5.put("click_cnt_1d", Long.valueOf(this.f58684f.c(r4)));     // Catch: Throwable -> L7
        monitor-exit(r3);
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    private void a() {
        if (this.f58685g == false) goto L5;
        return;
    L5:
        b();
        if (a(System.currentTimeMillis() / 1000) == false) goto L8;
        d();
    L8:
        this.f58685g = true;
    }

    private void b() {
        String r3 = aw.a(this.f58680b, "ss_ade_cache_v1", "");
        if (TextUtils.isEmpty(r3) == false) goto L9;
        return;
    L9:
        JSONObject r4 = new JSONObject(r3);     // Catch: JSONException -> L7
        this.f58681c.a(r4.optJSONObject("s1"));     // Catch: JSONException -> L7
        this.f58682d.a(r4.optJSONObject("s24"));     // Catch: JSONException -> L7
        this.f58683e.a(r4.optJSONObject("c1"));     // Catch: JSONException -> L7
        this.f58684f.a(r4.optJSONObject("c24"));     // Catch: JSONException -> L7
        return;
    L7:
        this.f58681c.b();
        this.f58682d.b();
        this.f58683e.b();
        this.f58684f.b();
    }

    private static void b(JSONArray r6, long[] r7) {
        if (r6 != null) goto L12;
        return;
    L12:
        int r3 = Math.min(r7.length, r6.length());     // Catch: Throwable -> L10
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L15;
        r7[r4] = r6.optLong(r4, 0);     // Catch: Throwable -> L10
        r4 = r4 + 1;
        goto L6
    L15:
        return;
    L10:
        Arrays.fill(r7, 0);
    }

    void a(int r4, long r5) {
        Object r3 = this.f58679a;
        monitor-enter(r3);
        a();     // Catch: Throwable -> L7
        if (r4 != 1) goto L9;
        C0346b r6 = this.f58681c;     // Catch: Throwable -> L7
    L10:
        if (r4 != 1) goto L12;
        C0346b r7 = this.f58682d;     // Catch: Throwable -> L7
    L13:
        a(r5);     // Catch: Throwable -> L7
        r6.b(r5);     // Catch: Throwable -> L7
        r7.b(r5);     // Catch: Throwable -> L7
        d();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L12:
        r7 = this.f58684f;     // Catch: Throwable -> L7
        goto L13
    L9:
        r6 = this.f58683e;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ void a(b r3) {
        r3.c();
    }

    static /* synthetic */ void a(JSONArray r3, long[] r4) {
        b(r3, r4);
    }

    static boolean a(int r3) {
        if (r3 != 1) goto L5;
    L8:
        return true;
    L5:
        if (r3 == 2) goto L8;
        return false;
    }

    private boolean a(long r3) {
        boolean r4 = (this.f58681c.a(r3) | this.f58682d.a(r3)) | this.f58683e.a(r3);
        return this.f58684f.a(r3) | r4;
    }
}
