package androidx.collection;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
class ArraySetJvmUtil {
    private ArraySetJvmUtil() {
    }

    static <T> T[] resizeForToArray(T[] r3, int r4) {
        if (r3.length >= r4) goto L7;
        return (T[]) ((Object[]) Array.newInstance(r3.getClass().getComponentType(), r4));
    L7:
        if (r3.length <= r4) goto L9;
        r3[r4] = null;
    L9:
        return r3;
    }
}
