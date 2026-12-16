package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class ModuleDependenciesImpl implements ModuleDependencies {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f87649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f87650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f87651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f87652d;

    public ModuleDependenciesImpl(List r3, Set r4, List r5, Set r6) {
        Intrinsics.h(r3, "allDependencies");
        Intrinsics.h(r4, "modulesWhoseInternalsAreVisible");
        Intrinsics.h(r5, "directExpectedByDependencies");
        Intrinsics.h(r6, "allExpectedByDependencies");
        this.f87649a = r3;
        this.f87650b = r4;
        this.f87651c = r5;
        this.f87652d = r6;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependencies
    public List a() {
        return this.f87651c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependencies
    public Set b() {
        return this.f87650b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependencies
    public List c() {
        return this.f87649a;
    }
}
