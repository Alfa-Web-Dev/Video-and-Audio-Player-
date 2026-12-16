package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingMap<K, V> extends ForwardingObject implements Map<K, V> {

    protected abstract class StandardEntrySet extends Maps.EntrySet<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ForwardingMap f36347a;

        @Override // com.google.common.collect.Maps.EntrySet
        Map e() {
            return this.f36347a;
        }
    }

    protected class StandardKeySet extends Maps.KeySet<K, V> {
    }

    protected class StandardValues extends Maps.Values<K, V> {
    }

    protected ForwardingMap() {
    }

    public void clear() {
        delegate().clear();
    }

    public boolean containsKey(Object r3) {
        return delegate().containsKey(r3);
    }

    public boolean containsValue(Object r3) {
        return delegate().containsValue(r3);
    }

    @Override // com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.ForwardingObject
    protected abstract Map delegate();

    public Set entrySet() {
        return delegate().entrySet();
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L4;
        return true;
    L4:
        if (delegate().equals(r3) == true) goto L10;
        return false;
    L10:
        return true;
    }

    public Object get(Object r3) {
        return delegate().get(r3);
    }

    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Set keySet() {
        return delegate().keySet();
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public V put(@ParametricNullness K r3, @ParametricNullness V r4) {
        return (V) delegate().put(r3, r4);
    }

    public void putAll(Map<? extends K, ? extends V> r3) {
        delegate().putAll(r3);
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object r3) {
        return (V) delegate().remove(r3);
    }

    public int size() {
        return delegate().size();
    }

    protected void standardClear() {
        Iterators.e(entrySet().iterator());
    }

    protected boolean standardContainsKey(@CheckForNull Object r3) {
        return Maps.o(this, r3);
    }

    protected boolean standardContainsValue(@CheckForNull Object r3) {
        return Maps.p(this, r3);
    }

    protected boolean standardEquals(@CheckForNull Object r3) {
        return Maps.q(this, r3);
    }

    protected int standardHashCode() {
        return Sets.f(entrySet());
    }

    protected boolean standardIsEmpty() {
        return !entrySet().iterator().hasNext();
    }

    protected void standardPutAll(Map<? extends K, ? extends V> r3) {
        Maps.H(this, r3);
    }

    @CheckForNull
    protected V standardRemove(@CheckForNull Object r4) {
        Iterator r3 = entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Map.Entry r5 = (Map.Entry) r3.next();
        if (Objects.a(r5.getKey(), r4) == false) goto L4;
        V r6 = (V) r5.getValue();
        r3.remove();
        return r6;
    L9:
        return null;
    }

    protected String standardToString() {
        return Maps.P(this);
    }

    public Collection<V> values() {
        return delegate().values();
    }
}
