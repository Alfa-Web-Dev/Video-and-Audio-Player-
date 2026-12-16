package com.facebook.ads.redexgen.X;

import android.media.AudioTrack;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1183Qr {
    public static String[] A06;
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public final C1181Qp A05;

    static {
        A06 = new String[]{"ZC93MQ23Yh9ZuGELE", "YCFIEH73Qdsm", "9LJE6kCrUuIfCh6K1cvi2SCxld95rKgF", "mUze9eeMrBjEikfQTZ3fmpLzU8VG1Rzk", "gSOsBennIVuamqUS2xFPdnuu", "8YYYjuDAdVxv5awAvW98Zv9hkC3G5n4s", "RvKXN2fljwqPuqEKUv8ne2lrVNa0ocBo", "oeYA6y2RxQdEwc2O1sVJZ8CIRbLwBW9N"};
    }

    public C1183Qr(AudioTrack r3) {
        if (N1.A02 < 19) goto L6;
        this.A05 = new C1181Qp(r3);
        A05();
        return;
    L6:
        this.A05 = null;
        A00(3);
    }

    private void A00(int r7) {
        this.A00 = r7;
        switch(r7) {
            case 0: goto L9;
            case 1: goto L8;
            case 2: goto L7;
            case 3: goto L7;
            case 4: goto L6;
            default: goto L5;
        };
    L6:
        this.A04 = 500000;
        return;
    L7:
        this.A04 = 10000000;
        return;
    L8:
        this.A04 = 5000;
        return;
    L9:
        this.A03 = 0;
        this.A01 = -1;
        this.A02 = System.nanoTime() / 1000;
        this.A04 = 5000;
        return;
    L5:
        throw new IllegalStateException();
    }

    public final long A01() {
        if (this.A05 != null) goto L5;
        return -1;
    L5:
        return this.A05.A00();
    }

    public final long A02() {
        if (this.A05 != null) goto L5;
        return -9223372036854775807L;
    L5:
        return this.A05.A01();
    }

    public final void A03() {
        if (this.A00 != 4) goto L6;
        A05();
        return;
    }

    public final void A04() {
        A00(4);
    }

    public final void A05() {
        if (this.A05 == null) goto L6;
        A00(0);
        return;
    }

    public final boolean A06() {
        if (this.A00 != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A07(long r8) {
        if (this.A05 != null) goto L5;
        return false;
    L5:
        if ((r8 - this.A03) < this.A04) goto L51;
        this.A03 = r8;
        boolean r6 = this.A05.A02();
        switch(this.A00) {
            case 0: goto L25;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L39;
            default: goto L11;
        };
    L12:
        if (r6 == false) goto L40;
        A05();
        return r6;
    L40:
        return r6;
    L14:
        if (r6 == true) goto L42;
        A05();
        return r6;
    L42:
        return r6;
    L16:
        if (r6 == false) goto L24;
        long r4 = this.A05.A00();
        long r3 = this.A01;
        if (A06[3].length() == 19) goto L23;
        A06[4] = "5avojWuRn30zgHFHK5jyzezvHQrlLUdD";
        if (r4 <= r3) goto L44;
        A00(2);
        return r6;
    L44:
        return r6;
    L23:
        throw new RuntimeException();
    L24:
        A05();
        return r6;
    L25:
        if (r6 == false) goto L31;
        long r5 = this.A05.A01();
        long timestampPositionFrames = this.A02;
        if (r5 < timestampPositionFrames) goto L30;
        this.A01 = this.A05.A00();
        A00(1);
        return r6;
    L30:
        return false;
    L31:
        long r7 = this.A02;
        if (A06[0].length() == 17) goto L36;
        A06[4] = "TzRrdbo";
        if ((r8 - r7) <= 500000) goto L48;
    L35:
        A00(3);
        return r6;
    L48:
        return r6;
    L36:
        String[] r9 = A06;
        r9[5] = "BmQlCGNjeQmmKTb9SWms6bU8Sb0HGE3Y";
        r9[6] = "dFvkOmehb1zUwf70EV8tvksbEgSORIri";
        if ((r8 - r7) > 500000) goto L35;
        return r6;
    L39:
        return r6;
    L11:
        throw new IllegalStateException();
    L51:
        return false;
    }
}
