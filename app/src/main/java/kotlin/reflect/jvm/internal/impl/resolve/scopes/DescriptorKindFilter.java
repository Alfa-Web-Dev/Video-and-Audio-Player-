package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DescriptorKindFilter {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f89795c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f89796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f89797e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f89798f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f89799g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f89800h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f89801i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f89802j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f89803k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f89804l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f89805m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f89806n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final DescriptorKindFilter f89807o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final DescriptorKindFilter f89808p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final DescriptorKindFilter f89809q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final DescriptorKindFilter f89810r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final DescriptorKindFilter f89811s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final DescriptorKindFilter f89812t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final DescriptorKindFilter f89813u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final DescriptorKindFilter f89814v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final DescriptorKindFilter f89815w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final DescriptorKindFilter f89816x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List f89817y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final List f89818z = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f89819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f89820b;

    @SourceDebugExtension
    public static final class Companion {

        private static final class MaskToName {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f89821a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f89822b;

            public MaskToName(int r3, String r4) {
                Intrinsics.h(r4, "name");
                this.f89821a = r3;
                this.f89822b = r4;
            }

            public final int a() {
                return this.f89821a;
            }

            public final String b() {
                return this.f89822b;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ int a(Companion r3) {
            return r3.j();
        }

        private final int j() {
            int r3 = DescriptorKindFilter.f();
            DescriptorKindFilter.k(DescriptorKindFilter.f() << 1);
            return r3;
        }

        public final int b() {
            return DescriptorKindFilter.b();
        }

        public final int c() {
            return DescriptorKindFilter.c();
        }

        public final int d() {
            return DescriptorKindFilter.d();
        }

        public final int e() {
            return DescriptorKindFilter.e();
        }

        public final int f() {
            return DescriptorKindFilter.g();
        }

        public final int g() {
            return DescriptorKindFilter.h();
        }

        public final int h() {
            return DescriptorKindFilter.i();
        }

        public final int i() {
            return DescriptorKindFilter.j();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Companion r3 = new Companion(null);
        f89795c = r3;
        f89796d = 1;
        int r4 = Companion.a(r3);
        f89797e = r4;
        int r5 = Companion.a(r3);
        f89798f = r5;
        int r6 = Companion.a(r3);
        f89799g = r6;
        int r7 = Companion.a(r3);
        f89800h = r7;
        int r8 = Companion.a(r3);
        f89801i = r8;
        int r9 = Companion.a(r3);
        f89802j = r9;
        int r10 = Companion.a(r3) - 1;
        f89803k = r10;
        int r11 = (r4 | r5) | r6;
        f89804l = r11;
        int r12 = (r5 | r8) | r9;
        f89805m = r12;
        int r13 = r8 | r9;
        f89806n = r13;
        int r14 = 2;
        f89807o = new DescriptorKindFilter(r10, 0 == true ? 1 : 0, r14, 0 == true ? 1 : 0);
        f89808p = new DescriptorKindFilter(r13, 0 == true ? 1 : 0, r14, 0 == true ? 1 : 0);
        f89809q = new DescriptorKindFilter(r4, 0 == true ? 1 : 0, r14, 0 == true ? 1 : 0);
        f89810r = new DescriptorKindFilter(r5, 0 == true ? 1 : 0, r14, 0 == true ? 1 : 0);
        f89811s = new DescriptorKindFilter(r6, 0 == true ? 1 : 0, r14, 0 == true ? 1 : 0);
        f89812t = new DescriptorKindFilter(r11, 0 == true ? 1 : 0, r14, 0 == true ? 1 : 0);
        f89813u = new DescriptorKindFilter(r7, 0 == true ? 1 : 0, r14, 0 == true ? 1 : 0);
        f89814v = new DescriptorKindFilter(r8, 0 == true ? 1 : 0, r14, 0 == true ? 1 : 0);
        f89815w = new DescriptorKindFilter(r9, 0 == true ? 1 : 0, r14, 0 == true ? 1 : 0);
        f89816x = new DescriptorKindFilter(r12, 0 == true ? 1 : 0, r14, 0 == true ? 1 : 0);
        Field[] r15 = DescriptorKindFilter.class.getFields();
        Intrinsics.g(r15, "T::class.java.fields");
        ArrayList r16 = new ArrayList();
        int r17 = r15.length;
        int r18 = 0;
        int r19 = 0;
    L3:
        if (r19 >= r17) goto L8;
        Field r20 = r15[r19];
        if (Modifier.isStatic(r20.getModifiers()) == false) goto L7;
        r16.add(r20);
    L7:
        r19 = r19 + 1;
        goto L3
    L8:
        ArrayList r21 = new ArrayList();
        Iterator r22 = r16.iterator();
    L10:
        if (r22.hasNext() == false) goto L20;
        Field r23 = (Field) r22.next();
        Object r24 = r23.get(null);
        if ((r24 instanceof DescriptorKindFilter) == false) goto L14;
        DescriptorKindFilter r25 = (DescriptorKindFilter) r24;
    L15:
        if (r25 == null) goto L17;
        int r26 = r25.f89820b;
        String r27 = r23.getName();
        Intrinsics.g(r27, "field.name");
        Companion.MaskToName r28 = new Companion.MaskToName(r26, r27);
    L18:
        if (r28 == null) goto L10;
        r21.add(r28);
        goto L10
    L17:
        r28 = null;
        goto L18
    L14:
        r25 = null;
        goto L15
    L20:
        f89817y = r21;
        Field[] r29 = DescriptorKindFilter.class.getFields();
        Intrinsics.g(r29, "T::class.java.fields");
        ArrayList r30 = new ArrayList();
        int r31 = r29.length;
    L21:
        if (r18 >= r31) goto L26;
        Field r32 = r29[r18];
        if (Modifier.isStatic(r32.getModifiers()) == false) goto L25;
        r30.add(r32);
    L25:
        r18 = r18 + 1;
        goto L21
    L26:
        ArrayList r33 = new ArrayList();
        Iterator r34 = r30.iterator();
    L28:
        if (r34.hasNext() == false) goto L32;
        Object r35 = r34.next();
        if (Intrinsics.c(((Field) r35).getType(), Integer.TYPE) == false) goto L28;
        r33.add(r35);
        goto L28
    L32:
        ArrayList r36 = new ArrayList();
        Iterator r37 = r33.iterator();
    L34:
        if (r37.hasNext() == false) goto L41;
        Field r38 = (Field) r37.next();
        Object r39 = r38.get(null);
        Intrinsics.f(r39, "null cannot be cast to non-null type kotlin.Int");
        int r40 = ((Integer) r39).intValue();
        if (r40 != ((-r40) & r40)) goto L38;
        String r41 = r38.getName();
        Intrinsics.g(r41, "field.name");
        Companion.MaskToName r42 = new Companion.MaskToName(r40, r41);
    L39:
        if (r42 == null) goto L34;
        r36.add(r42);
        goto L34
    L38:
        r42 = null;
        goto L39
    L41:
        f89818z = r36;
    }

    public DescriptorKindFilter(int r3, List r4) {
        Intrinsics.h(r4, "excludes");
        this.f89819a = r4;
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r3 = r3 & (~((DescriptorKindExclude) r5.next()).a());
        goto L4
    L6:
        this.f89820b = r3;
    }

    public static final /* synthetic */ int b() {
        return f89803k;
    }

    public static final /* synthetic */ int c() {
        return f89804l;
    }

    public static final /* synthetic */ int d() {
        return f89801i;
    }

    public static final /* synthetic */ int e() {
        return f89797e;
    }

    public static final /* synthetic */ int f() {
        return f89796d;
    }

    public static final /* synthetic */ int g() {
        return f89800h;
    }

    public static final /* synthetic */ int h() {
        return f89798f;
    }

    public static final /* synthetic */ int i() {
        return f89799g;
    }

    public static final /* synthetic */ int j() {
        return f89802j;
    }

    public static final /* synthetic */ void k(int r3) {
        f89796d = r3;
    }

    public final boolean a(int r3) {
        if ((r3 & this.f89820b) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L5;
        return true;
    L5:
        if (r5 == null) goto L7;
        Class<?> r3 = r5.getClass();
    L9:
        if (Intrinsics.c(DescriptorKindFilter.class, r3) == true) goto L11;
        return false;
    L11:
        Intrinsics.f(r5, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        DescriptorKindFilter r6 = (DescriptorKindFilter) r5;
        if (Intrinsics.c(this.f89819a, r6.f89819a) == true) goto L15;
        return false;
    L15:
        if (this.f89820b == r6.f89820b) goto L17;
        return false;
    L17:
        return true;
    L7:
        r3 = null;
        goto L9
    }

    public int hashCode() {
        return (this.f89819a.hashCode() * 31) + this.f89820b;
    }

    public final List l() {
        return this.f89819a;
    }

    public final int m() {
        return this.f89820b;
    }

    public final DescriptorKindFilter n(int r3) {
        int r4 = r3 & this.f89820b;
        if (r4 != 0) goto L7;
        return null;
    L7:
        return new DescriptorKindFilter(r4, this.f89819a);
    }

    public String toString() {
        Iterator r3 = f89817y.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        Object r4 = r3.next();
        if (((Companion.MaskToName) r4).a() != this.f89820b) goto L4;
    L9:
        Companion.MaskToName r5 = (Companion.MaskToName) r4;
        if (r5 == null) goto L12;
        String r6 = r5.b();
    L13:
        if (r6 != null) goto L25;
        List r7 = f89818z;
        ArrayList r8 = new ArrayList();
        Iterator r9 = r7.iterator();
    L16:
        if (r9.hasNext() == false) goto L23;
        Companion.MaskToName r10 = (Companion.MaskToName) r9.next();
        if (a(r10.a()) == false) goto L20;
        String r11 = r10.b();
    L21:
        if (r11 == null) goto L16;
        r8.add(r11);
        goto L16
    L20:
        r11 = null;
        goto L21
    L23:
        r6 = CollectionsKt.B0(r8, " | ", null, null, 0, null, null, 62, null);
    L25:
        return "DescriptorKindFilter(" + r6 + ", " + this.f89819a + ')';
    L12:
        r6 = null;
        goto L13
    L8:
        r4 = null;
        goto L9
    }

    public /* synthetic */ DescriptorKindFilter(int r3, List r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L5;
        r4 = CollectionsKt.n();
    L5:
        this(r3, r4);
    }
}
