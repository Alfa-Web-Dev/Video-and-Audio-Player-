package ads_mobile_sdk;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class xx1 implements wx1 {
    public xx1() {
    }

    private static int b(int r3, Object r4, Object r5) {
        vx1 r6 = (vx1) r4;
        sx1 r7 = (sx1) r5;
        int r8 = 0;
        if (r6.isEmpty() == false) goto L5;
        return 0;
    L5:
        Iterator r9 = r6.entrySet().iterator();
    L7:
        if (r9.hasNext() == false) goto L9;
        Map.Entry r10 = (Map.Entry) r9.next();
        r8 = r8 + r7.a(r3, r10.getKey(), r10.getValue());
        goto L7
    L9:
        return r8;
    }

    @Override // ads_mobile_sdk.wx1
    public Map a(Object r3) {
        return (vx1) r3;
    }

    @Override // ads_mobile_sdk.wx1
    public Map c(Object r3) {
        return (vx1) r3;
    }

    @Override // ads_mobile_sdk.wx1
    public boolean d(Object r3) {
        return !((vx1) r3).d();
    }

    @Override // ads_mobile_sdk.wx1
    public sx1.a e(Object r3) {
        return ((sx1) r3).a();
    }

    @Override // ads_mobile_sdk.wx1
    public Object f(Object r3) {
        ((vx1) r3).e();
        return r3;
    }

    @Override // ads_mobile_sdk.wx1
    public int g(int r3, Object r4, Object r5) {
        return b(r3, r4, r5);
    }

    private static vx1 c(Object r3, Object r4) {
        vx1 r5 = (vx1) r3;
        vx1 r6 = (vx1) r4;
        if (r6.isEmpty() == false) goto L5;
    L8:
        return r5;
    L5:
        if (r5.d() == true) goto L7;
        r5 = r5.f();
    L7:
        r5.a(r6);
        goto L8
    }

    @Override // ads_mobile_sdk.wx1
    public Object a(Object r3, Object r4) {
        return c(r3, r4);
    }

    @Override // ads_mobile_sdk.wx1
    public Object b(Object r3) {
        return vx1.b().f();
    }
}
