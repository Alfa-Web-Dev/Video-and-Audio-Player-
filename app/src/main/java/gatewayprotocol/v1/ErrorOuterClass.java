package gatewayprotocol.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public final class ErrorOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.ErrorOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81849a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81849a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81849a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81849a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81849a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81849a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81849a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81849a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class Error extends GeneratedMessageLite<Error, Builder> implements ErrorOrBuilder {
        private static final Error DEFAULT_INSTANCE = null;
        public static final int ERROR_CODE_FIELD_NUMBER = 3;
        public static final int ERROR_TEXT_FIELD_NUMBER = 2;
        public static final int ERROR_TOKEN_FIELD_NUMBER = 4;
        private static volatile Parser<Error> PARSER;
        private int errorCode_;
        private String errorText_;
        private ByteString errorToken_;

        public static final class Builder extends GeneratedMessageLite.Builder<Error, Builder> implements ErrorOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearErrorCode() {
                copyOnWrite();
                Error.access$600((Error) this.instance);
                return this;
            }

            public Builder clearErrorText() {
                copyOnWrite();
                Error.access$200((Error) this.instance);
                return this;
            }

            public Builder clearErrorToken() {
                copyOnWrite();
                Error.access$800((Error) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.ErrorOuterClass.ErrorOrBuilder
            public PublicErrorCode getErrorCode() {
                return ((Error) this.instance).getErrorCode();
            }

            @Override // gatewayprotocol.v1.ErrorOuterClass.ErrorOrBuilder
            public int getErrorCodeValue() {
                return ((Error) this.instance).getErrorCodeValue();
            }

            @Override // gatewayprotocol.v1.ErrorOuterClass.ErrorOrBuilder
            public String getErrorText() {
                return ((Error) this.instance).getErrorText();
            }

            @Override // gatewayprotocol.v1.ErrorOuterClass.ErrorOrBuilder
            public ByteString getErrorTextBytes() {
                return ((Error) this.instance).getErrorTextBytes();
            }

            @Override // gatewayprotocol.v1.ErrorOuterClass.ErrorOrBuilder
            public ByteString getErrorToken() {
                return ((Error) this.instance).getErrorToken();
            }

            public Builder setErrorCode(PublicErrorCode r3) {
                copyOnWrite();
                Error.access$500((Error) this.instance, r3);
                return this;
            }

            public Builder setErrorCodeValue(int r3) {
                copyOnWrite();
                Error.access$400((Error) this.instance, r3);
                return this;
            }

            public Builder setErrorText(String r3) {
                copyOnWrite();
                Error.access$100((Error) this.instance, r3);
                return this;
            }

            public Builder setErrorTextBytes(ByteString r3) {
                copyOnWrite();
                Error.access$300((Error) this.instance, r3);
                return this;
            }

            public Builder setErrorToken(ByteString r3) {
                copyOnWrite();
                Error.access$700((Error) this.instance, r3);
                return this;
            }

            private Builder() {
                super(Error.access$000());
            }
        }

        static {
            Error r3 = new Error();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(Error.class, r3);
        }

        private Error() {
            this.errorText_ = "";
            this.errorToken_ = ByteString.EMPTY;
        }

        static /* synthetic */ Error access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(Error r3, String r4) {
            r3.setErrorText(r4);
        }

        static /* synthetic */ void access$200(Error r3) {
            r3.clearErrorText();
        }

        static /* synthetic */ void access$300(Error r3, ByteString r4) {
            r3.setErrorTextBytes(r4);
        }

        static /* synthetic */ void access$400(Error r3, int r4) {
            r3.setErrorCodeValue(r4);
        }

        static /* synthetic */ void access$500(Error r3, PublicErrorCode r4) {
            r3.setErrorCode(r4);
        }

        static /* synthetic */ void access$600(Error r3) {
            r3.clearErrorCode();
        }

        static /* synthetic */ void access$700(Error r3, ByteString r4) {
            r3.setErrorToken(r4);
        }

        static /* synthetic */ void access$800(Error r3) {
            r3.clearErrorToken();
        }

        private void clearErrorCode() {
            this.errorCode_ = 0;
        }

        private void clearErrorText() {
            this.errorText_ = getDefaultInstance().getErrorText();
        }

        private void clearErrorToken() {
            this.errorToken_ = getDefaultInstance().getErrorToken();
        }

        public static Error getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Error parseDelimitedFrom(InputStream r3) throws IOException {
            return (Error) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static Error parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<Error> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setErrorCode(PublicErrorCode r3) {
            this.errorCode_ = r3.getNumber();
        }

        private void setErrorCodeValue(int r3) {
            this.errorCode_ = r3;
        }

        private void setErrorText(String r3) {
            r3.getClass();
            this.errorText_ = r3;
        }

        private void setErrorTextBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.errorText_ = r3.toStringUtf8();
        }

        private void setErrorToken(ByteString r3) {
            r3.getClass();
            this.errorToken_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81849a[r3.ordinal()]) {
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
            Parser<Error> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(Error.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(Error.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            Error r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0003\u0000\u0000\u0002\u0004\u0003\u0000\u0000\u0000\u0002Ȉ\u0003\f\u0004\n", new Object[]{"errorText_", "errorCode_", "errorToken_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new Error();
        }

        @Override // gatewayprotocol.v1.ErrorOuterClass.ErrorOrBuilder
        public PublicErrorCode getErrorCode() {
            PublicErrorCode r3 = PublicErrorCode.forNumber(this.errorCode_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return PublicErrorCode.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.ErrorOuterClass.ErrorOrBuilder
        public int getErrorCodeValue() {
            return this.errorCode_;
        }

        @Override // gatewayprotocol.v1.ErrorOuterClass.ErrorOrBuilder
        public String getErrorText() {
            return this.errorText_;
        }

        @Override // gatewayprotocol.v1.ErrorOuterClass.ErrorOrBuilder
        public ByteString getErrorTextBytes() {
            return ByteString.copyFromUtf8(this.errorText_);
        }

        @Override // gatewayprotocol.v1.ErrorOuterClass.ErrorOrBuilder
        public ByteString getErrorToken() {
            return this.errorToken_;
        }

        public static Builder newBuilder(Error r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static Error parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Error) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Error parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Error parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Error parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Error parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Error parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Error parseFrom(InputStream r3) throws IOException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Error parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Error parseFrom(CodedInputStream r3) throws IOException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Error parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface ErrorOrBuilder extends MessageLiteOrBuilder {
        PublicErrorCode getErrorCode();

        int getErrorCodeValue();

        String getErrorText();

        ByteString getErrorTextBytes();

        ByteString getErrorToken();
    }

    public static final enum PublicErrorCode extends Enum<PublicErrorCode> implements Internal.EnumLite {
        private static final /* synthetic */ PublicErrorCode[] $VALUES = null;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_INIT_FILE_SYSTEM = null;
        public static final int PUBLIC_ERROR_CODE_INIT_FILE_SYSTEM_VALUE = 52006;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_INIT_INTERNAL_SYSTEM = null;
        public static final int PUBLIC_ERROR_CODE_INIT_INTERNAL_SYSTEM_VALUE = 52004;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_INIT_MISMATCHED_PLATFORM = null;
        public static final int PUBLIC_ERROR_CODE_INIT_MISMATCHED_PLATFORM_VALUE = 52002;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_INIT_NETWORK = null;
        public static final int PUBLIC_ERROR_CODE_INIT_NETWORK_VALUE = 52005;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_INIT_NOT_FOUND = null;
        public static final int PUBLIC_ERROR_CODE_INIT_NOT_FOUND_VALUE = 52001;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_INIT_PROTO = null;
        public static final int PUBLIC_ERROR_CODE_INIT_PROTO_VALUE = 52003;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_INIT_UNKNOWN = null;
        public static final int PUBLIC_ERROR_CODE_INIT_UNKNOWN_VALUE = 52000;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_LOAD_ADVIEWER = null;
        public static final int PUBLIC_ERROR_CODE_LOAD_ADVIEWER_VALUE = 52107;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM = null;
        public static final int PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM_VALUE = 52106;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_LOAD_NETWORK = null;
        public static final int PUBLIC_ERROR_CODE_LOAD_NETWORK_VALUE = 52105;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED = null;
        public static final int PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED_VALUE = 52101;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_LOAD_NO_FILL = null;
        public static final int PUBLIC_ERROR_CODE_LOAD_NO_FILL_VALUE = 52100;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_LOAD_PLACEMENT_NOT_FOUND = null;
        public static final int PUBLIC_ERROR_CODE_LOAD_PLACEMENT_NOT_FOUND_VALUE = 52102;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_LOAD_PROTO = null;
        public static final int PUBLIC_ERROR_CODE_LOAD_PROTO_VALUE = 52103;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_LOAD_UNSUPPORTED_PLACEMENT = null;
        public static final int PUBLIC_ERROR_CODE_LOAD_UNSUPPORTED_PLACEMENT_VALUE = 52104;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN = null;
        public static final int PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN_VALUE = 52201;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_SHOW_EXPIRED = null;
        public static final int PUBLIC_ERROR_CODE_SHOW_EXPIRED_VALUE = 52200;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_SHOW_INTERNAL = null;
        public static final int PUBLIC_ERROR_CODE_SHOW_INTERNAL_VALUE = 52202;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_TIMEOUT = null;
        public static final int PUBLIC_ERROR_CODE_TIMEOUT_VALUE = 2;
        public static final PublicErrorCode PUBLIC_ERROR_CODE_UNSPECIFIED = null;
        public static final int PUBLIC_ERROR_CODE_UNSPECIFIED_VALUE = 0;
        public static final PublicErrorCode UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<PublicErrorCode> internalValueMap = null;
        private final int value;

        private static final class PublicErrorCodeVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81850a = null;

            static {
                f81850a = new PublicErrorCodeVerifier();
            }

            private PublicErrorCodeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (PublicErrorCode.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ PublicErrorCode[] $values() {
            return new PublicErrorCode[]{PUBLIC_ERROR_CODE_UNSPECIFIED, PUBLIC_ERROR_CODE_TIMEOUT, PUBLIC_ERROR_CODE_INIT_UNKNOWN, PUBLIC_ERROR_CODE_INIT_NOT_FOUND, PUBLIC_ERROR_CODE_INIT_MISMATCHED_PLATFORM, PUBLIC_ERROR_CODE_INIT_PROTO, PUBLIC_ERROR_CODE_INIT_INTERNAL_SYSTEM, PUBLIC_ERROR_CODE_INIT_NETWORK, PUBLIC_ERROR_CODE_INIT_FILE_SYSTEM, PUBLIC_ERROR_CODE_LOAD_NO_FILL, PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED, PUBLIC_ERROR_CODE_LOAD_PLACEMENT_NOT_FOUND, PUBLIC_ERROR_CODE_LOAD_PROTO, PUBLIC_ERROR_CODE_LOAD_UNSUPPORTED_PLACEMENT, PUBLIC_ERROR_CODE_LOAD_NETWORK, PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM, PUBLIC_ERROR_CODE_LOAD_ADVIEWER, PUBLIC_ERROR_CODE_SHOW_EXPIRED, PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN, PUBLIC_ERROR_CODE_SHOW_INTERNAL, UNRECOGNIZED};
        }

        static {
            PUBLIC_ERROR_CODE_UNSPECIFIED = new PublicErrorCode("PUBLIC_ERROR_CODE_UNSPECIFIED", 0, 0);
            PUBLIC_ERROR_CODE_TIMEOUT = new PublicErrorCode("PUBLIC_ERROR_CODE_TIMEOUT", 1, 2);
            PUBLIC_ERROR_CODE_INIT_UNKNOWN = new PublicErrorCode("PUBLIC_ERROR_CODE_INIT_UNKNOWN", 2, PUBLIC_ERROR_CODE_INIT_UNKNOWN_VALUE);
            PUBLIC_ERROR_CODE_INIT_NOT_FOUND = new PublicErrorCode("PUBLIC_ERROR_CODE_INIT_NOT_FOUND", 3, PUBLIC_ERROR_CODE_INIT_NOT_FOUND_VALUE);
            PUBLIC_ERROR_CODE_INIT_MISMATCHED_PLATFORM = new PublicErrorCode("PUBLIC_ERROR_CODE_INIT_MISMATCHED_PLATFORM", 4, PUBLIC_ERROR_CODE_INIT_MISMATCHED_PLATFORM_VALUE);
            PUBLIC_ERROR_CODE_INIT_PROTO = new PublicErrorCode("PUBLIC_ERROR_CODE_INIT_PROTO", 5, PUBLIC_ERROR_CODE_INIT_PROTO_VALUE);
            PUBLIC_ERROR_CODE_INIT_INTERNAL_SYSTEM = new PublicErrorCode("PUBLIC_ERROR_CODE_INIT_INTERNAL_SYSTEM", 6, PUBLIC_ERROR_CODE_INIT_INTERNAL_SYSTEM_VALUE);
            PUBLIC_ERROR_CODE_INIT_NETWORK = new PublicErrorCode("PUBLIC_ERROR_CODE_INIT_NETWORK", 7, PUBLIC_ERROR_CODE_INIT_NETWORK_VALUE);
            PUBLIC_ERROR_CODE_INIT_FILE_SYSTEM = new PublicErrorCode("PUBLIC_ERROR_CODE_INIT_FILE_SYSTEM", 8, PUBLIC_ERROR_CODE_INIT_FILE_SYSTEM_VALUE);
            PUBLIC_ERROR_CODE_LOAD_NO_FILL = new PublicErrorCode("PUBLIC_ERROR_CODE_LOAD_NO_FILL", 9, PUBLIC_ERROR_CODE_LOAD_NO_FILL_VALUE);
            PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED = new PublicErrorCode("PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED", 10, PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED_VALUE);
            PUBLIC_ERROR_CODE_LOAD_PLACEMENT_NOT_FOUND = new PublicErrorCode("PUBLIC_ERROR_CODE_LOAD_PLACEMENT_NOT_FOUND", 11, PUBLIC_ERROR_CODE_LOAD_PLACEMENT_NOT_FOUND_VALUE);
            PUBLIC_ERROR_CODE_LOAD_PROTO = new PublicErrorCode("PUBLIC_ERROR_CODE_LOAD_PROTO", 12, PUBLIC_ERROR_CODE_LOAD_PROTO_VALUE);
            PUBLIC_ERROR_CODE_LOAD_UNSUPPORTED_PLACEMENT = new PublicErrorCode("PUBLIC_ERROR_CODE_LOAD_UNSUPPORTED_PLACEMENT", 13, PUBLIC_ERROR_CODE_LOAD_UNSUPPORTED_PLACEMENT_VALUE);
            PUBLIC_ERROR_CODE_LOAD_NETWORK = new PublicErrorCode("PUBLIC_ERROR_CODE_LOAD_NETWORK", 14, PUBLIC_ERROR_CODE_LOAD_NETWORK_VALUE);
            PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM = new PublicErrorCode("PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM", 15, PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM_VALUE);
            PUBLIC_ERROR_CODE_LOAD_ADVIEWER = new PublicErrorCode("PUBLIC_ERROR_CODE_LOAD_ADVIEWER", 16, PUBLIC_ERROR_CODE_LOAD_ADVIEWER_VALUE);
            PUBLIC_ERROR_CODE_SHOW_EXPIRED = new PublicErrorCode("PUBLIC_ERROR_CODE_SHOW_EXPIRED", 17, PUBLIC_ERROR_CODE_SHOW_EXPIRED_VALUE);
            PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN = new PublicErrorCode("PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN", 18, PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN_VALUE);
            PUBLIC_ERROR_CODE_SHOW_INTERNAL = new PublicErrorCode("PUBLIC_ERROR_CODE_SHOW_INTERNAL", 19, PUBLIC_ERROR_CODE_SHOW_INTERNAL_VALUE);
            UNRECOGNIZED = new PublicErrorCode("UNRECOGNIZED", 20, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private PublicErrorCode(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static PublicErrorCode forNumber(int r3) {
            if (r3 == 0) goto L49;
            if (r3 == 2) goto L47;
            switch(r3) {
                case 52000: goto L45;
                case 52001: goto L43;
                case 52002: goto L41;
                case 52003: goto L39;
                case 52004: goto L37;
                case 52005: goto L35;
                case 52006: goto L33;
                default: goto L6;
            };
        L6:
            switch(r3) {
                case 52100: goto L31;
                case 52101: goto L29;
                case 52102: goto L27;
                case 52103: goto L25;
                case 52104: goto L23;
                case 52105: goto L21;
                case 52106: goto L19;
                case 52107: goto L17;
                default: goto L7;
            };
        L7:
            switch(r3) {
                case 52200: goto L15;
                case 52201: goto L13;
                case 52202: goto L11;
                default: goto L8;
            };
        L8:
            return null;
        L11:
            return PUBLIC_ERROR_CODE_SHOW_INTERNAL;
        L13:
            return PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN;
        L15:
            return PUBLIC_ERROR_CODE_SHOW_EXPIRED;
        L17:
            return PUBLIC_ERROR_CODE_LOAD_ADVIEWER;
        L19:
            return PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM;
        L21:
            return PUBLIC_ERROR_CODE_LOAD_NETWORK;
        L23:
            return PUBLIC_ERROR_CODE_LOAD_UNSUPPORTED_PLACEMENT;
        L25:
            return PUBLIC_ERROR_CODE_LOAD_PROTO;
        L27:
            return PUBLIC_ERROR_CODE_LOAD_PLACEMENT_NOT_FOUND;
        L29:
            return PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED;
        L31:
            return PUBLIC_ERROR_CODE_LOAD_NO_FILL;
        L33:
            return PUBLIC_ERROR_CODE_INIT_FILE_SYSTEM;
        L35:
            return PUBLIC_ERROR_CODE_INIT_NETWORK;
        L37:
            return PUBLIC_ERROR_CODE_INIT_INTERNAL_SYSTEM;
        L39:
            return PUBLIC_ERROR_CODE_INIT_PROTO;
        L41:
            return PUBLIC_ERROR_CODE_INIT_MISMATCHED_PLATFORM;
        L43:
            return PUBLIC_ERROR_CODE_INIT_NOT_FOUND;
        L45:
            return PUBLIC_ERROR_CODE_INIT_UNKNOWN;
        L47:
            return PUBLIC_ERROR_CODE_TIMEOUT;
        L49:
            return PUBLIC_ERROR_CODE_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<PublicErrorCode> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return PublicErrorCodeVerifier.f81850a;
        }

        public static PublicErrorCode valueOf(String r3) {
            return (PublicErrorCode) Enum.valueOf(PublicErrorCode.class, r3);
        }

        public static PublicErrorCode[] values() {
            return (PublicErrorCode[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static PublicErrorCode valueOf(int r3) {
            return forNumber(r3);
        }
    }

    static {
    }

    private ErrorOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
