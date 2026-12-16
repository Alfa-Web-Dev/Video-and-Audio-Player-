package ads_mobile_sdk;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class y14 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final is0 f18666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cx1 f18667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zy f18668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f18669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f18670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f18671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Throwable f18672g;

    public y14(is0 r3, zy r4, cx1 r5) {
        this.f18669d = new AtomicBoolean(false);
        this.f18670e = -1;
        this.f18671f = -1;
        this.f18672g = null;
        this.f18666a = r3;
        this.f18667b = r5;
        this.f18668c = r4;
    }

    public final void a() {
        if (this.f18669d.getAndSet(true) == true) goto L12;
        this.f18668c.getClass();
        this.f18671f = SystemClock.uptimeMillis();
        cx1 r3 = this.f18667b;
        int r4 = this.f18666a.f7354a;
        if (this.f18669d.get() == false) goto L8;
        long r5 = this.f18671f - this.f18670e;
    L7:
        long r6 = r5;
        ex1 r7 = (ex1) r3;
        r7.a(r4, r6, this.f18672g, null);
        return;
    L8:
        r5 = -1;
        goto L7
    L12:
        throw new IllegalStateException("Finished trace.");
    }

    public final void b() {
        if (this.f18669d.get() == true) goto L7;
        this.f18668c.getClass();
        this.f18670e = SystemClock.uptimeMillis();
        return;
    L7:
        throw new IllegalStateException("Finished trace.");
    }

    public final void a(Throwable r3) {
        if (this.f18669d.get() == true) goto L7;
        this.f18672g = r3;
        return;
    L7:
        throw new IllegalStateException("Finished trace.");
    }
}
