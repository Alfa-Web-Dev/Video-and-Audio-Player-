package ads_mobile_sdk;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ut extends z11.a implements h02 {
    public ut() {
        super(vt.X());
    }

    public final void h(String r3) {
        d();
        ((vt) this.f19584b).b(r3);
    }

    public final void i(String r3, String r4) {
        Objects.requireNonNull(r3);
        Objects.requireNonNull(r4);
        d();
        vt r5 = (vt) this.f19584b;
        if (vt.w(r5).d() == true) goto L5;
        vt.y(r5, vt.w(r5).f());
    L5:
        vt.w(r5).put(r3, r4);
    }

    public final void j(Map r3) {
        d();
        vt r4 = (vt) this.f19584b;
        if (vt.w(r4).d() == true) goto L5;
        vt.y(r4, vt.w(r4).f());
    L5:
        vt.w(r4).putAll(r3);
    }

    public final void l(boolean r3) {
        d();
        vt r4 = (vt) this.f19584b;
        vt.x(r4, vt.v(r4) | 4);
        vt.z(r4, r3);
    }

    public final void m(String r3) {
        d();
        ((vt) this.f19584b).c(r3);
    }

    public final void n(boolean r3) {
        d();
        vt r4 = (vt) this.f19584b;
        vt.x(r4, vt.v(r4) | 2);
        vt.A(r4, r3);
    }

    public final Map o() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(vt.w((vt) this.f19584b)));
    }
}
