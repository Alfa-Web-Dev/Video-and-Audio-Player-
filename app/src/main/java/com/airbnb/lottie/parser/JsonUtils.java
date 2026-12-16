package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class JsonUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JsonReader.Options f23133a = null;

    /* JADX INFO: renamed from: com.airbnb.lottie.parser.JsonUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23134a = null;

        static {
            int[] r3 = new int[JsonReader.Token.values().length];
            f23134a = r3;
            r3[JsonReader.Token.f23179g.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f23134a[JsonReader.Token.f23173a.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f23134a[JsonReader.Token.f23175c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        f23133a = JsonReader.Options.a(new String[]{"x", "y"});
    }

    private static PointF a(JsonReader r4, float r5) {
        r4.d();
        float r3 = (float) r4.p();
        float r6 = (float) r4.p();
    L4:
        if (r4.B() == JsonReader.Token.f23174b) goto L6;
        r4.J();
        goto L4
    L6:
        r4.k();
        return new PointF(r3 * r5, r6 * r5);
    }

    private static PointF b(JsonReader r3, float r4) {
        float r5 = (float) r3.p();
        float r6 = (float) r3.p();
    L4:
        if (r3.m() == false) goto L7;
        r3.J();
        goto L4
    L7:
        return new PointF(r5 * r4, r6 * r4);
    }

    private static PointF c(JsonReader r4, float r5) {
        r4.h();
        float r3 = 0.0f;
        float r6 = 0.0f;
    L4:
        if (r4.m() == false) goto L12;
        int r7 = r4.H(f23133a);
        if (r7 != 0) goto L8;
        r3 = g(r4);
        goto L4
    L8:
        if (r7 != 1) goto L9;
        r6 = g(r4);
        goto L4
    L9:
        r4.I();
        r4.J();
        goto L4
    L12:
        r4.l();
        return new PointF(r3 * r5, r6 * r5);
    }

    static int d(JsonReader r6) {
        r6.d();
        int r3 = (int) (r6.p() * 255.0d);
        int r4 = (int) (r6.p() * 255.0d);
        int r5 = (int) (r6.p() * 255.0d);
    L4:
        if (r6.m() == false) goto L6;
        r6.J();
        goto L4
    L6:
        r6.k();
        return Color.argb(255, r3, r4, r5);
    }

    static PointF e(JsonReader r3, float r4) {
        int r5 = AnonymousClass1.f23134a[r3.B().ordinal()];
        if (r5 == 1) goto L15;
        if (r5 == 2) goto L13;
        if (r5 != 3) goto L11;
        return c(r3, r4);
    L11:
        throw new IllegalArgumentException("Unknown point starts with " + r3.B());
    L13:
        return a(r3, r4);
    L15:
        return b(r3, r4);
    }

    static List f(JsonReader r3, float r4) {
        ArrayList r5 = new ArrayList();
        r3.d();
    L4:
        if (r3.B() != JsonReader.Token.f23173a) goto L6;
        r3.d();
        r5.add(e(r3, r4));
        r3.k();
        goto L4
    L6:
        r3.k();
        return r5;
    }

    static float g(JsonReader r3) {
        JsonReader.Token r4 = r3.B();
        int r5 = AnonymousClass1.f23134a[r4.ordinal()];
        if (r5 == 1) goto L15;
        if (r5 != 2) goto L13;
        r3.d();
        float r6 = (float) r3.p();
    L8:
        if (r3.m() == false) goto L10;
        r3.J();
        goto L8
    L10:
        r3.k();
        return r6;
    L13:
        throw new IllegalArgumentException("Unknown value for token of type " + r4);
    L15:
        return (float) r3.p();
    }
}
