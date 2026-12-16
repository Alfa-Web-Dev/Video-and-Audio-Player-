package com.mbridge.msdk.util.timer;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.util.timer.a f57223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f57224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f57225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f57226d;

    private static class a extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.util.timer.a f57227a;

        public a(long r3, long r4) {
            super(r3, r4);
        }

        void a(com.mbridge.msdk.util.timer.a r3) {
            this.f57227a = r3;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            com.mbridge.msdk.util.timer.a r3 = this.f57227a;
            if (r3 == null) goto L6;
            r3.onFinish();
            return;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r3) {
            com.mbridge.msdk.util.timer.a r4 = this.f57227a;
            if (r4 == null) goto L6;
            r4.onTick(r3);
            return;
        }
    }

    public b() {
        this.f57226d = 0;
    }

    public void a() {
        a r3 = this.f57225c;
        if (r3 == null) goto L6;
        r3.cancel();
        this.f57225c = null;
        return;
    }

    public b b(long r3) {
        this.f57226d = r3;
        return this;
    }

    public void c() {
        if (this.f57225c != null) goto L5;
        b();
    L5:
        this.f57225c.start();
    }

    public void b() {
        a r3 = this.f57225c;
        if (r3 == null) goto L6;
        r3.cancel();
        this.f57225c = null;
    L6:
        if (this.f57224b > 0) goto L8;
        this.f57224b = this.f57226d + 1000;
    L8:
        a r4 = new a(this.f57226d, this.f57224b);
        this.f57225c = r4;
        r4.a(this.f57223a);
    }

    public b a(long r3) {
        if (r3 >= 0) goto L5;
        r3 = 1000;
    L5:
        this.f57224b = r3;
        return this;
    }

    public b a(com.mbridge.msdk.util.timer.a r3) {
        this.f57223a = r3;
        return this;
    }
}
