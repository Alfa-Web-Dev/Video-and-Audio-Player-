package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public final class BuiltinSpecialPropertiesKt {
    public static final /* synthetic */ FqName a(FqName r3, String r4) {
        return c(r3, r4);
    }

    public static final /* synthetic */ FqName b(FqNameUnsafe r3, String r4) {
        return d(r3, r4);
    }

    private static final FqName c(FqName r3, String r4) {
        FqName r5 = r3.c(Name.i(r4));
        Intrinsics.g(r5, "child(Name.identifier(name))");
        return r5;
    }

    private static final FqName d(FqNameUnsafe r3, String r4) {
        FqName r5 = r3.c(Name.i(r4)).l();
        Intrinsics.g(r5, "child(Name.identifier(name)).toSafe()");
        return r5;
    }
}
