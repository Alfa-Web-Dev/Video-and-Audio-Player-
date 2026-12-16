package org.jsoup.nodes;

import cz.msebera.android.httpclient.message.TokenParser;
import org.jsoup.helper.StringUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DocumentType extends LeafNode {
    private boolean T(String r3) {
        return !StringUtil.c(c(r3));
    }

    @Override // org.jsoup.nodes.Node
    void A(Appendable r4, int r5, Document.OutputSettings r6) {
        if (r6.n() == Document.OutputSettings.Syntax.f99020a) goto L5;
    L9:
        r4.append("<!DOCTYPE");
    L11:
        if (T("name") == false) goto L14;
        r4.append(" ").append(c("name"));
    L14:
        if (T("pubSysKey") == false) goto L17;
        r4.append(" ").append(c("pubSysKey"));
    L17:
        if (T("publicId") == false) goto L20;
        r4.append(" \"").append(c("publicId")).append(TokenParser.DQUOTE);
    L20:
        if (T("systemId") == false) goto L22;
        r4.append(" \"").append(c("systemId")).append(TokenParser.DQUOTE);
    L22:
        r4.append('>');
        return;
    L5:
        if (T("publicId") == true) goto L9;
        if (T("systemId") == true) goto L9;
        r4.append("<!doctype");
        goto L11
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
    public String w() {
        return "#doctype";
    }
}
