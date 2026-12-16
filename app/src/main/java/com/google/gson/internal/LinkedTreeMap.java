package com.google.gson.internal;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = null;
    private final boolean allowNullValues;
    private final Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.EntrySet entrySet;
    final Node<K, V> header;
    private LinkedTreeMap<K, V>.KeySet keySet;
    int modCount;
    Node<K, V> root;
    int size;

    class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        final /* synthetic */ LinkedTreeMap this$0;

        EntrySet(LinkedTreeMap r3) {
            this.this$0 = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            if ((r3 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            if (this.this$0.findByEntry((Map.Entry) r3) == null) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new AnonymousClass1(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            if ((r3 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            Node<K, V> r4 = this.this$0.findByEntry((Map.Entry) r3);
            if (r4 != null) goto L8;
            return false;
        L8:
            this.this$0.removeInternal(r4, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size;
        }
    }

    final class KeySet extends AbstractSet<K> {
        final /* synthetic */ LinkedTreeMap this$0;

        KeySet(LinkedTreeMap r3) {
            this.this$0 = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            return this.this$0.containsKey(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new AnonymousClass1(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            if (this.this$0.removeInternalByKey(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size;
        }
    }

    private abstract class LinkedTreeMapIterator<T> implements Iterator<T> {
        int expectedModCount;
        Node<K, V> lastReturned;
        Node<K, V> next;
        final /* synthetic */ LinkedTreeMap this$0;

        LinkedTreeMapIterator(LinkedTreeMap r3) {
            this.this$0 = r3;
            this.next = r3.header.next;
            this.lastReturned = null;
            this.expectedModCount = r3.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.next == this.this$0.header) goto L6;
            return true;
        L6:
            return false;
        }

        final Node<K, V> nextNode() {
            Node<K, V> r3 = this.next;
            LinkedTreeMap r4 = this.this$0;
            if (r3 == r4.header) goto L11;
            if (r4.modCount != this.expectedModCount) goto L9;
            this.next = r3.next;
            this.lastReturned = r3;
            return r3;
        L9:
            throw new ConcurrentModificationException();
        L11:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node<K, V> r3 = this.lastReturned;
            if (r3 == null) goto L7;
            this.this$0.removeInternal(r3, true);
            this.lastReturned = null;
            this.expectedModCount = this.this$0.modCount;
            return;
        L7:
            throw new IllegalStateException();
        }
    }

    static final class Node<K, V> implements Map.Entry<K, V> {
        final boolean allowNullValue;
        int height;
        final K key;
        Node<K, V> left;
        Node<K, V> next;
        Node<K, V> parent;
        Node<K, V> prev;
        Node<K, V> right;
        V value;

        Node(boolean r3) {
            this.key = null;
            this.allowNullValue = r3;
            this.prev = this;
            this.next = this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L20;
            Map.Entry r5 = (Map.Entry) r4;
            K r3 = this.key;
            if (r3 != null) goto L10;
            if (r5.getKey() != null) goto L20;
        L11:
            V r6 = this.value;
            if (r6 != null) goto L17;
            if (r5.getValue() != null) goto L20;
            return true;
        L17:
            if (r6.equals(r5.getValue()) == false) goto L20;
            return true;
        L10:
            if (r3.equals(r5.getKey()) == true) goto L11;
        L20:
            return false;
        }

        public Node<K, V> first() {
            Node<K, V> r3 = this.left;
            Node<K, V> r4 = this;
        L3:
            if (r3 == null) goto L5;
            r4 = r3;
            r3 = r3.left;
            goto L3
        L5:
            return r4;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K r3 = this.key;
            int r4 = 0;
            if (r3 != null) goto L5;
            int r5 = 0;
        L6:
            V r6 = this.value;
            if (r6 == null) goto L11;
            r4 = r6.hashCode();
        L11:
            return r5 ^ r4;
        L5:
            r5 = r3.hashCode();
            goto L6
        }

        public Node<K, V> last() {
            Node<K, V> r3 = this.right;
            Node<K, V> r4 = this;
        L3:
            if (r3 == null) goto L5;
            r4 = r3;
            r3 = r3.right;
            goto L3
        L5:
            return r4;
        }

        @Override // java.util.Map.Entry
        public V setValue(V r3) {
            if (r3 == null) goto L4;
        L8:
            V r4 = this.value;
            this.value = r3;
            return r4;
        L4:
            if (this.allowNullValue == true) goto L8;
            throw new NullPointerException("value == null");
        }

        public String toString() {
            return this.key + "=" + this.value;
        }

        Node(boolean r3, Node<K, V> r4, K r5, Node<K, V> r6, Node<K, V> r7) {
            this.parent = r4;
            this.key = r5;
            this.allowNullValue = r3;
            this.height = 1;
            this.next = r6;
            this.prev = r7;
            r7.next = this;
            r6.prev = this;
        }
    }

    static {
        NATURAL_ORDER = new AnonymousClass1();
    }

    public LinkedTreeMap() {
        this(NATURAL_ORDER, true);
    }

    private static boolean equal(Object r3, Object r4) {
        return Objects.equals(r3, r4);
    }

    private void readObject(ObjectInputStream r3) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private void rebalance(Node<K, V> r8, boolean r9) {
    L2:
        if (r8 == null) goto L52;
        Node<K, V> r3 = r8.left;
        Node<K, V> r4 = r8.right;
        int r5 = 0;
        if (r3 == null) goto L6;
        int r6 = r3.height;
    L7:
        if (r4 == null) goto L9;
        int r7 = r4.height;
    L10:
        int r10 = r6 - r7;
        if (r10 != (-2)) goto L28;
        Node<K, V> r11 = r4.left;
        Node<K, V> r12 = r4.right;
        if (r12 == null) goto L15;
        int r13 = r12.height;
    L16:
        if (r11 == null) goto L18;
        r5 = r11.height;
    L18:
        int r14 = r5 - r13;
        if (r14 == (-1)) goto L24;
        if (r14 != 0) goto L23;
        if (r9 == false) goto L24;
    L23:
        rotateRight(r4);
        rotateLeft(r8);
    L25:
        if (r9 == false) goto L51;
        return;
    L51:
        r8 = r8.parent;
    L24:
        rotateLeft(r8);
        goto L25
    L15:
        r13 = 0;
        goto L16
    L28:
        if (r10 != 2) goto L44;
        Node<K, V> r15 = r3.left;
        Node<K, V> r16 = r3.right;
        if (r16 == null) goto L32;
        int r17 = r16.height;
    L33:
        if (r15 == null) goto L35;
        r5 = r15.height;
    L35:
        int r18 = r5 - r17;
        if (r18 == 1) goto L41;
        if (r18 != 0) goto L40;
        if (r9 == false) goto L41;
    L40:
        rotateLeft(r3);
        rotateRight(r8);
    L42:
        if (r9 == false) goto L51;
        return;
    L41:
        rotateRight(r8);
        goto L42
    L32:
        r17 = 0;
        goto L33
    L44:
        if (r10 != 0) goto L48;
        r8.height = r6 + 1;
        if (r9 == false) goto L51;
        return;
    L48:
        r8.height = Math.max(r6, r7) + 1;
        if (r9 == true) goto L51;
        return;
    L9:
        r7 = 0;
        goto L10
    L6:
        r6 = 0;
        goto L7
    }

    private void replaceInParent(Node<K, V> r3, Node<K, V> r4) {
        Node<K, V> r5 = r3.parent;
        r3.parent = null;
        if (r4 == null) goto L5;
        r4.parent = r5;
    L5:
        if (r5 != null) goto L7;
        this.root = r4;
        return;
    L7:
        if (r5.left != r3) goto L10;
        r5.left = r4;
        return;
    L10:
        r5.right = r4;
    }

    private void rotateLeft(Node<K, V> r6) {
        Node<K, V> r3 = r6.left;
        Node<K, V> r4 = r6.right;
        Node<K, V> r5 = r4.left;
        Node<K, V> r7 = r4.right;
        r6.right = r5;
        if (r5 == null) goto L5;
        r5.parent = r6;
    L5:
        replaceInParent(r6, r4);
        r4.left = r6;
        r6.parent = r4;
        int r8 = 0;
        if (r3 == null) goto L8;
        int r9 = r3.height;
    L9:
        if (r5 == null) goto L11;
        int r10 = r5.height;
    L12:
        int r11 = Math.max(r9, r10) + 1;
        r6.height = r11;
        if (r7 == null) goto L15;
        r8 = r7.height;
    L15:
        r4.height = Math.max(r11, r8) + 1;
        return;
    L11:
        r10 = 0;
        goto L12
    L8:
        r9 = 0;
        goto L9
    }

    private void rotateRight(Node<K, V> r6) {
        Node<K, V> r3 = r6.left;
        Node<K, V> r4 = r6.right;
        Node<K, V> r5 = r3.left;
        Node<K, V> r7 = r3.right;
        r6.left = r7;
        if (r7 == null) goto L5;
        r7.parent = r6;
    L5:
        replaceInParent(r6, r3);
        r3.right = r6;
        r6.parent = r3;
        int r8 = 0;
        if (r4 == null) goto L8;
        int r9 = r4.height;
    L9:
        if (r7 == null) goto L11;
        int r10 = r7.height;
    L12:
        int r11 = Math.max(r9, r10) + 1;
        r6.height = r11;
        if (r5 == null) goto L15;
        r8 = r5.height;
    L15:
        r3.height = Math.max(r11, r8) + 1;
        return;
    L11:
        r10 = 0;
        goto L12
    L8:
        r9 = 0;
        goto L9
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        Node<K, V> r3 = this.header;
        r3.prev = r3;
        r3.next = r3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r3) {
        if (findByObject(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.EntrySet r3 = this.entrySet;
        if (r3 != null) goto L6;
        LinkedTreeMap<K, V>.EntrySet r4 = new EntrySet(this);
        this.entrySet = r4;
        return r4;
    L6:
        return r3;
    }

    Node<K, V> find(K r12, boolean r13) {
        Comparator<? super K> r3 = this.comparator;
        Node<K, V> r4 = this.root;
        if (r4 != null) goto L5;
        int r5 = 0;
    L17:
        Node<K, V> r7 = r4;
        if (r13 == true) goto L22;
        return null;
    L22:
        Node<K, V> r9 = this.header;
        if (r7 == null) goto L25;
        Node<K, V> r6 = new Node(this.allowNullValues, r7, r12, r9, r9.prev);
        if (r5 >= 0) goto L35;
        r7.left = r6;
    L36:
        rebalance(r7, true);
    L37:
        this.size++;
        this.modCount++;
        return r6;
    L35:
        r7.right = r6;
        goto L36
    L25:
        if (r3 == NATURAL_ORDER) goto L27;
    L31:
        r6 = new Node(this.allowNullValues, r7, r12, r9, r9.prev);
        this.root = r6;
        goto L37
    L27:
        if ((r12 instanceof Comparable) == true) goto L31;
        throw new ClassCastException(r12.getClass().getName() + " is not Comparable");
    L5:
        if (r3 != NATURAL_ORDER) goto L7;
        Comparable r8 = (Comparable) r12;
    L8:
        if (r8 == null) goto L10;
        r5 = r8.compareTo(r4.key);
    L11:
        if (r5 == 0) goto L12;
        if (r5 >= 0) goto L15;
        Node<K, V> r10 = r4.left;
    L16:
        if (r10 == null) goto L17;
        r4 = r10;
        goto L8
    L15:
        r10 = r4.right;
        goto L16
    L12:
        return r4;
    L10:
        r5 = r3.compare(r12, r4.key);
        goto L11
    L7:
        r8 = null;
        goto L8
    }

    Node<K, V> findByEntry(Map.Entry<?, ?> r3) {
        Node<K, V> r4 = findByObject(r3.getKey());
        if (r4 != null) goto L5;
        return null;
    L5:
        if (equal(r4.value, r3.getValue()) == false) goto L9;
        return r4;
    L9:
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    Node<K, V> findByObject(Object r3) {
        if (r3 != 0) goto L9;
    L7:
        return null;
    L9:
        return find(r3, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object r3) {
        Node<K, V> r4 = findByObject(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.KeySet r3 = this.keySet;
        if (r3 != null) goto L6;
        LinkedTreeMap<K, V>.KeySet r4 = new KeySet(this);
        this.keySet = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    public V put(K r3, V r4) {
        if (r3 == null) goto L12;
        if (r4 == null) goto L5;
    L9:
        Node<K, V> r5 = find(r3, true);
        V r6 = r5.value;
        r5.value = r4;
        return r6;
    L5:
        if (this.allowNullValues == true) goto L9;
        throw new NullPointerException("value == null");
    L12:
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object r3) {
        Node<K, V> r4 = removeInternalByKey(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.value;
    }

    void removeInternal(Node<K, V> r6, boolean r7) {
        if (r7 == false) goto L4;
        Node<K, V> r8 = r6.prev;
        r8.next = r6.next;
        r6.next.prev = r8;
    L4:
        Node<K, V> r9 = r6.left;
        Node<K, V> r3 = r6.right;
        Node<K, V> r4 = r6.parent;
        int r5 = 0;
        if (r9 == null) goto L20;
        if (r3 == null) goto L20;
        if (r9.height <= r3.height) goto L10;
        Node<K, V> r10 = r9.last();
    L11:
        removeInternal(r10, false);
        Node<K, V> r11 = r6.left;
        if (r11 == null) goto L14;
        int r12 = r11.height;
        r10.left = r11;
        r11.parent = r10;
        r6.left = null;
    L15:
        Node<K, V> r13 = r6.right;
        if (r13 == null) goto L18;
        r5 = r13.height;
        r10.right = r13;
        r13.parent = r10;
        r6.right = null;
    L18:
        r10.height = Math.max(r12, r5) + 1;
        replaceInParent(r6, r10);
        return;
    L14:
        r12 = 0;
        goto L15
    L10:
        r10 = r3.first();
    L20:
        if (r9 == null) goto L22;
        replaceInParent(r6, r9);
        r6.left = null;
    L25:
        rebalance(r4, false);
        this.size--;
        this.modCount++;
        return;
    L22:
        if (r3 == null) goto L24;
        replaceInParent(r6, r3);
        r6.right = null;
        goto L25
    L24:
        replaceInParent(r6, null);
        goto L25
    }

    Node<K, V> removeInternalByKey(Object r3) {
        Node<K, V> r4 = findByObject(r3);
        if (r4 == null) goto L5;
        removeInternal(r4, true);
    L5:
        return r4;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedTreeMap(boolean r3) {
        this(NATURAL_ORDER, r3);
    }

    public LinkedTreeMap(Comparator<? super K> r3, boolean r4) {
        this.size = 0;
        this.modCount = 0;
        if (r3 != null) goto L6;
        r3 = NATURAL_ORDER;
    L6:
        this.comparator = r3;
        this.allowNullValues = r4;
        this.header = new Node(r4);
    }
}
