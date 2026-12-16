package com.google.common.hash;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
final class LongAdder extends Striped64 implements Serializable, LongAddable {
    private static final long serialVersionUID = 7249069246863182397L;

    public LongAdder() {
    }

    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        r3.defaultReadObject();
        this.f37536c = 0;
        this.f37534a = null;
        this.f37535b = r3.readLong();
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.defaultWriteObject();
        r3.writeLong(k());
    }

    @Override // com.google.common.hash.LongAddable
    public void add(long r7) {
        Striped64.Cell[] r3 = this.f37534a;
        if (r3 != null) goto L6;
        long r4 = this.f37535b;
        if (f(r4, r4 + r7) == false) goto L6;
        return;
    L6:
        int[] r5 = (int[]) Striped64.f37528d.get();
        boolean r6 = true;
        if (r5 == null) goto L17;
        if (r3 == null) goto L17;
        int r8 = r3.length;
        if (r8 < 1) goto L17;
        Striped64.Cell r9 = r3[(r8 - 1) & r5[0]];
        if (r9 == null) goto L17;
        long r10 = r9.f37539a;
        r6 = r9.a(r10, r10 + r7);
        if (r6 == false) goto L17;
        return;
    L17:
        j(r7, r5, r6);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return k();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return k();
    }

    @Override // com.google.common.hash.Striped64
    final long h(long r3, long r4) {
        return r3 + r4;
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) k();
    }

    public long k() {
        long r3 = this.f37535b;
        Striped64.Cell[] r4 = this.f37534a;
        if (r4 == null) goto L10;
        int r5 = r4.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L10;
        Striped64.Cell r7 = r4[r6];
        if (r7 == null) goto L9;
        r3 = r3 + r7.f37539a;
    L9:
        r6 = r6 + 1;
    L10:
        return r3;
    }

    @Override // java.lang.Number
    public long longValue() {
        return k();
    }

    public String toString() {
        return Long.toString(k());
    }
}
