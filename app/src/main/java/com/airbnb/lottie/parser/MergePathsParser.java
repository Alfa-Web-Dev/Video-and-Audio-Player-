package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: classes2.dex */
class MergePathsParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final JsonReader.Options f23148a = null;

    static {
        f23148a = JsonReader.Options.a(new String[]{"nm", "mm", "hd"});
    }

    static MergePaths a(JsonReader r5) {
        String r3 = null;
        boolean r4 = false;
        MergePaths.MergePathsMode r6 = null;
    L4:
        if (r5.m() == false) goto L16;
        int r7 = r5.H(f23148a);
        if (r7 != 0) goto L8;
        r3 = r5.t();
        goto L4
    L8:
        if (r7 != 1) goto L10;
        r6 = MergePaths.MergePathsMode.f(r5.q());
        goto L4
    L10:
        if (r7 != 2) goto L11;
        r4 = r5.n();
        goto L4
    L11:
        r5.I();
        r5.J();
        goto L4
    L16:
        return new MergePaths(r3, r6, r4);
    }
}
