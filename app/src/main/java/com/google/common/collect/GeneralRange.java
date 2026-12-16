package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class GeneralRange<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparator f36354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f36355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f36356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BoundType f36357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f36358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f36359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BoundType f36360g;

    /* JADX WARN: Multi-variable type inference failed */
    private GeneralRange(Comparator r3, boolean r4, Object r5, BoundType r6, boolean r7, Object r8, BoundType r9) {
        this.f36354a = (Comparator) Preconditions.t(r3);
        this.f36355b = r4;
        this.f36358e = r7;
        this.f36356c = r5;
        this.f36357d = (BoundType) Preconditions.t(r6);
        this.f36359f = r8;
        this.f36360g = (BoundType) Preconditions.t(r9);
        if (r4 == false) goto L5;
        r3.compare(NullnessCasts.a(r5), NullnessCasts.a(r5));
    L5:
        if (r7 == false) goto L7;
        r3.compare(NullnessCasts.a(r8), NullnessCasts.a(r8));
    L7:
        if (r4 == false) goto L21;
        if (r7 == false) goto L22;
        int r10 = r3.compare(NullnessCasts.a(r5), NullnessCasts.a(r8));
        boolean r11 = false;
        if (r10 > 0) goto L12;
        boolean r12 = true;
    L13:
        Preconditions.n(r12, "lowerEndpoint (%s) > upperEndpoint (%s)", r5, r8);
        if (r10 != 0) goto L23;
        BoundType r13 = BoundType.f36186b;
        if (r6 != r13) goto L18;
        if (r9 != r13) goto L18;
    L19:
        Preconditions.d(r11);
        return;
    L18:
        r11 = true;
        goto L19
    L23:
        return;
    L12:
        r12 = false;
        goto L13
    L22:
        return;
    }

    static GeneralRange a(Comparator r8) {
        BoundType r4 = BoundType.f36186b;
        return new GeneralRange(r8, false, null, r4, false, null, r4);
    }

    static GeneralRange g(Comparator r8, Object r9, BoundType r10) {
        return new GeneralRange(r8, true, r9, r10, false, null, BoundType.f36186b);
    }

    static GeneralRange r(Comparator r8, Object r9, BoundType r10) {
        return new GeneralRange(r8, false, null, BoundType.f36186b, true, r9, r10);
    }

    Comparator d() {
        return this.f36354a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof GeneralRange) == false) goto L20;
        GeneralRange r5 = (GeneralRange) r4;
        if (this.f36354a.equals(r5.f36354a) == false) goto L20;
        if (this.f36355b != r5.f36355b) goto L20;
        if (this.f36358e != r5.f36358e) goto L20;
        if (h().equals(r5.h()) == false) goto L20;
        if (j().equals(r5.j()) == false) goto L20;
        if (Objects.a(i(), r5.i()) == false) goto L20;
        if (Objects.a(k(), r5.k()) == false) goto L20;
        return true;
    L20:
        return false;
    }

    boolean f(Object r3) {
        if (q(r3) == false) goto L5;
        return false;
    L5:
        if (p(r3) == true) goto L10;
        return true;
    L10:
        return false;
    }

    BoundType h() {
        return this.f36357d;
    }

    public int hashCode() {
        return Objects.b(new Object[]{this.f36354a, i(), h(), k(), j()});
    }

    Object i() {
        return this.f36356c;
    }

    BoundType j() {
        return this.f36360g;
    }

    Object k() {
        return this.f36359f;
    }

    boolean m() {
        return this.f36355b;
    }

    boolean n() {
        return this.f36358e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    GeneralRange o(GeneralRange r12) {
        Preconditions.t(r12);
        Preconditions.d(this.f36354a.equals(r12.f36354a));
        boolean r3 = this.f36355b;
        Object r4 = i();
        BoundType r5 = h();
        if (m() == true) goto L7;
        r3 = r12.f36355b;
        r4 = r12.i();
        r5 = r12.h();
    L5:
        boolean r6 = r3;
        boolean r7 = this.f36358e;
        Object r8 = k();
        BoundType r9 = j();
        if (n() == true) goto L19;
        r7 = r12.f36358e;
        r8 = r12.k();
        r9 = r12.j();
    L17:
        boolean r10 = r7;
        Object r11 = r8;
        if (r6 == false) goto L36;
        if (r10 == false) goto L36;
        int r13 = this.f36354a.compare(r4, r11);
        if (r13 > 0) goto L34;
        if (r13 != 0) goto L36;
        BoundType r14 = BoundType.f36186b;
        if (r5 != r14) goto L36;
        if (r9 != r14) goto L36;
    L34:
        r5 = BoundType.f36186b;
        r9 = BoundType.f36187c;
        Object r15 = r11;
    L35:
        BoundType r16 = r5;
        BoundType r17 = r9;
        return new GeneralRange(this.f36354a, r6, r15, r16, r10, r11, r17);
    L36:
        r15 = r4;
        goto L35
    L19:
        if (r12.n() == false) goto L17;
        int r18 = this.f36354a.compare(k(), r12.k());
        if (r18 > 0) goto L25;
        if (r18 != 0) goto L17;
        if (r12.j() != BoundType.f36186b) goto L17;
    L25:
        r8 = r12.k();
        r9 = r12.j();
        goto L17
    L7:
        if (r12.m() == false) goto L5;
        int r19 = this.f36354a.compare(i(), r12.i());
        if (r19 < 0) goto L13;
        if (r19 != 0) goto L5;
        if (r12.h() != BoundType.f36186b) goto L5;
    L13:
        r4 = r12.i();
        r5 = r12.h();
        goto L5
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean p(Object r6) {
        boolean r3 = false;
        if (n() == true) goto L5;
        return false;
    L5:
        int r7 = this.f36354a.compare(r6, NullnessCasts.a(k()));
        if (r7 <= 0) goto L8;
        boolean r4 = true;
    L9:
        if (r7 != 0) goto L11;
        boolean r8 = true;
    L13:
        if (j() != BoundType.f36186b) goto L16;
        r3 = true;
    L16:
        return (r8 & r3) | r4;
    L11:
        r8 = false;
        goto L13
    L8:
        r4 = false;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean q(Object r6) {
        boolean r3 = false;
        if (m() == true) goto L5;
        return false;
    L5:
        int r7 = this.f36354a.compare(r6, NullnessCasts.a(i()));
        if (r7 >= 0) goto L8;
        boolean r4 = true;
    L9:
        if (r7 != 0) goto L11;
        boolean r8 = true;
    L13:
        if (h() != BoundType.f36186b) goto L16;
        r3 = true;
    L16:
        return (r8 & r3) | r4;
    L11:
        r8 = false;
        goto L13
    L8:
        r4 = false;
        goto L9
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.f36354a);
        r3.append(":");
        BoundType r4 = this.f36357d;
        BoundType r5 = BoundType.f36187c;
        if (r4 != r5) goto L5;
        char r6 = '[';
    L6:
        r3.append(r6);
        if (this.f36355b == false) goto L9;
        Object r7 = this.f36356c;
    L10:
        r3.append(r7);
        r3.append(',');
        if (this.f36358e == false) goto L13;
        Object r8 = this.f36359f;
    L14:
        r3.append(r8);
        if (this.f36360g != r5) goto L17;
        char r9 = ']';
    L18:
        r3.append(r9);
        return r3.toString();
    L17:
        r9 = ')';
        goto L18
    L13:
        r8 = "∞";
        goto L14
    L9:
        r7 = "-∞";
        goto L10
    L5:
        r6 = '(';
        goto L6
    }
}
