package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
final class LongAdder extends Striped64 implements Serializable, LongAddable {
    private static final long serialVersionUID = 7249069246863182397L;

    public LongAdder() {
    }

    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        r3.defaultReadObject();
        this.f36060c = 0;
        this.f36058a = null;
        this.f36059b = r3.readLong();
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.defaultWriteObject();
        r3.writeLong(n());
    }

    @Override // com.google.common.cache.LongAddable
    public void add(long r7) {
        Striped64.Cell[] r3 = this.f36058a;
        if (r3 != null) goto L6;
        long r4 = this.f36059b;
        if (h(r4, r4 + r7) == false) goto L6;
        return;
    L6:
        int[] r5 = (int[]) Striped64.f36052d.get();
        boolean r6 = true;
        if (r5 == null) goto L17;
        if (r3 == null) goto L17;
        int r8 = r3.length;
        if (r8 < 1) goto L17;
        Striped64.Cell r9 = r3[(r8 - 1) & r5[0]];
        if (r9 == null) goto L17;
        long r10 = r9.f36063a;
        r6 = r9.a(r10, r10 + r7);
        if (r6 == false) goto L17;
        return;
    L17:
        m(r7, r5, r6);
    }

    @Override // com.google.common.cache.LongAddable
    public void d() {
        add(1);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return n();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return n();
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) n();
    }

    @Override // com.google.common.cache.Striped64
    final long j(long r3, long r4) {
        return r3 + r4;
    }

    @Override // java.lang.Number
    public long longValue() {
        return n();
    }

    public long n() {
        long r3 = this.f36059b;
        Striped64.Cell[] r4 = this.f36058a;
        if (r4 == null) goto L10;
        int r5 = r4.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L10;
        Striped64.Cell r7 = r4[r6];
        if (r7 == null) goto L9;
        r3 = r3 + r7.f36063a;
    L9:
        r6 = r6 + 1;
    L10:
        return r3;
    }

    public String toString() {
        return Long.toString(n());
    }
}
