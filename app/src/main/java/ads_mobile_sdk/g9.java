package ads_mobile_sdk;

import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes.dex */
public final class g9 implements Comparator {
    public g9() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        return ComparisonsKt.d(String.valueOf(((Map.Entry) r3).getKey()), String.valueOf(((Map.Entry) r4).getKey()));
    }
}
