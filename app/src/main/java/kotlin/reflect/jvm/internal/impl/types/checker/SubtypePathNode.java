package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
final class SubtypePathNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KotlinType f90410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SubtypePathNode f90411b;

    public SubtypePathNode(KotlinType r3, SubtypePathNode r4) {
        Intrinsics.h(r3, "type");
        this.f90410a = r3;
        this.f90411b = r4;
    }

    public final SubtypePathNode a() {
        return this.f90411b;
    }

    public final KotlinType b() {
        return this.f90410a;
    }
}
