package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite;

/* JADX INFO: loaded from: classes7.dex */
final class FieldSet<FieldDescriptorType extends FieldDescriptorLite<FieldDescriptorType>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final FieldSet f89426d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SmallSortedMap f89427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f89428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f89429c;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.FieldSet$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f89430a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f89431b = null;

        static {
            int[] r3 = new int[WireFormat.FieldType.values().length];
            f89431b = r3;
            r3[WireFormat.FieldType.f89516c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L40
        L81:
            f89431b[WireFormat.FieldType.f89517d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L41
        L97:
            f89431b[WireFormat.FieldType.f89518e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L42
        L105:
            f89431b[WireFormat.FieldType.f89519f.ordinal()] = 4;     // Catch: NoSuchFieldError -> L43
        L109:
            f89431b[WireFormat.FieldType.f89520g.ordinal()] = 5;     // Catch: NoSuchFieldError -> L44
        L69:
            f89431b[WireFormat.FieldType.f89521h.ordinal()] = 6;     // Catch: NoSuchFieldError -> L45
        L71:
            f89431b[WireFormat.FieldType.f89522i.ordinal()] = 7;     // Catch: NoSuchFieldError -> L46
        L89:
            f89431b[WireFormat.FieldType.f89523j.ordinal()] = 8;     // Catch: NoSuchFieldError -> L47
        L91:
            f89431b[WireFormat.FieldType.f89524k.ordinal()] = 9;     // Catch: NoSuchFieldError -> L48
        L111:
            f89431b[WireFormat.FieldType.f89527n.ordinal()] = 10;     // Catch: NoSuchFieldError -> L49
        L115:
            f89431b[WireFormat.FieldType.f89528o.ordinal()] = 11;     // Catch: NoSuchFieldError -> L50
        L73:
            f89431b[WireFormat.FieldType.f89530q.ordinal()] = 12;     // Catch: NoSuchFieldError -> L51
        L79:
            f89431b[WireFormat.FieldType.f89531r.ordinal()] = 13;     // Catch: NoSuchFieldError -> L52
        L95:
            f89431b[WireFormat.FieldType.f89532s.ordinal()] = 14;     // Catch: NoSuchFieldError -> L53
        L101:
            f89431b[WireFormat.FieldType.f89533t.ordinal()] = 15;     // Catch: NoSuchFieldError -> L54
        L119:
            f89431b[WireFormat.FieldType.f89525l.ordinal()] = 16;     // Catch: NoSuchFieldError -> L55
        L67:
            f89431b[WireFormat.FieldType.f89526m.ordinal()] = 17;     // Catch: NoSuchFieldError -> L56
        L83:
            f89431b[WireFormat.FieldType.f89529p.ordinal()] = 18;     // Catch: NoSuchFieldError -> L57
        L29:
            int[] r9 = new int[WireFormat.JavaType.values().length];
            f89430a = r9;
            r9[WireFormat.JavaType.f89537b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L58
        L103:
            f89430a[WireFormat.JavaType.f89538c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L59
        L107:
            f89430a[WireFormat.JavaType.f89539d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L60
        L117:
            f89430a[WireFormat.JavaType.f89540e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L61
        L75:
            f89430a[WireFormat.JavaType.f89541f.ordinal()] = 5;     // Catch: NoSuchFieldError -> L62
        L85:
            f89430a[WireFormat.JavaType.f89542g.ordinal()] = 6;     // Catch: NoSuchFieldError -> L63
        L87:
            f89430a[WireFormat.JavaType.f89543h.ordinal()] = 7;     // Catch: NoSuchFieldError -> L64
        L93:
            f89430a[WireFormat.JavaType.f89544i.ordinal()] = 8;     // Catch: NoSuchFieldError -> L65
        L113:
            f89430a[WireFormat.JavaType.f89545j.ordinal()] = 9;     // Catch: NoSuchFieldError -> L66
            return;
        }
    }

    public interface FieldDescriptorLite<T extends FieldDescriptorLite<T>> extends Comparable<T> {
        MessageLite.Builder D0(MessageLite.Builder r3, MessageLite r4);

        WireFormat.JavaType getLiteJavaType();

        WireFormat.FieldType getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    static {
        f89426d = new FieldSet(true);
    }

    private FieldSet() {
        this.f89429c = false;
        this.f89427a = SmallSortedMap.n(16);
    }

    private Object c(Object r4) {
        if ((r4 instanceof byte[]) == false) goto L6;
        byte[] r5 = (byte[]) r4;
        byte[] r3 = new byte[r5.length];
        System.arraycopy(r5, 0, r3, 0, r5.length);
        return r3;
    L6:
        return r4;
    }

    private static int d(WireFormat.FieldType r3, int r4, Object r5) {
        int r6 = CodedOutputStream.D(r4);
        if (r3 != WireFormat.FieldType.f89525l) goto L6;
        r6 = r6 * 2;
    L6:
        return r6 + e(r3, r5);
    }

    private static int e(WireFormat.FieldType r3, Object r4) {
        switch(AnonymousClass1.f89431b[r3.ordinal()]) {
            case 1: goto L53;
            case 2: goto L51;
            case 3: goto L49;
            case 4: goto L47;
            case 5: goto L45;
            case 6: goto L43;
            case 7: goto L41;
            case 8: goto L39;
            case 9: goto L37;
            case 10: goto L31;
            case 11: goto L29;
            case 12: goto L27;
            case 13: goto L25;
            case 14: goto L23;
            case 15: goto L21;
            case 16: goto L19;
            case 17: goto L13;
            case 18: goto L7;
            default: goto L5;
        };
    L5:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L7:
        if ((r4 instanceof Internal.EnumLite) == false) goto L11;
        return CodedOutputStream.i(((Internal.EnumLite) r4).getNumber());
    L11:
        return CodedOutputStream.i(((Integer) r4).intValue());
    L13:
        if ((r4 instanceof LazyField) == false) goto L17;
        return CodedOutputStream.r((LazyField) r4);
    L17:
        return CodedOutputStream.t((MessageLite) r4);
    L19:
        return CodedOutputStream.n((MessageLite) r4);
    L21:
        return CodedOutputStream.B(((Long) r4).longValue());
    L23:
        return CodedOutputStream.z(((Integer) r4).intValue());
    L25:
        return CodedOutputStream.y(((Long) r4).longValue());
    L27:
        return CodedOutputStream.x(((Integer) r4).intValue());
    L29:
        return CodedOutputStream.E(((Integer) r4).intValue());
    L31:
        if ((r4 instanceof ByteString) == false) goto L35;
        return CodedOutputStream.e((ByteString) r4);
    L35:
        return CodedOutputStream.c((byte[]) r4);
    L37:
        return CodedOutputStream.C((String) r4);
    L39:
        return CodedOutputStream.b(((Boolean) r4).booleanValue());
    L41:
        return CodedOutputStream.j(((Integer) r4).intValue());
    L43:
        return CodedOutputStream.k(((Long) r4).longValue());
    L45:
        return CodedOutputStream.p(((Integer) r4).intValue());
    L47:
        return CodedOutputStream.F(((Long) r4).longValue());
    L49:
        return CodedOutputStream.q(((Long) r4).longValue());
    L51:
        return CodedOutputStream.m(((Float) r4).floatValue());
    L53:
        return CodedOutputStream.g(((Double) r4).doubleValue());
    }

    public static int f(FieldDescriptorLite r3, Object r4) {
        WireFormat.FieldType r5 = r3.getLiteType();
        int r6 = r3.getNumber();
        if (r3.isRepeated() == false) goto L18;
        int r7 = 0;
        if (r3.isPacked() == false) goto L12;
        Iterator r8 = ((List) r4).iterator();
    L8:
        if (r8.hasNext() == false) goto L11;
        r7 = r7 + e(r5, r8.next());
        goto L8
    L11:
        return (CodedOutputStream.D(r6) + r7) + CodedOutputStream.v(r7);
    L12:
        Iterator r9 = ((List) r4).iterator();
    L14:
        if (r9.hasNext() == false) goto L16;
        r7 = r7 + d(r5, r6, r9.next());
        goto L14
    L16:
        return r7;
    L18:
        return d(r5, r6, r4);
    }

    public static FieldSet g() {
        return f89426d;
    }

    static int l(WireFormat.FieldType r3, boolean r4) {
        if (r4 == false) goto L6;
        return 2;
    L6:
        return r3.h();
    }

    private boolean o(Map.Entry r5) {
        FieldDescriptorLite r3 = (FieldDescriptorLite) r5.getKey();
        if (r3.getLiteJavaType() == WireFormat.JavaType.f89545j) goto L5;
    L22:
        return true;
    L5:
        if (r3.isRepeated() == false) goto L12;
        Iterator r6 = ((List) r5.getValue()).iterator();
    L8:
        if (r6.hasNext() == false) goto L22;
        if (((MessageLite) r6.next()).isInitialized() == true) goto L8;
        return false;
    L12:
        Object r7 = r5.getValue();
        if ((r7 instanceof MessageLite) == false) goto L18;
        if (((MessageLite) r7).isInitialized() == true) goto L22;
        return false;
    L18:
        if ((r7 instanceof LazyField) == false) goto L21;
        return true;
    L21:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private void s(Map.Entry r5) {
        FieldDescriptorLite r3 = (FieldDescriptorLite) r5.getKey();
        Object r6 = r5.getValue();
        if ((r6 instanceof LazyField) == false) goto L6;
        r6 = ((LazyField) r6).e();
    L6:
        if (r3.isRepeated() == false) goto L17;
        Object r4 = h(r3);
        if (r4 != null) goto L10;
        r4 = new ArrayList();
    L10:
        Iterator r7 = ((List) r6).iterator();
    L12:
        if (r7.hasNext() == false) goto L14;
        ((List) r4).add(c(r7.next()));
        goto L12
    L14:
        this.f89427a.o(r3, r4);
        return;
    L17:
        if (r3.getLiteJavaType() != WireFormat.JavaType.f89545j) goto L24;
        Object r8 = h(r3);
        if (r8 != null) goto L22;
        this.f89427a.o(r3, c(r6));
        return;
    L22:
        MessageLite r9 = r3.D0(((MessageLite) r8).toBuilder(), (MessageLite) r6).build();
        this.f89427a.o(r3, r9);
        return;
    L24:
        this.f89427a.o(r3, c(r6));
    }

    public static FieldSet t() {
        return new FieldSet();
    }

    public static Object u(CodedInputStream r3, WireFormat.FieldType r4, boolean r5) {
        switch(AnonymousClass1.f89431b[r4.ordinal()]) {
            case 1: goto L44;
            case 2: goto L42;
            case 3: goto L40;
            case 4: goto L38;
            case 5: goto L36;
            case 6: goto L34;
            case 7: goto L32;
            case 8: goto L30;
            case 9: goto L24;
            case 10: goto L23;
            case 11: goto L21;
            case 12: goto L19;
            case 13: goto L17;
            case 14: goto L15;
            case 15: goto L13;
            case 16: goto L11;
            case 17: goto L9;
            case 18: goto L7;
            default: goto L5;
        };
    L24:
        if (r5 == false) goto L28;
        return r3.J();
    L28:
        return r3.I();
    L5:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L7:
        throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
    L9:
        throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
    L11:
        throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
    L13:
        return Long.valueOf(r3.H());
    L15:
        return Integer.valueOf(r3.G());
    L17:
        return Long.valueOf(r3.F());
    L19:
        return Integer.valueOf(r3.E());
    L21:
        return Integer.valueOf(r3.L());
    L23:
        return r3.l();
    L30:
        return Boolean.valueOf(r3.k());
    L32:
        return Integer.valueOf(r3.o());
    L34:
        return Long.valueOf(r3.p());
    L36:
        return Integer.valueOf(r3.s());
    L38:
        return Long.valueOf(r3.M());
    L40:
        return Long.valueOf(r3.t());
    L42:
        return Float.valueOf(r3.q());
    L44:
        return Double.valueOf(r3.m());
    }

    private static void w(WireFormat.FieldType r3, Object r4) {
        r4.getClass();
        boolean r5 = true;
        boolean r6 = false;
        switch(AnonymousClass1.f89430a[r3.d().ordinal()]) {
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L25;
            case 4: goto L24;
            case 5: goto L23;
            case 6: goto L22;
            case 7: goto L18;
            case 8: goto L13;
            case 9: goto L6;
            default: goto L28;
        };
    L22:
        r6 = r4 instanceof String;
        goto L28
    L23:
        r6 = r4 instanceof Boolean;
        goto L28
    L24:
        r6 = r4 instanceof Double;
        goto L28
    L25:
        r6 = r4 instanceof Float;
        goto L28
    L26:
        r6 = r4 instanceof Long;
        goto L28
    L27:
        r6 = r4 instanceof Integer;
    L28:
        if (r6 == false) goto L31;
        return;
    L31:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    L6:
        if ((r4 instanceof MessageLite) == false) goto L8;
    L11:
        r6 = r5;
        goto L28
    L8:
        if ((r4 instanceof LazyField) == true) goto L11;
    L10:
        r5 = false;
        goto L11
    L13:
        if ((r4 instanceof Integer) == true) goto L11;
        if ((r4 instanceof Internal.EnumLite) == false) goto L10;
    L18:
        if ((r4 instanceof ByteString) == true) goto L11;
        if ((r4 instanceof byte[]) == false) goto L10;
        goto L10
    }

    private static void x(CodedOutputStream r3, WireFormat.FieldType r4, int r5, Object r6) {
        if (r4 != WireFormat.FieldType.f89525l) goto L6;
        r3.Y(r5, (MessageLite) r6);
        return;
    L6:
        r3.w0(r5, l(r4, false));
        y(r3, r4, r6);
    }

    private static void y(CodedOutputStream r3, WireFormat.FieldType r4, Object r5) {
        switch(AnonymousClass1.f89431b[r4.ordinal()]) {
            case 1: goto L47;
            case 2: goto L45;
            case 3: goto L43;
            case 4: goto L41;
            case 5: goto L39;
            case 6: goto L37;
            case 7: goto L35;
            case 8: goto L33;
            case 9: goto L31;
            case 10: goto L26;
            case 11: goto L23;
            case 12: goto L21;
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
        r3.e0((MessageLite) r5);
        return;
    L13:
        r3.Z((MessageLite) r5);
        return;
    L15:
        r3.u0(((Long) r5).longValue());
        return;
    L17:
        r3.s0(((Integer) r5).intValue());
        return;
    L19:
        r3.r0(((Long) r5).longValue());
        return;
    L21:
        r3.q0(((Integer) r5).intValue());
        return;
    L23:
        r3.y0(((Integer) r5).intValue());
        return;
    L31:
        r3.v0((String) r5);
        return;
    L33:
        r3.M(((Boolean) r5).booleanValue());
        return;
    L35:
        r3.U(((Integer) r5).intValue());
        return;
    L37:
        r3.V(((Long) r5).longValue());
        return;
    L39:
        r3.b0(((Integer) r5).intValue());
        return;
    L41:
        r3.z0(((Long) r5).longValue());
        return;
    L43:
        r3.c0(((Long) r5).longValue());
        return;
    L45:
        r3.X(((Float) r5).floatValue());
        return;
    L47:
        r3.R(((Double) r5).doubleValue());
        return;
    L6:
        if ((r5 instanceof Internal.EnumLite) == false) goto L9;
        r3.T(((Internal.EnumLite) r5).getNumber());
        return;
    L9:
        r3.T(((Integer) r5).intValue());
        return;
    L26:
        if ((r5 instanceof ByteString) == false) goto L29;
        r3.P((ByteString) r5);
        return;
    L29:
        r3.N((byte[]) r5);
    }

    public static void z(FieldDescriptorLite r3, Object r4, CodedOutputStream r5) {
        WireFormat.FieldType r6 = r3.getLiteType();
        int r7 = r3.getNumber();
        if (r3.isRepeated() == false) goto L20;
        List r8 = (List) r4;
        if (r3.isPacked() == false) goto L14;
        r5.w0(r7, 2);
        Iterator r9 = r8.iterator();
        int r10 = 0;
    L8:
        if (r9.hasNext() == false) goto L10;
        r10 = r10 + e(r6, r9.next());
        goto L8
    L10:
        r5.o0(r10);
        Iterator r11 = r8.iterator();
    L12:
        if (r11.hasNext() == false) goto L18;
        y(r5, r6, r11.next());
        goto L12
    L18:
        return;
    L14:
        Iterator r12 = r8.iterator();
    L16:
        if (r12.hasNext() == false) goto L28;
        x(r5, r6, r7, r12.next());
        goto L16
    L28:
        return;
    L20:
        if ((r4 instanceof LazyField) == false) goto L23;
        x(r5, r6, r7, ((LazyField) r4).e());
        return;
    L23:
        x(r5, r6, r7, r4);
    }

    public void a(FieldDescriptorLite r3, Object r4) {
        if (r3.isRepeated() == false) goto L11;
        w(r3.getLiteType(), r4);
        Object r5 = h(r3);
        if (r5 != null) goto L7;
        List r6 = new ArrayList();
        this.f89427a.o(r3, r6);
    L8:
        r6.add(r4);
        return;
    L7:
        r6 = (List) r5;
        goto L8
    L11:
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    public FieldSet b() {
        FieldSet r3 = t();
        int r4 = 0;
    L4:
        if (r4 >= this.f89427a.i()) goto L6;
        Map.Entry r5 = this.f89427a.h(r4);
        r3.v((FieldDescriptorLite) r5.getKey(), r5.getValue());
        r4 = r4 + 1;
        goto L4
    L6:
        Iterator r6 = this.f89427a.j().iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        Map.Entry r7 = (Map.Entry) r6.next();
        r3.v((FieldDescriptorLite) r7.getKey(), r7.getValue());
        goto L8
    L10:
        r3.f89429c = this.f89429c;
        return r3;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return b();
    }

    public Object h(FieldDescriptorLite r3) {
        Object r4 = this.f89427a.get(r3);
        if ((r4 instanceof LazyField) == true) goto L5;
        return r4;
    L5:
        return ((LazyField) r4).e();
    }

    public Object i(FieldDescriptorLite r3, int r4) {
        if (r3.isRepeated() == false) goto L11;
        Object r5 = h(r3);
        if (r5 == null) goto L9;
        return ((List) r5).get(r4);
    L9:
        throw new IndexOutOfBoundsException();
    L11:
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int j(FieldDescriptorLite r3) {
        if (r3.isRepeated() == false) goto L11;
        Object r4 = h(r3);
        if (r4 != null) goto L9;
        return 0;
    L9:
        return ((List) r4).size();
    L11:
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int k() {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= this.f89427a.i()) goto L6;
        Map.Entry r5 = this.f89427a.h(r3);
        r4 = r4 + f((FieldDescriptorLite) r5.getKey(), r5.getValue());
        r3 = r3 + 1;
        goto L4
    L6:
        Iterator r6 = this.f89427a.j().iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        Map.Entry r7 = (Map.Entry) r6.next();
        r4 = r4 + f((FieldDescriptorLite) r7.getKey(), r7.getValue());
        goto L8
    L10:
        return r4;
    }

    public boolean m(FieldDescriptorLite r3) {
        if (r3.isRepeated() == true) goto L11;
        if (this.f89427a.get(r3) == null) goto L8;
        return true;
    L8:
        return false;
    L11:
        throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
    }

    public boolean n() {
        int r3 = 0;
    L4:
        if (r3 >= this.f89427a.i()) goto L9;
        if (o(this.f89427a.h(r3)) == false) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return false;
    L9:
        Iterator r4 = this.f89427a.j().iterator();
    L11:
        if (r4.hasNext() == false) goto L15;
        if (o((Map.Entry) r4.next()) == true) goto L11;
        return false;
    L15:
        return true;
    }

    public Iterator p() {
        if (this.f89429c == false) goto L7;
        return new LazyField.LazyIterator(this.f89427a.entrySet().iterator());
    L7:
        return this.f89427a.entrySet().iterator();
    }

    public void q() {
        if (this.f89428b == false) goto L5;
        return;
    L5:
        this.f89427a.m();
        this.f89428b = true;
    }

    public void r(FieldSet r3) {
        int r4 = 0;
    L4:
        if (r4 >= r3.f89427a.i()) goto L6;
        s(r3.f89427a.h(r4));
        r4 = r4 + 1;
        goto L4
    L6:
        Iterator r5 = r3.f89427a.j().iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        s((Map.Entry) r5.next());
        goto L8
    }

    public void v(FieldDescriptorLite r4, Object r5) {
        if (r4.isRepeated() == true) goto L5;
        w(r4.getLiteType(), r5);
    L15:
        if ((r5 instanceof LazyField) == false) goto L17;
        this.f89429c = true;
    L17:
        this.f89427a.o(r4, r5);
        return;
    L5:
        if ((r5 instanceof List) == false) goto L12;
        ArrayList r3 = new ArrayList();
        r3.addAll((List) r5);
        Iterator r6 = r3.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        Object r7 = r6.next();
        w(r4.getLiteType(), r7);
        goto L8
    L10:
        r5 = r3;
        goto L15
    L12:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private FieldSet(boolean r3) {
        this.f89429c = false;
        this.f89427a = SmallSortedMap.n(0);
        q();
    }
}
