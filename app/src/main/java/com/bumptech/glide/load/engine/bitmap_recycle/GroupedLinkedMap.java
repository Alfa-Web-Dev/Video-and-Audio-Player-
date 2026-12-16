package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.Poolable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class GroupedLinkedMap<K extends Poolable, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedEntry f24851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f24852b;

    private static class LinkedEntry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f24853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f24854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        LinkedEntry f24855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        LinkedEntry f24856d;

        LinkedEntry() {
            this(null);
        }

        public void a(Object r3) {
            if (this.f24854b != null) goto L5;
            this.f24854b = new ArrayList();
        L5:
            this.f24854b.add(r3);
        }

        public Object b() {
            int r3 = c();
            if (r3 > 0) goto L5;
            return null;
        L5:
            return this.f24854b.remove(r3 - 1);
        }

        public int c() {
            List r3 = this.f24854b;
            if (r3 != null) goto L5;
            return 0;
        L5:
            return r3.size();
        }

        LinkedEntry(Object r3) {
            this.f24856d = this;
            this.f24855c = this;
            this.f24853a = r3;
        }
    }

    GroupedLinkedMap() {
        this.f24851a = new LinkedEntry();
        this.f24852b = new HashMap();
    }

    private void b(LinkedEntry r3) {
        e(r3);
        LinkedEntry r4 = this.f24851a;
        r3.f24856d = r4;
        r3.f24855c = r4.f24855c;
        g(r3);
    }

    private void c(LinkedEntry r3) {
        e(r3);
        LinkedEntry r4 = this.f24851a;
        r3.f24856d = r4.f24856d;
        r3.f24855c = r4;
        g(r3);
    }

    private static void e(LinkedEntry r3) {
        LinkedEntry r4 = r3.f24856d;
        r4.f24855c = r3.f24855c;
        r3.f24855c.f24856d = r4;
    }

    private static void g(LinkedEntry r3) {
        r3.f24855c.f24856d = r3;
        r3.f24856d.f24855c = r3;
    }

    public Object a(Poolable r3) {
        LinkedEntry r4 = (LinkedEntry) this.f24852b.get(r3);
        if (r4 != null) goto L5;
        r4 = new LinkedEntry(r3);
        this.f24852b.put(r3, r4);
    L6:
        b(r4);
        return r4.b();
    L5:
        r3.a();
        goto L6
    }

    public void d(Poolable r3, Object r4) {
        LinkedEntry r5 = (LinkedEntry) this.f24852b.get(r3);
        if (r5 != null) goto L5;
        r5 = new LinkedEntry(r3);
        c(r5);
        this.f24852b.put(r3, r5);
    L6:
        r5.a(r4);
        return;
    L5:
        r3.a();
        goto L6
    }

    public Object f() {
        LinkedEntry r3 = this.f24851a.f24856d;
    L4:
        if (r3.equals(this.f24851a) == true) goto L9;
        Object r4 = r3.b();
        if (r4 != null) goto L7;
        e(r3);
        this.f24852b.remove(r3.f24853a);
        ((Poolable) r3.f24853a).a();
        r3 = r3.f24856d;
        goto L4
    L7:
        return r4;
    L9:
        return null;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder("GroupedLinkedMap( ");
        LinkedEntry r4 = this.f24851a.f24855c;
        boolean r5 = false;
    L4:
        if (r4.equals(this.f24851a) == true) goto L6;
        r3.append('{');
        r3.append(r4.f24853a);
        r3.append(':');
        r3.append(r4.c());
        r3.append("}, ");
        r4 = r4.f24855c;
        r5 = true;
        goto L4
    L6:
        if (r5 == false) goto L8;
        r3.delete(r3.length() - 2, r3.length());
    L8:
        r3.append(" )");
        return r3.toString();
    }
}
