package org.chromium.base;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzo implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f97671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f97672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f97673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzq f97674d;

    /* synthetic */ zzo(zzq r3, zzp r4) {
        Objects.requireNonNull(r3);
        this.f97674d = r3;
        zzq.e(r3);
        List r5 = r3.f97675a;
        if (r5 != null) goto L5;
        int r6 = 0;
    L6:
        this.f97671a = r6;
        return;
    L5:
        r6 = r5.size();
        goto L6
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int r3 = this.f97672b;
    L3:
        zzq r4 = this.f97674d;
        int r5 = this.f97671a;
        if (r3 >= r5) goto L8;
        if (zzq.a(r4, r3) != null) goto L8;
        r3 = r3 + 1;
    L8:
        this.f97672b = r3;
        if (r3 >= r5) goto L11;
        return true;
    L11:
        if (this.f97673c == true) goto L18;
        this.f97673c = true;
        zzq.d(r4);
        return false;
    L18:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext() == false) goto L7;
        zzq r3 = this.f97674d;
        int r4 = this.f97672b;
        this.f97672b = r4 + 1;
        return zzq.a(r3, r4);
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
