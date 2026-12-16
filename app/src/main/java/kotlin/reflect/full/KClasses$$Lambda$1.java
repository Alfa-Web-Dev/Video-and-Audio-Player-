package kotlin.reflect.full;

import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

/* JADX INFO: loaded from: classes7.dex */
class KClasses$$Lambda$1 implements DFS.Neighbors {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KProperty1 f86783a;

    @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
    public Iterable a(Object r3) {
        return KClasses.c(this.f86783a, (KClass) r3);
    }
}
