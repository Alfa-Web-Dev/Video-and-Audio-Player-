package kotlin.reflect.full;

import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

/* JADX INFO: loaded from: classes7.dex */
class KClasses$$Lambda$0 implements DFS.Neighbors {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final KClasses$$Lambda$0 f86782a = null;

    static {
        f86782a = new KClasses$$Lambda$0();
    }

    public KClasses$$Lambda$0() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
    public Iterable a(Object r3) {
        return KClasses.b((KType) r3);
    }
}
