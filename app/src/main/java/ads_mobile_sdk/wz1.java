package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wz1 extends z11.a implements h02 {
    public wz1() {
        super(xz1.X());
    }

    public final void h(ArrayList r4) {
        d();
        xz1 r3 = (xz1) this.f19584b;
        rk1.f r5 = xz1.v(r3);
        if (r5.b() == true) goto L5;
        xz1.w(r3, z11.a(r5));
    L5:
        f.a(r4, xz1.v(r3));
    }

    public final List i() {
        return Collections.unmodifiableList(xz1.v((xz1) this.f19584b));
    }
}
