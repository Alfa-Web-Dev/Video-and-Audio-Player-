package org.chromium.net.internal.com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
final class zzcb extends zze implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object[] f98451d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final zzcb f98452e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f98453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f98454c;

    static {
        Object[] r3 = new Object[0];
        f98451d = r3;
        f98452e = new zzcb(r3, 0, false);
    }

    private zzcb(Object[] r3, int r4, boolean r5) {
        super(r5);
        this.f98453b = r3;
        this.f98454c = r4;
    }

    public static zzcb e() {
        return f98452e;
    }

    private final String f(int r3) {
        return "Index:" + r3 + ", Size:" + this.f98454c;
    }

    private final void g(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f98454c) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(f(r3));
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.List
    public final void add(int r5, Object r6) {
        zza();
        if (r5 < 0) goto L13;
        int r3 = this.f98454c;
        if (r5 > r3) goto L13;
        int r4 = r5 + 1;
        Object[] r7 = this.f98453b;
        int r8 = r7.length;
        if (r3 >= r8) goto L9;
        System.arraycopy(r7, r5, r7, r4, r3 - r5);
    L10:
        this.f98453b[r5] = r6;
        this.f98454c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        Object[] r9 = new Object[Math.max(((r8 * 3) / 2) + 1, 10)];
        System.arraycopy(this.f98453b, 0, r9, 0, r5);
        System.arraycopy(this.f98453b, r5, r9, r4, this.f98454c - r5);
        this.f98453b = r9;
    L13:
        throw new IndexOutOfBoundsException(f(r5));
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L9;
        return false;
    L9:
        if ((r7 instanceof RandomAccess) == false) goto L11;
        List r3 = (List) r7;
        int r4 = this.f98454c;
        if (r4 == r3.size()) goto L16;
        return false;
    L16:
        if ((r7 instanceof zzcb) == false) goto L24;
        zzcb r8 = (zzcb) r7;
        int r5 = 0;
    L18:
        if (r5 >= r4) goto L23;
        if (this.f98453b[r5].equals(r8.f98453b[r5]) == false) goto L21;
        r5 = r5 + 1;
        goto L18
    L21:
        return false;
    L23:
        return true;
    L24:
        int r9 = 0;
    L25:
        if (r9 >= r4) goto L30;
        if (this.f98453b[r9].equals(r3.get(r9)) == false) goto L28;
        r9 = r9 + 1;
        goto L25
    L28:
        return false;
    L30:
        return true;
    L11:
        return super.equals(r7);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r3) {
        g(r3);
        return this.f98453b[r3];
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = this.f98454c;
        int r4 = 0;
        int r5 = 1;
    L3:
        if (r4 >= r3) goto L5;
        r5 = (r5 * 31) + this.f98453b[r4].hashCode();
        r4 = r4 + 1;
        goto L3
    L5:
        return r5;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.List
    public final Object remove(int r5) {
        zza();
        g(r5);
        Object[] r3 = this.f98453b;
        Object r4 = r3[r5];
        int r6 = this.f98454c;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.f98454c--;
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.List
    public final Object set(int r3, Object r4) {
        zza();
        g(r3);
        Object[] r5 = this.f98453b;
        Object r6 = r5[r3];
        r5[r3] = r4;
        ((AbstractList) this).modCount++;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f98454c;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzax
    public final /* bridge */ /* synthetic */ zzax zzd(int r4) {
        if (r4 < this.f98454c) goto L10;
        if (r4 != 0) goto L6;
        Object[] r5 = f98451d;
    L8:
        return new zzcb(r5, this.f98454c, true);
    L6:
        r5 = Arrays.copyOf(this.f98453b, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object r5) {
        zza();
        int r3 = this.f98454c;
        int r4 = this.f98453b.length;
        if (r3 != r4) goto L5;
        this.f98453b = Arrays.copyOf(this.f98453b, Math.max(((r4 * 3) / 2) + 1, 10));
    L5:
        Object[] r6 = this.f98453b;
        int r7 = this.f98454c;
        this.f98454c = r7 + 1;
        r6[r7] = r5;
        ((AbstractList) this).modCount++;
        return true;
    }
}
