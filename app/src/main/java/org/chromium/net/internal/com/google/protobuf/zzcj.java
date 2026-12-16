package org.chromium.net.internal.com.google.protobuf;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
final class zzcj extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f98468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f98469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f98470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile zzci f98471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f98472e;

    zzcj() {
        this.f98470c = false;
        this.f98468a = null;
        this.f98469b = 0;
        this.f98472e = true;
    }

    static /* synthetic */ int a(zzcj r3) {
        return r3.f98469b;
    }

    static /* synthetic */ void d(zzcj r3) {
        r3.i();
    }

    static /* synthetic */ void e(zzcj r3) {
        r3.k();
    }

    static /* synthetic */ Object[] g(zzcj r3) {
        return r3.f98468a;
    }

    private final int h(zzak r5) {
        int r3 = this.f98469b - 1;
        int r4 = 0;
    L3:
        if (r4 > r3) goto L11;
        int r6 = (r4 + r3) >>> 1;
        int r7 = ((zzcg) this.f98468a[r6]).d().compareTo(r5);
        if (r7 < 0) goto L6;
        if (r7 <= 0) goto L9;
        r3 = r6 - 1;
        goto L3
    L9:
        return r6;
    L6:
        r4 = r6 + 1;
        goto L3
    L11:
        return -(r4 + 1);
    }

    private final void i() {
        if (this.f98470c == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    private final void j(int r4) {
        Object[] r3 = this.f98468a;
        if (r3 == null) goto L20;
        int r5 = r3.length;
        if (r5 == 0) goto L20;
        if (r4 > r5) goto L9;
        return;
    L9:
        if (this.f98472e == true) goto L12;
        k();
        if (r4 > this.f98468a.length) goto L12;
        return;
    L12:
        Object[] r6 = this.f98468a;
        int r7 = r6.length;
        int r8 = r7 + (r7 >> 1);
        if ((r8 - r4) < 0) goto L16;
        r4 = r8;
    L16:
        if (((-2147483639) + r4) <= 0) goto L18;
        r4 = 2147483639;
    L18:
        this.f98468a = Arrays.copyOf(r6, r4);
        return;
    L20:
        this.f98468a = new Object[Math.max(16, r4)];
    }

    private final void k() {
        if (this.f98470c == false) goto L6;
        return;
    L6:
        if (this.f98472e == true) goto L35;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L9:
        if (this.f98472e == false) goto L14;
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L14:
        int r3 = this.f98469b;     // Catch: Throwable -> L12
        if (r3 > 1) goto L18;
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L18:
        int r4 = 0;
        Arrays.sort(this.f98468a, 0, r3);     // Catch: Throwable -> L12
        int r5 = 0;
    L19:
        int r6 = this.f98469b;     // Catch: Throwable -> L12
        if (r4 >= r6) goto L28;
        Object[] r7 = this.f98468a;     // Catch: Throwable -> L12
        zzcg r8 = (zzcg) r7[r4];     // Catch: Throwable -> L12
        if (r5 <= 0) goto L26;
        int r9 = r5 - 1;     // Catch: Throwable -> L12
        if (((zzcg) r7[r9]).d().equals(r8.d()) == false) goto L26;
        this.f98468a[r9] = r8;     // Catch: Throwable -> L12
    L27:
        r4 = r4 + 1;     // Catch: Throwable -> L12
    L26:
        this.f98468a[r5] = r8;     // Catch: Throwable -> L12
        r5 = r5 + 1;     // Catch: Throwable -> L12
        goto L27
    L28:
        if (r5 >= r6) goto L30;
        this.f98469b = r5;     // Catch: Throwable -> L12
        Object[] r10 = this.f98468a;     // Catch: Throwable -> L12
        Arrays.fill(r10, r5, r10.length, null);     // Catch: Throwable -> L12
    L30:
        this.f98472e = true;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    }

    public final Object b(zzak r6, Object r7) {
        i();
        Objects.requireNonNull(r6);
        boolean r3 = this.f98472e;
        int r4 = this.f98469b;
        if (r4 <= 0) goto L10;
        int r5 = r6.compareTo(((zzcg) this.f98468a[r4 - 1]).d());
        if (r5 >= 0) goto L7;
        r3 = false;
        goto L10
    L7:
        if (r5 != 0) goto L10;
        ((zzcg) this.f98468a[this.f98469b - 1]).setValue(r7);
        return null;
    L10:
        j(this.f98469b + 1);
        Object[] r8 = this.f98468a;
        int r9 = this.f98469b;
        this.f98469b = r9 + 1;
        r8[r9] = new zzcg(this, r6, r7);
        this.f98472e = r3;
        return null;
    }

    public final Map.Entry c(int r3) {
        k();
        if (r3 >= this.f98469b) goto L7;
        return (zzcg) this.f98468a[r3];
    L7:
        throw new ArrayIndexOutOfBoundsException(r3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        i();
        if (this.f98469b == 0) goto L6;
        this.f98468a = null;
        this.f98469b = 0;
        this.f98472e = true;
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object r3) {
        k();
        if (h((zzak) r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        k();
        if (this.f98471d != null) goto L6;
        this.f98471d = new zzci(this, null);
    L6:
        return this.f98471d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzcj) == false) goto L8;
        zzcj r9 = (zzcj) r8;
        k();
        int r3 = this.f98469b;
        r9.k();
        if (r3 == r9.f98469b) goto L12;
        return false;
    L12:
        Object[] r4 = this.f98468a;
        Object[] r10 = r9.f98468a;
        int r5 = 0;
    L13:
        if (r5 >= r3) goto L18;
        if (r4[r5].equals(r10[r5]) == false) goto L16;
        r5 = r5 + 1;
        goto L13
    L16:
        return false;
    L18:
        return true;
    L8:
        return super.equals(r8);
    }

    public final void f() {
        if (this.f98470c == false) goto L5;
        return;
    L5:
        k();
        if (this.f98468a == null) goto L14;
        int r3 = 0;
    L9:
        if (r3 >= this.f98469b) goto L14;
        zzcg r4 = (zzcg) this.f98468a[r3];
        if (r4.d().zze() == false) goto L13;
        r4.setValue(Collections.unmodifiableList((List) r4.getValue()));
    L13:
        r3 = r3 + 1;
    L14:
        this.f98470c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object r3) {
        k();
        int r4 = h((zzak) r3);
        if (r4 >= 0) goto L5;
        return null;
    L5:
        return ((zzcg) this.f98468a[r4]).getValue();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        k();
        int r3 = this.f98469b;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r5 = r5 + this.f98468a[r4].hashCode();
        r4 = r4 + 1;
        goto L3
    L5:
        return r5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        if (this.f98469b != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object r3, Object r4) {
        b((zzak) r3, r4);
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map r6) {
        i();
        if ((r6 instanceof zzcj) == false) goto L7;
        zzcj r7 = (zzcj) r6;
        j(this.f98469b + r7.f98469b);
        int r3 = this.f98469b;
        int r4 = r7.f98469b + r3;
        int r5 = r3;
    L5:
        if (r5 >= r4) goto L11;
        zzcg r8 = (zzcg) r7.f98468a[r5 - r3];
        b(r8.d(), r8.getValue());
        r5 = r5 + 1;
        goto L5
    L11:
        return;
    L7:
        j(this.f98469b + r6.size());
        Iterator r9 = r6.entrySet().iterator();
    L9:
        if (r9.hasNext() == false) goto L14;
        Map.Entry r10 = (Map.Entry) r9.next();
        b((zzak) r10.getKey(), r10.getValue());
        goto L9
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object r6) {
        i();
        k();
        int r7 = h((zzak) r6);
        if (r7 >= 0) goto L5;
        return null;
    L5:
        Object r3 = ((zzcg) this.f98468a[r7]).getValue();
        Object[] r4 = this.f98468a;
        System.arraycopy(r4, r7 + 1, r4, r7, (this.f98469b - r7) - 1);
        Object[] r8 = this.f98468a;
        int r5 = this.f98469b - 1;
        this.f98469b = r5;
        r8[r5] = null;
        return r3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        k();
        return this.f98469b;
    }
}
