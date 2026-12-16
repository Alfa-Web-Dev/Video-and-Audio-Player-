package ads_mobile_sdk;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes.dex */
public final class e6 implements Comparator {
    public e6() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        return ComparisonsKt.d(Double.valueOf(((iy2) r4).f7439a.f6650a.e()), Double.valueOf(((iy2) r3).f7439a.f6650a.e()));
    }
}
