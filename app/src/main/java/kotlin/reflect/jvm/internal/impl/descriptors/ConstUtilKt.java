package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class ConstUtilKt {
    public static final boolean a(KotlinType r3) {
        Intrinsics.h(r3, "<this>");
        if (KotlinBuiltIns.s0(r3) == true) goto L7;
        if (UnsignedTypes.d(r3) == true) goto L7;
    L9:
        if (KotlinBuiltIns.v0(r3) == true) goto L15;
        return false;
    L15:
        return true;
    L7:
        if (TypeUtils.l(r3) == true) goto L9;
        return true;
    }
}
