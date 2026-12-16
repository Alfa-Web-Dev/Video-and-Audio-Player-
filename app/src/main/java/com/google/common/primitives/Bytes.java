package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Bytes {

    @GwtCompatible
    private static class ByteArrayAsList extends AbstractList<Byte> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final byte[] f37821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f37823c;

        ByteArrayAsList(byte[] r3, int r4, int r5) {
            this.f37821a = r3;
            this.f37822b = r4;
            this.f37823c = r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r4) {
            if ((r4 instanceof Byte) == true) goto L5;
            return false;
        L5:
            if (Bytes.a(this.f37821a, ((Byte) r4).byteValue(), this.f37822b, this.f37823c) == (-1)) goto L10;
            return true;
        L10:
            return false;
        }

        public Byte d(int r3) {
            Preconditions.r(r3, size());
            return Byte.valueOf(this.f37821a[this.f37822b + r3]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object r8) {
            if (r8 != this) goto L6;
            return true;
        L6:
            if ((r8 instanceof ByteArrayAsList) == false) goto L18;
            ByteArrayAsList r9 = (ByteArrayAsList) r8;
            int r3 = size();
            if (r9.size() == r3) goto L10;
            return false;
        L10:
            int r4 = 0;
        L11:
            if (r4 >= r3) goto L16;
            if (this.f37821a[this.f37822b + r4] != r9.f37821a[r9.f37822b + r4]) goto L14;
            r4 = r4 + 1;
            goto L11
        L14:
            return false;
        L16:
            return true;
        L18:
            return super.equals(r8);
        }

        public Byte f(int r4, Byte r5) {
            Preconditions.r(r4, size());
            byte[] r3 = this.f37821a;
            int r6 = this.f37822b;
            byte r7 = r3[r6 + r4];
            r3[r6 + r4] = ((Byte) Preconditions.t(r5)).byteValue();
            return Byte.valueOf(r7);
        }

        byte[] g() {
            return Arrays.copyOfRange(this.f37821a, this.f37822b, this.f37823c);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return d(r3);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int r3 = this.f37822b;
            int r4 = 1;
        L4:
            if (r3 >= this.f37823c) goto L6;
            r4 = (r4 * 31) + Bytes.d(this.f37821a[r3]);
            r3 = r3 + 1;
            goto L4
        L6:
            return r4;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object r4) {
            if ((r4 instanceof Byte) == false) goto L8;
            int r5 = Bytes.a(this.f37821a, ((Byte) r4).byteValue(), this.f37822b, this.f37823c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.f37822b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object r4) {
            if ((r4 instanceof Byte) == false) goto L8;
            int r5 = Bytes.b(this.f37821a, ((Byte) r4).byteValue(), this.f37822b, this.f37823c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.f37822b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
            return f(r3, (Byte) r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f37823c - this.f37822b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int r4, int r5) {
            Preconditions.y(r4, r5, size());
            if (r4 == r5) goto L5;
            byte[] r3 = this.f37821a;
            int r6 = this.f37822b;
            return new ByteArrayAsList(r3, r4 + r6, r6 + r5);
        L5:
            return Collections.EMPTY_LIST;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder r3 = new StringBuilder(size() * 5);
            r3.append('[');
            r3.append(this.f37821a[this.f37822b]);
            int r4 = this.f37822b;
        L3:
            r4 = r4 + 1;
            if (r4 >= this.f37823c) goto L6;
            r3.append(", ");
            r3.append(this.f37821a[r4]);
            goto L3
        L6:
            r3.append(']');
            return r3.toString();
        }
    }

    static /* synthetic */ int a(byte[] r3, byte r4, int r5, int r6) {
        return e(r3, r4, r5, r6);
    }

    static /* synthetic */ int b(byte[] r3, byte r4, int r5, int r6) {
        return f(r3, r4, r5, r6);
    }

    public static byte[] c(byte[]... r7) {
        int r3 = r7.length;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r5 = r5 + r7[r4].length;
        r4 = r4 + 1;
        goto L3
    L5:
        byte[] r6 = new byte[r5];
        int r8 = r7.length;
        int r9 = 0;
        int r10 = 0;
    L6:
        if (r9 >= r8) goto L8;
        byte[] r11 = r7[r9];
        System.arraycopy(r11, 0, r6, r10, r11.length);
        r10 = r10 + r11.length;
        r9 = r9 + 1;
        goto L6
    L8:
        return r6;
    }

    public static int d(byte r3) {
        return r3;
    }

    private static int e(byte[] r3, byte r4, int r5, int r6) {
    L2:
        if (r5 >= r6) goto L7;
        if (r3[r5] == r4) goto L5;
        r5 = r5 + 1;
        goto L2
    L5:
        return r5;
    L7:
        return -1;
    }

    private static int f(byte[] r3, byte r4, int r5, int r6) {
        int r7 = r6 - 1;
    L3:
        if (r7 < r5) goto L8;
        if (r3[r7] == r4) goto L6;
        r7 = r7 - 1;
        goto L3
    L6:
        return r7;
    L8:
        return -1;
    }

    public static byte[] g(Collection r4) {
        if ((r4 instanceof ByteArrayAsList) == true) goto L5;
        Object[] r5 = r4.toArray();
        int r3 = r5.length;
        byte[] r6 = new byte[r3];
        int r7 = 0;
    L7:
        if (r7 >= r3) goto L9;
        r6[r7] = ((Number) Preconditions.t(r5[r7])).byteValue();
        r7 = r7 + 1;
        goto L7
    L9:
        return r6;
    L5:
        return ((ByteArrayAsList) r4).g();
    }
}
