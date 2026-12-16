package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public final class ConstUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConstUtil f87360a = null;

    static {
        f87360a = new ConstUtil();
    }

    private ConstUtil() {
    }

    public static final boolean a(KotlinType r3) {
        Intrinsics.h(r3, "type");
        return ConstUtilKt.a(r3);
    }
}
