package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@ElementTypesAreNonnullByDefault
public final class BloomFilter<T> implements Predicate<T>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BloomFilterStrategies.LockFreeBitArray f37416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Funnel f37418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Strategy f37419d;

    /* JADX INFO: renamed from: com.google.common.hash.BloomFilter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class SerialForm<T> implements Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long[] f37420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Funnel f37422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Strategy f37423d;

        SerialForm(BloomFilter r3) {
            this.f37420a = BloomFilterStrategies.LockFreeBitArray.c(BloomFilter.a(r3).f37427a);
            this.f37421b = BloomFilter.b(r3);
            this.f37422c = BloomFilter.c(r3);
            this.f37423d = BloomFilter.d(r3);
        }

        Object readResolve() {
            return new BloomFilter(new BloomFilterStrategies.LockFreeBitArray(this.f37420a), this.f37421b, this.f37422c, this.f37423d, null);
        }
    }

    interface Strategy extends Serializable {
        boolean e(Object r3, Funnel r4, int r5, BloomFilterStrategies.LockFreeBitArray r6);
    }

    /* synthetic */ BloomFilter(BloomFilterStrategies.LockFreeBitArray r3, int r4, Funnel r5, Strategy r6, AnonymousClass1 r7) {
        this(r3, r4, r5, r6);
    }

    static /* synthetic */ BloomFilterStrategies.LockFreeBitArray a(BloomFilter r3) {
        return r3.f37416a;
    }

    static /* synthetic */ int b(BloomFilter r3) {
        return r3.f37417b;
    }

    static /* synthetic */ Funnel c(BloomFilter r3) {
        return r3.f37418c;
    }

    static /* synthetic */ Strategy d(BloomFilter r3) {
        return r3.f37419d;
    }

    private void readObject(ObjectInputStream r3) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object writeReplace() {
        return new SerialForm(this);
    }

    @Override // com.google.common.base.Predicate
    public boolean apply(Object r3) {
        return f(r3);
    }

    @Override // com.google.common.base.Predicate
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BloomFilter) == false) goto L16;
        BloomFilter r6 = (BloomFilter) r5;
        if (this.f37417b != r6.f37417b) goto L16;
        if (this.f37418c.equals(r6.f37418c) == false) goto L16;
        if (this.f37416a.equals(r6.f37416a) == false) goto L16;
        if (this.f37419d.equals(r6.f37419d) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public boolean f(Object r5) {
        return this.f37419d.e(r5, this.f37418c, this.f37417b, this.f37416a);
    }

    public int hashCode() {
        return Objects.b(new Object[]{Integer.valueOf(this.f37417b), this.f37418c, this.f37419d, this.f37416a});
    }

    private BloomFilter(BloomFilterStrategies.LockFreeBitArray r5, int r6, Funnel r7, Strategy r8) {
        boolean r3 = false;
        if (r6 <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.g(r4, "numHashFunctions (%s) must be > 0", r6);
        if (r6 > 255) goto L9;
        r3 = true;
    L9:
        Preconditions.g(r3, "numHashFunctions (%s) must be <= 255", r6);
        this.f37416a = (BloomFilterStrategies.LockFreeBitArray) Preconditions.t(r5);
        this.f37417b = r6;
        this.f37418c = (Funnel) Preconditions.t(r7);
        this.f37419d = (Strategy) Preconditions.t(r8);
        return;
    L5:
        r4 = false;
        goto L6
    }
}
