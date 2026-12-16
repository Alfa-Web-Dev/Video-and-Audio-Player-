package org.chromium.net.apihelpers;

import java.nio.charset.Charset;
import java.util.Iterator;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
public abstract class StringCronetCallback extends InMemoryTransformCronetCallback<String> {
    StringCronetCallback() {
    }

    @Override // org.chromium.net.apihelpers.InMemoryTransformCronetCallback
    protected final /* bridge */ /* synthetic */ Object g(UrlResponseInfo r3, byte[] r4) {
        return h(r3, r4);
    }

    protected String h(UrlResponseInfo r6, byte[] r7) {
        Iterator<String> r8 = r6.getAllHeaders().get("Content-Type").iterator();
        String r3 = null;
    L4:
        if (r8.hasNext() == false) goto L17;
        zzb r4 = new zzb(r8.next());
    L7:
        if (r4.b() == false) goto L4;
        String r5 = (String) r4.a().getValue();
        if (r3 == null) goto L16;
        if (r5.equalsIgnoreCase(r3) == true) goto L16;
        throw new IllegalArgumentException("Multiple charsets provided: " + r5 + " and " + r3);
    L16:
        r3 = r5;
        goto L7
    L17:
        if (r3 == null) goto L19;
        Charset r9 = Charset.forName(r3);
    L21:
        return new String(r7, r9);
    L19:
        r9 = Charset.defaultCharset();
        goto L21
    }
}
