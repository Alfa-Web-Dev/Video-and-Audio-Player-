package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public /* synthetic */ class JavaClassFinder$$Util {
    public static /* synthetic */ JavaPackage a(JavaClassFinder r3, FqName r4, boolean r5, int r6, Object r7) {
        if (r7 != null) goto L9;
        if ((r6 & 2) == 0) goto L7;
        r5 = true;
    L7:
        return r3.c(r4, r5);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findPackage");
    }
}
