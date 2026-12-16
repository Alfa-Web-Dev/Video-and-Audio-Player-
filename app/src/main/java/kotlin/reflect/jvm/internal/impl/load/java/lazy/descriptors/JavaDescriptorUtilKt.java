package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaDescriptorUtilKt {
    public static final boolean a(PropertyDescriptor r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.getGetter() != null) goto L6;
        return true;
    L6:
        return false;
    }
}
