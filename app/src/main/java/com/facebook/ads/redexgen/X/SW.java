package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public class SW implements InterfaceC1149Ox {
    public static String[] A05;
    public long A00;
    public long A01;
    public UQ A02;
    public boolean A03;
    public final InterfaceC1069Lu A04;

    static {
        A05 = new String[]{"Azs17CFr08No3JiudECzTD969WN37o7", "gdwVSO", "BQbkTVLnALmTK4t3iDSCe", "QuSzUIEdxNu6DWfru6OCfMbe1VI61w", "bkbC2gVlY1Yk1m7JUTGD", "IkE81", "GWIaH4TtsLO6epnDEeFC9wRIEzAgGgGA", "PjMvm1PmNrw6x"};
    }

    public SW(InterfaceC1069Lu r3) {
        this.A04 = r3;
        this.A02 = UQ.A05;
    }

    public void A00() {
        if (this.A03 == true) goto L6;
        this.A00 = this.A04.A6s();
        this.A03 = true;
        return;
    }

    public void A01() {
        if (this.A03 == false) goto L6;
        A02(A9S());
        this.A03 = false;
        return;
    }

    public void A02(long r6) {
        this.A01 = r6;
        if (this.A03 == false) goto L10;
        long r3 = this.A04.A6s();
        if (A05[6].charAt(16) != 'E') goto L7;
        String[] r4 = A05;
        r4[2] = "LKBp3WmaJ7eIQYhbukbaZ";
        r4[4] = "jnJGPiBBu5SxkPoUo9gt";
        this.A00 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1149Ox
    public UQ A9P() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1149Ox
    public long A9S() {
        long r5 = this.A01;
        if (this.A03 == false) goto L13;
        long r3 = this.A04.A6s();
        long positionUs = this.A00;
        long r4 = r3 - positionUs;
        float r6 = this.A02.A01;
        String[] r7 = A05;
        String r8 = r7[1];
        String r9 = r7[0];
        if (r8.length() == r9.length()) goto L12;
        A05[6] = "hLp01FOAv5eA49unEvsyMhNhGGc3ow5h";
        if (r6 != 1.0f) goto L10;
        long positionUs2 = N1.A0O(r4);
        return r5 + positionUs2;
    L10:
        long positionUs3 = this.A02.A03(r4);
        return r5 + positionUs3;
    L12:
        throw new RuntimeException();
    L13:
        return r5;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1149Ox
    public void AKw(UQ r3) {
        if (this.A03 == false) goto L5;
        A02(A9S());
    L5:
        this.A02 = r3;
    }
}
