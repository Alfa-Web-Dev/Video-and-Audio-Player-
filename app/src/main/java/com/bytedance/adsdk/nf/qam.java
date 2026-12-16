package com.bytedance.adsdk.nf;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class qam<E> implements Collection<E>, Set<E> {
    private static Object[] jdl;
    private static final int[] lej = null;
    private static Object[] no;
    private static int qgq;
    private static final Object[] sh = null;
    private static int wc;
    int nf;
    private qi<E, E> nih;
    Object[] qam;
    private int[] xi;

    static {
        lej = new int[0];
        sh = new Object[0];
    }

    public qam() {
        this(0);
    }

    private int qam(Object r5, int r6) {
        int r3 = this.nf;
        if (r3 != 0) goto L6;
        return -1;
    L6:
        int r4 = nf.qam(this.xi, r3, r6);
        if (r4 >= 0) goto L10;
    L11:
        return r4;
    L10:
        if (r5.equals(this.qam[r4]) == true) goto L11;
        int r7 = r4 + 1;
    L13:
        if (r7 >= r3) goto L20;
        if (this.xi[r7] != r6) goto L20;
        if (r5.equals(this.qam[r7]) == true) goto L18;
        r7 = r7 + 1;
        goto L13
    L18:
        return r7;
    L20:
        int r8 = r4 - 1;
    L21:
        if (r8 < 0) goto L29;
        if (this.xi[r8] != r6) goto L29;
        if (r5.equals(this.qam[r8]) == true) goto L26;
        r8 = r8 - 1;
        goto L21
    L26:
        return r8;
    L29:
        return ~r7;
    }

    private void sh(int r6) {
        if (r6 != 8) goto L18;
        monitor-enter(qam.class);
        Object[] r4 = no;     // Catch: Throwable -> L11
        if (r4 == null) goto L13;
        this.qam = r4;     // Catch: Throwable -> L11
        no = (Object[]) r4[0];     // Catch: Throwable -> L11
        this.xi = (int[]) r4[1];     // Catch: Throwable -> L11
        r4[1] = null;     // Catch: Throwable -> L11
        r4[0] = null;     // Catch: Throwable -> L11
        qgq--;     // Catch: Throwable -> L11
        monitor-exit(qam.class);     // Catch: Throwable -> L11
        return;
    L13:
        monitor-exit(qam.class);
    L32:
        this.xi = new int[r6];
        this.qam = new Object[r6];
        return;
    L11:
        th = move-exception;
        throw th;
    L18:
        if (r6 != 4) goto L32;
        monitor-enter(qam.class);
        Object[] r5 = jdl;     // Catch: Throwable -> L26
        if (r5 == null) goto L28;
        this.qam = r5;     // Catch: Throwable -> L26
        jdl = (Object[]) r5[0];     // Catch: Throwable -> L26
        this.xi = (int[]) r5[1];     // Catch: Throwable -> L26
        r5[1] = null;     // Catch: Throwable -> L26
        r5[0] = null;     // Catch: Throwable -> L26
        wc--;     // Catch: Throwable -> L26
        monitor-exit(qam.class);     // Catch: Throwable -> L26
        return;
    L28:
        monitor-exit(qam.class);
    L26:
        th = move-exception;
        throw th;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E r9) {
        if (r9 != null) goto L5;
        int r3 = qam();
        int r4 = 0;
    L6:
        if (r3 < 0) goto L8;
        return false;
    L8:
        int r5 = ~r3;
        int r6 = this.nf;
        int[] r7 = this.xi;
        if (r6 < r7.length) goto L21;
        int r8 = 8;
        if (r6 < 8) goto L14;
        r8 = (r6 >> 1) + r6;
    L17:
        Object[] r10 = this.qam;
        sh(r8);
        int[] r11 = this.xi;
        if (r11.length <= 0) goto L20;
        System.arraycopy(r7, 0, r11, 0, r7.length);
        System.arraycopy(r10, 0, this.qam, 0, r10.length);
    L20:
        qam(r7, r10, this.nf);
        goto L21
    L14:
        if (r6 >= 4) goto L17;
        r8 = 4;
    L21:
        int r12 = this.nf;
        if (r5 >= r12) goto L24;
        int[] r13 = this.xi;
        int r14 = r5 + 1;
        System.arraycopy(r13, r5, r13, r14, r12 - r5);
        Object[] r15 = this.qam;
        System.arraycopy(r15, r5, r15, r14, this.nf - r5);
    L24:
        this.xi[r5] = r4;
        this.qam[r5] = r9;
        this.nf++;
        return true;
    L5:
        int r16 = r9.hashCode();
        r4 = r16;
        r3 = qam(r9, r16);
        goto L6
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> r3) {
        qam(this.nf + r3.size());
        Iterator<? extends E> r4 = r3.iterator();
        boolean r5 = false;
    L4:
        if (r4.hasNext() == false) goto L6;
        r5 = r5 | add(r4.next());
        goto L4
    L6:
        return r5;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int r3 = this.nf;
        if (r3 == 0) goto L6;
        qam(this.xi, this.qam, r3);
        this.xi = lej;
        this.qam = sh;
        this.nf = 0;
        return;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object r3) {
        if (qam(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> r3) {
        Iterator<?> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        if (contains(r4.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Set) == false) goto L18;
        Set r6 = (Set) r5;
        if (size() == r6.size()) goto L10;
        return false;
    L10:
        int r3 = 0;
    L20:
        if (r3 >= this.nf) goto L17;
        if (r6.contains(nf(r3)) == false) goto L15;
        r3 = r3 + 1;
        goto L20
    L15:
        return false;
    L17:
        return true;
    L18:
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] r3 = this.xi;
        int r4 = this.nf;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r6 = r6 + r3[r5];
        r5 = r5 + 1;
        goto L3
    L5:
        return r6;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        if (this.nf > 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return nf().sh().iterator();
    }

    public E lej(int r9) {
        Object[] r3 = this.qam;
        E r4 = (E) r3[r9];
        int r5 = this.nf;
        if (r5 > 1) goto L6;
        qam(this.xi, r3, r5);
        this.xi = lej;
        this.qam = sh;
        this.nf = 0;
        return r4;
    L6:
        int[] r6 = this.xi;
        int r7 = 8;
        if (r6.length > 8) goto L9;
    L19:
        int r8 = r5 - 1;
        this.nf = r8;
        if (r9 >= r8) goto L22;
        int r10 = r9 + 1;
        System.arraycopy(r6, r10, r6, r9, r8 - r9);
        Object[] r11 = this.qam;
        System.arraycopy(r11, r10, r11, r9, this.nf - r9);
    L22:
        this.qam[this.nf] = null;
        return r4;
    L9:
        if (r5 >= (r6.length / 3)) goto L19;
        if (r5 <= 8) goto L12;
        r7 = r5 + (r5 >> 1);
    L12:
        sh(r7);
        this.nf--;
        if (r9 <= 0) goto L15;
        System.arraycopy(r6, 0, this.xi, 0, r9);
        System.arraycopy(r3, 0, this.qam, 0, r9);
    L15:
        int r12 = this.nf;
        if (r9 >= r12) goto L18;
        int r13 = r9 + 1;
        System.arraycopy(r6, r13, this.xi, r9, r12 - r9);
        System.arraycopy(r3, r13, this.qam, r9, this.nf - r9);
    L18:
        return r4;
    }

    public E nf(int r3) {
        return (E) this.qam[r3];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object r3) {
        int r4 = qam(r3);
        if (r4 < 0) goto L6;
        lej(r4);
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> r3) {
        Iterator<?> r4 = r3.iterator();
        boolean r5 = false;
    L4:
        if (r4.hasNext() == false) goto L6;
        r5 = r5 | remove(r4.next());
        goto L4
    L6:
        return r5;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> r5) {
        int r3 = this.nf - 1;
        boolean r4 = false;
    L3:
        if (r3 < 0) goto L8;
        if (r5.contains(this.qam[r3]) == true) goto L7;
        lej(r3);
        r4 = true;
    L7:
        r3 = r3 - 1;
        goto L3
    L8:
        return r4;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.nf;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int r3 = this.nf;
        Object[] r4 = new Object[r3];
        System.arraycopy(this.qam, 0, r4, 0, r3);
        return r4;
    }

    public String toString() {
        if (isEmpty() == false) goto L6;
        return "{}";
    L6:
        StringBuilder r3 = new StringBuilder(this.nf * 14);
        r3.append('{');
        int r4 = 0;
    L8:
        if (r4 >= this.nf) goto L16;
        if (r4 <= 0) goto L11;
        r3.append(", ");
    L11:
        E r5 = nf(r4);
        if (r5 == this) goto L14;
        r3.append(r5);
    L15:
        r4 = r4 + 1;
        goto L8
    L14:
        r3.append("(this Set)");
        goto L15
    L16:
        r3.append('}');
        return r3.toString();
    }

    public qam(int r3) {
        if (r3 != 0) goto L5;
        this.xi = lej;
        this.qam = sh;
    L6:
        this.nf = 0;
        return;
    L5:
        sh(r3);
        goto L6
    }

    private qi<E, E> nf() {
        if (this.nih != null) goto L6;
        this.nih = new AnonymousClass1(this);
    L6:
        return this.nih;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] r4) {
        if (r4.length >= this.nf) goto L5;
        r4 = (T[]) ((Object[]) Array.newInstance(r4.getClass().getComponentType(), this.nf));
    L5:
        T[] r5 = r4;
        System.arraycopy(this.qam, 0, r5, 0, this.nf);
        int r3 = r4.length;
        int r6 = this.nf;
        if (r3 <= r6) goto L8;
        r4[r6] = null;
    L8:
        return r4;
    }

    private int qam() {
        int r3 = this.nf;
        if (r3 != 0) goto L6;
        return -1;
    L6:
        int r4 = nf.qam(this.xi, r3, 0);
        if (r4 >= 0) goto L10;
    L11:
        return r4;
    L10:
        if (this.qam[r4] == null) goto L11;
        int r5 = r4 + 1;
    L13:
        if (r5 >= r3) goto L20;
        if (this.xi[r5] != 0) goto L20;
        if (this.qam[r5] == null) goto L18;
        r5 = r5 + 1;
        goto L13
    L18:
        return r5;
    L20:
        int r6 = r4 - 1;
    L21:
        if (r6 < 0) goto L29;
        if (this.xi[r6] != 0) goto L29;
        if (this.qam[r6] == null) goto L26;
        r6 = r6 - 1;
        goto L21
    L26:
        return r6;
    L29:
        return ~r5;
    }

    private static void qam(int[] r7, Object[] r8, int r9) {
        if (r7.length != 8) goto L19;
        monitor-enter(qam.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (qgq >= 10) goto L14;
        r8[0] = no;     // Catch: Throwable -> L11
        r8[1] = r7;     // Catch: Throwable -> L11
        int r10 = r9 - 1;     // Catch: Throwable -> L11
    L9:
        if (r10 < 2) goto L13;
        r8[r10] = null;     // Catch: Throwable -> L11
        r10 = r10 - 1;     // Catch: Throwable -> L11
        goto L9
    L13:
        no = r8;     // Catch: Throwable -> L11
        qgq++;     // Catch: Throwable -> L11
    L14:
        monitor-exit(qam.class);     // Catch: Throwable -> L11
        return;
    L19:
        if (r7.length == 4) goto L21;
        return;
    L21:
        monitor-enter(qam.class);
    L27:
        th = move-exception;
        throw th;
    L23:
        if (wc >= 10) goto L30;
        r8[0] = jdl;     // Catch: Throwable -> L27
        r8[1] = r7;     // Catch: Throwable -> L27
        int r11 = r9 - 1;     // Catch: Throwable -> L27
    L25:
        if (r11 < 2) goto L29;
        r8[r11] = null;     // Catch: Throwable -> L27
        r11 = r11 - 1;     // Catch: Throwable -> L27
        goto L25
    L29:
        jdl = r8;     // Catch: Throwable -> L27
        wc++;     // Catch: Throwable -> L27
    L30:
        monitor-exit(qam.class);     // Catch: Throwable -> L27
    }

    public void qam(int r5) {
        int[] r3 = this.xi;
        if (r3.length >= r5) goto L9;
        Object[] r4 = this.qam;
        sh(r5);
        int r6 = this.nf;
        if (r6 <= 0) goto L7;
        System.arraycopy(r3, 0, this.xi, 0, r6);
        System.arraycopy(r4, 0, this.qam, 0, this.nf);
    L7:
        qam(r3, r4, this.nf);
        return;
    }

    public int qam(Object r3) {
        if (r3 != null) goto L6;
        return qam();
    L6:
        return qam(r3, r3.hashCode());
    }
}
