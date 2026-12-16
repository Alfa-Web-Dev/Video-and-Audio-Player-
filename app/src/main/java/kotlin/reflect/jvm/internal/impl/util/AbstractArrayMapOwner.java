package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractArrayMapOwner<K, V> implements Iterable<V>, KMappedMarker {

    public static abstract class AbstractArrayMapAccessor<K, V, T extends V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final KClass f90544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f90545b;

        public AbstractArrayMapAccessor(KClass r3, int r4) {
            Intrinsics.h(r3, "key");
            this.f90544a = r3;
            this.f90545b = r4;
        }

        protected final Object a(AbstractArrayMapOwner r3) {
            Intrinsics.h(r3, "thisRef");
            return r3.d().get(this.f90545b);
        }
    }

    public AbstractArrayMapOwner() {
    }

    protected abstract ArrayMap d();

    protected abstract TypeRegistry e();

    public final boolean isEmpty() {
        if (d().d() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return d().iterator();
    }
}
