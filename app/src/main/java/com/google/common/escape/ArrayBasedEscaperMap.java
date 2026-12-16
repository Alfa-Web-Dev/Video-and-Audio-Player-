package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class ArrayBasedEscaperMap {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[][] f37251b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[][] f37252a;

    static {
        f37251b = (char[][]) Array.newInstance(Character.TYPE, new int[]{0, 0});
    }

    private ArrayBasedEscaperMap(char[][] r3) {
        this.f37252a = r3;
    }

    public static ArrayBasedEscaperMap a(Map r3) {
        return new ArrayBasedEscaperMap(b(r3));
    }

    static char[][] b(Map r4) {
        Preconditions.t(r4);
        if (r4.isEmpty() == true) goto L5;
        char[][] r3 = new char[((Character) Collections.max(r4.keySet())).charValue() + 1][];
        Iterator r5 = r4.keySet().iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        Character r6 = (Character) r5.next();
        r3[r6.charValue()] = ((String) r4.get(r6)).toCharArray();
        goto L8
    L10:
        return r3;
    L5:
        return f37251b;
    }

    char[][] c() {
        return this.f37252a;
    }
}
