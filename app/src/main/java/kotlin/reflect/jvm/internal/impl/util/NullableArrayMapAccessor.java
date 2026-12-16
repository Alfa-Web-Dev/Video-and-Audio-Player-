package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes7.dex */
public final class NullableArrayMapAccessor<K, V, T extends V> extends AbstractArrayMapOwner.AbstractArrayMapAccessor<K, V, T> implements ReadOnlyProperty<AbstractArrayMapOwner<K, V>, V> {
    public NullableArrayMapAccessor(KClass r3, int r4) {
        Intrinsics.h(r3, "key");
        super(r3, r4);
    }

    public Object b(AbstractArrayMapOwner r3, KProperty r4) {
        Intrinsics.h(r3, "thisRef");
        Intrinsics.h(r4, "property");
        return a(r3);
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public /* bridge */ /* synthetic */ Object getValue(Object r3, KProperty r4) {
        return b((AbstractArrayMapOwner) r3, r4);
    }
}
