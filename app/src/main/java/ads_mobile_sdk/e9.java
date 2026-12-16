package ads_mobile_sdk;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes.dex */
public final class e9 implements Comparator {
    public e9() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        String r5 = null;
        if (r3 == null) goto L5;
        String r6 = r3.toString();
    L6:
        if (r4 == null) goto L9;
        r5 = r4.toString();
    L9:
        return ComparisonsKt.d(r6, r5);
    L5:
        r6 = null;
        goto L6
    }
}
