package ads_mobile_sdk;

import ads_mobile_sdk.pt0.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class pt0<T extends b<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final pt0<?> f12596d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final kt3<T> f12597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f12598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f12599c;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12600a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f12601b = null;

        static {
            int[] r3 = new int[sd4.a.values().length];
            f12601b = r3;
            r3[sd4.a.f14384c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L40
        L81:
            f12601b[sd4.a.f14385d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L41
        L97:
            f12601b[sd4.a.f14386e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L42
        L105:
            f12601b[sd4.a.f14387f.ordinal()] = 4;     // Catch: NoSuchFieldError -> L43
        L109:
            f12601b[sd4.a.f14388g.ordinal()] = 5;     // Catch: NoSuchFieldError -> L44
        L69:
            f12601b[sd4.a.f14389h.ordinal()] = 6;     // Catch: NoSuchFieldError -> L45
        L71:
            f12601b[sd4.a.f14390i.ordinal()] = 7;     // Catch: NoSuchFieldError -> L46
        L89:
            f12601b[sd4.a.f14391j.ordinal()] = 8;     // Catch: NoSuchFieldError -> L47
        L91:
            f12601b[sd4.a.f14393l.ordinal()] = 9;     // Catch: NoSuchFieldError -> L48
        L111:
            f12601b[sd4.a.f14394m.ordinal()] = 10;     // Catch: NoSuchFieldError -> L49
        L115:
            f12601b[sd4.a.f14392k.ordinal()] = 11;     // Catch: NoSuchFieldError -> L50
        L73:
            f12601b[sd4.a.f14395n.ordinal()] = 12;     // Catch: NoSuchFieldError -> L51
        L79:
            f12601b[sd4.a.f14396o.ordinal()] = 13;     // Catch: NoSuchFieldError -> L52
        L95:
            f12601b[sd4.a.f14398q.ordinal()] = 14;     // Catch: NoSuchFieldError -> L53
        L101:
            f12601b[sd4.a.f14399r.ordinal()] = 15;     // Catch: NoSuchFieldError -> L54
        L119:
            f12601b[sd4.a.f14400s.ordinal()] = 16;     // Catch: NoSuchFieldError -> L55
        L67:
            f12601b[sd4.a.f14401t.ordinal()] = 17;     // Catch: NoSuchFieldError -> L56
        L83:
            f12601b[sd4.a.f14397p.ordinal()] = 18;     // Catch: NoSuchFieldError -> L57
        L29:
            int[] r9 = new int[sd4.b.values().length];
            f12600a = r9;
            r9[sd4.b.f14405b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L58
        L103:
            f12600a[sd4.b.f14406c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L59
        L107:
            f12600a[sd4.b.f14407d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L60
        L117:
            f12600a[sd4.b.f14408e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L61
        L75:
            f12600a[sd4.b.f14409f.ordinal()] = 5;     // Catch: NoSuchFieldError -> L62
        L85:
            f12600a[sd4.b.f14410g.ordinal()] = 6;     // Catch: NoSuchFieldError -> L63
        L87:
            f12600a[sd4.b.f14411h.ordinal()] = 7;     // Catch: NoSuchFieldError -> L64
        L93:
            f12600a[sd4.b.f14412i.ordinal()] = 8;     // Catch: NoSuchFieldError -> L65
        L113:
            f12600a[sd4.b.f14413j.ordinal()] = 9;     // Catch: NoSuchFieldError -> L66
            return;
        }
    }

    public interface b<T extends b<T>> extends Comparable<T> {
        boolean a();

        sd4.a b();

        boolean c();

        int getNumber();
    }

    static {
        f12596d = new pt0(true);
    }

    private pt0() {
        this.f12597a = new kt3();
    }

    public static int a(sd4.a r3, int r4, Object r5) {
        int r6 = e00.h(r4);
        if (r3 != sd4.a.f14393l) goto L6;
        r6 = r6 * 2;
    L6:
        return r6 + a(r3, r5);
    }

    public static <T extends b<T>> pt0<T> g() {
        return new pt0();
    }

    public int b() {
        int r3 = this.f12597a.size();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L5;
        Map.Entry<K, Object> r6 = this.f12597a.b(r4);
        at0.a(r6.getKey());
        r5 = r5 + a(null, r6.getValue());
        r4 = r4 + 1;
        goto L3
    L5:
        return r5;
    }

    public boolean c() {
        return this.f12597a.isEmpty();
    }

    public pt0<T> clone() {
        pt0<T> r3 = g();
        int r4 = this.f12597a.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        Map.Entry<K, Object> r6 = this.f12597a.b(r5);
        at0.a(r6.getKey());
        r3.b(null, r6.getValue());
        r5 = r5 + 1;
        goto L3
    L5:
        r3.f12599c = this.f12599c;
        return r3;
    }

    public boolean d() {
        int r3 = this.f12597a.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        if (b(this.f12597a.b(r4)) == false) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    public Iterator<Map.Entry<T, Object>> e() {
        if (c() == false) goto L7;
        return Collections.emptyIterator();
    L7:
        if (this.f12599c == false) goto L11;
        return new go1.b(this.f12597a.entrySet().iterator());
    L11:
        return this.f12597a.entrySet().iterator();
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof pt0) == true) goto L10;
        return false;
    L10:
        return a(this.f12597a, ((pt0) r3).f12597a);
    }

    public void f() {
        if (this.f12598b == false) goto L5;
        return;
    L5:
        int r3 = this.f12597a.size();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        Object r5 = this.f12597a.b(r4).getValue();
        if ((r5 instanceof z11) == false) goto L10;
        ((z11) r5).q();
    L10:
        r4 = r4 + 1;
        goto L6
    L11:
        this.f12597a.d();
        this.f12598b = true;
    }

    public int hashCode() {
        return this.f12597a.hashCode();
    }

    private void c(Map.Entry<T, Object> r3) {
        at0.a(r3.getKey());
        r3.getValue();
        throw null;
    }

    private pt0(kt3<T> r3) {
        this.f12597a = r3;
        f();
    }

    public static int a(b<?> r5, Object r6) {
        sd4.a r3 = r5.b();
        int r4 = r5.getNumber();
        if (r5.a() == false) goto L19;
        List r7 = (List) r6;
        int r8 = r7.size();
        int r9 = 0;
        if (r5.c() == true) goto L7;
        int r10 = 0;
    L15:
        if (r9 >= r8) goto L17;
        r10 = r10 + a(r3, r4, r7.get(r9));
        r9 = r9 + 1;
        goto L15
    L17:
        return r10;
    L7:
        if (r7.isEmpty() == false) goto L9;
        return 0;
    L9:
        int r11 = 0;
    L10:
        if (r9 >= r8) goto L13;
        r11 = r11 + a(r3, r7.get(r9));
        r9 = r9 + 1;
        goto L10
    L13:
        return e00.i(r11) + (e00.h(r4) + r11);
    L19:
        return a(r3, r4, r6);
    }

    private static <T extends b<T>> boolean b(Map.Entry<T, Object> r3) {
        at0.a(r3.getKey());
        throw null;
    }

    private void c(T r3, Object r4) {
        if (b(r3.b(), r4) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r3.getNumber()), r3.b().e(), r4.getClass().getName()}));
    }

    private pt0(boolean r3) {
        this(new kt3());
        f();
    }

    private static boolean b(sd4.a r3, Object r4) {
        rk1.a(r4);
        switch(a.f12600a[r3.e().ordinal()]) {
            case 1: goto L37;
            case 2: goto L35;
            case 3: goto L33;
            case 4: goto L31;
            case 5: goto L29;
            case 6: goto L27;
            case 7: goto L20;
            case 8: goto L13;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        if ((r4 instanceof g02) == false) goto L8;
    L11:
        return true;
    L8:
        if ((r4 instanceof go1) == true) goto L11;
        return false;
    L13:
        if ((r4 instanceof Integer) == false) goto L15;
    L18:
        return true;
    L15:
        if ((r4 instanceof rk1.a) == true) goto L18;
        return false;
    L20:
        if ((r4 instanceof ev) == false) goto L22;
    L25:
        return true;
    L22:
        if ((r4 instanceof byte[]) == true) goto L25;
        return false;
    L27:
        return r4 instanceof String;
    L29:
        return r4 instanceof Boolean;
    L31:
        return r4 instanceof Double;
    L33:
        return r4 instanceof Float;
    L35:
        return r4 instanceof Long;
    L37:
        return r4 instanceof Integer;
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m0clone() throws CloneNotSupportedException {
        return clone();
    }

    public void b(T r5, Object r6) {
        if (r5.a() == true) goto L5;
        c(r5, r6);
    L14:
        if ((r6 instanceof go1) == false) goto L16;
        this.f12599c = true;
    L16:
        this.f12597a.put(r5, r6);
        return;
    L5:
        if ((r6 instanceof List) == false) goto L11;
        List r7 = (List) r6;
        int r3 = r7.size();
        ArrayList r4 = new ArrayList(r3);
        int r8 = 0;
    L7:
        if (r8 >= r3) goto L9;
        Object r9 = r7.get(r8);
        c(r5, r9);
        r4.add(r9);
        r8 = r8 + 1;
        goto L7
    L9:
        r6 = r4;
        goto L14
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static boolean a(kt3<?> r3, kt3<?> r4) {
        if (r3.size() == r4.size()) goto L6;
        return false;
    L6:
        if (r3.keySet().equals(r4.keySet()) == true) goto L8;
        return false;
    L8:
        Iterator r5 = r3.entrySet().iterator();
    L10:
        if (r5.hasNext() == false) goto L14;
        Map.Entry r6 = (Map.Entry) r5.next();
        Object r7 = r6.getKey();
        if (a(r6.getValue(), r4.get(r7)) == true) goto L10;
        return false;
    L14:
        return true;
    }

    private static boolean a(Object r3, Object r4) {
        if (r3 != r4) goto L5;
        return true;
    L5:
        if (r3 == null) goto L18;
        if (r4 != null) goto L9;
        return false;
    L9:
        if ((r3 instanceof go1) == false) goto L13;
        return r3.equals(r4);
    L13:
        if ((r4 instanceof go1) == false) goto L17;
        return r4.equals(r3);
    L17:
        return r3.equals(r4);
    L18:
        return false;
    }

    public int a() {
        int r3 = this.f12597a.size();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r5 = r5 + a(this.f12597a.b(r4));
        r4 = r4 + 1;
        goto L3
    L5:
        return r5;
    }

    private int a(Map.Entry<T, Object> r3) {
        at0.a(r3.getKey());
        r3.getValue();
        throw null;
    }

    public static int a(sd4.a r3, boolean r4) {
        if (r4 == false) goto L6;
        return 2;
    L6:
        return r3.f();
    }

    public void a(pt0<T> r4) {
        int r3 = r4.f12597a.size();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        c(r4.f12597a.b(r5));
        r5 = r5 + 1;
        goto L3
    }

    public static void a(e00 r3, sd4.a r4, int r5, Object r6) throws IOException {
        if (r4 != sd4.a.f14393l) goto L6;
        r3.a(r5, (g02) r6);
        return;
    L6:
        r3.l(r5, a(r4, false));
        a(r3, r4, r6);
    }

    public static void a(e00 r3, sd4.a r4, Object r5) throws IOException {
        switch(a.f12601b[r4.ordinal()]) {
            case 1: goto L51;
            case 2: goto L49;
            case 3: goto L47;
            case 4: goto L45;
            case 5: goto L43;
            case 6: goto L41;
            case 7: goto L39;
            case 8: goto L37;
            case 9: goto L35;
            case 10: goto L33;
            case 11: goto L28;
            case 12: goto L22;
            case 13: goto L19;
            case 14: goto L17;
            case 15: goto L15;
            case 16: goto L13;
            case 17: goto L11;
            case 18: goto L6;
            default: goto L4;
        };
    L4:
        return;
    L11:
        r3.j(((Long) r5).longValue());
        return;
    L13:
        r3.o(((Integer) r5).intValue());
        return;
    L15:
        r3.i(((Long) r5).longValue());
        return;
    L17:
        r3.n(((Integer) r5).intValue());
        return;
    L19:
        r3.p(((Integer) r5).intValue());
        return;
    L33:
        r3.c((g02) r5);
        return;
    L35:
        r3.b((g02) r5);
        return;
    L37:
        r3.b(((Boolean) r5).booleanValue());
        return;
    L39:
        r3.l(((Integer) r5).intValue());
        return;
    L41:
        r3.g(((Long) r5).longValue());
        return;
    L43:
        r3.m(((Integer) r5).intValue());
        return;
    L45:
        r3.k(((Long) r5).longValue());
        return;
    L47:
        r3.h(((Long) r5).longValue());
        return;
    L49:
        r3.b(((Float) r5).floatValue());
        return;
    L51:
        r3.b(((Double) r5).doubleValue());
        return;
    L6:
        if ((r5 instanceof rk1.a) == false) goto L9;
        r3.k(((rk1.a) r5).getNumber());
        return;
    L9:
        r3.k(((Integer) r5).intValue());
        return;
    L22:
        if ((r5 instanceof ev) == false) goto L25;
        r3.b((ev) r5);
        return;
    L25:
        r3.c((byte[]) r5);
        return;
    L28:
        if ((r5 instanceof ev) == false) goto L31;
        r3.b((ev) r5);
        return;
    L31:
        r3.b((String) r5);
    }

    public static int a(sd4.a r3, Object r4) {
        switch(a.f12601b[r3.ordinal()]) {
            case 1: goto L57;
            case 2: goto L55;
            case 3: goto L53;
            case 4: goto L51;
            case 5: goto L49;
            case 6: goto L47;
            case 7: goto L45;
            case 8: goto L43;
            case 9: goto L41;
            case 10: goto L35;
            case 11: goto L29;
            case 12: goto L23;
            case 13: goto L21;
            case 14: goto L19;
            case 15: goto L17;
            case 16: goto L15;
            case 17: goto L13;
            case 18: goto L7;
            default: goto L5;
        };
    L5:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L7:
        if ((r4 instanceof rk1.a) == false) goto L11;
        return e00.a(((rk1.a) r4).getNumber());
    L11:
        return e00.a(((Integer) r4).intValue());
    L13:
        return e00.d(((Long) r4).longValue());
    L15:
        return e00.g(((Integer) r4).intValue());
    L17:
        return e00.c(((Long) r4).longValue());
    L19:
        return e00.f(((Integer) r4).intValue());
    L21:
        return e00.i(((Integer) r4).intValue());
    L23:
        if ((r4 instanceof ev) == false) goto L27;
        return e00.a((ev) r4);
    L27:
        return e00.a((byte[]) r4);
    L29:
        if ((r4 instanceof ev) == false) goto L33;
        return e00.a((ev) r4);
    L33:
        return e00.a((String) r4);
    L35:
        if ((r4 instanceof go1) == false) goto L39;
        return ((go1) r4).a();
    L39:
        return e00.a((g02) r4);
    L41:
        return ((g02) r4).getSerializedSize();
    L43:
        return e00.a(((Boolean) r4).booleanValue());
    L45:
        return e00.b(((Integer) r4).intValue());
    L47:
        return e00.a(((Long) r4).longValue());
    L49:
        return e00.c(((Integer) r4).intValue());
    L51:
        return e00.e(((Long) r4).longValue());
    L53:
        return e00.b(((Long) r4).longValue());
    L55:
        return e00.a(((Float) r4).floatValue());
    L57:
        return e00.a(((Double) r4).doubleValue());
    }
}
