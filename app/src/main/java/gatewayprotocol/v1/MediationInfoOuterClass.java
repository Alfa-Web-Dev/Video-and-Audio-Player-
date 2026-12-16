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
public final class MediationInfoOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.MediationInfoOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81864a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81864a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81864a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81864a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81864a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81864a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81864a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81864a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class MediationInfo extends GeneratedMessageLite<MediationInfo, Builder> implements MediationInfoOrBuilder {
        public static final int ADAPTER_VERSION_FIELD_NUMBER = 4;
        public static final int CUSTOM_NAME_FIELD_NUMBER = 2;
        private static final MediationInfo DEFAULT_INSTANCE = null;
        private static volatile Parser<MediationInfo> PARSER = null;
        public static final int PROVIDER_FIELD_NUMBER = 1;
        public static final int VERSION_FIELD_NUMBER = 3;
        private String adapterVersion_;
        private int bitField0_;
        private String customName_;
        private int provider_;
        private String version_;

        public static final class Builder extends GeneratedMessageLite.Builder<MediationInfo, Builder> implements MediationInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearAdapterVersion() {
                copyOnWrite();
                MediationInfo.access$1100((MediationInfo) this.instance);
                return this;
            }

            public Builder clearCustomName() {
                copyOnWrite();
                MediationInfo.access$500((MediationInfo) this.instance);
                return this;
            }

            public Builder clearProvider() {
                copyOnWrite();
                MediationInfo.access$300((MediationInfo) this.instance);
                return this;
            }

            public Builder clearVersion() {
                copyOnWrite();
                MediationInfo.access$800((MediationInfo) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
            public String getAdapterVersion() {
                return ((MediationInfo) this.instance).getAdapterVersion();
            }

            @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
            public ByteString getAdapterVersionBytes() {
                return ((MediationInfo) this.instance).getAdapterVersionBytes();
            }

            @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
            public String getCustomName() {
                return ((MediationInfo) this.instance).getCustomName();
            }

            @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
            public ByteString getCustomNameBytes() {
                return ((MediationInfo) this.instance).getCustomNameBytes();
            }

            @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
            public ClientInfoOuterClass.MediationProvider getProvider() {
                return ((MediationInfo) this.instance).getProvider();
            }

            @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
            public int getProviderValue() {
                return ((MediationInfo) this.instance).getProviderValue();
            }

            @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
            public String getVersion() {
                return ((MediationInfo) this.instance).getVersion();
            }

            @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
            public ByteString getVersionBytes() {
                return ((MediationInfo) this.instance).getVersionBytes();
            }

            @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
            public boolean hasAdapterVersion() {
                return ((MediationInfo) this.instance).hasAdapterVersion();
            }

            @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
            public boolean hasCustomName() {
                return ((MediationInfo) this.instance).hasCustomName();
            }

            @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
            public boolean hasVersion() {
                return ((MediationInfo) this.instance).hasVersion();
            }

            public Builder setAdapterVersion(String r3) {
                copyOnWrite();
                MediationInfo.access$1000((MediationInfo) this.instance, r3);
                return this;
            }

            public Builder setAdapterVersionBytes(ByteString r3) {
                copyOnWrite();
                MediationInfo.access$1200((MediationInfo) this.instance, r3);
                return this;
            }

            public Builder setCustomName(String r3) {
                copyOnWrite();
                MediationInfo.access$400((MediationInfo) this.instance, r3);
                return this;
            }

            public Builder setCustomNameBytes(ByteString r3) {
                copyOnWrite();
                MediationInfo.access$600((MediationInfo) this.instance, r3);
                return this;
            }

            public Builder setProvider(ClientInfoOuterClass.MediationProvider r3) {
                copyOnWrite();
                MediationInfo.access$200((MediationInfo) this.instance, r3);
                return this;
            }

            public Builder setProviderValue(int r3) {
                copyOnWrite();
                MediationInfo.access$100((MediationInfo) this.instance, r3);
                return this;
            }

            public Builder setVersion(String r3) {
                copyOnWrite();
                MediationInfo.access$700((MediationInfo) this.instance, r3);
                return this;
            }

            public Builder setVersionBytes(ByteString r3) {
                copyOnWrite();
                MediationInfo.access$900((MediationInfo) this.instance, r3);
                return this;
            }

            private Builder() {
                super(MediationInfo.access$000());
            }
        }

        static {
            MediationInfo r3 = new MediationInfo();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(MediationInfo.class, r3);
        }

        private MediationInfo() {
            this.customName_ = "";
            this.version_ = "";
            this.adapterVersion_ = "";
        }

        static /* synthetic */ MediationInfo access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(MediationInfo r3, int r4) {
            r3.setProviderValue(r4);
        }

        static /* synthetic */ void access$1000(MediationInfo r3, String r4) {
            r3.setAdapterVersion(r4);
        }

        static /* synthetic */ void access$1100(MediationInfo r3) {
            r3.clearAdapterVersion();
        }

        static /* synthetic */ void access$1200(MediationInfo r3, ByteString r4) {
            r3.setAdapterVersionBytes(r4);
        }

        static /* synthetic */ void access$200(MediationInfo r3, ClientInfoOuterClass.MediationProvider r4) {
            r3.setProvider(r4);
        }

        static /* synthetic */ void access$300(MediationInfo r3) {
            r3.clearProvider();
        }

        static /* synthetic */ void access$400(MediationInfo r3, String r4) {
            r3.setCustomName(r4);
        }

        static /* synthetic */ void access$500(MediationInfo r3) {
            r3.clearCustomName();
        }

        static /* synthetic */ void access$600(MediationInfo r3, ByteString r4) {
            r3.setCustomNameBytes(r4);
        }

        static /* synthetic */ void access$700(MediationInfo r3, String r4) {
            r3.setVersion(r4);
        }

        static /* synthetic */ void access$800(MediationInfo r3) {
            r3.clearVersion();
        }

        static /* synthetic */ void access$900(MediationInfo r3, ByteString r4) {
            r3.setVersionBytes(r4);
        }

        private void clearAdapterVersion() {
            this.bitField0_ &= -5;
            this.adapterVersion_ = getDefaultInstance().getAdapterVersion();
        }

        private void clearCustomName() {
            this.bitField0_ &= -2;
            this.customName_ = getDefaultInstance().getCustomName();
        }

        private void clearProvider() {
            this.provider_ = 0;
        }

        private void clearVersion() {
            this.bitField0_ &= -3;
            this.version_ = getDefaultInstance().getVersion();
        }

        public static MediationInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MediationInfo parseDelimitedFrom(InputStream r3) throws IOException {
            return (MediationInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static MediationInfo parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (MediationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<MediationInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdapterVersion(String r3) {
            r3.getClass();
            this.bitField0_ |= 4;
            this.adapterVersion_ = r3;
        }

        private void setAdapterVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.adapterVersion_ = r3.toStringUtf8();
            this.bitField0_ |= 4;
        }

        private void setCustomName(String r3) {
            r3.getClass();
            this.bitField0_ |= 1;
            this.customName_ = r3;
        }

        private void setCustomNameBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.customName_ = r3.toStringUtf8();
            this.bitField0_ |= 1;
        }

        private void setProvider(ClientInfoOuterClass.MediationProvider r3) {
            this.provider_ = r3.getNumber();
        }

        private void setProviderValue(int r3) {
            this.provider_ = r3;
        }

        private void setVersion(String r3) {
            r3.getClass();
            this.bitField0_ |= 2;
            this.version_ = r3;
        }

        private void setVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.version_ = r3.toStringUtf8();
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81864a[r3.ordinal()]) {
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
            Parser<MediationInfo> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(MediationInfo.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(MediationInfo.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            MediationInfo r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002ለ\u0000\u0003ለ\u0001\u0004ለ\u0002", new Object[]{"bitField0_", "provider_", "customName_", "version_", "adapterVersion_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new MediationInfo();
        }

        @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
        public String getAdapterVersion() {
            return this.adapterVersion_;
        }

        @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
        public ByteString getAdapterVersionBytes() {
            return ByteString.copyFromUtf8(this.adapterVersion_);
        }

        @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
        public String getCustomName() {
            return this.customName_;
        }

        @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
        public ByteString getCustomNameBytes() {
            return ByteString.copyFromUtf8(this.customName_);
        }

        @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
        public ClientInfoOuterClass.MediationProvider getProvider() {
            ClientInfoOuterClass.MediationProvider r3 = ClientInfoOuterClass.MediationProvider.forNumber(this.provider_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return ClientInfoOuterClass.MediationProvider.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
        public int getProviderValue() {
            return this.provider_;
        }

        @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
        public String getVersion() {
            return this.version_;
        }

        @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
        public ByteString getVersionBytes() {
            return ByteString.copyFromUtf8(this.version_);
        }

        @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
        public boolean hasAdapterVersion() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
        public boolean hasCustomName() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // gatewayprotocol.v1.MediationInfoOuterClass.MediationInfoOrBuilder
        public boolean hasVersion() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public static Builder newBuilder(MediationInfo r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static MediationInfo parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (MediationInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static MediationInfo parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (MediationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static MediationInfo parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (MediationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static MediationInfo parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (MediationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static MediationInfo parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (MediationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static MediationInfo parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (MediationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static MediationInfo parseFrom(InputStream r3) throws IOException {
            return (MediationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static MediationInfo parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (MediationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static MediationInfo parseFrom(CodedInputStream r3) throws IOException {
            return (MediationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static MediationInfo parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (MediationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface MediationInfoOrBuilder extends MessageLiteOrBuilder {
        String getAdapterVersion();

        ByteString getAdapterVersionBytes();

        String getCustomName();

        ByteString getCustomNameBytes();

        ClientInfoOuterClass.MediationProvider getProvider();

        int getProviderValue();

        String getVersion();

        ByteString getVersionBytes();

        boolean hasAdapterVersion();

        boolean hasCustomName();

        boolean hasVersion();
    }

    static {
    }

    private MediationInfoOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
