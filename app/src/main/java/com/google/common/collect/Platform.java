package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Platform {
    static Object[] a(Object[] r3, int r4, int r5, Object[] r6) {
        return Arrays.copyOfRange(r3, r4, r5, r6.getClass());
    }

    static Object[] b(Object[] r3, int r4) {
        if (r3.length == 0) goto L7;
        r3 = Arrays.copyOf(r3, 0);
    L7:
        return Arrays.copyOf(r3, r4);
    }

    static Map c(int r3) {
        return CompactHashMap.y(r3);
    }

    static Set d(int r3) {
        return CompactHashSet.o(r3);
    }

    static Map e(int r3) {
        return CompactLinkedHashMap.e0(r3);
    }

    static Set f(int r3) {
        return CompactLinkedHashSet.R(r3);
    }

    static Set g() {
        return CompactHashSet.i();
    }

    static Map h() {
        return CompactHashMap.t();
    }

    static MapMaker i(MapMaker r3) {
        return r3.l();
    }
}
