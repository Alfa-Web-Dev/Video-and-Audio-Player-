package org.chromium.net.internal.com.google.protobuf;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public abstract class zzp implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final zzp f98531b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f98532a;

    static {
        f98531b = new zzo(zzay.f98393a);
        int r3 = zzf.f98520b;
    }

    zzp() {
        this.f98532a = 0;
    }

    static int s(int r3, int r4, int r5) {
        int r6 = r4 - r3;
        if ((((r3 | r4) | r6) | (r5 - r4)) >= 0) goto L12;
        if (r3 < 0) goto L11;
        if (r4 >= r3) goto L9;
        throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + r3 + ", " + r4);
    L9:
        throw new IndexOutOfBoundsException("End index: " + r4 + " >= " + r5);
    L11:
        throw new IndexOutOfBoundsException("Beginning index: " + r3 + " < 0");
    L12:
        return r6;
    }

    static zzp u(byte[] r3, int r4, int r5, boolean r6) {
        if (r5 == 0) goto L4;
        s(r4, r4 + r5, r3.length);
        byte[] r7 = new byte[r5];
        System.arraycopy(r3, r4, r7, 0, r5);
        return new zzo(r7);
    L4:
        return f98531b;
    }

    static zzp v(byte[] r3, boolean r4) {
        if (r3.length != 0) goto L7;
        return f98531b;
    L7:
        return new zzo(r3);
    }

    static /* synthetic */ boolean w(byte[] r3, int r4, byte[] r5, int r6, int r7) {
        int r8 = r4 + r7;
        s(r4, r8, r3.length);
        s(r6, r7 + r6, r5.length);
    L3:
        if (r4 >= r8) goto L9;
        if (r3[r4] != r5[r6]) goto L6;
        r4 = r4 + 1;
        r6 = r6 + 1;
        goto L3
    L6:
        return false;
    L9:
        return true;
    }

    abstract byte d(int r3);

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzp) == true) goto L8;
        return false;
    L8:
        zzp r6 = (zzp) r5;
        int r3 = g();
        if (r3 == r6.g()) goto L11;
        return false;
    L11:
        if (r3 == 0) goto L19;
        int r4 = this.f98532a;
        int r7 = r6.f98532a;
        if (r4 == 0) goto L18;
        if (r7 == 0) goto L18;
        if (r4 == r7) goto L18;
        return false;
    L18:
        return p(r6);
    L19:
        return true;
    }

    protected abstract int f(int r3, int r4, int r5);

    public abstract int g();

    public abstract zzp h(int r3, int r4);

    public final int hashCode() {
        int r3 = this.f98532a;
        if (r3 != 0) goto L8;
        int r4 = g();
        r3 = f(r4, 0, r4);
        if (r3 != 0) goto L7;
        r3 = 1;
    L7:
        this.f98532a = r3;
    L8:
        return r3;
    }

    public abstract zzu i();

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzi(this);
    }

    protected abstract void k(byte[] r3, int r4, int r5, int r6);

    abstract void o(zzh r3);

    protected abstract boolean p(zzp r3);

    public final String toString() {
        Locale r3 = Locale.ROOT;
        String r4 = Integer.toHexString(System.identityHashCode(this));
        Integer r5 = Integer.valueOf(g());
        if (g() > 50) goto L5;
        String r6 = zzcl.a(x());
    L7:
        return String.format(r3, "<ByteString@%s size=%d contents=\"%s\">", new Object[]{r4, r5, r6});
    L5:
        r6 = zzcl.a(h(0, 47).x()).concat("...");
        goto L7
    }

    public final byte[] x() {
        int r3 = g();
        if (r3 == 0) goto L5;
        byte[] r4 = new byte[r3];
        k(r4, 0, 0, r3);
        return r4;
    L5:
        return zzay.f98393a;
    }
}
