package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class PossiblyInnerType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassifierDescriptorWithTypeParameters f87408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f87409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PossiblyInnerType f87410c;

    public PossiblyInnerType(ClassifierDescriptorWithTypeParameters r3, List r4, PossiblyInnerType r5) {
        Intrinsics.h(r3, "classifierDescriptor");
        Intrinsics.h(r4, "arguments");
        this.f87408a = r3;
        this.f87409b = r4;
        this.f87410c = r5;
    }

    public final List a() {
        return this.f87409b;
    }

    public final ClassifierDescriptorWithTypeParameters b() {
        return this.f87408a;
    }

    public final PossiblyInnerType c() {
        return this.f87410c;
    }
}
