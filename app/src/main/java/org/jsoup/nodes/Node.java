package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.jsoup.SerializationException;
import org.jsoup.helper.StringUtil;
import org.jsoup.helper.Validate;
import org.jsoup.select.NodeTraversor;
import org.jsoup.select.NodeVisitor;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Node implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Node f99057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f99058b;

    /* JADX INFO: renamed from: org.jsoup.nodes.Node$1, reason: invalid class name */
    class AnonymousClass1 implements NodeVisitor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f99059a;

        @Override // org.jsoup.select.NodeVisitor
        public void a(Node r3, int r4) {
        }

        @Override // org.jsoup.select.NodeVisitor
        public void b(Node r3, int r4) {
            r3.n(this.f99059a);
        }
    }

    private static class OuterHtmlVisitor implements NodeVisitor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Appendable f99060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Document.OutputSettings f99061b;

        OuterHtmlVisitor(Appendable r3, Document.OutputSettings r4) {
            this.f99060a = r3;
            this.f99061b = r4;
            r4.l();
        }

        @Override // org.jsoup.select.NodeVisitor
        public void a(Node r3, int r4) {
            if (r3.w().equals("#text") == false) goto L10;
            return;
        L10:
            r3.B(this.f99060a, r4, this.f99061b);     // Catch: IOException -> L6
            return;
        L6:
            e = move-exception;
            throw new SerializationException(e);
        }

        @Override // org.jsoup.select.NodeVisitor
        public void b(Node r3, int r4) {
            r3.A(this.f99060a, r4, this.f99061b);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new SerializationException(e);
        }
    }

    protected Node() {
    }

    private void F(int r3) {
        List r4 = o();
    L4:
        if (r3 >= r4.size()) goto L6;
        ((Node) r4.get(r3)).O(r3);
        r3 = r3 + 1;
        goto L4
    }

    abstract void A(Appendable r3, int r4, Document.OutputSettings r5);

    abstract void B(Appendable r3, int r4, Document.OutputSettings r5);

    public Document C() {
        Node r3 = M();
        if ((r3 instanceof Document) == true) goto L5;
        return null;
    L5:
        return (Document) r3;
    }

    public Node D() {
        return this.f99057a;
    }

    public final Node E() {
        return this.f99057a;
    }

    protected void G(Node r3) {
        if (r3.f99057a != this) goto L5;
        boolean r4 = true;
    L6:
        Validate.b(r4);
        int r5 = r3.f99058b;
        o().remove(r5);
        F(r5);
        r3.f99057a = null;
        return;
    L5:
        r4 = false;
        goto L6
    }

    protected void J(Node r3) {
        r3.N(this);
    }

    protected void K(Node r3, Node r4) {
        if (r3.f99057a != this) goto L5;
        boolean r5 = true;
    L6:
        Validate.b(r5);
        Validate.e(r4);
        Node r6 = r4.f99057a;
        if (r6 == null) goto L9;
        r6.G(r4);
    L9:
        int r7 = r3.f99058b;
        o().set(r7, r4);
        r4.f99057a = this;
        r4.O(r7);
        r3.f99057a = null;
        return;
    L5:
        r5 = false;
        goto L6
    }

    public void L(Node r3) {
        Validate.e(r3);
        Validate.e(this.f99057a);
        this.f99057a.K(this, r3);
    }

    public Node M() {
        Node r3 = this;
    L3:
        Node r4 = r3.f99057a;
        if (r4 == null) goto L6;
        r3 = r4;
        goto L3
    L6:
        return r3;
    }

    protected void N(Node r3) {
        Validate.e(r3);
        Node r4 = this.f99057a;
        if (r4 == null) goto L5;
        r4.G(this);
    L5:
        this.f99057a = r3;
    }

    protected void O(int r3) {
        this.f99058b = r3;
    }

    public int P() {
        return this.f99058b;
    }

    public List Q() {
        Node r3 = this.f99057a;
        if (r3 == null) goto L5;
        List r4 = r3.o();
        ArrayList r5 = new ArrayList(r4.size() - 1);
        Iterator r6 = r4.iterator();
    L8:
        if (r6.hasNext() == false) goto L12;
        Node r7 = (Node) r6.next();
        if (r7 == this) goto L8;
        r5.add(r7);
        goto L8
    L12:
        return r5;
    L5:
        return Collections.EMPTY_LIST;
    }

    public String b(String r3) {
        Validate.d(r3);
        if (r(r3) == true) goto L7;
        return "";
    L7:
        return StringUtil.i(f(), c(r3));
    }

    public String c(String r4) {
        Validate.e(r4);
        if (s() == true) goto L5;
        return "";
    L5:
        String r3 = e().y(r4);
        if (r3.length() <= 0) goto L9;
        return r3;
    L9:
        if (r4.startsWith("abs:") == true) goto L11;
        return "";
    L11:
        return b(r4.substring(4));
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return l();
    }

    public abstract Attributes e();

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        return false;
    }

    public abstract String f();

    public Node g(int r3) {
        return (Node) o().get(r3);
    }

    public abstract int i();

    public List j() {
        return Collections.unmodifiableList(o());
    }

    public Node l() {
        Node r3 = m(null);
        LinkedList r4 = new LinkedList();
        r4.add(r3);
    L4:
        if (r4.isEmpty() == true) goto L8;
        Node r5 = (Node) r4.remove();
        int r6 = r5.i();
        int r7 = 0;
    L6:
        if (r7 >= r6) goto L4;
        List r8 = r5.o();
        Node r9 = ((Node) r8.get(r7)).m(r5);
        r8.set(r7, r9);
        r4.add(r9);
        r7 = r7 + 1;
        goto L6
    L8:
        return r3;
    }

    protected Node m(Node r3) {
        Node r4 = (Node) super.clone();     // Catch: CloneNotSupportedException -> L9
        r4.f99057a = r3;
        if (r3 != null) goto L6;
        int r5 = 0;
    L7:
        r4.f99058b = r5;
        return r4;
    L6:
        r5 = this.f99058b;
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    }

    protected abstract void n(String r3);

    protected abstract List o();

    Document.OutputSettings q() {
        Document r3 = C();
        if (r3 == null) goto L7;
        return r3.w0();
    L7:
        return new Document("").w0();
    }

    public boolean r(String r3) {
        Validate.e(r3);
        if (r3.startsWith("abs:") == false) goto L11;
        String r4 = r3.substring(4);
        if (e().A(r4) == false) goto L11;
        if (b(r4).equals("") == true) goto L11;
        return true;
    L11:
        return e().A(r3);
    }

    protected abstract boolean s();

    public boolean t() {
        if (this.f99057a == null) goto L6;
        return true;
    L6:
        return false;
    }

    public String toString() {
        return y();
    }

    protected void u(Appendable r3, int r4, Document.OutputSettings r5) {
        r3.append('\n').append(StringUtil.h(r4 * r5.i()));
    }

    public Node v() {
        Node r3 = this.f99057a;
        if (r3 != null) goto L5;
        return null;
    L5:
        List r4 = r3.o();
        int r5 = this.f99058b + 1;
        if (r4.size() > r5) goto L8;
        return null;
    L8:
        return (Node) r4.get(r5);
    }

    public abstract String w();

    void x() {
    }

    public String y() {
        StringBuilder r3 = new StringBuilder(128);
        z(r3);
        return r3.toString();
    }

    protected void z(Appendable r3) {
        NodeTraversor.a(new OuterHtmlVisitor(r3, q()), this);
    }
}
