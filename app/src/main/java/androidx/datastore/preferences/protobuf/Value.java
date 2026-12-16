package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class Value extends GeneratedMessageLite<Value, Builder> implements ValueOrBuilder {
    public static final int BOOL_VALUE_FIELD_NUMBER = 4;
    private static final Value DEFAULT_INSTANCE = null;
    public static final int LIST_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 1;
    public static final int NUMBER_VALUE_FIELD_NUMBER = 2;
    private static volatile Parser<Value> PARSER = null;
    public static final int STRING_VALUE_FIELD_NUMBER = 3;
    public static final int STRUCT_VALUE_FIELD_NUMBER = 5;
    private int kindCase_;
    private Object kind_;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Value$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Value, Builder> implements ValueOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 r3) {
            this();
        }

        public Builder clearBoolValue() {
            copyOnWrite();
            Value.access$1100((Value) this.instance);
            return this;
        }

        public Builder clearKind() {
            copyOnWrite();
            Value.access$100((Value) this.instance);
            return this;
        }

        public Builder clearListValue() {
            copyOnWrite();
            Value.access$1700((Value) this.instance);
            return this;
        }

        public Builder clearNullValue() {
            copyOnWrite();
            Value.access$400((Value) this.instance);
            return this;
        }

        public Builder clearNumberValue() {
            copyOnWrite();
            Value.access$600((Value) this.instance);
            return this;
        }

        public Builder clearStringValue() {
            copyOnWrite();
            Value.access$800((Value) this.instance);
            return this;
        }

        public Builder clearStructValue() {
            copyOnWrite();
            Value.access$1400((Value) this.instance);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public boolean getBoolValue() {
            return ((Value) this.instance).getBoolValue();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public KindCase getKindCase() {
            return ((Value) this.instance).getKindCase();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public ListValue getListValue() {
            return ((Value) this.instance).getListValue();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public NullValue getNullValue() {
            return ((Value) this.instance).getNullValue();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public int getNullValueValue() {
            return ((Value) this.instance).getNullValueValue();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public double getNumberValue() {
            return ((Value) this.instance).getNumberValue();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public String getStringValue() {
            return ((Value) this.instance).getStringValue();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public ByteString getStringValueBytes() {
            return ((Value) this.instance).getStringValueBytes();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public Struct getStructValue() {
            return ((Value) this.instance).getStructValue();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public boolean hasBoolValue() {
            return ((Value) this.instance).hasBoolValue();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public boolean hasListValue() {
            return ((Value) this.instance).hasListValue();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public boolean hasNullValue() {
            return ((Value) this.instance).hasNullValue();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public boolean hasNumberValue() {
            return ((Value) this.instance).hasNumberValue();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public boolean hasStringValue() {
            return ((Value) this.instance).hasStringValue();
        }

        @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
        public boolean hasStructValue() {
            return ((Value) this.instance).hasStructValue();
        }

        public Builder mergeListValue(ListValue r3) {
            copyOnWrite();
            Value.access$1600((Value) this.instance, r3);
            return this;
        }

        public Builder mergeStructValue(Struct r3) {
            copyOnWrite();
            Value.access$1300((Value) this.instance, r3);
            return this;
        }

        public Builder setBoolValue(boolean r3) {
            copyOnWrite();
            Value.access$1000((Value) this.instance, r3);
            return this;
        }

        public Builder setListValue(ListValue r3) {
            copyOnWrite();
            Value.access$1500((Value) this.instance, r3);
            return this;
        }

        public Builder setNullValue(NullValue r3) {
            copyOnWrite();
            Value.access$300((Value) this.instance, r3);
            return this;
        }

        public Builder setNullValueValue(int r3) {
            copyOnWrite();
            Value.access$200((Value) this.instance, r3);
            return this;
        }

        public Builder setNumberValue(double r3) {
            copyOnWrite();
            Value.access$500((Value) this.instance, r3);
            return this;
        }

        public Builder setStringValue(String r3) {
            copyOnWrite();
            Value.access$700((Value) this.instance, r3);
            return this;
        }

        public Builder setStringValueBytes(ByteString r3) {
            copyOnWrite();
            Value.access$900((Value) this.instance, r3);
            return this;
        }

        public Builder setStructValue(Struct r3) {
            copyOnWrite();
            Value.access$1200((Value) this.instance, r3);
            return this;
        }

        private Builder() {
            super(Value.access$000());
        }

        public Builder setListValue(ListValue.Builder r3) {
            copyOnWrite();
            Value.access$1500((Value) this.instance, r3.build());
            return this;
        }

        public Builder setStructValue(Struct.Builder r3) {
            copyOnWrite();
            Value.access$1200((Value) this.instance, r3.build());
            return this;
        }
    }

    public static final enum KindCase extends java.lang.Enum<KindCase> {
        private static final /* synthetic */ KindCase[] $VALUES = null;
        public static final KindCase BOOL_VALUE = null;
        public static final KindCase KIND_NOT_SET = null;
        public static final KindCase LIST_VALUE = null;
        public static final KindCase NULL_VALUE = null;
        public static final KindCase NUMBER_VALUE = null;
        public static final KindCase STRING_VALUE = null;
        public static final KindCase STRUCT_VALUE = null;
        private final int value;

        static {
            KindCase r3 = new KindCase("NULL_VALUE", 0, 1);
            NULL_VALUE = r3;
            KindCase r4 = new KindCase("NUMBER_VALUE", 1, 2);
            NUMBER_VALUE = r4;
            KindCase r5 = new KindCase("STRING_VALUE", 2, 3);
            STRING_VALUE = r5;
            KindCase r6 = new KindCase("BOOL_VALUE", 3, 4);
            BOOL_VALUE = r6;
            KindCase r7 = new KindCase("STRUCT_VALUE", 4, 5);
            STRUCT_VALUE = r7;
            KindCase r8 = new KindCase("LIST_VALUE", 5, 6);
            LIST_VALUE = r8;
            KindCase r9 = new KindCase("KIND_NOT_SET", 6, 0);
            KIND_NOT_SET = r9;
            $VALUES = new KindCase[]{r3, r4, r5, r6, r7, r8, r9};
        }

        private KindCase(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static KindCase forNumber(int r3) {
            switch(r3) {
                case 0: goto L18;
                case 1: goto L16;
                case 2: goto L14;
                case 3: goto L12;
                case 4: goto L10;
                case 5: goto L8;
                case 6: goto L6;
                default: goto L3;
            };
        L3:
            return null;
        L6:
            return LIST_VALUE;
        L8:
            return STRUCT_VALUE;
        L10:
            return BOOL_VALUE;
        L12:
            return STRING_VALUE;
        L14:
            return NUMBER_VALUE;
        L16:
            return NULL_VALUE;
        L18:
            return KIND_NOT_SET;
        }

        public static KindCase valueOf(String r3) {
            return (KindCase) java.lang.Enum.valueOf(KindCase.class, r3);
        }

        public static KindCase[] values() {
            return (KindCase[]) $VALUES.clone();
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static KindCase valueOf(int r3) {
            return forNumber(r3);
        }
    }

    static {
        Value r3 = new Value();
        DEFAULT_INSTANCE = r3;
        GeneratedMessageLite.registerDefaultInstance(Value.class, r3);
    }

    private Value() {
        this.kindCase_ = 0;
    }

    static /* synthetic */ Value access$000() {
        return DEFAULT_INSTANCE;
    }

    static /* synthetic */ void access$100(Value r3) {
        r3.clearKind();
    }

    static /* synthetic */ void access$1000(Value r3, boolean r4) {
        r3.setBoolValue(r4);
    }

    static /* synthetic */ void access$1100(Value r3) {
        r3.clearBoolValue();
    }

    static /* synthetic */ void access$1200(Value r3, Struct r4) {
        r3.setStructValue(r4);
    }

    static /* synthetic */ void access$1300(Value r3, Struct r4) {
        r3.mergeStructValue(r4);
    }

    static /* synthetic */ void access$1400(Value r3) {
        r3.clearStructValue();
    }

    static /* synthetic */ void access$1500(Value r3, ListValue r4) {
        r3.setListValue(r4);
    }

    static /* synthetic */ void access$1600(Value r3, ListValue r4) {
        r3.mergeListValue(r4);
    }

    static /* synthetic */ void access$1700(Value r3) {
        r3.clearListValue();
    }

    static /* synthetic */ void access$200(Value r3, int r4) {
        r3.setNullValueValue(r4);
    }

    static /* synthetic */ void access$300(Value r3, NullValue r4) {
        r3.setNullValue(r4);
    }

    static /* synthetic */ void access$400(Value r3) {
        r3.clearNullValue();
    }

    static /* synthetic */ void access$500(Value r3, double r4) {
        r3.setNumberValue(r4);
    }

    static /* synthetic */ void access$600(Value r3) {
        r3.clearNumberValue();
    }

    static /* synthetic */ void access$700(Value r3, String r4) {
        r3.setStringValue(r4);
    }

    static /* synthetic */ void access$800(Value r3) {
        r3.clearStringValue();
    }

    static /* synthetic */ void access$900(Value r3, ByteString r4) {
        r3.setStringValueBytes(r4);
    }

    private void clearBoolValue() {
        if (this.kindCase_ != 4) goto L6;
        this.kindCase_ = 0;
        this.kind_ = null;
        return;
    }

    private void clearKind() {
        this.kindCase_ = 0;
        this.kind_ = null;
    }

    private void clearListValue() {
        if (this.kindCase_ != 6) goto L6;
        this.kindCase_ = 0;
        this.kind_ = null;
        return;
    }

    private void clearNullValue() {
        if (this.kindCase_ != 1) goto L6;
        this.kindCase_ = 0;
        this.kind_ = null;
        return;
    }

    private void clearNumberValue() {
        if (this.kindCase_ != 2) goto L6;
        this.kindCase_ = 0;
        this.kind_ = null;
        return;
    }

    private void clearStringValue() {
        if (this.kindCase_ != 3) goto L6;
        this.kindCase_ = 0;
        this.kind_ = null;
        return;
    }

    private void clearStructValue() {
        if (this.kindCase_ != 5) goto L6;
        this.kindCase_ = 0;
        this.kind_ = null;
        return;
    }

    public static Value getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeListValue(ListValue r4) {
        r4.getClass();
        if (this.kindCase_ == 6) goto L5;
    L7:
        this.kind_ = r4;
    L8:
        this.kindCase_ = 6;
        return;
    L5:
        if (this.kind_ == ListValue.getDefaultInstance()) goto L7;
        this.kind_ = ListValue.newBuilder((ListValue) this.kind_).mergeFrom(r4).buildPartial();
        goto L8
    }

    private void mergeStructValue(Struct r4) {
        r4.getClass();
        if (this.kindCase_ == 5) goto L5;
    L7:
        this.kind_ = r4;
    L8:
        this.kindCase_ = 5;
        return;
    L5:
        if (this.kind_ == Struct.getDefaultInstance()) goto L7;
        this.kind_ = Struct.newBuilder((Struct) this.kind_).mergeFrom(r4).buildPartial();
        goto L8
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Value parseDelimitedFrom(InputStream r3) throws IOException {
        return (Value) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
    }

    public static Value parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Parser<Value> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setBoolValue(boolean r3) {
        this.kindCase_ = 4;
        this.kind_ = Boolean.valueOf(r3);
    }

    private void setListValue(ListValue r3) {
        r3.getClass();
        this.kind_ = r3;
        this.kindCase_ = 6;
    }

    private void setNullValue(NullValue r3) {
        this.kind_ = Integer.valueOf(r3.getNumber());
        this.kindCase_ = 1;
    }

    private void setNullValueValue(int r3) {
        this.kindCase_ = 1;
        this.kind_ = Integer.valueOf(r3);
    }

    private void setNumberValue(double r3) {
        this.kindCase_ = 2;
        this.kind_ = Double.valueOf(r3);
    }

    private void setStringValue(String r3) {
        r3.getClass();
        this.kindCase_ = 3;
        this.kind_ = r3;
    }

    private void setStringValueBytes(ByteString r3) {
        AbstractMessageLite.checkByteStringIsUtf8(r3);
        this.kind_ = r3.toStringUtf8();
        this.kindCase_ = 3;
    }

    private void setStructValue(Struct r3) {
        r3.getClass();
        this.kind_ = r3;
        this.kindCase_ = 5;
    }

    @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
        AnonymousClass1 r6 = null;
        switch(AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[r3.ordinal()]) {
            case 1: goto L30;
            case 2: goto L28;
            case 3: goto L25;
            case 4: goto L24;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        return null;
    L9:
        Parser<Value> r7 = PARSER;
        if (r7 == null) goto L12;
        return r7;
    L12:
        monitor-enter(Value.class);
        Parser r8 = PARSER;     // Catch: Throwable -> L16
        if (r8 != null) goto L18;
        r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
        PARSER = r8;     // Catch: Throwable -> L16
    L18:
        monitor-exit(Value.class);     // Catch: Throwable -> L16
        return r8;
    L16:
        th = move-exception;
        throw th;
    L25:
        Value r9 = DEFAULT_INSTANCE;
        return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"kind_", "kindCase_", Struct.class, ListValue.class});
    L5:
        throw new UnsupportedOperationException();
    L8:
        return (byte) 1;
    L24:
        return DEFAULT_INSTANCE;
    L28:
        return new Builder(r6);
    L30:
        return new Value();
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public boolean getBoolValue() {
        if (this.kindCase_ == 4) goto L5;
        return false;
    L5:
        return ((Boolean) this.kind_).booleanValue();
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public KindCase getKindCase() {
        return KindCase.forNumber(this.kindCase_);
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public ListValue getListValue() {
        if (this.kindCase_ != 6) goto L7;
        return (ListValue) this.kind_;
    L7:
        return ListValue.getDefaultInstance();
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public NullValue getNullValue() {
        if (this.kindCase_ != 1) goto L9;
        NullValue r3 = NullValue.forNumber(((Integer) this.kind_).intValue());
        if (r3 == null) goto L7;
        return r3;
    L7:
        return NullValue.UNRECOGNIZED;
    L9:
        return NullValue.NULL_VALUE;
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public int getNullValueValue() {
        if (this.kindCase_ == 1) goto L5;
        return 0;
    L5:
        return ((Integer) this.kind_).intValue();
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public double getNumberValue() {
        if (this.kindCase_ == 2) goto L5;
        return 0.0d;
    L5:
        return ((Double) this.kind_).doubleValue();
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public String getStringValue() {
        if (this.kindCase_ == 3) goto L5;
        return "";
    L5:
        return (String) this.kind_;
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public ByteString getStringValueBytes() {
        if (this.kindCase_ != 3) goto L5;
        String r3 = (String) this.kind_;
    L7:
        return ByteString.copyFromUtf8(r3);
    L5:
        r3 = "";
        goto L7
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public Struct getStructValue() {
        if (this.kindCase_ != 5) goto L7;
        return (Struct) this.kind_;
    L7:
        return Struct.getDefaultInstance();
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public boolean hasBoolValue() {
        if (this.kindCase_ != 4) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public boolean hasListValue() {
        if (this.kindCase_ != 6) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public boolean hasNullValue() {
        if (this.kindCase_ != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public boolean hasNumberValue() {
        if (this.kindCase_ != 2) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public boolean hasStringValue() {
        if (this.kindCase_ != 3) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.ValueOrBuilder
    public boolean hasStructValue() {
        if (this.kindCase_ != 5) goto L6;
        return true;
    L6:
        return false;
    }

    public static Builder newBuilder(Value r3) {
        return DEFAULT_INSTANCE.createBuilder(r3);
    }

    public static Value parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
        return (Value) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Value parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Value parseFrom(ByteString r3) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Value parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Value parseFrom(byte[] r3) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Value parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
        return (Value) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Value parseFrom(InputStream r3) throws IOException {
        return (Value) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Value parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
        return (Value) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Value parseFrom(CodedInputStream r3) throws IOException {
        return (Value) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Value parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
        return (Value) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }
}
