package kotlin.reflect.jvm.internal.impl.load.java.structure;

import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class JavaTypesKt {
    public static final boolean a(JavaType r3) {
        if ((r3 instanceof JavaWildcardType) == false) goto L5;
        JavaWildcardType r4 = (JavaWildcardType) r3;
    L7:
        if (r4 != null) goto L9;
    L14:
        return false;
    L9:
        if (r4.r() == null) goto L14;
        if (r4.N() == true) goto L14;
        return true;
    L5:
        r4 = null;
        goto L7
    }
}
