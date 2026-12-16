package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class py1 extends z11.a implements h02 {
    public py1() {
        super(qy1.X());
    }

    public final void h(ArrayList r4) {
        d();
        qy1 r3 = (qy1) this.f19584b;
        rk1.f r5 = qy1.v(r3);
        if (r5.b() == true) goto L5;
        qy1.y(r3, z11.a(r5));
    L5:
        f.a(r4, qy1.v(r3));
    }

    public final void i(LinkedHashMap r3) {
        d();
        qy1 r4 = (qy1) this.f19584b;
        if (qy1.w(r4).d() == true) goto L5;
        qy1.z(r4, qy1.w(r4).f());
    L5:
        qy1.w(r4).putAll(r3);
    }

    public final void j(ArrayList r4) {
        d();
        qy1 r3 = (qy1) this.f19584b;
        rk1.f r5 = qy1.x(r3);
        if (r5.b() == true) goto L5;
        qy1.A(r3, z11.a(r5));
    L5:
        f.a(r4, qy1.x(r3));
    }

    public final List l() {
        return Collections.unmodifiableList(qy1.v((qy1) this.f19584b));
    }

    public final Map m() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(qy1.w((qy1) this.f19584b)));
    }

    public final List n() {
        return Collections.unmodifiableList(qy1.x((qy1) this.f19584b));
    }
}
