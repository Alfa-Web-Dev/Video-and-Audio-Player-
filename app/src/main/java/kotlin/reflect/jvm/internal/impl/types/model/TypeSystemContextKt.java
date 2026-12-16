package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes7.dex */
public final class TypeSystemContextKt {

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f90526a = null;

        static {
            int[] r3 = new int[Variance.values().length];
            r3[Variance.f90370e.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r3[Variance.f90371f.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r3[Variance.f90372g.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            f90526a = r3;
        }
    }

    public static final TypeVariance a(Variance r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = WhenMappings.f90526a[r3.ordinal()];
        if (r4 == 1) goto L15;
        if (r4 == 2) goto L13;
        if (r4 != 3) goto L11;
        return TypeVariance.f90528c;
    L11:
        throw new NoWhenBranchMatchedException();
    L13:
        return TypeVariance.f90527b;
    L15:
        return TypeVariance.f90529d;
    }
}
