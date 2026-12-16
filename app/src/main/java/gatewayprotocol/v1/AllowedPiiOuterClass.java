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
public final class AllowedPiiOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.AllowedPiiOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81829a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81829a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81829a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81829a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81829a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81829a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81829a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81829a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class AllowedPii extends GeneratedMessageLite<AllowedPii, Builder> implements AllowedPiiOrBuilder {
        public static final int APPSET_ID_FIELD_NUMBER = 4;
        private static final AllowedPii DEFAULT_INSTANCE = null;
        public static final int FID_FIELD_NUMBER = 3;
        public static final int IDFA_FIELD_NUMBER = 1;
        public static final int IDFV_FIELD_NUMBER = 2;
        private static volatile Parser<AllowedPii> PARSER;
        private boolean appsetId_;
        private boolean fid_;
        private boolean idfa_;
        private boolean idfv_;

        public static final class Builder extends GeneratedMessageLite.Builder<AllowedPii, Builder> implements AllowedPiiOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearAppsetId() {
                copyOnWrite();
                AllowedPii.access$800((AllowedPii) this.instance);
                return this;
            }

            public Builder clearFid() {
                copyOnWrite();
                AllowedPii.access$600((AllowedPii) this.instance);
                return this;
            }

            public Builder clearIdfa() {
                copyOnWrite();
                AllowedPii.access$200((AllowedPii) this.instance);
                return this;
            }

            public Builder clearIdfv() {
                copyOnWrite();
                AllowedPii.access$400((AllowedPii) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.AllowedPiiOuterClass.AllowedPiiOrBuilder
            public boolean getAppsetId() {
                return ((AllowedPii) this.instance).getAppsetId();
            }

            @Override // gatewayprotocol.v1.AllowedPiiOuterClass.AllowedPiiOrBuilder
            public boolean getFid() {
                return ((AllowedPii) this.instance).getFid();
            }

            @Override // gatewayprotocol.v1.AllowedPiiOuterClass.AllowedPiiOrBuilder
            public boolean getIdfa() {
                return ((AllowedPii) this.instance).getIdfa();
            }

            @Override // gatewayprotocol.v1.AllowedPiiOuterClass.AllowedPiiOrBuilder
            public boolean getIdfv() {
                return ((AllowedPii) this.instance).getIdfv();
            }

            public Builder setAppsetId(boolean r3) {
                copyOnWrite();
                AllowedPii.access$700((AllowedPii) this.instance, r3);
                return this;
            }

            public Builder setFid(boolean r3) {
                copyOnWrite();
                AllowedPii.access$500((AllowedPii) this.instance, r3);
                return this;
            }

            public Builder setIdfa(boolean r3) {
                copyOnWrite();
                AllowedPii.access$100((AllowedPii) this.instance, r3);
                return this;
            }

            public Builder setIdfv(boolean r3) {
                copyOnWrite();
                AllowedPii.access$300((AllowedPii) this.instance, r3);
                return this;
            }

            private Builder() {
                super(AllowedPii.access$000());
            }
        }

        static {
            AllowedPii r3 = new AllowedPii();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(AllowedPii.class, r3);
        }

        private AllowedPii() {
        }

        static /* synthetic */ AllowedPii access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(AllowedPii r3, boolean r4) {
            r3.setIdfa(r4);
        }

        static /* synthetic */ void access$200(AllowedPii r3) {
            r3.clearIdfa();
        }

        static /* synthetic */ void access$300(AllowedPii r3, boolean r4) {
            r3.setIdfv(r4);
        }

        static /* synthetic */ void access$400(AllowedPii r3) {
            r3.clearIdfv();
        }

        static /* synthetic */ void access$500(AllowedPii r3, boolean r4) {
            r3.setFid(r4);
        }

        static /* synthetic */ void access$600(AllowedPii r3) {
            r3.clearFid();
        }

        static /* synthetic */ void access$700(AllowedPii r3, boolean r4) {
            r3.setAppsetId(r4);
        }

        static /* synthetic */ void access$800(AllowedPii r3) {
            r3.clearAppsetId();
        }

        private void clearAppsetId() {
            this.appsetId_ = false;
        }

        private void clearFid() {
            this.fid_ = false;
        }

        private void clearIdfa() {
            this.idfa_ = false;
        }

        private void clearIdfv() {
            this.idfv_ = false;
        }

        public static AllowedPii getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AllowedPii parseDelimitedFrom(InputStream r3) throws IOException {
            return (AllowedPii) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static AllowedPii parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (AllowedPii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<AllowedPii> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAppsetId(boolean r3) {
            this.appsetId_ = r3;
        }

        private void setFid(boolean r3) {
            this.fid_ = r3;
        }

        private void setIdfa(boolean r3) {
            this.idfa_ = r3;
        }

        private void setIdfv(boolean r3) {
            this.idfv_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81829a[r3.ordinal()]) {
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
            Parser<AllowedPii> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(AllowedPii.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(AllowedPii.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            AllowedPii r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007\u0004\u0007", new Object[]{"idfa_", "idfv_", "fid_", "appsetId_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new AllowedPii();
        }

        @Override // gatewayprotocol.v1.AllowedPiiOuterClass.AllowedPiiOrBuilder
        public boolean getAppsetId() {
            return this.appsetId_;
        }

        @Override // gatewayprotocol.v1.AllowedPiiOuterClass.AllowedPiiOrBuilder
        public boolean getFid() {
            return this.fid_;
        }

        @Override // gatewayprotocol.v1.AllowedPiiOuterClass.AllowedPiiOrBuilder
        public boolean getIdfa() {
            return this.idfa_;
        }

        @Override // gatewayprotocol.v1.AllowedPiiOuterClass.AllowedPiiOrBuilder
        public boolean getIdfv() {
            return this.idfv_;
        }

        public static Builder newBuilder(AllowedPii r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static AllowedPii parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AllowedPii) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AllowedPii parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AllowedPii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AllowedPii parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (AllowedPii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AllowedPii parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AllowedPii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AllowedPii parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (AllowedPii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AllowedPii parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AllowedPii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AllowedPii parseFrom(InputStream r3) throws IOException {
            return (AllowedPii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AllowedPii parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AllowedPii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AllowedPii parseFrom(CodedInputStream r3) throws IOException {
            return (AllowedPii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AllowedPii parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AllowedPii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface AllowedPiiOrBuilder extends MessageLiteOrBuilder {
        boolean getAppsetId();

        boolean getFid();

        boolean getIdfa();

        boolean getIdfv();
    }

    static {
    }

    private AllowedPiiOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
