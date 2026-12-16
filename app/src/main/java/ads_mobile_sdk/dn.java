package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class dn extends z11.a implements h02 {
    public dn() {
        super(en.X());
    }

    public final Map A() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(en.A((en) this.f19584b)));
    }

    public final List B() {
        return Collections.unmodifiableList(en.C((en) this.f19584b));
    }

    public final Map C() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(en.D((en) this.f19584b)));
    }

    public final void D() {
        d();
        en r3 = (en) this.f19584b;
        en.L(r3, en.B(r3) | 1);
        en.K(r3, 2);
    }

    public final void h(long r3) {
        d();
        en r4 = (en) this.f19584b;
        en.L(r4, en.B(r4) | 4);
        en.M(r4, r3);
    }

    public final void i(String r3) {
        d();
        ((en) this.f19584b).b(r3);
    }

    public final void j(ArrayList r4) {
        d();
        en r3 = (en) this.f19584b;
        rk1.e r5 = en.C(r3);
        if (r5.b() == true) goto L5;
        en.N(r3, z11.a(r5));
    L5:
        f.a(r4, en.C(r3));
    }

    public final void l(LinkedHashMap r3) {
        d();
        en r4 = (en) this.f19584b;
        if (en.v(r4).d() == true) goto L5;
        en.E(r4, en.v(r4).f());
    L5:
        en.v(r4).putAll(r3);
    }

    public final void m(long r3) {
        d();
        en r4 = (en) this.f19584b;
        en.L(r4, en.B(r4) | 8);
        en.O(r4, r3);
    }

    public final void n(String r3) {
        d();
        ((en) this.f19584b).c(r3);
    }

    public final void o(LinkedHashMap r3) {
        d();
        en r4 = (en) this.f19584b;
        if (en.w(r4).d() == true) goto L5;
        en.F(r4, en.w(r4).f());
    L5:
        en.w(r4).putAll(r3);
    }

    public final void q(LinkedHashMap r3) {
        d();
        en r4 = (en) this.f19584b;
        if (en.x(r4).d() == true) goto L5;
        en.G(r4, en.x(r4).f());
    L5:
        en.x(r4).putAll(r3);
    }

    public final void r(LinkedHashMap r3) {
        d();
        en r4 = (en) this.f19584b;
        if (en.y(r4).d() == true) goto L5;
        en.H(r4, en.y(r4).f());
    L5:
        en.y(r4).putAll(r3);
    }

    public final void s(LinkedHashMap r3) {
        d();
        en r4 = (en) this.f19584b;
        if (en.z(r4).d() == true) goto L5;
        en.I(r4, en.z(r4).f());
    L5:
        en.z(r4).putAll(r3);
    }

    public final void t(LinkedHashMap r3) {
        d();
        en r4 = (en) this.f19584b;
        if (en.A(r4).d() == true) goto L5;
        en.J(r4, en.A(r4).f());
    L5:
        en.A(r4).putAll(r3);
    }

    public final void u(LinkedHashMap r3) {
        d();
        en r4 = (en) this.f19584b;
        if (en.D(r4).d() == true) goto L5;
        en.P(r4, en.D(r4).f());
    L5:
        en.D(r4).putAll(r3);
    }

    public final Map v() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(en.v((en) this.f19584b)));
    }

    public final Map w() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(en.w((en) this.f19584b)));
    }

    public final Map x() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(en.x((en) this.f19584b)));
    }

    public final Map y() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(en.y((en) this.f19584b)));
    }

    public final Map z() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(en.z((en) this.f19584b)));
    }
}
