package org.jsoup.nodes;

import java.util.Collections;
import java.util.List;
import org.jsoup.helper.Validate;

/* JADX INFO: loaded from: classes6.dex */
abstract class LeafNode extends Node {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f99055d = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object f99056c;

    static {
        f99055d = Collections.EMPTY_LIST;
    }

    LeafNode() {
    }

    private void S() {
        if (s() == true) goto L8;
        Object r3 = this.f99056c;
        Attributes r4 = new Attributes();
        this.f99056c = r4;
        if (r3 == null) goto L9;
        r4.J(w(), (String) r3);
        return;
    L9:
        return;
    }

    String R() {
        return c(w());
    }

    @Override // org.jsoup.nodes.Node
    public String b(String r3) {
        S();
        return super.b(r3);
    }

    @Override // org.jsoup.nodes.Node
    public String c(String r3) {
        Validate.e(r3);
        if (s() == true) goto L11;
        if (r3.equals(w()) == true) goto L7;
        return "";
    L7:
        return (String) this.f99056c;
    L11:
        return super.c(r3);
    }

    @Override // org.jsoup.nodes.Node
    public final Attributes e() {
        S();
        return (Attributes) this.f99056c;
    }

    @Override // org.jsoup.nodes.Node
    public String f() {
        if (t() == true) goto L5;
        return "";
    L5:
        return D().f();
    }

    @Override // org.jsoup.nodes.Node
    public int i() {
        return 0;
    }

    @Override // org.jsoup.nodes.Node
    protected void n(String r3) {
    }

    @Override // org.jsoup.nodes.Node
    protected List o() {
        return f99055d;
    }

    @Override // org.jsoup.nodes.Node
    public boolean r(String r3) {
        S();
        return super.r(r3);
    }

    @Override // org.jsoup.nodes.Node
    protected final boolean s() {
        return this.f99056c instanceof Attributes;
    }
}
