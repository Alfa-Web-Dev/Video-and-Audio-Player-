package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes2.dex */
public class IntegerParser implements ValueParser<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final IntegerParser f23132a = null;

    static {
        f23132a = new IntegerParser();
    }

    private IntegerParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public /* bridge */ /* synthetic */ Object a(JsonReader r3, float r4) {
        return b(r3, r4);
    }

    public Integer b(JsonReader r3, float r4) {
        return Integer.valueOf(Math.round(JsonUtils.g(r3) * r4));
    }
}
