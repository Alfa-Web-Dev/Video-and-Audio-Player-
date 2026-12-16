package org.chromium.net.internal.com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
public abstract class zzu {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile int f98549e = 100;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f98550f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f98551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f98552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f98553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Object f98554d;

    static {
    }

    /* synthetic */ zzu(zzq r3) {
        this.f98553c = f98549e;
    }

    static zzu g(byte[] r6, int r7, int r8, boolean r9) {
        zzs r3 = new zzs(r6, 0, r8, r9, null);
        r3.n(r8);     // Catch: zzbe -> L5
        return r3;
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public abstract String A();

    public abstract String B();

    public abstract zzp a();

    public abstract void b(int r3);

    public abstract void c(int r3);

    public abstract boolean d();

    public abstract boolean e();

    public abstract boolean f(int r3);

    public final void h() {
        if ((this.f98551a + this.f98552b) >= this.f98553c) goto L6;
        return;
    L6:
        throw new zzbe("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void i() {
        if (this.f98552b != 0) goto L6;
        b(0);
        return;
    }

    public final void j() {
    L2:
        int r3 = t();
        if (r3 == 0) goto L7;
        h();
        this.f98552b++;
        boolean r4 = f(r3);
        this.f98552b--;
        if (r4 == true) goto L2;
        return;
    }

    public abstract double k();

    public abstract float l();

    public abstract int m();

    public abstract int n(int r3);

    public abstract int o();

    public abstract int p();

    public abstract int q();

    public abstract int r();

    public abstract int s();

    public abstract int t();

    public abstract int u();

    public abstract long v();

    public abstract long w();

    public abstract long x();

    public abstract long y();

    public abstract long z();
}
