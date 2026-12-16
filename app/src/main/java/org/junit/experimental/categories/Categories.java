package org.junit.experimental.categories;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.junit.runner.Description;
import org.junit.runner.manipulation.Filter;
import org.junit.runners.Suite;

/* JADX INFO: loaded from: classes6.dex */
public class Categories extends Suite {

    public static class CategoryFilter extends Filter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f99266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f99267c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f99268d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f99269e;

        private static Set c(Description r3) {
            HashSet r4 = new HashSet();
            Collections.addAll(r4, d(r3));
            Collections.addAll(r4, d(h(r3)));
            return r4;
        }

        private static Class[] d(Description r3) {
            if (r3 == null) goto L5;
            Category r4 = (Category) r3.n(Category.class);
            if (r4 != null) goto L11;
            return new Class[0];
        L11:
            return r4.value();
        L5:
            return new Class[0];
        }

        private boolean e(Description r3) {
            Set r4 = c(r3);
            if (r4.isEmpty() == false) goto L7;
            return this.f99266b.isEmpty();
        L7:
            if (this.f99267c.isEmpty() == true) goto L17;
            if (this.f99269e == false) goto L14;
            if (g(r4, this.f99267c) == false) goto L17;
            return false;
        L14:
            if (f(r4, this.f99267c) == false) goto L17;
            return false;
        L17:
            if (this.f99266b.isEmpty() == false) goto L21;
            return true;
        L21:
            if (this.f99268d == false) goto L25;
            return g(r4, this.f99266b);
        L25:
            return f(r4, this.f99266b);
        }

        private boolean f(Set r3, Set r4) {
            Iterator r5 = r4.iterator();
        L4:
            if (r5.hasNext() == false) goto L9;
            if (Categories.D(r3, (Class) r5.next()) == true) goto L4;
            return false;
        L9:
            return true;
        }

        private boolean g(Set r3, Set r4) {
            Iterator r5 = r4.iterator();
        L4:
            if (r5.hasNext() == false) goto L9;
            if (Categories.D(r3, (Class) r5.next()) == false) goto L4;
            return true;
        L9:
            return false;
        }

        private static Description h(Description r3) {
            Class r4 = r3.s();
            if (r4 != null) goto L7;
            return null;
        L7:
            return Description.f(r4);
        }

        @Override // org.junit.runner.manipulation.Filter
        public boolean b(Description r3) {
            if (e(r3) == false) goto L5;
            return true;
        L5:
            Iterator r4 = r3.o().iterator();
        L7:
            if (r4.hasNext() == false) goto L11;
            if (b((Description) r4.next()) == false) goto L7;
            return true;
        L11:
            return false;
        }

        public String toString() {
            StringBuilder r3 = new StringBuilder("categories ");
            if (this.f99266b.isEmpty() == false) goto L5;
            Object r4 = "[all]";
        L6:
            r3.append(r4);
            if (this.f99267c.isEmpty() == true) goto L10;
            r3.append(" - ");
            r3.append(this.f99267c);
        L10:
            return r3.toString();
        L5:
            r4 = this.f99266b;
            goto L6
        }
    }

    /* JADX WARN: Method from annotation default annotation not found: matchAny */
    /* JADX WARN: Method from annotation default annotation not found: value */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface ExcludeCategory {
    }

    /* JADX WARN: Method from annotation default annotation not found: matchAny */
    /* JADX WARN: Method from annotation default annotation not found: value */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface IncludeCategory {
    }

    static /* synthetic */ boolean D(Set r3, Class r4) {
        return E(r3, r4);
    }

    private static boolean E(Set r3, Class r4) {
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        if (r4.isAssignableFrom((Class) r5.next()) == false) goto L4;
        return true;
    L9:
        return false;
    }
}
