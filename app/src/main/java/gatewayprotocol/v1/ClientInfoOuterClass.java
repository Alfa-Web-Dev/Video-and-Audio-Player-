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
public final class ClientInfoOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.ClientInfoOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81834a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81834a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81834a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81834a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81834a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81834a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81834a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81834a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class ClientInfo extends GeneratedMessageLite<ClientInfo, Builder> implements ClientInfoOrBuilder {
        public static final int AD_QUALITY_SDK_VERSION_FIELD_NUMBER = 16;
        public static final int CUSTOM_MEDIATION_NAME_FIELD_NUMBER = 7;
        private static final ClientInfo DEFAULT_INSTANCE = null;
        public static final int GAME_ID_FIELD_NUMBER = 3;
        public static final int IS_FID_AVAILABLE_FIELD_NUMBER = 14;
        public static final int MEDIATION_ADAPTER_VERSION_FIELD_NUMBER = 15;
        public static final int MEDIATION_PROVIDER_FIELD_NUMBER = 6;
        public static final int MEDIATION_VERSION_FIELD_NUMBER = 8;
        public static final int OFFERWALL_VERSION_FIELD_NUMBER = 13;
        public static final int OMID_PARTNER_VERSION_FIELD_NUMBER = 9;
        public static final int OMID_VERSION_FIELD_NUMBER = 10;
        private static volatile Parser<ClientInfo> PARSER = null;
        public static final int PLATFORM_FIELD_NUMBER = 5;
        public static final int SCAR_VERSION_NAME_FIELD_NUMBER = 12;
        public static final int SDK_DEVELOPMENT_PLATFORM_FIELD_NUMBER = 11;
        public static final int SDK_VERSION_FIELD_NUMBER = 1;
        public static final int SDK_VERSION_NAME_FIELD_NUMBER = 2;
        public static final int TEST_FIELD_NUMBER = 4;
        private String adQualitySdkVersion_;
        private int bitField0_;
        private String customMediationName_;
        private String gameId_;
        private boolean isFidAvailable_;
        private String mediationAdapterVersion_;
        private int mediationProvider_;
        private String mediationVersion_;
        private String offerwallVersion_;
        private String omidPartnerVersion_;
        private String omidVersion_;
        private int platform_;
        private String scarVersionName_;
        private String sdkDevelopmentPlatform_;
        private String sdkVersionName_;
        private int sdkVersion_;
        private boolean test_;

        public static final class Builder extends GeneratedMessageLite.Builder<ClientInfo, Builder> implements ClientInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearAdQualitySdkVersion() {
                copyOnWrite();
                ClientInfo.access$4400((ClientInfo) this.instance);
                return this;
            }

            public Builder clearCustomMediationName() {
                copyOnWrite();
                ClientInfo.access$1800((ClientInfo) this.instance);
                return this;
            }

            public Builder clearGameId() {
                copyOnWrite();
                ClientInfo.access$700((ClientInfo) this.instance);
                return this;
            }

            public Builder clearIsFidAvailable() {
                copyOnWrite();
                ClientInfo.access$3900((ClientInfo) this.instance);
                return this;
            }

            public Builder clearMediationAdapterVersion() {
                copyOnWrite();
                ClientInfo.access$4100((ClientInfo) this.instance);
                return this;
            }

            public Builder clearMediationProvider() {
                copyOnWrite();
                ClientInfo.access$1600((ClientInfo) this.instance);
                return this;
            }

            public Builder clearMediationVersion() {
                copyOnWrite();
                ClientInfo.access$2100((ClientInfo) this.instance);
                return this;
            }

            public Builder clearOfferwallVersion() {
                copyOnWrite();
                ClientInfo.access$3600((ClientInfo) this.instance);
                return this;
            }

            public Builder clearOmidPartnerVersion() {
                copyOnWrite();
                ClientInfo.access$2400((ClientInfo) this.instance);
                return this;
            }

            public Builder clearOmidVersion() {
                copyOnWrite();
                ClientInfo.access$2700((ClientInfo) this.instance);
                return this;
            }

            public Builder clearPlatform() {
                copyOnWrite();
                ClientInfo.access$1300((ClientInfo) this.instance);
                return this;
            }

            public Builder clearScarVersionName() {
                copyOnWrite();
                ClientInfo.access$3300((ClientInfo) this.instance);
                return this;
            }

            public Builder clearSdkDevelopmentPlatform() {
                copyOnWrite();
                ClientInfo.access$3000((ClientInfo) this.instance);
                return this;
            }

            public Builder clearSdkVersion() {
                copyOnWrite();
                ClientInfo.access$200((ClientInfo) this.instance);
                return this;
            }

            public Builder clearSdkVersionName() {
                copyOnWrite();
                ClientInfo.access$400((ClientInfo) this.instance);
                return this;
            }

            public Builder clearTest() {
                copyOnWrite();
                ClientInfo.access$1000((ClientInfo) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public String getAdQualitySdkVersion() {
                return ((ClientInfo) this.instance).getAdQualitySdkVersion();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public ByteString getAdQualitySdkVersionBytes() {
                return ((ClientInfo) this.instance).getAdQualitySdkVersionBytes();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public String getCustomMediationName() {
                return ((ClientInfo) this.instance).getCustomMediationName();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public ByteString getCustomMediationNameBytes() {
                return ((ClientInfo) this.instance).getCustomMediationNameBytes();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public String getGameId() {
                return ((ClientInfo) this.instance).getGameId();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public ByteString getGameIdBytes() {
                return ((ClientInfo) this.instance).getGameIdBytes();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public boolean getIsFidAvailable() {
                return ((ClientInfo) this.instance).getIsFidAvailable();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public String getMediationAdapterVersion() {
                return ((ClientInfo) this.instance).getMediationAdapterVersion();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public ByteString getMediationAdapterVersionBytes() {
                return ((ClientInfo) this.instance).getMediationAdapterVersionBytes();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public MediationProvider getMediationProvider() {
                return ((ClientInfo) this.instance).getMediationProvider();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public int getMediationProviderValue() {
                return ((ClientInfo) this.instance).getMediationProviderValue();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public String getMediationVersion() {
                return ((ClientInfo) this.instance).getMediationVersion();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public ByteString getMediationVersionBytes() {
                return ((ClientInfo) this.instance).getMediationVersionBytes();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public String getOfferwallVersion() {
                return ((ClientInfo) this.instance).getOfferwallVersion();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public ByteString getOfferwallVersionBytes() {
                return ((ClientInfo) this.instance).getOfferwallVersionBytes();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public String getOmidPartnerVersion() {
                return ((ClientInfo) this.instance).getOmidPartnerVersion();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public ByteString getOmidPartnerVersionBytes() {
                return ((ClientInfo) this.instance).getOmidPartnerVersionBytes();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public String getOmidVersion() {
                return ((ClientInfo) this.instance).getOmidVersion();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public ByteString getOmidVersionBytes() {
                return ((ClientInfo) this.instance).getOmidVersionBytes();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public Platform getPlatform() {
                return ((ClientInfo) this.instance).getPlatform();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public int getPlatformValue() {
                return ((ClientInfo) this.instance).getPlatformValue();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public String getScarVersionName() {
                return ((ClientInfo) this.instance).getScarVersionName();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public ByteString getScarVersionNameBytes() {
                return ((ClientInfo) this.instance).getScarVersionNameBytes();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public String getSdkDevelopmentPlatform() {
                return ((ClientInfo) this.instance).getSdkDevelopmentPlatform();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public ByteString getSdkDevelopmentPlatformBytes() {
                return ((ClientInfo) this.instance).getSdkDevelopmentPlatformBytes();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public int getSdkVersion() {
                return ((ClientInfo) this.instance).getSdkVersion();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public String getSdkVersionName() {
                return ((ClientInfo) this.instance).getSdkVersionName();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public ByteString getSdkVersionNameBytes() {
                return ((ClientInfo) this.instance).getSdkVersionNameBytes();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public boolean getTest() {
                return ((ClientInfo) this.instance).getTest();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public boolean hasAdQualitySdkVersion() {
                return ((ClientInfo) this.instance).hasAdQualitySdkVersion();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public boolean hasCustomMediationName() {
                return ((ClientInfo) this.instance).hasCustomMediationName();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public boolean hasIsFidAvailable() {
                return ((ClientInfo) this.instance).hasIsFidAvailable();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public boolean hasMediationAdapterVersion() {
                return ((ClientInfo) this.instance).hasMediationAdapterVersion();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public boolean hasMediationVersion() {
                return ((ClientInfo) this.instance).hasMediationVersion();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public boolean hasOfferwallVersion() {
                return ((ClientInfo) this.instance).hasOfferwallVersion();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public boolean hasOmidPartnerVersion() {
                return ((ClientInfo) this.instance).hasOmidPartnerVersion();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public boolean hasOmidVersion() {
                return ((ClientInfo) this.instance).hasOmidVersion();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public boolean hasScarVersionName() {
                return ((ClientInfo) this.instance).hasScarVersionName();
            }

            @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
            public boolean hasSdkDevelopmentPlatform() {
                return ((ClientInfo) this.instance).hasSdkDevelopmentPlatform();
            }

            public Builder setAdQualitySdkVersion(String r3) {
                copyOnWrite();
                ClientInfo.access$4300((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setAdQualitySdkVersionBytes(ByteString r3) {
                copyOnWrite();
                ClientInfo.access$4500((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setCustomMediationName(String r3) {
                copyOnWrite();
                ClientInfo.access$1700((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setCustomMediationNameBytes(ByteString r3) {
                copyOnWrite();
                ClientInfo.access$1900((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setGameId(String r3) {
                copyOnWrite();
                ClientInfo.access$600((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setGameIdBytes(ByteString r3) {
                copyOnWrite();
                ClientInfo.access$800((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setIsFidAvailable(boolean r3) {
                copyOnWrite();
                ClientInfo.access$3800((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setMediationAdapterVersion(String r3) {
                copyOnWrite();
                ClientInfo.access$4000((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setMediationAdapterVersionBytes(ByteString r3) {
                copyOnWrite();
                ClientInfo.access$4200((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setMediationProvider(MediationProvider r3) {
                copyOnWrite();
                ClientInfo.access$1500((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setMediationProviderValue(int r3) {
                copyOnWrite();
                ClientInfo.access$1400((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setMediationVersion(String r3) {
                copyOnWrite();
                ClientInfo.access$2000((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setMediationVersionBytes(ByteString r3) {
                copyOnWrite();
                ClientInfo.access$2200((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setOfferwallVersion(String r3) {
                copyOnWrite();
                ClientInfo.access$3500((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setOfferwallVersionBytes(ByteString r3) {
                copyOnWrite();
                ClientInfo.access$3700((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setOmidPartnerVersion(String r3) {
                copyOnWrite();
                ClientInfo.access$2300((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setOmidPartnerVersionBytes(ByteString r3) {
                copyOnWrite();
                ClientInfo.access$2500((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setOmidVersion(String r3) {
                copyOnWrite();
                ClientInfo.access$2600((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setOmidVersionBytes(ByteString r3) {
                copyOnWrite();
                ClientInfo.access$2800((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setPlatform(Platform r3) {
                copyOnWrite();
                ClientInfo.access$1200((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setPlatformValue(int r3) {
                copyOnWrite();
                ClientInfo.access$1100((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setScarVersionName(String r3) {
                copyOnWrite();
                ClientInfo.access$3200((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setScarVersionNameBytes(ByteString r3) {
                copyOnWrite();
                ClientInfo.access$3400((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setSdkDevelopmentPlatform(String r3) {
                copyOnWrite();
                ClientInfo.access$2900((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setSdkDevelopmentPlatformBytes(ByteString r3) {
                copyOnWrite();
                ClientInfo.access$3100((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setSdkVersion(int r3) {
                copyOnWrite();
                ClientInfo.access$100((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setSdkVersionName(String r3) {
                copyOnWrite();
                ClientInfo.access$300((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setSdkVersionNameBytes(ByteString r3) {
                copyOnWrite();
                ClientInfo.access$500((ClientInfo) this.instance, r3);
                return this;
            }

            public Builder setTest(boolean r3) {
                copyOnWrite();
                ClientInfo.access$900((ClientInfo) this.instance, r3);
                return this;
            }

            private Builder() {
                super(ClientInfo.access$000());
            }
        }

        static {
            ClientInfo r3 = new ClientInfo();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(ClientInfo.class, r3);
        }

        private ClientInfo() {
            this.sdkVersionName_ = "";
            this.gameId_ = "";
            this.customMediationName_ = "";
            this.mediationVersion_ = "";
            this.omidPartnerVersion_ = "";
            this.omidVersion_ = "";
            this.sdkDevelopmentPlatform_ = "";
            this.scarVersionName_ = "";
            this.offerwallVersion_ = "";
            this.mediationAdapterVersion_ = "";
            this.adQualitySdkVersion_ = "";
        }

        static /* synthetic */ ClientInfo access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(ClientInfo r3, int r4) {
            r3.setSdkVersion(r4);
        }

        static /* synthetic */ void access$1000(ClientInfo r3) {
            r3.clearTest();
        }

        static /* synthetic */ void access$1100(ClientInfo r3, int r4) {
            r3.setPlatformValue(r4);
        }

        static /* synthetic */ void access$1200(ClientInfo r3, Platform r4) {
            r3.setPlatform(r4);
        }

        static /* synthetic */ void access$1300(ClientInfo r3) {
            r3.clearPlatform();
        }

        static /* synthetic */ void access$1400(ClientInfo r3, int r4) {
            r3.setMediationProviderValue(r4);
        }

        static /* synthetic */ void access$1500(ClientInfo r3, MediationProvider r4) {
            r3.setMediationProvider(r4);
        }

        static /* synthetic */ void access$1600(ClientInfo r3) {
            r3.clearMediationProvider();
        }

        static /* synthetic */ void access$1700(ClientInfo r3, String r4) {
            r3.setCustomMediationName(r4);
        }

        static /* synthetic */ void access$1800(ClientInfo r3) {
            r3.clearCustomMediationName();
        }

        static /* synthetic */ void access$1900(ClientInfo r3, ByteString r4) {
            r3.setCustomMediationNameBytes(r4);
        }

        static /* synthetic */ void access$200(ClientInfo r3) {
            r3.clearSdkVersion();
        }

        static /* synthetic */ void access$2000(ClientInfo r3, String r4) {
            r3.setMediationVersion(r4);
        }

        static /* synthetic */ void access$2100(ClientInfo r3) {
            r3.clearMediationVersion();
        }

        static /* synthetic */ void access$2200(ClientInfo r3, ByteString r4) {
            r3.setMediationVersionBytes(r4);
        }

        static /* synthetic */ void access$2300(ClientInfo r3, String r4) {
            r3.setOmidPartnerVersion(r4);
        }

        static /* synthetic */ void access$2400(ClientInfo r3) {
            r3.clearOmidPartnerVersion();
        }

        static /* synthetic */ void access$2500(ClientInfo r3, ByteString r4) {
            r3.setOmidPartnerVersionBytes(r4);
        }

        static /* synthetic */ void access$2600(ClientInfo r3, String r4) {
            r3.setOmidVersion(r4);
        }

        static /* synthetic */ void access$2700(ClientInfo r3) {
            r3.clearOmidVersion();
        }

        static /* synthetic */ void access$2800(ClientInfo r3, ByteString r4) {
            r3.setOmidVersionBytes(r4);
        }

        static /* synthetic */ void access$2900(ClientInfo r3, String r4) {
            r3.setSdkDevelopmentPlatform(r4);
        }

        static /* synthetic */ void access$300(ClientInfo r3, String r4) {
            r3.setSdkVersionName(r4);
        }

        static /* synthetic */ void access$3000(ClientInfo r3) {
            r3.clearSdkDevelopmentPlatform();
        }

        static /* synthetic */ void access$3100(ClientInfo r3, ByteString r4) {
            r3.setSdkDevelopmentPlatformBytes(r4);
        }

        static /* synthetic */ void access$3200(ClientInfo r3, String r4) {
            r3.setScarVersionName(r4);
        }

        static /* synthetic */ void access$3300(ClientInfo r3) {
            r3.clearScarVersionName();
        }

        static /* synthetic */ void access$3400(ClientInfo r3, ByteString r4) {
            r3.setScarVersionNameBytes(r4);
        }

        static /* synthetic */ void access$3500(ClientInfo r3, String r4) {
            r3.setOfferwallVersion(r4);
        }

        static /* synthetic */ void access$3600(ClientInfo r3) {
            r3.clearOfferwallVersion();
        }

        static /* synthetic */ void access$3700(ClientInfo r3, ByteString r4) {
            r3.setOfferwallVersionBytes(r4);
        }

        static /* synthetic */ void access$3800(ClientInfo r3, boolean r4) {
            r3.setIsFidAvailable(r4);
        }

        static /* synthetic */ void access$3900(ClientInfo r3) {
            r3.clearIsFidAvailable();
        }

        static /* synthetic */ void access$400(ClientInfo r3) {
            r3.clearSdkVersionName();
        }

        static /* synthetic */ void access$4000(ClientInfo r3, String r4) {
            r3.setMediationAdapterVersion(r4);
        }

        static /* synthetic */ void access$4100(ClientInfo r3) {
            r3.clearMediationAdapterVersion();
        }

        static /* synthetic */ void access$4200(ClientInfo r3, ByteString r4) {
            r3.setMediationAdapterVersionBytes(r4);
        }

        static /* synthetic */ void access$4300(ClientInfo r3, String r4) {
            r3.setAdQualitySdkVersion(r4);
        }

        static /* synthetic */ void access$4400(ClientInfo r3) {
            r3.clearAdQualitySdkVersion();
        }

        static /* synthetic */ void access$4500(ClientInfo r3, ByteString r4) {
            r3.setAdQualitySdkVersionBytes(r4);
        }

        static /* synthetic */ void access$500(ClientInfo r3, ByteString r4) {
            r3.setSdkVersionNameBytes(r4);
        }

        static /* synthetic */ void access$600(ClientInfo r3, String r4) {
            r3.setGameId(r4);
        }

        static /* synthetic */ void access$700(ClientInfo r3) {
            r3.clearGameId();
        }

        static /* synthetic */ void access$800(ClientInfo r3, ByteString r4) {
            r3.setGameIdBytes(r4);
        }

        static /* synthetic */ void access$900(ClientInfo r3, boolean r4) {
            r3.setTest(r4);
        }

        private void clearAdQualitySdkVersion() {
            this.bitField0_ &= -513;
            this.adQualitySdkVersion_ = getDefaultInstance().getAdQualitySdkVersion();
        }

        private void clearCustomMediationName() {
            this.bitField0_ &= -2;
            this.customMediationName_ = getDefaultInstance().getCustomMediationName();
        }

        private void clearGameId() {
            this.gameId_ = getDefaultInstance().getGameId();
        }

        private void clearIsFidAvailable() {
            this.bitField0_ &= -129;
            this.isFidAvailable_ = false;
        }

        private void clearMediationAdapterVersion() {
            this.bitField0_ &= -257;
            this.mediationAdapterVersion_ = getDefaultInstance().getMediationAdapterVersion();
        }

        private void clearMediationProvider() {
            this.mediationProvider_ = 0;
        }

        private void clearMediationVersion() {
            this.bitField0_ &= -3;
            this.mediationVersion_ = getDefaultInstance().getMediationVersion();
        }

        private void clearOfferwallVersion() {
            this.bitField0_ &= -65;
            this.offerwallVersion_ = getDefaultInstance().getOfferwallVersion();
        }

        private void clearOmidPartnerVersion() {
            this.bitField0_ &= -5;
            this.omidPartnerVersion_ = getDefaultInstance().getOmidPartnerVersion();
        }

        private void clearOmidVersion() {
            this.bitField0_ &= -9;
            this.omidVersion_ = getDefaultInstance().getOmidVersion();
        }

        private void clearPlatform() {
            this.platform_ = 0;
        }

        private void clearScarVersionName() {
            this.bitField0_ &= -33;
            this.scarVersionName_ = getDefaultInstance().getScarVersionName();
        }

        private void clearSdkDevelopmentPlatform() {
            this.bitField0_ &= -17;
            this.sdkDevelopmentPlatform_ = getDefaultInstance().getSdkDevelopmentPlatform();
        }

        private void clearSdkVersion() {
            this.sdkVersion_ = 0;
        }

        private void clearSdkVersionName() {
            this.sdkVersionName_ = getDefaultInstance().getSdkVersionName();
        }

        private void clearTest() {
            this.test_ = false;
        }

        public static ClientInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ClientInfo parseDelimitedFrom(InputStream r3) throws IOException {
            return (ClientInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static ClientInfo parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<ClientInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdQualitySdkVersion(String r3) {
            r3.getClass();
            this.bitField0_ |= 512;
            this.adQualitySdkVersion_ = r3;
        }

        private void setAdQualitySdkVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.adQualitySdkVersion_ = r3.toStringUtf8();
            this.bitField0_ |= 512;
        }

        private void setCustomMediationName(String r3) {
            r3.getClass();
            this.bitField0_ |= 1;
            this.customMediationName_ = r3;
        }

        private void setCustomMediationNameBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.customMediationName_ = r3.toStringUtf8();
            this.bitField0_ |= 1;
        }

        private void setGameId(String r3) {
            r3.getClass();
            this.gameId_ = r3;
        }

        private void setGameIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.gameId_ = r3.toStringUtf8();
        }

        private void setIsFidAvailable(boolean r3) {
            this.bitField0_ |= 128;
            this.isFidAvailable_ = r3;
        }

        private void setMediationAdapterVersion(String r3) {
            r3.getClass();
            this.bitField0_ |= 256;
            this.mediationAdapterVersion_ = r3;
        }

        private void setMediationAdapterVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.mediationAdapterVersion_ = r3.toStringUtf8();
            this.bitField0_ |= 256;
        }

        private void setMediationProvider(MediationProvider r3) {
            this.mediationProvider_ = r3.getNumber();
        }

        private void setMediationProviderValue(int r3) {
            this.mediationProvider_ = r3;
        }

        private void setMediationVersion(String r3) {
            r3.getClass();
            this.bitField0_ |= 2;
            this.mediationVersion_ = r3;
        }

        private void setMediationVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.mediationVersion_ = r3.toStringUtf8();
            this.bitField0_ |= 2;
        }

        private void setOfferwallVersion(String r3) {
            r3.getClass();
            this.bitField0_ |= 64;
            this.offerwallVersion_ = r3;
        }

        private void setOfferwallVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.offerwallVersion_ = r3.toStringUtf8();
            this.bitField0_ |= 64;
        }

        private void setOmidPartnerVersion(String r3) {
            r3.getClass();
            this.bitField0_ |= 4;
            this.omidPartnerVersion_ = r3;
        }

        private void setOmidPartnerVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.omidPartnerVersion_ = r3.toStringUtf8();
            this.bitField0_ |= 4;
        }

        private void setOmidVersion(String r3) {
            r3.getClass();
            this.bitField0_ |= 8;
            this.omidVersion_ = r3;
        }

        private void setOmidVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.omidVersion_ = r3.toStringUtf8();
            this.bitField0_ |= 8;
        }

        private void setPlatform(Platform r3) {
            this.platform_ = r3.getNumber();
        }

        private void setPlatformValue(int r3) {
            this.platform_ = r3;
        }

        private void setScarVersionName(String r3) {
            r3.getClass();
            this.bitField0_ |= 32;
            this.scarVersionName_ = r3;
        }

        private void setScarVersionNameBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.scarVersionName_ = r3.toStringUtf8();
            this.bitField0_ |= 32;
        }

        private void setSdkDevelopmentPlatform(String r3) {
            r3.getClass();
            this.bitField0_ |= 16;
            this.sdkDevelopmentPlatform_ = r3;
        }

        private void setSdkDevelopmentPlatformBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.sdkDevelopmentPlatform_ = r3.toStringUtf8();
            this.bitField0_ |= 16;
        }

        private void setSdkVersion(int r3) {
            this.sdkVersion_ = r3;
        }

        private void setSdkVersionName(String r3) {
            r3.getClass();
            this.sdkVersionName_ = r3;
        }

        private void setSdkVersionNameBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.sdkVersionName_ = r3.toStringUtf8();
        }

        private void setTest(boolean r3) {
            this.test_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r20, Object r21, Object r22) {
            AnonymousClass1 r3 = null;
            switch(AnonymousClass1.f81834a[r20.ordinal()]) {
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
            Parser<ClientInfo> r4 = PARSER;
            if (r4 == null) goto L12;
            return r4;
        L12:
            monitor-enter(ClientInfo.class);
            Parser r5 = PARSER;     // Catch: Throwable -> L16
            if (r5 != null) goto L18;
            r5 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r5;     // Catch: Throwable -> L16
        L18:
            monitor-exit(ClientInfo.class);     // Catch: Throwable -> L16
            return r5;
        L16:
            th = move-exception;
            throw th;
        L25:
            ClientInfo r6 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r6, "\u0000\u0010\u0000\u0001\u0001\u0010\u0010\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003Ȉ\u0004\u0007\u0005\f\u0006\f\u0007ለ\u0000\bለ\u0001\tለ\u0002\nለ\u0003\u000bለ\u0004\fለ\u0005\rለ\u0006\u000eဇ\u0007\u000fለ\b\u0010ለ\t", new Object[]{"bitField0_", "sdkVersion_", "sdkVersionName_", "gameId_", "test_", "platform_", "mediationProvider_", "customMediationName_", "mediationVersion_", "omidPartnerVersion_", "omidVersion_", "sdkDevelopmentPlatform_", "scarVersionName_", "offerwallVersion_", "isFidAvailable_", "mediationAdapterVersion_", "adQualitySdkVersion_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r3);
        L30:
            return new ClientInfo();
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public String getAdQualitySdkVersion() {
            return this.adQualitySdkVersion_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public ByteString getAdQualitySdkVersionBytes() {
            return ByteString.copyFromUtf8(this.adQualitySdkVersion_);
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public String getCustomMediationName() {
            return this.customMediationName_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public ByteString getCustomMediationNameBytes() {
            return ByteString.copyFromUtf8(this.customMediationName_);
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public String getGameId() {
            return this.gameId_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public ByteString getGameIdBytes() {
            return ByteString.copyFromUtf8(this.gameId_);
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public boolean getIsFidAvailable() {
            return this.isFidAvailable_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public String getMediationAdapterVersion() {
            return this.mediationAdapterVersion_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public ByteString getMediationAdapterVersionBytes() {
            return ByteString.copyFromUtf8(this.mediationAdapterVersion_);
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public MediationProvider getMediationProvider() {
            MediationProvider r3 = MediationProvider.forNumber(this.mediationProvider_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return MediationProvider.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public int getMediationProviderValue() {
            return this.mediationProvider_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public String getMediationVersion() {
            return this.mediationVersion_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public ByteString getMediationVersionBytes() {
            return ByteString.copyFromUtf8(this.mediationVersion_);
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public String getOfferwallVersion() {
            return this.offerwallVersion_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public ByteString getOfferwallVersionBytes() {
            return ByteString.copyFromUtf8(this.offerwallVersion_);
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public String getOmidPartnerVersion() {
            return this.omidPartnerVersion_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public ByteString getOmidPartnerVersionBytes() {
            return ByteString.copyFromUtf8(this.omidPartnerVersion_);
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public String getOmidVersion() {
            return this.omidVersion_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public ByteString getOmidVersionBytes() {
            return ByteString.copyFromUtf8(this.omidVersion_);
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public Platform getPlatform() {
            Platform r3 = Platform.forNumber(this.platform_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return Platform.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public int getPlatformValue() {
            return this.platform_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public String getScarVersionName() {
            return this.scarVersionName_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public ByteString getScarVersionNameBytes() {
            return ByteString.copyFromUtf8(this.scarVersionName_);
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public String getSdkDevelopmentPlatform() {
            return this.sdkDevelopmentPlatform_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public ByteString getSdkDevelopmentPlatformBytes() {
            return ByteString.copyFromUtf8(this.sdkDevelopmentPlatform_);
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public int getSdkVersion() {
            return this.sdkVersion_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public String getSdkVersionName() {
            return this.sdkVersionName_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public ByteString getSdkVersionNameBytes() {
            return ByteString.copyFromUtf8(this.sdkVersionName_);
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public boolean getTest() {
            return this.test_;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public boolean hasAdQualitySdkVersion() {
            if ((this.bitField0_ & 512) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public boolean hasCustomMediationName() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public boolean hasIsFidAvailable() {
            if ((this.bitField0_ & 128) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public boolean hasMediationAdapterVersion() {
            if ((this.bitField0_ & 256) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public boolean hasMediationVersion() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public boolean hasOfferwallVersion() {
            if ((this.bitField0_ & 64) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public boolean hasOmidPartnerVersion() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public boolean hasOmidVersion() {
            if ((this.bitField0_ & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public boolean hasScarVersionName() {
            if ((this.bitField0_ & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.ClientInfoOuterClass.ClientInfoOrBuilder
        public boolean hasSdkDevelopmentPlatform() {
            if ((this.bitField0_ & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public static Builder newBuilder(ClientInfo r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static ClientInfo parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (ClientInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static ClientInfo parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static ClientInfo parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static ClientInfo parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static ClientInfo parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static ClientInfo parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static ClientInfo parseFrom(InputStream r3) throws IOException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static ClientInfo parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static ClientInfo parseFrom(CodedInputStream r3) throws IOException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static ClientInfo parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface ClientInfoOrBuilder extends MessageLiteOrBuilder {
        String getAdQualitySdkVersion();

        ByteString getAdQualitySdkVersionBytes();

        String getCustomMediationName();

        ByteString getCustomMediationNameBytes();

        String getGameId();

        ByteString getGameIdBytes();

        boolean getIsFidAvailable();

        String getMediationAdapterVersion();

        ByteString getMediationAdapterVersionBytes();

        MediationProvider getMediationProvider();

        int getMediationProviderValue();

        String getMediationVersion();

        ByteString getMediationVersionBytes();

        String getOfferwallVersion();

        ByteString getOfferwallVersionBytes();

        String getOmidPartnerVersion();

        ByteString getOmidPartnerVersionBytes();

        String getOmidVersion();

        ByteString getOmidVersionBytes();

        Platform getPlatform();

        int getPlatformValue();

        String getScarVersionName();

        ByteString getScarVersionNameBytes();

        String getSdkDevelopmentPlatform();

        ByteString getSdkDevelopmentPlatformBytes();

        int getSdkVersion();

        String getSdkVersionName();

        ByteString getSdkVersionNameBytes();

        boolean getTest();

        boolean hasAdQualitySdkVersion();

        boolean hasCustomMediationName();

        boolean hasIsFidAvailable();

        boolean hasMediationAdapterVersion();

        boolean hasMediationVersion();

        boolean hasOfferwallVersion();

        boolean hasOmidPartnerVersion();

        boolean hasOmidVersion();

        boolean hasScarVersionName();

        boolean hasSdkDevelopmentPlatform();
    }

    public static final enum MediationProvider extends Enum<MediationProvider> implements Internal.EnumLite {
        private static final /* synthetic */ MediationProvider[] $VALUES = null;
        public static final MediationProvider MEDIATION_PROVIDER_ADMOB = null;
        public static final int MEDIATION_PROVIDER_ADMOB_VALUE = 2;
        public static final MediationProvider MEDIATION_PROVIDER_CUSTOM = null;
        public static final int MEDIATION_PROVIDER_CUSTOM_VALUE = 1;
        public static final MediationProvider MEDIATION_PROVIDER_LEVELPLAY = null;
        public static final int MEDIATION_PROVIDER_LEVELPLAY_VALUE = 4;
        public static final MediationProvider MEDIATION_PROVIDER_MAX = null;
        public static final int MEDIATION_PROVIDER_MAX_VALUE = 3;
        public static final MediationProvider MEDIATION_PROVIDER_UNSPECIFIED = null;
        public static final int MEDIATION_PROVIDER_UNSPECIFIED_VALUE = 0;
        public static final MediationProvider UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<MediationProvider> internalValueMap = null;
        private final int value;

        private static final class MediationProviderVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81835a = null;

            static {
                f81835a = new MediationProviderVerifier();
            }

            private MediationProviderVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (MediationProvider.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ MediationProvider[] $values() {
            return new MediationProvider[]{MEDIATION_PROVIDER_UNSPECIFIED, MEDIATION_PROVIDER_CUSTOM, MEDIATION_PROVIDER_ADMOB, MEDIATION_PROVIDER_MAX, MEDIATION_PROVIDER_LEVELPLAY, UNRECOGNIZED};
        }

        static {
            MEDIATION_PROVIDER_UNSPECIFIED = new MediationProvider("MEDIATION_PROVIDER_UNSPECIFIED", 0, 0);
            MEDIATION_PROVIDER_CUSTOM = new MediationProvider("MEDIATION_PROVIDER_CUSTOM", 1, 1);
            MEDIATION_PROVIDER_ADMOB = new MediationProvider("MEDIATION_PROVIDER_ADMOB", 2, 2);
            MEDIATION_PROVIDER_MAX = new MediationProvider("MEDIATION_PROVIDER_MAX", 3, 3);
            MEDIATION_PROVIDER_LEVELPLAY = new MediationProvider("MEDIATION_PROVIDER_LEVELPLAY", 4, 4);
            UNRECOGNIZED = new MediationProvider("UNRECOGNIZED", 5, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private MediationProvider(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static MediationProvider forNumber(int r3) {
            if (r3 == 0) goto L22;
            if (r3 == 1) goto L20;
            if (r3 == 2) goto L18;
            if (r3 == 3) goto L16;
            if (r3 == 4) goto L14;
            return null;
        L14:
            return MEDIATION_PROVIDER_LEVELPLAY;
        L16:
            return MEDIATION_PROVIDER_MAX;
        L18:
            return MEDIATION_PROVIDER_ADMOB;
        L20:
            return MEDIATION_PROVIDER_CUSTOM;
        L22:
            return MEDIATION_PROVIDER_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<MediationProvider> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return MediationProviderVerifier.f81835a;
        }

        public static MediationProvider valueOf(String r3) {
            return (MediationProvider) Enum.valueOf(MediationProvider.class, r3);
        }

        public static MediationProvider[] values() {
            return (MediationProvider[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static MediationProvider valueOf(int r3) {
            return forNumber(r3);
        }
    }

    public static final enum Platform extends Enum<Platform> implements Internal.EnumLite {
        private static final /* synthetic */ Platform[] $VALUES = null;
        public static final Platform PLATFORM_ANDROID = null;
        public static final int PLATFORM_ANDROID_VALUE = 1;
        public static final Platform PLATFORM_IOS = null;
        public static final int PLATFORM_IOS_VALUE = 2;
        public static final Platform PLATFORM_UNSPECIFIED = null;
        public static final int PLATFORM_UNSPECIFIED_VALUE = 0;
        public static final Platform PLATFORM_WEB = null;
        public static final int PLATFORM_WEB_VALUE = 3;
        public static final Platform UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<Platform> internalValueMap = null;
        private final int value;

        private static final class PlatformVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81836a = null;

            static {
                f81836a = new PlatformVerifier();
            }

            private PlatformVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (Platform.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ Platform[] $values() {
            return new Platform[]{PLATFORM_UNSPECIFIED, PLATFORM_ANDROID, PLATFORM_IOS, PLATFORM_WEB, UNRECOGNIZED};
        }

        static {
            PLATFORM_UNSPECIFIED = new Platform("PLATFORM_UNSPECIFIED", 0, 0);
            PLATFORM_ANDROID = new Platform("PLATFORM_ANDROID", 1, 1);
            PLATFORM_IOS = new Platform("PLATFORM_IOS", 2, 2);
            PLATFORM_WEB = new Platform("PLATFORM_WEB", 3, 3);
            UNRECOGNIZED = new Platform("UNRECOGNIZED", 4, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private Platform(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static Platform forNumber(int r3) {
            if (r3 == 0) goto L18;
            if (r3 == 1) goto L16;
            if (r3 == 2) goto L14;
            if (r3 == 3) goto L12;
            return null;
        L12:
            return PLATFORM_WEB;
        L14:
            return PLATFORM_IOS;
        L16:
            return PLATFORM_ANDROID;
        L18:
            return PLATFORM_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<Platform> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return PlatformVerifier.f81836a;
        }

        public static Platform valueOf(String r3) {
            return (Platform) Enum.valueOf(Platform.class, r3);
        }

        public static Platform[] values() {
            return (Platform[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static Platform valueOf(int r3) {
            return forNumber(r3);
        }
    }

    static {
    }

    private ClientInfoOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
