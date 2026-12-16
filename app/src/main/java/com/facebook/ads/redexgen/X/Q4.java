package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Q4 implements ZP {
    public final byte[] A00;

    @Override // com.facebook.ads.redexgen.X.ZP
    public final /* synthetic */ int AK8(KR r3, int r4, boolean r5) {
        return ZM.A00(this, r3, r4, r5);
    }

    @Override // com.facebook.ads.redexgen.X.ZP
    public final /* synthetic */ void AKA(C1084Mk r3, int r4) {
        ZM.A01(this, r3, r4);
    }

    public Q4() {
        this.A00 = new byte[4096];
    }

    @Override // com.facebook.ads.redexgen.X.ZP
    public final void A7E(C1278Uk r3) {
    }

    @Override // com.facebook.ads.redexgen.X.ZP
    public final int AK9(KR r4, int r5, boolean r6, int r7) throws IOException {
        int r3 = Math.min(this.A00.length, r5);
        int bytesSkipped = r4.read(this.A00, 0, r3);
        if (bytesSkipped != (-1)) goto L8;
        if (r6 == false) goto L7;
        return -1;
    L7:
        throw new EOFException();
    L8:
        return bytesSkipped;
    }

    @Override // com.facebook.ads.redexgen.X.ZP
    public final void AKB(C1084Mk r3, int r4, int r5) {
        r3.A0g(r4);
    }

    @Override // com.facebook.ads.redexgen.X.ZP
    public final void AKD(long r3, int r4, int r5, int r6, ZN r7) {
    }

    @Override // com.facebook.ads.redexgen.X.ZP
    @MetaExoPlayerCustomization
    public final void AM0(Uri r3) {
    }
}
