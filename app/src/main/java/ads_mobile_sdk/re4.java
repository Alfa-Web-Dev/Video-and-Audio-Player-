package ads_mobile_sdk;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class re4 implements Comparator {
    public re4() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r5, Object r6) {
        se4 r7 = (se4) r5;
        se4 r8 = (se4) r6;
        int r3 = 0;
        int r4 = 0;
    L3:
        byte[] r9 = r7.f14438a;
        if (r3 >= r9.length) goto L12;
        if (r4 >= r8.f14438a.length) goto L12;
        int r10 = Integer.compare(r7.a(r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, r8.a(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r10 != 0) goto L9;
        r3 = r3 + 1;
        r4 = r4 + 1;
        goto L3
    L9:
        return r10;
    L12:
        return Integer.compare(r9.length, r8.f14438a.length);
    }
}
