package org.chromium.net.internal.com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
final class zzau extends zze implements RandomAccess, zzax {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f98390d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f98391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f98392c;

    static {
        int[] r3 = new int[0];
        f98390d = r3;
        new zzau(r3, 0, false);
    }

    private zzau(int[] r3, int r4, boolean r5) {
        super(r5);
        this.f98391b = r3;
        this.f98392c = r4;
    }

    private final String g(int r3) {
        return "Index:" + r3 + ", Size:" + this.f98392c;
    }

    private final void zzh(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f98392c) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(g(r3));
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r5, Object r6) {
        int r7 = ((Integer) r6).intValue();
        zza();
        if (r5 < 0) goto L13;
        int r3 = this.f98392c;
        if (r5 > r3) goto L13;
        int r4 = r5 + 1;
        int[] r8 = this.f98391b;
        int r9 = r8.length;
        if (r3 >= r9) goto L9;
        System.arraycopy(r8, r5, r8, r4, r3 - r5);
    L10:
        this.f98391b[r5] = r7;
        this.f98392c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        int[] r10 = new int[Math.max(((r9 * 3) / 2) + 1, 10)];
        System.arraycopy(this.f98391b, 0, r10, 0, r5);
        System.arraycopy(this.f98391b, r5, r10, r4, this.f98392c - r5);
        this.f98391b = r10;
    L13:
        throw new IndexOutOfBoundsException(g(r5));
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        byte[] r3 = zzay.f98393a;
        r6.getClass();
        if ((r6 instanceof zzau) == false) goto L5;
        zzau r7 = (zzau) r6;
        int r4 = r7.f98392c;
        if (r4 != 0) goto L9;
        return false;
    L9:
        int r5 = this.f98392c;
        if ((Integer.MAX_VALUE - r5) < r4) goto L17;
        int r8 = r5 + r4;
        int[] r9 = this.f98391b;
        if (r8 <= r9.length) goto L14;
        this.f98391b = Arrays.copyOf(r9, r8);
    L14:
        System.arraycopy(r7.f98391b, 0, this.f98391b, this.f98392c, r7.f98392c);
        this.f98392c = r8;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public final int e(int r3) {
        zzh(r3);
        return this.f98391b[r3];
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzau) == false) goto L8;
        zzau r7 = (zzau) r6;
        if (this.f98392c == r7.f98392c) goto L12;
        return false;
    L12:
        int[] r8 = r7.f98391b;
        int r3 = 0;
    L14:
        if (r3 >= this.f98392c) goto L19;
        if (this.f98391b[r3] != r8[r3]) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r6);
    }

    public final void f(int r5) {
        zza();
        int r3 = this.f98392c;
        int r4 = this.f98391b.length;
        if (r3 != r4) goto L5;
        int[] r6 = new int[Math.max(((r4 * 3) / 2) + 1, 10)];
        System.arraycopy(this.f98391b, 0, r6, 0, this.f98392c);
        this.f98391b = r6;
    L5:
        int[] r7 = this.f98391b;
        int r8 = this.f98392c;
        this.f98392c = r8 + 1;
        r7[r8] = r5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int r3) {
        zzh(r3);
        return Integer.valueOf(this.f98391b[r3]);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = 0;
        int r4 = 1;
    L4:
        if (r3 >= this.f98392c) goto L6;
        r4 = (r4 * 31) + this.f98391b[r3];
        r3 = r3 + 1;
        goto L4
    L6:
        return r4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r5) {
        if ((r5 instanceof Integer) == true) goto L5;
        return -1;
    L5:
        int r6 = ((Integer) r5).intValue();
        int r3 = this.f98392c;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        if (this.f98391b[r4] == r6) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r5) {
        zza();
        zzh(r5);
        int[] r3 = this.f98391b;
        int r4 = r3[r5];
        int r6 = this.f98392c;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.f98392c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(r4);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r3, int r4) {
        zza();
        if (r4 < r3) goto L7;
        int[] r5 = this.f98391b;
        System.arraycopy(r5, r4, r5, r3, this.f98392c - r4);
        this.f98392c -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        int r5 = ((Integer) r4).intValue();
        zza();
        zzh(r3);
        int[] r6 = this.f98391b;
        int r7 = r6[r3];
        r6[r3] = r5;
        return Integer.valueOf(r7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f98392c;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzax
    public final /* bridge */ /* synthetic */ zzax zzd(int r4) {
        if (r4 < this.f98392c) goto L10;
        if (r4 != 0) goto L6;
        int[] r5 = f98390d;
    L8:
        return new zzau(r5, this.f98392c, true);
    L6:
        r5 = Arrays.copyOf(this.f98391b, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r3) {
        f(((Integer) r3).intValue());
        return true;
    }
}
