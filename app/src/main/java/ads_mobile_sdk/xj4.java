package ads_mobile_sdk;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class xj4 {
    public static /* synthetic */ String a(CharSequence r3, Iterable r4) {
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
