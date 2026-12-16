package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.CallableId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
public final class SuspendFunctionTypeUtilKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FqName f90018a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CallableId f90019b = null;

    static {
        f90018a = new FqName("kotlin.suspend");
        FqName r3 = StandardNames.f87151v;
        Name r4 = Name.i("suspend");
        Intrinsics.g(r4, "identifier(\"suspend\")");
        f90019b = new CallableId(r3, r4);
    }
}
