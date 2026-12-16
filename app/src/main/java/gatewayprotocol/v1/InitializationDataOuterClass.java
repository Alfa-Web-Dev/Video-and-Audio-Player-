package gatewayprotocol.v1;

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
public final class InitializationDataOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.InitializationDataOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81856a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81856a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81856a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81856a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81856a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81856a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81856a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81856a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class InitializationData extends GeneratedMessageLite<InitializationData, Builder> implements InitializationDataOrBuilder {
        private static final InitializationData DEFAULT_INSTANCE = null;
        public static final int INITIALIZATION_REQUEST_FIELD_NUMBER = 1;
        private static volatile Parser<InitializationData> PARSER = null;
        public static final int SHARED_DATA_FIELD_NUMBER = 2;
        private int bitField0_;
        private InitializationRequestOuterClass.InitializationRequest initializationRequest_;
        private UniversalRequestOuterClass.UniversalRequest.SharedData sharedData_;

        public static final class Builder extends GeneratedMessageLite.Builder<InitializationData, Builder> implements InitializationDataOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearInitializationRequest() {
                copyOnWrite();
                InitializationData.access$300((InitializationData) this.instance);
                return this;
            }

            public Builder clearSharedData() {
                copyOnWrite();
                InitializationData.access$600((InitializationData) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.InitializationDataOuterClass.InitializationDataOrBuilder
            public InitializationRequestOuterClass.InitializationRequest getInitializationRequest() {
                return ((InitializationData) this.instance).getInitializationRequest();
            }

            @Override // gatewayprotocol.v1.InitializationDataOuterClass.InitializationDataOrBuilder
            public UniversalRequestOuterClass.UniversalRequest.SharedData getSharedData() {
                return ((InitializationData) this.instance).getSharedData();
            }

            @Override // gatewayprotocol.v1.InitializationDataOuterClass.InitializationDataOrBuilder
            public boolean hasInitializationRequest() {
                return ((InitializationData) this.instance).hasInitializationRequest();
            }

            @Override // gatewayprotocol.v1.InitializationDataOuterClass.InitializationDataOrBuilder
            public boolean hasSharedData() {
                return ((InitializationData) this.instance).hasSharedData();
            }

            public Builder mergeInitializationRequest(InitializationRequestOuterClass.InitializationRequest r3) {
                copyOnWrite();
                InitializationData.access$200((InitializationData) this.instance, r3);
                return this;
            }

            public Builder mergeSharedData(UniversalRequestOuterClass.UniversalRequest.SharedData r3) {
                copyOnWrite();
                InitializationData.access$500((InitializationData) this.instance, r3);
                return this;
            }

            public Builder setInitializationRequest(InitializationRequestOuterClass.InitializationRequest r3) {
                copyOnWrite();
                InitializationData.access$100((InitializationData) this.instance, r3);
                return this;
            }

            public Builder setSharedData(UniversalRequestOuterClass.UniversalRequest.SharedData r3) {
                copyOnWrite();
                InitializationData.access$400((InitializationData) this.instance, r3);
                return this;
            }

            private Builder() {
                super(InitializationData.access$000());
            }

            public Builder setInitializationRequest(InitializationRequestOuterClass.InitializationRequest.Builder r3) {
                copyOnWrite();
                InitializationData.access$100((InitializationData) this.instance, r3.build());
                return this;
            }

            public Builder setSharedData(UniversalRequestOuterClass.UniversalRequest.SharedData.Builder r3) {
                copyOnWrite();
                InitializationData.access$400((InitializationData) this.instance, r3.build());
                return this;
            }
        }

        static {
            InitializationData r3 = new InitializationData();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(InitializationData.class, r3);
        }

        private InitializationData() {
        }

        static /* synthetic */ InitializationData access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(InitializationData r3, InitializationRequestOuterClass.InitializationRequest r4) {
            r3.setInitializationRequest(r4);
        }

        static /* synthetic */ void access$200(InitializationData r3, InitializationRequestOuterClass.InitializationRequest r4) {
            r3.mergeInitializationRequest(r4);
        }

        static /* synthetic */ void access$300(InitializationData r3) {
            r3.clearInitializationRequest();
        }

        static /* synthetic */ void access$400(InitializationData r3, UniversalRequestOuterClass.UniversalRequest.SharedData r4) {
            r3.setSharedData(r4);
        }

        static /* synthetic */ void access$500(InitializationData r3, UniversalRequestOuterClass.UniversalRequest.SharedData r4) {
            r3.mergeSharedData(r4);
        }

        static /* synthetic */ void access$600(InitializationData r3) {
            r3.clearSharedData();
        }

        private void clearInitializationRequest() {
            this.initializationRequest_ = null;
            this.bitField0_ &= -2;
        }

        private void clearSharedData() {
            this.sharedData_ = null;
            this.bitField0_ &= -3;
        }

        public static InitializationData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeInitializationRequest(InitializationRequestOuterClass.InitializationRequest r3) {
            r3.getClass();
            InitializationRequestOuterClass.InitializationRequest r4 = this.initializationRequest_;
            if (r4 != null) goto L5;
        L7:
            this.initializationRequest_ = r3;
        L8:
            this.bitField0_ |= 1;
            return;
        L5:
            if (r4 == InitializationRequestOuterClass.InitializationRequest.getDefaultInstance()) goto L7;
            this.initializationRequest_ = InitializationRequestOuterClass.InitializationRequest.newBuilder(this.initializationRequest_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeSharedData(UniversalRequestOuterClass.UniversalRequest.SharedData r3) {
            r3.getClass();
            UniversalRequestOuterClass.UniversalRequest.SharedData r4 = this.sharedData_;
            if (r4 != null) goto L5;
        L7:
            this.sharedData_ = r3;
        L8:
            this.bitField0_ |= 2;
            return;
        L5:
            if (r4 == UniversalRequestOuterClass.UniversalRequest.SharedData.getDefaultInstance()) goto L7;
            this.sharedData_ = UniversalRequestOuterClass.UniversalRequest.SharedData.newBuilder(this.sharedData_).mergeFrom(r3).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static InitializationData parseDelimitedFrom(InputStream r3) throws IOException {
            return (InitializationData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationData parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (InitializationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<InitializationData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setInitializationRequest(InitializationRequestOuterClass.InitializationRequest r3) {
            r3.getClass();
            this.initializationRequest_ = r3;
            this.bitField0_ |= 1;
        }

        private void setSharedData(UniversalRequestOuterClass.UniversalRequest.SharedData r3) {
            r3.getClass();
            this.sharedData_ = r3;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81856a[r3.ordinal()]) {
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
            Parser<InitializationData> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(InitializationData.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(InitializationData.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            InitializationData r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "initializationRequest_", "sharedData_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new InitializationData();
        }

        @Override // gatewayprotocol.v1.InitializationDataOuterClass.InitializationDataOrBuilder
        public InitializationRequestOuterClass.InitializationRequest getInitializationRequest() {
            InitializationRequestOuterClass.InitializationRequest r3 = this.initializationRequest_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return InitializationRequestOuterClass.InitializationRequest.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.InitializationDataOuterClass.InitializationDataOrBuilder
        public UniversalRequestOuterClass.UniversalRequest.SharedData getSharedData() {
            UniversalRequestOuterClass.UniversalRequest.SharedData r3 = this.sharedData_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return UniversalRequestOuterClass.UniversalRequest.SharedData.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.InitializationDataOuterClass.InitializationDataOrBuilder
        public boolean hasInitializationRequest() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationDataOuterClass.InitializationDataOrBuilder
        public boolean hasSharedData() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public static Builder newBuilder(InitializationData r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static InitializationData parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InitializationData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationData parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InitializationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationData parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (InitializationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationData parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InitializationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationData parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (InitializationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationData parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InitializationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationData parseFrom(InputStream r3) throws IOException {
            return (InitializationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationData parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InitializationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationData parseFrom(CodedInputStream r3) throws IOException {
            return (InitializationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationData parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InitializationData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface InitializationDataOrBuilder extends MessageLiteOrBuilder {
        InitializationRequestOuterClass.InitializationRequest getInitializationRequest();

        UniversalRequestOuterClass.UniversalRequest.SharedData getSharedData();

        boolean hasInitializationRequest();

        boolean hasSharedData();
    }

    static {
    }

    private InitializationDataOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
