package com.mbridge.msdk.config.dynamic.utils.image;

import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    static {
    }

    public static Bitmap a(Bitmap r37, int r38, boolean r39) {
        int r3 = r38;
        if (r39 == false) goto L5;
        Bitmap r4 = r37;
    L6:
        if (r3 >= 1) goto L9;
        return null;
    L9:
        int r6 = r4.getWidth();
        int r10 = r4.getHeight();
        int r5 = r6 * r10;
        int[] r7 = new int[r5];
        r4.getPixels(r7, 0, r6, 0, 0, r6, r10);
        int r8 = r6 - 1;
        int r9 = r10 - 1;
        int r11 = r3 + r3;
        int r12 = r11 + 1;
        int[] r13 = new int[r5];
        int[] r14 = new int[r5];
        int[] r15 = new int[r5];
        int[] r16 = new int[Math.max(r6, r10)];
        int r17 = (r11 + 2) >> 1;
        int r18 = r17 * r17;
        int r19 = r18 * 256;
        int[] r20 = new int[r19];
        int r310 = 0;
        int r110 = 0;
    L10:
        if (r110 >= r19) goto L12;
        r20[r110] = r110 / r18;
        r110 = r110 + 1;
        goto L10
    L12:
        int[][] r21 = (int[][]) Array.newInstance(Integer.TYPE, new int[]{r12, 3});
        int r111 = r3 + 1;
        int r112 = 0;
        int r113 = 0;
        int r114 = 0;
    L13:
        if (r112 >= r10) goto L30;
        int[] r115 = r20;
        int r22 = -r3;
        int r23 = r310;
        int r24 = r23;
        int r25 = r24;
        int r26 = r25;
        int r27 = r26;
        int r28 = r27;
        int r29 = r28;
        int r210 = r29;
        int r211 = r210;
    L16:
        if (r22 > r3) goto L22;
        int[] r31 = r15;
        Bitmap r32 = r4;
        int r30 = r310;
        int r33 = r7[r113 + Math.min(r8, Math.max(r22, r30))];
        int[] r34 = r21[r22 + r3];
        r34[r30] = (r33 & 16711680) >> 16;
        r34[1] = (r33 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        r34[2] = r33 & 255;
        int r35 = r111 - Math.abs(r22);
        int r36 = r34[r30];
        r24 = r24 + (r36 * r35);
        int r40 = r34[1];
        r23 = r23 + (r40 * r35);
        int r311 = r34[2];
        r211 = r211 + (r35 * r311);
        if (r22 <= 0) goto L20;
        r28 = r28 + r36;
        r29 = r29 + r40;
        r210 = r210 + r311;
    L21:
        r22 = r22 + 1;
        r15 = r31;
        r4 = r32;
        r310 = 0;
        goto L16
    L20:
        r27 = r27 + r36;
        r26 = r26 + r40;
        r25 = r25 + r311;
        goto L21
    L22:
        int[] r312 = r15;
        Bitmap r313 = r4;
        int r41 = r3;
        int r42 = 0;
    L23:
        if (r42 >= r6) goto L29;
        r13[r113] = r115[r24];
        r14[r113] = r115[r23];
        r312[r113] = r115[r211];
        int r212 = r24 - r27;
        int r213 = r23 - r26;
        int r214 = r211 - r25;
        int[] r43 = r21[((r41 - r3) + r12) % r12];
        int r215 = r27 - r43[0];
        int r216 = r26 - r43[1];
        int r217 = r25 - r43[2];
        if (r112 != 0) goto L27;
        int r314 = r42;
        r16[r314] = Math.min((r42 + r3) + 1, r8);
    L28:
        int r44 = r7[r114 + r16[r314]];
        int r315 = (r44 & 16711680) >> 16;
        r43[0] = r315;
        int r316 = (r44 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        r43[1] = r316;
        int r45 = r44 & 255;
        r43[2] = r45;
        int r218 = r28 + r315;
        int r219 = r29 + r316;
        int r220 = r210 + r45;
        r24 = r212 + r218;
        r23 = r213 + r219;
        r211 = r214 + r220;
        r41 = (r41 + 1) % r12;
        int[] r46 = r21[r41 % r12];
        int r47 = r46[0];
        r27 = r215 + r47;
        int r317 = r46[1];
        r26 = r216 + r317;
        int r48 = r46[2];
        r25 = r217 + r48;
        r28 = r218 - r47;
        r29 = r219 - r317;
        r210 = r220 - r48;
        r113 = r113 + 1;
        r42 = r314 + 1;
        goto L23
    L27:
        r314 = r42;
        goto L28
    L29:
        r114 = r114 + r6;
        r112 = r112 + 1;
        r20 = r115;
        r15 = r312;
        r4 = r313;
        r310 = 0;
        goto L13
    L30:
        int[] r116 = r20;
        int[] r318 = r15;
        Bitmap r319 = r4;
        int r49 = 0;
    L31:
        if (r49 >= r6) goto L48;
        int r50 = -r3;
        int r221 = r49;
        int r51 = r50 * r6;
        int r52 = 0;
        int r53 = 0;
        int r117 = 0;
        int r118 = 0;
        int r119 = 0;
        int r222 = 0;
        int r223 = 0;
        int r224 = 0;
        int r225 = 0;
    L33:
        if (r50 > r3) goto L41;
        int r226 = Math.max(0, r51) + r221;
        int[] r227 = r21[r50 + r38];
        r227[0] = r13[r226];
        r227[1] = r14[r226];
        r227[2] = r318[r226];
        int r54 = r111 - Math.abs(r50);
        r53 = r53 + (r13[r226] * r54);
        r52 = r52 + (r14[r226] * r54);
        r225 = r225 + (r318[r226] * r54);
        if (r50 <= 0) goto L37;
        r222 = r222 + r227[0];
        r223 = r223 + r227[1];
        r224 = r224 + r227[2];
    L38:
        if (r50 >= r9) goto L40;
        r51 = r51 + r6;
    L40:
        r50 = r50 + 1;
        r3 = r38;
        goto L33
    L37:
        r119 = r119 + r227[0];
        r118 = r118 + r227[1];
        r117 = r117 + r227[2];
        goto L38
    L41:
        int r55 = r38;
        int r56 = r225;
        int r228 = r221;
        int r57 = 0;
    L42:
        if (r57 >= r10) goto L47;
        r7[r228] = (((r7[r228] & ViewCompat.MEASURED_STATE_MASK) | (r116[r53] << 16)) | (r116[r52] << 8)) | r116[r56];
        int r58 = r53 - r119;
        int r59 = r52 - r118;
        int r60 = r56 - r117;
        int[] r229 = r21[((r55 - r38) + r12) % r12];
        int r120 = r119 - r229[0];
        int r121 = r118 - r229[1];
        int r122 = r117 - r229[2];
        int r230 = r55;
        if (r221 != 0) goto L46;
        r16[r57] = Math.min(r57 + r111, r9) * r6;
    L46:
        int r61 = r221 + r16[r57];
        int r231 = r13[r61];
        r229[0] = r231;
        int r232 = r14[r61];
        r229[1] = r232;
        int r62 = r318[r61];
        r229[2] = r62;
        int r233 = r222 + r231;
        int r234 = r223 + r232;
        int r235 = r224 + r62;
        r53 = r58 + r233;
        r52 = r59 + r234;
        r56 = r60 + r235;
        r55 = (r230 + 1) % r12;
        int[] r236 = r21[r55];
        int r237 = r236[0];
        r119 = r120 + r237;
        int r238 = r236[1];
        r118 = r121 + r238;
        int r239 = r236[2];
        r117 = r122 + r239;
        r222 = r233 - r237;
        r223 = r234 - r238;
        r224 = r235 - r239;
        r228 = r228 + r6;
        r57 = r57 + 1;
        goto L42
    L47:
        r49 = r221 + 1;
        r3 = r38;
        goto L31
    L48:
        r319.setPixels(r7, 0, r6, 0, 0, r6, r10);
        return r319;
    L5:
        r4 = r37.copy(r37.getConfig(), true);
        goto L6
    }

    public static Bitmap a(Bitmap r3, int r4) {
        if (r4 > 0) goto L5;
        r4 = 10;
    L5:
        return a(Bitmap.createScaledBitmap(r3, r3.getWidth() / r4, r3.getHeight() / r4, false), 8, true);
    }
}
