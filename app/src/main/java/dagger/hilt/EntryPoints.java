package dagger.hilt;

import dagger.hilt.internal.GeneratedComponent;
import dagger.hilt.internal.GeneratedComponentManager;
import dagger.hilt.internal.Preconditions;
import dagger.hilt.internal.TestSingletonComponent;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes6.dex */
public final class EntryPoints {
    public static Object a(Object r3, Class r4) {
        if ((r3 instanceof GeneratedComponent) == false) goto L10;
        if ((r3 instanceof TestSingletonComponent) == false) goto L8;
        Preconditions.c(!b(r4, "dagger.hilt.android.EarlyEntryPoint"), "Interface, %s, annotated with @EarlyEntryPoint should be called with EarlyEntryPoints.get() rather than EntryPoints.get()", new Object[]{r4.getCanonicalName()});
    L8:
        return r4.cast(r3);
    L10:
        if ((r3 instanceof GeneratedComponentManager) == false) goto L14;
        return a(((GeneratedComponentManager) r3).g3(), r4);
    L14:
        throw new IllegalStateException(String.format("Given component holder %s does not implement %s or %s", new Object[]{r3.getClass(), GeneratedComponent.class, GeneratedComponentManager.class}));
    }

    private static boolean b(Class r4, String r5) {
        Annotation[] r6 = r4.getAnnotations();
        int r3 = r6.length;
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L9;
        if (r6[r7].annotationType().getCanonicalName().contentEquals(r5) == true) goto L6;
        r7 = r7 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }
}
