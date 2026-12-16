package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.Metadata;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1152Pc implements InterfaceC1398Zi {
    public abstract Metadata A0R(C07368d r3, ByteBuffer r4);

    public AbstractC1152Pc() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1398Zi
    public final Metadata A6N(C07368d r3) {
        ByteBuffer r4 = (ByteBuffer) AbstractC1062Ln.A01(r3.A02);
        if (r4.position() == 0) goto L5;
    L14:
        boolean r5 = false;
    L9:
        AbstractC1062Ln.A07(r5);
        if (r3.A04() == false) goto L15;
        return null;
    L15:
        return A0R(r3, r4);
    L5:
        if (r4.hasArray() == false) goto L14;
        if (r4.arrayOffset() != 0) goto L14;
        r5 = true;
        goto L9
    }
}
