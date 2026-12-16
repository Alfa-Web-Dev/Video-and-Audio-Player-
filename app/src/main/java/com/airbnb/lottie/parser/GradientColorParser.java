package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.GammaEvaluator;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GradientColorParser implements ValueParser<GradientColor> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23126a;

    public GradientColorParser(int r3) {
        this.f23126a = r3;
    }

    private GradientColor b(GradientColor r10, List r11) {
        int r3 = this.f23126a * 4;
        if (r11.size() > r3) goto L5;
        return r10;
    L5:
        float[] r4 = r10.e();
        int[] r5 = r10.d();
        int r6 = (r11.size() - r3) / 2;
        float[] r7 = new float[r6];
        float[] r8 = new float[r6];
        int r9 = 0;
        int r12 = 0;
    L7:
        if (r3 >= r11.size()) goto L13;
        if ((r3 % 2) != 0) goto L11;
        r7[r12] = ((Float) r11.get(r3)).floatValue();
    L12:
        r3 = r3 + 1;
        goto L7
    L11:
        r8[r12] = ((Float) r11.get(r3)).floatValue();
        r12 = r12 + 1;
        goto L12
    L13:
        float[] r13 = e(r10.e(), r7);
        int r14 = r13.length;
        int[] r15 = new int[r14];
    L14:
        if (r9 >= r14) goto L25;
        float r16 = r13[r9];
        int r17 = Arrays.binarySearch(r4, r16);
        int r18 = Arrays.binarySearch(r7, r16);
        if (r17 < 0) goto L20;
        if (r18 > 0) goto L20;
        r15[r9] = d(r16, r5[r17], r7, r8);
    L23:
        r9 = r9 + 1;
    L20:
        if (r18 >= 0) goto L22;
        r18 = -(r18 + 1);
    L22:
        r15[r9] = c(r16, r8[r18], r4, r5);
        goto L23
    L25:
        return new GradientColor(r13, r15);
    }

    private int d(float r7, int r8, float[] r9, float[] r10) {
        if (r10.length < 2) goto L24;
        if (r7 <= r9[0]) goto L24;
        int r3 = 1;
    L9:
        if (r3 >= r9.length) goto L22;
        float r4 = r9[r3];
        if (r4 >= r7) goto L15;
        if (r3 == (r9.length - 1)) goto L15;
        r3 = r3 + 1;
    L15:
        if (r4 > r7) goto L18;
        float r11 = r10[r3];
    L20:
        return Color.argb((int) (r11 * 255.0f), Color.red(r8), Color.green(r8), Color.blue(r8));
    L18:
        int r5 = r3 - 1;
        float r12 = r9[r5];
        r11 = MiscUtils.i(r10[r5], r10[r3], (r7 - r12) / (r4 - r12));
        goto L20
    L22:
        throw new IllegalArgumentException("Unreachable code.");
    L24:
        return Color.argb((int) (r10[0] * 255.0f), Color.red(r8), Color.green(r8), Color.blue(r8));
    }

    protected static float[] e(float[] r9, float[] r10) {
        if (r9.length != 0) goto L6;
        return r10;
    L6:
        if (r10.length != 0) goto L8;
        return r9;
    L8:
        int r3 = r9.length + r10.length;
        float[] r4 = new float[r3];
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
        int r8 = 0;
    L9:
        if (r5 >= r3) goto L31;
        float r11 = Float.NaN;
        if (r7 >= r9.length) goto L13;
        float r12 = r9[r7];
    L15:
        if (r8 >= r10.length) goto L18;
        r11 = r10[r8];
    L18:
        if (Float.isNaN(r11) == false) goto L20;
    L29:
        r4[r5] = r12;
        r7 = r7 + 1;
    L30:
        r5 = r5 + 1;
        goto L9
    L20:
        if (r12 < r11) goto L29;
        if (Float.isNaN(r12) == false) goto L25;
    L28:
        r4[r5] = r11;
        r8 = r8 + 1;
        goto L30
    L25:
        if (r11 < r12) goto L28;
        r4[r5] = r12;
        r7 = r7 + 1;
        r8 = r8 + 1;
        r6 = r6 + 1;
        goto L30
    L13:
        r12 = Float.NaN;
        goto L15
    L31:
        if (r6 != 0) goto L34;
        return r4;
    L34:
        return Arrays.copyOf(r4, r3 - r6);
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public /* bridge */ /* synthetic */ Object a(JsonReader r3, float r4) {
        return f(r3, r4);
    }

    int c(float r5, float r6, float[] r7, int[] r8) {
        if (r8.length < 2) goto L26;
        if (r5 == r7[0]) goto L26;
        int r3 = 1;
    L9:
        if (r3 >= r7.length) goto L24;
        float r4 = r7[r3];
        if (r4 >= r5) goto L16;
        if (r3 == (r7.length - 1)) goto L16;
        r3 = r3 + 1;
    L16:
        if (r3 == (r7.length - 1)) goto L18;
    L21:
        int r9 = r3 - 1;
        float r10 = r7[r9];
        int r11 = GammaEvaluator.c((r5 - r10) / (r4 - r10), r8[r9], r8[r3]);
        return Color.argb((int) (r6 * 255.0f), Color.red(r11), Color.green(r11), Color.blue(r11));
    L18:
        if (r5 < r4) goto L21;
        return Color.argb((int) (r6 * 255.0f), Color.red(r8[r3]), Color.green(r8[r3]), Color.blue(r8[r3]));
    L24:
        throw new IllegalArgumentException("Unreachable code.");
    L26:
        return r8[0];
    }

    public GradientColor f(JsonReader r18, float r19) {
        ArrayList r3 = new ArrayList();
        int r5 = 0;
        if (r18.B() != JsonReader.Token.f23173a) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L9;
        r18.d();
    L9:
        if (r18.m() == false) goto L12;
        r3.add(Float.valueOf((float) r18.p()));
        goto L9
    L12:
        if (r3.size() == 4) goto L14;
    L16:
        if (r4 == false) goto L19;
        r18.k();
    L19:
        if (this.f23126a != (-1)) goto L21;
        this.f23126a = r3.size() / 4;
    L21:
        int r6 = this.f23126a;
        float[] r7 = new float[r6];
        int[] r8 = new int[r6];
        int r9 = 0;
        int r10 = 0;
    L23:
        if (r5 >= (this.f23126a * 4)) goto L41;
        int r11 = r5 / 4;
        double r12 = ((Float) r3.get(r5)).floatValue();
        int r14 = r5 % 4;
        if (r14 != 0) goto L27;
        if (r11 <= 0) goto L38;
        float r15 = (float) r12;
        if (r7[r11 - 1] < r15) goto L38;
        r7[r11] = r15 + 0.01f;
    L39:
        r5 = r5 + 1;
    L38:
        r7[r11] = (float) r12;
        goto L39
    L27:
        if (r14 == 1) goto L33;
        if (r14 == 2) goto L32;
        if (r14 != 3) goto L39;
        r8[r11] = Color.argb(255, r9, r10, (int) (r12 * 255.0d));
        goto L39
    L32:
        r10 = (int) (r12 * 255.0d);
        goto L39
    L33:
        r9 = (int) (r12 * 255.0d);
        goto L39
    L41:
        return b(new GradientColor(r7, r8), r3);
    L14:
        if (((Float) r3.get(0)).floatValue() != 1.0f) goto L16;
        r3.set(0, Float.valueOf(0.0f));
        r3.add(Float.valueOf(1.0f));
        r3.add((Float) r3.get(1));
        r3.add((Float) r3.get(2));
        r3.add((Float) r3.get(3));
        this.f23126a = 2;
        goto L16
    L5:
        r4 = false;
        goto L6
    }
}
