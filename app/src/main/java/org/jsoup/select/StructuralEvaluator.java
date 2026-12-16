package org.jsoup.select;

import java.util.Iterator;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes6.dex */
abstract class StructuralEvaluator extends Evaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Evaluator f99256a;

    static class Has extends StructuralEvaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r4, Element r5) {
            Iterator<Element> r3 = r5.d0().iterator();
        L4:
            if (r3.hasNext() == false) goto L11;
            Element r6 = r3.next();
            if (r6 == r5) goto L4;
            if (this.f99256a.a(r4, r6) == false) goto L4;
            return true;
        L11:
            return false;
        }

        public String toString() {
            return String.format(":has(%s)", new Object[]{this.f99256a});
        }
    }

    static class ImmediateParent extends StructuralEvaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if (r3 != r4) goto L5;
            return false;
        L5:
            Element r5 = r4.m0();
            if (r5 != null) goto L8;
        L11:
            return false;
        L8:
            if (this.f99256a.a(r3, r5) == false) goto L11;
            return true;
        }

        public String toString() {
            return String.format(":ImmediateParent%s", new Object[]{this.f99256a});
        }
    }

    static class ImmediatePreviousSibling extends StructuralEvaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if (r3 != r4) goto L5;
            return false;
        L5:
            Element r5 = r4.o0();
            if (r5 != null) goto L8;
        L11:
            return false;
        L8:
            if (this.f99256a.a(r3, r5) == false) goto L11;
            return true;
        }

        public String toString() {
            return String.format(":prev%s", new Object[]{this.f99256a});
        }
    }

    static class Not extends StructuralEvaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            return !this.f99256a.a(r3, r4);
        }

        public String toString() {
            return String.format(":not%s", new Object[]{this.f99256a});
        }
    }

    static class Parent extends StructuralEvaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if (r3 != r4) goto L5;
            return false;
        L5:
            Element r5 = r4.m0();
        L7:
            if (this.f99256a.a(r3, r5) == true) goto L8;
            if (r5 == r3) goto L11;
            r5 = r5.m0();
            goto L7
        L11:
            return false;
        L8:
            return true;
        }

        public String toString() {
            return String.format(":parent%s", new Object[]{this.f99256a});
        }
    }

    static class PreviousSibling extends StructuralEvaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if (r3 != r4) goto L5;
            return false;
        L5:
            Element r5 = r4.o0();
        L6:
            if (r5 == null) goto L12;
            if (this.f99256a.a(r3, r5) == true) goto L9;
            r5 = r5.o0();
            goto L6
        L9:
            return true;
        L12:
            return false;
        }

        public String toString() {
            return String.format(":prev*%s", new Object[]{this.f99256a});
        }
    }

    static class Root extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r3, Element r4) {
            if (r3 != r4) goto L5;
            return true;
        L5:
            return false;
        }
    }
}
