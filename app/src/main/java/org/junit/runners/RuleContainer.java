package org.junit.runners;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import org.junit.rules.MethodRule;
import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes4.dex */
class RuleContainer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Comparator f99522d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IdentityHashMap f99523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f99524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f99525c;

    static class RuleEntry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f99526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f99527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f99528c;

        RuleEntry(Object r3, int r4, Integer r5) {
            this.f99526a = r3;
            this.f99527b = r4;
            if (r5 == null) goto L5;
            int r6 = r5.intValue();
        L6:
            this.f99528c = r6;
            return;
        L5:
            r6 = -1;
            goto L6
        }
    }

    static {
        f99522d = new AnonymousClass1();
    }

    RuleContainer() {
        this.f99523a = new IdentityHashMap();
        this.f99524b = new ArrayList();
        this.f99525c = new ArrayList();
    }

    private List d() {
        ArrayList r3 = new ArrayList(this.f99525c.size() + this.f99524b.size());
        Iterator r4 = this.f99525c.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        MethodRule r5 = (MethodRule) r4.next();
        r3.add(new RuleEntry(r5, 0, (Integer) this.f99523a.get(r5)));
        goto L4
    L6:
        Iterator r6 = this.f99524b.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        TestRule r7 = (TestRule) r6.next();
        r3.add(new RuleEntry(r7, 1, (Integer) this.f99523a.get(r7)));
        goto L8
    L10:
        Collections.sort(r3, f99522d);
        return r3;
    }

    public void a(MethodRule r3) {
        this.f99525c.add(r3);
    }

    public void b(TestRule r3) {
        this.f99524b.add(r3);
    }

    public Statement c(FrameworkMethod r5, Description r6, Object r7, Statement r8) {
        if (this.f99525c.isEmpty() == true) goto L5;
    L7:
        Iterator r3 = d().iterator();
    L9:
        if (r3.hasNext() == false) goto L14;
        RuleEntry r4 = (RuleEntry) r3.next();
        if (r4.f99527b == 1) goto L12;
        r8 = ((MethodRule) r4.f99526a).a(r8, r5, r7);
        goto L9
    L12:
        r8 = ((TestRule) r4.f99526a).apply(r8, r6);
        goto L9
    L14:
        return r8;
    L5:
        if (this.f99524b.isEmpty() == false) goto L7;
        return r8;
    }

    public void e(Object r3, int r4) {
        this.f99523a.put(r3, Integer.valueOf(r4));
    }
}
