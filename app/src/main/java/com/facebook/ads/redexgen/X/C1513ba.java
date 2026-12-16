package com.facebook.ads.redexgen.X;

import android.text.Layout;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1513ba {
    public static String[] A02;
    public static final Comparator<C1513ba> A03 = null;
    public final int A00;
    public final C1245Tb A01;

    static {
        A02 = new String[]{"rDZHST5SRHhT1EGWJY5b43Pu6xH8Nu0f", "ANWXJQhqjTMeXSDmEDDzGZ2F3QelD9zK", "IvEqAJTC0cGoM7EjdnVAccNRQ5425EdX", "PyaJEHj4RQqfucJT0y2fJlBrbNuWbIle", "NR1yOPVRLR2TvdgiOhZJ9hURmR1ECghp", "0x4i4Gcdw9ziy2L2UFpwaHIuTG8Na5AZ", "W9W9yQjhujKCuViLN7JX9pBUfm1YLnZd", "jNusheCEHEDQwMvn7U3eFvzJJQIUfYdQ"};
        A03 = new C1512bZ();
    }

    public C1513ba(CharSequence r3, Layout.Alignment r4, float r5, int r6, int r7, float r8, int r9, float r10, boolean r11, int r12, int r13) {
        C1052Ld cueBuilder = new C1052Ld().A0G(r3).A0F(r4).A07(r5, r6).A09(r7).A04(r8).A0A(r9).A06(r10);
        if (r11 == false) goto L5;
        cueBuilder.A0C(r12);
    L5:
        this.A01 = cueBuilder.A0H();
        this.A00 = r13;
    }

    public static /* synthetic */ int A00(C1513ba r3, C1513ba r4) {
        return Integer.compare(r4.A00, r3.A00);
    }

    public static /* synthetic */ Comparator A01() {
        Comparator<C1513ba> r3 = A03;
        if (A02[4].charAt(11) != 'T') goto L5;
        String[] r4 = A02;
        r4[7] = "oNQv1xNd4q0J4q1apCs9eSyUuvFsewhq";
        r4[1] = "6NCmUAoYGh99Jki2l20l5bjfE1NrLyzZ";
        return r3;
    L5:
        throw new RuntimeException();
    }
}
