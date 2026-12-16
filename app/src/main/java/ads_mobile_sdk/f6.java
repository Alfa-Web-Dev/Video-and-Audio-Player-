package ads_mobile_sdk;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class f6 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Comparator f4353a;

    public f6(e6 r3) {
        this.f4353a = r3;
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        int r5 = this.f4353a.compare(r3, r4);
        if (r5 == 0) goto L6;
        return r5;
    L6:
        return ComparisonsKt.d(Duration.k(((iy2) r3).f7440b), Duration.k(((iy2) r4).f7440b));
    }
}
