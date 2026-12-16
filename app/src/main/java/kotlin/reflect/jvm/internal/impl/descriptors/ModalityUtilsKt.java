package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class ModalityUtilsKt {
    public static final boolean a(ClassDescriptor r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.g() == Modality.f87386b) goto L5;
        return false;
    L5:
        if (r3.getKind() == ClassKind.f87354d) goto L10;
        return true;
    L10:
        return false;
    }
}
