package org.chromium.net.internal.com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
public abstract class zzaa extends zzh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f98339a;

    /* synthetic */ zzaa(zzw r3) {
    }

    public static int w(zzbs r3) {
        int r4 = r3.zzx();
        return ((352 - (Integer.numberOfLeadingZeros(r4) * 9)) >>> 6) + r4;
    }

    public abstract int a();

    public abstract void b(byte r3);

    public abstract void c(int r3, boolean r4);

    abstract void d(byte[] r3, int r4, int r5);

    public abstract void e(int r3, zzp r4);

    public abstract void f(zzp r3);

    public abstract void g(int r3, int r4);

    public abstract void h(int r3);

    public abstract void i(int r3, long r4);

    public abstract void j(long r3);

    public abstract void k(int r3, int r4);

    public abstract void l(int r3);

    public abstract void m(zzbs r3);

    public abstract void n(int r3, zzbs r4);

    public abstract void o(int r3, zzp r4);

    public abstract void p(int r3, String r4);

    public abstract void q(String r3);

    public abstract void r(int r3, int r4);

    public abstract void s(int r3, int r4);

    public abstract void t(int r3);

    public abstract void u(int r3, long r4);

    public abstract void v(long r3);

    public final void x() {
        if (a() > 0) goto L10;
        if (a() < 0) goto L8;
        return;
    L8:
        throw new IllegalStateException("Wrote more data than expected.");
    L10:
        throw new IllegalStateException("Did not write as much data as expected.");
    }
}
