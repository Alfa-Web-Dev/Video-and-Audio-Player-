package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class ModuleCapability<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f87391a;

    public ModuleCapability(String r3) {
        Intrinsics.h(r3, "name");
        this.f87391a = r3;
    }

    public String toString() {
        return this.f87391a;
    }
}
