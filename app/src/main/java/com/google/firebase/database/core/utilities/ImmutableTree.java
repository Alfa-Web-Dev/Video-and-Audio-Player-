package com.google.firebase.database.core.utilities;

import com.google.firebase.database.collection.ImmutableSortedMap;
import com.google.firebase.database.collection.StandardComparator;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ImmutableTree<T> implements Iterable<Map.Entry<Path, T>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ImmutableSortedMap f43489c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ImmutableTree f43490d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f43491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImmutableSortedMap f43492b;

    public interface TreeVisitor<T, R> {
        Object a(Path r3, Object r4, Object r5);
    }

    static {
        ImmutableSortedMap r3 = ImmutableSortedMap.Builder.c(StandardComparator.b(ChildKey.class));
        f43489c = r3;
        f43490d = new ImmutableTree(null, r3);
    }

    public ImmutableTree(Object r3, ImmutableSortedMap r4) {
        this.f43491a = r3;
        this.f43492b = r4;
    }

    public static ImmutableTree d() {
        return f43490d;
    }

    private Object g(Path r4, TreeVisitor r5, Object r6) {
        Iterator r3 = this.f43492b.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry r7 = (Map.Entry) r3.next();
        r6 = ((ImmutableTree) r7.getValue()).g(r4.i((ChildKey) r7.getKey()), r5, r6);
        goto L4
    L6:
        Object r8 = this.f43491a;
        if (r8 != null) goto L9;
        return r6;
    L9:
        return r5.a(r4, r8, r6);
    }

    public boolean a(Predicate r4) {
        Object r3 = this.f43491a;
        if (r3 != null) goto L5;
    L7:
        Iterator r5 = this.f43492b.iterator();
    L9:
        if (r5.hasNext() == false) goto L13;
        if (((ImmutableTree) ((Map.Entry) r5.next()).getValue()).a(r4) == false) goto L9;
        return true;
    L13:
        return false;
    L5:
        if (r4.evaluate(r3) == false) goto L7;
        return true;
    }

    public Path e(Path r4, Predicate r5) {
        Object r3 = this.f43491a;
        if (r3 == null) goto L9;
        if (r5.evaluate(r3) == false) goto L9;
        return Path.p();
    L9:
        if (r4.isEmpty() == false) goto L11;
        return null;
    L11:
        ChildKey r6 = r4.s();
        ImmutableTree r7 = (ImmutableTree) this.f43492b.d(r6);
        if (r7 == null) goto L17;
        Path r8 = r7.e(r4.w(), r5);
        if (r8 == null) goto L17;
        return new Path(new ChildKey[]{r6}).h(r8);
    L17:
        return null;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L26:
        return false;
    L8:
        if (ImmutableTree.class != r5.getClass()) goto L26;
        ImmutableTree r6 = (ImmutableTree) r5;
        ImmutableSortedMap r3 = this.f43492b;
        if (r3 == null) goto L16;
        if (r3.equals(r6.f43492b) == false) goto L17;
    L18:
        Object r4 = this.f43491a;
        Object r7 = r6.f43491a;
        if (r4 != null) goto L21;
        if (r7 == null) goto L25;
    L24:
        return false;
    L25:
        return true;
    L21:
        if (r4.equals(r7) == true) goto L25;
    L17:
        return false;
    L16:
        if (r6.f43492b == null) goto L18;
        goto L17
    }

    public Path f(Path r3) {
        return e(r3, Predicate.f43503a);
    }

    public Object getValue() {
        return this.f43491a;
    }

    public Object h(Object r3, TreeVisitor r4) {
        return g(Path.p(), r4, r3);
    }

    public int hashCode() {
        Object r3 = this.f43491a;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = r5 * 31;
        ImmutableSortedMap r7 = this.f43492b;
        if (r7 == null) goto L10;
        r4 = r7.hashCode();
    L10:
        return r6 + r4;
    L5:
        r5 = 0;
        goto L6
    }

    public void i(TreeVisitor r3) {
        g(Path.p(), r3, null);
    }

    public boolean isEmpty() {
        if (this.f43491a == null) goto L5;
        return false;
    L5:
        if (this.f43492b.isEmpty() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        final ArrayList r3 = new ArrayList();
        i(new AnonymousClass2(this, r3));
        return r3.iterator();
    }

    public Object k(Path r3) {
        if (r3.isEmpty() == true) goto L5;
        ChildKey r4 = r3.s();
        ImmutableTree r5 = (ImmutableTree) this.f43492b.d(r4);
        if (r5 != null) goto L9;
        return null;
    L9:
        return r5.k(r3.w());
    L5:
        return this.f43491a;
    }

    public ImmutableTree l(ChildKey r3) {
        ImmutableTree r4 = (ImmutableTree) this.f43492b.d(r3);
        if (r4 == null) goto L6;
        return r4;
    L6:
        return d();
    }

    public ImmutableSortedMap o() {
        return this.f43492b;
    }

    public Object p(Path r3) {
        return s(r3, Predicate.f43503a);
    }

    public Object s(Path r4, Predicate r5) {
        Object r3 = this.f43491a;
        if (r3 != null) goto L5;
    L7:
        Object r6 = null;
    L8:
        Iterator<ChildKey> r7 = r4.iterator();
        ImmutableTree<T> r8 = this;
    L10:
        if (r7.hasNext() == false) goto L19;
        ChildKey r9 = r7.next();
        r8 = (ImmutableTree) r8.f43492b.d(r9);
        if (r8 == null) goto L19;
        Object r10 = r8.f43491a;
        if (r10 == null) goto L10;
        if (r5.evaluate(r10) == false) goto L10;
        r6 = r8.f43491a;
    L19:
        return r6;
    L5:
        if (r5.evaluate(r3) == false) goto L7;
        r6 = this.f43491a;
        goto L8
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("ImmutableTree { value=");
        r3.append(getValue());
        r3.append(", children={");
        Iterator r4 = this.f43492b.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry r5 = (Map.Entry) r4.next();
        r3.append(((ChildKey) r5.getKey()).d());
        r3.append("=");
        r3.append(r5.getValue());
        goto L4
    L6:
        r3.append("} }");
        return r3.toString();
    }

    public ImmutableTree u(Path r3) {
        if (r3.isEmpty() == true) goto L5;
        ChildKey r4 = r3.s();
        ImmutableTree r5 = (ImmutableTree) this.f43492b.d(r4);
        if (r5 == null) goto L24;
        ImmutableTree r6 = r5.u(r3.w());
        if (r6.isEmpty() == false) goto L15;
        ImmutableSortedMap r7 = this.f43492b.l(r4);
    L17:
        if (this.f43491a != null) goto L23;
        if (r7.isEmpty() == false) goto L23;
        return d();
    L23:
        return new ImmutableTree(this.f43491a, r7);
    L15:
        r7 = this.f43492b.k(r4, r6);
        goto L17
    L24:
        return this;
    L5:
        if (this.f43492b.isEmpty() == false) goto L9;
        return d();
    L9:
        return new ImmutableTree(null, this.f43492b);
    }

    public Object v(Path r4, Predicate r5) {
        Object r3 = this.f43491a;
        if (r3 != null) goto L5;
    L8:
        Iterator<ChildKey> r6 = r4.iterator();
        ImmutableTree<T> r7 = this;
    L10:
        if (r6.hasNext() == false) goto L20;
        ChildKey r8 = r6.next();
        r7 = (ImmutableTree) r7.f43492b.d(r8);
        if (r7 == null) goto L13;
        Object r9 = r7.f43491a;
        if (r9 == null) goto L10;
        if (r5.evaluate(r9) == false) goto L10;
        return r7.f43491a;
    L13:
        return null;
    L20:
        return null;
    L5:
        if (r5.evaluate(r3) == false) goto L8;
        return this.f43491a;
    }

    public ImmutableTree w(Path r3, Object r4) {
        if (r3.isEmpty() == true) goto L5;
        ChildKey r5 = r3.s();
        ImmutableTree r6 = (ImmutableTree) this.f43492b.d(r5);
        if (r6 != null) goto L9;
        r6 = d();
    L9:
        ImmutableTree r7 = r6.w(r3.w(), r4);
        ImmutableSortedMap r8 = this.f43492b.k(r5, r7);
        return new ImmutableTree(this.f43491a, r8);
    L5:
        return new ImmutableTree(r4, this.f43492b);
    }

    public ImmutableTree x(Path r3, ImmutableTree r4) {
        if (r3.isEmpty() == false) goto L5;
        return r4;
    L5:
        ChildKey r5 = r3.s();
        ImmutableTree r6 = (ImmutableTree) this.f43492b.d(r5);
        if (r6 != null) goto L8;
        r6 = d();
    L8:
        ImmutableTree r7 = r6.x(r3.w(), r4);
        if (r7.isEmpty() == false) goto L11;
        ImmutableSortedMap r8 = this.f43492b.l(r5);
    L13:
        return new ImmutableTree(this.f43491a, r8);
    L11:
        r8 = this.f43492b.k(r5, r7);
        goto L13
    }

    public ImmutableTree y(Path r3) {
        if (r3.isEmpty() == false) goto L5;
        return this;
    L5:
        ChildKey r4 = r3.s();
        ImmutableTree r5 = (ImmutableTree) this.f43492b.d(r4);
        if (r5 == null) goto L10;
        return r5.y(r3.w());
    L10:
        return d();
    }

    public Collection z() {
        final ArrayList r3 = new ArrayList();
        i(new AnonymousClass1(this, r3));
        return r3;
    }

    public ImmutableTree(Object r3) {
        this(r3, f43489c);
    }
}
