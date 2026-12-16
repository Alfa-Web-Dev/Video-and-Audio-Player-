package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.facebook.ads.androidx.media3.common.text.Cue;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class TX implements InterfaceC1018Jt {
    public static final InterfaceC1017Js<TX> A02 = null;
    public static final TX A03 = null;
    public static final String A04 = null;
    public static final String A05 = null;
    public final long A00;

    @MetaExoPlayerCustomization
    public final List<C1245Tb> A01;

    public static /* synthetic */ TX A01(Bundle r3) {
        return A00(r3);
    }

    static {
        A03 = new TX(XC.A01(), 0);
        A04 = N1.A0h(0);
        A05 = N1.A0h(1);
        A02 = new TY();
    }

    @MetaExoPlayerCustomization
    public TX(List<C1245Tb> r3, long r4) {
        this.A01 = XC.A03((C1245Tb[]) r3.toArray(new C1245Tb[0]));
        this.A00 = r4;
    }

    public static final TX A00(Bundle r4) {
        List<Cue> cues = r4.getParcelableArrayList(A04);
        if (cues != null) goto L7;
        List r3 = XC.A01();
    L6:
        return new TX(r3, r4.getLong(A05));
    L7:
        r3 = C1068Lt.A01(C1245Tb.A0I, cues);
        goto L6
    }
}
