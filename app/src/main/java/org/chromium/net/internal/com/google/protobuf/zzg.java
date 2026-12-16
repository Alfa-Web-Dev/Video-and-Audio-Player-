package org.chromium.net.internal.com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
final class zzg extends zze implements RandomAccess, zzax {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean[] f98521d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f98522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f98523c;

    static {
        boolean[] r3 = new boolean[0];
        f98521d = r3;
        new zzg(r3, 0, false);
    }

    private zzg(boolean[] r3, int r4, boolean r5) {
        super(r5);
        this.f98522b = r3;
        this.f98523c = r4;
    }

    private final String g(int r3) {
        return "Index:" + r3 + ", Size:" + this.f98523c;
    }

    private final void zzh(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f98523c) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(g(r3));
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int r5, Object r6) {
        boolean r7 = ((Boolean) r6).booleanValue();
        zza();
        if (r5 < 0) goto L13;
        int r3 = this.f98523c;
        if (r5 > r3) goto L13;
        int r4 = r5 + 1;
        boolean[] r8 = this.f98522b;
        int r9 = r8.length;
        if (r3 >= r9) goto L9;
        System.arraycopy(r8, r5, r8, r4, r3 - r5);
    L10:
        this.f98522b[r5] = r7;
        this.f98523c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        boolean[] r10 = new boolean[Math.max(((r9 * 3) / 2) + 1, 10)];
        System.arraycopy(this.f98522b, 0, r10, 0, r5);
        System.arraycopy(this.f98522b, r5, r10, r4, this.f98523c - r5);
        this.f98522b = r10;
    L13:
        throw new IndexOutOfBoundsException(g(r5));
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r6) {
        zza();
        byte[] r3 = zzay.f98393a;
        r6.getClass();
        if ((r6 instanceof zzg) == false) goto L5;
        zzg r7 = (zzg) r6;
        int r4 = r7.f98523c;
        if (r4 != 0) goto L9;
        return false;
    L9:
        int r5 = this.f98523c;
        if ((Integer.MAX_VALUE - r5) < r4) goto L17;
        int r8 = r5 + r4;
        boolean[] r9 = this.f98522b;
        if (r8 <= r9.length) goto L14;
        this.f98522b = Arrays.copyOf(r9, r8);
    L14:
        System.arraycopy(r7.f98522b, 0, this.f98522b, this.f98523c, r7.f98523c);
        this.f98523c = r8;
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

    public final void e(boolean r5) {
        zza();
        int r3 = this.f98523c;
        int r4 = this.f98522b.length;
        if (r3 != r4) goto L5;
        boolean[] r6 = new boolean[Math.max(((r4 * 3) / 2) + 1, 10)];
        System.arraycopy(this.f98522b, 0, r6, 0, this.f98523c);
        this.f98522b = r6;
    L5:
        boolean[] r7 = this.f98522b;
        int r8 = this.f98523c;
        this.f98523c = r8 + 1;
        r7[r8] = r5;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzg) == false) goto L8;
        zzg r7 = (zzg) r6;
        if (this.f98523c == r7.f98523c) goto L12;
        return false;
    L12:
        boolean[] r8 = r7.f98522b;
        int r3 = 0;
    L14:
        if (r3 >= this.f98523c) goto L19;
        if (this.f98522b[r3] != r8[r3]) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r6);
    }

    public final boolean f(int r3) {
        zzh(r3);
        return this.f98522b[r3];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int r3) {
        zzh(r3);
        return Boolean.valueOf(this.f98522b[r3]);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r3 = 0;
        int r4 = 1;
    L4:
        if (r3 >= this.f98523c) goto L6;
        r4 = (r4 * 31) + zzay.a(this.f98522b[r3]);
        r3 = r3 + 1;
        goto L4
    L6:
        return r4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object r5) {
        if ((r5 instanceof Boolean) == true) goto L5;
        return -1;
    L5:
        boolean r6 = ((Boolean) r5).booleanValue();
        int r3 = this.f98523c;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        if (this.f98522b[r4] == r6) goto L9;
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
        boolean[] r3 = this.f98522b;
        boolean r4 = r3[r5];
        int r6 = this.f98523c;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.f98523c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(r4);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r3, int r4) {
        zza();
        if (r4 < r3) goto L7;
        boolean[] r5 = this.f98522b;
        System.arraycopy(r5, r4, r5, r3, this.f98523c - r4);
        this.f98523c -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        boolean r5 = ((Boolean) r4).booleanValue();
        zza();
        zzh(r3);
        boolean[] r6 = this.f98522b;
        boolean r7 = r6[r3];
        r6[r3] = r5;
        return Boolean.valueOf(r7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f98523c;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzax
    public final /* bridge */ /* synthetic */ zzax zzd(int r4) {
        if (r4 < this.f98523c) goto L10;
        if (r4 != 0) goto L6;
        boolean[] r5 = f98521d;
    L8:
        return new zzg(r5, this.f98523c, true);
    L6:
        r5 = Arrays.copyOf(this.f98522b, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zze, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object r3) {
        e(((Boolean) r3).booleanValue());
        return true;
    }
}
