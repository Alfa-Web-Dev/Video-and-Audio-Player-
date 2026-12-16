package org.jsoup.parser;

import java.util.ArrayList;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes6.dex */
abstract class TreeBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ArrayList f99207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Token f99208b;

    protected Element a() {
        int r3 = this.f99207a.size();
        if (r3 > 0) goto L5;
        return null;
    L5:
        return (Element) this.f99207a.get(r3 - 1);
    }
}
