package org.jsoup.nodes;

import org.jsoup.helper.StringUtil;

/* JADX INFO: loaded from: classes6.dex */
public class TextNode extends LeafNode {
    public TextNode(String r3) {
        this.f99056c = r3;
    }

    static boolean V(StringBuilder r3) {
        if (r3.length() != 0) goto L5;
        return false;
    L5:
        if (r3.charAt(r3.length() - 1) != ' ') goto L9;
        return true;
    L9:
        return false;
    }

    @Override // org.jsoup.nodes.Node
    void A(Appendable r7, int r8, Document.OutputSettings r9) {
        if (r9.m() == false) goto L20;
        if (P() != 0) goto L13;
        Node r3 = this.f99057a;
        if ((r3 instanceof Element) == false) goto L13;
        if (((Element) r3).q0().a() == false) goto L13;
        if (U() == true) goto L13;
    L18:
        u(r7, r8, r9);
    L13:
        if (r9.j() == false) goto L20;
        if (Q().size() <= 0) goto L20;
        if (U() == false) goto L18;
    L20:
        if (r9.m() == true) goto L22;
    L27:
        boolean r10 = false;
    L26:
        boolean r4 = r10;
        Entities.d(r7, R(), r9, false, r4, false);
        return;
    L22:
        if ((D() instanceof Element) == false) goto L27;
        if (Element.n0(D()) == true) goto L27;
        r10 = true;
        goto L26
    }

    @Override // org.jsoup.nodes.Node
    void B(Appendable r3, int r4, Document.OutputSettings r5) {
    }

    public String T() {
        return R();
    }

    public boolean U() {
        return StringUtil.c(R());
    }

    @Override // org.jsoup.nodes.LeafNode, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ String b(String r3) {
        return super.b(r3);
    }

    @Override // org.jsoup.nodes.LeafNode, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ String c(String r3) {
        return super.c(r3);
    }

    @Override // org.jsoup.nodes.LeafNode, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ String f() {
        return super.f();
    }

    @Override // org.jsoup.nodes.LeafNode, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ int i() {
        return super.i();
    }

    @Override // org.jsoup.nodes.LeafNode, org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ boolean r(String r3) {
        return super.r(r3);
    }

    @Override // org.jsoup.nodes.Node
    public String toString() {
        return y();
    }

    @Override // org.jsoup.nodes.Node
    public String w() {
        return "#text";
    }
}
