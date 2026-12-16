package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class G2 implements InterfaceC2408qI {
    public final Collection<String> A00;

    public G2() {
        this.A00 = new ArrayList();
    }

    public /* synthetic */ G2(C2406qG r3) {
        this();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2408qI
    public final void AIM(String r3) {
        this.A00.add(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2408qI
    public final void flush() {
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder();
        Iterator<String> r4 = this.A00.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        r3.append(r4.next());
        r3.append('\n');
        goto L4
    L7:
        return r3.toString();
    }
}
