package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.UncheckedIOException;

/* JADX INFO: loaded from: classes6.dex */
public class CDataNode extends TextNode {
    @Override // org.jsoup.nodes.TextNode, org.jsoup.nodes.Node
    void A(Appendable r3, int r4, Document.OutputSettings r5) {
        r3.append("<![CDATA[").append(T());
    }

    @Override // org.jsoup.nodes.TextNode, org.jsoup.nodes.Node
    void B(Appendable r3, int r4, Document.OutputSettings r5) {
        r3.append("]]>");     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new UncheckedIOException(e);
    }

    @Override // org.jsoup.nodes.TextNode, org.jsoup.nodes.Node
    public String w() {
        return "#cdata";
    }
}
