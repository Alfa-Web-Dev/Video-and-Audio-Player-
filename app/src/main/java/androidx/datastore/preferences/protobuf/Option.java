package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class Option extends GeneratedMessageLite<Option, Builder> implements OptionOrBuilder {
    private static final Option DEFAULT_INSTANCE = null;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile Parser<Option> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_;
    private Any value_;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Option$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<Option, Builder> implements OptionOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 r3) {
            this();
        }

        public Builder clearName() {
            copyOnWrite();
            Option.access$200((Option) this.instance);
            return this;
        }

        public Builder clearValue() {
            copyOnWrite();
            Option.access$600((Option) this.instance);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.OptionOrBuilder
        public String getName() {
            return ((Option) this.instance).getName();
        }

        @Override // androidx.datastore.preferences.protobuf.OptionOrBuilder
        public ByteString getNameBytes() {
            return ((Option) this.instance).getNameBytes();
        }

        @Override // androidx.datastore.preferences.protobuf.OptionOrBuilder
        public Any getValue() {
            return ((Option) this.instance).getValue();
        }

        @Override // androidx.datastore.preferences.protobuf.OptionOrBuilder
        public boolean hasValue() {
            return ((Option) this.instance).hasValue();
        }

        public Builder mergeValue(Any r3) {
            copyOnWrite();
            Option.access$500((Option) this.instance, r3);
            return this;
        }

        public Builder setName(String r3) {
            copyOnWrite();
            Option.access$100((Option) this.instance, r3);
            return this;
        }

        public Builder setNameBytes(ByteString r3) {
            copyOnWrite();
            Option.access$300((Option) this.instance, r3);
            return this;
        }

        public Builder setValue(Any r3) {
            copyOnWrite();
            Option.access$400((Option) this.instance, r3);
            return this;
        }

        private Builder() {
            super(Option.access$000());
        }

        public Builder setValue(Any.Builder r3) {
            copyOnWrite();
            Option.access$400((Option) this.instance, r3.build());
            return this;
        }
    }

    static {
        Option r3 = new Option();
        DEFAULT_INSTANCE = r3;
        GeneratedMessageLite.registerDefaultInstance(Option.class, r3);
    }

    private Option() {
        this.name_ = "";
    }

    static /* synthetic */ Option access$000() {
        return DEFAULT_INSTANCE;
    }

    static /* synthetic */ void access$100(Option r3, String r4) {
        r3.setName(r4);
    }

    static /* synthetic */ void access$200(Option r3) {
        r3.clearName();
    }

    static /* synthetic */ void access$300(Option r3, ByteString r4) {
        r3.setNameBytes(r4);
    }

    static /* synthetic */ void access$400(Option r3, Any r4) {
        r3.setValue(r4);
    }

    static /* synthetic */ void access$500(Option r3, Any r4) {
        r3.mergeValue(r4);
    }

    static /* synthetic */ void access$600(Option r3) {
        r3.clearValue();
    }

    private void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    private void clearValue() {
        this.value_ = null;
        this.bitField0_ &= -2;
    }

    public static Option getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private void mergeValue(Any r3) {
        r3.getClass();
        Any r4 = this.value_;
        if (r4 != null) goto L5;
    L7:
        this.value_ = r3;
    L8:
        this.bitField0_ |= 1;
        return;
    L5:
        if (r4 == Any.getDefaultInstance()) goto L7;
        this.value_ = Any.newBuilder(this.value_).mergeFrom(r3).buildPartial();
        goto L8
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Option parseDelimitedFrom(InputStream r3) throws IOException {
        return (Option) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
    }

    public static Option parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
        return (Option) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Parser<Option> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setName(String r3) {
        r3.getClass();
        this.name_ = r3;
    }

    private void setNameBytes(ByteString r3) {
        AbstractMessageLite.checkByteStringIsUtf8(r3);
        this.name_ = r3.toStringUtf8();
    }

    private void setValue(Any r3) {
        r3.getClass();
        this.value_ = r3;
        this.bitField0_ |= 1;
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
        Parser<Option> r7 = PARSER;
        if (r7 == null) goto L12;
        return r7;
    L12:
        monitor-enter(Option.class);
        Parser r8 = PARSER;     // Catch: Throwable -> L16
        if (r8 != null) goto L18;
        r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
        PARSER = r8;     // Catch: Throwable -> L16
    L18:
        monitor-exit(Option.class);     // Catch: Throwable -> L16
        return r8;
    L16:
        th = move-exception;
        throw th;
    L25:
        Option r9 = DEFAULT_INSTANCE;
        return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "value_"});
    L5:
        throw new UnsupportedOperationException();
    L8:
        return (byte) 1;
    L24:
        return DEFAULT_INSTANCE;
    L28:
        return new Builder(r6);
    L30:
        return new Option();
    }

    @Override // androidx.datastore.preferences.protobuf.OptionOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // androidx.datastore.preferences.protobuf.OptionOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // androidx.datastore.preferences.protobuf.OptionOrBuilder
    public Any getValue() {
        Any r3 = this.value_;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return Any.getDefaultInstance();
    }

    @Override // androidx.datastore.preferences.protobuf.OptionOrBuilder
    public boolean hasValue() {
        if ((this.bitField0_ & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static Builder newBuilder(Option r3) {
        return DEFAULT_INSTANCE.createBuilder(r3);
    }

    public static Option parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
        return (Option) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Option parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
        return (Option) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Option parseFrom(ByteString r3) throws InvalidProtocolBufferException {
        return (Option) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Option parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
        return (Option) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Option parseFrom(byte[] r3) throws InvalidProtocolBufferException {
        return (Option) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Option parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
        return (Option) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Option parseFrom(InputStream r3) throws IOException {
        return (Option) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Option parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
        return (Option) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Option parseFrom(CodedInputStream r3) throws IOException {
        return (Option) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Option parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
        return (Option) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }
}
