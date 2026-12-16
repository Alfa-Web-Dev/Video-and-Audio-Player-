package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class SpreadBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f86635a;

    public SpreadBuilder(int r3) {
        this.f86635a = new ArrayList(r3);
    }

    public void a(Object r3) {
        this.f86635a.add(r3);
    }

    public void b(Object r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if ((r4 instanceof Object[]) == false) goto L11;
        Object[] r5 = (Object[]) r4;
        if (r5.length <= 0) goto L26;
        ArrayList r3 = this.f86635a;
        r3.ensureCapacity(r3.size() + r5.length);
        Collections.addAll(this.f86635a, r5);
        return;
    L26:
        return;
    L11:
        if ((r4 instanceof Collection) == false) goto L15;
        this.f86635a.addAll((Collection) r4);
        return;
    L15:
        if ((r4 instanceof Iterable) == false) goto L21;
        Iterator r6 = ((Iterable) r4).iterator();
    L18:
        if (r6.hasNext() == false) goto L32;
        this.f86635a.add(r6.next());
        goto L18
    L32:
        return;
    L21:
        if ((r4 instanceof Iterator) == false) goto L28;
        Iterator r7 = (Iterator) r4;
    L24:
        if (r7.hasNext() == false) goto L33;
        this.f86635a.add(r7.next());
        goto L24
    L33:
        return;
    L28:
        throw new UnsupportedOperationException("Don't know how to spread " + r4.getClass());
    }

    public int c() {
        return this.f86635a.size();
    }

    public Object[] d(Object[] r3) {
        return this.f86635a.toArray(r3);
    }
}
