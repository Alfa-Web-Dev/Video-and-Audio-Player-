package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Tables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function f37128a = null;

    static abstract class AbstractCell<R, C, V> implements Table.Cell<R, C, V> {
        AbstractCell() {
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof Table.Cell) == false) goto L14;
            Table.Cell r6 = (Table.Cell) r5;
            if (Objects.a(g(), r6.g()) == false) goto L14;
            if (Objects.a(d(), r6.d()) == false) goto L14;
            if (Objects.a(getValue(), r6.getValue()) == false) goto L14;
            return true;
        L14:
            return false;
        }

        public int hashCode() {
            return Objects.b(new Object[]{g(), d(), getValue()});
        }

        public String toString() {
            return "(" + g() + "," + d() + ")=" + getValue();
        }
    }

    static final class ImmutableCell<R, C, V> extends AbstractCell<R, C, V> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f37129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f37130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f37131c;

        ImmutableCell(Object r3, Object r4, Object r5) {
            this.f37129a = r3;
            this.f37130b = r4;
            this.f37131c = r5;
        }

        @Override // com.google.common.collect.Table.Cell
        public Object d() {
            return this.f37130b;
        }

        @Override // com.google.common.collect.Table.Cell
        public Object g() {
            return this.f37129a;
        }

        @Override // com.google.common.collect.Table.Cell
        public Object getValue() {
            return this.f37131c;
        }
    }

    private static class TransformedTable<R, C, V1, V2> extends AbstractTable<R, C, V2> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Table f37132c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Function f37133d;

        @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
        public void clear() {
            this.f37132c.clear();
        }

        @Override // com.google.common.collect.AbstractTable
        Iterator d() {
            return Iterators.M(this.f37132c.F0().iterator(), n());
        }

        @Override // com.google.common.collect.AbstractTable
        Collection h() {
            return Collections2.j(this.f37132c.values(), this.f37133d);
        }

        @Override // com.google.common.collect.Table
        public Map k() {
            Function<Map<C, V1>, Map<C, V2>> r3 = new AnonymousClass2(this);
            return Maps.U(this.f37132c.k(), r3);
        }

        Function n() {
            return new AnonymousClass1(this);
        }

        @Override // com.google.common.collect.Table
        public Map p() {
            Function<Map<R, V1>, Map<R, V2>> r3 = new AnonymousClass3(this);
            return Maps.U(this.f37132c.p(), r3);
        }

        @Override // com.google.common.collect.Table
        public int size() {
            return this.f37132c.size();
        }
    }

    private static class TransposeTable<C, R, V> extends AbstractTable<C, R, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Function f37137d = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Table f37138c;

        static {
            f37137d = new AnonymousClass1();
        }

        @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
        public void clear() {
            this.f37138c.clear();
        }

        @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
        public boolean containsValue(Object r3) {
            return this.f37138c.containsValue(r3);
        }

        @Override // com.google.common.collect.AbstractTable
        Iterator d() {
            return Iterators.M(this.f37138c.F0().iterator(), f37137d);
        }

        @Override // com.google.common.collect.Table
        public Map k() {
            return this.f37138c.p();
        }

        @Override // com.google.common.collect.Table
        public Map p() {
            return this.f37138c.k();
        }

        @Override // com.google.common.collect.Table
        public int size() {
            return this.f37138c.size();
        }

        @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
        public Collection values() {
            return this.f37138c.values();
        }
    }

    static final class UnmodifiableRowSortedMap<R, C, V> extends UnmodifiableTable<R, C, V> implements RowSortedTable<R, C, V> {
        private static final long serialVersionUID = 0;

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.ForwardingTable
        protected /* bridge */ /* synthetic */ Table Y0() {
            return Z0();
        }

        protected RowSortedTable Z0() {
            return (RowSortedTable) super.Y0();
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.ForwardingTable, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Z0();
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        public /* bridge */ /* synthetic */ Map k() {
            return k();
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        public SortedMap k() {
            Function r3 = Tables.a();
            return Collections.unmodifiableSortedMap(Maps.V(Z0().k(), r3));
        }
    }

    private static class UnmodifiableTable<R, C, V> extends ForwardingTable<R, C, V> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Table f37139c;

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        public Set F0() {
            return Collections.unmodifiableSet(super.F0());
        }

        @Override // com.google.common.collect.ForwardingTable
        protected Table Y0() {
            return this.f37139c;
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        public Map k() {
            Function r3 = Tables.a();
            return Collections.unmodifiableMap(Maps.U(super.k(), r3));
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        public Map p() {
            Function r3 = Tables.a();
            return Collections.unmodifiableMap(Maps.U(super.p(), r3));
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        public Collection values() {
            return Collections.unmodifiableCollection(super.values());
        }
    }

    static {
        f37128a = new AnonymousClass1();
    }

    static /* synthetic */ Function a() {
        return d();
    }

    static boolean b(Table r3, Object r4) {
        if (r4 != r3) goto L6;
        return true;
    L6:
        if ((r4 instanceof Table) == true) goto L8;
        return false;
    L8:
        return r3.F0().equals(((Table) r4).F0());
    }

    public static Table.Cell c(Object r3, Object r4, Object r5) {
        return new ImmutableCell(r3, r4, r5);
    }

    private static Function d() {
        return f37128a;
    }
}
