package com.facebook.ads.redexgen.X;

import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Z9 {
    public static String[] A07;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public String A06;

    static {
        A07 = new String[]{"H36HcLaxF38XTsQOIZbXCMke929zqq", "NifLK6W5JAns6", "3HculwX5Pe3we4NQdSwPwSD5xWKuED", "ci8GVrFppkZzKJWrV3ieWOUC0NHCe", "Q4vB", "072U0bOB2ztteVk0idOAcweZv7G", "m40vzsscLn7M739", "yMBCfHltFaaiNDRy1RhjUba"};
    }

    public Z9() {
    }

    public final boolean A00(int r12) {
        if (ZA.A07(r12) == true) goto L5;
        return false;
    L5:
        int r8 = (r12 >>> 19) & 3;
        if (r8 != 1) goto L8;
        return false;
    L8:
        int padding = (r12 >>> 17) & 3;
        if (padding != 0) goto L11;
        return false;
    L11:
        int r6 = r12 >>> 12;
        String[] r3 = A07;
        String r4 = r3[3];
        String r5 = r3[6];
        int r7 = r4.length();
        int version = r5.length();
        if (r7 == version) goto L62;
        A07[7] = "t9UspXq4NPvdnWYpGp7ClOoZH44Hb";
        int samplingRateIndex = r6 & 15;
        if (samplingRateIndex == 0) goto L16;
        if (samplingRateIndex == 15) goto L16;
        int r9 = (r12 >>> 10) & 3;
        if (r9 != 3) goto L20;
        return false;
    L20:
        this.A05 = r8;
        int version2 = 3 - padding;
        this.A06 = ZA.A0E()[version2];
        int r10 = ZA.A08()[r9];
        if (A07[5].length() == 31) goto L62;
        A07[5] = "hpswFXU9T0LHMCU";
        this.A03 = r10;
        int r11 = 2;
        if (r8 != 2) goto L54;
        int version3 = this.A03;
        this.A03 = version3 / 2;
    L25:
        int r13 = (r12 >>> 9) & 1;
        int version4 = ZA.A03(r8, padding);
        this.A04 = version4;
        if (padding != 3) goto L36;
        if (r8 != 3) goto L35;
        int version5 = samplingRateIndex - 1;
        int version6 = ZA.A09()[version5];
    L29:
        this.A00 = version6;
        int version7 = this.A00;
        int r14 = version7 * 12;
        int version8 = this.A03;
        this.A02 = ((r14 / version8) + r13) * 4;
    L30:
        int version9 = r12 >> 6;
        if ((version9 & 3) != 3) goto L33;
        r11 = 1;
    L33:
        this.A01 = r11;
        return true;
    L35:
        int version10 = samplingRateIndex - 1;
        version6 = ZA.A0A()[version10];
        goto L29
    L36:
        int r15 = IjkMediaMeta.FF_PROFILE_H264_HIGH_444;
        if (r8 != 3) goto L47;
        if (padding != 2) goto L45;
        int[] r16 = ZA.A0B();
        int samplingRateIndex2 = samplingRateIndex - 1;
        String[] r17 = A07;
        String r18 = r17[3];
        String r19 = r17[6];
        int r20 = r18.length();
        int version11 = r19.length();
        if (r20 == version11) goto L60;
        String[] r21 = A07;
        r21[3] = "fMJa0M3gqz7Uu2uN0pBMSgobsWAon";
        r21[6] = "D6wMUiwF6Fmm0Mg";
        int version12 = r16[samplingRateIndex2];
    L42:
        this.A00 = version12;
        int samplingRateIndex3 = this.A00;
        if (A07[1].length() == 23) goto L46;
        A07[1] = "KBaewzUuvOSlh04MRpNeSQB8JMVH";
        int r22 = samplingRateIndex3 * IjkMediaMeta.FF_PROFILE_H264_HIGH_444;
        int version13 = this.A03;
        this.A02 = (r22 / version13) + r13;
        goto L30
    L46:
        int r23 = samplingRateIndex3 * IjkMediaMeta.FF_PROFILE_H264_HIGH_444;
        int version14 = this.A03;
        this.A02 = (r23 / version14) + r13;
        goto L30
    L60:
        throw new RuntimeException();
    L45:
        int version15 = samplingRateIndex - 1;
        version12 = ZA.A0C()[version15];
        goto L42
    L47:
        int version16 = samplingRateIndex - 1;
        this.A00 = ZA.A0D()[version16];
        if (padding != 1) goto L50;
        r15 = 72;
    L50:
        int version17 = this.A00;
        int r24 = r15 * version17;
        String[] r25 = A07;
        String r26 = r25[3];
        String r27 = r25[6];
        int r28 = r26.length();
        int version18 = r27.length();
        if (r28 == version18) goto L53;
        A07[7] = "4Rryzjp9bZzoX9e6s47E0ik3l6Dl";
        int version19 = this.A03;
        this.A02 = (r24 / version19) + r13;
        goto L30
    L53:
        int version20 = this.A03;
        this.A02 = (r24 / version20) + r13;
        goto L30
    L54:
        if (r8 != 0) goto L25;
        int r29 = this.A03;
        if (A07[5].length() == 31) goto L58;
        A07[1] = "2DPwYcGCozIJ3e";
        int version21 = r29 / 4;
        this.A03 = version21;
        goto L25
    L58:
        A07[7] = "wOloMDesjBEul8Xbl5XToEJNuV0";
        int version22 = r29 / 4;
        this.A03 = version22;
    L16:
        return false;
    L62:
        throw new RuntimeException();
    }
}
