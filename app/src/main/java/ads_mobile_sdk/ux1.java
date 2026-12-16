package ads_mobile_sdk;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ux1 extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ok1 f16362b = null;

    static {
        f16362b = ok1.a(Collections.EMPTY_MAP);
    }

    public ux1(LinkedHashMap r3) {
        super(r3);
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        int r3 = this.f3327a.size();
        if (r3 >= 3) goto L6;
        int r4 = r3 + 1;
    L9:
        LinkedHashMap r5 = new LinkedHashMap(r4);
        Iterator r6 = this.f3327a.entrySet().iterator();
    L11:
        if (r6.hasNext() == false) goto L14;
        Map.Entry r7 = (Map.Entry) r6.next();
        r5.put(r7.getKey(), ((n03) r7.getValue()).get());
        goto L11
    L14:
        return Collections.unmodifiableMap(r5);
    L6:
        if (r3 >= 1073741824) goto L8;
        r4 = (int) ((r3 / 0.75f) + 1.0f);
        goto L9
    L8:
        r4 = Integer.MAX_VALUE;
        goto L9
    }
}
