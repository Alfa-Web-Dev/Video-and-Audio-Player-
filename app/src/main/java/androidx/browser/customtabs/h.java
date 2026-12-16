package androidx.browser.customtabs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class h {
    public static /* synthetic */ List a(Object[] r4) {
        ArrayList r3 = new ArrayList(r4.length);
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L6;
        Object r7 = r4[r6];
        Objects.requireNonNull(r7);
        r3.add(r7);
        r6 = r6 + 1;
        goto L3
    L6:
        return Collections.unmodifiableList(r3);
    }
}
