package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class FieldSet<T extends FieldDescriptorLite<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final FieldSet f40402d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SmallSortedMap f40403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f40404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f40405c;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.FieldSet$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f40406a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f40407b = null;

        static {
            int[] r3 = new int[WireFormat.FieldType.values().length];
            f40407b = r3;
            r3[WireFormat.FieldType.f40759c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L40
        L81:
            f40407b[WireFormat.FieldType.f40760d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L41
        L97:
            f40407b[WireFormat.FieldType.f40761e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L42
        L105:
            f40407b[WireFormat.FieldType.f40762f.ordinal()] = 4;     // Catch: NoSuchFieldError -> L43
        L109:
            f40407b[WireFormat.FieldType.f40763g.ordinal()] = 5;     // Catch: NoSuchFieldError -> L44
        L69:
            f40407b[WireFormat.FieldType.f40764h.ordinal()] = 6;     // Catch: NoSuchFieldError -> L45
        L71:
            f40407b[WireFormat.FieldType.f40765i.ordinal()] = 7;     // Catch: NoSuchFieldError -> L46
        L89:
            f40407b[WireFormat.FieldType.f40766j.ordinal()] = 8;     // Catch: NoSuchFieldError -> L47
        L91:
            f40407b[WireFormat.FieldType.f40768l.ordinal()] = 9;     // Catch: NoSuchFieldError -> L48
        L111:
            f40407b[WireFormat.FieldType.f40769m.ordinal()] = 10;     // Catch: NoSuchFieldError -> L49
        L115:
            f40407b[WireFormat.FieldType.f40767k.ordinal()] = 11;     // Catch: NoSuchFieldError -> L50
        L73:
            f40407b[WireFormat.FieldType.f40770n.ordinal()] = 12;     // Catch: NoSuchFieldError -> L51
        L79:
            f40407b[WireFormat.FieldType.f40771o.ordinal()] = 13;     // Catch: NoSuchFieldError -> L52
        L95:
            f40407b[WireFormat.FieldType.f40773q.ordinal()] = 14;     // Catch: NoSuchFieldError -> L53
        L101:
            f40407b[WireFormat.FieldType.f40774r.ordinal()] = 15;     // Catch: NoSuchFieldError -> L54
        L119:
            f40407b[WireFormat.FieldType.f40775s.ordinal()] = 16;     // Catch: NoSuchFieldError -> L55
        L67:
            f40407b[WireFormat.FieldType.f40776t.ordinal()] = 17;     // Catch: NoSuchFieldError -> L56
        L83:
            f40407b[WireFormat.FieldType.f40772p.ordinal()] = 18;     // Catch: NoSuchFieldError -> L57
        L29:
            int[] r9 = new int[WireFormat.JavaType.values().length];
            f40406a = r9;
            r9[WireFormat.JavaType.f40780b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L58
        L103:
            f40406a[WireFormat.JavaType.f40781c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L59
        L107:
            f40406a[WireFormat.JavaType.f40782d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L60
        L117:
            f40406a[WireFormat.JavaType.f40783e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L61
        L75:
            f40406a[WireFormat.JavaType.f40784f.ordinal()] = 5;     // Catch: NoSuchFieldError -> L62
        L85:
            f40406a[WireFormat.JavaType.f40785g.ordinal()] = 6;     // Catch: NoSuchFieldError -> L63
        L87:
            f40406a[WireFormat.JavaType.f40786h.ordinal()] = 7;     // Catch: NoSuchFieldError -> L64
        L93:
            f40406a[WireFormat.JavaType.f40787i.ordinal()] = 8;     // Catch: NoSuchFieldError -> L65
        L113:
            f40406a[WireFormat.JavaType.f40788j.ordinal()] = 9;     // Catch: NoSuchFieldError -> L66
            return;
        }
    }

    static final class Builder<T extends FieldDescriptorLite<T>> {
    }

    public interface FieldDescriptorLite<T extends FieldDescriptorLite<T>> extends Comparable<T> {
        boolean K0(Object r3);

        WireFormat.JavaType getLiteJavaType();

        WireFormat.FieldType getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();

        void y(Object r3, Object r4);
    }

    static {
        f40402d = new FieldSet(true);
    }

    private FieldSet() {
        this.f40403a = SmallSortedMap.r();
    }

    static void A(CodedOutputStream r3, WireFormat.FieldType r4, int r5, Object r6) {
        if (r4 != WireFormat.FieldType.f40768l) goto L6;
        r3.s0(r5, (MessageLite) r6);
        return;
    L6:
        r3.F0(r5, m(r4, false));
        B(r3, r4, r6);
    }

    static void B(CodedOutputStream r3, WireFormat.FieldType r4, Object r5) {
        switch(AnonymousClass1.f40407b[r4.ordinal()]) {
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
        r3.D0(((Long) r5).longValue());
        return;
    L13:
        r3.C0(((Integer) r5).intValue());
        return;
    L15:
        r3.B0(((Long) r5).longValue());
        return;
    L17:
        r3.A0(((Integer) r5).intValue());
        return;
    L19:
        r3.G0(((Integer) r5).intValue());
        return;
    L33:
        r3.x0((MessageLite) r5);
        return;
    L35:
        r3.t0((MessageLite) r5);
        return;
    L37:
        r3.j0(((Boolean) r5).booleanValue());
        return;
    L39:
        r3.p0(((Integer) r5).intValue());
        return;
    L41:
        r3.q0(((Long) r5).longValue());
        return;
    L43:
        r3.u0(((Integer) r5).intValue());
        return;
    L45:
        r3.H0(((Long) r5).longValue());
        return;
    L47:
        r3.v0(((Long) r5).longValue());
        return;
    L49:
        r3.r0(((Float) r5).floatValue());
        return;
    L51:
        r3.n0(((Double) r5).doubleValue());
        return;
    L6:
        if ((r5 instanceof Internal.EnumLite) == false) goto L9;
        r3.o0(((Internal.EnumLite) r5).getNumber());
        return;
    L9:
        r3.o0(((Integer) r5).intValue());
        return;
    L22:
        if ((r5 instanceof ByteString) == false) goto L25;
        r3.m0((ByteString) r5);
        return;
    L25:
        r3.k0((byte[]) r5);
        return;
    L28:
        if ((r5 instanceof ByteString) == false) goto L31;
        r3.m0((ByteString) r5);
        return;
    L31:
        r3.E0((String) r5);
    }

    private static Object c(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L6;
        byte[] r4 = (byte[]) r3;
        byte[] r5 = new byte[r4.length];
        System.arraycopy(r4, 0, r5, 0, r4.length);
        return r5;
    L6:
        return r3;
    }

    static int d(WireFormat.FieldType r3, int r4, Object r5) {
        int r6 = CodedOutputStream.U(r4);
        if (r3 != WireFormat.FieldType.f40768l) goto L6;
        r6 = r6 * 2;
    L6:
        return r6 + e(r3, r5);
    }

    static int e(WireFormat.FieldType r3, Object r4) {
        switch(AnonymousClass1.f40407b[r3.ordinal()]) {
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
        if ((r4 instanceof Internal.EnumLite) == false) goto L11;
        return CodedOutputStream.t(((Internal.EnumLite) r4).getNumber());
    L11:
        return CodedOutputStream.t(((Integer) r4).intValue());
    L13:
        return CodedOutputStream.R(((Long) r4).longValue());
    L15:
        return CodedOutputStream.P(((Integer) r4).intValue());
    L17:
        return CodedOutputStream.N(((Long) r4).longValue());
    L19:
        return CodedOutputStream.L(((Integer) r4).intValue());
    L21:
        return CodedOutputStream.W(((Integer) r4).intValue());
    L23:
        if ((r4 instanceof ByteString) == false) goto L27;
        return CodedOutputStream.p((ByteString) r4);
    L27:
        return CodedOutputStream.n((byte[]) r4);
    L29:
        if ((r4 instanceof ByteString) == false) goto L33;
        return CodedOutputStream.p((ByteString) r4);
    L33:
        return CodedOutputStream.T((String) r4);
    L35:
        if ((r4 instanceof LazyField) == false) goto L39;
        return ((LazyField) r4).c();
    L39:
        return CodedOutputStream.H((MessageLite) r4);
    L41:
        return ((MessageLite) r4).getSerializedSize();
    L43:
        return CodedOutputStream.m(((Boolean) r4).booleanValue());
    L45:
        return CodedOutputStream.v(((Integer) r4).intValue());
    L47:
        return CodedOutputStream.x(((Long) r4).longValue());
    L49:
        return CodedOutputStream.B(((Integer) r4).intValue());
    L51:
        return CodedOutputStream.Y(((Long) r4).longValue());
    L53:
        return CodedOutputStream.D(((Long) r4).longValue());
    L55:
        return CodedOutputStream.z(((Float) r4).floatValue());
    L57:
        return CodedOutputStream.r(((Double) r4).doubleValue());
    }

    public static int f(FieldDescriptorLite r5, Object r6) {
        WireFormat.FieldType r3 = r5.getLiteType();
        int r4 = r5.getNumber();
        if (r5.isRepeated() == false) goto L19;
        List r7 = (List) r6;
        int r8 = r7.size();
        int r9 = 0;
        if (r5.isPacked() == true) goto L7;
        int r10 = 0;
    L15:
        if (r9 >= r8) goto L17;
        r10 = r10 + d(r3, r4, r7.get(r9));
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
        r11 = r11 + e(r3, r7.get(r9));
        r9 = r9 + 1;
        goto L10
    L13:
        return (CodedOutputStream.U(r4) + r11) + CodedOutputStream.W(r11);
    L19:
        return d(r3, r4, r6);
    }

    public static FieldSet h() {
        return f40402d;
    }

    private int k(Map.Entry r5) {
        FieldDescriptorLite r3 = (FieldDescriptorLite) r5.getKey();
        Object r4 = r5.getValue();
        if (r3.getLiteJavaType() != WireFormat.JavaType.f40788j) goto L15;
        if (r3.isRepeated() == true) goto L15;
        if (r3.isPacked() == true) goto L15;
        if ((r4 instanceof LazyField) == false) goto L13;
        return ((LazyField) r4).a(((FieldDescriptorLite) r5.getKey()).getNumber());
    L13:
        return CodedOutputStream.F(((FieldDescriptorLite) r5.getKey()).getNumber(), (MessageLite) r4);
    L15:
        return f(r3, r4);
    }

    static int m(WireFormat.FieldType r3, boolean r4) {
        if (r4 == false) goto L6;
        return 2;
    L6:
        return r3.i();
    }

    private static boolean q(Map.Entry r4) {
        FieldDescriptorLite r3 = (FieldDescriptorLite) r4.getKey();
        if (r3.getLiteJavaType() == WireFormat.JavaType.f40788j) goto L5;
        return true;
    L5:
        if (r3.isRepeated() == false) goto L13;
        List r5 = (List) r4.getValue();
        int r6 = r5.size();
        int r7 = 0;
    L7:
        if (r7 >= r6) goto L18;
        if (r(r5.get(r7)) == false) goto L10;
        r7 = r7 + 1;
        goto L7
    L10:
        return false;
    L18:
        return true;
    L13:
        return r(r4.getValue());
    }

    private static boolean r(Object r3) {
        if ((r3 instanceof MessageLiteOrBuilder) == false) goto L7;
        return ((MessageLiteOrBuilder) r3).isInitialized();
    L7:
        if ((r3 instanceof LazyField) == false) goto L11;
        return true;
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static boolean s(WireFormat.FieldType r3, Object r4) {
        Internal.a(r4);
        switch(AnonymousClass1.f40406a[r3.h().ordinal()]) {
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
        if ((r4 instanceof MessageLite) == false) goto L8;
    L11:
        return true;
    L8:
        if ((r4 instanceof LazyField) == true) goto L11;
        return false;
    L13:
        if ((r4 instanceof Integer) == false) goto L15;
    L18:
        return true;
    L15:
        if ((r4 instanceof Internal.EnumLite) == true) goto L18;
        return false;
    L20:
        if ((r4 instanceof ByteString) == false) goto L22;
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

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void w(Map.Entry r7) {
        FieldDescriptorLite r3 = (FieldDescriptorLite) r7.getKey();
        Object r8 = r7.getValue();
        boolean r4 = r8 instanceof LazyField;
        if (r3.isRepeated() == false) goto L16;
        if (r4 == true) goto L14;
        Object r5 = i(r3);
        List r9 = (List) r8;
        int r6 = r9.size();
        if (r5 != null) goto L8;
        r5 = new ArrayList(r6);
    L8:
        List r10 = (List) r5;
        int r11 = 0;
    L9:
        if (r11 >= r6) goto L11;
        r10.add(c(r9.get(r11)));
        r11 = r11 + 1;
        goto L9
    L11:
        this.f40403a.s(r3, r5);
        return;
    L14:
        throw new IllegalStateException("Lazy fields can not be repeated");
    L16:
        if (r3.getLiteJavaType() != WireFormat.JavaType.f40788j) goto L31;
        Object r12 = i(r3);
        if (r12 != null) goto L23;
        this.f40403a.s(r3, c(r8));
        if (r4 == false) goto L37;
        this.f40405c = true;
        return;
    L37:
        return;
    L23:
        if (r4 == false) goto L26;
        r8 = ((LazyField) r8).i();
    L26:
        if (r3.K0(r12) == false) goto L29;
        MessageLite.Builder r13 = ((MessageLite) r12).toBuilder();
        r3.y(r13, r8);
        this.f40403a.s(r3, r13.build());
        return;
    L29:
        r3.y(r12, r8);
        return;
    L31:
        if (r4 == true) goto L35;
        this.f40403a.s(r3, c(r8));
        return;
    L35:
        throw new IllegalStateException("Lazy fields must be message-valued");
    }

    public static FieldSet x() {
        return new FieldSet();
    }

    private void z(FieldDescriptorLite r3, Object r4) {
        if (s(r3.getLiteType(), r4) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r3.getNumber()), r3.getLiteType().h(), r4.getClass().getName()}));
    }

    public void a(FieldDescriptorLite r3, Object r4) {
        if (r3.isRepeated() == false) goto L11;
        z(r3, r4);
        Object r5 = i(r3);
        if (r5 != null) goto L7;
        List r6 = new ArrayList();
        this.f40403a.s(r3, r6);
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
        FieldSet r3 = x();
        int r4 = this.f40403a.l();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        Map.Entry r6 = this.f40403a.k(r5);
        r3.y((FieldDescriptorLite) r6.getKey(), r6.getValue());
        r5 = r5 + 1;
        goto L3
    L5:
        Iterator r7 = this.f40403a.n().iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        Map.Entry r8 = (Map.Entry) r7.next();
        r3.y((FieldDescriptorLite) r8.getKey(), r8.getValue());
        goto L7
    L9:
        r3.f40405c = this.f40405c;
        return r3;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return b();
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof FieldSet) == true) goto L10;
        return false;
    L10:
        return this.f40403a.equals(((FieldSet) r3).f40403a);
    }

    Iterator g() {
        if (n() == false) goto L7;
        return Collections.emptyIterator();
    L7:
        if (this.f40405c == false) goto L11;
        return new LazyField.LazyIterator(this.f40403a.i().iterator());
    L11:
        return this.f40403a.i().iterator();
    }

    public int hashCode() {
        return this.f40403a.hashCode();
    }

    public Object i(FieldDescriptorLite r3) {
        Object r4 = this.f40403a.get(r3);
        if ((r4 instanceof LazyField) == true) goto L5;
        return r4;
    L5:
        return ((LazyField) r4).i();
    }

    public int j() {
        int r3 = this.f40403a.l();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r5 = r5 + k(this.f40403a.k(r4));
        r4 = r4 + 1;
        goto L3
    L5:
        Iterator r6 = this.f40403a.n().iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        r5 = r5 + k((Map.Entry) r6.next());
        goto L7
    L9:
        return r5;
    }

    public int l() {
        int r3 = this.f40403a.l();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L5;
        Map.Entry r6 = this.f40403a.k(r4);
        r5 = r5 + f((FieldDescriptorLite) r6.getKey(), r6.getValue());
        r4 = r4 + 1;
        goto L3
    L5:
        Iterator r7 = this.f40403a.n().iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        Map.Entry r8 = (Map.Entry) r7.next();
        r5 = r5 + f((FieldDescriptorLite) r8.getKey(), r8.getValue());
        goto L7
    L9:
        return r5;
    }

    boolean n() {
        return this.f40403a.isEmpty();
    }

    public boolean o() {
        return this.f40404b;
    }

    public boolean p() {
        int r3 = this.f40403a.l();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        if (q(this.f40403a.k(r4)) == false) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return false;
    L8:
        Iterator r5 = this.f40403a.n().iterator();
    L10:
        if (r5.hasNext() == false) goto L14;
        if (q((Map.Entry) r5.next()) == true) goto L10;
        return false;
    L14:
        return true;
    }

    public Iterator t() {
        if (n() == false) goto L7;
        return Collections.emptyIterator();
    L7:
        if (this.f40405c == false) goto L11;
        return new LazyField.LazyIterator(this.f40403a.entrySet().iterator());
    L11:
        return this.f40403a.entrySet().iterator();
    }

    public void u() {
        if (this.f40404b == false) goto L5;
        return;
    L5:
        int r3 = this.f40403a.l();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        Object r5 = this.f40403a.k(r4).getValue();
        if ((r5 instanceof GeneratedMessageLite) == false) goto L10;
        ((GeneratedMessageLite) r5).D();
    L10:
        r4 = r4 + 1;
        goto L6
    L11:
        Iterator r6 = this.f40403a.n().iterator();
    L13:
        if (r6.hasNext() == false) goto L17;
        Object r7 = ((Map.Entry) r6.next()).getValue();
        if ((r7 instanceof GeneratedMessageLite) == false) goto L13;
        ((GeneratedMessageLite) r7).D();
        goto L13
    L17:
        this.f40403a.q();
        this.f40404b = true;
    }

    public void v(FieldSet r4) {
        int r3 = r4.f40403a.l();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        w(r4.f40403a.k(r5));
        r5 = r5 + 1;
        goto L3
    L5:
        Iterator r6 = r4.f40403a.n().iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        w((Map.Entry) r6.next());
        goto L7
    }

    public void y(FieldDescriptorLite r5, Object r6) {
        if (r5.isRepeated() == true) goto L5;
        z(r5, r6);
    L14:
        if ((r6 instanceof LazyField) == false) goto L16;
        this.f40405c = true;
    L16:
        this.f40403a.s(r5, r6);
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
        z(r5, r9);
        r4.add(r9);
        r8 = r8 + 1;
        goto L7
    L9:
        r6 = r4;
        goto L14
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private FieldSet(boolean r3) {
        this(SmallSortedMap.r());
        u();
    }

    private FieldSet(SmallSortedMap r3) {
        this.f40403a = r3;
        u();
    }
}
