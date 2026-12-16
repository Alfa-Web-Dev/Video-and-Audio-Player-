package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class h20 extends z11.a implements h02 {
    public h20() {
        super(i20.X());
    }

    public final void h(g20 r3) {
        d();
        ((i20) this.f19584b).a(r3);
    }

    public final void i(ArrayList r4) {
        d();
        i20 r3 = (i20) this.f19584b;
        rk1.c r5 = i20.v(r3);
        if (r5.b() == true) goto L5;
        i20.w(r3, z11.a(r5));
    L5:
        Iterator r6 = r4.iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        g20 r7 = (g20) r6.next();
        i20.v(r3).b(r7.getNumber());
        goto L7
    }

    public final rk1.d j() {
        i20 r3 = (i20) this.f19584b;
        r3.getClass();
        return new rk1.d(i20.v(r3), i20.Y());
    }
}
