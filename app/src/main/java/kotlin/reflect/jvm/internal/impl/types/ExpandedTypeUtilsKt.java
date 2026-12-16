package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class ExpandedTypeUtilsKt {
    public static final KotlinTypeMarker a(TypeSystemCommonBackendContext r3, KotlinTypeMarker r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "inlineClassType");
        return b(r3, r4, new HashSet());
    }

    private static final KotlinTypeMarker b(TypeSystemCommonBackendContext r3, KotlinTypeMarker r4, HashSet r5) {
        TypeConstructorMarker r6 = r3.D(r4);
        if (r5.add(r6) == true) goto L5;
        return null;
    L5:
        TypeParameterMarker r7 = r3.X(r6);
        if (r7 == null) goto L37;
        KotlinTypeMarker r8 = r3.y(r7);
        KotlinTypeMarker r9 = b(r3, r8, r5);
        if (r9 != null) goto L10;
        return null;
    L10:
        if (r3.c0(r3.D(r8)) == false) goto L12;
    L17:
        boolean r10 = true;
    L19:
        if ((r9 instanceof SimpleTypeMarker) == false) goto L28;
        if (r3.k0((SimpleTypeMarker) r9) == false) goto L28;
        if (r3.h0(r4) == false) goto L28;
        if (r10 == false) goto L28;
        return r3.R(r8);
    L28:
        if (r3.h0(r9) == false) goto L30;
    L34:
        return r9;
    L30:
        if (r3.A0(r4) == false) goto L34;
        return r3.R(r9);
    L12:
        if ((r8 instanceof SimpleTypeMarker) == true) goto L14;
    L16:
        r10 = false;
        goto L19
    L14:
        if (r3.k0((SimpleTypeMarker) r8) == false) goto L16;
    L37:
        if (r3.c0(r6) == false) goto L57;
        KotlinTypeMarker r11 = r3.w0(r4);
        if (r11 != null) goto L41;
        return null;
    L41:
        KotlinTypeMarker r12 = b(r3, r11, r5);
        if (r12 != null) goto L45;
        return null;
    L45:
        if (r3.h0(r4) == true) goto L48;
        return r12;
    L48:
        if (r3.h0(r12) == true) goto L57;
        if ((r12 instanceof SimpleTypeMarker) == false) goto L56;
        if (r3.k0((SimpleTypeMarker) r12) == true) goto L57;
    L56:
        return r3.R(r12);
    L57:
        return r4;
    }
}
