package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class ReflectKotlinClassFinderKt {
    public static final /* synthetic */ String a(ClassId r3) {
        return b(r3);
    }

    private static final String b(ClassId r7) {
        String r3 = r7.i().b();
        Intrinsics.g(r3, "relativeClassName.asString()");
        String r4 = StringsKt.T(r3, '.', '$', false, 4, null);
        if (r7.h().d() == false) goto L6;
        return r4;
    L6:
        return r7.h() + '.' + r4;
    }
}
