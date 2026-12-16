package ads_mobile_sdk;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes.dex */
public final class i10 implements Comparator {
    public i10() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        return ComparisonsKt.d(Integer.valueOf(((String) r4).length()), Integer.valueOf(((String) r3).length()));
    }
}
