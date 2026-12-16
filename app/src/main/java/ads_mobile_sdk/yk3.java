package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yk3 implements gt0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f19161c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f19162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f19163b;

    static {
        ok1.a(Collections.EMPTY_SET);
    }

    public yk3(List r3, List r4) {
        this.f19162a = r3;
        this.f19163b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        int r3 = this.f19162a.size();
        ArrayList r4 = new ArrayList(this.f19163b.size());
        int r5 = this.f19163b.size();
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r7 >= r5) goto L6;
        Collection r8 = (Collection) ((n03) this.f19163b.get(r7)).get();
        r3 = r3 + r8.size();
        r4.add(r8);
        r7 = r7 + 1;
        goto L3
    L6:
        if (r3 >= 3) goto L9;
        int r9 = r3 + 1;
    L12:
        HashSet r10 = new HashSet(r9);
        int r11 = this.f19162a.size();
        int r12 = 0;
    L13:
        if (r12 >= r11) goto L15;
        Object r13 = ((n03) this.f19162a.get(r12)).get();
        r13.getClass();
        r10.add(r13);
        r12 = r12 + 1;
        goto L13
    L15:
        int r14 = r4.size();
    L16:
        if (r6 >= r14) goto L23;
        Iterator r15 = ((Collection) r4.get(r6)).iterator();
    L19:
        if (r15.hasNext() == false) goto L21;
        Object r16 = r15.next();
        r16.getClass();
        r10.add(r16);
        goto L19
    L21:
        r6 = r6 + 1;
        goto L16
    L23:
        return Collections.unmodifiableSet(r10);
    L9:
        if (r3 >= 1073741824) goto L11;
        r9 = (int) ((r3 / 0.75f) + 1.0f);
        goto L12
    L11:
        r9 = Integer.MAX_VALUE;
        goto L12
    }
}
