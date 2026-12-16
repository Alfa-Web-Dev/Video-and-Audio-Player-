package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.base.GeneratorBase;
import com.fasterxml.jackson.core.io.CharTypes;
import com.fasterxml.jackson.core.io.CharacterEscapes;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;

/* JADX INFO: loaded from: classes3.dex */
public abstract class JsonGeneratorImpl extends GeneratorBase {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static final int[] f31958l = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final IOContext f31959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int[] f31960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f31961i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected CharacterEscapes f31962j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected SerializableString f31963k;

    static {
        f31958l = CharTypes.e();
    }

    public JsonGeneratorImpl(IOContext r3, int r4, ObjectCodec r5) {
        super(r4, r5);
        this.f31960h = f31958l;
        this.f31963k = DefaultPrettyPrinter.f32067f;
        this.f31959g = r3;
        if (a0(JsonGenerator.Feature.f31787i) == false) goto L6;
        i0(127);
        return;
    }

    public JsonGenerator h0(CharacterEscapes r3) {
        this.f31962j = r3;
        if (r3 != null) goto L6;
        this.f31960h = f31958l;
        return this;
    L6:
        this.f31960h = r3.d();
        return this;
    }

    public JsonGenerator i0(int r3) {
        if (r3 >= 0) goto L4;
        r3 = 0;
    L4:
        this.f31961i = r3;
        return this;
    }

    public JsonGenerator s0(SerializableString r3) {
        this.f31963k = r3;
        return this;
    }
}
