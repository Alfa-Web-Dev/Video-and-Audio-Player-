package org.junit.runner.manipulation;

import java.util.Iterator;
import org.junit.runner.Description;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Filter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Filter f99460a = null;

    /* JADX INFO: renamed from: org.junit.runner.manipulation.Filter$2, reason: invalid class name */
    final class AnonymousClass2 extends Filter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Description f99461b;

        @Override // org.junit.runner.manipulation.Filter
        public boolean b(Description r3) {
            if (r3.v() == true) goto L5;
            Iterator r4 = r3.o().iterator();
        L8:
            if (r4.hasNext() == false) goto L13;
            if (b((Description) r4.next()) == false) goto L8;
            return true;
        L13:
            return false;
        L5:
            return this.f99461b.equals(r3);
        }
    }

    /* JADX INFO: renamed from: org.junit.runner.manipulation.Filter$3, reason: invalid class name */
    class AnonymousClass3 extends Filter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Filter f99462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Filter f99463c;

        @Override // org.junit.runner.manipulation.Filter
        public boolean b(Description r3) {
            if (this.f99462b.b(r3) == true) goto L5;
            return false;
        L5:
            if (this.f99463c.b(r3) == false) goto L10;
            return true;
        L10:
            return false;
        }
    }

    static {
        f99460a = new AnonymousClass1();
    }

    public Filter() {
    }

    public void a(Object r3) {
        if ((r3 instanceof Filterable) == true) goto L5;
        return;
    L5:
        ((Filterable) r3).filter(this);
    }

    public abstract boolean b(Description r3);
}
