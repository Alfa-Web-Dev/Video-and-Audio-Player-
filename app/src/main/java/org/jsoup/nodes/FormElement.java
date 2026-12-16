package org.jsoup.nodes;

import org.jsoup.select.Elements;

/* JADX INFO: loaded from: classes6.dex */
public class FormElement extends Element {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Elements f99054j;

    @Override // org.jsoup.nodes.Node
    protected void G(Node r3) {
        super.G(r3);
        this.f99054j.remove(r3);
    }
}
