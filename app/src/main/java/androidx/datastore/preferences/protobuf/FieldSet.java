package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class FieldSet<T extends FieldDescriptorLite<T>> {
    private static final FieldSet<?> DEFAULT_INSTANCE = null;
    private final SmallSortedMap<T, Object> fields;
    private boolean hasLazyField;
    private boolean isImmutable;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.FieldSet$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType = null;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType = null;

        static {
            int[] r3 = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = r3;
            r3[WireFormat.FieldType.DOUBLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L40
        L81:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L41
        L97:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 3;     // Catch: NoSuchFieldError -> L42
        L105:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 4;     // Catch: NoSuchFieldError -> L43
        L109:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 5;     // Catch: NoSuchFieldError -> L44
        L69:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;     // Catch: NoSuchFieldError -> L45
        L71:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 7;     // Catch: NoSuchFieldError -> L46
        L89:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 8;     // Catch: NoSuchFieldError -> L47
        L91:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 9;     // Catch: NoSuchFieldError -> L48
        L111:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 10;     // Catch: NoSuchFieldError -> L49
        L115:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 11;     // Catch: NoSuchFieldError -> L50
        L73:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 12;     // Catch: NoSuchFieldError -> L51
        L79:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 13;     // Catch: NoSuchFieldError -> L52
        L95:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 14;     // Catch: NoSuchFieldError -> L53
        L101:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 15;     // Catch: NoSuchFieldError -> L54
        L119:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 16;     // Catch: NoSuchFieldError -> L55
        L67:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 17;     // Catch: NoSuchFieldError -> L56
        L83:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 18;     // Catch: NoSuchFieldError -> L57
        L29:
            int[] r9 = new int[WireFormat.JavaType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$JavaType = r9;
            r9[WireFormat.JavaType.INT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L58
        L103:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.LONG.ordinal()] = 2;     // Catch: NoSuchFieldError -> L59
        L107:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.FLOAT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L60
        L117:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.DOUBLE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L61
        L75:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;     // Catch: NoSuchFieldError -> L62
        L85:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.STRING.ordinal()] = 6;     // Catch: NoSuchFieldError -> L63
        L87:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;     // Catch: NoSuchFieldError -> L64
        L93:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.ENUM.ordinal()] = 8;     // Catch: NoSuchFieldError -> L65
        L113:
            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.MESSAGE.ordinal()] = 9;     // Catch: NoSuchFieldError -> L66
            return;
        }
    }

    static final class Builder<T extends FieldDescriptorLite<T>> {
        private SmallSortedMap<T, Object> fields;
        private boolean hasLazyField;
        private boolean hasNestedBuilders;
        private boolean isMutable;

        /* synthetic */ Builder(AnonymousClass1 r3) {
            this();
        }

        private FieldSet<T> buildImpl(boolean r4) {
            if (this.fields.isEmpty() == true) goto L5;
            this.isMutable = false;
            SmallSortedMap<T, Object> r3 = this.fields;
            if (this.hasNestedBuilders == false) goto L9;
            r3 = FieldSet.access$100(r3, false, false);
            replaceBuilders(r3, r4);
        L9:
            FieldSet<T> r5 = new FieldSet(r3, null);
            FieldSet.access$302(r5, this.hasLazyField);
            return r5;
        L5:
            return FieldSet.emptySet();
        }

        private void ensureIsMutable() {
            if (this.isMutable == true) goto L6;
            this.fields = FieldSet.access$100(this.fields, true, false);
            this.isMutable = true;
            return;
        }

        public static <T extends FieldDescriptorLite<T>> Builder<T> fromFieldSet(FieldSet<T> r4) {
            Builder<T> r3 = new Builder(FieldSet.access$100(FieldSet.access$400(r4), true, false));
            ((Builder) r3).hasLazyField = FieldSet.access$300(r4);
            return r3;
        }

        private void mergeFromField(Map.Entry<T, Object> r5) {
            T r3 = r5.getKey();
            Object r6 = r5.getValue();
            boolean r4 = r6 instanceof LazyField;
            if (r3.isRepeated() == false) goto L14;
            if (r4 == true) goto L12;
            List r7 = (List) getFieldAllowBuilders(r3);
            List r8 = (List) r6;
            int r9 = r8.size();
            if (r7 != null) goto L8;
            r7 = new ArrayList(r9);
            this.fields.put(r3, r7);
        L8:
            int r10 = 0;
        L9:
            if (r10 >= r9) goto L36;
            r7.add(FieldSet.access$700(r8.get(r10)));
            r10 = r10 + 1;
            goto L9
        L36:
            return;
        L12:
            throw new IllegalStateException("Lazy fields can not be repeated");
        L14:
            if (r3.getLiteJavaType() != WireFormat.JavaType.MESSAGE) goto L29;
            Object r11 = getFieldAllowBuilders(r3);
            if (r11 != null) goto L21;
            this.fields.put(r3, FieldSet.access$700(r6));
            if (r4 == false) goto L35;
            this.hasLazyField = true;
            return;
        L35:
            return;
        L21:
            if (r4 == false) goto L24;
            r6 = ((LazyField) r6).getValue();
        L24:
            if ((r11 instanceof MessageLite.Builder) == false) goto L27;
            r3.internalMergeFrom((MessageLite.Builder) r11, (MessageLite) r6);
            return;
        L27:
            MessageLite r12 = r3.internalMergeFrom(((MessageLite) r11).toBuilder(), (MessageLite) r6).build();
            this.fields.put(r3, r12);
            return;
        L29:
            if (r4 == true) goto L33;
            this.fields.put(r3, FieldSet.access$700(r6));
            return;
        L33:
            throw new IllegalStateException("Lazy fields must be message-valued");
        }

        private static Object replaceBuilder(Object r3, boolean r4) {
            if ((r3 instanceof MessageLite.Builder) == true) goto L5;
            return r3;
        L5:
            MessageLite.Builder r5 = (MessageLite.Builder) r3;
            if (r4 == false) goto L10;
            return r5.buildPartial();
        L10:
            return r5.build();
        }

        private static <T extends FieldDescriptorLite<T>> void replaceBuilders(SmallSortedMap<T, Object> r3, boolean r4) {
            int r5 = r3.getNumArrayEntries();
            int r6 = 0;
        L3:
            if (r6 >= r5) goto L5;
            replaceBuilders(r3.getArrayEntryAt(r6), r4);
            r6 = r6 + 1;
            goto L3
        L5:
            Iterator r7 = r3.getOverflowEntries().iterator();
        L7:
            if (r7.hasNext() == false) goto L9;
            replaceBuilders((Map.Entry) r7.next(), r4);
            goto L7
        }

        private void verifyType(T r3, Object r4) {
            if (FieldSet.access$500(r3.getLiteType(), r4) == false) goto L5;
            return;
        L5:
            if (r3.getLiteType().getJavaType() != WireFormat.JavaType.MESSAGE) goto L10;
            if ((r4 instanceof MessageLite.Builder) == false) goto L10;
            return;
        L10:
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r3.getNumber()), r3.getLiteType().getJavaType(), r4.getClass().getName()}));
        }

        public void addRepeatedField(T r3, Object r4) {
            ensureIsMutable();
            if (r3.isRepeated() == false) goto L18;
            if (this.hasNestedBuilders == false) goto L7;
        L10:
            boolean r5 = true;
        L11:
            this.hasNestedBuilders = r5;
            verifyType(r3, r4);
            Object r6 = getFieldAllowBuilders(r3);
            if (r6 != null) goto L14;
            List r7 = new ArrayList();
            this.fields.put(r3, r7);
        L15:
            r7.add(r4);
            return;
        L14:
            r7 = (List) r6;
            goto L15
        L7:
            if ((r4 instanceof MessageLite.Builder) == true) goto L10;
            r5 = false;
            goto L11
        L18:
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }

        public FieldSet<T> build() {
            return buildImpl(false);
        }

        public FieldSet<T> buildPartial() {
            return buildImpl(true);
        }

        public void clearField(T r3) {
            ensureIsMutable();
            this.fields.remove(r3);
            if (this.fields.isEmpty() == false) goto L6;
            this.hasLazyField = false;
            return;
        }

        public Map<T, Object> getAllFields() {
            if (this.hasLazyField == false) goto L11;
            SmallSortedMap r3 = FieldSet.access$100(this.fields, false, true);
            if (this.fields.isImmutable() == false) goto L8;
            r3.makeImmutable();
            return r3;
        L8:
            replaceBuilders(r3, true);
            return r3;
        L11:
            if (this.fields.isImmutable() == false) goto L15;
            return this.fields;
        L15:
            return Collections.unmodifiableMap(this.fields);
        }

        public Object getField(T r3) {
            return replaceBuilders(r3, getFieldAllowBuilders(r3), true);
        }

        Object getFieldAllowBuilders(T r3) {
            Object r4 = this.fields.get(r3);
            if ((r4 instanceof LazyField) == true) goto L5;
            return r4;
        L5:
            return ((LazyField) r4).getValue();
        }

        public Object getRepeatedField(T r3, int r4) {
            if (this.hasNestedBuilders == false) goto L6;
            ensureIsMutable();
        L6:
            return replaceBuilder(getRepeatedFieldAllowBuilders(r3, r4), true);
        }

        Object getRepeatedFieldAllowBuilders(T r3, int r4) {
            if (r3.isRepeated() == false) goto L11;
            Object r5 = getFieldAllowBuilders(r3);
            if (r5 == null) goto L9;
            return ((List) r5).get(r4);
        L9:
            throw new IndexOutOfBoundsException();
        L11:
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }

        public int getRepeatedFieldCount(T r3) {
            if (r3.isRepeated() == false) goto L11;
            Object r4 = getFieldAllowBuilders(r3);
            if (r4 != null) goto L9;
            return 0;
        L9:
            return ((List) r4).size();
        L11:
            throw new IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
        }

        public boolean hasField(T r3) {
            if (r3.isRepeated() == true) goto L11;
            if (this.fields.get(r3) == null) goto L8;
            return true;
        L8:
            return false;
        L11:
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }

        public boolean isInitialized() {
            int r3 = this.fields.getNumArrayEntries();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L8;
            if (FieldSet.access$600(this.fields.getArrayEntryAt(r4)) == false) goto L6;
            r4 = r4 + 1;
            goto L3
        L6:
            return false;
        L8:
            Iterator r5 = this.fields.getOverflowEntries().iterator();
        L10:
            if (r5.hasNext() == false) goto L14;
            if (FieldSet.access$600((Map.Entry) r5.next()) == true) goto L10;
            return false;
        L14:
            return true;
        }

        public void mergeFrom(FieldSet<T> r4) {
            ensureIsMutable();
            int r3 = FieldSet.access$400(r4).getNumArrayEntries();
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L5;
            mergeFromField(FieldSet.access$400(r4).getArrayEntryAt(r5));
            r5 = r5 + 1;
            goto L3
        L5:
            Iterator r6 = FieldSet.access$400(r4).getOverflowEntries().iterator();
        L7:
            if (r6.hasNext() == false) goto L9;
            mergeFromField((Map.Entry) r6.next());
            goto L7
        }

        public void setField(T r7, Object r8) {
            ensureIsMutable();
            boolean r3 = false;
            if (r7.isRepeated() == true) goto L5;
            verifyType(r7, r8);
        L21:
            if ((r8 instanceof LazyField) == false) goto L24;
            this.hasLazyField = true;
        L24:
            if (this.hasNestedBuilders == false) goto L26;
        L27:
            r3 = true;
        L28:
            this.hasNestedBuilders = r3;
            this.fields.put(r7, r8);
            return;
        L26:
            if ((r8 instanceof MessageLite.Builder) == false) goto L28;
        L5:
            if ((r8 instanceof List) == false) goto L18;
            ArrayList r4 = new ArrayList((List) r8);
            int r9 = r4.size();
            int r5 = 0;
        L7:
            if (r5 >= r9) goto L16;
            Object r6 = r4.get(r5);
            verifyType(r7, r6);
            if (this.hasNestedBuilders == false) goto L11;
        L14:
            boolean r10 = true;
        L15:
            this.hasNestedBuilders = r10;
            r5 = r5 + 1;
            goto L7
        L11:
            if ((r6 instanceof MessageLite.Builder) == true) goto L14;
            r10 = false;
            goto L15
        L16:
            r8 = r4;
            goto L21
        L18:
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }

        public void setRepeatedField(T r3, int r4, Object r5) {
            ensureIsMutable();
            if (r3.isRepeated() == false) goto L18;
            if (this.hasNestedBuilders == false) goto L7;
        L10:
            boolean r6 = true;
        L11:
            this.hasNestedBuilders = r6;
            Object r7 = getFieldAllowBuilders(r3);
            if (r7 == null) goto L16;
            verifyType(r3, r5);
            ((List) r7).set(r4, r5);
            return;
        L16:
            throw new IndexOutOfBoundsException();
        L7:
            if ((r5 instanceof MessageLite.Builder) == true) goto L10;
            r6 = false;
            goto L11
        L18:
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }

        private Builder() {
            this(SmallSortedMap.newFieldMap());
        }

        private Builder(SmallSortedMap<T, Object> r3) {
            this.fields = r3;
            this.isMutable = true;
        }

        private static <T extends FieldDescriptorLite<T>> void replaceBuilders(Map.Entry<T, Object> r3, boolean r4) {
            r3.setValue(replaceBuilders(r3.getKey(), r3.getValue(), r4));
        }

        private static <T extends FieldDescriptorLite<T>> Object replaceBuilders(T r3, Object r4, boolean r5) {
            if (r4 != null) goto L5;
            return r4;
        L5:
            if (r3.getLiteJavaType() == WireFormat.JavaType.MESSAGE) goto L7;
            return r4;
        L7:
            if (r3.isRepeated() == false) goto L23;
            if ((r4 instanceof List) == false) goto L21;
            List r6 = (List) r4;
            int r7 = 0;
        L12:
            if (r7 >= r6.size()) goto L19;
            Object r8 = r6.get(r7);
            Object r9 = replaceBuilder(r8, r5);
            if (r9 == r8) goto L18;
            if (r6 != r4) goto L17;
            r6 = new ArrayList(r6);
        L17:
            r6.set(r7, r9);
        L18:
            r7 = r7 + 1;
            goto L12
        L19:
            return r6;
        L21:
            throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + r4.getClass());
        L23:
            return replaceBuilder(r4, r5);
        }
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
        DEFAULT_INSTANCE = new FieldSet(true);
    }

    /* synthetic */ FieldSet(SmallSortedMap r3, AnonymousClass1 r4) {
        this(r3);
    }

    static /* synthetic */ SmallSortedMap access$100(SmallSortedMap r3, boolean r4, boolean r5) {
        return cloneAllFieldsMap(r3, r4, r5);
    }

    static /* synthetic */ boolean access$300(FieldSet r3) {
        return r3.hasLazyField;
    }

    static /* synthetic */ boolean access$302(FieldSet r3, boolean r4) {
        r3.hasLazyField = r4;
        return r4;
    }

    static /* synthetic */ SmallSortedMap access$400(FieldSet r3) {
        return r3.fields;
    }

    static /* synthetic */ boolean access$500(WireFormat.FieldType r3, Object r4) {
        return isValidType(r3, r4);
    }

    static /* synthetic */ boolean access$600(Map.Entry r3) {
        return isInitialized(r3);
    }

    static /* synthetic */ Object access$700(Object r3) {
        return cloneIfMutable(r3);
    }

    private static <T extends FieldDescriptorLite<T>> SmallSortedMap<T, Object> cloneAllFieldsMap(SmallSortedMap<T, Object> r4, boolean r5, boolean r6) {
        SmallSortedMap<T, Object> r3 = SmallSortedMap.newFieldMap();
        int r7 = r4.getNumArrayEntries();
        int r8 = 0;
    L3:
        if (r8 >= r7) goto L5;
        cloneFieldEntry(r3, r4.getArrayEntryAt(r8), r5, r6);
        r8 = r8 + 1;
        goto L3
    L5:
        Iterator r9 = r4.getOverflowEntries().iterator();
    L7:
        if (r9.hasNext() == false) goto L9;
        cloneFieldEntry(r3, (Map.Entry) r9.next(), r5, r6);
        goto L7
    L9:
        return r3;
    }

    private static <T extends FieldDescriptorLite<T>> void cloneFieldEntry(Map<T, Object> r3, Map.Entry<T, Object> r4, boolean r5, boolean r6) {
        T r7 = r4.getKey();
        Object r8 = r4.getValue();
        if (r6 == true) goto L5;
    L8:
        if (r5 == true) goto L10;
    L13:
        r3.put(r7, r8);
        return;
    L10:
        if ((r8 instanceof List) == false) goto L13;
        r3.put(r7, new ArrayList((List) r8));
        return;
    L5:
        if ((r8 instanceof LazyField) == false) goto L8;
        r3.put(r7, ((LazyField) r8).getValue());
    }

    private static Object cloneIfMutable(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L6;
        byte[] r4 = (byte[]) r3;
        byte[] r5 = new byte[r4.length];
        System.arraycopy(r4, 0, r5, 0, r4.length);
        return r5;
    L6:
        return r3;
    }

    static int computeElementSize(WireFormat.FieldType r3, int r4, Object r5) {
        int r6 = CodedOutputStream.computeTagSize(r4);
        if (r3 != WireFormat.FieldType.GROUP) goto L6;
        r6 = r6 * 2;
    L6:
        return r6 + computeElementSizeNoTag(r3, r5);
    }

    static int computeElementSizeNoTag(WireFormat.FieldType r3, Object r4) {
        switch(AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r3.ordinal()]) {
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

    public static int computeFieldSize(FieldDescriptorLite<?> r5, Object r6) {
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
        r10 = r10 + computeElementSize(r3, r4, r7.get(r9));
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
        r11 = r11 + computeElementSizeNoTag(r3, r7.get(r9));
        r9 = r9 + 1;
        goto L10
    L13:
        return (CodedOutputStream.computeTagSize(r4) + r11) + CodedOutputStream.computeUInt32SizeNoTag(r11);
    L19:
        return computeElementSize(r3, r4, r6);
    }

    public static <T extends FieldDescriptorLite<T>> FieldSet<T> emptySet() {
        return (FieldSet<T>) DEFAULT_INSTANCE;
    }

    static int getWireFormatForFieldType(WireFormat.FieldType r3, boolean r4) {
        if (r4 == false) goto L6;
        return 2;
    L6:
        return r3.getWireType();
    }

    private static boolean isMessageFieldValueInitialized(Object r3) {
        if ((r3 instanceof MessageLiteOrBuilder) == false) goto L7;
        return ((MessageLiteOrBuilder) r3).isInitialized();
    L7:
        if ((r3 instanceof LazyField) == false) goto L11;
        return true;
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static boolean isValidType(WireFormat.FieldType r3, Object r4) {
        Internal.checkNotNull(r4);
        switch(AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$JavaType[r3.getJavaType().ordinal()]) {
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

    private void mergeFromField(Map.Entry<T, Object> r5) {
        T r3 = r5.getKey();
        Object r6 = r5.getValue();
        boolean r4 = r6 instanceof LazyField;
        if (r3.isRepeated() == false) goto L17;
        if (r4 == true) goto L15;
        Object r7 = getField(r3);
        if (r7 != null) goto L8;
        r7 = new ArrayList();
    L8:
        Iterator r8 = ((List) r6).iterator();
    L10:
        if (r8.hasNext() == false) goto L12;
        ((List) r7).add(cloneIfMutable(r8.next()));
        goto L10
    L12:
        this.fields.put(r3, r7);
        return;
    L15:
        throw new IllegalStateException("Lazy fields can not be repeated");
    L17:
        if (r3.getLiteJavaType() != WireFormat.JavaType.MESSAGE) goto L28;
        Object r9 = getField(r3);
        if (r9 != null) goto L24;
        this.fields.put(r3, cloneIfMutable(r6));
        if (r4 == false) goto L34;
        this.hasLazyField = true;
        return;
    L34:
        return;
    L24:
        if (r4 == false) goto L26;
        r6 = ((LazyField) r6).getValue();
    L26:
        MessageLite r10 = r3.internalMergeFrom(((MessageLite) r9).toBuilder(), (MessageLite) r6).build();
        this.fields.put(r3, r10);
        return;
    L28:
        if (r4 == true) goto L32;
        this.fields.put(r3, cloneIfMutable(r6));
        return;
    L32:
        throw new IllegalStateException("Lazy fields must be message-valued");
    }

    public static <T extends FieldDescriptorLite<T>> Builder<T> newBuilder() {
        return new Builder(null);
    }

    public static <T extends FieldDescriptorLite<T>> FieldSet<T> newFieldSet() {
        return new FieldSet();
    }

    public static Object readPrimitiveField(CodedInputStream r3, WireFormat.FieldType r4, boolean r5) throws IOException {
        if (r5 == false) goto L6;
        return WireFormat.readPrimitiveField(r3, r4, WireFormat.Utf8Validation.STRICT);
    L6:
        return WireFormat.readPrimitiveField(r3, r4, WireFormat.Utf8Validation.LOOSE);
    }

    private void verifyType(T r3, Object r4) {
        if (isValidType(r3.getLiteType(), r4) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r3.getNumber()), r3.getLiteType().getJavaType(), r4.getClass().getName()}));
    }

    static void writeElement(CodedOutputStream r3, WireFormat.FieldType r4, int r5, Object r6) throws IOException {
        if (r4 != WireFormat.FieldType.GROUP) goto L6;
        r3.writeGroup(r5, (MessageLite) r6);
        return;
    L6:
        r3.writeTag(r5, getWireFormatForFieldType(r4, false));
        writeElementNoTag(r3, r4, r6);
    }

    static void writeElementNoTag(CodedOutputStream r3, WireFormat.FieldType r4, Object r5) throws IOException {
        switch(AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r4.ordinal()]) {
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

    public static void writeField(FieldDescriptorLite<?> r5, Object r6, CodedOutputStream r7) throws IOException {
        WireFormat.FieldType r3 = r5.getLiteType();
        int r4 = r5.getNumber();
        if (r5.isRepeated() == false) goto L19;
        List r8 = (List) r6;
        int r9 = r8.size();
        int r10 = 0;
        if (r5.isPacked() == true) goto L7;
    L15:
        if (r10 >= r9) goto L28;
        writeElement(r7, r3, r4, r8.get(r10));
        r10 = r10 + 1;
        goto L15
    L28:
        return;
    L7:
        if (r8.isEmpty() == true) goto L17;
        r7.writeTag(r4, 2);
        int r11 = 0;
        int r12 = 0;
    L10:
        if (r11 >= r9) goto L12;
        r12 = r12 + computeElementSizeNoTag(r3, r8.get(r11));
        r11 = r11 + 1;
        goto L10
    L12:
        r7.writeUInt32NoTag(r12);
    L13:
        if (r10 >= r9) goto L27;
        writeElementNoTag(r7, r3, r8.get(r10));
        r10 = r10 + 1;
        goto L13
    L27:
        return;
    L17:
        return;
    L19:
        if ((r6 instanceof LazyField) == false) goto L22;
        writeElement(r7, r3, r4, ((LazyField) r6).getValue());
        return;
    L22:
        writeElement(r7, r3, r4, r6);
    }

    public void addRepeatedField(T r3, Object r4) {
        if (r3.isRepeated() == false) goto L11;
        verifyType(r3, r4);
        Object r5 = getField(r3);
        if (r5 != null) goto L7;
        List r6 = new ArrayList();
        this.fields.put(r3, r6);
    L8:
        r6.add(r4);
        return;
    L7:
        r6 = (List) r5;
        goto L8
    L11:
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    public void clear() {
        this.fields.clear();
        this.hasLazyField = false;
    }

    public void clearField(T r3) {
        this.fields.remove(r3);
        if (this.fields.isEmpty() == false) goto L6;
        this.hasLazyField = false;
        return;
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m52clone() throws CloneNotSupportedException {
        return clone();
    }

    Iterator<Map.Entry<T, Object>> descendingIterator() {
        if (isEmpty() == false) goto L7;
        return Collections.emptyIterator();
    L7:
        if (this.hasLazyField == false) goto L11;
        return new LazyField.LazyIterator(this.fields.descendingEntrySet().iterator());
    L11:
        return this.fields.descendingEntrySet().iterator();
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof FieldSet) == true) goto L10;
        return false;
    L10:
        return this.fields.equals(((FieldSet) r3).fields);
    }

    public Map<T, Object> getAllFields() {
        if (this.hasLazyField == false) goto L9;
        SmallSortedMap r3 = cloneAllFieldsMap(this.fields, false, true);
        if (this.fields.isImmutable() == false) goto L7;
        r3.makeImmutable();
    L7:
        return r3;
    L9:
        if (this.fields.isImmutable() == false) goto L13;
        return this.fields;
    L13:
        return Collections.unmodifiableMap(this.fields);
    }

    public Object getField(T r3) {
        Object r4 = this.fields.get(r3);
        if ((r4 instanceof LazyField) == true) goto L5;
        return r4;
    L5:
        return ((LazyField) r4).getValue();
    }

    public int getMessageSetSerializedSize() {
        int r3 = this.fields.getNumArrayEntries();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r5 = r5 + getMessageSetSerializedSize(this.fields.getArrayEntryAt(r4));
        r4 = r4 + 1;
        goto L3
    L5:
        Iterator r6 = this.fields.getOverflowEntries().iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        r5 = r5 + getMessageSetSerializedSize((Map.Entry) r6.next());
        goto L7
    L9:
        return r5;
    }

    public Object getRepeatedField(T r3, int r4) {
        if (r3.isRepeated() == false) goto L11;
        Object r5 = getField(r3);
        if (r5 == null) goto L9;
        return ((List) r5).get(r4);
    L9:
        throw new IndexOutOfBoundsException();
    L11:
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int getRepeatedFieldCount(T r3) {
        if (r3.isRepeated() == false) goto L11;
        Object r4 = getField(r3);
        if (r4 != null) goto L9;
        return 0;
    L9:
        return ((List) r4).size();
    L11:
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int getSerializedSize() {
        int r3 = this.fields.getNumArrayEntries();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L5;
        Map.Entry<K, Object> r6 = this.fields.getArrayEntryAt(r4);
        r5 = r5 + computeFieldSize((FieldDescriptorLite) r6.getKey(), r6.getValue());
        r4 = r4 + 1;
        goto L3
    L5:
        Iterator r7 = this.fields.getOverflowEntries().iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        Map.Entry r8 = (Map.Entry) r7.next();
        r5 = r5 + computeFieldSize((FieldDescriptorLite) r8.getKey(), r8.getValue());
        goto L7
    L9:
        return r5;
    }

    public boolean hasField(T r3) {
        if (r3.isRepeated() == true) goto L11;
        if (this.fields.get(r3) == null) goto L8;
        return true;
    L8:
        return false;
    L11:
        throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
    }

    public int hashCode() {
        return this.fields.hashCode();
    }

    boolean isEmpty() {
        return this.fields.isEmpty();
    }

    public boolean isImmutable() {
        return this.isImmutable;
    }

    public boolean isInitialized() {
        int r3 = this.fields.getNumArrayEntries();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        if (isInitialized(this.fields.getArrayEntryAt(r4)) == false) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return false;
    L8:
        Iterator r5 = this.fields.getOverflowEntries().iterator();
    L10:
        if (r5.hasNext() == false) goto L14;
        if (isInitialized((Map.Entry) r5.next()) == true) goto L10;
        return false;
    L14:
        return true;
    }

    public Iterator<Map.Entry<T, Object>> iterator() {
        if (isEmpty() == false) goto L7;
        return Collections.emptyIterator();
    L7:
        if (this.hasLazyField == false) goto L11;
        return new LazyField.LazyIterator(this.fields.entrySet().iterator());
    L11:
        return this.fields.entrySet().iterator();
    }

    public void makeImmutable() {
        if (this.isImmutable == false) goto L5;
        return;
    L5:
        int r3 = this.fields.getNumArrayEntries();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        Map.Entry<K, Object> r5 = this.fields.getArrayEntryAt(r4);
        if ((r5.getValue() instanceof GeneratedMessageLite) == false) goto L10;
        ((GeneratedMessageLite) r5.getValue()).makeImmutable();
    L10:
        r4 = r4 + 1;
        goto L6
    L11:
        this.fields.makeImmutable();
        this.isImmutable = true;
    }

    public void mergeFrom(FieldSet<T> r4) {
        int r3 = r4.fields.getNumArrayEntries();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        mergeFromField(r4.fields.getArrayEntryAt(r5));
        r5 = r5 + 1;
        goto L3
    L5:
        Iterator r6 = r4.fields.getOverflowEntries().iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        mergeFromField((Map.Entry) r6.next());
        goto L7
    }

    public void setField(T r3, Object r4) {
        if (r3.isRepeated() == true) goto L5;
        verifyType(r3, r4);
    L15:
        if ((r4 instanceof LazyField) == false) goto L17;
        this.hasLazyField = true;
    L17:
        this.fields.put(r3, r4);
        return;
    L5:
        if ((r4 instanceof List) == false) goto L12;
        ArrayList r5 = new ArrayList();
        r5.addAll((List) r4);
        Iterator r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        verifyType(r3, r6.next());
        goto L8
    L10:
        r4 = r5;
        goto L15
    L12:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public void setRepeatedField(T r3, int r4, Object r5) {
        if (r3.isRepeated() == false) goto L11;
        Object r6 = getField(r3);
        if (r6 == null) goto L9;
        verifyType(r3, r5);
        ((List) r6).set(r4, r5);
        return;
    L9:
        throw new IndexOutOfBoundsException();
    L11:
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public void writeMessageSetTo(CodedOutputStream r4) throws IOException {
        int r3 = this.fields.getNumArrayEntries();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        writeMessageSetTo(this.fields.getArrayEntryAt(r5), r4);
        r5 = r5 + 1;
        goto L3
    L5:
        Iterator r6 = this.fields.getOverflowEntries().iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        writeMessageSetTo((Map.Entry) r6.next(), r4);
        goto L7
    }

    public void writeTo(CodedOutputStream r5) throws IOException {
        int r3 = this.fields.getNumArrayEntries();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        Map.Entry<K, Object> r6 = this.fields.getArrayEntryAt(r4);
        writeField((FieldDescriptorLite) r6.getKey(), r6.getValue(), r5);
        r4 = r4 + 1;
        goto L3
    L5:
        Iterator r7 = this.fields.getOverflowEntries().iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        Map.Entry r8 = (Map.Entry) r7.next();
        writeField((FieldDescriptorLite) r8.getKey(), r8.getValue(), r5);
        goto L7
    }

    private FieldSet() {
        this.fields = SmallSortedMap.newFieldMap();
    }

    public FieldSet<T> clone() {
        FieldSet<T> r3 = newFieldSet();
        int r4 = this.fields.getNumArrayEntries();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        Map.Entry<K, Object> r6 = this.fields.getArrayEntryAt(r5);
        r3.setField((FieldDescriptorLite) r6.getKey(), r6.getValue());
        r5 = r5 + 1;
        goto L3
    L5:
        Iterator r7 = this.fields.getOverflowEntries().iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        Map.Entry r8 = (Map.Entry) r7.next();
        r3.setField((FieldDescriptorLite) r8.getKey(), r8.getValue());
        goto L7
    L9:
        r3.hasLazyField = this.hasLazyField;
        return r3;
    }

    private FieldSet(boolean r3) {
        this(SmallSortedMap.newFieldMap());
        makeImmutable();
    }

    private int getMessageSetSerializedSize(Map.Entry<T, Object> r5) {
        T r3 = r5.getKey();
        Object r4 = r5.getValue();
        if (r3.getLiteJavaType() != WireFormat.JavaType.MESSAGE) goto L15;
        if (r3.isRepeated() == true) goto L15;
        if (r3.isPacked() == true) goto L15;
        if ((r4 instanceof LazyField) == false) goto L13;
        return CodedOutputStream.computeLazyFieldMessageSetExtensionSize(r5.getKey().getNumber(), (LazyField) r4);
    L13:
        return CodedOutputStream.computeMessageSetExtensionSize(r5.getKey().getNumber(), (MessageLite) r4);
    L15:
        return computeFieldSize(r3, r4);
    }

    private static <T extends FieldDescriptorLite<T>> boolean isInitialized(Map.Entry<T, Object> r4) {
        T r3 = r4.getKey();
        if (r3.getLiteJavaType() == WireFormat.JavaType.MESSAGE) goto L5;
        return true;
    L5:
        if (r3.isRepeated() == false) goto L13;
        List r5 = (List) r4.getValue();
        int r6 = r5.size();
        int r7 = 0;
    L7:
        if (r7 >= r6) goto L18;
        if (isMessageFieldValueInitialized(r5.get(r7)) == false) goto L10;
        r7 = r7 + 1;
        goto L7
    L10:
        return false;
    L18:
        return true;
    L13:
        return isMessageFieldValueInitialized(r4.getValue());
    }

    private void writeMessageSetTo(Map.Entry<T, Object> r4, CodedOutputStream r5) throws IOException {
        T r3 = r4.getKey();
        if (r3.getLiteJavaType() == WireFormat.JavaType.MESSAGE) goto L5;
    L14:
        writeField(r3, r4.getValue(), r5);
        return;
    L5:
        if (r3.isRepeated() == true) goto L14;
        if (r3.isPacked() == true) goto L14;
        Object r6 = r4.getValue();
        if ((r6 instanceof LazyField) == false) goto L12;
        ByteString r7 = ((LazyField) r6).toByteString();
        r5.writeRawMessageSetExtension(r4.getKey().getNumber(), r7);
        return;
    L12:
        r5.writeMessageSetExtension(r4.getKey().getNumber(), (MessageLite) r6);
    }

    private FieldSet(SmallSortedMap<T, Object> r3) {
        this.fields = r3;
        makeImmutable();
    }
}
