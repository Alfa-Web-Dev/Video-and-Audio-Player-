package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class Any extends GeneratedMessageLite<Any, Builder> implements AnyOrBuilder {
    private static final Any DEFAULT_INSTANCE = null;
    private static volatile Parser<Any> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private String typeUrl_;
    private ByteString value_;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Any$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.Builder<Any, Builder> implements AnyOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 r3) {
            this();
        }

        public Builder clearTypeUrl() {
            copyOnWrite();
            Any.access$200((Any) this.instance);
            return this;
        }

        public Builder clearValue() {
            copyOnWrite();
            Any.access$500((Any) this.instance);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.AnyOrBuilder
        public String getTypeUrl() {
            return ((Any) this.instance).getTypeUrl();
        }

        @Override // androidx.datastore.preferences.protobuf.AnyOrBuilder
        public ByteString getTypeUrlBytes() {
            return ((Any) this.instance).getTypeUrlBytes();
        }

        @Override // androidx.datastore.preferences.protobuf.AnyOrBuilder
        public ByteString getValue() {
            return ((Any) this.instance).getValue();
        }

        public Builder setTypeUrl(String r3) {
            copyOnWrite();
            Any.access$100((Any) this.instance, r3);
            return this;
        }

        public Builder setTypeUrlBytes(ByteString r3) {
            copyOnWrite();
            Any.access$300((Any) this.instance, r3);
            return this;
        }

        public Builder setValue(ByteString r3) {
            copyOnWrite();
            Any.access$400((Any) this.instance, r3);
            return this;
        }

        private Builder() {
            super(Any.access$000());
        }
    }

    static {
        Any r3 = new Any();
        DEFAULT_INSTANCE = r3;
        GeneratedMessageLite.registerDefaultInstance(Any.class, r3);
    }

    private Any() {
        this.typeUrl_ = "";
        this.value_ = ByteString.EMPTY;
    }

    static /* synthetic */ Any access$000() {
        return DEFAULT_INSTANCE;
    }

    static /* synthetic */ void access$100(Any r3, String r4) {
        r3.setTypeUrl(r4);
    }

    static /* synthetic */ void access$200(Any r3) {
        r3.clearTypeUrl();
    }

    static /* synthetic */ void access$300(Any r3, ByteString r4) {
        r3.setTypeUrlBytes(r4);
    }

    static /* synthetic */ void access$400(Any r3, ByteString r4) {
        r3.setValue(r4);
    }

    static /* synthetic */ void access$500(Any r3) {
        r3.clearValue();
    }

    private void clearTypeUrl() {
        this.typeUrl_ = getDefaultInstance().getTypeUrl();
    }

    private void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    public static Any getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Any parseDelimitedFrom(InputStream r3) throws IOException {
        return (Any) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
    }

    public static Any parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
        return (Any) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Parser<Any> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setTypeUrl(String r3) {
        r3.getClass();
        this.typeUrl_ = r3;
    }

    private void setTypeUrlBytes(ByteString r3) {
        AbstractMessageLite.checkByteStringIsUtf8(r3);
        this.typeUrl_ = r3.toStringUtf8();
    }

    private void setValue(ByteString r3) {
        r3.getClass();
        this.value_ = r3;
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
        Parser<Any> r7 = PARSER;
        if (r7 == null) goto L12;
        return r7;
    L12:
        monitor-enter(Any.class);
        Parser r8 = PARSER;     // Catch: Throwable -> L16
        if (r8 != null) goto L18;
        r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
        PARSER = r8;     // Catch: Throwable -> L16
    L18:
        monitor-exit(Any.class);     // Catch: Throwable -> L16
        return r8;
    L16:
        th = move-exception;
        throw th;
    L25:
        Any r9 = DEFAULT_INSTANCE;
        return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"typeUrl_", "value_"});
    L5:
        throw new UnsupportedOperationException();
    L8:
        return (byte) 1;
    L24:
        return DEFAULT_INSTANCE;
    L28:
        return new Builder(r6);
    L30:
        return new Any();
    }

    @Override // androidx.datastore.preferences.protobuf.AnyOrBuilder
    public String getTypeUrl() {
        return this.typeUrl_;
    }

    @Override // androidx.datastore.preferences.protobuf.AnyOrBuilder
    public ByteString getTypeUrlBytes() {
        return ByteString.copyFromUtf8(this.typeUrl_);
    }

    @Override // androidx.datastore.preferences.protobuf.AnyOrBuilder
    public ByteString getValue() {
        return this.value_;
    }

    public static Builder newBuilder(Any r3) {
        return DEFAULT_INSTANCE.createBuilder(r3);
    }

    public static Any parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
        return (Any) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Any parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
        return (Any) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Any parseFrom(ByteString r3) throws InvalidProtocolBufferException {
        return (Any) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Any parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
        return (Any) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Any parseFrom(byte[] r3) throws InvalidProtocolBufferException {
        return (Any) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Any parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
        return (Any) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Any parseFrom(InputStream r3) throws IOException {
        return (Any) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Any parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
        return (Any) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }

    public static Any parseFrom(CodedInputStream r3) throws IOException {
        return (Any) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
    }

    public static Any parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
        return (Any) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
    }
}
