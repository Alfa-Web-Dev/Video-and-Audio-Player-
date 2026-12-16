package com.mbridge.msdk.video.dynview.util.time;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f57573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f57574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.video.dynview.util.time.a f57575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f57576d;

    private static class a extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.video.dynview.util.time.a f57577a;

        public a(long r3, long r4) {
            super(r3, r4);
        }

        void a(com.mbridge.msdk.video.dynview.util.time.a r3) {
            this.f57577a = r3;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            com.mbridge.msdk.video.dynview.util.time.a r3 = this.f57577a;
            if (r3 == null) goto L6;
            r3.onFinish();
            return;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r3) {
            com.mbridge.msdk.video.dynview.util.time.a r4 = this.f57577a;
            if (r4 == null) goto L6;
            r4.onTick(r3);
            return;
        }
    }

    public b() {
        this.f57573a = 0;
    }

    public b a(long r3) {
        if (r3 >= 0) goto L5;
        r3 = 1000;
    L5:
        this.f57574b = r3;
        return this;
    }

    public b b(long r3) {
        this.f57573a = r3;
        return this;
    }

    public void c() {
        if (this.f57576d != null) goto L5;
        b();
    L5:
        this.f57576d.start();
    }

    public b a(com.mbridge.msdk.video.dynview.util.time.a r3) {
        this.f57575c = r3;
        return this;
    }

    public void b() {
        a r3 = this.f57576d;
        if (r3 == null) goto L6;
        r3.cancel();
        this.f57576d = null;
    L6:
        if (this.f57574b > 0) goto L8;
        this.f57574b = this.f57573a + 1000;
    L8:
        a r4 = new a(this.f57573a, this.f57574b);
        this.f57576d = r4;
        r4.a(this.f57575c);
    }

    public void a(long r3, com.mbridge.msdk.video.dynview.util.time.a r4) {
        this.f57573a = r3;
        this.f57575c = r4;
        b();
        a r5 = this.f57576d;
        if (r5 == null) goto L6;
        r5.start();
        return;
    }

    public void a() {
        a r3 = this.f57576d;
        if (r3 == null) goto L6;
        r3.cancel();
        this.f57576d = null;
        return;
    }
}
