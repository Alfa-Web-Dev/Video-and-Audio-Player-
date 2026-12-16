package com.bytedance.sdk.openadsdk.as;

import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import es.dmoral.toasty.BuildConfig;

/* JADX INFO: loaded from: classes3.dex */
final class oe {
    private static final int[][] lej = null;
    private static final int[][] nf = null;
    private static final int[][] qam = null;
    private static final int[][] sh = null;

    static {
        qam = new int[][]{new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
        nf = new int[][]{new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
        lej = new int[][]{new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, -1, -1}, new int[]{6, 34, 62, 90, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 138, -1}, new int[]{6, 30, 58, 86, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 142, -1}, new int[]{6, 34, 62, 90, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 146, -1}, new int[]{6, 30, 54, 78, 102, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, BuildConfig.VERSION_CODE}, new int[]{6, 24, 50, 76, 102, 128, WebmConstants.MkvEbmlElement.FLAG_INTERLACED}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, WebmConstants.MkvEbmlElement.BLOCK_MORE}, new int[]{6, 30, 58, 86, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 142, 170}};
        sh = new int[][]{new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};
    }

    private static void lej(lej r3) throws vpf {
        if (r3.qam(8, r3.qam() - 8) == 0) goto L7;
        r3.qam(8, r3.qam() - 8, 1);
        return;
    L7:
        throw new vpf();
    }

    private static boolean nf(int r3) {
        if (r3 != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    static void qam(lej r3) {
        r3.qam((byte) -1);
    }

    private static void sh(int r8, int r9, lej r10) {
        int r3 = 0;
    L4:
        if (r3 >= 7) goto L9;
        int[] r4 = qam[r3];
        int r5 = 0;
    L6:
        if (r5 >= 7) goto L8;
        r10.qam(r8 + r5, r9 + r3, r4[r5]);
        r5 = r5 + 1;
        goto L6
    L8:
        r3 = r3 + 1;
        goto L4
    }

    static void nf(bb r6, lej r7) throws vpf {
        if (r6.qam() < 7) goto L13;
        qam r3 = new qam();
        qam(r6, r3);
        int r4 = 17;
        int r5 = 0;
    L7:
        if (r5 >= 6) goto L16;
        int r8 = 0;
    L10:
        if (r8 >= 3) goto L12;
        boolean r9 = r3.qam(r4);
        r4 = r4 - 1;
        r7.qam(r5, (r7.qam() - 11) + r8, r9);
        r7.qam((r7.qam() - 11) + r8, r5, r9);
        r8 = r8 + 1;
        goto L10
    L12:
        r5 = r5 + 1;
        goto L7
    L16:
        return;
    }

    static void qam(qam r3, qgq r4, bb r5, int r6, lej r7) throws vpf {
        qam(r7);
        qam(r5, r7);
        qam(r4, r6, r7);
        nf(r5, r7);
        qam(r3, r6, r7);
    }

    private static void sh(lej r3) throws vpf {
        int r4 = qam[0].length;
        sh(0, 0, r3);
        sh(r3.nf() - r4, 0, r3);
        sh(0, r3.nf() - r4, r3);
        qam(0, 7, r3);
        qam(r3.nf() - 8, 7, r3);
        qam(0, r3.nf() - 8, r3);
        nf(7, 0, r3);
        nf(r3.qam() - 8, 0, r3);
        nf(7, r3.qam() - 7, r3);
    }

    private static void lej(int r8, int r9, lej r10) {
        int r3 = 0;
    L4:
        if (r3 >= 5) goto L9;
        int[] r4 = nf[r3];
        int r5 = 0;
    L6:
        if (r5 >= 5) goto L8;
        r10.qam(r8 + r5, r9 + r3, r4[r5]);
        r5 = r5 + 1;
        goto L6
    L8:
        r3 = r3 + 1;
        goto L4
    }

    private static void lej(bb r8, lej r9) {
        if (r8.qam() < 2) goto L18;
        int[] r10 = lej[r8.qam() - 1];
        int r3 = r10.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L25;
        int r5 = r10[r4];
        if (r5 < 0) goto L17;
        int r6 = r10.length;
        int r7 = 0;
    L10:
        if (r7 >= r6) goto L17;
        int r11 = r10[r7];
        if (r11 < 0) goto L16;
        if (nf(r9.qam(r11, r5)) == false) goto L16;
        lej(r11 - 2, r5 - 2, r9);
    L16:
        r7 = r7 + 1;
    L17:
        r4 = r4 + 1;
        goto L6
    L25:
        return;
    }

    static void qam(bb r3, lej r4) throws vpf {
        sh(r4);
        lej(r4);
        lej(r3, r4);
        nf(r4);
    }

    private static void nf(lej r6) {
        int r3 = 8;
    L4:
        if (r3 >= (r6.nf() - 8)) goto L12;
        int r4 = r3 + 1;
        int r5 = r4 % 2;
        if (nf(r6.qam(r3, 6)) == false) goto L9;
        r6.qam(r3, 6, r5);
    L9:
        if (nf(r6.qam(6, r3)) == false) goto L11;
        r6.qam(6, r3, r5);
    L11:
        r3 = r4;
        goto L4
    }

    static void qam(qgq r5, int r6, lej r7) throws vpf {
        qam r3 = new qam();
        qam(r5, r6, r3);
        int r8 = 0;
    L4:
        if (r8 >= r3.qam()) goto L10;
        boolean r4 = r3.qam((r3.qam() - 1) - r8);
        int[] r9 = sh[r8];
        r7.qam(r9[0], r9[1], r4);
        int r10 = 8;
        if (r8 >= 8) goto L8;
        int r11 = 8;
        r10 = (r7.nf() - r8) - 1;
    L9:
        r7.qam(r10, r11, r4);
        r8 = r8 + 1;
        goto L4
    L8:
        r11 = (r7.qam() - 7) + (r8 - 8);
        goto L9
    }

    private static void nf(int r4, int r5, lej r6) throws vpf {
        int r3 = 0;
    L4:
        if (r3 >= 7) goto L10;
        int r7 = r5 + r3;
        if (nf(r6.qam(r4, r7)) == false) goto L9;
        r6.qam(r4, r7, 0);
        r3 = r3 + 1;
        goto L4
    L9:
        throw new vpf();
    }

    static void qam(qam r10, int r11, lej r12) throws vpf {
        int r3 = r12.nf() - 1;
        int r4 = r12.qam() - 1;
        int r5 = 0;
        int r6 = -1;
    L3:
        if (r3 <= 0) goto L28;
        if (r3 != 6) goto L7;
        r3 = r3 - 1;
    L7:
        if (r4 < 0) goto L26;
        if (r4 >= r12.qam()) goto L26;
        int r7 = 0;
    L12:
        if (r7 >= 2) goto L25;
        int r8 = r3 - r7;
        if (nf(r12.qam(r8, r4)) == false) goto L24;
        if (r5 >= r10.qam()) goto L18;
        boolean r9 = r10.qam(r5);
        r5 = r5 + 1;
    L19:
        if (r11 != (-1)) goto L21;
    L23:
        r12.qam(r8, r4, r9);
        goto L24
    L21:
        if (dvi.qam(r11, r8, r4) == false) goto L23;
        r9 = !r9;
        goto L23
    L18:
        r9 = false;
    L24:
        r7 = r7 + 1;
        goto L12
    L25:
        r4 = r4 + r6;
    L26:
        r6 = -r6;
        r4 = r4 + r6;
        r3 = r3 - 2;
        goto L3
    L28:
        if (r5 != r10.qam()) goto L31;
        return;
    L31:
        throw new vpf("Not all bits consumed: " + r5 + '/' + r10.qam());
    }

    static int qam(int r3) {
        return 32 - Integer.numberOfLeadingZeros(r3);
    }

    static int qam(int r3, int r4) {
        if (r4 == 0) goto L9;
        int r5 = qam(r4);
        int r6 = r3 << (r5 - 1);
    L5:
        if (qam(r6) < r5) goto L7;
        r6 = r6 ^ (r4 << (qam(r6) - r5));
        goto L5
    L7:
        return r6;
    L9:
        throw new IllegalArgumentException("0 polynomial");
    }

    static void qam(qgq r3, int r4, qam r5) throws vpf {
        if (qi.qam(r4) == false) goto L10;
        int r6 = (r3.qam() << 3) | r4;
        r5.qam(r6, 5);
        r5.qam(qam(r6, 1335), 10);
        qam r7 = new qam();
        r7.qam(21522, 15);
        r5.nf(r7);
        if (r5.qam() != 15) goto L8;
        return;
    L8:
        throw new vpf("should not happen but we got: " + r5.qam());
    L10:
        throw new vpf("Invalid mask pattern");
    }

    static void qam(bb r3, qam r4) throws vpf {
        r4.qam(r3.qam(), 6);
        r4.qam(qam(r3.qam(), 7973), 12);
        if (r4.qam() != 18) goto L6;
        return;
    L6:
        throw new vpf("should not happen but we got: " + r4.qam());
    }

    private static void qam(int r4, int r5, lej r6) throws vpf {
        int r3 = 0;
    L4:
        if (r3 >= 8) goto L10;
        int r7 = r4 + r3;
        if (nf(r6.qam(r7, r5)) == false) goto L9;
        r6.qam(r7, r5, 0);
        r3 = r3 + 1;
        goto L4
    L9:
        throw new vpf();
    }
}
