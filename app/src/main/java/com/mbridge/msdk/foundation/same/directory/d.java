package com.mbridge.msdk.foundation.same.directory;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class d extends b {
    public d(String r3) {
        super(r3);
    }

    @Override // com.mbridge.msdk.foundation.same.directory.b
    protected List<a> b() {
        ArrayList<a> r3 = new ArrayList();
        a(r3, c.f53817j, "mb/res");
        a(r3, c.f53809b, "mb/res/Movies").a(c.f53810c, "mb/res/.MBridge_VC");
        a r4 = a(r3, c.f53811d, "mb/res/.mbridge700");
        r4.a(c.f53813f, "mb/res/img");
        r4.a(c.f53820m, "mb/res/picasso");
        r4.a(c.f53812e, "mb/res/res");
        r4.a(c.f53814g, "mb/res/html");
        r4.a(c.f53818k, "mb/res/xml");
        r4.a(c.f53819l, "mb/config");
        c r5 = c.f53816i;
        a(r3, r5, "mb/other");
        a(r3, c.f53815h, "mb/crashinfo");
        a(r3, r5, "mb/other");
        return r3;
    }
}
