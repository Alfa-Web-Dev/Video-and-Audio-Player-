package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;

/* JADX INFO: loaded from: classes7.dex */
public final class NullabilityAnnotationStatesImpl<T> implements NullabilityAnnotationStates<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f87985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LockBasedStorageManager f87986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MemoizedFunctionToNullable f87987d;

    public NullabilityAnnotationStatesImpl(Map r3) {
        Intrinsics.h(r3, "states");
        this.f87985b = r3;
        LockBasedStorageManager r4 = new LockBasedStorageManager("Java nullability annotation states");
        this.f87986c = r4;
        MemoizedFunctionToNullable r5 = r4.c(new NullabilityAnnotationStatesImpl$cache$1(this));
        Intrinsics.g(r5, "storageManager.createMem…cificFqname(states)\n    }");
        this.f87987d = r5;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.NullabilityAnnotationStates
    public Object a(FqName r3) {
        Intrinsics.h(r3, "fqName");
        return this.f87987d.invoke(r3);
    }

    public final Map b() {
        return this.f87985b;
    }
}
