package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class tc extends z11.a implements h02 {
    public tc() {
        super(uc.X());
    }

    public final void h(String r3) {
        d();
        ((uc) this.f19584b).b(r3);
    }

    public final void i(ArrayList r4) {
        d();
        uc r3 = (uc) this.f19584b;
        rk1.f r5 = uc.v(r3);
        if (r5.b() == true) goto L5;
        uc.x(r3, z11.a(r5));
    L5:
        f.a(r4, uc.v(r3));
    }

    public final void j(ArrayList r4) {
        d();
        uc r3 = (uc) this.f19584b;
        rk1.f r5 = uc.w(r3);
        if (r5.b() == true) goto L5;
        uc.y(r3, z11.a(r5));
    L5:
        f.a(r4, uc.w(r3));
    }

    public final List l() {
        return Collections.unmodifiableList(uc.v((uc) this.f19584b));
    }

    public final List m() {
        return Collections.unmodifiableList(uc.w((uc) this.f19584b));
    }
}
