package com.bytedance.sdk.openadsdk.core.model;

import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ String a(CharSequence r3, CharSequence[] r4) {
        if (r3 == null) goto L12;
        StringBuilder r5 = new StringBuilder();
        if (r4.length <= 0) goto L10;
        r5.append(r4[0]);
        int r6 = 1;
    L7:
        if (r6 >= r4.length) goto L10;
        r5.append(r3);
        r5.append(r4[r6]);
        r6 = r6 + 1;
    L10:
        return r5.toString();
    L12:
        throw new NullPointerException(TtmlNode.RUBY_DELIMITER);
    }
}
