package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.br, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1530br {
    public static String[] A09;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public boolean A06;
    public final C1084Mk A07;
    public final int[] A08;

    static {
        A09 = new String[]{"6REwmDl9XOCMOUVALE304PQaLIACUDdB", "OSiE0ETm3o80qopLKjeVsFdmRqEwQRGP", "T4HMME4g12759npSgydXzQUPRfl1LVqh", "kVrElxr9MLzANfC8O6qAp157bhaNdsP8", "IT4zLxeG2VEg7n7F6NyAzQJRgNacg", "0a8lKfPHuQ0g4jZrkzQ4AzqRo5FUtIe0", "3lFGWYjdVLwI7ZVfWxuSMAgcPM7rT", "UJH1pef1suSIUGrZ969c7mjQy8Sa4Ju7"};
    }

    public C1530br() {
        this.A07 = new C1084Mk();
        this.A08 = new int[256];
    }

    private void A00(C1084Mk r7, int r8) {
        if (r8 >= 4) goto L5;
        return;
    L5:
        r7.A0g(3);
        if ((r7.A0I() & 128) == 0) goto L15;
        boolean r5 = true;
    L8:
        int r3 = r8 - 4;
        String[] r4 = A09;
        if (r4[7].charAt(13) == r4[2].charAt(13)) goto L26;
        String[] r6 = A09;
        r6[7] = "jH34FN8wZX0PvsBocX7ZqPy41aKwrRI2";
        r6[2] = "aSPilwoBqAEpIL5WJQy14AT2v8knN9ff";
        if (r5 == true) goto L13;
    L20:
        int limit = this.A07.A09();
        int position = this.A07.A0A();
        if (limit >= position) goto L27;
        if (r3 <= 0) goto L28;
        int r9 = Math.min(r3, position - limit);
        r7.A0k(this.A07.A0l(), limit, r9);
        this.A07.A0f(limit + r9);
        return;
    L28:
        return;
    L27:
        return;
    L13:
        if (r3 >= 7) goto L16;
        return;
    L16:
        int totalLength = r7.A0K();
        if (totalLength >= 4) goto L19;
        return;
    L19:
        this.A01 = r7.A0M();
        this.A00 = r7.A0M();
        this.A07.A0d(totalLength - 4);
        r3 = r3 - 7;
        goto L20
    L26:
        throw new RuntimeException();
    L15:
        r5 = false;
        goto L8
    }

    private void A01(C1084Mk r3, int r4) {
        if (r4 >= 19) goto L5;
        return;
    L5:
        this.A05 = r3.A0M();
        this.A04 = r3.A0M();
        r3.A0g(11);
        this.A02 = r3.A0M();
        this.A03 = r3.A0M();
    }

    private void A02(C1084Mk r18, int r19) {
        if ((r19 % 5) == 2) goto L5;
        return;
    L5:
        r18.A0g(2);
        Arrays.fill(this.A08, 0);
        int r6 = r19 / 5;
        int index = 0;
    L6:
        if (index >= r6) goto L8;
        int r16 = r18.A0I();
        int a3 = r18.A0I();
        int r15 = r18.A0I();
        int r13 = r18.A0I();
        int entryCount = r15 - 128;
        int i3 = (int) (((double) a3) + (((double) entryCount) * 1.402d));
        int g3 = (int) ((((double) a3) - (((double) (r13 - 128)) * 0.34414d)) - (((double) (r15 - 128)) * 0.71414d));
        int entryCount2 = r18.A0I() << 24;
        this.A08[r16] = ((entryCount2 | (N1.A07(i3, 0, 255) << 16)) | (N1.A07(g3, 0, 255) << 8)) | N1.A07((int) (((double) a3) + (((double) (r13 - 128)) * 1.772d)), 0, 255);
        index = index + 1;
        goto L6
    L8:
        this.A06 = true;
    }

    public static /* synthetic */ void A03(C1530br r3, C1084Mk r4, int r5) {
        r3.A02(r4, r5);
    }

    public static /* synthetic */ void A04(C1530br r3, C1084Mk r4, int r5) {
        r3.A00(r4, r5);
    }

    public static /* synthetic */ void A05(C1530br r3, C1084Mk r4, int r5) {
        r3.A01(r4, r5);
    }

    public final C1245Tb A06() {
        if (this.A05 != 0) goto L5;
        return null;
    L5:
        if (this.A04 != 0) goto L7;
        return null;
    L7:
        if (this.A01 != 0) goto L9;
        return null;
    L9:
        if (this.A00 != 0) goto L11;
        return null;
    L11:
        if (this.A07.A0A() != 0) goto L13;
        return null;
    L13:
        if (this.A07.A09() == this.A07.A0A()) goto L15;
        return null;
    L15:
        if (this.A06 == false) goto L55;
        this.A07.A0f(0);
        int[] r4 = new int[this.A01 * this.A00];
        int runLength = 0;
    L20:
        if (runLength >= r4.length) goto L40;
        int r8 = this.A07.A0I();
        if (r8 != 0) goto L23;
        int argbBitmapDataIndex = this.A07.A0I();
        if (argbBitmapDataIndex == 0) goto L20;
        if ((argbBitmapDataIndex & 64) != 0) goto L38;
        int r3 = argbBitmapDataIndex & 63;
    L34:
        if ((argbBitmapDataIndex & 128) != 0) goto L37;
        int argbBitmapDataIndex2 = 0;
    L36:
        Arrays.fill(r4, runLength, runLength + r3, argbBitmapDataIndex2);
        runLength = runLength + r3;
        goto L20
    L37:
        argbBitmapDataIndex2 = this.A08[this.A07.A0I()];
        goto L36
    L38:
        r3 = ((argbBitmapDataIndex & 63) << 8) | this.A07.A0I();
        goto L34
    L23:
        int r7 = runLength + 1;
        int[] r6 = this.A08;
        String[] r5 = A09;
        if (r5[6].length() != r5[4].length()) goto L26;
        String[] r9 = A09;
        r9[0] = "0EK1tFE9VOylfBdNrLrZeEFYyvusNkWz";
        r9[3] = "isR3l5x9bAsQyPyJhFnO5izP7p9Ywoni";
        r4[runLength] = r6[r8];
        runLength = r7;
        goto L20
    L26:
        throw new RuntimeException();
    L40:
        return new C1052Ld().A0D(Bitmap.createBitmap(r4, this.A01, this.A00, Bitmap.Config.ARGB_8888)).A04(this.A02 / this.A05).A0A(0).A07(this.A03 / this.A04, 0).A09(0).A06(this.A01 / this.A05).A03(this.A00 / this.A04).A0H();
    L55:
        return null;
    }

    public final void A07() {
        this.A05 = 0;
        this.A04 = 0;
        this.A02 = 0;
        this.A03 = 0;
        this.A01 = 0;
        this.A00 = 0;
        this.A07.A0d(0);
        this.A06 = false;
    }
}
