package org.jsoup.nodes;

import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class XmlDeclaration extends LeafNode {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f99062e;

    private void T(Appendable r5, Document.OutputSettings r6) {
        Iterator<Attribute> r3 = e().iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        Attribute r4 = r3.next();
        if (r4.c().equals(w()) == true) goto L4;
        r5.append(TokenParser.SP);
        r4.g(r5, r6);
        goto L4
    }

    @Override // org.jsoup.nodes.Node
    void A(Appendable r4, int r5, Document.OutputSettings r6) {
        Appendable r7 = r4.append("<");
        String r3 = "?";
        if (this.f99062e == false) goto L5;
        CharSequence r8 = "!";
    L6:
        r7.append(r8).append(R());
        T(r4, r6);
        if (this.f99062e == false) goto L9;
        r3 = "!";
    L9:
        r4.append(r3).append(">");
        return;
    L5:
        r8 = "?";
        goto L6
    }

    @Override // org.jsoup.nodes.Node
    void B(Appendable r3, int r4, Document.OutputSettings r5) {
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
        return "#declaration";
    }
}
