package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes2.dex */
public class ColorParser implements ValueParser<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ColorParser f23106a = null;

    static {
        f23106a = new ColorParser();
    }

    private ColorParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public /* bridge */ /* synthetic */ Object a(JsonReader r3, float r4) {
        return b(r3, r4);
    }

    public Integer b(JsonReader r11, float r12) {
        if (r11.B() != JsonReader.Token.f23173a) goto L5;
        boolean r13 = true;
    L6:
        if (r13 == false) goto L8;
        r11.d();
    L8:
        double r3 = r11.p();
        double r4 = r11.p();
        double r5 = r11.p();
        if (r11.B() != JsonReader.Token.f23179g) goto L11;
        double r6 = r11.p();
    L12:
        if (r13 == false) goto L15;
        r11.k();
    L15:
        if (r3 > 1.0d) goto L24;
        if (r4 > 1.0d) goto L24;
        if (r5 > 1.0d) goto L24;
        r3 = r3 * 255.0d;
        r4 = r4 * 255.0d;
        r5 = r5 * 255.0d;
        if (r6 > 1.0d) goto L24;
        r6 = r6 * 255.0d;
    L24:
        return Integer.valueOf(Color.argb((int) r6, (int) r3, (int) r4, (int) r5));
    L11:
        r6 = 1.0d;
        goto L12
    L5:
        r13 = false;
        goto L6
    }
}
