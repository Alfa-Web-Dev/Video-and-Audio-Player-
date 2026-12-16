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
public final class AdRevenueEventRequestOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.AdRevenueEventRequestOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81825a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81825a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81825a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81825a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81825a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81825a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81825a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81825a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class AdRevenueData extends GeneratedMessageLite<AdRevenueData, Builder> implements AdRevenueDataOrBuilder {
        public static final int AD_FORMAT_FIELD_NUMBER = 7;
        public static final int AD_UNIT_ID_FIELD_NUMBER = 5;
        public static final int COUNTRY_CODE_FIELD_NUMBER = 3;
        private static final AdRevenueData DEFAULT_INSTANCE = null;
        public static final int EVENT_ID_FIELD_NUMBER = 1;
        public static final int NETWORK_NAME_FIELD_NUMBER = 4;
        private static volatile Parser<AdRevenueData> PARSER = null;
        public static final int REVENUE_FIELD_NUMBER = 2;
        public static final int THIRD_PARTY_AD_PLACEMENT_ID_FIELD_NUMBER = 6;
        private int adFormat_;
        private String adUnitId_;
        private int bitField0_;
        private String countryCode_;
        private ByteString eventId_;
        private String networkName_;
        private double revenue_;
        private String thirdPartyAdPlacementId_;

        public static final class Builder extends GeneratedMessageLite.Builder<AdRevenueData, Builder> implements AdRevenueDataOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearAdFormat() {
                copyOnWrite();
                AdRevenueData.access$1900((AdRevenueData) this.instance);
                return this;
            }

            public Builder clearAdUnitId() {
                copyOnWrite();
                AdRevenueData.access$1200((AdRevenueData) this.instance);
                return this;
            }

            public Builder clearCountryCode() {
                copyOnWrite();
                AdRevenueData.access$600((AdRevenueData) this.instance);
                return this;
            }

            public Builder clearEventId() {
                copyOnWrite();
                AdRevenueData.access$200((AdRevenueData) this.instance);
                return this;
            }

            public Builder clearNetworkName() {
                copyOnWrite();
                AdRevenueData.access$900((AdRevenueData) this.instance);
                return this;
            }

            public Builder clearRevenue() {
                copyOnWrite();
                AdRevenueData.access$400((AdRevenueData) this.instance);
                return this;
            }

            public Builder clearThirdPartyAdPlacementId() {
                copyOnWrite();
                AdRevenueData.access$1500((AdRevenueData) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public AdFormatOuterClass.AdFormat getAdFormat() {
                return ((AdRevenueData) this.instance).getAdFormat();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public int getAdFormatValue() {
                return ((AdRevenueData) this.instance).getAdFormatValue();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public String getAdUnitId() {
                return ((AdRevenueData) this.instance).getAdUnitId();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public ByteString getAdUnitIdBytes() {
                return ((AdRevenueData) this.instance).getAdUnitIdBytes();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public String getCountryCode() {
                return ((AdRevenueData) this.instance).getCountryCode();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public ByteString getCountryCodeBytes() {
                return ((AdRevenueData) this.instance).getCountryCodeBytes();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public ByteString getEventId() {
                return ((AdRevenueData) this.instance).getEventId();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public String getNetworkName() {
                return ((AdRevenueData) this.instance).getNetworkName();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public ByteString getNetworkNameBytes() {
                return ((AdRevenueData) this.instance).getNetworkNameBytes();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public double getRevenue() {
                return ((AdRevenueData) this.instance).getRevenue();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public String getThirdPartyAdPlacementId() {
                return ((AdRevenueData) this.instance).getThirdPartyAdPlacementId();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public ByteString getThirdPartyAdPlacementIdBytes() {
                return ((AdRevenueData) this.instance).getThirdPartyAdPlacementIdBytes();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public boolean hasAdUnitId() {
                return ((AdRevenueData) this.instance).hasAdUnitId();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public boolean hasCountryCode() {
                return ((AdRevenueData) this.instance).hasCountryCode();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public boolean hasNetworkName() {
                return ((AdRevenueData) this.instance).hasNetworkName();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public boolean hasRevenue() {
                return ((AdRevenueData) this.instance).hasRevenue();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
            public boolean hasThirdPartyAdPlacementId() {
                return ((AdRevenueData) this.instance).hasThirdPartyAdPlacementId();
            }

            public Builder setAdFormat(AdFormatOuterClass.AdFormat r3) {
                copyOnWrite();
                AdRevenueData.access$1800((AdRevenueData) this.instance, r3);
                return this;
            }

            public Builder setAdFormatValue(int r3) {
                copyOnWrite();
                AdRevenueData.access$1700((AdRevenueData) this.instance, r3);
                return this;
            }

            public Builder setAdUnitId(String r3) {
                copyOnWrite();
                AdRevenueData.access$1100((AdRevenueData) this.instance, r3);
                return this;
            }

            public Builder setAdUnitIdBytes(ByteString r3) {
                copyOnWrite();
                AdRevenueData.access$1300((AdRevenueData) this.instance, r3);
                return this;
            }

            public Builder setCountryCode(String r3) {
                copyOnWrite();
                AdRevenueData.access$500((AdRevenueData) this.instance, r3);
                return this;
            }

            public Builder setCountryCodeBytes(ByteString r3) {
                copyOnWrite();
                AdRevenueData.access$700((AdRevenueData) this.instance, r3);
                return this;
            }

            public Builder setEventId(ByteString r3) {
                copyOnWrite();
                AdRevenueData.access$100((AdRevenueData) this.instance, r3);
                return this;
            }

            public Builder setNetworkName(String r3) {
                copyOnWrite();
                AdRevenueData.access$800((AdRevenueData) this.instance, r3);
                return this;
            }

            public Builder setNetworkNameBytes(ByteString r3) {
                copyOnWrite();
                AdRevenueData.access$1000((AdRevenueData) this.instance, r3);
                return this;
            }

            public Builder setRevenue(double r3) {
                copyOnWrite();
                AdRevenueData.access$300((AdRevenueData) this.instance, r3);
                return this;
            }

            public Builder setThirdPartyAdPlacementId(String r3) {
                copyOnWrite();
                AdRevenueData.access$1400((AdRevenueData) this.instance, r3);
                return this;
            }

            public Builder setThirdPartyAdPlacementIdBytes(ByteString r3) {
                copyOnWrite();
                AdRevenueData.access$1600((AdRevenueData) this.instance, r3);
                return this;
            }

            private Builder() {
                super(AdRevenueData.access$000());
            }
        }

        static {
            AdRevenueData r3 = new AdRevenueData();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(AdRevenueData.class, r3);
        }

        private AdRevenueData() {
            this.eventId_ = ByteString.EMPTY;
            this.countryCode_ = "";
            this.networkName_ = "";
            this.adUnitId_ = "";
            this.thirdPartyAdPlacementId_ = "";
        }

        static /* synthetic */ AdRevenueData access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(AdRevenueData r3, ByteString r4) {
            r3.setEventId(r4);
        }

        static /* synthetic */ void access$1000(AdRevenueData r3, ByteString r4) {
            r3.setNetworkNameBytes(r4);
        }

        static /* synthetic */ void access$1100(AdRevenueData r3, String r4) {
            r3.setAdUnitId(r4);
        }

        static /* synthetic */ void access$1200(AdRevenueData r3) {
            r3.clearAdUnitId();
        }

        static /* synthetic */ void access$1300(AdRevenueData r3, ByteString r4) {
            r3.setAdUnitIdBytes(r4);
        }

        static /* synthetic */ void access$1400(AdRevenueData r3, String r4) {
            r3.setThirdPartyAdPlacementId(r4);
        }

        static /* synthetic */ void access$1500(AdRevenueData r3) {
            r3.clearThirdPartyAdPlacementId();
        }

        static /* synthetic */ void access$1600(AdRevenueData r3, ByteString r4) {
            r3.setThirdPartyAdPlacementIdBytes(r4);
        }

        static /* synthetic */ void access$1700(AdRevenueData r3, int r4) {
            r3.setAdFormatValue(r4);
        }

        static /* synthetic */ void access$1800(AdRevenueData r3, AdFormatOuterClass.AdFormat r4) {
            r3.setAdFormat(r4);
        }

        static /* synthetic */ void access$1900(AdRevenueData r3) {
            r3.clearAdFormat();
        }

        static /* synthetic */ void access$200(AdRevenueData r3) {
            r3.clearEventId();
        }

        static /* synthetic */ void access$300(AdRevenueData r3, double r4) {
            r3.setRevenue(r4);
        }

        static /* synthetic */ void access$400(AdRevenueData r3) {
            r3.clearRevenue();
        }

        static /* synthetic */ void access$500(AdRevenueData r3, String r4) {
            r3.setCountryCode(r4);
        }

        static /* synthetic */ void access$600(AdRevenueData r3) {
            r3.clearCountryCode();
        }

        static /* synthetic */ void access$700(AdRevenueData r3, ByteString r4) {
            r3.setCountryCodeBytes(r4);
        }

        static /* synthetic */ void access$800(AdRevenueData r3, String r4) {
            r3.setNetworkName(r4);
        }

        static /* synthetic */ void access$900(AdRevenueData r3) {
            r3.clearNetworkName();
        }

        private void clearAdFormat() {
            this.adFormat_ = 0;
        }

        private void clearAdUnitId() {
            this.bitField0_ &= -9;
            this.adUnitId_ = getDefaultInstance().getAdUnitId();
        }

        private void clearCountryCode() {
            this.bitField0_ &= -3;
            this.countryCode_ = getDefaultInstance().getCountryCode();
        }

        private void clearEventId() {
            this.eventId_ = getDefaultInstance().getEventId();
        }

        private void clearNetworkName() {
            this.bitField0_ &= -5;
            this.networkName_ = getDefaultInstance().getNetworkName();
        }

        private void clearRevenue() {
            this.bitField0_ &= -2;
            this.revenue_ = 0.0d;
        }

        private void clearThirdPartyAdPlacementId() {
            this.bitField0_ &= -17;
            this.thirdPartyAdPlacementId_ = getDefaultInstance().getThirdPartyAdPlacementId();
        }

        public static AdRevenueData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AdRevenueData parseDelimitedFrom(InputStream r3) throws IOException {
            return (AdRevenueData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdRevenueData parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (AdRevenueData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<AdRevenueData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdFormat(AdFormatOuterClass.AdFormat r3) {
            this.adFormat_ = r3.getNumber();
        }

        private void setAdFormatValue(int r3) {
            this.adFormat_ = r3;
        }

        private void setAdUnitId(String r3) {
            r3.getClass();
            this.bitField0_ |= 8;
            this.adUnitId_ = r3;
        }

        private void setAdUnitIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.adUnitId_ = r3.toStringUtf8();
            this.bitField0_ |= 8;
        }

        private void setCountryCode(String r3) {
            r3.getClass();
            this.bitField0_ |= 2;
            this.countryCode_ = r3;
        }

        private void setCountryCodeBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.countryCode_ = r3.toStringUtf8();
            this.bitField0_ |= 2;
        }

        private void setEventId(ByteString r3) {
            r3.getClass();
            this.eventId_ = r3;
        }

        private void setNetworkName(String r3) {
            r3.getClass();
            this.bitField0_ |= 4;
            this.networkName_ = r3;
        }

        private void setNetworkNameBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.networkName_ = r3.toStringUtf8();
            this.bitField0_ |= 4;
        }

        private void setRevenue(double r3) {
            this.bitField0_ |= 1;
            this.revenue_ = r3;
        }

        private void setThirdPartyAdPlacementId(String r3) {
            r3.getClass();
            this.bitField0_ |= 16;
            this.thirdPartyAdPlacementId_ = r3;
        }

        private void setThirdPartyAdPlacementIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.thirdPartyAdPlacementId_ = r3.toStringUtf8();
            this.bitField0_ |= 16;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r9, Object r10, Object r11) {
            AnonymousClass1 r12 = null;
            switch(AnonymousClass1.f81825a[r9.ordinal()]) {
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
            Parser<AdRevenueData> r13 = PARSER;
            if (r13 == null) goto L12;
            return r13;
        L12:
            monitor-enter(AdRevenueData.class);
            Parser r14 = PARSER;     // Catch: Throwable -> L16
            if (r14 != null) goto L18;
            r14 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r14;     // Catch: Throwable -> L16
        L18:
            monitor-exit(AdRevenueData.class);     // Catch: Throwable -> L16
            return r14;
        L16:
            th = move-exception;
            throw th;
        L25:
            AdRevenueData r15 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r15, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\n\u0002က\u0000\u0003ለ\u0001\u0004ለ\u0002\u0005ለ\u0003\u0006ለ\u0004\u0007\f", new Object[]{"bitField0_", "eventId_", "revenue_", "countryCode_", "networkName_", "adUnitId_", "thirdPartyAdPlacementId_", "adFormat_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r12);
        L30:
            return new AdRevenueData();
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public AdFormatOuterClass.AdFormat getAdFormat() {
            AdFormatOuterClass.AdFormat r3 = AdFormatOuterClass.AdFormat.forNumber(this.adFormat_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return AdFormatOuterClass.AdFormat.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public int getAdFormatValue() {
            return this.adFormat_;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public String getAdUnitId() {
            return this.adUnitId_;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public ByteString getAdUnitIdBytes() {
            return ByteString.copyFromUtf8(this.adUnitId_);
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public String getCountryCode() {
            return this.countryCode_;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public ByteString getCountryCodeBytes() {
            return ByteString.copyFromUtf8(this.countryCode_);
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public ByteString getEventId() {
            return this.eventId_;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public String getNetworkName() {
            return this.networkName_;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public ByteString getNetworkNameBytes() {
            return ByteString.copyFromUtf8(this.networkName_);
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public double getRevenue() {
            return this.revenue_;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public String getThirdPartyAdPlacementId() {
            return this.thirdPartyAdPlacementId_;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public ByteString getThirdPartyAdPlacementIdBytes() {
            return ByteString.copyFromUtf8(this.thirdPartyAdPlacementId_);
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public boolean hasAdUnitId() {
            if ((this.bitField0_ & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public boolean hasCountryCode() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public boolean hasNetworkName() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public boolean hasRevenue() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueDataOrBuilder
        public boolean hasThirdPartyAdPlacementId() {
            if ((this.bitField0_ & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public static Builder newBuilder(AdRevenueData r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static AdRevenueData parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdRevenueData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdRevenueData parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdRevenueData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdRevenueData parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (AdRevenueData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdRevenueData parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdRevenueData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdRevenueData parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (AdRevenueData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdRevenueData parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdRevenueData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdRevenueData parseFrom(InputStream r3) throws IOException {
            return (AdRevenueData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdRevenueData parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdRevenueData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdRevenueData parseFrom(CodedInputStream r3) throws IOException {
            return (AdRevenueData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdRevenueData parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdRevenueData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface AdRevenueDataOrBuilder extends MessageLiteOrBuilder {
        AdFormatOuterClass.AdFormat getAdFormat();

        int getAdFormatValue();

        String getAdUnitId();

        ByteString getAdUnitIdBytes();

        String getCountryCode();

        ByteString getCountryCodeBytes();

        ByteString getEventId();

        String getNetworkName();

        ByteString getNetworkNameBytes();

        double getRevenue();

        String getThirdPartyAdPlacementId();

        ByteString getThirdPartyAdPlacementIdBytes();

        boolean hasAdUnitId();

        boolean hasCountryCode();

        boolean hasNetworkName();

        boolean hasRevenue();

        boolean hasThirdPartyAdPlacementId();
    }

    public static final class AdRevenueEventRequest extends GeneratedMessageLite<AdRevenueEventRequest, Builder> implements AdRevenueEventRequestOrBuilder {
        public static final int AD_REVENUE_DATA_FIELD_NUMBER = 3;
        public static final int AD_REVENUE_ORIGIN_FIELD_NUMBER = 5;
        private static final AdRevenueEventRequest DEFAULT_INSTANCE = null;
        public static final int DYNAMIC_DEVICE_INFO_FIELD_NUMBER = 2;
        public static final int MEDIATION_PROVIDER_FIELD_NUMBER = 4;
        private static volatile Parser<AdRevenueEventRequest> PARSER = null;
        public static final int STATIC_DEVICE_INFO_FIELD_NUMBER = 1;
        private AdRevenueData adRevenueData_;
        private int adRevenueOrigin_;
        private int bitField0_;
        private DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo_;
        private int mediationProvider_;
        private StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo_;

        public static final class Builder extends GeneratedMessageLite.Builder<AdRevenueEventRequest, Builder> implements AdRevenueEventRequestOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearAdRevenueData() {
                copyOnWrite();
                AdRevenueEventRequest.access$3000((AdRevenueEventRequest) this.instance);
                return this;
            }

            public Builder clearAdRevenueOrigin() {
                copyOnWrite();
                AdRevenueEventRequest.access$3600((AdRevenueEventRequest) this.instance);
                return this;
            }

            public Builder clearDynamicDeviceInfo() {
                copyOnWrite();
                AdRevenueEventRequest.access$2700((AdRevenueEventRequest) this.instance);
                return this;
            }

            public Builder clearMediationProvider() {
                copyOnWrite();
                AdRevenueEventRequest.access$3300((AdRevenueEventRequest) this.instance);
                return this;
            }

            public Builder clearStaticDeviceInfo() {
                copyOnWrite();
                AdRevenueEventRequest.access$2400((AdRevenueEventRequest) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
            public AdRevenueData getAdRevenueData() {
                return ((AdRevenueEventRequest) this.instance).getAdRevenueData();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
            public AdRevenueOrigin getAdRevenueOrigin() {
                return ((AdRevenueEventRequest) this.instance).getAdRevenueOrigin();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
            public int getAdRevenueOriginValue() {
                return ((AdRevenueEventRequest) this.instance).getAdRevenueOriginValue();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
            public DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo() {
                return ((AdRevenueEventRequest) this.instance).getDynamicDeviceInfo();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
            public ClientInfoOuterClass.MediationProvider getMediationProvider() {
                return ((AdRevenueEventRequest) this.instance).getMediationProvider();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
            public int getMediationProviderValue() {
                return ((AdRevenueEventRequest) this.instance).getMediationProviderValue();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
            public StaticDeviceInfoOuterClass.StaticDeviceInfo getStaticDeviceInfo() {
                return ((AdRevenueEventRequest) this.instance).getStaticDeviceInfo();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
            public boolean hasAdRevenueData() {
                return ((AdRevenueEventRequest) this.instance).hasAdRevenueData();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
            public boolean hasDynamicDeviceInfo() {
                return ((AdRevenueEventRequest) this.instance).hasDynamicDeviceInfo();
            }

            @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
            public boolean hasStaticDeviceInfo() {
                return ((AdRevenueEventRequest) this.instance).hasStaticDeviceInfo();
            }

            public Builder mergeAdRevenueData(AdRevenueData r3) {
                copyOnWrite();
                AdRevenueEventRequest.access$2900((AdRevenueEventRequest) this.instance, r3);
                return this;
            }

            public Builder mergeDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo r3) {
                copyOnWrite();
                AdRevenueEventRequest.access$2600((AdRevenueEventRequest) this.instance, r3);
                return this;
            }

            public Builder mergeStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo r3) {
                copyOnWrite();
                AdRevenueEventRequest.access$2300((AdRevenueEventRequest) this.instance, r3);
                return this;
            }

            public Builder setAdRevenueData(AdRevenueData r3) {
                copyOnWrite();
                AdRevenueEventRequest.access$2800((AdRevenueEventRequest) this.instance, r3);
                return this;
            }

            public Builder setAdRevenueOrigin(AdRevenueOrigin r3) {
                copyOnWrite();
                AdRevenueEventRequest.access$3500((AdRevenueEventRequest) this.instance, r3);
                return this;
            }

            public Builder setAdRevenueOriginValue(int r3) {
                copyOnWrite();
                AdRevenueEventRequest.access$3400((AdRevenueEventRequest) this.instance, r3);
                return this;
            }

            public Builder setDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo r3) {
                copyOnWrite();
                AdRevenueEventRequest.access$2500((AdRevenueEventRequest) this.instance, r3);
                return this;
            }

            public Builder setMediationProvider(ClientInfoOuterClass.MediationProvider r3) {
                copyOnWrite();
                AdRevenueEventRequest.access$3200((AdRevenueEventRequest) this.instance, r3);
                return this;
            }

            public Builder setMediationProviderValue(int r3) {
                copyOnWrite();
                AdRevenueEventRequest.access$3100((AdRevenueEventRequest) this.instance, r3);
                return this;
            }

            public Builder setStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo r3) {
                copyOnWrite();
                AdRevenueEventRequest.access$2200((AdRevenueEventRequest) this.instance, r3);
                return this;
            }

            private Builder() {
                super(AdRevenueEventRequest.access$2100());
            }

            public Builder setAdRevenueData(AdRevenueData.Builder r3) {
                copyOnWrite();
                AdRevenueEventRequest.access$2800((AdRevenueEventRequest) this.instance, r3.build());
                return this;
            }

            public Builder setDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo.Builder r3) {
                copyOnWrite();
                AdRevenueEventRequest.access$2500((AdRevenueEventRequest) this.instance, r3.build());
                return this;
            }

            public Builder setStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo.Builder r3) {
                copyOnWrite();
                AdRevenueEventRequest.access$2200((AdRevenueEventRequest) this.instance, r3.build());
                return this;
            }
        }

        static {
            AdRevenueEventRequest r3 = new AdRevenueEventRequest();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(AdRevenueEventRequest.class, r3);
        }

        private AdRevenueEventRequest() {
        }

        static /* synthetic */ AdRevenueEventRequest access$2100() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$2200(AdRevenueEventRequest r3, StaticDeviceInfoOuterClass.StaticDeviceInfo r4) {
            r3.setStaticDeviceInfo(r4);
        }

        static /* synthetic */ void access$2300(AdRevenueEventRequest r3, StaticDeviceInfoOuterClass.StaticDeviceInfo r4) {
            r3.mergeStaticDeviceInfo(r4);
        }

        static /* synthetic */ void access$2400(AdRevenueEventRequest r3) {
            r3.clearStaticDeviceInfo();
        }

        static /* synthetic */ void access$2500(AdRevenueEventRequest r3, DynamicDeviceInfoOuterClass.DynamicDeviceInfo r4) {
            r3.setDynamicDeviceInfo(r4);
        }

        static /* synthetic */ void access$2600(AdRevenueEventRequest r3, DynamicDeviceInfoOuterClass.DynamicDeviceInfo r4) {
            r3.mergeDynamicDeviceInfo(r4);
        }

        static /* synthetic */ void access$2700(AdRevenueEventRequest r3) {
            r3.clearDynamicDeviceInfo();
        }

        static /* synthetic */ void access$2800(AdRevenueEventRequest r3, AdRevenueData r4) {
            r3.setAdRevenueData(r4);
        }

        static /* synthetic */ void access$2900(AdRevenueEventRequest r3, AdRevenueData r4) {
            r3.mergeAdRevenueData(r4);
        }

        static /* synthetic */ void access$3000(AdRevenueEventRequest r3) {
            r3.clearAdRevenueData();
        }

        static /* synthetic */ void access$3100(AdRevenueEventRequest r3, int r4) {
            r3.setMediationProviderValue(r4);
        }

        static /* synthetic */ void access$3200(AdRevenueEventRequest r3, ClientInfoOuterClass.MediationProvider r4) {
            r3.setMediationProvider(r4);
        }

        static /* synthetic */ void access$3300(AdRevenueEventRequest r3) {
            r3.clearMediationProvider();
        }

        static /* synthetic */ void access$3400(AdRevenueEventRequest r3, int r4) {
            r3.setAdRevenueOriginValue(r4);
        }

        static /* synthetic */ void access$3500(AdRevenueEventRequest r3, AdRevenueOrigin r4) {
            r3.setAdRevenueOrigin(r4);
        }

        static /* synthetic */ void access$3600(AdRevenueEventRequest r3) {
            r3.clearAdRevenueOrigin();
        }

        private void clearAdRevenueData() {
            this.adRevenueData_ = null;
            this.bitField0_ &= -5;
        }

        private void clearAdRevenueOrigin() {
            this.adRevenueOrigin_ = 0;
        }

        private void clearDynamicDeviceInfo() {
            this.dynamicDeviceInfo_ = null;
            this.bitField0_ &= -3;
        }

        private void clearMediationProvider() {
            this.mediationProvider_ = 0;
        }

        private void clearStaticDeviceInfo() {
            this.staticDeviceInfo_ = null;
            this.bitField0_ &= -2;
        }

        public static AdRevenueEventRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeAdRevenueData(AdRevenueData r3) {
            r3.getClass();
            AdRevenueData r4 = this.adRevenueData_;
            if (r4 != null) goto L5;
        L7:
            this.adRevenueData_ = r3;
        L8:
            this.bitField0_ |= 4;
            return;
        L5:
            if (r4 == AdRevenueData.getDefaultInstance()) goto L7;
            this.adRevenueData_ = AdRevenueData.newBuilder(this.adRevenueData_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo r3) {
            r3.getClass();
            DynamicDeviceInfoOuterClass.DynamicDeviceInfo r4 = this.dynamicDeviceInfo_;
            if (r4 != null) goto L5;
        L7:
            this.dynamicDeviceInfo_ = r3;
        L8:
            this.bitField0_ |= 2;
            return;
        L5:
            if (r4 == DynamicDeviceInfoOuterClass.DynamicDeviceInfo.getDefaultInstance()) goto L7;
            this.dynamicDeviceInfo_ = DynamicDeviceInfoOuterClass.DynamicDeviceInfo.newBuilder(this.dynamicDeviceInfo_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo r3) {
            r3.getClass();
            StaticDeviceInfoOuterClass.StaticDeviceInfo r4 = this.staticDeviceInfo_;
            if (r4 != null) goto L5;
        L7:
            this.staticDeviceInfo_ = r3;
        L8:
            this.bitField0_ |= 1;
            return;
        L5:
            if (r4 == StaticDeviceInfoOuterClass.StaticDeviceInfo.getDefaultInstance()) goto L7;
            this.staticDeviceInfo_ = StaticDeviceInfoOuterClass.StaticDeviceInfo.newBuilder(this.staticDeviceInfo_).mergeFrom(r3).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AdRevenueEventRequest parseDelimitedFrom(InputStream r3) throws IOException {
            return (AdRevenueEventRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdRevenueEventRequest parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (AdRevenueEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<AdRevenueEventRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdRevenueData(AdRevenueData r3) {
            r3.getClass();
            this.adRevenueData_ = r3;
            this.bitField0_ |= 4;
        }

        private void setAdRevenueOrigin(AdRevenueOrigin r3) {
            this.adRevenueOrigin_ = r3.getNumber();
        }

        private void setAdRevenueOriginValue(int r3) {
            this.adRevenueOrigin_ = r3;
        }

        private void setDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo r3) {
            r3.getClass();
            this.dynamicDeviceInfo_ = r3;
            this.bitField0_ |= 2;
        }

        private void setMediationProvider(ClientInfoOuterClass.MediationProvider r3) {
            this.mediationProvider_ = r3.getNumber();
        }

        private void setMediationProviderValue(int r3) {
            this.mediationProvider_ = r3;
        }

        private void setStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo r3) {
            r3.getClass();
            this.staticDeviceInfo_ = r3;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r7, Object r8, Object r9) {
            AnonymousClass1 r10 = null;
            switch(AnonymousClass1.f81825a[r7.ordinal()]) {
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
            Parser<AdRevenueEventRequest> r11 = PARSER;
            if (r11 == null) goto L12;
            return r11;
        L12:
            monitor-enter(AdRevenueEventRequest.class);
            Parser r12 = PARSER;     // Catch: Throwable -> L16
            if (r12 != null) goto L18;
            r12 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r12;     // Catch: Throwable -> L16
        L18:
            monitor-exit(AdRevenueEventRequest.class);     // Catch: Throwable -> L16
            return r12;
        L16:
            th = move-exception;
            throw th;
        L25:
            AdRevenueEventRequest r13 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r13, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004\f\u0005\f", new Object[]{"bitField0_", "staticDeviceInfo_", "dynamicDeviceInfo_", "adRevenueData_", "mediationProvider_", "adRevenueOrigin_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r10);
        L30:
            return new AdRevenueEventRequest();
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
        public AdRevenueData getAdRevenueData() {
            AdRevenueData r3 = this.adRevenueData_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return AdRevenueData.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
        public AdRevenueOrigin getAdRevenueOrigin() {
            AdRevenueOrigin r3 = AdRevenueOrigin.forNumber(this.adRevenueOrigin_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return AdRevenueOrigin.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
        public int getAdRevenueOriginValue() {
            return this.adRevenueOrigin_;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
        public DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo() {
            DynamicDeviceInfoOuterClass.DynamicDeviceInfo r3 = this.dynamicDeviceInfo_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return DynamicDeviceInfoOuterClass.DynamicDeviceInfo.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
        public ClientInfoOuterClass.MediationProvider getMediationProvider() {
            ClientInfoOuterClass.MediationProvider r3 = ClientInfoOuterClass.MediationProvider.forNumber(this.mediationProvider_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return ClientInfoOuterClass.MediationProvider.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
        public int getMediationProviderValue() {
            return this.mediationProvider_;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
        public StaticDeviceInfoOuterClass.StaticDeviceInfo getStaticDeviceInfo() {
            StaticDeviceInfoOuterClass.StaticDeviceInfo r3 = this.staticDeviceInfo_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return StaticDeviceInfoOuterClass.StaticDeviceInfo.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
        public boolean hasAdRevenueData() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
        public boolean hasDynamicDeviceInfo() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequestOrBuilder
        public boolean hasStaticDeviceInfo() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public static Builder newBuilder(AdRevenueEventRequest r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static AdRevenueEventRequest parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdRevenueEventRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdRevenueEventRequest parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdRevenueEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdRevenueEventRequest parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (AdRevenueEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdRevenueEventRequest parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdRevenueEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdRevenueEventRequest parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (AdRevenueEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdRevenueEventRequest parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdRevenueEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdRevenueEventRequest parseFrom(InputStream r3) throws IOException {
            return (AdRevenueEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdRevenueEventRequest parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdRevenueEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdRevenueEventRequest parseFrom(CodedInputStream r3) throws IOException {
            return (AdRevenueEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdRevenueEventRequest parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdRevenueEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface AdRevenueEventRequestOrBuilder extends MessageLiteOrBuilder {
        AdRevenueData getAdRevenueData();

        AdRevenueOrigin getAdRevenueOrigin();

        int getAdRevenueOriginValue();

        DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo();

        ClientInfoOuterClass.MediationProvider getMediationProvider();

        int getMediationProviderValue();

        StaticDeviceInfoOuterClass.StaticDeviceInfo getStaticDeviceInfo();

        boolean hasAdRevenueData();

        boolean hasDynamicDeviceInfo();

        boolean hasStaticDeviceInfo();
    }

    public static final enum AdRevenueOrigin extends Enum<AdRevenueOrigin> implements Internal.EnumLite {
        private static final /* synthetic */ AdRevenueOrigin[] $VALUES = null;
        public static final AdRevenueOrigin AD_REVENUE_ORIGIN_AUTOMATIC_COLLECTION = null;
        public static final int AD_REVENUE_ORIGIN_AUTOMATIC_COLLECTION_VALUE = 1;
        public static final AdRevenueOrigin AD_REVENUE_ORIGIN_MANUAL_COLLECTION = null;
        public static final int AD_REVENUE_ORIGIN_MANUAL_COLLECTION_VALUE = 2;
        public static final AdRevenueOrigin AD_REVENUE_ORIGIN_UNSPECIFIED = null;
        public static final int AD_REVENUE_ORIGIN_UNSPECIFIED_VALUE = 0;
        public static final AdRevenueOrigin UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<AdRevenueOrigin> internalValueMap = null;
        private final int value;

        private static final class AdRevenueOriginVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81826a = null;

            static {
                f81826a = new AdRevenueOriginVerifier();
            }

            private AdRevenueOriginVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (AdRevenueOrigin.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ AdRevenueOrigin[] $values() {
            return new AdRevenueOrigin[]{AD_REVENUE_ORIGIN_UNSPECIFIED, AD_REVENUE_ORIGIN_AUTOMATIC_COLLECTION, AD_REVENUE_ORIGIN_MANUAL_COLLECTION, UNRECOGNIZED};
        }

        static {
            AD_REVENUE_ORIGIN_UNSPECIFIED = new AdRevenueOrigin("AD_REVENUE_ORIGIN_UNSPECIFIED", 0, 0);
            AD_REVENUE_ORIGIN_AUTOMATIC_COLLECTION = new AdRevenueOrigin("AD_REVENUE_ORIGIN_AUTOMATIC_COLLECTION", 1, 1);
            AD_REVENUE_ORIGIN_MANUAL_COLLECTION = new AdRevenueOrigin("AD_REVENUE_ORIGIN_MANUAL_COLLECTION", 2, 2);
            UNRECOGNIZED = new AdRevenueOrigin("UNRECOGNIZED", 3, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private AdRevenueOrigin(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static AdRevenueOrigin forNumber(int r3) {
            if (r3 == 0) goto L14;
            if (r3 == 1) goto L12;
            if (r3 == 2) goto L10;
            return null;
        L10:
            return AD_REVENUE_ORIGIN_MANUAL_COLLECTION;
        L12:
            return AD_REVENUE_ORIGIN_AUTOMATIC_COLLECTION;
        L14:
            return AD_REVENUE_ORIGIN_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<AdRevenueOrigin> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return AdRevenueOriginVerifier.f81826a;
        }

        public static AdRevenueOrigin valueOf(String r3) {
            return (AdRevenueOrigin) Enum.valueOf(AdRevenueOrigin.class, r3);
        }

        public static AdRevenueOrigin[] values() {
            return (AdRevenueOrigin[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static AdRevenueOrigin valueOf(int r3) {
            return forNumber(r3);
        }
    }

    static {
    }

    private AdRevenueEventRequestOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
