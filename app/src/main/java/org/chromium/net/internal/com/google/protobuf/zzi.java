package org.chromium.net.internal.com.google.protobuf;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
final class zzi extends zzj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f98524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f98525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzp f98526c;

    zzi(zzp r3) {
        this.f98526c = r3;
        this.f98524a = 0;
        this.f98525b = r3.g();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f98524a >= this.f98525b) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzl
    public final byte zza() {
        int r3 = this.f98524a;
        if (r3 >= this.f98525b) goto L7;
        this.f98524a = r3 + 1;
        return this.f98526c.d(r3);
    L7:
        throw new NoSuchElementException();
    }
}
