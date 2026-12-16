package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f36233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int[] f36234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Object[] f36235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient int f36236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int f36237e;

    CompactHashSet() {
        z(3);
    }

    private Object[] F() {
        Object[] r3 = this.f36235c;
        Objects.requireNonNull(r3);
        return r3;
    }

    private int[] G() {
        int[] r3 = this.f36234b;
        Objects.requireNonNull(r3);
        return r3;
    }

    private Object H() {
        Object r3 = this.f36233a;
        Objects.requireNonNull(r3);
        return r3;
    }

    private void J(int r3) {
        int r4 = G().length;
        if (r3 <= r4) goto L8;
        int r5 = Math.min(1073741823, (Math.max(1, r4 >>> 1) + r4) | 1);
        if (r5 == r4) goto L9;
        I(r5);
        return;
    L9:
        return;
    }

    private int L(int r9, int r10, int r11, int r12) {
        Object r3 = CompactHashing.a(r10);
        int r13 = r10 - 1;
        if (r12 == 0) goto L5;
        CompactHashing.i(r3, r11 & r13, r12 + 1);
    L5:
        Object r14 = H();
        int[] r15 = G();
        int r4 = 0;
    L6:
        if (r4 > r9) goto L11;
        int r5 = CompactHashing.h(r14, r4);
    L8:
        if (r5 == 0) goto L10;
        int r6 = r5 - 1;
        int r7 = r15[r6];
        int r8 = CompactHashing.b(r7, r9) | r4;
        int r16 = r8 & r13;
        int r17 = CompactHashing.h(r3, r16);
        CompactHashing.i(r3, r16, r5);
        r15[r6] = CompactHashing.d(r8, r17, r13);
        r5 = CompactHashing.c(r7, r9);
        goto L8
    L10:
        r4 = r4 + 1;
        goto L6
    L11:
        this.f36233a = r3;
        Q(r13);
        return r13;
    }

    private void N(int r3, Object r4) {
        F()[r3] = r4;
    }

    private void P(int r3, int r4) {
        G()[r3] = r4;
    }

    private void Q(int r3) {
        int r4 = 32 - Integer.numberOfLeadingZeros(r3);
        this.f36236d = CompactHashing.d(this.f36236d, r4, 31);
    }

    static /* synthetic */ int a(CompactHashSet r3) {
        return r3.f36236d;
    }

    static /* synthetic */ Object d(CompactHashSet r3, int r4) {
        return r3.s(r4);
    }

    public static CompactHashSet i() {
        return new CompactHashSet();
    }

    private Set k(int r3) {
        return new LinkedHashSet(r3, 1.0f);
    }

    public static CompactHashSet o(int r3) {
        return new CompactHashSet(r3);
    }

    @J2ktIncompatible
    private void readObject(ObjectInputStream r4) throws IOException, ClassNotFoundException {
        r4.defaultReadObject();
        int r3 = r4.readInt();
        if (r3 < 0) goto L9;
        z(r3);
        int r5 = 0;
    L5:
        if (r5 >= r3) goto L7;
        add(r4.readObject());
        r5 = r5 + 1;
        goto L5
    L7:
        return;
    L9:
        throw new InvalidObjectException("Invalid size: " + r3);
    }

    private Object s(int r3) {
        return F()[r3];
    }

    private int u(int r3) {
        return G()[r3];
    }

    @J2ktIncompatible
    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.defaultWriteObject();
        r3.writeInt(size());
        Iterator r4 = iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.writeObject(r4.next());
        goto L4
    }

    private int x() {
        return (1 << (this.f36236d & 31)) - 1;
    }

    void A(int r3, Object r4, int r5, int r6) {
        P(r3, CompactHashing.d(r5, 0, r6));
        N(r3, r4);
    }

    void C(int r9, int r10) {
        Object r3 = H();
        int[] r4 = G();
        Object[] r5 = F();
        int r6 = size();
        int r7 = r6 - 1;
        if (r9 >= r7) goto L13;
        Object r8 = r5[r7];
        r5[r9] = r8;
        r5[r7] = null;
        r4[r9] = r4[r7];
        r4[r7] = 0;
        int r11 = Hashing.d(r8) & r10;
        int r12 = CompactHashing.h(r3, r11);
        if (r12 != r6) goto L8;
        CompactHashing.i(r3, r11, r9 + 1);
        return;
    L8:
        int r13 = r12 - 1;
        int r14 = r4[r13];
        int r15 = CompactHashing.c(r14, r10);
        if (r15 == r6) goto L10;
        r12 = r15;
        goto L8
    L10:
        r4[r13] = CompactHashing.d(r14, r9 + 1, r10);
        return;
    L13:
        r5[r9] = null;
        r4[r9] = 0;
    }

    boolean E() {
        if (this.f36233a != null) goto L6;
        return true;
    L6:
        return false;
    }

    void I(int r3) {
        this.f36234b = Arrays.copyOf(G(), r3);
        this.f36235c = Arrays.copyOf(F(), r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object r14) {
        if (E() == false) goto L5;
        g();
    L5:
        Set r3 = p();
        if (r3 != null) goto L8;
        int[] r4 = G();
        Object[] r5 = F();
        int r6 = this.f36237e;
        int r7 = r6 + 1;
        int r8 = Hashing.d(r14);
        int r9 = x();
        int r10 = r8 & r9;
        int r11 = CompactHashing.h(H(), r10);
        if (r11 != 0) goto L14;
        if (r7 <= r9) goto L13;
        r9 = L(r9, CompactHashing.e(r9), r8, r6);
    L29:
        J(r7);
        A(r6, r14, r8, r9);
        this.f36237e = r7;
        y();
        return true;
    L13:
        CompactHashing.i(H(), r10, r7);
        goto L29
    L14:
        int r12 = CompactHashing.b(r8, r9);
        int r13 = 0;
    L15:
        int r15 = r11 - 1;
        int r16 = r4[r15];
        if (CompactHashing.b(r16, r9) == r12) goto L18;
    L20:
        int r17 = CompactHashing.c(r16, r9);
        r13 = r13 + 1;
        if (r17 == 0) goto L23;
        r11 = r17;
        goto L15
    L23:
        if (r13 >= 9) goto L25;
        if (r7 <= r9) goto L28;
        r9 = L(r9, CompactHashing.e(r9), r8, r6);
        goto L29
    L28:
        r4[r15] = CompactHashing.d(r16, r7, r9);
        goto L29
    L25:
        return h().add(r14);
    L18:
        if (com.google.common.base.Objects.a(r14, r5[r15]) == false) goto L20;
        return false;
    L8:
        return r3.add(r14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (E() == false) goto L5;
        return;
    L5:
        y();
        Set r3 = p();
        if (r3 == null) goto L9;
        this.f36236d = Ints.g(size(), 3, 1073741823);
        r3.clear();
        this.f36233a = null;
        this.f36237e = 0;
        return;
    L9:
        Arrays.fill(F(), 0, this.f36237e, null);
        CompactHashing.g(H());
        Arrays.fill(G(), 0, this.f36237e, 0);
        this.f36237e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object r8) {
        if (E() == false) goto L5;
        return false;
    L5:
        Set r3 = p();
        if (r3 != null) goto L8;
        int r4 = Hashing.d(r8);
        int r5 = x();
        int r6 = CompactHashing.h(H(), r4 & r5);
        if (r6 != 0) goto L12;
        return false;
    L12:
        int r7 = CompactHashing.b(r4, r5);
    L13:
        int r9 = r6 - 1;
        int r10 = u(r9);
        if (CompactHashing.b(r10, r5) == r7) goto L16;
    L18:
        r6 = CompactHashing.c(r10, r5);
        if (r6 != 0) goto L13;
        return false;
    L16:
        if (com.google.common.base.Objects.a(r8, s(r9)) == false) goto L18;
        return true;
    L8:
        return r3.contains(r8);
    }

    int f(int r3, int r4) {
        return r3 - 1;
    }

    int g() {
        Preconditions.A(E(), "Arrays already allocated");
        int r3 = this.f36236d;
        int r4 = CompactHashing.j(r3);
        this.f36233a = CompactHashing.a(r4);
        Q(r4 - 1);
        this.f36234b = new int[r3];
        this.f36235c = new Object[r3];
        return r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    Set h() {
        Set r3 = k(x() + 1);
        int r4 = v();
    L3:
        if (r4 < 0) goto L5;
        r3.add(s(r4));
        r4 = w(r4);
        goto L3
    L5:
        this.f36233a = r3;
        this.f36234b = null;
        this.f36235c = null;
        y();
        return r3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        Set r3 = p();
        if (r3 == null) goto L7;
        return r3.iterator();
    L7:
        return new AnonymousClass1(this);
    }

    Set p() {
        Object r3 = this.f36233a;
        if ((r3 instanceof Set) == true) goto L5;
        return null;
    L5:
        return (Set) r3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object r10) {
        if (E() == false) goto L5;
        return false;
    L5:
        Set r3 = p();
        if (r3 != null) goto L8;
        int r4 = x();
        int r11 = CompactHashing.f(r10, null, r4, H(), G(), F(), null);
        if (r11 != (-1)) goto L12;
        return false;
    L12:
        C(r11, r4);
        this.f36237e--;
        y();
        return true;
    L8:
        return r3.remove(r10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set r3 = p();
        if (r3 == null) goto L7;
        return r3.size();
    L7:
        return this.f36237e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (E() == true) goto L5;
        Set r3 = p();
        if (r3 == null) goto L11;
        return r3.toArray();
    L11:
        return Arrays.copyOf(F(), this.f36237e);
    L5:
        return new Object[0];
    }

    int v() {
        if (isEmpty() == false) goto L6;
        return -1;
    L6:
        return 0;
    }

    int w(int r3) {
        int r4 = r3 + 1;
        if (r4 >= this.f36237e) goto L5;
        return r4;
    L5:
        return -1;
    }

    void y() {
        this.f36236d += 32;
    }

    void z(int r4) {
        if (r4 < 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.e(r3, "Expected size must be >= 0");
        this.f36236d = Ints.g(r4, 1, 1073741823);
        return;
    L5:
        r3 = false;
        goto L6
    }

    CompactHashSet(int r3) {
        z(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] r4) {
        if (E() == true) goto L5;
        Set r3 = p();
        if (r3 == null) goto L13;
        return r3.toArray(r4);
    L13:
        return ObjectArrays.j(F(), 0, this.f36237e, r4);
    L5:
        if (r4.length <= 0) goto L7;
        r4[0] = null;
    L7:
        return r4;
    }
}
