package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class PathParser {
    private static final String LOGTAG = "PathParser";

    private static class ExtractFloatResult {
        int mEndPosition;
        boolean mEndWithNegOrDot;

        ExtractFloatResult() {
        }
    }

    public static class PathDataNode {
        private final float[] mParams;
        private char mType;

        PathDataNode(char r3, float[] r4) {
            this.mType = r3;
            this.mParams = r4;
        }

        static /* synthetic */ char access$000(PathDataNode r3) {
            return r3.mType;
        }

        static /* synthetic */ char access$002(PathDataNode r3, char r4) {
            r3.mType = r4;
            return r4;
        }

        static /* synthetic */ float[] access$100(PathDataNode r3) {
            return r3.mParams;
        }

        static /* synthetic */ void access$200(Path r3, float[] r4, char r5, char r6, float[] r7) {
            addCommand(r3, r4, r5, r6, r7);
        }

        private static void addCommand(Path r26, float[] r27, char r28, char r29, float[] r30) {
            Path r3 = r26;
            boolean r12 = false;
            float r4 = r27[0];
            boolean r13 = true;
            float r5 = r27[1];
            char r14 = 2;
            float r6 = r27[2];
            char r15 = 3;
            float r7 = r27[3];
            float r8 = r27[4];
            float r9 = r27[5];
            switch(r29) {
                case 65: goto L10;
                case 67: goto L8;
                case 72: goto L7;
                case 76: goto L4;
                case 77: goto L4;
                case 81: goto L6;
                case 83: goto L6;
                case 84: goto L4;
                case 86: goto L7;
                case 90: goto L5;
                case 97: goto L10;
                case 99: goto L8;
                case 104: goto L7;
                case 108: goto L4;
                case 109: goto L4;
                case 113: goto L6;
                case 115: goto L6;
                case 116: goto L4;
                case 118: goto L7;
                case 122: goto L5;
                default: goto L4;
            };
        L4:
            int r18 = 2;
        L11:
            float r10 = r4;
            float r11 = r5;
            float r19 = r8;
            float r20 = r9;
            int r16 = 0;
            char r17 = r28;
        L13:
            if (r16 >= r30.length) goto L128;
            if (r29 != 'A') goto L17;
            float r21 = r10;
            float r22 = r11;
            boolean r23 = r12;
            boolean r24 = r13;
            char r25 = r14;
            char r210 = r15;
            int r110 = r16;
            int r111 = r110 + 5;
            float r31 = r30[r111];
            int r112 = r110 + 6;
            float r32 = r30[r112];
            float r33 = r30[r110];
            float r34 = r30[r110 + 1];
            float r35 = r30[r110 + 2];
            if (r30[r110 + 3] == 0.0f) goto L120;
            boolean r36 = r24;
        L122:
            if (r30[r110 + 4] == 0) goto L125;
            boolean r37 = r24;
        L126:
            drawArc(r26, r21, r22, r31, r32, r33, r34, r35, r36, r37);
            r6 = r30[r111];
            r10 = r6;
            r7 = r30[r112];
            r11 = r7;
        L127:
            r16 = r110 + r18;
            r3 = r26;
            r17 = r29;
            r12 = r23;
            r13 = r24;
            r14 = r25;
            r15 = r210;
            goto L13
        L125:
            r37 = r23;
            goto L126
        L120:
            r36 = r23;
            goto L122
        L17:
            if (r29 != 'C') goto L19;
            r23 = r12;
            r24 = r13;
            r25 = r14;
            r210 = r15;
            r110 = r16;
            int r38 = r110 + 2;
            int r39 = r110 + 3;
            int r40 = r110 + 4;
            int r113 = r110 + 5;
            r3.cubicTo(r30[r110], r30[r110 + 1], r30[r38], r30[r39], r30[r40], r30[r113]);
            float r41 = r30[r40];
            float r42 = r30[r113];
            float r43 = r30[r38];
            float r44 = r30[r39];
            r10 = r41;
            r11 = r42;
            r7 = r44;
            r6 = r43;
            goto L127
        L19:
            if (r29 != 'H') goto L21;
            r23 = r12;
            r24 = r13;
            r25 = r14;
            r210 = r15;
            r110 = r16;
            r3.lineTo(r30[r110], r11);
            r10 = r30[r110];
            goto L127
        L21:
            if (r29 == 'Q') goto L114;
            r23 = r12;
            if (r29 != 'V') goto L25;
            r24 = r13;
            r25 = r14;
            r210 = r15;
            r110 = r16;
            r3.lineTo(r10, r30[r110]);
            float r45 = r30[r110];
        L81:
            r11 = r45;
            goto L127
        L25:
            if (r29 != 'a') goto L27;
            r24 = r13;
            r25 = r14;
            r210 = r15;
            int r114 = r16 + 5;
            float r46 = r30[r114] + r10;
            int r115 = r16 + 6;
            float r47 = r30[r115] + r11;
            float r48 = r30[r16];
            float r49 = r30[r16 + 1];
            float r50 = r30[r16 + 2];
            if (r30[r16 + 3] == 0.0f) goto L106;
            boolean r51 = r24;
        L107:
            r110 = r16;
            if (r30[r16 + 4] == 0) goto L111;
            boolean r52 = r24;
        L110:
            float r53 = r10;
            drawArc(r26, r53, r11, r46, r47, r48, r49, r50, r51, r52);
            r10 = r53 + r30[r114];
            r11 = r11 + r30[r115];
            r6 = r10;
            r7 = r11;
            goto L127
        L111:
            r52 = r23;
            goto L110
        L106:
            r51 = r23;
            goto L107
        L27:
            if (r29 == 'c') goto L102;
            r24 = r13;
            if (r29 != 'h') goto L31;
            r25 = r14;
            r210 = r15;
            r3.rLineTo(r30[r16], 0.0f);
            r10 = r10 + r30[r16];
        L48:
            r110 = r16;
            goto L127
        L31:
            if (r29 == 'q') goto L100;
            r25 = r14;
            if (r29 != 'v') goto L35;
            r210 = r15;
            r3.rLineTo(0.0f, r30[r16]);
            float r54 = r30[r16];
        L74:
            r11 = r11 + r54;
            goto L48
        L35:
            if (r29 != 'L') goto L37;
            r210 = r15;
            int r55 = r16 + 1;
            r3.lineTo(r30[r16], r30[r55]);
            float r56 = r30[r16];
            float r57 = r30[r55];
        L96:
            r10 = r56;
            r11 = r57;
            goto L48
        L37:
            if (r29 == 'M') goto L93;
            r210 = r15;
            if (r29 != 'S') goto L41;
            if (r17 == 'c') goto L90;
            if (r17 == 's') goto L90;
            if (r17 == 'C') goto L90;
            if (r17 == 'S') goto L90;
        L89:
            float r58 = r10;
            float r59 = r11;
            int r60 = r16 + 1;
            int r61 = r16 + 2;
            int r116 = r16 + 3;
            r3.cubicTo(r58, r59, r30[r16], r30[r60], r30[r61], r30[r116]);
            float r62 = r30[r16];
            float r63 = r30[r60];
            r10 = r30[r61];
            r11 = r30[r116];
            r110 = r16;
        L92:
            r6 = r62;
            r7 = r63;
        L90:
            r10 = (r10 * 2.0f) - r6;
            r11 = (r11 * 2.0f) - r7;
            goto L89
        L41:
            if (r29 != 'T') goto L43;
            if (r17 == 'q') goto L79;
            if (r17 == 't') goto L79;
            if (r17 == 'Q') goto L79;
            if (r17 == 'T') goto L79;
        L80:
            int r64 = r16 + 1;
            r3.quadTo(r10, r11, r30[r16], r30[r64]);
            float r65 = r30[r16];
            r45 = r30[r64];
            r6 = r10;
            r7 = r11;
            r110 = r16;
            r10 = r65;
        L79:
            r10 = (r10 * 2.0f) - r6;
            r11 = (r11 * 2.0f) - r7;
            goto L80
        L43:
            if (r29 != 'l') goto L45;
            int r66 = r16 + 1;
            r3.rLineTo(r30[r16], r30[r66]);
            r10 = r10 + r30[r16];
            r54 = r30[r66];
            goto L74
        L45:
            if (r29 == 'm') goto L68;
            if (r29 == 's') goto L57;
            if (r29 != 't') goto L48;
            if (r17 == 'q') goto L55;
            if (r17 == 't') goto L55;
            if (r17 == 'Q') goto L55;
            if (r17 == 'T') goto L55;
            float r67 = 0.0f;
            float r68 = 0.0f;
        L56:
            int r69 = r16 + 1;
            r3.rQuadTo(r68, r67, r30[r16], r30[r69]);
            float r70 = r68 + r10;
            float r71 = r67 + r11;
            r10 = r10 + r30[r16];
            r11 = r11 + r30[r69];
            r7 = r71;
            r6 = r70;
        L55:
            r68 = r10 - r6;
            r67 = r11 - r7;
            goto L56
        L57:
            if (r17 == 'c') goto L65;
            if (r17 == 's') goto L65;
            if (r17 == 'C') goto L65;
            if (r17 == 'S') goto L65;
            float r72 = 0.0f;
            float r73 = 0.0f;
        L66:
            int r117 = r16 + 1;
            int r118 = r16 + 2;
            int r119 = r16 + 3;
            r3.rCubicTo(r72, r73, r30[r16], r30[r117], r30[r118], r30[r119]);
            float r74 = r30[r16] + r10;
            float r75 = r30[r117] + r11;
            r10 = r10 + r30[r118];
            float r76 = r30[r119];
        L67:
            r11 = r11 + r76;
            r6 = r74;
            r7 = r75;
        L65:
            r73 = r11 - r7;
            r72 = r10 - r6;
            goto L66
        L68:
            float r77 = r30[r16];
            r10 = r10 + r77;
            float r78 = r30[r16 + 1];
            r11 = r11 + r78;
            if (r16 <= 0) goto L71;
            r3.rLineTo(r77, r78);
            goto L48
        L71:
            r3.rMoveTo(r77, r78);
            r19 = r10;
        L72:
            r20 = r11;
            goto L48
        L93:
            r210 = r15;
            r56 = r30[r16];
            r57 = r30[r16 + 1];
            if (r16 <= 0) goto L97;
            r3.lineTo(r56, r57);
            goto L96
        L97:
            r3.moveTo(r56, r57);
            r10 = r56;
            r19 = r10;
            r11 = r57;
            goto L72
        L100:
            r25 = r14;
            r210 = r15;
            int r79 = r16 + 1;
            int r80 = r16 + 2;
            int r81 = r16 + 3;
            r3.rQuadTo(r30[r16], r30[r79], r30[r80], r30[r81]);
            r74 = r30[r16] + r10;
            r75 = r30[r79] + r11;
            r10 = r10 + r30[r80];
            r76 = r30[r81];
            goto L67
        L102:
            r24 = r13;
            r25 = r14;
            r210 = r15;
            int r120 = r16 + 2;
            int r121 = r16 + 3;
            int r122 = r16 + 4;
            int r123 = r16 + 5;
            r3.rCubicTo(r30[r16], r30[r16 + 1], r30[r120], r30[r121], r30[r122], r30[r123]);
            float r82 = r30[r120] + r10;
            float r83 = r30[r121] + r11;
            r10 = r10 + r30[r122];
            r11 = r11 + r30[r123];
            r6 = r82;
            r7 = r83;
            goto L48
        L114:
            r23 = r12;
            r24 = r13;
            r25 = r14;
            r210 = r15;
            r110 = r16;
            int r84 = r110 + 1;
            int r85 = r110 + 2;
            int r86 = r110 + 3;
            r3.quadTo(r30[r110], r30[r84], r30[r85], r30[r86]);
            r62 = r30[r110];
            r63 = r30[r84];
            r10 = r30[r85];
            r11 = r30[r86];
            goto L92
        L128:
            r27[r12 ? 1 : 0] = r10;
            r27[r13 ? 1 : 0] = r11;
            r27[r14] = r6;
            r27[r15] = r7;
            r27[4] = r19;
            r27[5] = r20;
            return;
        L5:
            r3.close();
            r3.moveTo(r8, r9);
            r4 = r8;
            r6 = r4;
            r5 = r9;
            r7 = r5;
            goto L4
        L6:
            r18 = 4;
            goto L11
        L7:
            r18 = 1;
            goto L11
        L8:
            int r87 = 6;
        L9:
            r18 = r87;
            goto L11
        L10:
            r87 = 7;
            goto L9
        }

        private static void arcToBezier(Path r46, double r47, double r49, double r51, double r53, double r55, double r57, double r59, double r61, double r63) {
            double r3 = r51;
            int r4 = (int) Math.ceil(Math.abs((r63 * 4.0d) / 3.141592653589793d));
            double r5 = Math.cos(r59);
            double r7 = Math.sin(r59);
            double r9 = Math.cos(r61);
            double r11 = Math.sin(r61);
            double r13 = -r3;
            double r15 = r13 * r5;
            double r19 = r53 * r7;
            double r17 = (r15 * r11) - (r19 * r9);
            double r14 = r13 * r7;
            double r21 = r53 * r5;
            double r12 = (r11 * r14) + (r9 * r21);
            double r10 = r63 / ((double) r4);
            double r25 = r12;
            double r27 = r17;
            int r6 = 0;
            double r16 = r55;
            double r18 = r57;
            double r23 = r61;
        L3:
            if (r6 >= r4) goto L5;
            double r31 = r23 + r10;
            double r33 = Math.sin(r31);
            double r35 = Math.cos(r31);
            double r8 = (r47 + ((r3 * r5) * r35)) - (r19 * r33);
            int r54 = r6;
            double r20 = (r49 + ((r51 * r7) * r35)) + (r21 * r33);
            double r37 = (r15 * r33) - (r19 * r35);
            double r34 = (r33 * r14) + (r35 * r21);
            double r24 = r31 - r23;
            double r36 = Math.tan(r24 / 2.0d);
            double r26 = (Math.sin(r24) * (Math.sqrt(((r36 * 3.0d) * r36) + 4.0d) - 1.0d)) / 3.0d;
            double r110 = r16 + (r27 * r26);
            int r28 = r4;
            r46.rLineTo(0.0f, 0.0f);
            r46.cubicTo((float) r110, (float) (r18 + (r25 * r26)), (float) (r8 - (r26 * r37)), (float) (r20 - (r26 * r34)), (float) r8, (float) r20);
            r7 = r7;
            r10 = r10;
            r16 = r8;
            r14 = r14;
            r23 = r31;
            r25 = r34;
            r5 = r5;
            r3 = r51;
            r18 = r20;
            r6 = r54 + 1;
            r4 = r28;
            r27 = r37;
            goto L3
        }

        private static void drawArc(Path r43, float r44, float r45, float r46, float r47, float r48, float r49, float r50, boolean r51, boolean r52) {
            double r19 = Math.toRadians(r50);
            double r4 = Math.cos(r19);
            double r8 = Math.sin(r19);
            double r10 = r44;
            double r14 = r45;
            double r11 = r48;
            double r13 = ((r10 * r4) + (r14 * r8)) / r11;
            double r15 = r49;
            double r3 = ((((double) (-r44)) * r8) + (r14 * r4)) / r15;
            double r5 = r47;
            double r25 = ((((double) r46) * r4) + (r5 * r8)) / r11;
            double r6 = ((((double) (-r46)) * r8) + (r5 * r4)) / r15;
            double r27 = r13 - r25;
            double r29 = r3 - r6;
            double r31 = (r13 + r25) / 2.0d;
            double r35 = (r3 + r6) / 2.0d;
            double r7 = (r27 * r27) + (r29 * r29);
            if (r7 != 0.0d) goto L6;
            Log.w(PathParser.LOGTAG, " Points are coincident");
            return;
        L6:
            double r37 = (1.0d / r7) - 0.25d;
            if (r37 >= 0.0d) goto L10;
            Log.w(PathParser.LOGTAG, "Points are too far apart " + r7);
            float r9 = (float) (Math.sqrt(r7) / 1.99999d);
            drawArc(r43, r44, r45, r46, r47, r48 * r9, r9 * r49, r50, r51, r52);
            return;
        L10:
            double r12 = Math.sqrt(r37);
            double r28 = r27 * r12;
            double r16 = r12 * r29;
            if (r51 != r52) goto L13;
            double r32 = r31 - r16;
            double r36 = r35 + r28;
        L14:
            double r21 = Math.atan2(r3 - r36, r13 - r32);
            double r17 = Math.atan2(r6 - r36, r25 - r32) - r21;
            if (r17 < 0.0d) goto L17;
            boolean r18 = true;
        L18:
            if (r52 == r18) goto L24;
            if (r17 <= 0.0d) goto L23;
            r17 = r17 - 6.283185307179586d;
            goto L24
        L23:
            r17 = r17 + 6.283185307179586d;
        L24:
            double r33 = r32 * r11;
            double r38 = r36 * r15;
            arcToBezier(r43, (r33 * r4) - (r38 * r8), (r33 * r8) + (r38 * r4), r11, r15, r10, r14, r19, r21, r17);
            return;
        L17:
            r18 = false;
            goto L18
        L13:
            r32 = r31 + r16;
            r36 = r35 - r28;
            goto L14
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public static void nodesToPath(@NonNull PathDataNode[] r3, @NonNull Path r4) {
            PathParser.nodesToPath(r3, r4);
        }

        @NonNull
        public float[] getParams() {
            return this.mParams;
        }

        public char getType() {
            return this.mType;
        }

        public void interpolatePathDataNode(@NonNull PathDataNode r5, @NonNull PathDataNode r6, float r7) {
            this.mType = r5.mType;
            int r3 = 0;
        L3:
            float[] r4 = r5.mParams;
            if (r3 >= r4.length) goto L6;
            this.mParams[r3] = (r4[r3] * (1.0f - r7)) + (r6.mParams[r3] * r7);
            r3 = r3 + 1;
            goto L3
        }

        PathDataNode(PathDataNode r3) {
            this.mType = r3.mType;
            float[] r4 = r3.mParams;
            this.mParams = PathParser.copyOfRange(r4, 0, r4.length);
        }
    }

    private PathParser() {
    }

    private static void addNode(ArrayList<PathDataNode> r3, char r4, float[] r5) {
        r3.add(new PathDataNode(r4, r5));
    }

    public static boolean canMorph(@Nullable PathDataNode[] r4, @Nullable PathDataNode[] r5) {
        if (r4 == null) goto L21;
        if (r5 == null) goto L21;
        if (r4.length == r5.length) goto L9;
        return false;
    L9:
        int r3 = 0;
    L11:
        if (r3 >= r4.length) goto L19;
        if (PathDataNode.access$000(r4[r3]) != PathDataNode.access$000(r5[r3])) goto L18;
        if (PathDataNode.access$100(r4[r3]).length != PathDataNode.access$100(r5[r3]).length) goto L18;
        r3 = r3 + 1;
    L18:
        return false;
    L19:
        return true;
    L21:
        return false;
    }

    static float[] copyOfRange(float[] r3, int r4, int r5) {
        if (r4 > r5) goto L11;
        int r6 = r3.length;
        if (r4 < 0) goto L9;
        if (r4 > r6) goto L9;
        int r7 = r5 - r4;
        int r8 = Math.min(r7, r6 - r4);
        float[] r9 = new float[r7];
        System.arraycopy(r3, r4, r9, 0, r8);
        return r9;
    L9:
        throw new ArrayIndexOutOfBoundsException();
    L11:
        throw new IllegalArgumentException();
    }

    @NonNull
    public static PathDataNode[] createNodesFromPathData(@NonNull String r7) {
        ArrayList r3 = new ArrayList();
        int r4 = 0;
        int r5 = 1;
    L4:
        if (r5 >= r7.length()) goto L10;
        int r6 = nextStart(r7, r5);
        String r8 = r7.substring(r4, r6).trim();
        if (r8.isEmpty() == true) goto L8;
        addNode(r3, r8.charAt(0), getFloats(r8));
    L8:
        r4 = r6;
        r5 = r6 + 1;
        goto L4
    L10:
        if ((r5 - r4) != 1) goto L15;
        if (r4 >= r7.length()) goto L15;
        addNode(r3, r7.charAt(r4), new float[0]);
    L15:
        return (PathDataNode[]) r3.toArray(new PathDataNode[0]);
    }

    @NonNull
    public static Path createPathFromPathData(@NonNull String r4) {
        Path r3 = new Path();
        PathDataNode.nodesToPath(createNodesFromPathData(r4), r3);     // Catch: RuntimeException -> L5
        return r3;
    L5:
        e = move-exception;
        throw new RuntimeException("Error in parsing " + r4, e);
    }

    @NonNull
    public static PathDataNode[] deepCopyNodes(@NonNull PathDataNode[] r4) {
        PathDataNode[] r3 = new PathDataNode[r4.length];
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L6;
        r3[r5] = new PathDataNode(r4[r5]);
        r5 = r5 + 1;
        goto L4
    L6:
        return r3;
    }

    private static void extract(String r8, int r9, ExtractFloatResult r10) {
        r10.mEndWithNegOrDot = false;
        int r3 = r9;
        boolean r4 = false;
        boolean r5 = false;
        boolean r6 = false;
    L4:
        if (r3 >= r8.length()) goto L25;
        char r7 = r8.charAt(r3);
        if (r7 != ' ') goto L8;
    L16:
        r4 = false;
        r6 = true;
    L22:
        if (r6 == true) goto L25;
        r3 = r3 + 1;
        goto L4
    L8:
        if (r7 != 'E') goto L10;
    L21:
        r4 = true;
        goto L22
    L10:
        if (r7 == 'e') goto L21;
        switch(r7) {
            case 44: goto L16;
            case 45: goto L17;
            case 46: goto L13;
            default: goto L30;
        };
    L13:
        if (r5 == true) goto L15;
        r4 = false;
        r5 = true;
        goto L22
    L15:
        r10.mEndWithNegOrDot = true;
        goto L16
    L17:
        if (r3 == r9) goto L20;
        if (r4 == true) goto L29;
        r10.mEndWithNegOrDot = true;
        goto L16
    L29:
        r4 = false;
        goto L22
    L20:
        r4 = false;
        goto L22
    L30:
        r4 = false;
    L25:
        r10.mEndPosition = r3;
    }

    private static float[] getFloats(String r8) {
        if (r8.charAt(0) == 'z') goto L23;
        if (r8.charAt(0) == 'Z') goto L23;
        float[] r3 = new float[r8.length()];     // Catch: NumberFormatException -> L12
        ExtractFloatResult r4 = new ExtractFloatResult();     // Catch: NumberFormatException -> L12
        int r5 = r8.length();     // Catch: NumberFormatException -> L12
        int r6 = 1;
        int r7 = 0;
    L8:
        if (r6 >= r5) goto L18;
        extract(r8, r6, r4);     // Catch: NumberFormatException -> L12
        int r9 = r4.mEndPosition;     // Catch: NumberFormatException -> L12
        if (r6 >= r9) goto L15;
        r3[r7] = Float.parseFloat(r8.substring(r6, r9));     // Catch: NumberFormatException -> L12
        r7 = r7 + 1;     // Catch: NumberFormatException -> L12
    L15:
        if (r4.mEndWithNegOrDot == true) goto L16;
        r6 = r9 + 1;     // Catch: NumberFormatException -> L12
        goto L8
    L16:
        r6 = r9;
        goto L8
    L18:
        return copyOfRange(r3, 0, r7);
    L12:
        e = move-exception;
        throw new RuntimeException("error in parsing \"" + r8 + "\"", e);
    L23:
        return new float[0];
    }

    public static void interpolatePathDataNodes(@NonNull PathDataNode[] r3, float r4, @NonNull PathDataNode[] r5, @NonNull PathDataNode[] r6) {
        if (interpolatePathDataNodes(r3, r5, r6, r4) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
    }

    private static int nextStart(String r3, int r4) {
    L3:
        if (r4 >= r3.length()) goto L14;
        char r5 = r3.charAt(r4);
        if (((r5 - 'A') * (r5 - 'Z')) <= 0) goto L9;
        if (((r5 - 'a') * (r5 - 'z')) <= 0) goto L9;
    L13:
        r4 = r4 + 1;
    L9:
        if (r5 == 'e') goto L13;
        if (r5 == 'E') goto L13;
    L14:
        return r4;
    }

    public static void nodesToPath(@NonNull PathDataNode[] r7, @NonNull Path r8) {
        float[] r3 = new float[6];
        int r4 = r7.length;
        char r5 = 'm';
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        PathDataNode r9 = r7[r6];
        PathDataNode.access$200(r8, r3, r5, PathDataNode.access$000(r9), PathDataNode.access$100(r9));
        r5 = PathDataNode.access$000(r9);
        r6 = r6 + 1;
        goto L3
    }

    public static void updateNodes(@NonNull PathDataNode[] r5, @NonNull PathDataNode[] r6) {
        int r3 = 0;
    L4:
        if (r3 >= r6.length) goto L10;
        PathDataNode.access$002(r5[r3], PathDataNode.access$000(r6[r3]));
        int r4 = 0;
    L7:
        if (r4 >= PathDataNode.access$100(r6[r3]).length) goto L9;
        PathDataNode.access$100(r5[r3])[r4] = PathDataNode.access$100(r6[r3])[r4];
        r4 = r4 + 1;
        goto L7
    L9:
        r3 = r3 + 1;
        goto L4
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static boolean interpolatePathDataNodes(@NonNull PathDataNode[] r4, @NonNull PathDataNode[] r5, @NonNull PathDataNode[] r6, float r7) {
        if (r4.length != r5.length) goto L15;
        if (r5.length != r6.length) goto L15;
        int r3 = 0;
        if (canMorph(r5, r6) == true) goto L10;
        return false;
    L10:
        if (r3 >= r4.length) goto L12;
        r4[r3].interpolatePathDataNode(r5[r3], r6[r3], r7);
        r3 = r3 + 1;
        goto L10
    L12:
        return true;
    L15:
        throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes must have the same length");
    }
}
