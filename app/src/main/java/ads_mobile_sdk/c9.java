package ads_mobile_sdk;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes.dex */
public final class c9 implements Comparator {
    public c9() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        return ComparisonsKt.d(String.valueOf(((Boolean) r3).booleanValue()), String.valueOf(((Boolean) r4).booleanValue()));
    }
}
