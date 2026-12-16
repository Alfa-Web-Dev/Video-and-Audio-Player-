package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes2.dex */
class FontParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JsonReader.Options f23125a = null;

    static {
        f23125a = JsonReader.Options.a(new String[]{"fFamily", "fName", "fStyle", "ascent"});
    }

    static Font a(JsonReader r6) {
        r6.h();
        String r3 = null;
        String r4 = null;
        float r5 = 0.0f;
        String r7 = null;
    L4:
        if (r6.m() == false) goto L18;
        int r8 = r6.H(f23125a);
        if (r8 != 0) goto L8;
        r3 = r6.t();
        goto L4
    L8:
        if (r8 != 1) goto L10;
        r7 = r6.t();
        goto L4
    L10:
        if (r8 != 2) goto L12;
        r4 = r6.t();
        goto L4
    L12:
        if (r8 != 3) goto L13;
        r5 = (float) r6.p();
        goto L4
    L13:
        r6.I();
        r6.J();
        goto L4
    L18:
        r6.l();
        return new Font(r3, r7, r4, r5);
    }
}
