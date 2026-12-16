package com.google.protobuf;

import com.google.protobuf.FieldSet.FieldDescriptorLite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class FieldSet<T extends FieldDescriptorLite<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final FieldSet f45252d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SmallSortedMap f45253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f45254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f45255c;

    /* JADX INFO: renamed from: com.google.protobuf.FieldSet$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45256a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f45257b = null;

        static {
            int[] r3 = new int[WireFormat.FieldType.values().length];
            f45257b = r3;
            r3[WireFormat.FieldType.DOUBLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L40
        L81:
            f45257b[WireFormat.FieldType.FLOAT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L41
        L97:
            f45257b[WireFormat.FieldType.INT64.ordinal()] = 3;     // Catch: NoSuchFieldError -> L42
        L105:
            f45257b[WireFormat.FieldType.UINT64.ordinal()] = 4;     // Catch: NoSuchFieldError -> L43
        L109:
            f45257b[WireFormat.FieldType.INT32.ordinal()] = 5;     // Catch: NoSuchFieldError -> L44
        L69:
            f45257b[WireFormat.FieldType.FIXED64.ordinal()] = 6;     // Catch: NoSuchFieldError -> L45
        L71:
            f45257b[WireFormat.FieldType.FIXED32.ordinal()] = 7;     // Catch: NoSuchFieldError -> L46
        L89:
            f45257b[WireFormat.FieldType.BOOL.ordinal()] = 8;     // Catch: NoSuchFieldError -> L47
        L91:
            f45257b[WireFormat.FieldType.GROUP.ordinal()] = 9;     // Catch: NoSuchFieldError -> L48
        L111:
            f45257b[WireFormat.FieldType.MESSAGE.ordinal()] = 10;     // Catch: NoSuchFieldError -> L49
        L115:
            f45257b[WireFormat.FieldType.STRING.ordinal()] = 11;     // Catch: NoSuchFieldError -> L50
        L73:
            f45257b[WireFormat.FieldType.BYTES.ordinal()] = 12;     // Catch: NoSuchFieldError -> L51
        L79:
            f45257b[WireFormat.FieldType.UINT32.ordinal()] = 13;     // Catch: NoSuchFieldError -> L52
        L95:
            f45257b[WireFormat.FieldType.SFIXED32.ordinal()] = 14;     // Catch: NoSuchFieldError -> L53
        L101:
            f45257b[WireFormat.FieldType.SFIXED64.ordinal()] = 15;     // Catch: NoSuchFieldError -> L54
        L119:
            f45257b[WireFormat.FieldType.SINT32.ordinal()] = 16;     // Catch: NoSuchFieldError -> L55
        L67:
            f45257b[WireFormat.FieldType.SINT64.ordinal()] = 17;     // Catch: NoSuchFieldError -> L56
        L83:
            f45257b[WireFormat.FieldType.ENUM.ordinal()] = 18;     // Catch: NoSuchFieldError -> L57
        L29:
            int[] r9 = new int[WireFormat.JavaType.values().length];
            f45256a = r9;
            r9[WireFormat.JavaType.INT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L58
        L103:
            f45256a[WireFormat.JavaType.LONG.ordinal()] = 2;     // Catch: NoSuchFieldError -> L59
        L107:
            f45256a[WireFormat.JavaType.FLOAT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L60
        L117:
            f45256a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L61
        L75:
            f45256a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;     // Catch: NoSuchFieldError -> L62
        L85:
            f45256a[WireFormat.JavaType.STRING.ordinal()] = 6;     // Catch: NoSuchFieldError -> L63
        L87:
            f45256a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;     // Catch: NoSuchFieldError -> L64
        L93:
            f45256a[WireFormat.JavaType.ENUM.ordinal()] = 8;     // Catch: NoSuchFieldError -> L65
        L113:
            f45256a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;     // Catch: NoSuchFieldError -> L66
            return;
        }
    }

    static final class Builder<T extends FieldDescriptorLite<T>> {
    }

    public interface FieldDescriptorLite<T extends FieldDescriptorLite<T>> extends Comparable<T> {
        Internal.EnumLiteMap<?> getEnumType();

        WireFormat.JavaType getLiteJavaType();

        WireFormat.FieldType getLiteType();

        int getNumber();

        MessageLite.Builder internalMergeFrom(MessageLite.Builder r3, MessageLite r4);

        boolean isPacked();

        boolean isRepeated();
    }

    static {
        f45252d = new FieldSet(true);
    }

    private FieldSet() {
        this.f45253a = SmallSortedMap.q(16);
    }

    private void A(Map.Entry r5) {
        FieldDescriptorLite r3 = (FieldDescriptorLite) r5.getKey();
        Object r6 = r5.getValue();
        if ((r6 instanceof LazyField) == false) goto L6;
        r6 = ((LazyField) r6).getValue();
    L6:
        if (r3.isRepeated() == false) goto L17;
        Object r4 = j(r3);
        if (r4 != null) goto L10;
        r4 = new ArrayList();
    L10:
        Iterator r7 = ((List) r6).iterator();
    L12:
        if (r7.hasNext() == false) goto L14;
        ((List) r4).add(d(r7.next()));
        goto L12
    L14:
        this.f45253a.r(r3, r4);
        return;
    L17:
        if (r3.getLiteJavaType() != WireFormat.JavaType.MESSAGE) goto L24;
        Object r8 = j(r3);
        if (r8 != null) goto L22;
        this.f45253a.r(r3, d(r6));
        return;
    L22:
        MessageLite r9 = r3.internalMergeFrom(((MessageLite) r8).toBuilder(), (MessageLite) r6).build();
        this.f45253a.r(r3, r9);
        return;
    L24:
        this.f45253a.r(r3, d(r6));
    }

    public static FieldSet B() {
        return new FieldSet();
    }

    public static Object C(CodedInputStream r3, WireFormat.FieldType r4, boolean r5) {
        if (r5 == false) goto L6;
        return WireFormat.readPrimitiveField(r3, r4, WireFormat.Utf8Validation.f45460b);
    L6:
        return WireFormat.readPrimitiveField(r3, r4, WireFormat.Utf8Validation.f45459a);
    }

    private void F(FieldDescriptorLite r3, Object r4) {
        if (w(r3.getLiteType(), r4) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r3.getNumber()), r3.getLiteType().getJavaType(), r4.getClass().getName()}));
    }

    static void G(CodedOutputStream r3, WireFormat.FieldType r4, int r5, Object r6) {
        if (r4 != WireFormat.FieldType.GROUP) goto L6;
        r3.writeGroup(r5, (MessageLite) r6);
        return;
    L6:
        r3.writeTag(r5, p(r4, false));
        H(r3, r4, r6);
    }

    static void H(CodedOutputStream r3, WireFormat.FieldType r4, Object r5) {
        switch(AnonymousClass1.f45257b[r4.ordinal()]) {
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
        r3.writeSInt64NoTag(((Long) r5).longValue());
        return;
    L13:
        r3.writeSInt32NoTag(((Integer) r5).intValue());
        return;
    L15:
        r3.writeSFixed64NoTag(((Long) r5).longValue());
        return;
    L17:
        r3.writeSFixed32NoTag(((Integer) r5).intValue());
        return;
    L19:
        r3.writeUInt32NoTag(((Integer) r5).intValue());
        return;
    L33:
        r3.writeMessageNoTag((MessageLite) r5);
        return;
    L35:
        r3.writeGroupNoTag((MessageLite) r5);
        return;
    L37:
        r3.writeBoolNoTag(((Boolean) r5).booleanValue());
        return;
    L39:
        r3.writeFixed32NoTag(((Integer) r5).intValue());
        return;
    L41:
        r3.writeFixed64NoTag(((Long) r5).longValue());
        return;
    L43:
        r3.writeInt32NoTag(((Integer) r5).intValue());
        return;
    L45:
        r3.writeUInt64NoTag(((Long) r5).longValue());
        return;
    L47:
        r3.writeInt64NoTag(((Long) r5).longValue());
        return;
    L49:
        r3.writeFloatNoTag(((Float) r5).floatValue());
        return;
    L51:
        r3.writeDoubleNoTag(((Double) r5).doubleValue());
        return;
    L6:
        if ((r5 instanceof Internal.EnumLite) == false) goto L9;
        r3.writeEnumNoTag(((Internal.EnumLite) r5).getNumber());
        return;
    L9:
        r3.writeEnumNoTag(((Integer) r5).intValue());
        return;
    L22:
        if ((r5 instanceof ByteString) == false) goto L25;
        r3.writeBytesNoTag((ByteString) r5);
        return;
    L25:
        r3.writeByteArrayNoTag((byte[]) r5);
        return;
    L28:
        if ((r5 instanceof ByteString) == false) goto L31;
        r3.writeBytesNoTag((ByteString) r5);
        return;
    L31:
        r3.writeStringNoTag((String) r5);
    }

    public static void I(FieldDescriptorLite r3, Object r4, CodedOutputStream r5) {
        WireFormat.FieldType r6 = r3.getLiteType();
        int r7 = r3.getNumber();
        if (r3.isRepeated() == false) goto L23;
        List r8 = (List) r4;
        if (r3.isPacked() == true) goto L7;
        Iterator r9 = r8.iterator();
    L19:
        if (r9.hasNext() == false) goto L32;
        G(r5, r6, r7, r9.next());
        goto L19
    L32:
        return;
    L7:
        if (r8.isEmpty() == true) goto L21;
        r5.writeTag(r7, 2);
        Iterator r10 = r8.iterator();
        int r11 = 0;
    L11:
        if (r10.hasNext() == false) goto L13;
        r11 = r11 + f(r6, r10.next());
        goto L11
    L13:
        r5.writeUInt32NoTag(r11);
        Iterator r12 = r8.iterator();
    L15:
        if (r12.hasNext() == false) goto L31;
        H(r5, r6, r12.next());
        goto L15
    L31:
        return;
    L21:
        return;
    L23:
        if ((r4 instanceof LazyField) == false) goto L26;
        G(r5, r6, r7, ((LazyField) r4).getValue());
        return;
    L26:
        G(r5, r6, r7, r4);
    }

    private static Object d(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L6;
        byte[] r4 = (byte[]) r3;
        byte[] r5 = new byte[r4.length];
        System.arraycopy(r4, 0, r5, 0, r4.length);
        return r5;
    L6:
        return r3;
    }

    static int e(WireFormat.FieldType r3, int r4, Object r5) {
        int r6 = CodedOutputStream.computeTagSize(r4);
        if (r3 != WireFormat.FieldType.GROUP) goto L6;
        r6 = r6 * 2;
    L6:
        return r6 + f(r3, r5);
    }

    static int f(WireFormat.FieldType r3, Object r4) {
        switch(AnonymousClass1.f45257b[r3.ordinal()]) {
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
        return CodedOutputStream.computeEnumSizeNoTag(((Internal.EnumLite) r4).getNumber());
    L11:
        return CodedOutputStream.computeEnumSizeNoTag(((Integer) r4).intValue());
    L13:
        return CodedOutputStream.computeSInt64SizeNoTag(((Long) r4).longValue());
    L15:
        return CodedOutputStream.computeSInt32SizeNoTag(((Integer) r4).intValue());
    L17:
        return CodedOutputStream.computeSFixed64SizeNoTag(((Long) r4).longValue());
    L19:
        return CodedOutputStream.computeSFixed32SizeNoTag(((Integer) r4).intValue());
    L21:
        return CodedOutputStream.computeUInt32SizeNoTag(((Integer) r4).intValue());
    L23:
        if ((r4 instanceof ByteString) == false) goto L27;
        return CodedOutputStream.computeBytesSizeNoTag((ByteString) r4);
    L27:
        return CodedOutputStream.computeByteArraySizeNoTag((byte[]) r4);
    L29:
        if ((r4 instanceof ByteString) == false) goto L33;
        return CodedOutputStream.computeBytesSizeNoTag((ByteString) r4);
    L33:
        return CodedOutputStream.computeStringSizeNoTag((String) r4);
    L35:
        if ((r4 instanceof LazyField) == false) goto L39;
        return CodedOutputStream.computeLazyFieldSizeNoTag((LazyField) r4);
    L39:
        return CodedOutputStream.computeMessageSizeNoTag((MessageLite) r4);
    L41:
        return CodedOutputStream.computeGroupSizeNoTag((MessageLite) r4);
    L43:
        return CodedOutputStream.computeBoolSizeNoTag(((Boolean) r4).booleanValue());
    L45:
        return CodedOutputStream.computeFixed32SizeNoTag(((Integer) r4).intValue());
    L47:
        return CodedOutputStream.computeFixed64SizeNoTag(((Long) r4).longValue());
    L49:
        return CodedOutputStream.computeInt32SizeNoTag(((Integer) r4).intValue());
    L51:
        return CodedOutputStream.computeUInt64SizeNoTag(((Long) r4).longValue());
    L53:
        return CodedOutputStream.computeInt64SizeNoTag(((Long) r4).longValue());
    L55:
        return CodedOutputStream.computeFloatSizeNoTag(((Float) r4).floatValue());
    L57:
        return CodedOutputStream.computeDoubleSizeNoTag(((Double) r4).doubleValue());
    }

    public static int g(FieldDescriptorLite r3, Object r4) {
        WireFormat.FieldType r5 = r3.getLiteType();
        int r6 = r3.getNumber();
        if (r3.isRepeated() == false) goto L21;
        List r7 = (List) r4;
        int r8 = 0;
        if (r3.isPacked() == true) goto L7;
        Iterator r9 = r7.iterator();
    L17:
        if (r9.hasNext() == false) goto L19;
        r8 = r8 + e(r5, r6, r9.next());
        goto L17
    L19:
        return r8;
    L7:
        if (r7.isEmpty() == false) goto L9;
        return 0;
    L9:
        Iterator r10 = r7.iterator();
    L11:
        if (r10.hasNext() == false) goto L14;
        r8 = r8 + f(r5, r10.next());
        goto L11
    L14:
        return (CodedOutputStream.computeTagSize(r6) + r8) + CodedOutputStream.computeUInt32SizeNoTag(r8);
    L21:
        return e(r5, r6, r4);
    }

    public static FieldSet i() {
        return f45252d;
    }

    private int l(Map.Entry r5) {
        FieldDescriptorLite r3 = (FieldDescriptorLite) r5.getKey();
        Object r4 = r5.getValue();
        if (r3.getLiteJavaType() != WireFormat.JavaType.MESSAGE) goto L15;
        if (r3.isRepeated() == true) goto L15;
        if (r3.isPacked() == true) goto L15;
        if ((r4 instanceof LazyField) == false) goto L13;
        return CodedOutputStream.computeLazyFieldMessageSetExtensionSize(((FieldDescriptorLite) r5.getKey()).getNumber(), (LazyField) r4);
    L13:
        return CodedOutputStream.computeMessageSetExtensionSize(((FieldDescriptorLite) r5.getKey()).getNumber(), (MessageLite) r4);
    L15:
        return g(r3, r4);
    }

    static int p(WireFormat.FieldType r3, boolean r4) {
        if (r4 == false) goto L6;
        return 2;
    L6:
        return r3.getWireType();
    }

    private static boolean u(Map.Entry r3) {
        FieldDescriptorLite r4 = (FieldDescriptorLite) r3.getKey();
        if (r4.getLiteJavaType() == WireFormat.JavaType.MESSAGE) goto L5;
        return true;
    L5:
        if (r4.isRepeated() == false) goto L14;
        Iterator r5 = ((List) r3.getValue()).iterator();
    L8:
        if (r5.hasNext() == false) goto L20;
        if (v(r5.next()) == true) goto L8;
        return false;
    L20:
        return true;
    L14:
        return v(r3.getValue());
    }

    private static boolean v(Object r3) {
        if ((r3 instanceof MessageLiteOrBuilder) == false) goto L7;
        return ((MessageLiteOrBuilder) r3).isInitialized();
    L7:
        if ((r3 instanceof LazyField) == false) goto L11;
        return true;
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static boolean w(WireFormat.FieldType r3, Object r4) {
        Internal.checkNotNull(r4);
        switch(AnonymousClass1.f45256a[r3.getJavaType().ordinal()]) {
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

    public void D(FieldDescriptorLite r3, Object r4) {
        if (r3.isRepeated() == true) goto L5;
        F(r3, r4);
    L15:
        if ((r4 instanceof LazyField) == false) goto L17;
        this.f45255c = true;
    L17:
        this.f45253a.r(r3, r4);
        return;
    L5:
        if ((r4 instanceof List) == false) goto L12;
        ArrayList r5 = new ArrayList();
        r5.addAll((List) r4);
        Iterator r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        F(r3, r6.next());
        goto L8
    L10:
        r4 = r5;
        goto L15
    L12:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public void E(FieldDescriptorLite r3, int r4, Object r5) {
        if (r3.isRepeated() == false) goto L11;
        Object r6 = j(r3);
        if (r6 == null) goto L9;
        F(r3, r5);
        ((List) r6).set(r4, r5);
        return;
    L9:
        throw new IndexOutOfBoundsException();
    L11:
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public void a(FieldDescriptorLite r3, Object r4) {
        if (r3.isRepeated() == false) goto L11;
        F(r3, r4);
        Object r5 = j(r3);
        if (r5 != null) goto L7;
        List r6 = new ArrayList();
        this.f45253a.r(r3, r6);
    L8:
        r6.add(r4);
        return;
    L7:
        r6 = (List) r5;
        goto L8
    L11:
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    public void b(FieldDescriptorLite r3) {
        this.f45253a.remove(r3);
        if (this.f45253a.isEmpty() == false) goto L6;
        this.f45255c = false;
        return;
    }

    public FieldSet c() {
        FieldSet r3 = B();
        int r4 = 0;
    L4:
        if (r4 >= this.f45253a.k()) goto L6;
        Map.Entry r5 = this.f45253a.j(r4);
        r3.D((FieldDescriptorLite) r5.getKey(), r5.getValue());
        r4 = r4 + 1;
        goto L4
    L6:
        Iterator r6 = this.f45253a.m().iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        Map.Entry r7 = (Map.Entry) r6.next();
        r3.D((FieldDescriptorLite) r7.getKey(), r7.getValue());
        goto L8
    L10:
        r3.f45255c = this.f45255c;
        return r3;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return c();
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof FieldSet) == true) goto L10;
        return false;
    L10:
        return this.f45253a.equals(((FieldSet) r3).f45253a);
    }

    Iterator h() {
        if (this.f45255c == false) goto L7;
        return new LazyField.LazyIterator(this.f45253a.h().iterator());
    L7:
        return this.f45253a.h().iterator();
    }

    public int hashCode() {
        return this.f45253a.hashCode();
    }

    public Object j(FieldDescriptorLite r3) {
        Object r4 = this.f45253a.get(r3);
        if ((r4 instanceof LazyField) == true) goto L5;
        return r4;
    L5:
        return ((LazyField) r4).getValue();
    }

    public int k() {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= this.f45253a.k()) goto L6;
        r4 = r4 + l(this.f45253a.j(r3));
        r3 = r3 + 1;
        goto L4
    L6:
        Iterator r5 = this.f45253a.m().iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        r4 = r4 + l((Map.Entry) r5.next());
        goto L8
    L10:
        return r4;
    }

    public Object m(FieldDescriptorLite r3, int r4) {
        if (r3.isRepeated() == false) goto L11;
        Object r5 = j(r3);
        if (r5 == null) goto L9;
        return ((List) r5).get(r4);
    L9:
        throw new IndexOutOfBoundsException();
    L11:
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int n(FieldDescriptorLite r3) {
        if (r3.isRepeated() == false) goto L11;
        Object r4 = j(r3);
        if (r4 != null) goto L9;
        return 0;
    L9:
        return ((List) r4).size();
    L11:
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int o() {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= this.f45253a.k()) goto L6;
        Map.Entry r5 = this.f45253a.j(r3);
        r4 = r4 + g((FieldDescriptorLite) r5.getKey(), r5.getValue());
        r3 = r3 + 1;
        goto L4
    L6:
        Iterator r6 = this.f45253a.m().iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        Map.Entry r7 = (Map.Entry) r6.next();
        r4 = r4 + g((FieldDescriptorLite) r7.getKey(), r7.getValue());
        goto L8
    L10:
        return r4;
    }

    public boolean q(FieldDescriptorLite r3) {
        if (r3.isRepeated() == true) goto L11;
        if (this.f45253a.get(r3) == null) goto L8;
        return true;
    L8:
        return false;
    L11:
        throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
    }

    boolean r() {
        return this.f45253a.isEmpty();
    }

    public boolean s() {
        return this.f45254b;
    }

    public boolean t() {
        int r3 = 0;
    L4:
        if (r3 >= this.f45253a.k()) goto L9;
        if (u(this.f45253a.j(r3)) == false) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return false;
    L9:
        Iterator r4 = this.f45253a.m().iterator();
    L11:
        if (r4.hasNext() == false) goto L15;
        if (u((Map.Entry) r4.next()) == true) goto L11;
        return false;
    L15:
        return true;
    }

    public Iterator x() {
        if (this.f45255c == false) goto L7;
        return new LazyField.LazyIterator(this.f45253a.entrySet().iterator());
    L7:
        return this.f45253a.entrySet().iterator();
    }

    public void y() {
        if (this.f45254b == false) goto L5;
        return;
    L5:
        int r3 = 0;
    L7:
        if (r3 >= this.f45253a.k()) goto L12;
        Map.Entry r4 = this.f45253a.j(r3);
        if ((r4.getValue() instanceof GeneratedMessageLite) == false) goto L11;
        ((GeneratedMessageLite) r4.getValue()).makeImmutable();
    L11:
        r3 = r3 + 1;
        goto L7
    L12:
        this.f45253a.p();
        this.f45254b = true;
    }

    public void z(FieldSet r3) {
        int r4 = 0;
    L4:
        if (r4 >= r3.f45253a.k()) goto L6;
        A(r3.f45253a.j(r4));
        r4 = r4 + 1;
        goto L4
    L6:
        Iterator r5 = r3.f45253a.m().iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        A((Map.Entry) r5.next());
        goto L8
    }

    private FieldSet(boolean r3) {
        this(SmallSortedMap.q(0));
        y();
    }

    private FieldSet(SmallSortedMap r3) {
        this.f45253a = r3;
        y();
    }
}
