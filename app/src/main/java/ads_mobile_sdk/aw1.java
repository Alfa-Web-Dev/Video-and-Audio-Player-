package ads_mobile_sdk;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class aw1 implements zv1 {
    public aw1() {
    }

    public static rk1.f d(Object r3, long r4) {
        return (rk1.f) p64.j(r3, r4);
    }

    @Override // ads_mobile_sdk.zv1
    public void a(Object r5, Object r6, long r7) {
        rk1.f r3 = d(r5, r7);
        rk1.f r8 = d(r6, r7);
        int r4 = r3.size();
        int r9 = r8.size();
        if (r4 <= 0) goto L9;
        if (r9 <= 0) goto L9;
        if (r3.b() == true) goto L8;
        r3 = r3.a(r9 + r4);
    L8:
        r3.addAll(r8);
    L9:
        if (r4 <= 0) goto L11;
        r8 = r3;
    L11:
        p64.a(r5, r7, r8);
    }

    @Override // ads_mobile_sdk.zv1
    public List b(Object r3, long r4) {
        rk1.f r5 = d(r3, r4);
        if (r5.b() == true) goto L10;
        int r6 = r5.size();
        if (r6 != 0) goto L7;
        int r7 = 10;
    L8:
        rk1.f r8 = r5.a(r7);
        p64.a(r3, r4, r8);
        return r8;
    L7:
        r7 = r6 * 2;
        goto L8
    L10:
        return r5;
    }

    @Override // ads_mobile_sdk.zv1
    public void c(Object r3, long r4) {
        d(r3, r4).a();
    }
}
