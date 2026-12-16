package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.facebook.ads.androidx.media3.common.Tracks;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1249Tf implements InterfaceC1018Jt {
    public static String[] A01;
    public static final InterfaceC1017Js<C1249Tf> A02 = null;
    public static final C1249Tf A03 = null;
    public static final String A04 = null;

    @MetaExoPlayerCustomization
    public final List<C1250Tg> A00;

    static {
        A01 = new String[]{"qTnNakj11OlxalpZdIiDZRScWp865Pd2", "McSRvhk5clHIPF5wy44HV3YVMaKeIV4V", "iv8hZYOO3UJBUod5FjeGVT41Gd", "q2FrAzj5zs", "vNsamz6waVDU3ZSgNjs6hdE425YV8KWd", "Xm1FltMlfKyUoH102uDTHcKvxizQYvTd", "bLpbtnQJnEQh9ZbBLzjWJutL8haQRFex", "GgGUiRJ0mk"};
        A03 = new C1249Tf(new ArrayList());
        A04 = N1.A0h(0);
        A02 = new C1252Ti();
    }

    public C1249Tf(List<C1250Tg> r3) {
        this.A00 = XC.A03((C1250Tg[]) r3.toArray(new C1250Tg[0]));
    }

    public static /* synthetic */ C1249Tf A00(Bundle r3) {
        List<Tracks.Group> groups = r3.getParcelableArrayList(A04);
        if (groups != null) goto L7;
        List<Tracks.Group> groups2 = Collections.emptyList();
    L6:
        return new C1249Tf(groups2);
    L7:
        groups2 = C1068Lt.A01(C1250Tg.A05, groups);
        goto L6
    }

    public final boolean equals(Object r6) {
        if (this == r6) goto L4;
        if (r6 == null) goto L14;
        Class<?> r4 = getClass();
        Class<?> r3 = r6.getClass();
        String[] r5 = A01;
        String r7 = r5[7];
        String r8 = r5[3];
        if (r7.length() == r8.length()) goto L16;
        A01[6] = "NQhMp3y770hSZ75uzmbcy3n2bZGADG5A";
        if (r4 == r3) goto L20;
        return false;
    L20:
        return this.A00.equals(((C1249Tf) r6).A00);
    L16:
        A01[5] = "UX1etuUlkSTNoTslOpnk24L7LOmDF98O";
        if (r4 == r3) goto L20;
        return false;
    L14:
        return false;
    L4:
        if (A01[2].length() != 26) goto L6;
        A01[2] = "enX3qzABvO6let27ufhB4eZN4i";
        return true;
    L6:
        throw new RuntimeException();
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }
}
