package io.ktor.util;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\b\u0006\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\b\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b*\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b*\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u001d\u0010\u001a\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u0015J\u001d\u0010\u001b\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u0015J\u0018\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u0012J\u001d\u0010\u001d\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u0015J\u000f\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010 H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010&H\u0096\u0002¢\u0006\u0004\b(\u0010\u0012J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R%\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\b\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R%\u0010\b\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\b\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010/R\u001a\u00104\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010%¨\u00065"}, d2 = {"Lio/ktor/util/DelegatingMutableSet;", "From", "To", "", "delegate", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "convertTo", "convert", "<init>", "(Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "e", "(Ljava/util/Collection;)Ljava/util/Collection;", "f", "element", "", "add", "(Ljava/lang/Object;)Z", "elements", "addAll", "(Ljava/util/Collection;)Z", "", "clear", "()V", "remove", "removeAll", "retainAll", "contains", "containsAll", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "", "hashCode", "()I", "", "other", "equals", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/util/Set;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "c", "d", "I", "g", "size", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class DelegatingMutableSet<From, To> implements Set<To>, KMutableSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f83882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f83883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f83884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f83885d;

    /* JADX INFO: renamed from: io.ktor.util.DelegatingMutableSet$iterator$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010)\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00018\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"io/ktor/util/DelegatingMutableSet$iterator$1", "", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "remove", "()V", "a", "Ljava/util/Iterator;", "getDelegateIterator", "()Ljava/util/Iterator;", "delegateIterator", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<To>, KMutableIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f83886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DelegatingMutableSet f83887b;

        AnonymousClass1(DelegatingMutableSet r3) {
            this.f83887b = r3;
            this.f83886a = DelegatingMutableSet.d(r3).iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83886a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return DelegatingMutableSet.a(this.f83887b).invoke(this.f83886a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f83886a.remove();
        }
    }

    public DelegatingMutableSet(Set r3, Function1 r4, Function1 r5) {
        Intrinsics.h(r3, "delegate");
        Intrinsics.h(r4, "convertTo");
        Intrinsics.h(r5, "convert");
        this.f83882a = r3;
        this.f83883b = r4;
        this.f83884c = r5;
        this.f83885d = r3.size();
    }

    public static final /* synthetic */ Function1 a(DelegatingMutableSet r3) {
        return r3.f83883b;
    }

    public static final /* synthetic */ Set d(DelegatingMutableSet r3) {
        return r3.f83882a;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object r3) {
        return this.f83882a.add(this.f83884c.invoke(r3));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection r3) {
        Intrinsics.h(r3, "elements");
        return this.f83882a.addAll(e(r3));
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f83882a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object r3) {
        return this.f83882a.contains(this.f83884c.invoke(r3));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection r3) {
        Intrinsics.h(r3, "elements");
        return this.f83882a.containsAll(e(r3));
    }

    public Collection e(Collection r4) {
        Intrinsics.h(r4, "<this>");
        Collection r5 = r4;
        ArrayList r3 = new ArrayList(kotlin.collections.CollectionsKt.y(r5, 10));
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Object r7 = r6.next();
        r3.add(this.f83884c.invoke(r7));
        goto L4
    L6:
        return r3;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(Object r4) {
        if (r4 != null) goto L5;
    L13:
        return false;
    L5:
        if ((r4 instanceof Set) == false) goto L13;
        Collection<?> r3 = f(this.f83882a);
        if (((Set) r4).containsAll(r3) == false) goto L13;
        if (r3.containsAll((Collection) r4) == false) goto L13;
        return true;
    }

    public Collection f(Collection r4) {
        Intrinsics.h(r4, "<this>");
        Collection r5 = r4;
        ArrayList r3 = new ArrayList(kotlin.collections.CollectionsKt.y(r5, 10));
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Object r7 = r6.next();
        r3.add(this.f83883b.invoke(r7));
        goto L4
    L6:
        return r3;
    }

    public int g() {
        return this.f83885d;
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return this.f83882a.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f83882a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new AnonymousClass1(this);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object r3) {
        return this.f83882a.remove(this.f83884c.invoke(r3));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection r3) {
        Intrinsics.h(r3, "elements");
        return this.f83882a.removeAll(e(r3));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection r3) {
        Intrinsics.h(r3, "elements");
        return this.f83882a.retainAll(e(r3));
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return g();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.a(this);
    }

    public String toString() {
        return f(this.f83882a).toString();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] r3) {
        Intrinsics.h(r3, "array");
        return CollectionToArray.b(this, r3);
    }
}
