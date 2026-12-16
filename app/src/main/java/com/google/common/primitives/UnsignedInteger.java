package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class UnsignedInteger extends Number implements Comparable<UnsignedInteger> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final UnsignedInteger f37891b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final UnsignedInteger f37892c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final UnsignedInteger f37893d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37894a;

    static {
        f37891b = b(0);
        f37892c = b(1);
        f37893d = b(-1);
    }

    private UnsignedInteger(int r3) {
        this.f37894a = r3;
    }

    public static UnsignedInteger b(int r3) {
        return new UnsignedInteger(r3);
    }

    public int a(UnsignedInteger r3) {
        Preconditions.t(r3);
        return UnsignedInts.b(this.f37894a, r3.f37894a);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UnsignedInteger r3) {
        return a(r3);
    }

    public String d(int r3) {
        return UnsignedInts.e(this.f37894a, r3);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return longValue();
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof UnsignedInteger) == true) goto L5;
    L8:
        return false;
    L5:
        if (this.f37894a != ((UnsignedInteger) r3).f37894a) goto L8;
        return true;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return longValue();
    }

    public int hashCode() {
        return this.f37894a;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f37894a;
    }

    @Override // java.lang.Number
    public long longValue() {
        return UnsignedInts.d(this.f37894a);
    }

    public String toString() {
        return d(10);
    }
}
