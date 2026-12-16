package ads_mobile_sdk;

import android.util.Base64;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class pe4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f12301a = null;

    static {
        int[] r3 = new int[g50.a(((~1851445950) & 564498816) | 1429233755, (1851445950 & 680367496) | 1600785960, -601319793, 242562914) ^ (382926234 % 129183332)];
        r3[0] = 1612548114;
        r3[1] = 48721154;
        r3[2] = -644182789;
        r3[3] = 1279563090;
        f12301a = r3;
    }

    public static String a(String r32) {
        int r3 = g50.a(((~1702943003) & 814688136) | 1149507931, (1702943003 & 806043264) | 1183897650, -1209434690, 167821253) ^ (1704572553 % 1482841197);
        int r4 = 0;
        byte[] r5 = Base64.decode(r32, 0);
        byte[] r6 = new byte[r3];
        int r7 = 0;
    L4:
        if (r7 >= r5.length) goto L22;
        int r8 = r7 % r3;
        if (r8 != 0) goto L19;
        int r9 = r7 >>> 3;
        int r10 = r4;
        int r11 = r10;
        int r12 = r11;
        int r13 = r12;
        int r14 = r13;
        int r15 = r14;
        int r16 = r15;
        int r17 = r16;
        int r18 = r17;
        int r19 = r18;
        int r20 = r19;
        int r21 = r20;
        int r22 = r21;
        int r23 = r22;
        int r24 = r23;
        int r25 = r24;
        int r26 = r25;
        int r27 = r26;
        int r28 = 1053713271;
    L9:
        if (r28 != 685549484) goto L10;
        int r29 = 1021240517 + r28;
        r28 = r28 + 1316595045;
        if (r10 < r11) goto L9;
        r28 = r29;
        goto L9
    L10:
        if (r28 != 1053713271) goto L12;
        r13 = g50.a(((~114723506) & 2048083089) | 1082503531, (114723506 & (-1172683342)) | (-2136108698), 164722868, 34563124) ^ (1737518944 % 282828202);
        r28 = r28 - 368163787;
        r16 = 3;
        r11 = 64;
        r14 = 4;
        r17 = 5;
        r18 = 1340169305;
        r19 = 11;
        r25 = 255;
        r24 = 8;
        r26 = 2;
        r23 = 16;
        r22 = 6;
        r20 = 7;
        r21 = 24;
        r12 = r9;
        r10 = r27;
        r15 = r10;
        goto L9
    L12:
        if (r28 != 2002144529) goto L13;
        int r210 = r12 >>> r17;
        int[] r31 = f12301a;
        r13 = r13 + (((r12 << r14) ^ (r210 + r12)) ^ (r15 + r31[r15 & r16]));
        r15 = r15 + r18;
        r12 = r12 + (((r13 << r14) ^ (r210 + r13)) ^ (r15 + r31[(r15 >> r19) & r16]));
        r10 = r10 + 1;
        r28 = r28 - 1316595045;
        goto L9
    L13:
        r6[r27] = (byte) (((r13 & r25) << r21) >> r21);
        r6[1] = (byte) ((((r13 >> r24) & r25) << r21) >> r21);
        r6[r26] = (byte) ((((r13 >> r23) & r25) << r21) >> r21);
        r6[r16] = (byte) (r13 >> r21);
        r6[r14] = (byte) (((r12 & r25) << r21) >> r21);
        r6[r17] = (byte) ((((r12 >> r24) & r25) << r21) >> r21);
        r6[r22] = (byte) ((((r12 >> r23) & r25) << r21) >> r21);
        r6[r20] = (byte) (r12 >> r21);
    L20:
        r5[r7] = (byte) (((r5[r7] ^ r6[r8]) << 24) >> 24);
        r7 = r7 + 1;
        r4 = r27;
        goto L4
    L19:
        r27 = r4;
        goto L20
    L22:
        return new String(r5, Charset.defaultCharset());
    }
}
