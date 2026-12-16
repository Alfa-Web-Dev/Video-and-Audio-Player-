package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes2.dex */
public class PointFParser implements ValueParser<PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointFParser f23150a = null;

    static {
        f23150a = new PointFParser();
    }

    private PointFParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public /* bridge */ /* synthetic */ Object a(JsonReader r3, float r4) {
        return b(r3, r4);
    }

    public PointF b(JsonReader r5, float r6) {
        JsonReader.Token r3 = r5.B();
        if (r3 != JsonReader.Token.f23173a) goto L7;
        return JsonUtils.e(r5, r6);
    L7:
        if (r3 != JsonReader.Token.f23175c) goto L11;
        return JsonUtils.e(r5, r6);
    L11:
        if (r3 != JsonReader.Token.f23179g) goto L18;
        PointF r4 = new PointF(((float) r5.p()) * r6, ((float) r5.p()) * r6);
    L14:
        if (r5.m() == false) goto L16;
        r5.J();
        goto L14
    L16:
        return r4;
    L18:
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + r3);
    }
}
