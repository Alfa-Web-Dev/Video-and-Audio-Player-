package org.jsoup.select;

import androidx.webkit.ProxyConfig;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.PseudoTextElement;
import org.jsoup.nodes.TextNode;
import org.jsoup.nodes.XmlDeclaration;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Evaluator {

    public static final class AllElements extends Evaluator {
        public AllElements() {
        }

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            return true;
        }

        public String toString() {
            return ProxyConfig.MATCH_ALL_SCHEMES;
        }
    }

    public static final class Attribute extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f99228a;

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            return r4.r(this.f99228a);
        }

        public String toString() {
            return String.format("[%s]", new Object[]{this.f99228a});
        }
    }

    public static abstract class AttributeKeyPair extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f99229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f99230b;
    }

    public static final class AttributeStarting extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f99231a;

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            Iterator r5 = r4.e().l().iterator();
        L4:
            if (r5.hasNext() == false) goto L9;
            if (Normalizer.a(((org.jsoup.nodes.Attribute) r5.next()).c()).startsWith(this.f99231a) == false) goto L4;
            return true;
        L9:
            return false;
        }

        public String toString() {
            return String.format("[^%s]", new Object[]{this.f99231a});
        }
    }

    public static final class AttributeWithValue extends AttributeKeyPair {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if (r4.r(this.f99229a) == true) goto L5;
            return false;
        L5:
            if (this.f99230b.equalsIgnoreCase(r4.c(this.f99229a).trim()) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public String toString() {
            return String.format("[%s=%s]", new Object[]{this.f99229a, this.f99230b});
        }
    }

    public static final class AttributeWithValueContaining extends AttributeKeyPair {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if (r4.r(this.f99229a) == true) goto L5;
            return false;
        L5:
            if (Normalizer.a(r4.c(this.f99229a)).contains(this.f99230b) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public String toString() {
            return String.format("[%s*=%s]", new Object[]{this.f99229a, this.f99230b});
        }
    }

    public static final class AttributeWithValueEnding extends AttributeKeyPair {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if (r4.r(this.f99229a) == true) goto L5;
            return false;
        L5:
            if (Normalizer.a(r4.c(this.f99229a)).endsWith(this.f99230b) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public String toString() {
            return String.format("[%s$=%s]", new Object[]{this.f99229a, this.f99230b});
        }
    }

    public static final class AttributeWithValueMatching extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f99232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Pattern f99233b;

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if (r4.r(this.f99232a) == true) goto L5;
            return false;
        L5:
            if (this.f99233b.matcher(r4.c(this.f99232a)).find() == false) goto L10;
            return true;
        L10:
            return false;
        }

        public String toString() {
            return String.format("[%s~=%s]", new Object[]{this.f99232a, this.f99233b.toString()});
        }
    }

    public static final class AttributeWithValueNot extends AttributeKeyPair {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            return !this.f99230b.equalsIgnoreCase(r4.c(this.f99229a));
        }

        public String toString() {
            return String.format("[%s!=%s]", new Object[]{this.f99229a, this.f99230b});
        }
    }

    public static final class AttributeWithValueStarting extends AttributeKeyPair {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if (r4.r(this.f99229a) == true) goto L5;
            return false;
        L5:
            if (Normalizer.a(r4.c(this.f99229a)).startsWith(this.f99230b) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public String toString() {
            return String.format("[%s^=%s]", new Object[]{this.f99229a, this.f99230b});
        }
    }

    public static final class Class extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f99234a;

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            return r4.e0(this.f99234a);
        }

        public String toString() {
            return String.format(".%s", new Object[]{this.f99234a});
        }
    }

    public static final class ContainsData extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f99235a;

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            return Normalizer.a(r4.a0()).contains(this.f99235a);
        }

        public String toString() {
            return String.format(":containsData(%s)", new Object[]{this.f99235a});
        }
    }

    public static final class ContainsOwnText extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f99236a;

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            return Normalizer.a(r4.k0()).contains(this.f99236a);
        }

        public String toString() {
            return String.format(":containsOwn(%s)", new Object[]{this.f99236a});
        }
    }

    public static final class ContainsText extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f99237a;

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            return Normalizer.a(r4.t0()).contains(this.f99237a);
        }

        public String toString() {
            return String.format(":contains(%s)", new Object[]{this.f99237a});
        }
    }

    public static abstract class CssNthEvaluator extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final int f99238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final int f99239b;

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r5, Element r6) {
            Element r3 = r6.m0();
            if (r3 != null) goto L5;
        L18:
            return false;
        L5:
            if ((r3 instanceof Document) == true) goto L18;
            int r7 = b(r5, r6);
            int r8 = this.f99238a;
            if (r8 == 0) goto L10;
            int r4 = this.f99239b;
            if (((r7 - r4) * r8) < 0) goto L18;
            if (((r7 - r4) % r8) != 0) goto L18;
            return true;
        L10:
            if (r7 != this.f99239b) goto L12;
            return true;
        L12:
            return false;
        }

        protected abstract int b(Element r3, Element r4);

        protected abstract String c();

        public String toString() {
            if (this.f99238a != 0) goto L7;
            return String.format(":%s(%d)", new Object[]{c(), Integer.valueOf(this.f99239b)});
        L7:
            if (this.f99239b != 0) goto L11;
            return String.format(":%s(%dn)", new Object[]{c(), Integer.valueOf(this.f99238a)});
        L11:
            return String.format(":%s(%dn%+d)", new Object[]{c(), Integer.valueOf(this.f99238a), Integer.valueOf(this.f99239b)});
        }
    }

    public static final class Id extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f99240a;

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            return this.f99240a.equals(r4.h0());
        }

        public String toString() {
            return String.format("#%s", new Object[]{this.f99240a});
        }
    }

    public static final class IndexEquals extends IndexEvaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if (r4.c0() != this.f99241a) goto L6;
            return true;
        L6:
            return false;
        }

        public String toString() {
            return String.format(":eq(%d)", new Object[]{Integer.valueOf(this.f99241a)});
        }
    }

    public static abstract class IndexEvaluator extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f99241a;
    }

    public static final class IndexGreaterThan extends IndexEvaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if (r4.c0() <= this.f99241a) goto L6;
            return true;
        L6:
            return false;
        }

        public String toString() {
            return String.format(":gt(%d)", new Object[]{Integer.valueOf(this.f99241a)});
        }
    }

    public static final class IndexLessThan extends IndexEvaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if (r3 != r4) goto L4;
            return false;
        L4:
            if (r4.c0() >= this.f99241a) goto L9;
            return true;
        L9:
            return false;
        }

        public String toString() {
            return String.format(":lt(%d)", new Object[]{Integer.valueOf(this.f99241a)});
        }
    }

    public static final class IsEmpty extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            Iterator r5 = r4.j().iterator();
        L4:
            if (r5.hasNext() == false) goto L13;
            Node r6 = (Node) r5.next();
            if ((r6 instanceof Comment) == true) goto L4;
            if ((r6 instanceof XmlDeclaration) == true) goto L4;
            if ((r6 instanceof DocumentType) == true) goto L4;
            return false;
        L13:
            return true;
        }

        public String toString() {
            return ":empty";
        }
    }

    public static final class IsFirstChild extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            Element r5 = r4.m0();
            if (r5 != null) goto L5;
            return false;
        L5:
            if ((r5 instanceof Document) == false) goto L7;
            return false;
        L7:
            if (r4.c0() != 0) goto L13;
            return true;
        L13:
            return false;
        }

        public String toString() {
            return ":first-child";
        }
    }

    public static final class IsFirstOfType extends IsNthOfType {
        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        public String toString() {
            return ":first-of-type";
        }
    }

    public static final class IsLastChild extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            Element r5 = r4.m0();
            if (r5 != null) goto L5;
            return false;
        L5:
            if ((r5 instanceof Document) == false) goto L7;
            return false;
        L7:
            if (r4.c0() != (r5.Y().size() - 1)) goto L12;
            return true;
        L12:
            return false;
        }

        public String toString() {
            return ":last-child";
        }
    }

    public static final class IsLastOfType extends IsNthLastOfType {
        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        public String toString() {
            return ":last-of-type";
        }
    }

    public static final class IsNthChild extends CssNthEvaluator {
        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        protected int b(Element r3, Element r4) {
            return r4.c0() + 1;
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        protected String c() {
            return "nth-child";
        }
    }

    public static final class IsNthLastChild extends CssNthEvaluator {
        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        protected int b(Element r3, Element r4) {
            return r4.m0().Y().size() - r4.c0();
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        protected String c() {
            return "nth-last-child";
        }
    }

    public static class IsNthLastOfType extends CssNthEvaluator {
        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        protected int b(Element r5, Element r6) {
            Elements r7 = r6.m0().Y();
            int r3 = r6.c0();
            int r4 = 0;
        L4:
            if (r3 >= r7.size()) goto L9;
            if (r7.get(r3).q0().equals(r6.q0()) == false) goto L8;
            r4 = r4 + 1;
        L8:
            r3 = r3 + 1;
            goto L4
        L9:
            return r4;
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        protected String c() {
            return "nth-last-of-type";
        }
    }

    public static class IsNthOfType extends CssNthEvaluator {
        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        protected int b(Element r5, Element r6) {
            Iterator<Element> r7 = r6.m0().Y().iterator();
            int r3 = 0;
        L4:
            if (r7.hasNext() == false) goto L9;
            Element r4 = r7.next();
            if (r4.q0().equals(r6.q0()) == false) goto L8;
            r3 = r3 + 1;
        L8:
            if (r4 != r6) goto L4;
        L9:
            return r3;
        }

        @Override // org.jsoup.select.Evaluator.CssNthEvaluator
        protected String c() {
            return "nth-of-type";
        }
    }

    public static final class IsOnlyChild extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            Element r5 = r4.m0();
            if (r5 != null) goto L5;
            return false;
        L5:
            if ((r5 instanceof Document) == false) goto L7;
            return false;
        L7:
            if (r4.p0().size() != 0) goto L13;
            return true;
        L13:
            return false;
        }

        public String toString() {
            return ":only-child";
        }
    }

    public static final class IsOnlyOfType extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r5, Element r6) {
            Element r7 = r6.m0();
            if (r7 != null) goto L5;
        L16:
            return false;
        L5:
            if ((r7 instanceof Document) == true) goto L16;
            Iterator<Element> r8 = r7.Y().iterator();
            int r3 = 0;
        L9:
            if (r8.hasNext() == false) goto L14;
            if (r8.next().q0().equals(r6.q0()) == false) goto L9;
            r3 = r3 + 1;
            goto L9
        L14:
            if (r3 != 1) goto L16;
            return true;
        }

        public String toString() {
            return ":only-of-type";
        }
    }

    public static final class IsRoot extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if ((r3 instanceof Document) == false) goto L5;
            r3 = r3.W(0);
        L5:
            if (r4 != r3) goto L8;
            return true;
        L8:
            return false;
        }

        public String toString() {
            return ":root";
        }
    }

    public static final class MatchText extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r6, Element r7) {
            if ((r7 instanceof PseudoTextElement) == false) goto L6;
            return true;
        L6:
            Iterator r8 = r7.u0().iterator();
        L8:
            if (r8.hasNext() == false) goto L10;
            Node r3 = (TextNode) r8.next();
            PseudoTextElement r4 = new PseudoTextElement(org.jsoup.parser.Tag.h(r7.r0()), r7.f(), r7.e());
            r3.L(r4);
            r4.T(r3);
            goto L8
        L10:
            return false;
        }

        public String toString() {
            return ":matchText";
        }
    }

    public static final class Matches extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Pattern f99242a;

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            return this.f99242a.matcher(r4.t0()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", new Object[]{this.f99242a});
        }
    }

    public static final class MatchesOwn extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Pattern f99243a;

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            return this.f99243a.matcher(r4.k0()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", new Object[]{this.f99243a});
        }
    }

    public static final class Tag extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f99244a;

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            return r4.r0().equalsIgnoreCase(this.f99244a);
        }

        public String toString() {
            return String.format("%s", new Object[]{this.f99244a});
        }
    }

    public static final class TagEndsWith extends Evaluator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f99245a;

        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            return r4.r0().endsWith(this.f99245a);
        }

        public String toString() {
            return String.format("%s", new Object[]{this.f99245a});
        }
    }

    protected Evaluator() {
    }

    public abstract boolean a(Element r3, Element r4);
}
