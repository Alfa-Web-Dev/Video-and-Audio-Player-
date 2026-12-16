package org.jsoup.nodes;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.jsoup.helper.ChangeNotifyingArrayList;
import org.jsoup.helper.StringUtil;
import org.jsoup.helper.Validate;
import org.jsoup.parser.Tag;
import org.jsoup.select.Collector;
import org.jsoup.select.Elements;
import org.jsoup.select.Evaluator;
import org.jsoup.select.NodeTraversor;
import org.jsoup.select.NodeVisitor;

/* JADX INFO: loaded from: classes6.dex */
public class Element extends Node {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List f99027h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f99028i = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Tag f99029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WeakReference f99030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List f99031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Attributes f99032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f99033g;

    /* JADX INFO: renamed from: org.jsoup.nodes.Element$2, reason: invalid class name */
    class AnonymousClass2 implements NodeVisitor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ StringBuilder f99036a;

        @Override // org.jsoup.select.NodeVisitor
        public void a(Node r3, int r4) {
        }

        @Override // org.jsoup.select.NodeVisitor
        public void b(Node r3, int r4) {
            if ((r3 instanceof TextNode) == false) goto L6;
            this.f99036a.append(((TextNode) r3).T());
            return;
        }
    }

    private static final class NodeList extends ChangeNotifyingArrayList<Node> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Element f99037a;

        NodeList(Element r3, int r4) {
            super(r4);
            this.f99037a = r3;
        }

        @Override // org.jsoup.helper.ChangeNotifyingArrayList
        public void g() {
            this.f99037a.x();
        }
    }

    static {
        f99027h = Collections.EMPTY_LIST;
        f99028i = Pattern.compile("\\s+");
    }

    public Element(Tag r3, String r4, Attributes r5) {
        Validate.e(r3);
        Validate.e(r4);
        this.f99031e = f99027h;
        this.f99033g = r4;
        this.f99032f = r5;
        this.f99029c = r3;
    }

    static /* synthetic */ void R(StringBuilder r3, TextNode r4) {
        U(r3, r4);
    }

    static /* synthetic */ Tag S(Element r3) {
        return r3.f99029c;
    }

    private static void U(StringBuilder r3, TextNode r4) {
        String r5 = r4.T();
        if (n0(r4.f99057a) == false) goto L5;
    L9:
        r3.append(r5);
        return;
    L5:
        if ((r4 instanceof CDataNode) == true) goto L9;
        StringUtil.a(r3, r5, TextNode.V(r3));
    }

    private static void V(Element r3, StringBuilder r4) {
        if (r3.f99029c.b().equals("br") == true) goto L5;
        return;
    L5:
        if (TextNode.V(r4) == true) goto L9;
        r4.append(" ");
        return;
    }

    private List X() {
        WeakReference r3 = this.f99030d;
        if (r3 == null) goto L8;
        List r4 = (List) r3.get();
        if (r4 == null) goto L8;
        return r4;
    L8:
        int r5 = this.f99031e.size();
        ArrayList r6 = new ArrayList(r5);
        int r7 = 0;
    L9:
        if (r7 >= r5) goto L14;
        Node r8 = (Node) this.f99031e.get(r7);
        if ((r8 instanceof Element) == false) goto L13;
        r6.add((Element) r8);
    L13:
        r7 = r7 + 1;
        goto L9
    L14:
        this.f99030d = new WeakReference(r6);
        return r6;
    }

    private void g0(StringBuilder r3) {
        Iterator r4 = this.f99031e.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((Node) r4.next()).z(r3);
        goto L4
    }

    private static int i0(Element r3, List r4) {
        int r5 = 0;
    L4:
        if (r5 >= r4.size()) goto L9;
        if (r4.get(r5) == r3) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        return r5;
    L9:
        return 0;
    }

    private void l0(StringBuilder r4) {
        Iterator r3 = this.f99031e.iterator();
    L4:
        if (r3.hasNext() == false) goto L11;
        Node r5 = (Node) r3.next();
        if ((r5 instanceof TextNode) == true) goto L7;
        if ((r5 instanceof Element) == false) goto L4;
        V((Element) r5, r4);
        goto L4
    L7:
        U(r4, (TextNode) r5);
        goto L4
    }

    static boolean n0(Node r4) {
        if (r4 != null) goto L5;
    L13:
        return false;
    L5:
        if ((r4 instanceof Element) == false) goto L13;
        Element r5 = (Element) r4;
        int r3 = 0;
    L8:
        if (r5.f99029c.f() == true) goto L9;
        r5 = r5.m0();
        r3 = r3 + 1;
        if (r3 >= 6) goto L13;
        if (r5 != null) goto L8;
    L9:
        return true;
    }

    @Override // org.jsoup.nodes.Node
    void A(Appendable r3, int r4, Document.OutputSettings r5) {
        if (r5.m() == true) goto L5;
    L18:
        r3.append('<').append(r0());
        Attributes r6 = this.f99032f;
        if (r6 == null) goto L22;
        r6.E(r3, r5);
    L22:
        if (this.f99031e.isEmpty() == true) goto L24;
    L33:
        r3.append('>');
        return;
    L24:
        if (this.f99029c.e() == false) goto L33;
        if (r5.n() == Document.OutputSettings.Syntax.f99020a) goto L28;
    L31:
        r3.append(" />");
        return;
    L28:
        if (this.f99029c.d() == false) goto L31;
        r3.append('>');
        return;
    L5:
        if (this.f99029c.a() == true) goto L13;
        if (m0() == null) goto L11;
        if (m0().q0().a() == true) goto L13;
    L11:
        if (r5.j() == false) goto L18;
    L13:
        if ((r3 instanceof StringBuilder) == true) goto L15;
        u(r3, r4, r5);
        goto L18
    L15:
        if (((StringBuilder) r3).length() <= 0) goto L18;
        u(r3, r4, r5);
        goto L18
    }

    @Override // org.jsoup.nodes.Node
    void B(Appendable r3, int r4, Document.OutputSettings r5) {
        if (this.f99031e.isEmpty() == false) goto L9;
        if (this.f99029c.e() == false) goto L9;
        return;
    L9:
        if (r5.m() == true) goto L11;
    L23:
        r3.append("</").append(r0()).append('>');
        return;
    L11:
        if (this.f99031e.isEmpty() == true) goto L23;
        if (this.f99029c.a() == false) goto L15;
    L22:
        u(r3, r4, r5);
        goto L23
    L15:
        if (r5.j() == false) goto L23;
        if (this.f99031e.size() > 1) goto L22;
        if (this.f99031e.size() != 1) goto L23;
        if ((this.f99031e.get(0) instanceof TextNode) == true) goto L23;
        goto L22
    }

    @Override // org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ Node D() {
        return m0();
    }

    public Element T(Node r3) {
        Validate.e(r3);
        J(r3);
        o();
        this.f99031e.add(r3);
        r3.O(this.f99031e.size() - 1);
        return this;
    }

    public Element W(int r3) {
        return (Element) X().get(r3);
    }

    public Elements Y() {
        return new Elements(X());
    }

    public Element Z() {
        return (Element) super.l();
    }

    public String a0() {
        StringBuilder r3 = new StringBuilder();
        Iterator r4 = this.f99031e.iterator();
    L4:
        if (r4.hasNext() == false) goto L18;
        Node r5 = (Node) r4.next();
        if ((r5 instanceof DataNode) == true) goto L7;
        if ((r5 instanceof Comment) == true) goto L10;
        if ((r5 instanceof Element) == true) goto L13;
        if ((r5 instanceof CDataNode) == false) goto L4;
        r3.append(((CDataNode) r5).T());
        goto L4
    L13:
        r3.append(((Element) r5).a0());
        goto L4
    L10:
        r3.append(((Comment) r5).T());
        goto L4
    L7:
        r3.append(((DataNode) r5).T());
        goto L4
    L18:
        return r3.toString();
    }

    protected Element b0(Node r3) {
        Element r4 = (Element) super.m(r3);
        Attributes r5 = this.f99032f;
        if (r5 == null) goto L5;
        Attributes r6 = r5.u();
    L6:
        r4.f99032f = r6;
        r4.f99033g = this.f99033g;
        NodeList r7 = new NodeList(r4, this.f99031e.size());
        r4.f99031e = r7;
        r7.addAll(this.f99031e);
        return r4;
    L5:
        r6 = null;
        goto L6
    }

    public int c0() {
        if (m0() != null) goto L7;
        return 0;
    L7:
        return i0(this, m0().X());
    }

    @Override // org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ Object clone() {
        return Z();
    }

    public Elements d0() {
        return Collector.a(new Evaluator.AllElements(), this);
    }

    @Override // org.jsoup.nodes.Node
    public Attributes e() {
        if (s() == true) goto L6;
        this.f99032f = new Attributes();
    L6:
        return this.f99032f;
    }

    public boolean e0(String r11) {
        String r3 = e().y("class");
        int r4 = r3.length();
        int r7 = r11.length();
        if (r4 == 0) goto L32;
        if (r4 < r7) goto L32;
        if (r4 == r7) goto L8;
        boolean r5 = false;
        int r6 = 0;
        int r8 = 0;
    L10:
        if (r8 >= r4) goto L26;
        if (Character.isWhitespace(r3.charAt(r8)) == false) goto L22;
        if (r5 == true) goto L15;
        String r9 = r11;
    L25:
        r8 = r8 + 1;
        r11 = r9;
        goto L10
    L15:
        if ((r8 - r6) != r7) goto L19;
        r9 = r11;
        if (r3.regionMatches(true, r6, r9, 0, r7) == true) goto L18;
    L20:
        r5 = false;
        goto L25
    L18:
        return true;
    L19:
        r9 = r11;
        goto L20
    L22:
        r9 = r11;
        if (r5 == true) goto L25;
        r6 = r8;
        r5 = true;
        goto L25
    L26:
        String r10 = r11;
        if (r5 == false) goto L32;
        if ((r4 - r6) != r7) goto L32;
        return r3.regionMatches(true, r6, r10, 0, r7);
    L8:
        return r11.equalsIgnoreCase(r3);
    L32:
        return false;
    }

    @Override // org.jsoup.nodes.Node
    public String f() {
        return this.f99033g;
    }

    public String f0() {
        StringBuilder r3 = StringUtil.k();
        g0(r3);
        boolean r4 = q().m();
        String r5 = r3.toString();
        if (r4 == true) goto L5;
        return r5;
    L5:
        return r5.trim();
    }

    public String h0() {
        return e().y("id");
    }

    @Override // org.jsoup.nodes.Node
    public int i() {
        return this.f99031e.size();
    }

    public boolean j0() {
        return this.f99029c.c();
    }

    public String k0() {
        StringBuilder r3 = new StringBuilder();
        l0(r3);
        return r3.toString().trim();
    }

    @Override // org.jsoup.nodes.Node
    public /* bridge */ /* synthetic */ Node l() {
        return Z();
    }

    @Override // org.jsoup.nodes.Node
    protected /* bridge */ /* synthetic */ Node m(Node r3) {
        return b0(r3);
    }

    public final Element m0() {
        return (Element) this.f99057a;
    }

    @Override // org.jsoup.nodes.Node
    protected void n(String r3) {
        this.f99033g = r3;
    }

    @Override // org.jsoup.nodes.Node
    protected List o() {
        if (this.f99031e != f99027h) goto L6;
        this.f99031e = new NodeList(this, 4);
    L6:
        return this.f99031e;
    }

    public Element o0() {
        if (this.f99057a != null) goto L5;
        return null;
    L5:
        List r3 = m0().X();
        int r4 = i0(this, r3);
        Validate.e(Integer.valueOf(r4));
        if (r4 > 0) goto L8;
        return null;
    L8:
        return (Element) r3.get(r4 - 1);
    }

    public Elements p0() {
        if (this.f99057a == null) goto L5;
        List r3 = m0().X();
        Elements r4 = new Elements(r3.size() - 1);
        Iterator r5 = r3.iterator();
    L8:
        if (r5.hasNext() == false) goto L12;
        Element r6 = (Element) r5.next();
        if (r6 == this) goto L8;
        r4.add(r6);
        goto L8
    L12:
        return r4;
    L5:
        return new Elements(0);
    }

    public Tag q0() {
        return this.f99029c;
    }

    public String r0() {
        return this.f99029c.b();
    }

    @Override // org.jsoup.nodes.Node
    protected boolean s() {
        if (this.f99032f == null) goto L6;
        return true;
    L6:
        return false;
    }

    public String t0() {
        final StringBuilder r3 = new StringBuilder();
        NodeTraversor.a(new AnonymousClass1(this, r3), this);
        return r3.toString().trim();
    }

    @Override // org.jsoup.nodes.Node
    public String toString() {
        return y();
    }

    public List u0() {
        ArrayList r3 = new ArrayList();
        Iterator r4 = this.f99031e.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Node r5 = (Node) r4.next();
        if ((r5 instanceof TextNode) == false) goto L4;
        r3.add((TextNode) r5);
        goto L4
    L9:
        return Collections.unmodifiableList(r3);
    }

    @Override // org.jsoup.nodes.Node
    public String w() {
        return this.f99029c.b();
    }

    @Override // org.jsoup.nodes.Node
    void x() {
        super.x();
        this.f99030d = null;
    }

    public Element(Tag r3, String r4) {
        this(r3, r4, null);
    }
}
