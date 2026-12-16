package com.mbridge.msdk.tracker;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap<String, m> f57002b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f57003a;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f57004a;

        a(m r3) {
            this.f57004a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.a().b();     // Catch: Exception -> L4
            m.a(this.f57004a).p().b();     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            if (com.mbridge.msdk.tracker.a.f56954a == false) goto L11;
            Log.e("TrackManager", "flush error", e);
            return;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f57005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f57006b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f57007c;

        b(m r3, e r4, JSONObject r5) {
            this.f57007c = r3;
            this.f57005a = r4;
            this.f57006b = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.a(this.f57007c).g().a(this.f57005a);     // Catch: Exception -> L5
            JSONObject r3 = this.f57006b;     // Catch: Exception -> L5
            if (r3 == null) goto L7;
            r3.put("session_id", this.f57007c.d());     // Catch: Exception -> L5
            long[] r4 = this.f57007c.e();     // Catch: Exception -> L5
            this.f57006b.put("track_time", r4[0]);     // Catch: Exception -> L5
            this.f57006b.put("track_count", r4[1]);     // Catch: Exception -> L5
            this.f57005a.a(this.f57006b);     // Catch: Exception -> L5
        L7:
            this.f57005a.b(m.a(this.f57007c).b().f57203f);     // Catch: Exception -> L5
            m.a(this.f57007c).g().b(this.f57005a);     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            Log.d("TrackManager", "trackEvent error", e);
        }
    }

    static {
        f57002b = new ConcurrentHashMap();
    }

    private m(String r3, Context r4, x r5) {
        k r6 = new k(r3, this);
        this.f57003a = r6;
        r6.a(r4);
        r6.a(r5);
    }

    static /* synthetic */ k a(m r3) {
        return r3.f57003a;
    }

    public static m b(String r3, Context r4, x r5) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return null;
    L6:
        ConcurrentHashMap<String, m> r6 = f57002b;
        m r7 = r6.get(r3);
        if (y.b(r7) == false) goto L10;
        m r8 = new m(r3, r4, r5);
        r6.put(r3, r8);
        return r8;
    L10:
        return r7;
    }

    public JSONObject c() {
        return this.f57003a.o();
    }

    public String d() {
        return this.f57003a.s();
    }

    public long[] e() {
        return this.f57003a.g().a();
    }

    public String f() {
        return this.f57003a.v();
    }

    public boolean g() {
        return !this.f57003a.w();
    }

    public String h() {
        if (g() == false) goto L10;
        if (com.mbridge.msdk.tracker.a.f56954a == false) goto L8;
        Log.e("TrackManager", "MBridgeTrackManager is already running");
    L8:
        return d();
    L10:
        return this.f57003a.x();
    }

    public void a(String r4, Context r5, x r6) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        ConcurrentHashMap<String, m> r3 = f57002b;
        m r7 = r3.get(r4);
        if (y.b(r7) == false) goto L9;
        r3.put(r4, new m(r4, r5, r6));
        return;
    L9:
        r7.f57003a.a(r6);
    }

    public void c(e r3) {
        d(r3);
    }

    public void d(e r7) {
        if (this.f57003a.w() == true) goto L5;
        if (r7 != null) goto L11;
        return;
    L11:
        if (b(r7) == false) goto L36;
        JSONObject r3 = r7.i();
        if (r3 != null) goto L16;
    L21:
        b r4 = new b(this, r7, r3);
        this.f57003a.h().a(r4);     // Catch: Exception -> L24
        return;
    L24:
        e = move-exception;
        if (com.mbridge.msdk.tracker.a.f56954a == false) goto L34;
        Log.e("TrackManager", "trackEvent error", e);
        return;
    L34:
        return;
    L16:
        if (r3.has("ts") == true) goto L21;
        r3.put("ts", System.currentTimeMillis());     // Catch: Exception -> L19
    L19:
        e = move-exception;
        Log.e("TrackManager", "trackEvent error", e);
        goto L21
    L36:
        return;
    L5:
        if (com.mbridge.msdk.tracker.a.f56954a == false) goto L33;
        Log.d("TrackManager", "SDK is shutdown, track event will not be processed");
        return;
    }

    public static m[] b() {
        ConcurrentHashMap<String, m> r3 = f57002b;
        m[] r4 = new m[r3.size()];
        Iterator<Map.Entry<String, m>> r5 = r3.entrySet().iterator();     // Catch: Exception -> L8
        int r6 = 0;
    L5:
        if (r5.hasNext() == false) goto L12;
        r4[r6] = r5.next().getValue();     // Catch: Exception -> L8
        r6 = r6 + 1;
    L12:
        return r4;
    L8:
        e = move-exception;
        if (com.mbridge.msdk.tracker.a.f56954a == false) goto L12;
        Log.e("TrackManager", "getAllTrackManager error", e);
        goto L12
    }

    public void a() {
        a r3 = new a(this);
        this.f57003a.h().a(r3);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        if (com.mbridge.msdk.tracker.a.f56954a == false) goto L12;
        Log.e("TrackManager", "flush error", e);
        return;
    }

    private boolean b(e r3) {
        if (y.b(r3) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r3.g()) == false) goto L8;
        return false;
    L8:
        return this.f57003a.a(r3);
    }

    public void a(JSONObject r3) {
        this.f57003a.a(r3);
    }

    public boolean a(String r3) {
        return a(new e(r3));
    }

    public boolean a(e r3) {
        return b(r3);
    L4:
        return false;
    }
}
