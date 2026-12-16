package gatewayprotocol.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public final class ModuleInitParamsOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.ModuleInitParamsOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81865a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81865a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81865a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81865a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81865a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81865a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81865a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81865a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class ModuleInitParams extends GeneratedMessageLite<ModuleInitParams, Builder> implements ModuleInitParamsOrBuilder {
        public static final int CLASS_NAME_FIELD_NUMBER = 3;
        private static final ModuleInitParams DEFAULT_INSTANCE = null;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int PARAMS_FIELD_NUMBER = 2;
        private static volatile Parser<ModuleInitParams> PARSER;
        private String className_;
        private String name_;
        private ByteString params_;

        public static final class Builder extends GeneratedMessageLite.Builder<ModuleInitParams, Builder> implements ModuleInitParamsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearClassName() {
                copyOnWrite();
                ModuleInitParams.access$700((ModuleInitParams) this.instance);
                return this;
            }

            public Builder clearName() {
                copyOnWrite();
                ModuleInitParams.access$200((ModuleInitParams) this.instance);
                return this;
            }

            public Builder clearParams() {
                copyOnWrite();
                ModuleInitParams.access$500((ModuleInitParams) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.ModuleInitParamsOuterClass.ModuleInitParamsOrBuilder
            public String getClassName() {
                return ((ModuleInitParams) this.instance).getClassName();
            }

            @Override // gatewayprotocol.v1.ModuleInitParamsOuterClass.ModuleInitParamsOrBuilder
            public ByteString getClassNameBytes() {
                return ((ModuleInitParams) this.instance).getClassNameBytes();
            }

            @Override // gatewayprotocol.v1.ModuleInitParamsOuterClass.ModuleInitParamsOrBuilder
            public String getName() {
                return ((ModuleInitParams) this.instance).getName();
            }

            @Override // gatewayprotocol.v1.ModuleInitParamsOuterClass.ModuleInitParamsOrBuilder
            public ByteString getNameBytes() {
                return ((ModuleInitParams) this.instance).getNameBytes();
            }

            @Override // gatewayprotocol.v1.ModuleInitParamsOuterClass.ModuleInitParamsOrBuilder
            public ByteString getParams() {
                return ((ModuleInitParams) this.instance).getParams();
            }

            public Builder setClassName(String r3) {
                copyOnWrite();
                ModuleInitParams.access$600((ModuleInitParams) this.instance, r3);
                return this;
            }

            public Builder setClassNameBytes(ByteString r3) {
                copyOnWrite();
                ModuleInitParams.access$800((ModuleInitParams) this.instance, r3);
                return this;
            }

            public Builder setName(String r3) {
                copyOnWrite();
                ModuleInitParams.access$100((ModuleInitParams) this.instance, r3);
                return this;
            }

            public Builder setNameBytes(ByteString r3) {
                copyOnWrite();
                ModuleInitParams.access$300((ModuleInitParams) this.instance, r3);
                return this;
            }

            public Builder setParams(ByteString r3) {
                copyOnWrite();
                ModuleInitParams.access$400((ModuleInitParams) this.instance, r3);
                return this;
            }

            private Builder() {
                super(ModuleInitParams.access$000());
            }
        }

        static {
            ModuleInitParams r3 = new ModuleInitParams();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(ModuleInitParams.class, r3);
        }

        private ModuleInitParams() {
            this.name_ = "";
            this.params_ = ByteString.EMPTY;
            this.className_ = "";
        }

        static /* synthetic */ ModuleInitParams access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(ModuleInitParams r3, String r4) {
            r3.setName(r4);
        }

        static /* synthetic */ void access$200(ModuleInitParams r3) {
            r3.clearName();
        }

        static /* synthetic */ void access$300(ModuleInitParams r3, ByteString r4) {
            r3.setNameBytes(r4);
        }

        static /* synthetic */ void access$400(ModuleInitParams r3, ByteString r4) {
            r3.setParams(r4);
        }

        static /* synthetic */ void access$500(ModuleInitParams r3) {
            r3.clearParams();
        }

        static /* synthetic */ void access$600(ModuleInitParams r3, String r4) {
            r3.setClassName(r4);
        }

        static /* synthetic */ void access$700(ModuleInitParams r3) {
            r3.clearClassName();
        }

        static /* synthetic */ void access$800(ModuleInitParams r3, ByteString r4) {
            r3.setClassNameBytes(r4);
        }

        private void clearClassName() {
            this.className_ = getDefaultInstance().getClassName();
        }

        private void clearName() {
            this.name_ = getDefaultInstance().getName();
        }

        private void clearParams() {
            this.params_ = getDefaultInstance().getParams();
        }

        public static ModuleInitParams getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ModuleInitParams parseDelimitedFrom(InputStream r3) throws IOException {
            return (ModuleInitParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static ModuleInitParams parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (ModuleInitParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<ModuleInitParams> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setClassName(String r3) {
            r3.getClass();
            this.className_ = r3;
        }

        private void setClassNameBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.className_ = r3.toStringUtf8();
        }

        private void setName(String r3) {
            r3.getClass();
            this.name_ = r3;
        }

        private void setNameBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.name_ = r3.toStringUtf8();
        }

        private void setParams(ByteString r3) {
            r3.getClass();
            this.params_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81865a[r3.ordinal()]) {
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
            Parser<ModuleInitParams> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(ModuleInitParams.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(ModuleInitParams.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            ModuleInitParams r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003Ȉ", new Object[]{"name_", "params_", "className_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new ModuleInitParams();
        }

        @Override // gatewayprotocol.v1.ModuleInitParamsOuterClass.ModuleInitParamsOrBuilder
        public String getClassName() {
            return this.className_;
        }

        @Override // gatewayprotocol.v1.ModuleInitParamsOuterClass.ModuleInitParamsOrBuilder
        public ByteString getClassNameBytes() {
            return ByteString.copyFromUtf8(this.className_);
        }

        @Override // gatewayprotocol.v1.ModuleInitParamsOuterClass.ModuleInitParamsOrBuilder
        public String getName() {
            return this.name_;
        }

        @Override // gatewayprotocol.v1.ModuleInitParamsOuterClass.ModuleInitParamsOrBuilder
        public ByteString getNameBytes() {
            return ByteString.copyFromUtf8(this.name_);
        }

        @Override // gatewayprotocol.v1.ModuleInitParamsOuterClass.ModuleInitParamsOrBuilder
        public ByteString getParams() {
            return this.params_;
        }

        public static Builder newBuilder(ModuleInitParams r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static ModuleInitParams parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (ModuleInitParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static ModuleInitParams parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (ModuleInitParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static ModuleInitParams parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (ModuleInitParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static ModuleInitParams parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (ModuleInitParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static ModuleInitParams parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (ModuleInitParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static ModuleInitParams parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (ModuleInitParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static ModuleInitParams parseFrom(InputStream r3) throws IOException {
            return (ModuleInitParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static ModuleInitParams parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (ModuleInitParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static ModuleInitParams parseFrom(CodedInputStream r3) throws IOException {
            return (ModuleInitParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static ModuleInitParams parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (ModuleInitParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface ModuleInitParamsOrBuilder extends MessageLiteOrBuilder {
        String getClassName();

        ByteString getClassNameBytes();

        String getName();

        ByteString getNameBytes();

        ByteString getParams();
    }

    static {
    }

    private ModuleInitParamsOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
