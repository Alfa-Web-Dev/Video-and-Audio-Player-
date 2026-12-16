package dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class SetFactory<T> implements Factory<Set<T>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Factory f81615c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f81616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f81617b;

    /* JADX INFO: renamed from: dagger.internal.SetFactory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder<T> {
        static {
        }
    }

    static {
        f81615c = InstanceFactory.a(Collections.EMPTY_SET);
    }

    public Set a() {
        int r3 = this.f81616a.size();
        ArrayList r4 = new ArrayList(this.f81617b.size());
        int r5 = this.f81617b.size();
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r7 >= r5) goto L5;
        Collection r8 = (Collection) ((Provider) this.f81617b.get(r7)).get();
        r3 = r3 + r8.size();
        r4.add(r8);
        r7 = r7 + 1;
        goto L3
    L5:
        HashSet r9 = DaggerCollections.b(r3);
        int r10 = this.f81616a.size();
        int r11 = 0;
    L6:
        if (r11 >= r10) goto L8;
        r9.add(Preconditions.b(((Provider) this.f81616a.get(r11)).get()));
        r11 = r11 + 1;
        goto L6
    L8:
        int r12 = r4.size();
    L9:
        if (r6 >= r12) goto L16;
        Iterator r13 = ((Collection) r4.get(r6)).iterator();
    L12:
        if (r13.hasNext() == false) goto L14;
        r9.add(Preconditions.b(r13.next()));
        goto L12
    L14:
        r6 = r6 + 1;
        goto L9
    L16:
        return Collections.unmodifiableSet(r9);
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }
}
