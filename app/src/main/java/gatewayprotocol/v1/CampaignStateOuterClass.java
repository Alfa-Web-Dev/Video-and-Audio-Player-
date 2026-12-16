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
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class CampaignStateOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.CampaignStateOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81833a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81833a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81833a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81833a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81833a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81833a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81833a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81833a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class Campaign extends GeneratedMessageLite<Campaign, Builder> implements CampaignOrBuilder {
        public static final int DATA_FIELD_NUMBER = 2;
        public static final int DATA_VERSION_FIELD_NUMBER = 1;
        private static final Campaign DEFAULT_INSTANCE = null;
        public static final int IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER = 4;
        public static final int LOAD_TIMESTAMP_FIELD_NUMBER = 5;
        private static volatile Parser<Campaign> PARSER = null;
        public static final int PLACEMENT_ID_FIELD_NUMBER = 3;
        public static final int SHOW_TIMESTAMP_FIELD_NUMBER = 6;
        private int bitField0_;
        private int dataVersion_;
        private ByteString data_;
        private ByteString impressionOpportunityId_;
        private TimestampsOuterClass.Timestamps loadTimestamp_;
        private String placementId_;
        private TimestampsOuterClass.Timestamps showTimestamp_;

        public static final class Builder extends GeneratedMessageLite.Builder<Campaign, Builder> implements CampaignOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearData() {
                copyOnWrite();
                Campaign.access$400((Campaign) this.instance);
                return this;
            }

            public Builder clearDataVersion() {
                copyOnWrite();
                Campaign.access$200((Campaign) this.instance);
                return this;
            }

            public Builder clearImpressionOpportunityId() {
                copyOnWrite();
                Campaign.access$900((Campaign) this.instance);
                return this;
            }

            public Builder clearLoadTimestamp() {
                copyOnWrite();
                Campaign.access$1200((Campaign) this.instance);
                return this;
            }

            public Builder clearPlacementId() {
                copyOnWrite();
                Campaign.access$600((Campaign) this.instance);
                return this;
            }

            public Builder clearShowTimestamp() {
                copyOnWrite();
                Campaign.access$1500((Campaign) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
            public ByteString getData() {
                return ((Campaign) this.instance).getData();
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
            public int getDataVersion() {
                return ((Campaign) this.instance).getDataVersion();
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
            public ByteString getImpressionOpportunityId() {
                return ((Campaign) this.instance).getImpressionOpportunityId();
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
            public TimestampsOuterClass.Timestamps getLoadTimestamp() {
                return ((Campaign) this.instance).getLoadTimestamp();
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
            public String getPlacementId() {
                return ((Campaign) this.instance).getPlacementId();
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
            public ByteString getPlacementIdBytes() {
                return ((Campaign) this.instance).getPlacementIdBytes();
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
            public TimestampsOuterClass.Timestamps getShowTimestamp() {
                return ((Campaign) this.instance).getShowTimestamp();
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
            public boolean hasLoadTimestamp() {
                return ((Campaign) this.instance).hasLoadTimestamp();
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
            public boolean hasShowTimestamp() {
                return ((Campaign) this.instance).hasShowTimestamp();
            }

            public Builder mergeLoadTimestamp(TimestampsOuterClass.Timestamps r3) {
                copyOnWrite();
                Campaign.access$1100((Campaign) this.instance, r3);
                return this;
            }

            public Builder mergeShowTimestamp(TimestampsOuterClass.Timestamps r3) {
                copyOnWrite();
                Campaign.access$1400((Campaign) this.instance, r3);
                return this;
            }

            public Builder setData(ByteString r3) {
                copyOnWrite();
                Campaign.access$300((Campaign) this.instance, r3);
                return this;
            }

            public Builder setDataVersion(int r3) {
                copyOnWrite();
                Campaign.access$100((Campaign) this.instance, r3);
                return this;
            }

            public Builder setImpressionOpportunityId(ByteString r3) {
                copyOnWrite();
                Campaign.access$800((Campaign) this.instance, r3);
                return this;
            }

            public Builder setLoadTimestamp(TimestampsOuterClass.Timestamps r3) {
                copyOnWrite();
                Campaign.access$1000((Campaign) this.instance, r3);
                return this;
            }

            public Builder setPlacementId(String r3) {
                copyOnWrite();
                Campaign.access$500((Campaign) this.instance, r3);
                return this;
            }

            public Builder setPlacementIdBytes(ByteString r3) {
                copyOnWrite();
                Campaign.access$700((Campaign) this.instance, r3);
                return this;
            }

            public Builder setShowTimestamp(TimestampsOuterClass.Timestamps r3) {
                copyOnWrite();
                Campaign.access$1300((Campaign) this.instance, r3);
                return this;
            }

            private Builder() {
                super(Campaign.access$000());
            }

            public Builder setLoadTimestamp(TimestampsOuterClass.Timestamps.Builder r3) {
                copyOnWrite();
                Campaign.access$1000((Campaign) this.instance, r3.build());
                return this;
            }

            public Builder setShowTimestamp(TimestampsOuterClass.Timestamps.Builder r3) {
                copyOnWrite();
                Campaign.access$1300((Campaign) this.instance, r3.build());
                return this;
            }
        }

        static {
            Campaign r3 = new Campaign();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(Campaign.class, r3);
        }

        private Campaign() {
            ByteString r3 = ByteString.EMPTY;
            this.data_ = r3;
            this.placementId_ = "";
            this.impressionOpportunityId_ = r3;
        }

        static /* synthetic */ Campaign access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(Campaign r3, int r4) {
            r3.setDataVersion(r4);
        }

        static /* synthetic */ void access$1000(Campaign r3, TimestampsOuterClass.Timestamps r4) {
            r3.setLoadTimestamp(r4);
        }

        static /* synthetic */ void access$1100(Campaign r3, TimestampsOuterClass.Timestamps r4) {
            r3.mergeLoadTimestamp(r4);
        }

        static /* synthetic */ void access$1200(Campaign r3) {
            r3.clearLoadTimestamp();
        }

        static /* synthetic */ void access$1300(Campaign r3, TimestampsOuterClass.Timestamps r4) {
            r3.setShowTimestamp(r4);
        }

        static /* synthetic */ void access$1400(Campaign r3, TimestampsOuterClass.Timestamps r4) {
            r3.mergeShowTimestamp(r4);
        }

        static /* synthetic */ void access$1500(Campaign r3) {
            r3.clearShowTimestamp();
        }

        static /* synthetic */ void access$200(Campaign r3) {
            r3.clearDataVersion();
        }

        static /* synthetic */ void access$300(Campaign r3, ByteString r4) {
            r3.setData(r4);
        }

        static /* synthetic */ void access$400(Campaign r3) {
            r3.clearData();
        }

        static /* synthetic */ void access$500(Campaign r3, String r4) {
            r3.setPlacementId(r4);
        }

        static /* synthetic */ void access$600(Campaign r3) {
            r3.clearPlacementId();
        }

        static /* synthetic */ void access$700(Campaign r3, ByteString r4) {
            r3.setPlacementIdBytes(r4);
        }

        static /* synthetic */ void access$800(Campaign r3, ByteString r4) {
            r3.setImpressionOpportunityId(r4);
        }

        static /* synthetic */ void access$900(Campaign r3) {
            r3.clearImpressionOpportunityId();
        }

        private void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        private void clearDataVersion() {
            this.dataVersion_ = 0;
        }

        private void clearImpressionOpportunityId() {
            this.impressionOpportunityId_ = getDefaultInstance().getImpressionOpportunityId();
        }

        private void clearLoadTimestamp() {
            this.loadTimestamp_ = null;
            this.bitField0_ &= -2;
        }

        private void clearPlacementId() {
            this.placementId_ = getDefaultInstance().getPlacementId();
        }

        private void clearShowTimestamp() {
            this.showTimestamp_ = null;
            this.bitField0_ &= -3;
        }

        public static Campaign getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeLoadTimestamp(TimestampsOuterClass.Timestamps r3) {
            r3.getClass();
            TimestampsOuterClass.Timestamps r4 = this.loadTimestamp_;
            if (r4 != null) goto L5;
        L7:
            this.loadTimestamp_ = r3;
        L8:
            this.bitField0_ |= 1;
            return;
        L5:
            if (r4 == TimestampsOuterClass.Timestamps.getDefaultInstance()) goto L7;
            this.loadTimestamp_ = TimestampsOuterClass.Timestamps.newBuilder(this.loadTimestamp_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeShowTimestamp(TimestampsOuterClass.Timestamps r3) {
            r3.getClass();
            TimestampsOuterClass.Timestamps r4 = this.showTimestamp_;
            if (r4 != null) goto L5;
        L7:
            this.showTimestamp_ = r3;
        L8:
            this.bitField0_ |= 2;
            return;
        L5:
            if (r4 == TimestampsOuterClass.Timestamps.getDefaultInstance()) goto L7;
            this.showTimestamp_ = TimestampsOuterClass.Timestamps.newBuilder(this.showTimestamp_).mergeFrom(r3).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Campaign parseDelimitedFrom(InputStream r3) throws IOException {
            return (Campaign) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static Campaign parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (Campaign) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<Campaign> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setData(ByteString r3) {
            r3.getClass();
            this.data_ = r3;
        }

        private void setDataVersion(int r3) {
            this.dataVersion_ = r3;
        }

        private void setImpressionOpportunityId(ByteString r3) {
            r3.getClass();
            this.impressionOpportunityId_ = r3;
        }

        private void setLoadTimestamp(TimestampsOuterClass.Timestamps r3) {
            r3.getClass();
            this.loadTimestamp_ = r3;
            this.bitField0_ |= 1;
        }

        private void setPlacementId(String r3) {
            r3.getClass();
            this.placementId_ = r3;
        }

        private void setPlacementIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.placementId_ = r3.toStringUtf8();
        }

        private void setShowTimestamp(TimestampsOuterClass.Timestamps r3) {
            r3.getClass();
            this.showTimestamp_ = r3;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r8, Object r9, Object r10) {
            AnonymousClass1 r11 = null;
            switch(AnonymousClass1.f81833a[r8.ordinal()]) {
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
            Parser<Campaign> r12 = PARSER;
            if (r12 == null) goto L12;
            return r12;
        L12:
            monitor-enter(Campaign.class);
            Parser r13 = PARSER;     // Catch: Throwable -> L16
            if (r13 != null) goto L18;
            r13 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r13;     // Catch: Throwable -> L16
        L18:
            monitor-exit(Campaign.class);     // Catch: Throwable -> L16
            return r13;
        L16:
            th = move-exception;
            throw th;
        L25:
            Campaign r14 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r14, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0002\n\u0003Ȉ\u0004\n\u0005ဉ\u0000\u0006ဉ\u0001", new Object[]{"bitField0_", "dataVersion_", "data_", "placementId_", "impressionOpportunityId_", "loadTimestamp_", "showTimestamp_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r11);
        L30:
            return new Campaign();
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
        public int getDataVersion() {
            return this.dataVersion_;
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
        public ByteString getImpressionOpportunityId() {
            return this.impressionOpportunityId_;
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
        public TimestampsOuterClass.Timestamps getLoadTimestamp() {
            TimestampsOuterClass.Timestamps r3 = this.loadTimestamp_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return TimestampsOuterClass.Timestamps.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
        public String getPlacementId() {
            return this.placementId_;
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
        public ByteString getPlacementIdBytes() {
            return ByteString.copyFromUtf8(this.placementId_);
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
        public TimestampsOuterClass.Timestamps getShowTimestamp() {
            TimestampsOuterClass.Timestamps r3 = this.showTimestamp_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return TimestampsOuterClass.Timestamps.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
        public boolean hasLoadTimestamp() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignOrBuilder
        public boolean hasShowTimestamp() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public static Builder newBuilder(Campaign r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static Campaign parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Campaign) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Campaign parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Campaign) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Campaign parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (Campaign) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Campaign parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Campaign) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Campaign parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (Campaign) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Campaign parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Campaign) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Campaign parseFrom(InputStream r3) throws IOException {
            return (Campaign) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Campaign parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Campaign) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Campaign parseFrom(CodedInputStream r3) throws IOException {
            return (Campaign) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Campaign parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Campaign) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface CampaignOrBuilder extends MessageLiteOrBuilder {
        ByteString getData();

        int getDataVersion();

        ByteString getImpressionOpportunityId();

        TimestampsOuterClass.Timestamps getLoadTimestamp();

        String getPlacementId();

        ByteString getPlacementIdBytes();

        TimestampsOuterClass.Timestamps getShowTimestamp();

        boolean hasLoadTimestamp();

        boolean hasShowTimestamp();
    }

    public static final class CampaignState extends GeneratedMessageLite<CampaignState, Builder> implements CampaignStateOrBuilder {
        private static final CampaignState DEFAULT_INSTANCE = null;
        public static final int LOADED_CAMPAIGNS_FIELD_NUMBER = 1;
        private static volatile Parser<CampaignState> PARSER = null;
        public static final int SHOWN_CAMPAIGNS_FIELD_NUMBER = 2;
        private Internal.ProtobufList<Campaign> loadedCampaigns_;
        private Internal.ProtobufList<Campaign> shownCampaigns_;

        public static final class Builder extends GeneratedMessageLite.Builder<CampaignState, Builder> implements CampaignStateOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder addAllLoadedCampaigns(Iterable<? extends Campaign> r3) {
                copyOnWrite();
                CampaignState.access$2100((CampaignState) this.instance, r3);
                return this;
            }

            public Builder addAllShownCampaigns(Iterable<? extends Campaign> r3) {
                copyOnWrite();
                CampaignState.access$2700((CampaignState) this.instance, r3);
                return this;
            }

            public Builder addLoadedCampaigns(Campaign r3) {
                copyOnWrite();
                CampaignState.access$1900((CampaignState) this.instance, r3);
                return this;
            }

            public Builder addShownCampaigns(Campaign r3) {
                copyOnWrite();
                CampaignState.access$2500((CampaignState) this.instance, r3);
                return this;
            }

            public Builder clearLoadedCampaigns() {
                copyOnWrite();
                CampaignState.access$2200((CampaignState) this.instance);
                return this;
            }

            public Builder clearShownCampaigns() {
                copyOnWrite();
                CampaignState.access$2800((CampaignState) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignStateOrBuilder
            public Campaign getLoadedCampaigns(int r3) {
                return ((CampaignState) this.instance).getLoadedCampaigns(r3);
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignStateOrBuilder
            public int getLoadedCampaignsCount() {
                return ((CampaignState) this.instance).getLoadedCampaignsCount();
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignStateOrBuilder
            public List<Campaign> getLoadedCampaignsList() {
                return Collections.unmodifiableList(((CampaignState) this.instance).getLoadedCampaignsList());
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignStateOrBuilder
            public Campaign getShownCampaigns(int r3) {
                return ((CampaignState) this.instance).getShownCampaigns(r3);
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignStateOrBuilder
            public int getShownCampaignsCount() {
                return ((CampaignState) this.instance).getShownCampaignsCount();
            }

            @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignStateOrBuilder
            public List<Campaign> getShownCampaignsList() {
                return Collections.unmodifiableList(((CampaignState) this.instance).getShownCampaignsList());
            }

            public Builder removeLoadedCampaigns(int r3) {
                copyOnWrite();
                CampaignState.access$2300((CampaignState) this.instance, r3);
                return this;
            }

            public Builder removeShownCampaigns(int r3) {
                copyOnWrite();
                CampaignState.access$2900((CampaignState) this.instance, r3);
                return this;
            }

            public Builder setLoadedCampaigns(int r3, Campaign r4) {
                copyOnWrite();
                CampaignState.access$1800((CampaignState) this.instance, r3, r4);
                return this;
            }

            public Builder setShownCampaigns(int r3, Campaign r4) {
                copyOnWrite();
                CampaignState.access$2400((CampaignState) this.instance, r3, r4);
                return this;
            }

            private Builder() {
                super(CampaignState.access$1700());
            }

            public Builder addLoadedCampaigns(int r3, Campaign r4) {
                copyOnWrite();
                CampaignState.access$2000((CampaignState) this.instance, r3, r4);
                return this;
            }

            public Builder addShownCampaigns(int r3, Campaign r4) {
                copyOnWrite();
                CampaignState.access$2600((CampaignState) this.instance, r3, r4);
                return this;
            }

            public Builder setLoadedCampaigns(int r3, Campaign.Builder r4) {
                copyOnWrite();
                CampaignState.access$1800((CampaignState) this.instance, r3, r4.build());
                return this;
            }

            public Builder setShownCampaigns(int r3, Campaign.Builder r4) {
                copyOnWrite();
                CampaignState.access$2400((CampaignState) this.instance, r3, r4.build());
                return this;
            }

            public Builder addLoadedCampaigns(Campaign.Builder r3) {
                copyOnWrite();
                CampaignState.access$1900((CampaignState) this.instance, r3.build());
                return this;
            }

            public Builder addShownCampaigns(Campaign.Builder r3) {
                copyOnWrite();
                CampaignState.access$2500((CampaignState) this.instance, r3.build());
                return this;
            }

            public Builder addLoadedCampaigns(int r3, Campaign.Builder r4) {
                copyOnWrite();
                CampaignState.access$2000((CampaignState) this.instance, r3, r4.build());
                return this;
            }

            public Builder addShownCampaigns(int r3, Campaign.Builder r4) {
                copyOnWrite();
                CampaignState.access$2600((CampaignState) this.instance, r3, r4.build());
                return this;
            }
        }

        static {
            CampaignState r3 = new CampaignState();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(CampaignState.class, r3);
        }

        private CampaignState() {
            this.loadedCampaigns_ = GeneratedMessageLite.emptyProtobufList();
            this.shownCampaigns_ = GeneratedMessageLite.emptyProtobufList();
        }

        static /* synthetic */ CampaignState access$1700() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$1800(CampaignState r3, int r4, Campaign r5) {
            r3.setLoadedCampaigns(r4, r5);
        }

        static /* synthetic */ void access$1900(CampaignState r3, Campaign r4) {
            r3.addLoadedCampaigns(r4);
        }

        static /* synthetic */ void access$2000(CampaignState r3, int r4, Campaign r5) {
            r3.addLoadedCampaigns(r4, r5);
        }

        static /* synthetic */ void access$2100(CampaignState r3, Iterable r4) {
            r3.addAllLoadedCampaigns(r4);
        }

        static /* synthetic */ void access$2200(CampaignState r3) {
            r3.clearLoadedCampaigns();
        }

        static /* synthetic */ void access$2300(CampaignState r3, int r4) {
            r3.removeLoadedCampaigns(r4);
        }

        static /* synthetic */ void access$2400(CampaignState r3, int r4, Campaign r5) {
            r3.setShownCampaigns(r4, r5);
        }

        static /* synthetic */ void access$2500(CampaignState r3, Campaign r4) {
            r3.addShownCampaigns(r4);
        }

        static /* synthetic */ void access$2600(CampaignState r3, int r4, Campaign r5) {
            r3.addShownCampaigns(r4, r5);
        }

        static /* synthetic */ void access$2700(CampaignState r3, Iterable r4) {
            r3.addAllShownCampaigns(r4);
        }

        static /* synthetic */ void access$2800(CampaignState r3) {
            r3.clearShownCampaigns();
        }

        static /* synthetic */ void access$2900(CampaignState r3, int r4) {
            r3.removeShownCampaigns(r4);
        }

        private void addAllLoadedCampaigns(Iterable<? extends Campaign> r3) {
            ensureLoadedCampaignsIsMutable();
            AbstractMessageLite.addAll(r3, this.loadedCampaigns_);
        }

        private void addAllShownCampaigns(Iterable<? extends Campaign> r3) {
            ensureShownCampaignsIsMutable();
            AbstractMessageLite.addAll(r3, this.shownCampaigns_);
        }

        private void addLoadedCampaigns(Campaign r3) {
            r3.getClass();
            ensureLoadedCampaignsIsMutable();
            this.loadedCampaigns_.add(r3);
        }

        private void addShownCampaigns(Campaign r3) {
            r3.getClass();
            ensureShownCampaignsIsMutable();
            this.shownCampaigns_.add(r3);
        }

        private void clearLoadedCampaigns() {
            this.loadedCampaigns_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void clearShownCampaigns() {
            this.shownCampaigns_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureLoadedCampaignsIsMutable() {
            Internal.ProtobufList<Campaign> r3 = this.loadedCampaigns_;
            if (r3.isModifiable() == true) goto L6;
            this.loadedCampaigns_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        private void ensureShownCampaignsIsMutable() {
            Internal.ProtobufList<Campaign> r3 = this.shownCampaigns_;
            if (r3.isModifiable() == true) goto L6;
            this.shownCampaigns_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        public static CampaignState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static CampaignState parseDelimitedFrom(InputStream r3) throws IOException {
            return (CampaignState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static CampaignState parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (CampaignState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<CampaignState> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void removeLoadedCampaigns(int r3) {
            ensureLoadedCampaignsIsMutable();
            this.loadedCampaigns_.remove(r3);
        }

        private void removeShownCampaigns(int r3) {
            ensureShownCampaignsIsMutable();
            this.shownCampaigns_.remove(r3);
        }

        private void setLoadedCampaigns(int r3, Campaign r4) {
            r4.getClass();
            ensureLoadedCampaignsIsMutable();
            this.loadedCampaigns_.set(r3, r4);
        }

        private void setShownCampaigns(int r3, Campaign r4) {
            r4.getClass();
            ensureShownCampaignsIsMutable();
            this.shownCampaigns_.set(r3, r4);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81833a[r3.ordinal()]) {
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
            Parser<CampaignState> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(CampaignState.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(CampaignState.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            CampaignState r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"loadedCampaigns_", Campaign.class, "shownCampaigns_", Campaign.class});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new CampaignState();
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignStateOrBuilder
        public Campaign getLoadedCampaigns(int r3) {
            return this.loadedCampaigns_.get(r3);
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignStateOrBuilder
        public int getLoadedCampaignsCount() {
            return this.loadedCampaigns_.size();
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignStateOrBuilder
        public List<Campaign> getLoadedCampaignsList() {
            return this.loadedCampaigns_;
        }

        public CampaignOrBuilder getLoadedCampaignsOrBuilder(int r3) {
            return this.loadedCampaigns_.get(r3);
        }

        public List<? extends CampaignOrBuilder> getLoadedCampaignsOrBuilderList() {
            return this.loadedCampaigns_;
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignStateOrBuilder
        public Campaign getShownCampaigns(int r3) {
            return this.shownCampaigns_.get(r3);
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignStateOrBuilder
        public int getShownCampaignsCount() {
            return this.shownCampaigns_.size();
        }

        @Override // gatewayprotocol.v1.CampaignStateOuterClass.CampaignStateOrBuilder
        public List<Campaign> getShownCampaignsList() {
            return this.shownCampaigns_;
        }

        public CampaignOrBuilder getShownCampaignsOrBuilder(int r3) {
            return this.shownCampaigns_.get(r3);
        }

        public List<? extends CampaignOrBuilder> getShownCampaignsOrBuilderList() {
            return this.shownCampaigns_;
        }

        public static Builder newBuilder(CampaignState r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static CampaignState parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (CampaignState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static CampaignState parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (CampaignState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static CampaignState parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (CampaignState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        private void addLoadedCampaigns(int r3, Campaign r4) {
            r4.getClass();
            ensureLoadedCampaignsIsMutable();
            this.loadedCampaigns_.add(r3, r4);
        }

        private void addShownCampaigns(int r3, Campaign r4) {
            r4.getClass();
            ensureShownCampaignsIsMutable();
            this.shownCampaigns_.add(r3, r4);
        }

        public static CampaignState parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (CampaignState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static CampaignState parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (CampaignState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static CampaignState parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (CampaignState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static CampaignState parseFrom(InputStream r3) throws IOException {
            return (CampaignState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static CampaignState parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (CampaignState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static CampaignState parseFrom(CodedInputStream r3) throws IOException {
            return (CampaignState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static CampaignState parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (CampaignState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface CampaignStateOrBuilder extends MessageLiteOrBuilder {
        Campaign getLoadedCampaigns(int r3);

        int getLoadedCampaignsCount();

        List<Campaign> getLoadedCampaignsList();

        Campaign getShownCampaigns(int r3);

        int getShownCampaignsCount();

        List<Campaign> getShownCampaignsList();
    }

    static {
    }

    private CampaignStateOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
