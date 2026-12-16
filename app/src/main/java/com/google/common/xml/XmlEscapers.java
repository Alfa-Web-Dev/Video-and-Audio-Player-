package com.google.common.xml;

import com.google.common.annotations.GwtCompatible;
import com.google.common.escape.Escaper;
import com.google.common.escape.Escapers;
import cz.msebera.android.httpclient.message.TokenParser;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public class XmlEscapers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Escaper f38377a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Escaper f38378b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Escaper f38379c = null;

    static {
        Escapers.Builder r3 = Escapers.a();
        char r4 = 0;
        r3.d(0, 65533);
        r3.e("�");
    L4:
        if (r4 > 31) goto L10;
        if (r4 == '\t') goto L9;
        if (r4 == '\n') goto L9;
        if (r4 == '\r') goto L9;
        r3.b(r4, "�");
    L9:
        r4 = (char) (r4 + 1);
        goto L4
    L10:
        r3.b('&', "&amp;");
        r3.b('<', "&lt;");
        r3.b('>', "&gt;");
        f38378b = r3.c();
        r3.b('\'', "&apos;");
        r3.b(TokenParser.DQUOTE, "&quot;");
        f38377a = r3.c();
        r3.b('\t', "&#x9;");
        r3.b('\n', "&#xA;");
        r3.b(TokenParser.CR, "&#xD;");
        f38379c = r3.c();
    }
}
