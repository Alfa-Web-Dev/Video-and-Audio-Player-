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
public final class TestDataOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.TestDataOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81888a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81888a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81888a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81888a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81888a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81888a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81888a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81888a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class TestData extends GeneratedMessageLite<TestData, Builder> implements TestDataOrBuilder {
        private static final TestData DEFAULT_INSTANCE = null;
        public static final int FORCE_CAMPAIGN_ID_FIELD_NUMBER = 1;
        public static final int FORCE_COUNTRY_FIELD_NUMBER = 2;
        public static final int FORCE_COUNTRY_SUBDIVISION_FIELD_NUMBER = 3;
        public static final int FORCE_EXCHANGE_TEST_MODE_FIELD_NUMBER = 4;
        public static final int FORCE_GEO_KEY_FIELD_NUMBER = 5;
        private static volatile Parser<TestData> PARSER;
        private int bitField0_;
        private String forceCampaignId_;
        private String forceCountrySubdivision_;
        private String forceCountry_;
        private int forceExchangeTestMode_;
        private String forceGeoKey_;

        public static final class Builder extends GeneratedMessageLite.Builder<TestData, Builder> implements TestDataOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearForceCampaignId() {
                copyOnWrite();
                TestData.access$200((TestData) this.instance);
                return this;
            }

            public Builder clearForceCountry() {
                copyOnWrite();
                TestData.access$500((TestData) this.instance);
                return this;
            }

            public Builder clearForceCountrySubdivision() {
                copyOnWrite();
                TestData.access$800((TestData) this.instance);
                return this;
            }

            public Builder clearForceExchangeTestMode() {
                copyOnWrite();
                TestData.access$1100((TestData) this.instance);
                return this;
            }

            public Builder clearForceGeoKey() {
                copyOnWrite();
                TestData.access$1300((TestData) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public String getForceCampaignId() {
                return ((TestData) this.instance).getForceCampaignId();
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public ByteString getForceCampaignIdBytes() {
                return ((TestData) this.instance).getForceCampaignIdBytes();
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public String getForceCountry() {
                return ((TestData) this.instance).getForceCountry();
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public ByteString getForceCountryBytes() {
                return ((TestData) this.instance).getForceCountryBytes();
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public String getForceCountrySubdivision() {
                return ((TestData) this.instance).getForceCountrySubdivision();
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public ByteString getForceCountrySubdivisionBytes() {
                return ((TestData) this.instance).getForceCountrySubdivisionBytes();
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public int getForceExchangeTestMode() {
                return ((TestData) this.instance).getForceExchangeTestMode();
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public String getForceGeoKey() {
                return ((TestData) this.instance).getForceGeoKey();
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public ByteString getForceGeoKeyBytes() {
                return ((TestData) this.instance).getForceGeoKeyBytes();
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public boolean hasForceCampaignId() {
                return ((TestData) this.instance).hasForceCampaignId();
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public boolean hasForceCountry() {
                return ((TestData) this.instance).hasForceCountry();
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public boolean hasForceCountrySubdivision() {
                return ((TestData) this.instance).hasForceCountrySubdivision();
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public boolean hasForceExchangeTestMode() {
                return ((TestData) this.instance).hasForceExchangeTestMode();
            }

            @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
            public boolean hasForceGeoKey() {
                return ((TestData) this.instance).hasForceGeoKey();
            }

            public Builder setForceCampaignId(String r3) {
                copyOnWrite();
                TestData.access$100((TestData) this.instance, r3);
                return this;
            }

            public Builder setForceCampaignIdBytes(ByteString r3) {
                copyOnWrite();
                TestData.access$300((TestData) this.instance, r3);
                return this;
            }

            public Builder setForceCountry(String r3) {
                copyOnWrite();
                TestData.access$400((TestData) this.instance, r3);
                return this;
            }

            public Builder setForceCountryBytes(ByteString r3) {
                copyOnWrite();
                TestData.access$600((TestData) this.instance, r3);
                return this;
            }

            public Builder setForceCountrySubdivision(String r3) {
                copyOnWrite();
                TestData.access$700((TestData) this.instance, r3);
                return this;
            }

            public Builder setForceCountrySubdivisionBytes(ByteString r3) {
                copyOnWrite();
                TestData.access$900((TestData) this.instance, r3);
                return this;
            }

            public Builder setForceExchangeTestMode(int r3) {
                copyOnWrite();
                TestData.access$1000((TestData) this.instance, r3);
                return this;
            }

            public Builder setForceGeoKey(String r3) {
                copyOnWrite();
                TestData.access$1200((TestData) this.instance, r3);
                return this;
            }

            public Builder setForceGeoKeyBytes(ByteString r3) {
                copyOnWrite();
                TestData.access$1400((TestData) this.instance, r3);
                return this;
            }

            private Builder() {
                super(TestData.access$000());
            }
        }

        static {
            TestData r3 = new TestData();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(TestData.class, r3);
        }

        private TestData() {
            this.forceCampaignId_ = "";
            this.forceCountry_ = "";
            this.forceCountrySubdivision_ = "";
            this.forceGeoKey_ = "";
        }

        static /* synthetic */ TestData access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(TestData r3, String r4) {
            r3.setForceCampaignId(r4);
        }

        static /* synthetic */ void access$1000(TestData r3, int r4) {
            r3.setForceExchangeTestMode(r4);
        }

        static /* synthetic */ void access$1100(TestData r3) {
            r3.clearForceExchangeTestMode();
        }

        static /* synthetic */ void access$1200(TestData r3, String r4) {
            r3.setForceGeoKey(r4);
        }

        static /* synthetic */ void access$1300(TestData r3) {
            r3.clearForceGeoKey();
        }

        static /* synthetic */ void access$1400(TestData r3, ByteString r4) {
            r3.setForceGeoKeyBytes(r4);
        }

        static /* synthetic */ void access$200(TestData r3) {
            r3.clearForceCampaignId();
        }

        static /* synthetic */ void access$300(TestData r3, ByteString r4) {
            r3.setForceCampaignIdBytes(r4);
        }

        static /* synthetic */ void access$400(TestData r3, String r4) {
            r3.setForceCountry(r4);
        }

        static /* synthetic */ void access$500(TestData r3) {
            r3.clearForceCountry();
        }

        static /* synthetic */ void access$600(TestData r3, ByteString r4) {
            r3.setForceCountryBytes(r4);
        }

        static /* synthetic */ void access$700(TestData r3, String r4) {
            r3.setForceCountrySubdivision(r4);
        }

        static /* synthetic */ void access$800(TestData r3) {
            r3.clearForceCountrySubdivision();
        }

        static /* synthetic */ void access$900(TestData r3, ByteString r4) {
            r3.setForceCountrySubdivisionBytes(r4);
        }

        private void clearForceCampaignId() {
            this.bitField0_ &= -2;
            this.forceCampaignId_ = getDefaultInstance().getForceCampaignId();
        }

        private void clearForceCountry() {
            this.bitField0_ &= -3;
            this.forceCountry_ = getDefaultInstance().getForceCountry();
        }

        private void clearForceCountrySubdivision() {
            this.bitField0_ &= -5;
            this.forceCountrySubdivision_ = getDefaultInstance().getForceCountrySubdivision();
        }

        private void clearForceExchangeTestMode() {
            this.bitField0_ &= -9;
            this.forceExchangeTestMode_ = 0;
        }

        private void clearForceGeoKey() {
            this.bitField0_ &= -17;
            this.forceGeoKey_ = getDefaultInstance().getForceGeoKey();
        }

        public static TestData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static TestData parseDelimitedFrom(InputStream r3) throws IOException {
            return (TestData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static TestData parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (TestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<TestData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setForceCampaignId(String r3) {
            r3.getClass();
            this.bitField0_ |= 1;
            this.forceCampaignId_ = r3;
        }

        private void setForceCampaignIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.forceCampaignId_ = r3.toStringUtf8();
            this.bitField0_ |= 1;
        }

        private void setForceCountry(String r3) {
            r3.getClass();
            this.bitField0_ |= 2;
            this.forceCountry_ = r3;
        }

        private void setForceCountryBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.forceCountry_ = r3.toStringUtf8();
            this.bitField0_ |= 2;
        }

        private void setForceCountrySubdivision(String r3) {
            r3.getClass();
            this.bitField0_ |= 4;
            this.forceCountrySubdivision_ = r3;
        }

        private void setForceCountrySubdivisionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.forceCountrySubdivision_ = r3.toStringUtf8();
            this.bitField0_ |= 4;
        }

        private void setForceExchangeTestMode(int r3) {
            this.bitField0_ |= 8;
            this.forceExchangeTestMode_ = r3;
        }

        private void setForceGeoKey(String r3) {
            r3.getClass();
            this.bitField0_ |= 16;
            this.forceGeoKey_ = r3;
        }

        private void setForceGeoKeyBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.forceGeoKey_ = r3.toStringUtf8();
            this.bitField0_ |= 16;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r7, Object r8, Object r9) {
            AnonymousClass1 r10 = null;
            switch(AnonymousClass1.f81888a[r7.ordinal()]) {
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
            Parser<TestData> r11 = PARSER;
            if (r11 == null) goto L12;
            return r11;
        L12:
            monitor-enter(TestData.class);
            Parser r12 = PARSER;     // Catch: Throwable -> L16
            if (r12 != null) goto L18;
            r12 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r12;     // Catch: Throwable -> L16
        L18:
            monitor-exit(TestData.class);     // Catch: Throwable -> L16
            return r12;
        L16:
            th = move-exception;
            throw th;
        L25:
            TestData r13 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r13, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ဋ\u0003\u0005ለ\u0004", new Object[]{"bitField0_", "forceCampaignId_", "forceCountry_", "forceCountrySubdivision_", "forceExchangeTestMode_", "forceGeoKey_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r10);
        L30:
            return new TestData();
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public String getForceCampaignId() {
            return this.forceCampaignId_;
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public ByteString getForceCampaignIdBytes() {
            return ByteString.copyFromUtf8(this.forceCampaignId_);
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public String getForceCountry() {
            return this.forceCountry_;
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public ByteString getForceCountryBytes() {
            return ByteString.copyFromUtf8(this.forceCountry_);
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public String getForceCountrySubdivision() {
            return this.forceCountrySubdivision_;
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public ByteString getForceCountrySubdivisionBytes() {
            return ByteString.copyFromUtf8(this.forceCountrySubdivision_);
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public int getForceExchangeTestMode() {
            return this.forceExchangeTestMode_;
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public String getForceGeoKey() {
            return this.forceGeoKey_;
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public ByteString getForceGeoKeyBytes() {
            return ByteString.copyFromUtf8(this.forceGeoKey_);
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public boolean hasForceCampaignId() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public boolean hasForceCountry() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public boolean hasForceCountrySubdivision() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public boolean hasForceExchangeTestMode() {
            if ((this.bitField0_ & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.TestDataOuterClass.TestDataOrBuilder
        public boolean hasForceGeoKey() {
            if ((this.bitField0_ & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public static Builder newBuilder(TestData r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static TestData parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (TestData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TestData parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (TestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TestData parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (TestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static TestData parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (TestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TestData parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (TestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static TestData parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (TestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TestData parseFrom(InputStream r3) throws IOException {
            return (TestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static TestData parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (TestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TestData parseFrom(CodedInputStream r3) throws IOException {
            return (TestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static TestData parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (TestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface TestDataOrBuilder extends MessageLiteOrBuilder {
        String getForceCampaignId();

        ByteString getForceCampaignIdBytes();

        String getForceCountry();

        ByteString getForceCountryBytes();

        String getForceCountrySubdivision();

        ByteString getForceCountrySubdivisionBytes();

        int getForceExchangeTestMode();

        String getForceGeoKey();

        ByteString getForceGeoKeyBytes();

        boolean hasForceCampaignId();

        boolean hasForceCountry();

        boolean hasForceCountrySubdivision();

        boolean hasForceExchangeTestMode();

        boolean hasForceGeoKey();
    }

    static {
    }

    private TestDataOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
