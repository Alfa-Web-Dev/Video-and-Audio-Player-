package androidx.webkit;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class o {
    public static /* synthetic */ Map a(Map.Entry[] r5) {
        HashMap r3 = new HashMap(r5.length);
        int r4 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L10;
        Map.Entry r7 = r5[r6];
        Object r8 = r7.getKey();
        Objects.requireNonNull(r8);
        Object r9 = r7.getValue();
        Objects.requireNonNull(r9);
        if (r3.put(r8, r9) != null) goto L8;
        r6 = r6 + 1;
        goto L3
    L8:
        throw new IllegalArgumentException("duplicate key: " + r8);
    L10:
        return Collections.unmodifiableMap(r3);
    }
}
