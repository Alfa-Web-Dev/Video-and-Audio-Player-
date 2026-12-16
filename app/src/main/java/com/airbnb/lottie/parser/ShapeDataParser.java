package com.airbnb.lottie.parser;

import android.graphics.PointF;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ShapeDataParser implements ValueParser<ShapeData> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ShapeDataParser f23156a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.Options f23157b = null;

    static {
        f23156a = new ShapeDataParser();
        f23157b = JsonReader.Options.a(new String[]{"c", "v", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "o"});
    }

    private ShapeDataParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public /* bridge */ /* synthetic */ Object a(JsonReader r3, float r4) {
        return b(r3, r4);
    }

    public ShapeData b(JsonReader r13, float r14) {
        if (r13.B() != JsonReader.Token.f23173a) goto L5;
        r13.d();
    L5:
        r13.h();
        List r3 = null;
        List r4 = null;
        List r5 = null;
        boolean r6 = false;
    L7:
        if (r13.m() == false) goto L20;
        int r7 = r13.H(f23157b);
        if (r7 != 0) goto L10;
        r6 = r13.n();
        goto L7
    L10:
        if (r7 != 1) goto L12;
        r3 = JsonUtils.f(r13, r14);
        goto L7
    L12:
        if (r7 != 2) goto L14;
        r4 = JsonUtils.f(r13, r14);
        goto L7
    L14:
        if (r7 != 3) goto L15;
        r5 = JsonUtils.f(r13, r14);
        goto L7
    L15:
        r13.I();
        r13.J();
        goto L7
    L20:
        r13.l();
        if (r13.B() != JsonReader.Token.f23174b) goto L23;
        r13.k();
    L23:
        if (r3 == null) goto L38;
        if (r4 == null) goto L38;
        if (r5 == null) goto L38;
        if (r3.isEmpty() == true) goto L29;
        int r15 = r3.size();
        PointF r16 = (PointF) r3.get(0);
        ArrayList r8 = new ArrayList(r15);
        int r9 = 1;
    L31:
        if (r9 >= r15) goto L33;
        PointF r10 = (PointF) r3.get(r9);
        int r11 = r9 - 1;
        r8.add(new CubicCurveData(MiscUtils.a((PointF) r3.get(r11), (PointF) r5.get(r11)), MiscUtils.a(r10, (PointF) r4.get(r9)), r10));
        r9 = r9 + 1;
        goto L31
    L33:
        if (r6 == false) goto L36;
        PointF r12 = (PointF) r3.get(0);
        int r17 = r15 - 1;
        r8.add(new CubicCurveData(MiscUtils.a((PointF) r3.get(r17), (PointF) r5.get(r17)), MiscUtils.a(r12, (PointF) r4.get(0)), r12));
    L36:
        return new ShapeData(r16, r6, r8);
    L29:
        return new ShapeData(new PointF(), false, Collections.EMPTY_LIST);
    L38:
        throw new IllegalArgumentException("Shape data was missing information.");
    }
}
