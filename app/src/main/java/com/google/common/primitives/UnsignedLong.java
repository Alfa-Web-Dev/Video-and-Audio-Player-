package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class UnsignedLong extends Number implements Comparable<UnsignedLong>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final UnsignedLong f37897b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final UnsignedLong f37898c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final UnsignedLong f37899d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f37900a;

    static {
        f37897b = new UnsignedLong(0);
        f37898c = new UnsignedLong(1);
        f37899d = new UnsignedLong(-1);
    }

    private UnsignedLong(long r3) {
        this.f37900a = r3;
    }

    public int a(UnsignedLong r5) {
        Preconditions.t(r5);
        return UnsignedLongs.a(this.f37900a, r5.f37900a);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UnsignedLong r3) {
        return a(r3);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        long r3 = this.f37900a;
        if (r3 < 0) goto L7;
        return r3;
    L7:
        return ((r3 & 1) | (r3 >>> 1)) * 2.0d;
    }

    public boolean equals(Object r7) {
        if ((r7 instanceof UnsignedLong) == true) goto L5;
    L8:
        return false;
    L5:
        if (this.f37900a != ((UnsignedLong) r7).f37900a) goto L8;
        return true;
    }

    @Override // java.lang.Number
    public float floatValue() {
        long r3 = this.f37900a;
        if (r3 < 0) goto L7;
        return r3;
    L7:
        return ((r3 & 1) | (r3 >>> 1)) * 2.0f;
    }

    public int hashCode() {
        return Longs.g(this.f37900a);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.f37900a;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f37900a;
    }

    public String toString() {
        return UnsignedLongs.e(this.f37900a);
    }
}
