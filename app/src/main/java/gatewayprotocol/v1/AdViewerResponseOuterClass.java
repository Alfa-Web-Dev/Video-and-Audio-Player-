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
public final class AdViewerResponseOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.AdViewerResponseOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81828a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81828a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81828a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81828a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81828a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81828a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81828a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81828a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class AdViewerResponse extends GeneratedMessageLite<AdViewerResponse, Builder> implements AdViewerResponseOrBuilder {
        private static final AdViewerResponse DEFAULT_INSTANCE = null;
        public static final int ERROR_FIELD_NUMBER = 3;
        private static volatile Parser<AdViewerResponse> PARSER = null;
        public static final int PAYLOAD_FIELD_NUMBER = 1;
        public static final int PAYLOAD_VERSION_FIELD_NUMBER = 2;
        private int bitField0_;
        private ErrorOuterClass.Error error_;
        private int payloadVersion_;
        private ByteString payload_;

        public static final class Builder extends GeneratedMessageLite.Builder<AdViewerResponse, Builder> implements AdViewerResponseOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearError() {
                copyOnWrite();
                AdViewerResponse.access$700((AdViewerResponse) this.instance);
                return this;
            }

            public Builder clearPayload() {
                copyOnWrite();
                AdViewerResponse.access$200((AdViewerResponse) this.instance);
                return this;
            }

            public Builder clearPayloadVersion() {
                copyOnWrite();
                AdViewerResponse.access$400((AdViewerResponse) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.AdViewerResponseOuterClass.AdViewerResponseOrBuilder
            public ErrorOuterClass.Error getError() {
                return ((AdViewerResponse) this.instance).getError();
            }

            @Override // gatewayprotocol.v1.AdViewerResponseOuterClass.AdViewerResponseOrBuilder
            public ByteString getPayload() {
                return ((AdViewerResponse) this.instance).getPayload();
            }

            @Override // gatewayprotocol.v1.AdViewerResponseOuterClass.AdViewerResponseOrBuilder
            public int getPayloadVersion() {
                return ((AdViewerResponse) this.instance).getPayloadVersion();
            }

            @Override // gatewayprotocol.v1.AdViewerResponseOuterClass.AdViewerResponseOrBuilder
            public boolean hasError() {
                return ((AdViewerResponse) this.instance).hasError();
            }

            public Builder mergeError(ErrorOuterClass.Error r3) {
                copyOnWrite();
                AdViewerResponse.access$600((AdViewerResponse) this.instance, r3);
                return this;
            }

            public Builder setError(ErrorOuterClass.Error r3) {
                copyOnWrite();
                AdViewerResponse.access$500((AdViewerResponse) this.instance, r3);
                return this;
            }

            public Builder setPayload(ByteString r3) {
                copyOnWrite();
                AdViewerResponse.access$100((AdViewerResponse) this.instance, r3);
                return this;
            }

            public Builder setPayloadVersion(int r3) {
                copyOnWrite();
                AdViewerResponse.access$300((AdViewerResponse) this.instance, r3);
                return this;
            }

            private Builder() {
                super(AdViewerResponse.access$000());
            }

            public Builder setError(ErrorOuterClass.Error.Builder r3) {
                copyOnWrite();
                AdViewerResponse.access$500((AdViewerResponse) this.instance, r3.build());
                return this;
            }
        }

        static {
            AdViewerResponse r3 = new AdViewerResponse();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(AdViewerResponse.class, r3);
        }

        private AdViewerResponse() {
            this.payload_ = ByteString.EMPTY;
        }

        static /* synthetic */ AdViewerResponse access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(AdViewerResponse r3, ByteString r4) {
            r3.setPayload(r4);
        }

        static /* synthetic */ void access$200(AdViewerResponse r3) {
            r3.clearPayload();
        }

        static /* synthetic */ void access$300(AdViewerResponse r3, int r4) {
            r3.setPayloadVersion(r4);
        }

        static /* synthetic */ void access$400(AdViewerResponse r3) {
            r3.clearPayloadVersion();
        }

        static /* synthetic */ void access$500(AdViewerResponse r3, ErrorOuterClass.Error r4) {
            r3.setError(r4);
        }

        static /* synthetic */ void access$600(AdViewerResponse r3, ErrorOuterClass.Error r4) {
            r3.mergeError(r4);
        }

        static /* synthetic */ void access$700(AdViewerResponse r3) {
            r3.clearError();
        }

        private void clearError() {
            this.error_ = null;
            this.bitField0_ &= -2;
        }

        private void clearPayload() {
            this.payload_ = getDefaultInstance().getPayload();
        }

        private void clearPayloadVersion() {
            this.payloadVersion_ = 0;
        }

        public static AdViewerResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeError(ErrorOuterClass.Error r3) {
            r3.getClass();
            ErrorOuterClass.Error r4 = this.error_;
            if (r4 != null) goto L5;
        L7:
            this.error_ = r3;
        L8:
            this.bitField0_ |= 1;
            return;
        L5:
            if (r4 == ErrorOuterClass.Error.getDefaultInstance()) goto L7;
            this.error_ = ErrorOuterClass.Error.newBuilder(this.error_).mergeFrom(r3).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AdViewerResponse parseDelimitedFrom(InputStream r3) throws IOException {
            return (AdViewerResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdViewerResponse parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (AdViewerResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<AdViewerResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setError(ErrorOuterClass.Error r3) {
            r3.getClass();
            this.error_ = r3;
            this.bitField0_ |= 1;
        }

        private void setPayload(ByteString r3) {
            r3.getClass();
            this.payload_ = r3;
        }

        private void setPayloadVersion(int r3) {
            this.payloadVersion_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81828a[r3.ordinal()]) {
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
            Parser<AdViewerResponse> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(AdViewerResponse.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(AdViewerResponse.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            AdViewerResponse r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002\u0004\u0003ဉ\u0000", new Object[]{"bitField0_", "payload_", "payloadVersion_", "error_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new AdViewerResponse();
        }

        @Override // gatewayprotocol.v1.AdViewerResponseOuterClass.AdViewerResponseOrBuilder
        public ErrorOuterClass.Error getError() {
            ErrorOuterClass.Error r3 = this.error_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return ErrorOuterClass.Error.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.AdViewerResponseOuterClass.AdViewerResponseOrBuilder
        public ByteString getPayload() {
            return this.payload_;
        }

        @Override // gatewayprotocol.v1.AdViewerResponseOuterClass.AdViewerResponseOrBuilder
        public int getPayloadVersion() {
            return this.payloadVersion_;
        }

        @Override // gatewayprotocol.v1.AdViewerResponseOuterClass.AdViewerResponseOrBuilder
        public boolean hasError() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public static Builder newBuilder(AdViewerResponse r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static AdViewerResponse parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdViewerResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdViewerResponse parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdViewerResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdViewerResponse parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (AdViewerResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdViewerResponse parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdViewerResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdViewerResponse parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (AdViewerResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdViewerResponse parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdViewerResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdViewerResponse parseFrom(InputStream r3) throws IOException {
            return (AdViewerResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdViewerResponse parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdViewerResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdViewerResponse parseFrom(CodedInputStream r3) throws IOException {
            return (AdViewerResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdViewerResponse parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdViewerResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface AdViewerResponseOrBuilder extends MessageLiteOrBuilder {
        ErrorOuterClass.Error getError();

        ByteString getPayload();

        int getPayloadVersion();

        boolean hasError();
    }

    static {
    }

    private AdViewerResponseOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
