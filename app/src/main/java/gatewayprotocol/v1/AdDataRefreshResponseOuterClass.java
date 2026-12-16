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
public final class AdDataRefreshResponseOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.AdDataRefreshResponseOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81816a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81816a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81816a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81816a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81816a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81816a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81816a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81816a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class AdDataRefreshResponse extends GeneratedMessageLite<AdDataRefreshResponse, Builder> implements AdDataRefreshResponseOrBuilder {
        public static final int AD_DATA_FIELD_NUMBER = 1;
        public static final int AD_DATA_REFRESH_TOKEN_FIELD_NUMBER = 4;
        public static final int AD_DATA_VERSION_FIELD_NUMBER = 2;
        public static final int CAMPAIGN_METADATA_FIELD_NUMBER = 6;
        private static final AdDataRefreshResponse DEFAULT_INSTANCE = null;
        public static final int ERROR_FIELD_NUMBER = 5;
        private static volatile Parser<AdDataRefreshResponse> PARSER = null;
        public static final int TRACKING_TOKEN_FIELD_NUMBER = 3;
        private ByteString adDataRefreshToken_;
        private int adDataVersion_;
        private ByteString adData_;
        private int bitField0_;
        private CampaignMetadataOuterClass.CampaignMetadata campaignMetadata_;
        private ErrorOuterClass.Error error_;
        private ByteString trackingToken_;

        public static final class Builder extends GeneratedMessageLite.Builder<AdDataRefreshResponse, Builder> implements AdDataRefreshResponseOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearAdData() {
                copyOnWrite();
                AdDataRefreshResponse.access$200((AdDataRefreshResponse) this.instance);
                return this;
            }

            public Builder clearAdDataRefreshToken() {
                copyOnWrite();
                AdDataRefreshResponse.access$800((AdDataRefreshResponse) this.instance);
                return this;
            }

            public Builder clearAdDataVersion() {
                copyOnWrite();
                AdDataRefreshResponse.access$400((AdDataRefreshResponse) this.instance);
                return this;
            }

            public Builder clearCampaignMetadata() {
                copyOnWrite();
                AdDataRefreshResponse.access$1400((AdDataRefreshResponse) this.instance);
                return this;
            }

            public Builder clearError() {
                copyOnWrite();
                AdDataRefreshResponse.access$1100((AdDataRefreshResponse) this.instance);
                return this;
            }

            public Builder clearTrackingToken() {
                copyOnWrite();
                AdDataRefreshResponse.access$600((AdDataRefreshResponse) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
            public ByteString getAdData() {
                return ((AdDataRefreshResponse) this.instance).getAdData();
            }

            @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
            public ByteString getAdDataRefreshToken() {
                return ((AdDataRefreshResponse) this.instance).getAdDataRefreshToken();
            }

            @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
            public int getAdDataVersion() {
                return ((AdDataRefreshResponse) this.instance).getAdDataVersion();
            }

            @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
            public CampaignMetadataOuterClass.CampaignMetadata getCampaignMetadata() {
                return ((AdDataRefreshResponse) this.instance).getCampaignMetadata();
            }

            @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
            public ErrorOuterClass.Error getError() {
                return ((AdDataRefreshResponse) this.instance).getError();
            }

            @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
            public ByteString getTrackingToken() {
                return ((AdDataRefreshResponse) this.instance).getTrackingToken();
            }

            @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
            public boolean hasCampaignMetadata() {
                return ((AdDataRefreshResponse) this.instance).hasCampaignMetadata();
            }

            @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
            public boolean hasError() {
                return ((AdDataRefreshResponse) this.instance).hasError();
            }

            public Builder mergeCampaignMetadata(CampaignMetadataOuterClass.CampaignMetadata r3) {
                copyOnWrite();
                AdDataRefreshResponse.access$1300((AdDataRefreshResponse) this.instance, r3);
                return this;
            }

            public Builder mergeError(ErrorOuterClass.Error r3) {
                copyOnWrite();
                AdDataRefreshResponse.access$1000((AdDataRefreshResponse) this.instance, r3);
                return this;
            }

            public Builder setAdData(ByteString r3) {
                copyOnWrite();
                AdDataRefreshResponse.access$100((AdDataRefreshResponse) this.instance, r3);
                return this;
            }

            public Builder setAdDataRefreshToken(ByteString r3) {
                copyOnWrite();
                AdDataRefreshResponse.access$700((AdDataRefreshResponse) this.instance, r3);
                return this;
            }

            public Builder setAdDataVersion(int r3) {
                copyOnWrite();
                AdDataRefreshResponse.access$300((AdDataRefreshResponse) this.instance, r3);
                return this;
            }

            public Builder setCampaignMetadata(CampaignMetadataOuterClass.CampaignMetadata r3) {
                copyOnWrite();
                AdDataRefreshResponse.access$1200((AdDataRefreshResponse) this.instance, r3);
                return this;
            }

            public Builder setError(ErrorOuterClass.Error r3) {
                copyOnWrite();
                AdDataRefreshResponse.access$900((AdDataRefreshResponse) this.instance, r3);
                return this;
            }

            public Builder setTrackingToken(ByteString r3) {
                copyOnWrite();
                AdDataRefreshResponse.access$500((AdDataRefreshResponse) this.instance, r3);
                return this;
            }

            private Builder() {
                super(AdDataRefreshResponse.access$000());
            }

            public Builder setCampaignMetadata(CampaignMetadataOuterClass.CampaignMetadata.Builder r3) {
                copyOnWrite();
                AdDataRefreshResponse.access$1200((AdDataRefreshResponse) this.instance, r3.build());
                return this;
            }

            public Builder setError(ErrorOuterClass.Error.Builder r3) {
                copyOnWrite();
                AdDataRefreshResponse.access$900((AdDataRefreshResponse) this.instance, r3.build());
                return this;
            }
        }

        static {
            AdDataRefreshResponse r3 = new AdDataRefreshResponse();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(AdDataRefreshResponse.class, r3);
        }

        private AdDataRefreshResponse() {
            ByteString r3 = ByteString.EMPTY;
            this.adData_ = r3;
            this.trackingToken_ = r3;
            this.adDataRefreshToken_ = r3;
        }

        static /* synthetic */ AdDataRefreshResponse access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(AdDataRefreshResponse r3, ByteString r4) {
            r3.setAdData(r4);
        }

        static /* synthetic */ void access$1000(AdDataRefreshResponse r3, ErrorOuterClass.Error r4) {
            r3.mergeError(r4);
        }

        static /* synthetic */ void access$1100(AdDataRefreshResponse r3) {
            r3.clearError();
        }

        static /* synthetic */ void access$1200(AdDataRefreshResponse r3, CampaignMetadataOuterClass.CampaignMetadata r4) {
            r3.setCampaignMetadata(r4);
        }

        static /* synthetic */ void access$1300(AdDataRefreshResponse r3, CampaignMetadataOuterClass.CampaignMetadata r4) {
            r3.mergeCampaignMetadata(r4);
        }

        static /* synthetic */ void access$1400(AdDataRefreshResponse r3) {
            r3.clearCampaignMetadata();
        }

        static /* synthetic */ void access$200(AdDataRefreshResponse r3) {
            r3.clearAdData();
        }

        static /* synthetic */ void access$300(AdDataRefreshResponse r3, int r4) {
            r3.setAdDataVersion(r4);
        }

        static /* synthetic */ void access$400(AdDataRefreshResponse r3) {
            r3.clearAdDataVersion();
        }

        static /* synthetic */ void access$500(AdDataRefreshResponse r3, ByteString r4) {
            r3.setTrackingToken(r4);
        }

        static /* synthetic */ void access$600(AdDataRefreshResponse r3) {
            r3.clearTrackingToken();
        }

        static /* synthetic */ void access$700(AdDataRefreshResponse r3, ByteString r4) {
            r3.setAdDataRefreshToken(r4);
        }

        static /* synthetic */ void access$800(AdDataRefreshResponse r3) {
            r3.clearAdDataRefreshToken();
        }

        static /* synthetic */ void access$900(AdDataRefreshResponse r3, ErrorOuterClass.Error r4) {
            r3.setError(r4);
        }

        private void clearAdData() {
            this.adData_ = getDefaultInstance().getAdData();
        }

        private void clearAdDataRefreshToken() {
            this.adDataRefreshToken_ = getDefaultInstance().getAdDataRefreshToken();
        }

        private void clearAdDataVersion() {
            this.adDataVersion_ = 0;
        }

        private void clearCampaignMetadata() {
            this.campaignMetadata_ = null;
            this.bitField0_ &= -3;
        }

        private void clearError() {
            this.error_ = null;
            this.bitField0_ &= -2;
        }

        private void clearTrackingToken() {
            this.trackingToken_ = getDefaultInstance().getTrackingToken();
        }

        public static AdDataRefreshResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeCampaignMetadata(CampaignMetadataOuterClass.CampaignMetadata r3) {
            r3.getClass();
            CampaignMetadataOuterClass.CampaignMetadata r4 = this.campaignMetadata_;
            if (r4 != null) goto L5;
        L7:
            this.campaignMetadata_ = r3;
        L8:
            this.bitField0_ |= 2;
            return;
        L5:
            if (r4 == CampaignMetadataOuterClass.CampaignMetadata.getDefaultInstance()) goto L7;
            this.campaignMetadata_ = CampaignMetadataOuterClass.CampaignMetadata.newBuilder(this.campaignMetadata_).mergeFrom(r3).buildPartial();
            goto L8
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

        public static AdDataRefreshResponse parseDelimitedFrom(InputStream r3) throws IOException {
            return (AdDataRefreshResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdDataRefreshResponse parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (AdDataRefreshResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<AdDataRefreshResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdData(ByteString r3) {
            r3.getClass();
            this.adData_ = r3;
        }

        private void setAdDataRefreshToken(ByteString r3) {
            r3.getClass();
            this.adDataRefreshToken_ = r3;
        }

        private void setAdDataVersion(int r3) {
            this.adDataVersion_ = r3;
        }

        private void setCampaignMetadata(CampaignMetadataOuterClass.CampaignMetadata r3) {
            r3.getClass();
            this.campaignMetadata_ = r3;
            this.bitField0_ |= 2;
        }

        private void setError(ErrorOuterClass.Error r3) {
            r3.getClass();
            this.error_ = r3;
            this.bitField0_ |= 1;
        }

        private void setTrackingToken(ByteString r3) {
            r3.getClass();
            this.trackingToken_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r8, Object r9, Object r10) {
            AnonymousClass1 r11 = null;
            switch(AnonymousClass1.f81816a[r8.ordinal()]) {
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
            Parser<AdDataRefreshResponse> r12 = PARSER;
            if (r12 == null) goto L12;
            return r12;
        L12:
            monitor-enter(AdDataRefreshResponse.class);
            Parser r13 = PARSER;     // Catch: Throwable -> L16
            if (r13 != null) goto L18;
            r13 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r13;     // Catch: Throwable -> L16
        L18:
            monitor-exit(AdDataRefreshResponse.class);     // Catch: Throwable -> L16
            return r13;
        L16:
            th = move-exception;
            throw th;
        L25:
            AdDataRefreshResponse r14 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r14, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\n\u0002\u0004\u0003\n\u0004\n\u0005ဉ\u0000\u0006ဉ\u0001", new Object[]{"bitField0_", "adData_", "adDataVersion_", "trackingToken_", "adDataRefreshToken_", "error_", "campaignMetadata_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r11);
        L30:
            return new AdDataRefreshResponse();
        }

        @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
        public ByteString getAdData() {
            return this.adData_;
        }

        @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
        public ByteString getAdDataRefreshToken() {
            return this.adDataRefreshToken_;
        }

        @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
        public int getAdDataVersion() {
            return this.adDataVersion_;
        }

        @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
        public CampaignMetadataOuterClass.CampaignMetadata getCampaignMetadata() {
            CampaignMetadataOuterClass.CampaignMetadata r3 = this.campaignMetadata_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return CampaignMetadataOuterClass.CampaignMetadata.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
        public ErrorOuterClass.Error getError() {
            ErrorOuterClass.Error r3 = this.error_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return ErrorOuterClass.Error.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
        public ByteString getTrackingToken() {
            return this.trackingToken_;
        }

        @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
        public boolean hasCampaignMetadata() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.AdDataRefreshResponseOuterClass.AdDataRefreshResponseOrBuilder
        public boolean hasError() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public static Builder newBuilder(AdDataRefreshResponse r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static AdDataRefreshResponse parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdDataRefreshResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdDataRefreshResponse parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdDataRefreshResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdDataRefreshResponse parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (AdDataRefreshResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdDataRefreshResponse parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdDataRefreshResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdDataRefreshResponse parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (AdDataRefreshResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdDataRefreshResponse parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdDataRefreshResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdDataRefreshResponse parseFrom(InputStream r3) throws IOException {
            return (AdDataRefreshResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdDataRefreshResponse parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdDataRefreshResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdDataRefreshResponse parseFrom(CodedInputStream r3) throws IOException {
            return (AdDataRefreshResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdDataRefreshResponse parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdDataRefreshResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface AdDataRefreshResponseOrBuilder extends MessageLiteOrBuilder {
        ByteString getAdData();

        ByteString getAdDataRefreshToken();

        int getAdDataVersion();

        CampaignMetadataOuterClass.CampaignMetadata getCampaignMetadata();

        ErrorOuterClass.Error getError();

        ByteString getTrackingToken();

        boolean hasCampaignMetadata();

        boolean hasError();
    }

    static {
    }

    private AdDataRefreshResponseOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
