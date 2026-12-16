package dagger.internal;

import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class DaggerCollections {
    private static int a(int r3) {
        if (r3 >= 3) goto L7;
        return r3 + 1;
    L7:
        if (r3 < 1073741824) goto L9;
        return Integer.MAX_VALUE;
    L9:
        return (int) ((r3 / 0.75f) + 1.0f);
    }

    static HashSet b(int r3) {
        return new HashSet(a(r3));
    }

    public static LinkedHashMap c(int r3) {
        return new LinkedHashMap(a(r3));
    }
}
