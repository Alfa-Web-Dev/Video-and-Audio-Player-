package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yc extends z11.a implements h02 {
    public yc() {
        super(zc.X());
    }

    public final void h(ArrayList r4) {
        d();
        zc r3 = (zc) this.f19584b;
        rk1.f r5 = zc.v(r3);
        if (r5.b() == true) goto L5;
        zc.w(r3, z11.a(r5));
    L5:
        f.a(r4, zc.v(r3));
    }

    public final List i() {
        return Collections.unmodifiableList(zc.v((zc) this.f19584b));
    }
}
