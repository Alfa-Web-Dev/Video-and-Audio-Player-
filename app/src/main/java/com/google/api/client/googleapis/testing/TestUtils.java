package com.google.api.client.googleapis.testing;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class TestUtils {
    public static Map a(String r5) {
        HashMap r3 = new HashMap();
        Iterator r6 = Splitter.g('&').l(r5).iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        String r4 = (String) r6.next();
        ArrayList r7 = Lists.j(Splitter.g('=').l(r4));
        if (r7.size() != 2) goto L9;
        r3.put(URLDecoder.decode((String) r7.get(0), "UTF-8"), URLDecoder.decode((String) r7.get(1), "UTF-8"));
        goto L4
    L9:
        throw new IOException("Invalid Query String");
    L10:
        return r3;
    }
}
