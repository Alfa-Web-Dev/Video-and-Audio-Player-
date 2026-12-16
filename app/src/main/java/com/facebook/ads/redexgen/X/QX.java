package com.facebook.ads.redexgen.X;

import androidx.exifinterface.media.ExifInterface;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class QX implements X1 {
    public static String[] A01;
    public final int A00;

    static {
        A01 = new String[]{ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "8tMw97", "50", "N08Oex3V7DL62iB37lfAU2R39jkqELc8", "ZfwnQjQ3J7", "revfGqLBydBAVFTjs0QvgZQ", "6QP8URoleAzsja", "yGgrkdZmF4YTWBTE5Y1t3ZIKmd0Zglz4"};
    }

    public QX() {
        this(-1);
    }

    public QX(int r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.X1
    public final int A9C(int r3) {
        if (this.A00 != (-1)) goto L10;
        if (r3 != 7) goto L8;
        return 6;
    L8:
        return 3;
    L10:
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.X1
    public final long A9X(X0 r5) {
        IOException r3 = r5.A03;
        if ((r3 instanceof L9) == false) goto L5;
    L14:
        return -9223372036854775807L;
    L5:
        if ((r3 instanceof FileNotFoundException) == true) goto L14;
        if ((r3 instanceof C9E) == true) goto L14;
        if ((r3 instanceof XB) == true) goto L14;
        boolean r4 = NQ.A02(r3);
        if (A01[5].length() == 7) goto L18;
        String[] r6 = A01;
        r6[4] = "NKw5DHEdMI";
        r6[3] = "RsFNld5fZSnsljS7ii2P4yxneLSiLQR2";
        if (r4 == true) goto L14;
        return Math.min((r5.A00 - 1) * 1000, 5000);
    L18:
        throw new RuntimeException();
    }
}
