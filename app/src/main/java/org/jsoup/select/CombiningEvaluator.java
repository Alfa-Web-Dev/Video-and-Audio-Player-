package org.jsoup.select;

import java.util.ArrayList;
import org.jsoup.helper.StringUtil;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes6.dex */
abstract class CombiningEvaluator extends Evaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList f99226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f99227b;

    static final class And extends CombiningEvaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r4, Element r5) {
            int r3 = 0;
        L4:
            if (r3 >= this.f99227b) goto L9;
            if (((Evaluator) this.f99226a.get(r3)).a(r4, r5) == false) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return false;
        L9:
            return true;
        }

        public String toString() {
            return StringUtil.f(this.f99226a, " ");
        }
    }

    static final class Or extends CombiningEvaluator {
        @Override // org.jsoup.select.Evaluator
        public boolean a(Element r4, Element r5) {
            int r3 = 0;
        L4:
            if (r3 >= this.f99227b) goto L10;
            if (((Evaluator) this.f99226a.get(r3)).a(r4, r5) == true) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return true;
        L10:
            return false;
        }

        public String toString() {
            return StringUtil.f(this.f99226a, ", ");
        }
    }
}
