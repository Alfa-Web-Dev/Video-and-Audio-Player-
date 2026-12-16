package com.bytedance.sdk.openadsdk.as;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
final class mug {
    private final jdl lej;
    private final boolean nf;
    private final String qam;
    private final qgq sh;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.as.mug$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] nf = null;
        static final /* synthetic */ int[] qam = null;

        static {
            int[] r3 = new int[cd.values().length];
            nf = r3;
            r3[cd.jdl.ordinal()] = 1;     // Catch: NoSuchFieldError -> L5
        L45:
            nf[cd.nf.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L43:
            nf[cd.qam.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L41:
            nf[cd.lej.ordinal()] = 4;     // Catch: NoSuchFieldError -> L19
        L39:
            nf[cd.sh.ordinal()] = 5;     // Catch: NoSuchFieldError -> L23
        L25:
            int[] r5 = new int[lej.values().length];
            qam = r5;
            r5[lej.qam.ordinal()] = 1;     // Catch: NoSuchFieldError -> L28
        L51:
            qam[lej.nf.ordinal()] = 2;     // Catch: NoSuchFieldError -> L32
        L49:
            qam[lej.lej.ordinal()] = 3;     // Catch: NoSuchFieldError -> L36
            return;
        L36:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", -1);
            return;
        L32:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", -1);
        L28:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", -1);
        L23:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", IjkMediaMeta.FF_PROFILE_H264_HIGH_444);
        L19:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", IjkMediaMeta.FF_PROFILE_H264_HIGH_444);
        L15:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", IjkMediaMeta.FF_PROFILE_H264_HIGH_444);
        L10:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", IjkMediaMeta.FF_PROFILE_H264_HIGH_444);
        L5:
            e = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "ducjnA69ZeKOSdhZiQPkeQ==", "B+0hnA21fZk=", IjkMediaMeta.FF_PROFILE_H264_HIGH_444);
            goto L45
        }
    }

    private static final enum lej extends Enum<lej> {
        public static final lej lej = null;
        public static final lej nf = null;
        public static final lej qam = null;
        private static final /* synthetic */ lej[] sh = null;

        static {
            lej r3 = new lej("SMALL", 0, "version 1-9");
            qam = r3;
            lej r4 = new lej("MEDIUM", 1, "version 10-26");
            nf = r4;
            lej r5 = new lej("LARGE", 2, "version 27-40");
            lej = r5;
            sh = new lej[]{r3, r4, r5};
        }

        private lej(String r3, int r4, String r5) {
            super(r3, r4);
        }

        public static lej valueOf(String r3) {
            return (lej) Enum.valueOf(lej.class, r3);
        }

        public static lej[] values() {
            return (lej[]) sh.clone();
        }
    }

    final class nf {
        private final bb lej;
        private final List<qam> nf;
        final /* synthetic */ mug qam;

        final class qam {
            private final int jdl;
            private final int lej;
            private final cd nf;
            final /* synthetic */ nf qam;
            private final int sh;

            qam(nf r3, cd r4, int r5, int r6, int r7) {
                this.qam = r3;
                this.nf = r4;
                this.lej = r5;
                this.sh = r6;
                this.jdl = r7;
            }

            static /* synthetic */ int qam(qam r3, bb r4) {
                return r3.qam(r4);
            }

            static /* synthetic */ cd qam(qam r3) {
                return r3.nf;
            }

            static /* synthetic */ void qam(qam r3, com.bytedance.sdk.openadsdk.as.qam r4) throws vpf {
                r3.qam(r4);
            }

            private int qam(bb r8) {
                int r9 = this.nf.qam(r8);
                int r3 = r9 + 4;
                int r4 = AnonymousClass1.nf[this.nf.ordinal()];
                if (r4 == 1) goto L29;
                int r5 = 0;
                if (r4 != 2) goto L7;
                int r10 = this.jdl;
                int r6 = r3 + ((r10 / 2) * 11);
                if ((r10 % 2) != 1) goto L28;
                r5 = 6;
            L28:
                return r6 + r5;
            L7:
                if (r4 == 3) goto L17;
                if (r4 != 4) goto L10;
                int r11 = qam() * 8;
            L16:
                return r3 + r11;
            L10:
                if (r4 == 5) goto L13;
                return r3;
            L13:
                return r9 + 12;
            L17:
                int r12 = this.jdl;
                int r7 = r3 + ((r12 / 3) * 10);
                int r13 = r12 % 3;
                if (r13 != 1) goto L20;
                r5 = 4;
            L23:
                return r7 + r5;
            L20:
                if (r13 != 2) goto L23;
                r5 = 7;
                goto L23
            L29:
                r11 = this.jdl * 13;
                goto L16
            }

            private int qam() {
                if (this.nf != cd.lej) goto L7;
                jdl r3 = mug.nf(this.qam.qam);
                String r4 = mug.qam(this.qam.qam);
                int r5 = this.lej;
                return r3.qam(r4.substring(r5, this.jdl + r5), this.sh).length;
            L7:
                return this.jdl;
            }

            private void qam(com.bytedance.sdk.openadsdk.as.qam r5) throws vpf {
                r5.qam(this.nf.qam(), 4);
                if (this.jdl <= 0) goto L6;
                r5.qam(qam(), this.nf.qam(nf.qam(this.qam)));
            L6:
                if (this.nf != cd.sh) goto L10;
                r5.qam(mug.nf(this.qam.qam).nf(this.sh), 8);
                return;
            L10:
                if (this.jdl <= 0) goto L13;
                String r3 = mug.qam(this.qam.qam);
                int r4 = this.lej;
                no.qam(r3.substring(r4, this.jdl + r4), this.nf, r5, mug.nf(this.qam.qam).qam(this.sh));
                return;
            }
        }

        nf(mug r13, bb r14, qam r15) {
            this.qam = r13;
            this.nf = new ArrayList();
            int r6 = 0;
            qam r7 = r15;
            int r3 = 0;
            int r4 = 0;
        L3:
            int r8 = 1;
            if (r7 == null) goto L29;
            int r5 = r3 + qam.qam(r7);
            qam r9 = qam.jdl(r7);
            if (qam.lej(r7) != cd.lej) goto L10;
            if (r9 != null) goto L10;
            if (qam.nf(r7) == 0) goto L10;
        L13:
            boolean r10 = true;
        L15:
            if (r10 == true) goto L18;
            r8 = r4;
        L18:
            if (r9 != null) goto L20;
        L24:
            this.nf.add(0, new qam(this, qam.lej(r7), qam.wc(r7), qam.nf(r7), r5));
            int r11 = 0;
        L25:
            if (r10 == false) goto L27;
            this.nf.add(0, new qam(this, cd.sh, qam.wc(r7), qam.nf(r7), 0));
        L27:
            r4 = r8;
            r7 = r9;
            r3 = r11;
            goto L3
        L20:
            if (qam.lej(r9) != qam.lej(r7)) goto L24;
            if (r10 == true) goto L24;
            r11 = r5;
        L10:
            if (r9 != null) goto L12;
        L14:
            r10 = false;
            goto L15
        L12:
            if (qam.nf(r7) == qam.nf(r9)) goto L14;
        L29:
            if (mug.lej(r13) == false) goto L41;
            qam r12 = this.nf.get(0);
            if (r12 == null) goto L36;
            cd r16 = qam.qam(r12);
            int r17 = r4;
            cd r18 = cd.sh;
            if (r16 == r18) goto L36;
            if (r17 == 0) goto L36;
            this.nf.add(0, new qam(this, r18, 0, 0, 0));
        L36:
            qam r19 = this.nf.get(0);
            List<qam> r20 = this.nf;
            if (qam.qam(r19) != cd.sh) goto L40;
            r6 = 1;
        L40:
            r20.add(r6, new qam(this, cd.wc, 0, 0, 0));
        L41:
            int r21 = r14.qam();
            int r22 = AnonymousClass1.qam[mug.nf(r14).ordinal()];
            if (r22 != 1) goto L44;
            int r23 = 9;
        L48:
            int r24 = qam(r14);
        L49:
            if (r21 >= r23) goto L53;
            if (no.qam(r24, bb.qam(r21), mug.sh(r13)) == true) goto L53;
            r21 = r21 + 1;
        L53:
            if (r21 <= r8) goto L57;
            if (no.qam(r24, bb.qam(r21 - 1), mug.sh(r13)) == false) goto L57;
            r21 = r21 - 1;
        L57:
            this.lej = bb.qam(r21);
            return;
        L44:
            if (r22 == 2) goto L46;
            r8 = 27;
            r23 = 40;
            goto L48
        L46:
            r8 = 10;
            r23 = 26;
            goto L48
        }

        static /* synthetic */ bb qam(nf r3) {
            return r3.lej;
        }

        bb nf() {
            return this.lej;
        }

        int qam() {
            return qam(this.lej);
        }

        private int qam(bb r4) {
            Iterator<qam> r3 = this.nf.iterator();
            int r5 = 0;
        L4:
            if (r3.hasNext() == false) goto L6;
            r5 = r5 + qam.qam(r3.next(), r4);
            goto L4
        L6:
            return r5;
        }

        void qam(com.bytedance.sdk.openadsdk.as.qam r3) throws vpf {
            Iterator<qam> r4 = this.nf.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            qam.qam(r4.next(), r3);
            goto L4
        }
    }

    private final class qam {
        private final int jdl;
        private final int lej;
        private final cd nf;
        private final int no;
        final /* synthetic */ mug qam;
        private final int sh;
        private final qam wc;

        /* synthetic */ qam(mug r3, cd r4, int r5, int r6, int r7, qam r8, bb r9, AnonymousClass1 r10) {
            this(r3, r4, r5, r6, r7, r8, r9);
        }

        static /* synthetic */ qam jdl(qam r3) {
            return r3.wc;
        }

        static /* synthetic */ cd lej(qam r3) {
            return r3.nf;
        }

        static /* synthetic */ int nf(qam r3) {
            return r3.sh;
        }

        static /* synthetic */ int qam(qam r3) {
            return r3.jdl;
        }

        static /* synthetic */ int sh(qam r3) {
            return r3.no;
        }

        static /* synthetic */ int wc(qam r3) {
            return r3.lej;
        }

        private qam(mug r6, cd r7, int r8, int r9, int r10, qam r11, bb r12) {
            this.qam = r6;
            this.nf = r7;
            this.lej = r8;
            cd r3 = cd.lej;
            if (r7 == r3) goto L7;
            if (r11 == null) goto L7;
            int r4 = r11.sh;
        L8:
            this.sh = r4;
            this.jdl = r10;
            this.wc = r11;
            boolean r5 = false;
            if (r11 == null) goto L11;
            int r13 = r11.no;
        L13:
            if (r7 != r3) goto L16;
            if (r11 != null) goto L16;
            if (r4 == 0) goto L16;
        L19:
            r5 = true;
        L20:
            int r14 = 4;
            if (r11 != null) goto L23;
        L25:
            r13 = r13 + (r7.qam(r12) + 4);
        L26:
            int r15 = AnonymousClass1.nf[r7.ordinal()];
            if (r15 != 1) goto L29;
            r13 = r13 + 13;
        L48:
            this.no = r13;
            return;
        L29:
            if (r15 != 2) goto L31;
            if (r10 != 1) goto L45;
            int r16 = 6;
        L46:
            r13 = r13 + r16;
            goto L48
        L45:
            r16 = 11;
            goto L46
        L31:
            if (r15 == 3) goto L37;
            if (r15 != 4) goto L48;
            r13 = r13 + (mug.nf(r6).qam(mug.qam(r6).substring(r8, r10 + r8), r9).length * 8);
            if (r5 == false) goto L48;
            r13 = r13 + 12;
            goto L48
        L37:
            if (r10 == 1) goto L42;
            if (r10 != 2) goto L41;
            r14 = 7;
            goto L42
        L41:
            r14 = 10;
        L42:
            r13 = r13 + r14;
            goto L48
        L23:
            if (r7 != r11.nf) goto L25;
            if (r5 == false) goto L26;
        L16:
            if (r11 == null) goto L20;
            if (r4 == r11.sh) goto L20;
        L11:
            r13 = 0;
        L7:
            r4 = r9;
            goto L8
        }
    }

    mug(String r3, Charset r4, boolean r5, qgq r6) {
        this.qam = r3;
        this.nf = r5;
        this.lej = new jdl(r3, r4, -1);
        this.sh = r6;
    }

    static /* synthetic */ boolean lej(mug r3) {
        return r3.nf;
    }

    static /* synthetic */ jdl nf(mug r3) {
        return r3.lej;
    }

    static boolean qam(char r3) {
        if (r3 >= '0') goto L5;
        return false;
    L5:
        if (r3 > '9') goto L10;
        return true;
    L10:
        return false;
    }

    static /* synthetic */ qgq sh(mug r3) {
        return r3.sh;
    }

    static boolean lej(char r3) {
        if (no.qam(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    static lej nf(bb r3) {
        if (r3.qam() > 9) goto L7;
        return lej.qam;
    L7:
        if (r3.qam() > 26) goto L11;
        return lej.nf;
    L11:
        return lej.lej;
    }

    static /* synthetic */ String qam(mug r3) {
        return r3.qam;
    }

    static boolean nf(char r3) {
        return no.qam(String.valueOf(r3));
    }

    static nf qam(String r3, bb r4, Charset r5, boolean r6, qgq r7) throws vpf {
        return new mug(r3, r5, r6, r7).qam(r4);
    }

    nf lej(bb r12) throws vpf {
        int r3 = this.qam.length();
        int r4 = 1;
        qam[][][] r5 = (qam[][][]) Array.newInstance(qam.class, new int[]{r3 + 1, this.lej.qam(), 4});
        qam(r12, r5, 0, null);
    L3:
        if (r4 > r3) goto L16;
        int r6 = 0;
    L6:
        if (r6 >= this.lej.qam()) goto L15;
        int r7 = 0;
    L8:
        if (r7 >= 4) goto L14;
        qam r8 = r5[r4][r6][r7];
        if (r8 == null) goto L13;
        if (r4 >= r3) goto L13;
        qam(r12, r5, r4, r8);
    L13:
        r7 = r7 + 1;
        goto L8
    L14:
        r6 = r6 + 1;
        goto L6
    L15:
        r4 = r4 + 1;
        goto L3
    L16:
        int r9 = -1;
        int r10 = 0;
        int r11 = Integer.MAX_VALUE;
        int r13 = -1;
    L18:
        if (r10 >= this.lej.qam()) goto L28;
        int r14 = 0;
    L20:
        if (r14 >= 4) goto L27;
        qam r15 = r5[r3][r10][r14];
        if (r15 == null) goto L26;
        if (qam.sh(r15) >= r11) goto L26;
        r11 = qam.sh(r15);
        r9 = r10;
        r13 = r14;
    L26:
        r14 = r14 + 1;
        goto L20
    L27:
        r10 = r10 + 1;
        goto L18
    L28:
        if (r9 < 0) goto L32;
        return new nf(this, r12, r5[r3][r9][r13]);
    L32:
        throw new vpf("Internal error: failed to encode \"" + this.qam + "\"");
    }

    nf qam(bb r8) throws vpf {
        if (r8 != null) goto L16;
        bb[] r9 = {qam(lej.qam), qam(lej.nf), qam(lej.lej)};
        int r3 = 0;
        nf[] r4 = {lej(r9[0]), lej(r9[1]), lej(r9[2])};
        int r5 = Integer.MAX_VALUE;
        int r6 = -1;
    L5:
        if (r3 >= 3) goto L11;
        int r7 = r4[r3].qam();
        if (no.qam(r7, r9[r3], this.sh) == false) goto L10;
        if (r7 >= r5) goto L10;
        r6 = r3;
        r5 = r7;
    L10:
        r3 = r3 + 1;
        goto L5
    L11:
        if (r6 < 0) goto L15;
        return r4[r6];
    L15:
        throw new vpf("Data too big for any version");
    L16:
        nf r10 = lej(r8);
        if (no.qam(r10.qam(), qam(nf(r10.nf())), this.sh) == false) goto L20;
        return r10;
    L20:
        throw new vpf("Data too big for version".concat(String.valueOf(r8)));
    }

    static bb qam(lej r3) {
        int r4 = AnonymousClass1.qam[r3.ordinal()];
        if (r4 == 1) goto L11;
        if (r4 == 2) goto L9;
        return bb.qam(40);
    L9:
        return bb.qam(26);
    L11:
        return bb.qam(9);
    }

    boolean qam(cd r3, char r4) {
        int r5 = AnonymousClass1.nf[r3.ordinal()];
        if (r5 == 1) goto L18;
        if (r5 == 2) goto L16;
        if (r5 == 3) goto L14;
        if (r5 == 4) goto L12;
        return false;
    L12:
        return true;
    L14:
        return qam(r4);
    L16:
        return lej(r4);
    L18:
        return nf(r4);
    }

    static int qam(cd r3) {
        if (r3 != null) goto L5;
        return 0;
    L5:
        int r4 = AnonymousClass1.nf[r3.ordinal()];
        if (r4 != 1) goto L8;
        return 0;
    L8:
        if (r4 != 2) goto L10;
        return 1;
    L10:
        if (r4 != 3) goto L12;
        return 2;
    L12:
        if (r4 != 4) goto L15;
        return 3;
    L15:
        throw new IllegalStateException("Illegal mode ".concat(String.valueOf(r3)));
    }

    void qam(qam[][][] r3, int r4, qam r5) {
        qam[] r6 = r3[r4 + qam.qam(r5)][qam.nf(r5)];
        int r7 = qam(qam.lej(r5));
        qam r8 = r6[r7];
        if (r8 != null) goto L5;
    L8:
        r6[r7] = r5;
        return;
    L5:
        if (qam.sh(r8) > qam.sh(r5)) goto L8;
    }

    void qam(bb r13, qam[][][] r14, int r15, qam r16) {
        int r3 = this.lej.qam();
        int r4 = this.lej.nf();
        if (r4 >= 0) goto L5;
    L8:
        r4 = 0;
    L7:
        int r9 = r3;
        int r5 = r4;
    L9:
        if (r5 >= r9) goto L14;
        if (this.lej.qam(this.qam.charAt(r15), r5) == false) goto L13;
        qam(r14, r15, new qam(this, cd.lej, r15, r5, 1, r16, r13, null));
    L13:
        r5 = r5 + 1;
        goto L9
    L14:
        cd r6 = cd.jdl;
        if (qam(r6, this.qam.charAt(r15)) == false) goto L17;
        qam(r14, r15, new qam(this, r6, r15, 0, 1, r16, r13, null));
    L17:
        int r10 = this.qam.length();
        cd r7 = cd.nf;
        int r11 = 2;
        if (qam(r7, this.qam.charAt(r15)) == false) goto L27;
        int r8 = r15 + 1;
        if (r8 < r10) goto L22;
    L25:
        int r12 = 1;
    L26:
        qam(r14, r15, new qam(this, r7, r15, 0, r12, r16, r13, null));
        goto L27
    L22:
        if (qam(r7, this.qam.charAt(r8)) == false) goto L25;
        r12 = 2;
    L27:
        cd r17 = cd.qam;
        if (qam(r17, this.qam.charAt(r15)) == false) goto L47;
        int r18 = r15 + 1;
        if (r18 < r10) goto L32;
    L41:
        int r19 = 1;
    L42:
        qam(r14, r15, new qam(this, r17, r15, 0, r19, r16, r13, null));
        return;
    L32:
        if (qam(r17, this.qam.charAt(r18)) == false) goto L41;
        int r20 = r15 + 2;
        if (r20 < r10) goto L37;
    L40:
        r19 = r11;
        goto L42
    L37:
        if (qam(r17, this.qam.charAt(r20)) == false) goto L40;
        r11 = 3;
        goto L40
    L47:
        return;
    L5:
        if (this.lej.qam(this.qam.charAt(r15), r4) == false) goto L8;
        r3 = r4 + 1;
        goto L7
    }
}
