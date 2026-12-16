package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.io.Reader;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
class MultiReader extends Reader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator f37656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Reader f37657b;

    MultiReader(Iterator r3) {
        this.f37656a = r3;
        d();
    }

    private void d() {
        close();
        if (this.f37656a.hasNext() == false) goto L6;
        this.f37657b = ((CharSource) this.f37656a.next()).b();
        return;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Reader r3 = this.f37657b;
        if (r3 != null) goto L12;
        return;
    L12:
        r3.close();     // Catch: Throwable -> L8
        this.f37657b = null;
        return;
    L8:
        th = move-exception;
        this.f37657b = null;
        throw th;
    }

    @Override // java.io.Reader
    public int read(char[] r3, int r4, int r5) {
        Preconditions.t(r3);
        Reader r6 = this.f37657b;
        if (r6 != null) goto L5;
        return -1;
    L5:
        int r7 = r6.read(r3, r4, r5);
        if (r7 != (-1)) goto L9;
        d();
        return read(r3, r4, r5);
    L9:
        return r7;
    }

    @Override // java.io.Reader
    public boolean ready() {
        Reader r3 = this.f37657b;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.ready() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.io.Reader
    public long skip(long r6) {
        if (r6 < 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.e(r3, "n is negative");
        if (r6 <= 0) goto L14;
    L8:
        Reader r4 = this.f37657b;
        if (r4 == null) goto L14;
        long r5 = r4.skip(r6);
        if (r5 > 0) goto L12;
        d();
        goto L8
    L12:
        return r5;
    L14:
        return 0;
    L5:
        r3 = false;
        goto L6
    }
}
