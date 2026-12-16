package org.jsoup.nodes;

/* JADX INFO: loaded from: classes6.dex */
public class Comment extends LeafNode {
    @Override // org.jsoup.nodes.Node
    void A(Appendable r3, int r4, Document.OutputSettings r5) {
        if (r5.m() == false) goto L5;
        u(r3, r4, r5);
    L5:
        r3.append("<!--").append(T()).append("-->");
    }

    @Override // org.jsoup.nodes.Node
    void B(Appendable r3, int r4, Document.OutputSettings r5) {
    }

    public String T() {
        return R();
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
        return "#comment";
    }
}
