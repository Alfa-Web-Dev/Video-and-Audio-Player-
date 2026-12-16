package org.chromium.net;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ExperimentalOptionsTranslator$$ExternalSyntheticBackport0 {
    public static /* synthetic */ String m(CharSequence r3, Iterable r4) {
        if (r3 == null) goto L11;
        StringBuilder r5 = new StringBuilder();
        Iterator r6 = r4.iterator();
        if (r6.hasNext() == false) goto L9;
    L5:
        r5.append((CharSequence) r6.next());
        if (r6.hasNext() == false) goto L9;
        r5.append(r3);
    L9:
        return r5.toString();
    L11:
        throw new NullPointerException(TtmlNode.RUBY_DELIMITER);
    }
}
