package com.google.api.client.util;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class GenericData extends AbstractMap<String, Object> implements Cloneable {
    final ClassInfo classInfo;
    Map<String, Object> unknownFields;

    final class EntryIterator implements Iterator<Map.Entry<String, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f35577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator f35578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Iterator f35579c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ GenericData f35580d;

        EntryIterator(GenericData r3, DataMap.EntrySet r4) {
            this.f35580d = r3;
            this.f35578b = r4.d();
            this.f35579c = r3.unknownFields.entrySet().iterator();
        }

        public Map.Entry b() {
            if (this.f35577a == true) goto L10;
            if (this.f35578b.hasNext() == true) goto L7;
            this.f35577a = true;
            goto L10
        L7:
            return (Map.Entry) this.f35578b.next();
        L10:
            return (Map.Entry) this.f35579c.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f35578b.hasNext() == false) goto L5;
            return true;
        L5:
            if (this.f35579c.hasNext() == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Map.Entry<String, Object> next() {
            return b();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f35577a == false) goto L5;
            this.f35579c.remove();
        L5:
            this.f35578b.remove();
        }
    }

    final class EntrySet extends AbstractSet<Map.Entry<String, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataMap.EntrySet f35581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ GenericData f35582b;

        EntrySet(GenericData r3) {
            this.f35582b = r3;
            this.f35581a = new DataMap(r3, r3.classInfo.d()).a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f35582b.unknownFields.clear();
            this.f35581a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new EntryIterator(this.f35582b, this.f35581a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f35582b.unknownFields.size() + this.f35581a.size();
        }
    }

    public static final enum Flags extends Enum<Flags> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Flags f35583a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ Flags[] f35584b = null;

        static {
            Flags r3 = new Flags("IGNORE_CASE", 0);
            f35583a = r3;
            f35584b = new Flags[]{r3};
        }

        private Flags(String r3, int r4) {
            super(r3, r4);
        }

        public static Flags valueOf(String r3) {
            return (Flags) Enum.valueOf(Flags.class, r3);
        }

        public static Flags[] values() {
            return (Flags[]) f35584b.clone();
        }
    }

    public GenericData() {
        this(EnumSet.noneOf(Flags.class));
    }

    @Override // java.util.AbstractMap
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return clone();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, Object>> entrySet() {
        return new EntrySet(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object r3) {
        if ((r3 instanceof String) == true) goto L6;
        return null;
    L6:
        String r4 = (String) r3;
        FieldInfo r5 = this.classInfo.b(r4);
        if (r5 == null) goto L11;
        return r5.g(this);
    L11:
        if (this.classInfo.d() == false) goto L14;
        r4 = r4.toLowerCase();
    L14:
        return this.unknownFields.get(r4);
    }

    public final ClassInfo getClassInfo() {
        return this.classInfo;
    }

    public final Map<String, Object> getUnknownKeys() {
        return this.unknownFields;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object r3, Object r4) {
        return put((String) r3, r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends String, ?> r3) {
        Iterator<Map.Entry<? extends String, ?>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<? extends String, ?> r5 = r4.next();
        set(r5.getKey(), r5.getValue());
        goto L4
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object r3) {
        if ((r3 instanceof String) == true) goto L6;
        return null;
    L6:
        String r4 = (String) r3;
        if (this.classInfo.b(r4) != null) goto L14;
        if (this.classInfo.d() == false) goto L12;
        r4 = r4.toLowerCase();
    L12:
        return this.unknownFields.remove(r4);
    L14:
        throw new UnsupportedOperationException();
    }

    public GenericData set(String r3, Object r4) {
        FieldInfo r5 = this.classInfo.b(r3);
        if (r5 == null) goto L7;
        r5.m(this, r4);
        return this;
    L7:
        if (this.classInfo.d() == false) goto L9;
        r3 = r3.toLowerCase();
    L9:
        this.unknownFields.put(r3, r4);
        return this;
    }

    public final void setUnknownKeys(Map<String, Object> r3) {
        this.unknownFields = r3;
    }

    public GenericData(EnumSet r3) {
        this.unknownFields = ArrayMap.c();
        this.classInfo = ClassInfo.g(getClass(), r3.contains(Flags.f35583a));
    }

    @Override // java.util.AbstractMap
    public GenericData clone() {
        GenericData r3 = (GenericData) super.clone();     // Catch: CloneNotSupportedException -> L4
        Data.b(this, r3);     // Catch: CloneNotSupportedException -> L4
        r3.unknownFields = (Map) Data.a(this.unknownFields);     // Catch: CloneNotSupportedException -> L4
        return r3;
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    public final Object put(String r3, Object r4) {
        FieldInfo r5 = this.classInfo.b(r3);
        if (r5 == null) goto L7;
        Object r6 = r5.g(this);
        r5.m(this, r4);
        return r6;
    L7:
        if (this.classInfo.d() == false) goto L10;
        r3 = r3.toLowerCase();
    L10:
        return this.unknownFields.put(r3, r4);
    }
}
