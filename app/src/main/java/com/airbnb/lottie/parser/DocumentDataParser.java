package com.airbnb.lottie.parser;

import android.graphics.PointF;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes2.dex */
public class DocumentDataParser implements ValueParser<DocumentData> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DocumentDataParser f23108a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.Options f23109b = null;

    static {
        f23108a = new DocumentDataParser();
        f23109b = JsonReader.Options.a(new String[]{"t", "f", CmcdData.STREAMING_FORMAT_SS, "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz"});
    }

    private DocumentDataParser() {
    }

    @Override // com.airbnb.lottie.parser.ValueParser
    public /* bridge */ /* synthetic */ Object a(JsonReader r3, float r4) {
        return b(r3, r4);
    }

    public DocumentData b(JsonReader r20, float r21) {
        DocumentData.Justification r3 = DocumentData.Justification.f22808c;
        r20.h();
        DocumentData.Justification r9 = r3;
        String r6 = null;
        String r7 = null;
        PointF r17 = null;
        PointF r18 = null;
        float r8 = 0.0f;
        float r11 = 0.0f;
        float r12 = 0.0f;
        float r15 = 0.0f;
        int r10 = 0;
        int r13 = 0;
        int r14 = 0;
        boolean r16 = true;
    L4:
        if (r20.m() == false) goto L25;
        switch(r20.H(f23109b)) {
            case 0: goto L24;
            case 1: goto L23;
            case 2: goto L22;
            case 3: goto L17;
            case 4: goto L16;
            case 5: goto L15;
            case 6: goto L14;
            case 7: goto L13;
            case 8: goto L12;
            case 9: goto L11;
            case 10: goto L10;
            case 11: goto L9;
            case 12: goto L8;
            default: goto L7;
        };
    L8:
        r20.d();
        PointF r4 = new PointF(((float) r20.p()) * r21, ((float) r20.p()) * r21);
        r20.k();
        r18 = r4;
        goto L4
    L9:
        r20.d();
        PointF r5 = new PointF(((float) r20.p()) * r21, ((float) r20.p()) * r21);
        r20.k();
        r17 = r5;
        goto L4
    L10:
        r16 = r20.n();
        goto L4
    L11:
        r15 = (float) r20.p();
        goto L4
    L12:
        r14 = JsonUtils.d(r20);
        goto L4
    L13:
        r13 = JsonUtils.d(r20);
        goto L4
    L14:
        r12 = (float) r20.p();
        goto L4
    L15:
        r11 = (float) r20.p();
        goto L4
    L16:
        r10 = r20.q();
        goto L4
    L17:
        int r19 = r20.q();
        r9 = DocumentData.Justification.f22808c;
        if (r19 > r9.ordinal()) goto L4;
        if (r19 < 0) goto L4;
        r9 = DocumentData.Justification.values()[r19];
        goto L4
    L22:
        r8 = (float) r20.p();
        goto L4
    L23:
        r7 = r20.t();
        goto L4
    L24:
        r6 = r20.t();
        goto L4
    L7:
        r20.I();
        r20.J();
        goto L4
    L25:
        r20.l();
        return new DocumentData(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    }
}
