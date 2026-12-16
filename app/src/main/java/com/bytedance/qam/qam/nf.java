package com.bytedance.qam.qam;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class nf implements Handler.Callback, com.bytedance.qam.sh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bytedance.qam.lej.jdl f25982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap f25983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile xi f25984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Handler f25985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Handler f25986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f25987g;

    private static abstract class qam implements Comparable<qam>, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25992a;

        public qam(int r3) {
            this.f25992a = r3;
        }

        public int a(qam r3) {
            return r3.f25992a - this.f25992a;
        }

        @Override // java.lang.Comparable
        public /* synthetic */ int compareTo(qam r3) {
            return a(r3);
        }

        protected abstract void d();

        @Override // java.lang.Runnable
        public final void run() {
            d();
        }
    }

    public nf(Context r3, com.bytedance.qam.lej.jdl r4) {
        this.f25983c = new ConcurrentHashMap();
        this.f25987g = false;
        this.f25981a = r3;
        this.f25982b = r4;
        r4.nf(true);
        r4.toString();
        Iterator<Map.Entry<Class<? extends com.bytedance.qam.qam>, com.bytedance.qam.nf<? extends com.bytedance.qam.qam>>> r5 = r4.wc().entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry<Class<? extends com.bytedance.qam.qam>, com.bytedance.qam.nf<? extends com.bytedance.qam.qam>> r6 = r5.next();
        Class<? extends com.bytedance.qam.qam> r7 = r6.getKey();
        qgq r8 = new qgq(this, r6.getValue());
        this.f25983c.put(r7, r8);
        Objects.toString(r7);
        goto L4
    L6:
        final String r9 = "AppLogS";
        new AnonymousClass1(this, r9).start();
        final String r10 = "AppLogU";
        new AnonymousClass2(this, r10).start();
    }

    private void c(qgq r5) {
        if (r5.e() != 0) goto L6;
        Objects.toString(r5.q());
        return;
    L6:
        boolean r3 = r5.A(this.f25982b, i());
        Objects.toString(r5.q());
        if (this.f25985e == null) goto L25;
        if (r3 == false) goto L23;
        boolean r4 = false;
        boolean r6 = true;
        if (this.f25985e.hasMessages(1002, r5) == false) goto L12;
    L14:
        boolean r7 = false;
    L15:
        if (r7 == false) goto L17;
    L19:
        r6 = r7;
    L20:
        if (r6 == false) goto L26;
        m(r5, r4);
        return;
    L26:
        return;
    L17:
        if (r5.n() == false) goto L19;
        Objects.toString(r5.q());
        r4 = true;
        goto L20
    L12:
        if (r5.J() == true) goto L14;
        r7 = true;
        goto L15
    L23:
        r5.k(i());
        return;
    }

    static /* synthetic */ Handler d(nf r3, Handler r4) {
        r3.f25985e = r4;
        return r4;
    }

    private void g(final com.bytedance.qam.qam r4) {
        com.bytedance.qam.lej.sh r3 = this.f25982b.nf();
        if (r3 == null) goto L5;
        ExecutorService r5 = r3.qam();
    L6:
        if (r5 != null) goto L8;
        r5 = com.bytedance.qam.qam.nf.qam.a();
    L8:
        Objects.toString(r4);
        final int r6 = r4.no();
        r5.execute(new AnonymousClass3(this, r6, r4));
        return;
    L5:
        r5 = null;
        goto L6
    }

    static /* synthetic */ Handler h(nf r3, Handler r4) {
        r3.f25986f = r4;
        return r4;
    }

    static /* synthetic */ void j(nf r3) {
        r3.p();
    }

    static /* synthetic */ void k(nf r3, com.bytedance.qam.qam r4, boolean r5) {
        r3.o(r4, r5);
    }

    private void m(qgq r5, boolean r6) {
        if (r6 == false) goto L4;
        long r3 = 0;
    L5:
        this.f25985e.removeMessages(1002, r5);
        this.f25985e.sendMessageDelayed(this.f25985e.obtainMessage(1002, r5), r3);
        Objects.toString(r5.q());
        return;
    L4:
        r3 = r5.b();
        goto L5
    }

    private void o(com.bytedance.qam.qam r5, boolean r6) {
        Objects.toString(r5);
        qgq r3 = (qgq) this.f25983c.get(r5.getClass());
        if (r3 != null) goto L5;
        return;
    L5:
        int r4 = r3.p(r5);
        if ((r4 & 4) != 4) goto L11;
        if (this.f25982b.qam() == false) goto L11;
        r5.toString();
        r3.v(i(), r5);
    L11:
        if ((r4 & 2) != 2) goto L19;
        if (this.f25986f == null) goto L15;
        this.f25986f.removeMessages(1001, r3);
    L15:
        if (r6 == false) goto L17;
        c(r3);
    L23:
        com.bytedance.qam.qam.qam.qam r7 = r3.E();
        if (r7 == null) goto L27;
        r7.c();
        return;
    L27:
        return;
    L17:
        this.f25986f.sendMessage(this.f25986f.obtainMessage(1001, r3));
        goto L23
    L19:
        if (this.f25986f == null) goto L23;
        if (this.f25986f.hasMessages(1001, r3) == true) goto L23;
        this.f25986f.sendMessageDelayed(this.f25986f.obtainMessage(1001, r3), r3.a());
        r3.a();
        goto L23
    }

    private void p() {
        if (this.f25985e != null) goto L5;
        return;
    L5:
        if (this.f25986f == null) goto L26;
        Iterator r3 = this.f25983c.values().iterator();
    L9:
        if (r3.hasNext() == false) goto L15;
        qgq r4 = (qgq) r3.next();
        r4.t(i());     // Catch: Exception -> L17
        m(r4, false);     // Catch: Exception -> L17
        com.bytedance.qam.qam.qam.qam r5 = r4.E();     // Catch: Exception -> L17
        if (r5 == null) goto L9;
        r5.f(this.f25985e.getLooper(), r4);     // Catch: Exception -> L17
        goto L9
    L15:
        this.f25987g = true;
        return;
    }

    @Override // com.bytedance.qam.sh
    public boolean a(com.bytedance.qam.qam r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (com.bytedance.qam.qam.qam.f25997a == true) goto L8;
        return false;
    L8:
        qgq r3 = (qgq) this.f25983c.get(r5.getClass());
        if (r3 != null) goto L12;
        return false;
    L12:
        if (this.f25987g == true) goto L16;
        r5.toString();
        g(r5);
        return true;
    L16:
        if (r5.nf() != 1) goto L18;
        o(r5, false);
    L19:
        com.bytedance.qam.qam.qam.qam r6 = r3.E();
        if (r6 == null) goto L22;
        r6.d(1);
    L22:
        return true;
    L18:
        g(r5);
        goto L19
    }

    public com.bytedance.qam.lej.jdl b() {
        return this.f25982b;
    }

    public ConcurrentHashMap e() {
        return this.f25983c;
    }

    public void f(qgq r4) {
        if (this.f25985e.hasMessages(1004, r4) == false) goto L5;
        return;
    L5:
        this.f25985e.sendMessageDelayed(this.f25985e.obtainMessage(1004, r4), this.f25982b.qgq());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r4) {
        if (com.bytedance.qam.qam.qam.f25997a == true) goto L15;
        return true;
    L15:
        switch(r4.what) {
            case 1001: goto L11;
            case 1002: goto L10;
            case 1003: goto L9;
            case 1004: goto L8;
            default: goto L14;
        };     // Catch: Exception -> L13
    L8:
        ((qgq) r4.obj).d(i());     // Catch: Exception -> L13
        goto L14
    L9:
        ((qgq) r4.obj).F(i());     // Catch: Exception -> L13
        goto L14
    L10:
        ((qgq) r4.obj).u(i(), this.f25982b.xi());     // Catch: Exception -> L13
        goto L14
    L11:
        c((qgq) r4.obj);     // Catch: Exception -> L13
    L14:
    L12:
        return true;
    }

    public xi i() {
        if (this.f25984d != null) goto L19;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.f25984d == null) goto L8;
    L14:
        monitor-exit(this);     // Catch: Throwable -> L10
        goto L19
    L8:
        if (this.f25982b.nih() == false) goto L12;
        xi r3 = new sh(this.f25981a, this, this.f25982b);     // Catch: Throwable -> L10
    L13:
        this.f25984d = r3;     // Catch: Throwable -> L10
        goto L14
    L12:
        r3 = new lej(this.f25981a, this, this.f25982b);     // Catch: Throwable -> L10
    L19:
        return this.f25984d;
    }

    public void l(qgq r4) {
        if (this.f25985e.hasMessages(1003, r4) == false) goto L5;
        return;
    L5:
        this.f25985e.sendMessageDelayed(this.f25985e.obtainMessage(1003, r4), this.f25982b.qgq());
    }

    public void n(qgq r3, boolean r4, boolean r5, boolean r6) {
        if (r5 == false) goto L6;
        if (r4 == true) goto L6;
        Objects.toString(r3.q());
        return;
    L6:
        if (r5 == false) goto L10;
        if (r6 == false) goto L10;
        Objects.toString(r3.q());
    L11:
        if (r5 == false) goto L14;
        if (r4 == false) goto L14;
        boolean r7 = true;
    L15:
        m(r3, r7);
        return;
    L14:
        r7 = false;
    L10:
        if (this.f25985e.hasMessages(1002, r3) == false) goto L11;
    }
}
