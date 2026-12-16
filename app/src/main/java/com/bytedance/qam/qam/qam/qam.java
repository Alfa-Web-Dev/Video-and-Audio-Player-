package com.bytedance.qam.qam.qam;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.SparseIntArray;
import com.bytedance.qam.lej;
import com.bytedance.qam.qam.nf;
import com.bytedance.qam.qam.no;
import com.bytedance.qam.qam.qgq;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qam implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final nf f25999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f26000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final lej.InterfaceC0051lej f26001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseIntArray f26002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f26003f;

    public qam(nf r3, String r4, lej.InterfaceC0051lej r5) {
        this.f26002e = new SparseIntArray();
        this.f25998a = r3.b().sh();
        this.f25999b = r3;
        this.f26000c = r4;
        this.f26001d = r5;
    }

    private SharedPreferences a() {
        return no.a().getSharedPreferences("event_monitor_" + this.f25998a + "_" + this.f26000c + "_" + com.bytedance.qam.qam.nf.nf.c(), 0);
    }

    private void b() {
        Objects.toString(this.f26002e);
        JSONObject r3 = new JSONObject();
        SparseIntArray r4 = this.f26002e;
        monitor-enter(r4);
        int r5 = 0;
    L19:
    L9:
        th = move-exception;
        throw th;
    L6:
        if (r5 >= this.f26002e.size()) goto L11;
        int r6 = this.f26002e.keyAt(r5);     // Catch: Throwable -> L9 Exception -> L18
        int r7 = this.f26002e.valueAt(r5);     // Catch: Throwable -> L9 Exception -> L18
        r3.putOpt(String.valueOf(r6), Integer.valueOf(r7));     // Catch: Throwable -> L9 Exception -> L18
        r5 = r5 + 1;
    L11:
        monitor-exit(r4);     // Catch: Throwable -> L9
        if (r3.length() <= 0) goto L23;
        SharedPreferences.Editor r8 = a().edit();
        r8.putString("event_counts", r3.toString());
        r8.apply();
        return;
    }

    private void g(qgq r6) {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L11
        r3.putOpt("instance_id", this.f25998a);     // Catch: Throwable -> L11
        r3.putOpt("event_type", this.f26000c);     // Catch: Throwable -> L11
        r3.putOpt("db_data_count", Integer.valueOf(r6.f(this.f25999b.i())));     // Catch: Throwable -> L11
        SharedPreferences r7 = a();     // Catch: Throwable -> L11
        Map<String, ?> r4 = r7.getAll();     // Catch: Throwable -> L11
        Iterator<String> r5 = r4.keySet().iterator();     // Catch: Throwable -> L11
    L5:
        if (r5.hasNext() == false) goto L9;
        String r8 = r5.next();     // Catch: Throwable -> L11
        if ("last_upload_time".equals(r8) == true) goto L5;
        r3.put(r8, r4.get(r8));     // Catch: Throwable -> L11
        goto L5
    L9:
        this.f26001d.qam(r3.toString());     // Catch: Throwable -> L11
        r7.edit().clear().putLong("last_upload_time", System.currentTimeMillis()).apply();     // Catch: Throwable -> L11
        return;
    }

    public void c() {
        Handler r3 = this.f26003f;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.hasMessages(10000) == true) goto L9;
        this.f26003f.sendEmptyMessageDelayed(10000, 60000);
        return;
    }

    public void d(int r3) {
        e(r3, 1);
    }

    public void e(int r4, int r5) {
        SparseIntArray r3 = this.f26002e;
        monitor-enter(r3);
        int r6 = this.f26002e.get(r4);     // Catch: Throwable -> L7
        this.f26002e.put(r4, r6 + r5);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void f(Looper r9, qgq r10) {
        long r3 = a().getLong("last_upload_time", 0);
        long r4 = this.f26001d.qam();
        if (r3 > 0) goto L5;
    L7:
        SharedPreferences r11 = a();
        String r5 = r11.getString("event_counts", null);
        if (r5 != null) goto L26;
    L20:
        if (r3 != 0) goto L22;
        r11.edit().putLong("last_upload_time", System.currentTimeMillis()).apply();
    L22:
        Objects.toString(this.f26002e);
    L23:
        this.f26003f = new Handler(r9, this);
        return;
    L26:
        JSONObject r6 = new JSONObject(r5);     // Catch: Exception -> L25
        Iterator<String> r7 = r6.keys();     // Catch: Exception -> L25
        SparseIntArray r8 = this.f26002e;     // Catch: Exception -> L25
        monitor-enter(r8);     // Catch: Exception -> L25
    L27:
    L14:
        th = move-exception;
        throw th;     // Catch: Exception -> L25
    L12:
        if (r7.hasNext() == false) goto L16;
        String r12 = r7.next();     // Catch: Throwable -> L14
        this.f26002e.put(Integer.parseInt(r12), r6.getInt(r12));     // Catch: Throwable -> L14
        goto L27
    L16:
        monitor-exit(r8);     // Catch: Throwable -> L14
        goto L20
    L5:
        if ((System.currentTimeMillis() - r3) <= r4) goto L7;
        g(r10);
        goto L23
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r3) {
        if (r3.what != 10000) goto L7;
        b();
        return true;
    L7:
        return true;
    }
}
