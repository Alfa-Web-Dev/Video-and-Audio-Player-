package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class TypeCapabilitiesKt {
    public static final CustomTypeParameter a(KotlinType r3) {
        Intrinsics.h(r3, "<this>");
        Object r4 = r3.K0();
        if ((r4 instanceof CustomTypeParameter) == false) goto L5;
        CustomTypeParameter r5 = (CustomTypeParameter) r4;
    L6:
        if (r5 != null) goto L8;
    L10:
        return null;
    L8:
        if (r5.C0() == false) goto L10;
        return r5;
    L5:
        r5 = null;
        goto L6
    }

    public static final boolean b(KotlinType r3) {
        Intrinsics.h(r3, "<this>");
        Object r4 = r3.K0();
        if ((r4 instanceof CustomTypeParameter) == false) goto L5;
        CustomTypeParameter r5 = (CustomTypeParameter) r4;
    L6:
        if (r5 != null) goto L8;
        return false;
    L8:
        return r5.C0();
    L5:
        r5 = null;
        goto L6
    }
}
