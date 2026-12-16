package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.value.ScaleXY;

/* JADX INFO: loaded from: classes2.dex */
public class ScaleXYParser implements ValueParser<ScaleXY> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ScaleXYParser f23155a = null;

    static {
        f23155a = new ScaleXYParser();
    }

    private ScaleXYParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public /* bridge */ /* synthetic */ Object a(JsonReader r3, float r4) {
        return b(r3, r4);
    }

    public ScaleXY b(JsonReader r5, float r6) {
        if (r5.B() != JsonReader.Token.f23173a) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
        r5.d();
    L8:
        float r4 = (float) r5.p();
        float r7 = (float) r5.p();
    L10:
        if (r5.m() == false) goto L12;
        r5.J();
        goto L10
    L12:
        if (r3 == false) goto L15;
        r5.k();
    L15:
        return new ScaleXY((r4 / 100.0f) * r6, (r7 / 100.0f) * r6);
    L5:
        r3 = false;
        goto L6
    }
}
