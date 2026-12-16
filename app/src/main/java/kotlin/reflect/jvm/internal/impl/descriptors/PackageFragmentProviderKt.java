package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public final class PackageFragmentProviderKt {
    public static final void a(PackageFragmentProvider r3, FqName r4, Collection r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "fqName");
        Intrinsics.h(r5, "packageFragments");
        if ((r3 instanceof PackageFragmentProviderOptimized) == false) goto L6;
        ((PackageFragmentProviderOptimized) r3).b(r4, r5);
        return;
    L6:
        r5.addAll(r3.a(r4));
    }

    public static final boolean b(PackageFragmentProvider r3, FqName r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "fqName");
        if ((r3 instanceof PackageFragmentProviderOptimized) == false) goto L7;
        return ((PackageFragmentProviderOptimized) r3).c(r4);
    L7:
        return c(r3, r4).isEmpty();
    }

    public static final List c(PackageFragmentProvider r3, FqName r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "fqName");
        ArrayList r5 = new ArrayList();
        a(r3, r4, r5);
        return r5;
    }
}
