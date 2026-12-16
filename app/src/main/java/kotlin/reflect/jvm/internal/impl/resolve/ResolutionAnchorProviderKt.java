package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public final class ResolutionAnchorProviderKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ModuleCapability f89711a = null;

    static {
        f89711a = new ModuleCapability("ResolutionAnchorProvider");
    }

    public static final ModuleDescriptor a(ModuleDescriptor r3) {
        Intrinsics.h(r3, "<this>");
        ResolutionAnchorProvider r4 = (ResolutionAnchorProvider) r3.Q(f89711a);
        if (r4 != null) goto L5;
        return null;
    L5:
        return r4.a(r3);
    }
}
