package org.chromium.net.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class zzeq extends UrlResponseInfo.HeaderBlock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f98268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f98269b;

    zzeq(List r3) {
        this.f98268a = r3;
    }

    @Override // org.chromium.net.UrlResponseInfo.HeaderBlock
    public final List getAsList() {
        return this.f98268a;
    }

    @Override // org.chromium.net.UrlResponseInfo.HeaderBlock
    public final Map getAsMap() {
        Map r3 = this.f98269b;
        if (r3 == null) goto L5;
        return r3;
    L5:
        TreeMap r4 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator r5 = this.f98268a.iterator();
    L7:
        if (r5.hasNext() == false) goto L12;
        Map.Entry r6 = (Map.Entry) r5.next();
        ArrayList r7 = new ArrayList();
        if (r4.containsKey(r6.getKey()) == false) goto L11;
        r7.addAll((Collection) r4.get(r6.getKey()));
    L11:
        r7.add((String) r6.getValue());
        r4.put((String) r6.getKey(), Collections.unmodifiableList(r7));
        goto L7
    L12:
        Map r8 = Collections.unmodifiableMap(r4);
        this.f98269b = r8;
        return r8;
    }
}
