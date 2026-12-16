package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes2.dex */
public class FloatParser implements ValueParser<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FloatParser f23122a = null;

    static {
        f23122a = new FloatParser();
    }

    private FloatParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public /* bridge */ /* synthetic */ Object a(JsonReader r3, float r4) {
        return b(r3, r4);
    }

    public Float b(JsonReader r3, float r4) {
        return Float.valueOf(JsonUtils.g(r3) * r4);
    }
}
