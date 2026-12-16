package com.mbridge.msdk.tracker;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile u f57186g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f57187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x f57188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f57189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f57190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, String> f57191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Handler f57192f;

    class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f57193a;

        a(u r3, Looper r4) {
            this.f57193a = r3;
            super(r4);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            super.handleMessage(r3);
            if (r3.what == 1) goto L10;
            return;
        L10:
            this.f57193a.b();     // Catch: Exception -> L7
            this.f57193a.f57192f.removeMessages(1);     // Catch: Exception -> L7
            u.a(this.f57193a);     // Catch: Exception -> L7
            return;
        L7:
            e = move-exception;
            e.printStackTrace();
        }
    }

    private u() {
        this.f57189c = false;
        this.f57190d = 30000;
        this.f57191e = new HashMap();
        this.f57192f = new a(this, Looper.getMainLooper());
    }

    static /* synthetic */ void a(u r3) {
        r3.d();
    }

    private void d() {
        this.f57192f.sendEmptyMessageDelayed(1, this.f57190d);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public void b() {
        m[] r3 = m.b();
        if (r3.length == 0) goto L40;
        int r4 = r3.length;     // Catch: Exception -> L18
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L41;
        m r6 = r3[r5];     // Catch: Exception -> L18
        String r7 = r6.f();     // Catch: Exception -> L18
        if ("monitor".equals(r7) == true) goto L26;
        String r8 = r6.d();     // Catch: Exception -> L18
        long[] r9 = r6.e();     // Catch: Exception -> L18
        long r10 = r9[1];     // Catch: Exception -> L18
        if (r10 == 0) goto L26;
        long r11 = r9[0];     // Catch: Exception -> L18
        if (this.f57191e.containsKey(r7) == true) goto L16;
    L20:
        this.f57191e.put(r7, r11 + "");     // Catch: Exception -> L18
        if (this.f57187a == null) goto L26;
        e r12 = new e("event_lib_monitor");     // Catch: Exception -> L24
        r12.a(1);     // Catch: Exception -> L24
        JSONObject r13 = new JSONObject();     // Catch: Exception -> L24
        r13.put("key", "m_report_rate");     // Catch: Exception -> L24
        r13.put("task_name", r7);     // Catch: Exception -> L24
        r13.put("task_count", r10);     // Catch: Exception -> L24
        r13.put("task_session_id", r8);     // Catch: Exception -> L24
        r13.put("task_ts", r11);     // Catch: Exception -> L24
        r12.a(r13);     // Catch: Exception -> L24
        this.f57187a.d(r12);     // Catch: Exception -> L24
    L24:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L18
        goto L26
    L16:
        if ((r11 + "").equals(this.f57191e.get(r7)) == false) goto L20;
    L26:
        r5 = r5 + 1;
        goto L6
    L41:
        return;
    L18:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public synchronized void c() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.f57189c == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.f57189c = true;     // Catch: Throwable -> L11
        d();     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    public void a(Context r3, x r4, int r5, JSONObject r6) {
        this.f57188b = r4;
        this.f57190d = r5;
        m r7 = m.b("monitor", r3, r4);
        this.f57187a = r7;
        if (r7 == null) goto L5;
        r7.a(r6);
        this.f57187a.h();
    L5:
        c();
    }

    public static u a() {
        if (f57186g != null) goto L16;
        monitor-enter(u.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f57186g != null) goto L11;
        f57186g = new u();     // Catch: Throwable -> L9
    L11:
        monitor-exit(u.class);     // Catch: Throwable -> L9
    L16:
        return f57186g;
    }
}
