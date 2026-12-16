package androidx.media3.effect;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
class GainmapUtil {
    private GainmapUtil() {
    }

    private static String addIndex(String r3, int r4) {
        if (r4 != (-1)) goto L6;
        return r3;
    L6:
        return r3 + r4;
    }

    private static boolean areAllChannelsEqual(float[] r4) {
        float r3 = r4[0];
        float r5 = r4[1];
        if (r3 == r5) goto L5;
    L7:
        return false;
    L5:
        if (r5 != r4[2]) goto L7;
        return true;
    }

    @RequiresApi(34)
    public static boolean equals(Gainmap r3, Gainmap r4) {
        if (k2.a(r3) == k2.a(r4)) goto L5;
        return false;
    L5:
        if (l2.a(r3) == l2.a(r4)) goto L7;
        return false;
    L7:
        if (m2.a(r3) == m2.a(r4)) goto L9;
        return false;
    L9:
        if (o2.a(r3) == o2.a(r4)) goto L11;
        return false;
    L11:
        if (n2.a(r3) == n2.a(r4)) goto L13;
        return false;
    L13:
        if (p2.a(r3) == p2.a(r4)) goto L15;
        return false;
    L15:
        if (q2.a(r3) == q2.a(r4)) goto L17;
        return false;
    L17:
        if (x.a(r3) == x.a(r4)) goto L19;
        return false;
    L19:
        if (x.a(r3).getGenerationId() != x.a(r4).getGenerationId()) goto L31;
        return true;
    L31:
        return false;
    }

    private static float[] logRgb(float[] r7) {
        return new float[]{(float) Math.log(r7[0]), (float) Math.log(r7[1]), (float) Math.log(r7[2])};
    }

    @RequiresApi(34)
    public static void setGainmapUniforms(GlProgram r6, Gainmap r7, int r8) throws GlUtil.GlException {
        int r3 = 0;
        if (x.a(r7).getConfig() != Bitmap.Config.ALPHA_8) goto L5;
        int r4 = 1;
    L6:
        float[] r5 = k2.a(r7);
        if (r5[0] == 1.0f) goto L9;
    L13:
        int r9 = 0;
    L15:
        if (areAllChannelsEqual(r5) == true) goto L17;
    L21:
        r6.setIntUniform(addIndex("uGainmapIsAlpha", r8), r4);
        r6.setIntUniform(addIndex("uNoGamma", r8), r9);
        r6.setIntUniform(addIndex("uSingleChannel", r8), r3);
        r6.setFloatsUniform(addIndex("uLogRatioMin", r8), logRgb(m2.a(r7)));
        r6.setFloatsUniform(addIndex("uLogRatioMax", r8), logRgb(l2.a(r7)));
        r6.setFloatsUniform(addIndex("uEpsilonSdr", r8), n2.a(r7));
        r6.setFloatsUniform(addIndex("uEpsilonHdr", r8), o2.a(r7));
        r6.setFloatsUniform(addIndex("uGainmapGamma", r8), r5);
        r6.setFloatUniform(addIndex("uDisplayRatioHdr", r8), p2.a(r7));
        r6.setFloatUniform(addIndex("uDisplayRatioSdr", r8), q2.a(r7));
        GlUtil.checkGlError();
        return;
    L17:
        if (areAllChannelsEqual(l2.a(r7)) == false) goto L21;
        if (areAllChannelsEqual(m2.a(r7)) == false) goto L21;
        r3 = 1;
        goto L21
    L9:
        if (r5[1] != 1.0f) goto L13;
        if (r5[2] != 1.0f) goto L13;
        r9 = 1;
        goto L15
    L5:
        r4 = 0;
        goto L6
    }
}
