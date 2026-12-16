package ads_mobile_sdk;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes.dex */
public final class ap2 implements Comparator {
    public ap2() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        return ComparisonsKt.d(Long.valueOf(((q9) r3).w()), Long.valueOf(((q9) r4).w()));
    }
}
