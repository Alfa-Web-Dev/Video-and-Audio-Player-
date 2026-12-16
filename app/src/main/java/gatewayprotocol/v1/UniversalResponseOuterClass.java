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
public final class UniversalResponseOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.UniversalResponseOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81896a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81896a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81896a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81896a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81896a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81896a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81896a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81896a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class UniversalResponse extends GeneratedMessageLite<UniversalResponse, Builder> implements UniversalResponseOrBuilder {
        private static final UniversalResponse DEFAULT_INSTANCE = null;
        public static final int ERROR_FIELD_NUMBER = 3;
        public static final int MUTABLE_DATA_FIELD_NUMBER = 2;
        private static volatile Parser<UniversalResponse> PARSER = null;
        public static final int PAYLOAD_FIELD_NUMBER = 1;
        private int bitField0_;
        private ErrorOuterClass.Error error_;
        private MutableDataOuterClass.MutableData mutableData_;
        private Payload payload_;

        public static final class Builder extends GeneratedMessageLite.Builder<UniversalResponse, Builder> implements UniversalResponseOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearError() {
                copyOnWrite();
                UniversalResponse.access$3600((UniversalResponse) this.instance);
                return this;
            }

            public Builder clearMutableData() {
                copyOnWrite();
                UniversalResponse.access$3300((UniversalResponse) this.instance);
                return this;
            }

            public Builder clearPayload() {
                copyOnWrite();
                UniversalResponse.access$3000((UniversalResponse) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponseOrBuilder
            public ErrorOuterClass.Error getError() {
                return ((UniversalResponse) this.instance).getError();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponseOrBuilder
            public MutableDataOuterClass.MutableData getMutableData() {
                return ((UniversalResponse) this.instance).getMutableData();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponseOrBuilder
            public Payload getPayload() {
                return ((UniversalResponse) this.instance).getPayload();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponseOrBuilder
            public boolean hasError() {
                return ((UniversalResponse) this.instance).hasError();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponseOrBuilder
            public boolean hasMutableData() {
                return ((UniversalResponse) this.instance).hasMutableData();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponseOrBuilder
            public boolean hasPayload() {
                return ((UniversalResponse) this.instance).hasPayload();
            }

            public Builder mergeError(ErrorOuterClass.Error r3) {
                copyOnWrite();
                UniversalResponse.access$3500((UniversalResponse) this.instance, r3);
                return this;
            }

            public Builder mergeMutableData(MutableDataOuterClass.MutableData r3) {
                copyOnWrite();
                UniversalResponse.access$3200((UniversalResponse) this.instance, r3);
                return this;
            }

            public Builder mergePayload(Payload r3) {
                copyOnWrite();
                UniversalResponse.access$2900((UniversalResponse) this.instance, r3);
                return this;
            }

            public Builder setError(ErrorOuterClass.Error r3) {
                copyOnWrite();
                UniversalResponse.access$3400((UniversalResponse) this.instance, r3);
                return this;
            }

            public Builder setMutableData(MutableDataOuterClass.MutableData r3) {
                copyOnWrite();
                UniversalResponse.access$3100((UniversalResponse) this.instance, r3);
                return this;
            }

            public Builder setPayload(Payload r3) {
                copyOnWrite();
                UniversalResponse.access$2800((UniversalResponse) this.instance, r3);
                return this;
            }

            private Builder() {
                super(UniversalResponse.access$2700());
            }

            public Builder setError(ErrorOuterClass.Error.Builder r3) {
                copyOnWrite();
                UniversalResponse.access$3400((UniversalResponse) this.instance, r3.build());
                return this;
            }

            public Builder setMutableData(MutableDataOuterClass.MutableData.Builder r3) {
                copyOnWrite();
                UniversalResponse.access$3100((UniversalResponse) this.instance, r3.build());
                return this;
            }

            public Builder setPayload(Payload.Builder r3) {
                copyOnWrite();
                UniversalResponse.access$2800((UniversalResponse) this.instance, r3.build());
                return this;
            }
        }

        public static final class Payload extends GeneratedMessageLite<Payload, Builder> implements PayloadOrBuilder {
            public static final int AD_DATA_REFRESH_RESPONSE_FIELD_NUMBER = 4;
            public static final int AD_PLAYER_CONFIG_RESPONSE_FIELD_NUMBER = 3;
            public static final int AD_RESPONSE_FIELD_NUMBER = 2;
            public static final int AD_VIEWER_RESPONSE_FIELD_NUMBER = 8;
            public static final int AUDIENCE_MANAGEMENT_RESPONSE_FIELD_NUMBER = 6;
            private static final Payload DEFAULT_INSTANCE = null;
            public static final int INITIALIZATION_RESPONSE_FIELD_NUMBER = 1;
            private static volatile Parser<Payload> PARSER = null;
            public static final int PRIVACY_UPDATE_RESPONSE_FIELD_NUMBER = 5;
            public static final int REWARDED_OFFERS_RESPONSE_FIELD_NUMBER = 7;
            private int valueCase_;
            private Object value_;

            public static final class Builder extends GeneratedMessageLite.Builder<Payload, Builder> implements PayloadOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 r3) {
                    this();
                }

                public Builder clearAdDataRefreshResponse() {
                    copyOnWrite();
                    Payload.access$1300((Payload) this.instance);
                    return this;
                }

                public Builder clearAdPlayerConfigResponse() {
                    copyOnWrite();
                    Payload.access$1000((Payload) this.instance);
                    return this;
                }

                public Builder clearAdResponse() {
                    copyOnWrite();
                    Payload.access$700((Payload) this.instance);
                    return this;
                }

                public Builder clearAdViewerResponse() {
                    copyOnWrite();
                    Payload.access$2500((Payload) this.instance);
                    return this;
                }

                public Builder clearAudienceManagementResponse() {
                    copyOnWrite();
                    Payload.access$1900((Payload) this.instance);
                    return this;
                }

                public Builder clearInitializationResponse() {
                    copyOnWrite();
                    Payload.access$400((Payload) this.instance);
                    return this;
                }

                public Builder clearPrivacyUpdateResponse() {
                    copyOnWrite();
                    Payload.access$1600((Payload) this.instance);
                    return this;
                }

                @Deprecated
                public Builder clearRewardedOffersResponse() {
                    copyOnWrite();
                    Payload.access$2200((Payload) this.instance);
                    return this;
                }

                public Builder clearValue() {
                    copyOnWrite();
                    Payload.access$100((Payload) this.instance);
                    return this;
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public AdDataRefreshResponseOuterClass.AdDataRefreshResponse getAdDataRefreshResponse() {
                    return ((Payload) this.instance).getAdDataRefreshResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse getAdPlayerConfigResponse() {
                    return ((Payload) this.instance).getAdPlayerConfigResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public AdResponseOuterClass.AdResponse getAdResponse() {
                    return ((Payload) this.instance).getAdResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public AdViewerResponseOuterClass.AdViewerResponse getAdViewerResponse() {
                    return ((Payload) this.instance).getAdViewerResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public AudienceManagementResponseOuterClass.AudienceManagementResponse getAudienceManagementResponse() {
                    return ((Payload) this.instance).getAudienceManagementResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public InitializationResponseOuterClass.InitializationResponse getInitializationResponse() {
                    return ((Payload) this.instance).getInitializationResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse getPrivacyUpdateResponse() {
                    return ((Payload) this.instance).getPrivacyUpdateResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                @Deprecated
                public RewardedOffersResponseOuterClass.RewardedOffersResponse getRewardedOffersResponse() {
                    return ((Payload) this.instance).getRewardedOffersResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public ValueCase getValueCase() {
                    return ((Payload) this.instance).getValueCase();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public boolean hasAdDataRefreshResponse() {
                    return ((Payload) this.instance).hasAdDataRefreshResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public boolean hasAdPlayerConfigResponse() {
                    return ((Payload) this.instance).hasAdPlayerConfigResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public boolean hasAdResponse() {
                    return ((Payload) this.instance).hasAdResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public boolean hasAdViewerResponse() {
                    return ((Payload) this.instance).hasAdViewerResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public boolean hasAudienceManagementResponse() {
                    return ((Payload) this.instance).hasAudienceManagementResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public boolean hasInitializationResponse() {
                    return ((Payload) this.instance).hasInitializationResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                public boolean hasPrivacyUpdateResponse() {
                    return ((Payload) this.instance).hasPrivacyUpdateResponse();
                }

                @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
                @Deprecated
                public boolean hasRewardedOffersResponse() {
                    return ((Payload) this.instance).hasRewardedOffersResponse();
                }

                public Builder mergeAdDataRefreshResponse(AdDataRefreshResponseOuterClass.AdDataRefreshResponse r3) {
                    copyOnWrite();
                    Payload.access$1200((Payload) this.instance, r3);
                    return this;
                }

                public Builder mergeAdPlayerConfigResponse(AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse r3) {
                    copyOnWrite();
                    Payload.access$900((Payload) this.instance, r3);
                    return this;
                }

                public Builder mergeAdResponse(AdResponseOuterClass.AdResponse r3) {
                    copyOnWrite();
                    Payload.access$600((Payload) this.instance, r3);
                    return this;
                }

                public Builder mergeAdViewerResponse(AdViewerResponseOuterClass.AdViewerResponse r3) {
                    copyOnWrite();
                    Payload.access$2400((Payload) this.instance, r3);
                    return this;
                }

                public Builder mergeAudienceManagementResponse(AudienceManagementResponseOuterClass.AudienceManagementResponse r3) {
                    copyOnWrite();
                    Payload.access$1800((Payload) this.instance, r3);
                    return this;
                }

                public Builder mergeInitializationResponse(InitializationResponseOuterClass.InitializationResponse r3) {
                    copyOnWrite();
                    Payload.access$300((Payload) this.instance, r3);
                    return this;
                }

                public Builder mergePrivacyUpdateResponse(PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse r3) {
                    copyOnWrite();
                    Payload.access$1500((Payload) this.instance, r3);
                    return this;
                }

                @Deprecated
                public Builder mergeRewardedOffersResponse(RewardedOffersResponseOuterClass.RewardedOffersResponse r3) {
                    copyOnWrite();
                    Payload.access$2100((Payload) this.instance, r3);
                    return this;
                }

                public Builder setAdDataRefreshResponse(AdDataRefreshResponseOuterClass.AdDataRefreshResponse r3) {
                    copyOnWrite();
                    Payload.access$1100((Payload) this.instance, r3);
                    return this;
                }

                public Builder setAdPlayerConfigResponse(AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse r3) {
                    copyOnWrite();
                    Payload.access$800((Payload) this.instance, r3);
                    return this;
                }

                public Builder setAdResponse(AdResponseOuterClass.AdResponse r3) {
                    copyOnWrite();
                    Payload.access$500((Payload) this.instance, r3);
                    return this;
                }

                public Builder setAdViewerResponse(AdViewerResponseOuterClass.AdViewerResponse r3) {
                    copyOnWrite();
                    Payload.access$2300((Payload) this.instance, r3);
                    return this;
                }

                public Builder setAudienceManagementResponse(AudienceManagementResponseOuterClass.AudienceManagementResponse r3) {
                    copyOnWrite();
                    Payload.access$1700((Payload) this.instance, r3);
                    return this;
                }

                public Builder setInitializationResponse(InitializationResponseOuterClass.InitializationResponse r3) {
                    copyOnWrite();
                    Payload.access$200((Payload) this.instance, r3);
                    return this;
                }

                public Builder setPrivacyUpdateResponse(PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse r3) {
                    copyOnWrite();
                    Payload.access$1400((Payload) this.instance, r3);
                    return this;
                }

                @Deprecated
                public Builder setRewardedOffersResponse(RewardedOffersResponseOuterClass.RewardedOffersResponse r3) {
                    copyOnWrite();
                    Payload.access$2000((Payload) this.instance, r3);
                    return this;
                }

                private Builder() {
                    super(Payload.access$000());
                }

                public Builder setAdDataRefreshResponse(AdDataRefreshResponseOuterClass.AdDataRefreshResponse.Builder r3) {
                    copyOnWrite();
                    Payload.access$1100((Payload) this.instance, r3.build());
                    return this;
                }

                public Builder setAdPlayerConfigResponse(AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse.Builder r3) {
                    copyOnWrite();
                    Payload.access$800((Payload) this.instance, r3.build());
                    return this;
                }

                public Builder setAdResponse(AdResponseOuterClass.AdResponse.Builder r3) {
                    copyOnWrite();
                    Payload.access$500((Payload) this.instance, r3.build());
                    return this;
                }

                public Builder setAdViewerResponse(AdViewerResponseOuterClass.AdViewerResponse.Builder r3) {
                    copyOnWrite();
                    Payload.access$2300((Payload) this.instance, r3.build());
                    return this;
                }

                public Builder setAudienceManagementResponse(AudienceManagementResponseOuterClass.AudienceManagementResponse.Builder r3) {
                    copyOnWrite();
                    Payload.access$1700((Payload) this.instance, r3.build());
                    return this;
                }

                public Builder setInitializationResponse(InitializationResponseOuterClass.InitializationResponse.Builder r3) {
                    copyOnWrite();
                    Payload.access$200((Payload) this.instance, r3.build());
                    return this;
                }

                public Builder setPrivacyUpdateResponse(PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse.Builder r3) {
                    copyOnWrite();
                    Payload.access$1400((Payload) this.instance, r3.build());
                    return this;
                }

                @Deprecated
                public Builder setRewardedOffersResponse(RewardedOffersResponseOuterClass.RewardedOffersResponse.Builder r3) {
                    copyOnWrite();
                    Payload.access$2000((Payload) this.instance, r3.build());
                    return this;
                }
            }

            public static final enum ValueCase extends Enum<ValueCase> {
                private static final /* synthetic */ ValueCase[] $VALUES = null;
                public static final ValueCase AD_DATA_REFRESH_RESPONSE = null;
                public static final ValueCase AD_PLAYER_CONFIG_RESPONSE = null;
                public static final ValueCase AD_RESPONSE = null;
                public static final ValueCase AD_VIEWER_RESPONSE = null;
                public static final ValueCase AUDIENCE_MANAGEMENT_RESPONSE = null;
                public static final ValueCase INITIALIZATION_RESPONSE = null;
                public static final ValueCase PRIVACY_UPDATE_RESPONSE = null;
                public static final ValueCase REWARDED_OFFERS_RESPONSE = null;
                public static final ValueCase VALUE_NOT_SET = null;
                private final int value;

                private static /* synthetic */ ValueCase[] $values() {
                    return new ValueCase[]{INITIALIZATION_RESPONSE, AD_RESPONSE, AD_PLAYER_CONFIG_RESPONSE, AD_DATA_REFRESH_RESPONSE, PRIVACY_UPDATE_RESPONSE, AUDIENCE_MANAGEMENT_RESPONSE, REWARDED_OFFERS_RESPONSE, AD_VIEWER_RESPONSE, VALUE_NOT_SET};
                }

                static {
                    INITIALIZATION_RESPONSE = new ValueCase("INITIALIZATION_RESPONSE", 0, 1);
                    AD_RESPONSE = new ValueCase("AD_RESPONSE", 1, 2);
                    AD_PLAYER_CONFIG_RESPONSE = new ValueCase("AD_PLAYER_CONFIG_RESPONSE", 2, 3);
                    AD_DATA_REFRESH_RESPONSE = new ValueCase("AD_DATA_REFRESH_RESPONSE", 3, 4);
                    PRIVACY_UPDATE_RESPONSE = new ValueCase("PRIVACY_UPDATE_RESPONSE", 4, 5);
                    AUDIENCE_MANAGEMENT_RESPONSE = new ValueCase("AUDIENCE_MANAGEMENT_RESPONSE", 5, 6);
                    REWARDED_OFFERS_RESPONSE = new ValueCase("REWARDED_OFFERS_RESPONSE", 6, 7);
                    AD_VIEWER_RESPONSE = new ValueCase("AD_VIEWER_RESPONSE", 7, 8);
                    VALUE_NOT_SET = new ValueCase("VALUE_NOT_SET", 8, 0);
                    $VALUES = $values();
                }

                private ValueCase(String r3, int r4, int r5) {
                    super(r3, r4);
                    this.value = r5;
                }

                public static ValueCase forNumber(int r3) {
                    switch(r3) {
                        case 0: goto L22;
                        case 1: goto L20;
                        case 2: goto L18;
                        case 3: goto L16;
                        case 4: goto L14;
                        case 5: goto L12;
                        case 6: goto L10;
                        case 7: goto L8;
                        case 8: goto L6;
                        default: goto L3;
                    };
                L3:
                    return null;
                L6:
                    return AD_VIEWER_RESPONSE;
                L8:
                    return REWARDED_OFFERS_RESPONSE;
                L10:
                    return AUDIENCE_MANAGEMENT_RESPONSE;
                L12:
                    return PRIVACY_UPDATE_RESPONSE;
                L14:
                    return AD_DATA_REFRESH_RESPONSE;
                L16:
                    return AD_PLAYER_CONFIG_RESPONSE;
                L18:
                    return AD_RESPONSE;
                L20:
                    return INITIALIZATION_RESPONSE;
                L22:
                    return VALUE_NOT_SET;
                }

                public static ValueCase valueOf(String r3) {
                    return (ValueCase) Enum.valueOf(ValueCase.class, r3);
                }

                public static ValueCase[] values() {
                    return (ValueCase[]) $VALUES.clone();
                }

                public int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static ValueCase valueOf(int r3) {
                    return forNumber(r3);
                }
            }

            static {
                Payload r3 = new Payload();
                DEFAULT_INSTANCE = r3;
                GeneratedMessageLite.registerDefaultInstance(Payload.class, r3);
            }

            private Payload() {
                this.valueCase_ = 0;
            }

            static /* synthetic */ Payload access$000() {
                return DEFAULT_INSTANCE;
            }

            static /* synthetic */ void access$100(Payload r3) {
                r3.clearValue();
            }

            static /* synthetic */ void access$1000(Payload r3) {
                r3.clearAdPlayerConfigResponse();
            }

            static /* synthetic */ void access$1100(Payload r3, AdDataRefreshResponseOuterClass.AdDataRefreshResponse r4) {
                r3.setAdDataRefreshResponse(r4);
            }

            static /* synthetic */ void access$1200(Payload r3, AdDataRefreshResponseOuterClass.AdDataRefreshResponse r4) {
                r3.mergeAdDataRefreshResponse(r4);
            }

            static /* synthetic */ void access$1300(Payload r3) {
                r3.clearAdDataRefreshResponse();
            }

            static /* synthetic */ void access$1400(Payload r3, PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse r4) {
                r3.setPrivacyUpdateResponse(r4);
            }

            static /* synthetic */ void access$1500(Payload r3, PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse r4) {
                r3.mergePrivacyUpdateResponse(r4);
            }

            static /* synthetic */ void access$1600(Payload r3) {
                r3.clearPrivacyUpdateResponse();
            }

            static /* synthetic */ void access$1700(Payload r3, AudienceManagementResponseOuterClass.AudienceManagementResponse r4) {
                r3.setAudienceManagementResponse(r4);
            }

            static /* synthetic */ void access$1800(Payload r3, AudienceManagementResponseOuterClass.AudienceManagementResponse r4) {
                r3.mergeAudienceManagementResponse(r4);
            }

            static /* synthetic */ void access$1900(Payload r3) {
                r3.clearAudienceManagementResponse();
            }

            static /* synthetic */ void access$200(Payload r3, InitializationResponseOuterClass.InitializationResponse r4) {
                r3.setInitializationResponse(r4);
            }

            static /* synthetic */ void access$2000(Payload r3, RewardedOffersResponseOuterClass.RewardedOffersResponse r4) {
                r3.setRewardedOffersResponse(r4);
            }

            static /* synthetic */ void access$2100(Payload r3, RewardedOffersResponseOuterClass.RewardedOffersResponse r4) {
                r3.mergeRewardedOffersResponse(r4);
            }

            static /* synthetic */ void access$2200(Payload r3) {
                r3.clearRewardedOffersResponse();
            }

            static /* synthetic */ void access$2300(Payload r3, AdViewerResponseOuterClass.AdViewerResponse r4) {
                r3.setAdViewerResponse(r4);
            }

            static /* synthetic */ void access$2400(Payload r3, AdViewerResponseOuterClass.AdViewerResponse r4) {
                r3.mergeAdViewerResponse(r4);
            }

            static /* synthetic */ void access$2500(Payload r3) {
                r3.clearAdViewerResponse();
            }

            static /* synthetic */ void access$300(Payload r3, InitializationResponseOuterClass.InitializationResponse r4) {
                r3.mergeInitializationResponse(r4);
            }

            static /* synthetic */ void access$400(Payload r3) {
                r3.clearInitializationResponse();
            }

            static /* synthetic */ void access$500(Payload r3, AdResponseOuterClass.AdResponse r4) {
                r3.setAdResponse(r4);
            }

            static /* synthetic */ void access$600(Payload r3, AdResponseOuterClass.AdResponse r4) {
                r3.mergeAdResponse(r4);
            }

            static /* synthetic */ void access$700(Payload r3) {
                r3.clearAdResponse();
            }

            static /* synthetic */ void access$800(Payload r3, AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse r4) {
                r3.setAdPlayerConfigResponse(r4);
            }

            static /* synthetic */ void access$900(Payload r3, AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse r4) {
                r3.mergeAdPlayerConfigResponse(r4);
            }

            private void clearAdDataRefreshResponse() {
                if (this.valueCase_ != 4) goto L6;
                this.valueCase_ = 0;
                this.value_ = null;
                return;
            }

            private void clearAdPlayerConfigResponse() {
                if (this.valueCase_ != 3) goto L6;
                this.valueCase_ = 0;
                this.value_ = null;
                return;
            }

            private void clearAdResponse() {
                if (this.valueCase_ != 2) goto L6;
                this.valueCase_ = 0;
                this.value_ = null;
                return;
            }

            private void clearAdViewerResponse() {
                if (this.valueCase_ != 8) goto L6;
                this.valueCase_ = 0;
                this.value_ = null;
                return;
            }

            private void clearAudienceManagementResponse() {
                if (this.valueCase_ != 6) goto L6;
                this.valueCase_ = 0;
                this.value_ = null;
                return;
            }

            private void clearInitializationResponse() {
                if (this.valueCase_ != 1) goto L6;
                this.valueCase_ = 0;
                this.value_ = null;
                return;
            }

            private void clearPrivacyUpdateResponse() {
                if (this.valueCase_ != 5) goto L6;
                this.valueCase_ = 0;
                this.value_ = null;
                return;
            }

            private void clearRewardedOffersResponse() {
                if (this.valueCase_ != 7) goto L6;
                this.valueCase_ = 0;
                this.value_ = null;
                return;
            }

            private void clearValue() {
                this.valueCase_ = 0;
                this.value_ = null;
            }

            public static Payload getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            private void mergeAdDataRefreshResponse(AdDataRefreshResponseOuterClass.AdDataRefreshResponse r4) {
                r4.getClass();
                if (this.valueCase_ == 4) goto L5;
            L7:
                this.value_ = r4;
            L8:
                this.valueCase_ = 4;
                return;
            L5:
                if (this.value_ == AdDataRefreshResponseOuterClass.AdDataRefreshResponse.getDefaultInstance()) goto L7;
                this.value_ = AdDataRefreshResponseOuterClass.AdDataRefreshResponse.newBuilder((AdDataRefreshResponseOuterClass.AdDataRefreshResponse) this.value_).mergeFrom(r4).buildPartial();
                goto L8
            }

            private void mergeAdPlayerConfigResponse(AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse r4) {
                r4.getClass();
                if (this.valueCase_ == 3) goto L5;
            L7:
                this.value_ = r4;
            L8:
                this.valueCase_ = 3;
                return;
            L5:
                if (this.value_ == AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse.getDefaultInstance()) goto L7;
                this.value_ = AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse.newBuilder((AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse) this.value_).mergeFrom(r4).buildPartial();
                goto L8
            }

            private void mergeAdResponse(AdResponseOuterClass.AdResponse r4) {
                r4.getClass();
                if (this.valueCase_ == 2) goto L5;
            L7:
                this.value_ = r4;
            L8:
                this.valueCase_ = 2;
                return;
            L5:
                if (this.value_ == AdResponseOuterClass.AdResponse.getDefaultInstance()) goto L7;
                this.value_ = AdResponseOuterClass.AdResponse.newBuilder((AdResponseOuterClass.AdResponse) this.value_).mergeFrom(r4).buildPartial();
                goto L8
            }

            private void mergeAdViewerResponse(AdViewerResponseOuterClass.AdViewerResponse r4) {
                r4.getClass();
                if (this.valueCase_ == 8) goto L5;
            L7:
                this.value_ = r4;
            L8:
                this.valueCase_ = 8;
                return;
            L5:
                if (this.value_ == AdViewerResponseOuterClass.AdViewerResponse.getDefaultInstance()) goto L7;
                this.value_ = AdViewerResponseOuterClass.AdViewerResponse.newBuilder((AdViewerResponseOuterClass.AdViewerResponse) this.value_).mergeFrom(r4).buildPartial();
                goto L8
            }

            private void mergeAudienceManagementResponse(AudienceManagementResponseOuterClass.AudienceManagementResponse r4) {
                r4.getClass();
                if (this.valueCase_ == 6) goto L5;
            L7:
                this.value_ = r4;
            L8:
                this.valueCase_ = 6;
                return;
            L5:
                if (this.value_ == AudienceManagementResponseOuterClass.AudienceManagementResponse.getDefaultInstance()) goto L7;
                this.value_ = AudienceManagementResponseOuterClass.AudienceManagementResponse.newBuilder((AudienceManagementResponseOuterClass.AudienceManagementResponse) this.value_).mergeFrom(r4).buildPartial();
                goto L8
            }

            private void mergeInitializationResponse(InitializationResponseOuterClass.InitializationResponse r4) {
                r4.getClass();
                if (this.valueCase_ == 1) goto L5;
            L7:
                this.value_ = r4;
            L8:
                this.valueCase_ = 1;
                return;
            L5:
                if (this.value_ == InitializationResponseOuterClass.InitializationResponse.getDefaultInstance()) goto L7;
                this.value_ = InitializationResponseOuterClass.InitializationResponse.newBuilder((InitializationResponseOuterClass.InitializationResponse) this.value_).mergeFrom(r4).buildPartial();
                goto L8
            }

            private void mergePrivacyUpdateResponse(PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse r4) {
                r4.getClass();
                if (this.valueCase_ == 5) goto L5;
            L7:
                this.value_ = r4;
            L8:
                this.valueCase_ = 5;
                return;
            L5:
                if (this.value_ == PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse.getDefaultInstance()) goto L7;
                this.value_ = PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse.newBuilder((PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse) this.value_).mergeFrom(r4).buildPartial();
                goto L8
            }

            private void mergeRewardedOffersResponse(RewardedOffersResponseOuterClass.RewardedOffersResponse r4) {
                r4.getClass();
                if (this.valueCase_ == 7) goto L5;
            L7:
                this.value_ = r4;
            L8:
                this.valueCase_ = 7;
                return;
            L5:
                if (this.value_ == RewardedOffersResponseOuterClass.RewardedOffersResponse.getDefaultInstance()) goto L7;
                this.value_ = RewardedOffersResponseOuterClass.RewardedOffersResponse.newBuilder((RewardedOffersResponseOuterClass.RewardedOffersResponse) this.value_).mergeFrom(r4).buildPartial();
                goto L8
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Payload parseDelimitedFrom(InputStream r3) throws IOException {
                return (Payload) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
            }

            public static Payload parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
                return (Payload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Parser<Payload> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            private void setAdDataRefreshResponse(AdDataRefreshResponseOuterClass.AdDataRefreshResponse r3) {
                r3.getClass();
                this.value_ = r3;
                this.valueCase_ = 4;
            }

            private void setAdPlayerConfigResponse(AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse r3) {
                r3.getClass();
                this.value_ = r3;
                this.valueCase_ = 3;
            }

            private void setAdResponse(AdResponseOuterClass.AdResponse r3) {
                r3.getClass();
                this.value_ = r3;
                this.valueCase_ = 2;
            }

            private void setAdViewerResponse(AdViewerResponseOuterClass.AdViewerResponse r3) {
                r3.getClass();
                this.value_ = r3;
                this.valueCase_ = 8;
            }

            private void setAudienceManagementResponse(AudienceManagementResponseOuterClass.AudienceManagementResponse r3) {
                r3.getClass();
                this.value_ = r3;
                this.valueCase_ = 6;
            }

            private void setInitializationResponse(InitializationResponseOuterClass.InitializationResponse r3) {
                r3.getClass();
                this.value_ = r3;
                this.valueCase_ = 1;
            }

            private void setPrivacyUpdateResponse(PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse r3) {
                r3.getClass();
                this.value_ = r3;
                this.valueCase_ = 5;
            }

            private void setRewardedOffersResponse(RewardedOffersResponseOuterClass.RewardedOffersResponse r3) {
                r3.getClass();
                this.value_ = r3;
                this.valueCase_ = 7;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r11, Object r12, Object r13) {
                AnonymousClass1 r14 = null;
                switch(AnonymousClass1.f81896a[r11.ordinal()]) {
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
                Parser<Payload> r15 = PARSER;
                if (r15 == null) goto L12;
                return r15;
            L12:
                monitor-enter(Payload.class);
                Parser r16 = PARSER;     // Catch: Throwable -> L16
                if (r16 != null) goto L18;
                r16 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
                PARSER = r16;     // Catch: Throwable -> L16
            L18:
                monitor-exit(Payload.class);     // Catch: Throwable -> L16
                return r16;
            L16:
                th = move-exception;
                throw th;
            L25:
                Payload r17 = DEFAULT_INSTANCE;
                return GeneratedMessageLite.newMessageInfo(r17, "\u0000\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000", new Object[]{"value_", "valueCase_", InitializationResponseOuterClass.InitializationResponse.class, AdResponseOuterClass.AdResponse.class, AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse.class, AdDataRefreshResponseOuterClass.AdDataRefreshResponse.class, PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse.class, AudienceManagementResponseOuterClass.AudienceManagementResponse.class, RewardedOffersResponseOuterClass.RewardedOffersResponse.class, AdViewerResponseOuterClass.AdViewerResponse.class});
            L5:
                throw new UnsupportedOperationException();
            L8:
                return (byte) 1;
            L24:
                return DEFAULT_INSTANCE;
            L28:
                return new Builder(r14);
            L30:
                return new Payload();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public AdDataRefreshResponseOuterClass.AdDataRefreshResponse getAdDataRefreshResponse() {
                if (this.valueCase_ != 4) goto L7;
                return (AdDataRefreshResponseOuterClass.AdDataRefreshResponse) this.value_;
            L7:
                return AdDataRefreshResponseOuterClass.AdDataRefreshResponse.getDefaultInstance();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse getAdPlayerConfigResponse() {
                if (this.valueCase_ != 3) goto L7;
                return (AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse) this.value_;
            L7:
                return AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse.getDefaultInstance();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public AdResponseOuterClass.AdResponse getAdResponse() {
                if (this.valueCase_ != 2) goto L7;
                return (AdResponseOuterClass.AdResponse) this.value_;
            L7:
                return AdResponseOuterClass.AdResponse.getDefaultInstance();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public AdViewerResponseOuterClass.AdViewerResponse getAdViewerResponse() {
                if (this.valueCase_ != 8) goto L7;
                return (AdViewerResponseOuterClass.AdViewerResponse) this.value_;
            L7:
                return AdViewerResponseOuterClass.AdViewerResponse.getDefaultInstance();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public AudienceManagementResponseOuterClass.AudienceManagementResponse getAudienceManagementResponse() {
                if (this.valueCase_ != 6) goto L7;
                return (AudienceManagementResponseOuterClass.AudienceManagementResponse) this.value_;
            L7:
                return AudienceManagementResponseOuterClass.AudienceManagementResponse.getDefaultInstance();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public InitializationResponseOuterClass.InitializationResponse getInitializationResponse() {
                if (this.valueCase_ != 1) goto L7;
                return (InitializationResponseOuterClass.InitializationResponse) this.value_;
            L7:
                return InitializationResponseOuterClass.InitializationResponse.getDefaultInstance();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse getPrivacyUpdateResponse() {
                if (this.valueCase_ != 5) goto L7;
                return (PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse) this.value_;
            L7:
                return PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse.getDefaultInstance();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            @Deprecated
            public RewardedOffersResponseOuterClass.RewardedOffersResponse getRewardedOffersResponse() {
                if (this.valueCase_ != 7) goto L7;
                return (RewardedOffersResponseOuterClass.RewardedOffersResponse) this.value_;
            L7:
                return RewardedOffersResponseOuterClass.RewardedOffersResponse.getDefaultInstance();
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public ValueCase getValueCase() {
                return ValueCase.forNumber(this.valueCase_);
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public boolean hasAdDataRefreshResponse() {
                if (this.valueCase_ != 4) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public boolean hasAdPlayerConfigResponse() {
                if (this.valueCase_ != 3) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public boolean hasAdResponse() {
                if (this.valueCase_ != 2) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public boolean hasAdViewerResponse() {
                if (this.valueCase_ != 8) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public boolean hasAudienceManagementResponse() {
                if (this.valueCase_ != 6) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public boolean hasInitializationResponse() {
                if (this.valueCase_ != 1) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            public boolean hasPrivacyUpdateResponse() {
                if (this.valueCase_ != 5) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse.PayloadOrBuilder
            @Deprecated
            public boolean hasRewardedOffersResponse() {
                if (this.valueCase_ != 7) goto L6;
                return true;
            L6:
                return false;
            }

            public static Builder newBuilder(Payload r3) {
                return DEFAULT_INSTANCE.createBuilder(r3);
            }

            public static Payload parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
                return (Payload) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Payload parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
                return (Payload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Payload parseFrom(ByteString r3) throws InvalidProtocolBufferException {
                return (Payload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Payload parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
                return (Payload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Payload parseFrom(byte[] r3) throws InvalidProtocolBufferException {
                return (Payload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Payload parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
                return (Payload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Payload parseFrom(InputStream r3) throws IOException {
                return (Payload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Payload parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
                return (Payload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Payload parseFrom(CodedInputStream r3) throws IOException {
                return (Payload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Payload parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
                return (Payload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }
        }

        public interface PayloadOrBuilder extends MessageLiteOrBuilder {
            AdDataRefreshResponseOuterClass.AdDataRefreshResponse getAdDataRefreshResponse();

            AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse getAdPlayerConfigResponse();

            AdResponseOuterClass.AdResponse getAdResponse();

            AdViewerResponseOuterClass.AdViewerResponse getAdViewerResponse();

            AudienceManagementResponseOuterClass.AudienceManagementResponse getAudienceManagementResponse();

            InitializationResponseOuterClass.InitializationResponse getInitializationResponse();

            PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse getPrivacyUpdateResponse();

            @Deprecated
            RewardedOffersResponseOuterClass.RewardedOffersResponse getRewardedOffersResponse();

            Payload.ValueCase getValueCase();

            boolean hasAdDataRefreshResponse();

            boolean hasAdPlayerConfigResponse();

            boolean hasAdResponse();

            boolean hasAdViewerResponse();

            boolean hasAudienceManagementResponse();

            boolean hasInitializationResponse();

            boolean hasPrivacyUpdateResponse();

            @Deprecated
            boolean hasRewardedOffersResponse();
        }

        static {
            UniversalResponse r3 = new UniversalResponse();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(UniversalResponse.class, r3);
        }

        private UniversalResponse() {
        }

        static /* synthetic */ UniversalResponse access$2700() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$2800(UniversalResponse r3, Payload r4) {
            r3.setPayload(r4);
        }

        static /* synthetic */ void access$2900(UniversalResponse r3, Payload r4) {
            r3.mergePayload(r4);
        }

        static /* synthetic */ void access$3000(UniversalResponse r3) {
            r3.clearPayload();
        }

        static /* synthetic */ void access$3100(UniversalResponse r3, MutableDataOuterClass.MutableData r4) {
            r3.setMutableData(r4);
        }

        static /* synthetic */ void access$3200(UniversalResponse r3, MutableDataOuterClass.MutableData r4) {
            r3.mergeMutableData(r4);
        }

        static /* synthetic */ void access$3300(UniversalResponse r3) {
            r3.clearMutableData();
        }

        static /* synthetic */ void access$3400(UniversalResponse r3, ErrorOuterClass.Error r4) {
            r3.setError(r4);
        }

        static /* synthetic */ void access$3500(UniversalResponse r3, ErrorOuterClass.Error r4) {
            r3.mergeError(r4);
        }

        static /* synthetic */ void access$3600(UniversalResponse r3) {
            r3.clearError();
        }

        private void clearError() {
            this.error_ = null;
            this.bitField0_ &= -5;
        }

        private void clearMutableData() {
            this.mutableData_ = null;
            this.bitField0_ &= -3;
        }

        private void clearPayload() {
            this.payload_ = null;
            this.bitField0_ &= -2;
        }

        public static UniversalResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeError(ErrorOuterClass.Error r3) {
            r3.getClass();
            ErrorOuterClass.Error r4 = this.error_;
            if (r4 != null) goto L5;
        L7:
            this.error_ = r3;
        L8:
            this.bitField0_ |= 4;
            return;
        L5:
            if (r4 == ErrorOuterClass.Error.getDefaultInstance()) goto L7;
            this.error_ = ErrorOuterClass.Error.newBuilder(this.error_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeMutableData(MutableDataOuterClass.MutableData r3) {
            r3.getClass();
            MutableDataOuterClass.MutableData r4 = this.mutableData_;
            if (r4 != null) goto L5;
        L7:
            this.mutableData_ = r3;
        L8:
            this.bitField0_ |= 2;
            return;
        L5:
            if (r4 == MutableDataOuterClass.MutableData.getDefaultInstance()) goto L7;
            this.mutableData_ = MutableDataOuterClass.MutableData.newBuilder(this.mutableData_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergePayload(Payload r3) {
            r3.getClass();
            Payload r4 = this.payload_;
            if (r4 != null) goto L5;
        L7:
            this.payload_ = r3;
        L8:
            this.bitField0_ |= 1;
            return;
        L5:
            if (r4 == Payload.getDefaultInstance()) goto L7;
            this.payload_ = Payload.newBuilder(this.payload_).mergeFrom(r3).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static UniversalResponse parseDelimitedFrom(InputStream r3) throws IOException {
            return (UniversalResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static UniversalResponse parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (UniversalResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<UniversalResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setError(ErrorOuterClass.Error r3) {
            r3.getClass();
            this.error_ = r3;
            this.bitField0_ |= 4;
        }

        private void setMutableData(MutableDataOuterClass.MutableData r3) {
            r3.getClass();
            this.mutableData_ = r3;
            this.bitField0_ |= 2;
        }

        private void setPayload(Payload r3) {
            r3.getClass();
            this.payload_ = r3;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81896a[r3.ordinal()]) {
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
            Parser<UniversalResponse> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(UniversalResponse.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(UniversalResponse.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            UniversalResponse r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"bitField0_", "payload_", "mutableData_", "error_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new UniversalResponse();
        }

        @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponseOrBuilder
        public ErrorOuterClass.Error getError() {
            ErrorOuterClass.Error r3 = this.error_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return ErrorOuterClass.Error.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponseOrBuilder
        public MutableDataOuterClass.MutableData getMutableData() {
            MutableDataOuterClass.MutableData r3 = this.mutableData_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return MutableDataOuterClass.MutableData.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponseOrBuilder
        public Payload getPayload() {
            Payload r3 = this.payload_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return Payload.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponseOrBuilder
        public boolean hasError() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponseOrBuilder
        public boolean hasMutableData() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponseOrBuilder
        public boolean hasPayload() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public static Builder newBuilder(UniversalResponse r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static UniversalResponse parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (UniversalResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static UniversalResponse parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (UniversalResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static UniversalResponse parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (UniversalResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static UniversalResponse parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (UniversalResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static UniversalResponse parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (UniversalResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static UniversalResponse parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (UniversalResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static UniversalResponse parseFrom(InputStream r3) throws IOException {
            return (UniversalResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static UniversalResponse parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (UniversalResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static UniversalResponse parseFrom(CodedInputStream r3) throws IOException {
            return (UniversalResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static UniversalResponse parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (UniversalResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface UniversalResponseOrBuilder extends MessageLiteOrBuilder {
        ErrorOuterClass.Error getError();

        MutableDataOuterClass.MutableData getMutableData();

        UniversalResponse.Payload getPayload();

        boolean hasError();

        boolean hasMutableData();

        boolean hasPayload();
    }

    static {
    }

    private UniversalResponseOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
