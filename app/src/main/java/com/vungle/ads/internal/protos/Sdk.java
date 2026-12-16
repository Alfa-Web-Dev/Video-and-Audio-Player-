package com.vungle.ads.internal.protos;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class Sdk {

    /* JADX INFO: renamed from: com.vungle.ads.internal.protos.Sdk$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class MetricBatch extends GeneratedMessageLite<MetricBatch, Builder> implements MetricBatchOrBuilder {
        private static final MetricBatch DEFAULT_INSTANCE = null;
        public static final int METRICS_FIELD_NUMBER = 1;
        private static volatile Parser<MetricBatch> PARSER;
        private Internal.ProtobufList<SDKMetric> metrics_;

        public static final class Builder extends GeneratedMessageLite.Builder<MetricBatch, Builder> implements MetricBatchOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder addAllMetrics(Iterable<? extends SDKMetric> r3) {
                copyOnWrite();
                MetricBatch.access$9200((MetricBatch) this.instance, r3);
                return this;
            }

            public Builder addMetrics(SDKMetric r3) {
                copyOnWrite();
                MetricBatch.access$9000((MetricBatch) this.instance, r3);
                return this;
            }

            public Builder clearMetrics() {
                copyOnWrite();
                MetricBatch.access$9300((MetricBatch) this.instance);
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
            public SDKMetric getMetrics(int r3) {
                return ((MetricBatch) this.instance).getMetrics(r3);
            }

            @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
            public int getMetricsCount() {
                return ((MetricBatch) this.instance).getMetricsCount();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
            public List<SDKMetric> getMetricsList() {
                return Collections.unmodifiableList(((MetricBatch) this.instance).getMetricsList());
            }

            public Builder removeMetrics(int r3) {
                copyOnWrite();
                MetricBatch.access$9400((MetricBatch) this.instance, r3);
                return this;
            }

            public Builder setMetrics(int r3, SDKMetric r4) {
                copyOnWrite();
                MetricBatch.access$8900((MetricBatch) this.instance, r3, r4);
                return this;
            }

            private Builder() {
                super(MetricBatch.access$8800());
            }

            public Builder addMetrics(int r3, SDKMetric r4) {
                copyOnWrite();
                MetricBatch.access$9100((MetricBatch) this.instance, r3, r4);
                return this;
            }

            public Builder setMetrics(int r3, SDKMetric.Builder r4) {
                copyOnWrite();
                MetricBatch.access$8900((MetricBatch) this.instance, r3, r4.build());
                return this;
            }

            public Builder addMetrics(SDKMetric.Builder r3) {
                copyOnWrite();
                MetricBatch.access$9000((MetricBatch) this.instance, r3.build());
                return this;
            }

            public Builder addMetrics(int r3, SDKMetric.Builder r4) {
                copyOnWrite();
                MetricBatch.access$9100((MetricBatch) this.instance, r3, r4.build());
                return this;
            }
        }

        static {
            MetricBatch r3 = new MetricBatch();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(MetricBatch.class, r3);
        }

        private MetricBatch() {
            this.metrics_ = GeneratedMessageLite.emptyProtobufList();
        }

        public static /* synthetic */ MetricBatch access$8800() {
            return DEFAULT_INSTANCE;
        }

        public static /* synthetic */ void access$8900(MetricBatch r3, int r4, SDKMetric r5) {
            r3.setMetrics(r4, r5);
        }

        public static /* synthetic */ void access$9000(MetricBatch r3, SDKMetric r4) {
            r3.addMetrics(r4);
        }

        public static /* synthetic */ void access$9100(MetricBatch r3, int r4, SDKMetric r5) {
            r3.addMetrics(r4, r5);
        }

        public static /* synthetic */ void access$9200(MetricBatch r3, Iterable r4) {
            r3.addAllMetrics(r4);
        }

        public static /* synthetic */ void access$9300(MetricBatch r3) {
            r3.clearMetrics();
        }

        public static /* synthetic */ void access$9400(MetricBatch r3, int r4) {
            r3.removeMetrics(r4);
        }

        private void addAllMetrics(Iterable<? extends SDKMetric> r3) {
            ensureMetricsIsMutable();
            AbstractMessageLite.addAll(r3, this.metrics_);
        }

        private void addMetrics(SDKMetric r3) {
            r3.getClass();
            ensureMetricsIsMutable();
            this.metrics_.add(r3);
        }

        private void clearMetrics() {
            this.metrics_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureMetricsIsMutable() {
            Internal.ProtobufList<SDKMetric> r3 = this.metrics_;
            if (r3.isModifiable() == true) goto L6;
            this.metrics_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        public static MetricBatch getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static MetricBatch parseDelimitedFrom(InputStream r3) throws IOException {
            return (MetricBatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static MetricBatch parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<MetricBatch> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void removeMetrics(int r3) {
            ensureMetricsIsMutable();
            this.metrics_.remove(r3);
        }

        private void setMetrics(int r3, SDKMetric r4) {
            r4.getClass();
            ensureMetricsIsMutable();
            this.metrics_.set(r3, r4);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[r3.ordinal()]) {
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
            Parser<MetricBatch> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(MetricBatch.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(MetricBatch.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            MetricBatch r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"metrics_", SDKMetric.class});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new MetricBatch();
        }

        @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
        public SDKMetric getMetrics(int r3) {
            return this.metrics_.get(r3);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
        public int getMetricsCount() {
            return this.metrics_.size();
        }

        @Override // com.vungle.ads.internal.protos.Sdk.MetricBatchOrBuilder
        public List<SDKMetric> getMetricsList() {
            return this.metrics_;
        }

        public SDKMetricOrBuilder getMetricsOrBuilder(int r3) {
            return this.metrics_.get(r3);
        }

        public List<? extends SDKMetricOrBuilder> getMetricsOrBuilderList() {
            return this.metrics_;
        }

        public static Builder newBuilder(MetricBatch r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static MetricBatch parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (MetricBatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static MetricBatch parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static MetricBatch parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        private void addMetrics(int r3, SDKMetric r4) {
            r4.getClass();
            ensureMetricsIsMutable();
            this.metrics_.add(r3, r4);
        }

        public static MetricBatch parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static MetricBatch parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static MetricBatch parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static MetricBatch parseFrom(InputStream r3) throws IOException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static MetricBatch parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static MetricBatch parseFrom(CodedInputStream r3) throws IOException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static MetricBatch parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (MetricBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface MetricBatchOrBuilder extends MessageLiteOrBuilder {
        SDKMetric getMetrics(int r3);

        int getMetricsCount();

        List<SDKMetric> getMetricsList();
    }

    public static final class SDKError extends GeneratedMessageLite<SDKError, Builder> implements SDKErrorOrBuilder {
        public static final int ADAPTERADFORMAT_FIELD_NUMBER = 26;
        public static final int ADLOADTYPE_FIELD_NUMBER = 25;
        public static final int ADSOURCE_FIELD_NUMBER = 16;
        public static final int ADSTATE_FIELD_NUMBER = 23;
        public static final int APPSTATE_FIELD_NUMBER = 17;
        public static final int AT_FIELD_NUMBER = 1;
        public static final int CONNECTIONTYPEDETAILANDROID_FIELD_NUMBER = 101;
        public static final int CONNECTIONTYPEDETAIL_FIELD_NUMBER = 10;
        public static final int CONNECTIONTYPE_FIELD_NUMBER = 9;
        public static final int CREATIVEID_FIELD_NUMBER = 12;
        private static final SDKError DEFAULT_INSTANCE = null;
        public static final int EVENTID_FIELD_NUMBER = 4;
        public static final int EXPERIMENTS_FIELD_NUMBER = 24;
        public static final int ISADOENABLED_FIELD_NUMBER = 20;
        public static final int ISADPODDING_FIELD_NUMBER = 22;
        public static final int ISHBPLACEMENT_FIELD_NUMBER = 14;
        public static final int ISLOWDATAMODEENABLED_FIELD_NUMBER = 201;
        public static final int ISPARTIALDOWNLOADENABLED_FIELD_NUMBER = 21;
        public static final int ISWEBVIEWPREWARMENABLED_FIELD_NUMBER = 27;
        public static final int MAKE_FIELD_NUMBER = 5;
        public static final int MEDIATIONNAME_FIELD_NUMBER = 18;
        public static final int MESSAGE_FIELD_NUMBER = 3;
        public static final int MODEL_FIELD_NUMBER = 6;
        public static final int OSVERSION_FIELD_NUMBER = 8;
        public static final int OS_FIELD_NUMBER = 7;
        private static volatile Parser<SDKError> PARSER = null;
        public static final int PLACEMENTREFERENCEID_FIELD_NUMBER = 11;
        public static final int PLACEMENTTYPE_FIELD_NUMBER = 15;
        public static final int REASON_FIELD_NUMBER = 2;
        public static final int SESSIONID_FIELD_NUMBER = 13;
        public static final int VMVERSION_FIELD_NUMBER = 19;
        private long adLoadType_;
        private String adSource_;
        private String adState_;
        private String adapterAdFormat_;
        private long appState_;
        private long at_;
        private String connectionTypeDetailAndroid_;
        private String connectionTypeDetail_;
        private String connectionType_;
        private String creativeId_;
        private String eventId_;
        private String experiments_;
        private boolean isAdPodding_;
        private boolean isAdoEnabled_;
        private long isHbPlacement_;
        private boolean isLowDataModeEnabled_;
        private boolean isPartialDownloadEnabled_;
        private boolean isWebViewPrewarmEnabled_;
        private String make_;
        private String mediationName_;
        private String message_;
        private String model_;
        private String osVersion_;
        private String os_;
        private String placementReferenceId_;
        private String placementType_;
        private int reason_;
        private String sessionId_;
        private String vmVersion_;

        public static final class Builder extends GeneratedMessageLite.Builder<SDKError, Builder> implements SDKErrorOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearAdLoadType() {
                copyOnWrite();
                SDKError.access$7600((SDKError) this.instance);
                return this;
            }

            public Builder clearAdSource() {
                copyOnWrite();
                SDKError.access$5300((SDKError) this.instance);
                return this;
            }

            public Builder clearAdState() {
                copyOnWrite();
                SDKError.access$7000((SDKError) this.instance);
                return this;
            }

            public Builder clearAdapterAdFormat() {
                copyOnWrite();
                SDKError.access$7800((SDKError) this.instance);
                return this;
            }

            public Builder clearAppState() {
                copyOnWrite();
                SDKError.access$5600((SDKError) this.instance);
                return this;
            }

            public Builder clearAt() {
                copyOnWrite();
                SDKError.access$1000((SDKError) this.instance);
                return this;
            }

            public Builder clearConnectionType() {
                copyOnWrite();
                SDKError.access$3300((SDKError) this.instance);
                return this;
            }

            public Builder clearConnectionTypeDetail() {
                copyOnWrite();
                SDKError.access$3600((SDKError) this.instance);
                return this;
            }

            public Builder clearConnectionTypeDetailAndroid() {
                copyOnWrite();
                SDKError.access$8300((SDKError) this.instance);
                return this;
            }

            public Builder clearCreativeId() {
                copyOnWrite();
                SDKError.access$4200((SDKError) this.instance);
                return this;
            }

            public Builder clearEventId() {
                copyOnWrite();
                SDKError.access$1800((SDKError) this.instance);
                return this;
            }

            public Builder clearExperiments() {
                copyOnWrite();
                SDKError.access$7300((SDKError) this.instance);
                return this;
            }

            public Builder clearIsAdPodding() {
                copyOnWrite();
                SDKError.access$6800((SDKError) this.instance);
                return this;
            }

            public Builder clearIsAdoEnabled() {
                copyOnWrite();
                SDKError.access$6400((SDKError) this.instance);
                return this;
            }

            public Builder clearIsHbPlacement() {
                copyOnWrite();
                SDKError.access$4800((SDKError) this.instance);
                return this;
            }

            public Builder clearIsLowDataModeEnabled() {
                copyOnWrite();
                SDKError.access$8600((SDKError) this.instance);
                return this;
            }

            public Builder clearIsPartialDownloadEnabled() {
                copyOnWrite();
                SDKError.access$6600((SDKError) this.instance);
                return this;
            }

            public Builder clearIsWebViewPrewarmEnabled() {
                copyOnWrite();
                SDKError.access$8100((SDKError) this.instance);
                return this;
            }

            public Builder clearMake() {
                copyOnWrite();
                SDKError.access$2100((SDKError) this.instance);
                return this;
            }

            public Builder clearMediationName() {
                copyOnWrite();
                SDKError.access$5800((SDKError) this.instance);
                return this;
            }

            public Builder clearMessage() {
                copyOnWrite();
                SDKError.access$1500((SDKError) this.instance);
                return this;
            }

            public Builder clearModel() {
                copyOnWrite();
                SDKError.access$2400((SDKError) this.instance);
                return this;
            }

            public Builder clearOs() {
                copyOnWrite();
                SDKError.access$2700((SDKError) this.instance);
                return this;
            }

            public Builder clearOsVersion() {
                copyOnWrite();
                SDKError.access$3000((SDKError) this.instance);
                return this;
            }

            public Builder clearPlacementReferenceId() {
                copyOnWrite();
                SDKError.access$3900((SDKError) this.instance);
                return this;
            }

            public Builder clearPlacementType() {
                copyOnWrite();
                SDKError.access$5000((SDKError) this.instance);
                return this;
            }

            public Builder clearReason() {
                copyOnWrite();
                SDKError.access$1300((SDKError) this.instance);
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                SDKError.access$4500((SDKError) this.instance);
                return this;
            }

            public Builder clearVmVersion() {
                copyOnWrite();
                SDKError.access$6100((SDKError) this.instance);
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public long getAdLoadType() {
                return ((SDKError) this.instance).getAdLoadType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getAdSource() {
                return ((SDKError) this.instance).getAdSource();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getAdSourceBytes() {
                return ((SDKError) this.instance).getAdSourceBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getAdState() {
                return ((SDKError) this.instance).getAdState();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getAdStateBytes() {
                return ((SDKError) this.instance).getAdStateBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getAdapterAdFormat() {
                return ((SDKError) this.instance).getAdapterAdFormat();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getAdapterAdFormatBytes() {
                return ((SDKError) this.instance).getAdapterAdFormatBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public long getAppState() {
                return ((SDKError) this.instance).getAppState();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public long getAt() {
                return ((SDKError) this.instance).getAt();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getConnectionType() {
                return ((SDKError) this.instance).getConnectionType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getConnectionTypeBytes() {
                return ((SDKError) this.instance).getConnectionTypeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getConnectionTypeDetail() {
                return ((SDKError) this.instance).getConnectionTypeDetail();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getConnectionTypeDetailAndroid() {
                return ((SDKError) this.instance).getConnectionTypeDetailAndroid();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getConnectionTypeDetailAndroidBytes() {
                return ((SDKError) this.instance).getConnectionTypeDetailAndroidBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getConnectionTypeDetailBytes() {
                return ((SDKError) this.instance).getConnectionTypeDetailBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getCreativeId() {
                return ((SDKError) this.instance).getCreativeId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getCreativeIdBytes() {
                return ((SDKError) this.instance).getCreativeIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getEventId() {
                return ((SDKError) this.instance).getEventId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getEventIdBytes() {
                return ((SDKError) this.instance).getEventIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getExperiments() {
                return ((SDKError) this.instance).getExperiments();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getExperimentsBytes() {
                return ((SDKError) this.instance).getExperimentsBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsAdPodding() {
                return ((SDKError) this.instance).getIsAdPodding();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsAdoEnabled() {
                return ((SDKError) this.instance).getIsAdoEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public long getIsHbPlacement() {
                return ((SDKError) this.instance).getIsHbPlacement();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsLowDataModeEnabled() {
                return ((SDKError) this.instance).getIsLowDataModeEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsPartialDownloadEnabled() {
                return ((SDKError) this.instance).getIsPartialDownloadEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public boolean getIsWebViewPrewarmEnabled() {
                return ((SDKError) this.instance).getIsWebViewPrewarmEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getMake() {
                return ((SDKError) this.instance).getMake();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getMakeBytes() {
                return ((SDKError) this.instance).getMakeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getMediationName() {
                return ((SDKError) this.instance).getMediationName();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getMediationNameBytes() {
                return ((SDKError) this.instance).getMediationNameBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getMessage() {
                return ((SDKError) this.instance).getMessage();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getMessageBytes() {
                return ((SDKError) this.instance).getMessageBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getModel() {
                return ((SDKError) this.instance).getModel();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getModelBytes() {
                return ((SDKError) this.instance).getModelBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getOs() {
                return ((SDKError) this.instance).getOs();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getOsBytes() {
                return ((SDKError) this.instance).getOsBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getOsVersion() {
                return ((SDKError) this.instance).getOsVersion();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getOsVersionBytes() {
                return ((SDKError) this.instance).getOsVersionBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getPlacementReferenceId() {
                return ((SDKError) this.instance).getPlacementReferenceId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getPlacementReferenceIdBytes() {
                return ((SDKError) this.instance).getPlacementReferenceIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getPlacementType() {
                return ((SDKError) this.instance).getPlacementType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getPlacementTypeBytes() {
                return ((SDKError) this.instance).getPlacementTypeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public Reason getReason() {
                return ((SDKError) this.instance).getReason();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public int getReasonValue() {
                return ((SDKError) this.instance).getReasonValue();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getSessionId() {
                return ((SDKError) this.instance).getSessionId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getSessionIdBytes() {
                return ((SDKError) this.instance).getSessionIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public String getVmVersion() {
                return ((SDKError) this.instance).getVmVersion();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
            public ByteString getVmVersionBytes() {
                return ((SDKError) this.instance).getVmVersionBytes();
            }

            public Builder setAdLoadType(long r3) {
                copyOnWrite();
                SDKError.access$7500((SDKError) this.instance, r3);
                return this;
            }

            public Builder setAdSource(String r3) {
                copyOnWrite();
                SDKError.access$5200((SDKError) this.instance, r3);
                return this;
            }

            public Builder setAdSourceBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$5400((SDKError) this.instance, r3);
                return this;
            }

            public Builder setAdState(String r3) {
                copyOnWrite();
                SDKError.access$6900((SDKError) this.instance, r3);
                return this;
            }

            public Builder setAdStateBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$7100((SDKError) this.instance, r3);
                return this;
            }

            public Builder setAdapterAdFormat(String r3) {
                copyOnWrite();
                SDKError.access$7700((SDKError) this.instance, r3);
                return this;
            }

            public Builder setAdapterAdFormatBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$7900((SDKError) this.instance, r3);
                return this;
            }

            public Builder setAppState(long r3) {
                copyOnWrite();
                SDKError.access$5500((SDKError) this.instance, r3);
                return this;
            }

            public Builder setAt(long r3) {
                copyOnWrite();
                SDKError.access$900((SDKError) this.instance, r3);
                return this;
            }

            public Builder setConnectionType(String r3) {
                copyOnWrite();
                SDKError.access$3200((SDKError) this.instance, r3);
                return this;
            }

            public Builder setConnectionTypeBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$3400((SDKError) this.instance, r3);
                return this;
            }

            public Builder setConnectionTypeDetail(String r3) {
                copyOnWrite();
                SDKError.access$3500((SDKError) this.instance, r3);
                return this;
            }

            public Builder setConnectionTypeDetailAndroid(String r3) {
                copyOnWrite();
                SDKError.access$8200((SDKError) this.instance, r3);
                return this;
            }

            public Builder setConnectionTypeDetailAndroidBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$8400((SDKError) this.instance, r3);
                return this;
            }

            public Builder setConnectionTypeDetailBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$3700((SDKError) this.instance, r3);
                return this;
            }

            public Builder setCreativeId(String r3) {
                copyOnWrite();
                SDKError.access$4100((SDKError) this.instance, r3);
                return this;
            }

            public Builder setCreativeIdBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$4300((SDKError) this.instance, r3);
                return this;
            }

            public Builder setEventId(String r3) {
                copyOnWrite();
                SDKError.access$1700((SDKError) this.instance, r3);
                return this;
            }

            public Builder setEventIdBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$1900((SDKError) this.instance, r3);
                return this;
            }

            public Builder setExperiments(String r3) {
                copyOnWrite();
                SDKError.access$7200((SDKError) this.instance, r3);
                return this;
            }

            public Builder setExperimentsBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$7400((SDKError) this.instance, r3);
                return this;
            }

            public Builder setIsAdPodding(boolean r3) {
                copyOnWrite();
                SDKError.access$6700((SDKError) this.instance, r3);
                return this;
            }

            public Builder setIsAdoEnabled(boolean r3) {
                copyOnWrite();
                SDKError.access$6300((SDKError) this.instance, r3);
                return this;
            }

            public Builder setIsHbPlacement(long r3) {
                copyOnWrite();
                SDKError.access$4700((SDKError) this.instance, r3);
                return this;
            }

            public Builder setIsLowDataModeEnabled(boolean r3) {
                copyOnWrite();
                SDKError.access$8500((SDKError) this.instance, r3);
                return this;
            }

            public Builder setIsPartialDownloadEnabled(boolean r3) {
                copyOnWrite();
                SDKError.access$6500((SDKError) this.instance, r3);
                return this;
            }

            public Builder setIsWebViewPrewarmEnabled(boolean r3) {
                copyOnWrite();
                SDKError.access$8000((SDKError) this.instance, r3);
                return this;
            }

            public Builder setMake(String r3) {
                copyOnWrite();
                SDKError.access$2000((SDKError) this.instance, r3);
                return this;
            }

            public Builder setMakeBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$2200((SDKError) this.instance, r3);
                return this;
            }

            public Builder setMediationName(String r3) {
                copyOnWrite();
                SDKError.access$5700((SDKError) this.instance, r3);
                return this;
            }

            public Builder setMediationNameBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$5900((SDKError) this.instance, r3);
                return this;
            }

            public Builder setMessage(String r3) {
                copyOnWrite();
                SDKError.access$1400((SDKError) this.instance, r3);
                return this;
            }

            public Builder setMessageBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$1600((SDKError) this.instance, r3);
                return this;
            }

            public Builder setModel(String r3) {
                copyOnWrite();
                SDKError.access$2300((SDKError) this.instance, r3);
                return this;
            }

            public Builder setModelBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$2500((SDKError) this.instance, r3);
                return this;
            }

            public Builder setOs(String r3) {
                copyOnWrite();
                SDKError.access$2600((SDKError) this.instance, r3);
                return this;
            }

            public Builder setOsBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$2800((SDKError) this.instance, r3);
                return this;
            }

            public Builder setOsVersion(String r3) {
                copyOnWrite();
                SDKError.access$2900((SDKError) this.instance, r3);
                return this;
            }

            public Builder setOsVersionBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$3100((SDKError) this.instance, r3);
                return this;
            }

            public Builder setPlacementReferenceId(String r3) {
                copyOnWrite();
                SDKError.access$3800((SDKError) this.instance, r3);
                return this;
            }

            public Builder setPlacementReferenceIdBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$4000((SDKError) this.instance, r3);
                return this;
            }

            public Builder setPlacementType(String r3) {
                copyOnWrite();
                SDKError.access$4900((SDKError) this.instance, r3);
                return this;
            }

            public Builder setPlacementTypeBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$5100((SDKError) this.instance, r3);
                return this;
            }

            public Builder setReason(Reason r3) {
                copyOnWrite();
                SDKError.access$1200((SDKError) this.instance, r3);
                return this;
            }

            public Builder setReasonValue(int r3) {
                copyOnWrite();
                SDKError.access$1100((SDKError) this.instance, r3);
                return this;
            }

            public Builder setSessionId(String r3) {
                copyOnWrite();
                SDKError.access$4400((SDKError) this.instance, r3);
                return this;
            }

            public Builder setSessionIdBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$4600((SDKError) this.instance, r3);
                return this;
            }

            public Builder setVmVersion(String r3) {
                copyOnWrite();
                SDKError.access$6000((SDKError) this.instance, r3);
                return this;
            }

            public Builder setVmVersionBytes(ByteString r3) {
                copyOnWrite();
                SDKError.access$6200((SDKError) this.instance, r3);
                return this;
            }

            private Builder() {
                super(SDKError.access$800());
            }
        }

        public static final enum Reason extends Enum<Reason> implements Internal.EnumLite {
            private static final /* synthetic */ Reason[] $VALUES = null;
            public static final Reason AD_ALREADY_FAILED = null;
            public static final int AD_ALREADY_FAILED_VALUE = 206;
            public static final Reason AD_ALREADY_LOADED = null;
            public static final int AD_ALREADY_LOADED_VALUE = 204;

            @Deprecated
            public static final Reason AD_CLOSED_MISSING_HEARTBEAT = null;

            @Deprecated
            public static final int AD_CLOSED_MISSING_HEARTBEAT_VALUE = 318;
            public static final Reason AD_CLOSED_TEMPLATE_ERROR = null;
            public static final int AD_CLOSED_TEMPLATE_ERROR_VALUE = 317;
            public static final Reason AD_CONSUMED = null;
            public static final int AD_CONSUMED_VALUE = 202;
            public static final Reason AD_EXPIRED = null;
            public static final Reason AD_EXPIRED_ON_PLAY = null;
            public static final int AD_EXPIRED_ON_PLAY_VALUE = 307;
            public static final int AD_EXPIRED_VALUE = 304;
            public static final Reason AD_HTML_FAILED_TO_LOAD = null;
            public static final int AD_HTML_FAILED_TO_LOAD_VALUE = 310;
            public static final Reason AD_INTERNAL_INTEGRATION_ERROR = null;
            public static final int AD_INTERNAL_INTEGRATION_ERROR_VALUE = 30002;
            public static final Reason AD_IS_LOADING = null;
            public static final int AD_IS_LOADING_VALUE = 203;
            public static final Reason AD_IS_PLAYING = null;
            public static final int AD_IS_PLAYING_VALUE = 205;
            public static final Reason AD_LOAD_FAIL_EMPTY_BID_PAYLOAD = null;
            public static final int AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE = 224;
            public static final Reason AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH = null;
            public static final int AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE = 225;
            public static final Reason AD_LOAD_FAIL_RETRY_AFTER = null;
            public static final int AD_LOAD_FAIL_RETRY_AFTER_VALUE = 221;
            public static final Reason AD_LOAD_TOO_FREQUENTLY = null;
            public static final int AD_LOAD_TOO_FREQUENTLY_VALUE = 10002;
            public static final Reason AD_NOT_LOADED = null;
            public static final int AD_NOT_LOADED_VALUE = 210;
            public static final Reason AD_NO_FILL = null;
            public static final int AD_NO_FILL_VALUE = 10001;
            public static final Reason AD_PUBLISHER_MISMATCH = null;
            public static final int AD_PUBLISHER_MISMATCH_VALUE = 30001;
            public static final Reason AD_RESPONSE_EMPTY = null;
            public static final int AD_RESPONSE_EMPTY_VALUE = 215;
            public static final Reason AD_RESPONSE_INVALID_TEMPLATE_TYPE = null;
            public static final int AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE = 216;
            public static final Reason AD_RESPONSE_RETRY_AFTER = null;
            public static final int AD_RESPONSE_RETRY_AFTER_VALUE = 220;
            public static final Reason AD_RESPONSE_TIMED_OUT = null;
            public static final int AD_RESPONSE_TIMED_OUT_VALUE = 217;
            public static final Reason AD_SERVER_ERROR = null;
            public static final int AD_SERVER_ERROR_VALUE = 20001;

            @Deprecated
            public static final Reason AD_WIN_NOTIFICATION_ERROR = null;

            @Deprecated
            public static final int AD_WIN_NOTIFICATION_ERROR_VALUE = 308;

            @Deprecated
            public static final Reason ALREADY_INITIALIZED = null;

            @Deprecated
            public static final int ALREADY_INITIALIZED_VALUE = 4;
            public static final Reason API_FAILED_STATUS_CODE = null;
            public static final int API_FAILED_STATUS_CODE_VALUE = 104;
            public static final Reason API_REQUEST_ERROR = null;
            public static final int API_REQUEST_ERROR_VALUE = 101;
            public static final Reason API_RESPONSE_DATA_ERROR = null;
            public static final int API_RESPONSE_DATA_ERROR_VALUE = 102;
            public static final Reason API_RESPONSE_DECODE_ERROR = null;
            public static final int API_RESPONSE_DECODE_ERROR_VALUE = 103;
            public static final Reason APP_IMPRESSION_CREATION_FAILED = null;
            public static final int APP_IMPRESSION_CREATION_FAILED_VALUE = 2012;
            public static final Reason ASSET_FAILED_INSUFFICIENT_SPACE = null;
            public static final int ASSET_FAILED_INSUFFICIENT_SPACE_VALUE = 126;

            @Deprecated
            public static final Reason ASSET_FAILED_MAX_SPACE_EXCEEDED = null;

            @Deprecated
            public static final int ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE = 127;

            @Deprecated
            public static final Reason ASSET_FAILED_STATUS_CODE = null;

            @Deprecated
            public static final int ASSET_FAILED_STATUS_CODE_VALUE = 117;
            public static final Reason ASSET_FAILED_TO_DELETE = null;
            public static final int ASSET_FAILED_TO_DELETE_VALUE = 309;
            public static final Reason ASSET_REQUEST_ERROR = null;
            public static final int ASSET_REQUEST_ERROR_VALUE = 112;

            @Deprecated
            public static final Reason ASSET_RESPONSE_DATA_ERROR = null;

            @Deprecated
            public static final int ASSET_RESPONSE_DATA_ERROR_VALUE = 113;
            public static final Reason ASSET_WRITE_ERROR = null;
            public static final int ASSET_WRITE_ERROR_VALUE = 114;
            public static final Reason BANNER_VIEW_INVALID_SIZE = null;
            public static final int BANNER_VIEW_INVALID_SIZE_VALUE = 500;
            public static final Reason BLACK_SCREEN_DETECTION_ERROR = null;
            public static final int BLACK_SCREEN_DETECTION_ERROR_VALUE = 321;
            public static final Reason CONCURRENT_PLAYBACK_UNSUPPORTED = null;
            public static final int CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE = 400;
            public static final Reason CONFIG_NOT_FOUND_ERROR = null;
            public static final int CONFIG_NOT_FOUND_ERROR_VALUE = 30003;
            public static final Reason CONFIG_REFRESH_FAILED = null;
            public static final int CONFIG_REFRESH_FAILED_VALUE = 138;

            @Deprecated
            public static final Reason CURRENTLY_INITIALIZING = null;

            @Deprecated
            public static final int CURRENTLY_INITIALIZING_VALUE = 3;
            public static final Reason DEEPLINK_OPEN_FAILED = null;
            public static final int DEEPLINK_OPEN_FAILED_VALUE = 312;
            public static final Reason DNS_OVER_HTTP_FAILED = null;
            public static final int DNS_OVER_HTTP_FAILED_VALUE = 700;
            public static final Reason DOH_FETCH_FAILED = null;
            public static final int DOH_FETCH_FAILED_VALUE = 701;
            public static final Reason EMBEDDED_BROWSER_INVALID_INDEX = null;
            public static final int EMBEDDED_BROWSER_INVALID_INDEX_VALUE = 323;
            public static final Reason EMBEDDED_BROWSER_INVALID_LANDING_URL = null;
            public static final int EMBEDDED_BROWSER_INVALID_LANDING_URL_VALUE = 324;
            public static final Reason EMBEDDED_BROWSER_INVALID_STORE_RULE = null;
            public static final int EMBEDDED_BROWSER_INVALID_STORE_RULE_VALUE = 326;
            public static final Reason EMBEDDED_BROWSER_NAVIGATION_FAILED = null;
            public static final int EMBEDDED_BROWSER_NAVIGATION_FAILED_VALUE = 328;
            public static final Reason EMBEDDED_BROWSER_PRESENTATION_FAILED = null;
            public static final int EMBEDDED_BROWSER_PRESENTATION_FAILED_VALUE = 325;
            public static final Reason EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED = null;
            public static final int EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED_VALUE = 327;
            public static final Reason EMPTY_TPAT_ERROR = null;
            public static final int EMPTY_TPAT_ERROR_VALUE = 129;
            public static final Reason EVALUATE_JAVASCRIPT_FAILED = null;
            public static final int EVALUATE_JAVASCRIPT_FAILED_VALUE = 313;
            public static final Reason GENERATE_JSON_DATA_ERROR = null;
            public static final int GENERATE_JSON_DATA_ERROR_VALUE = 316;
            public static final Reason GZIP_ENCODE_ERROR = null;
            public static final int GZIP_ENCODE_ERROR_VALUE = 116;
            public static final Reason HANDLE_TAP_FAILED = null;
            public static final int HANDLE_TAP_FAILED_VALUE = 2013;
            public static final Reason HAPTIC_ENGINE_ERROR = null;
            public static final int HAPTIC_ENGINE_ERROR_VALUE = 2014;
            public static final Reason INLINE_INSTALL_ERROR = null;
            public static final int INLINE_INSTALL_ERROR_VALUE = 3002;
            public static final Reason INVALID_ADS_ENDPOINT = null;
            public static final int INVALID_ADS_ENDPOINT_VALUE = 122;
            public static final Reason INVALID_ADUNIT_BID_PAYLOAD = null;
            public static final int INVALID_ADUNIT_BID_PAYLOAD_VALUE = 213;
            public static final Reason INVALID_APP_ID = null;
            public static final int INVALID_APP_ID_VALUE = 2;
            public static final Reason INVALID_ASSET_URL = null;
            public static final int INVALID_ASSET_URL_VALUE = 111;
            public static final Reason INVALID_BID_PAYLOAD = null;
            public static final int INVALID_BID_PAYLOAD_VALUE = 208;
            public static final Reason INVALID_CONFIG_RESPONSE = null;
            public static final int INVALID_CONFIG_RESPONSE_VALUE = 135;
            public static final Reason INVALID_CSB_DATA = null;
            public static final int INVALID_CSB_DATA_VALUE = 227;
            public static final Reason INVALID_CTA_URL = null;
            public static final int INVALID_CTA_URL_VALUE = 110;
            public static final Reason INVALID_EVENT_ID_ERROR = null;
            public static final int INVALID_EVENT_ID_ERROR_VALUE = 200;
            public static final Reason INVALID_GZIP_BID_PAYLOAD = null;
            public static final int INVALID_GZIP_BID_PAYLOAD_VALUE = 214;
            public static final Reason INVALID_IFA_STATUS = null;
            public static final int INVALID_IFA_STATUS_VALUE = 302;
            public static final Reason INVALID_INDEX_URL = null;
            public static final int INVALID_INDEX_URL_VALUE = 115;
            public static final Reason INVALID_JSON_BID_PAYLOAD = null;
            public static final int INVALID_JSON_BID_PAYLOAD_VALUE = 209;
            public static final Reason INVALID_LOG_ERROR_ENDPOINT = null;
            public static final int INVALID_LOG_ERROR_ENDPOINT_VALUE = 124;
            public static final Reason INVALID_METRICS_ENDPOINT = null;
            public static final int INVALID_METRICS_ENDPOINT_VALUE = 125;
            public static final Reason INVALID_PLACEMENT_ID = null;
            public static final int INVALID_PLACEMENT_ID_VALUE = 201;
            public static final Reason INVALID_PLAY_PARAMETER = null;
            public static final int INVALID_PLAY_PARAMETER_VALUE = 2009;
            public static final Reason INVALID_REQUEST_BUILDER_ERROR = null;
            public static final int INVALID_REQUEST_BUILDER_ERROR_VALUE = 106;
            public static final Reason INVALID_RI_ENDPOINT = null;
            public static final int INVALID_RI_ENDPOINT_VALUE = 123;
            public static final Reason INVALID_TEMPLATE_URL = null;
            public static final int INVALID_TEMPLATE_URL_VALUE = 105;
            public static final Reason INVALID_TPAT_KEY = null;
            public static final int INVALID_TPAT_KEY_VALUE = 128;

            @Deprecated
            public static final Reason INVALID_WATERFALL_PLACEMENT_ID = null;

            @Deprecated
            public static final int INVALID_WATERFALL_PLACEMENT_ID_VALUE = 222;
            public static final Reason JSON_ENCODE_ERROR = null;
            public static final int JSON_ENCODE_ERROR_VALUE = 119;
            public static final Reason JSON_PARAMS_ENCODE_ERROR = null;
            public static final int JSON_PARAMS_ENCODE_ERROR_VALUE = 315;
            public static final Reason LINK_COMMAND_OPEN_FAILED = null;
            public static final int LINK_COMMAND_OPEN_FAILED_VALUE = 314;
            public static final Reason MEDIATION_ERROR = null;
            public static final int MEDIATION_ERROR_VALUE = 5000;
            public static final Reason MRAID_BRIDGE_ERROR = null;
            public static final int MRAID_BRIDGE_ERROR_VALUE = 305;
            public static final Reason MRAID_DOWNLOAD_JS_ERROR = null;
            public static final int MRAID_DOWNLOAD_JS_ERROR_VALUE = 130;
            public static final Reason MRAID_ERROR = null;
            public static final int MRAID_ERROR_VALUE = 301;
            public static final Reason MRAID_JS_CALL_EMPTY = null;
            public static final int MRAID_JS_CALL_EMPTY_VALUE = 311;
            public static final Reason MRAID_JS_COPY_FAILED = null;
            public static final int MRAID_JS_COPY_FAILED_VALUE = 219;
            public static final Reason MRAID_JS_DOES_NOT_EXIST = null;
            public static final int MRAID_JS_DOES_NOT_EXIST_VALUE = 218;
            public static final Reason MRAID_JS_WRITE_FAILED = null;
            public static final int MRAID_JS_WRITE_FAILED_VALUE = 131;
            public static final Reason MRAID_UNRECOGNIZED_COMMAND = null;
            public static final int MRAID_UNRECOGNIZED_COMMAND_VALUE = 322;
            public static final Reason NATIVE_ASSET_ERROR = null;
            public static final int NATIVE_ASSET_ERROR_VALUE = 600;
            public static final Reason NATIVE_VIDEO_PLAYBACK_ERROR = null;
            public static final int NATIVE_VIDEO_PLAYBACK_ERROR_VALUE = 601;
            public static final Reason OMSDK_COPY_ERROR = null;
            public static final int OMSDK_COPY_ERROR_VALUE = 2003;
            public static final Reason OMSDK_DOWNLOAD_JS_ERROR = null;
            public static final int OMSDK_DOWNLOAD_JS_ERROR_VALUE = 132;
            public static final Reason OMSDK_JS_WRITE_FAILED = null;
            public static final int OMSDK_JS_WRITE_FAILED_VALUE = 133;
            public static final Reason OUT_OF_MEMORY = null;
            public static final int OUT_OF_MEMORY_VALUE = 3001;
            public static final Reason PLACEMENT_AD_TYPE_MISMATCH = null;
            public static final int PLACEMENT_AD_TYPE_MISMATCH_VALUE = 207;
            public static final Reason PLACEMENT_SLEEP = null;
            public static final int PLACEMENT_SLEEP_VALUE = 212;
            public static final Reason PRESENTER_DEALLOCATED_BEFORE_LOAD_COMPLETION = null;
            public static final int PRESENTER_DEALLOCATED_BEFORE_LOAD_COMPLETION_VALUE = 2011;
            public static final Reason PRIVACY_ICON_FALLBACK_ERROR = null;
            public static final int PRIVACY_ICON_FALLBACK_ERROR_VALUE = 226;
            public static final Reason PRIVACY_URL_ERROR = null;
            public static final int PRIVACY_URL_ERROR_VALUE = 136;
            public static final Reason PROTOBUF_SERIALIZATION_ERROR = null;
            public static final int PROTOBUF_SERIALIZATION_ERROR_VALUE = 118;
            public static final Reason REACHABILITY_INITIALIZATION_FAILED = null;
            public static final int REACHABILITY_INITIALIZATION_FAILED_VALUE = 2005;
            public static final Reason SDK_NOT_INITIALIZED = null;
            public static final int SDK_NOT_INITIALIZED_VALUE = 6;
            public static final Reason SILENT_MODE_MONITOR_ERROR = null;
            public static final int SILENT_MODE_MONITOR_ERROR_VALUE = 319;
            public static final Reason STALE_CACHED_RESPONSE = null;
            public static final int STALE_CACHED_RESPONSE_VALUE = 223;
            public static final Reason STORE_KIT_LOAD_ERROR = null;
            public static final int STORE_KIT_LOAD_ERROR_VALUE = 2002;
            public static final Reason STORE_KIT_PRESENTATION_ERROR = null;
            public static final int STORE_KIT_PRESENTATION_ERROR_VALUE = 2007;
            public static final Reason STORE_OVERLAY_DISMISSAL_ERROR = null;
            public static final int STORE_OVERLAY_DISMISSAL_ERROR_VALUE = 2010;
            public static final Reason STORE_OVERLAY_LOAD_ERROR = null;
            public static final int STORE_OVERLAY_LOAD_ERROR_VALUE = 2004;
            public static final Reason STORE_OVERLAY_PRESENTATION_ERROR = null;
            public static final int STORE_OVERLAY_PRESENTATION_ERROR_VALUE = 2008;
            public static final Reason STORE_REGION_CODE_ERROR = null;
            public static final int STORE_REGION_CODE_ERROR_VALUE = 134;
            public static final Reason TEMPLATE_DOWNLOAD_ERROR = null;
            public static final int TEMPLATE_DOWNLOAD_ERROR_VALUE = 139;
            public static final Reason TEMPLATE_UNZIP_ERROR = null;
            public static final int TEMPLATE_UNZIP_ERROR_VALUE = 109;
            public static final Reason TPAT_ERROR = null;
            public static final int TPAT_ERROR_VALUE = 121;
            public static final Reason TPAT_RETRY_FAILED = null;
            public static final int TPAT_RETRY_FAILED_VALUE = 137;
            public static final Reason UNKNOWN_ERROR = null;
            public static final int UNKNOWN_ERROR_VALUE = 0;
            public static final Reason UNKNOWN_RADIO_ACCESS_TECHNOLOGY = null;
            public static final int UNKNOWN_RADIO_ACCESS_TECHNOLOGY_VALUE = 2006;
            public static final Reason UNRECOGNIZED = null;
            public static final Reason USER_AGENT_ERROR = null;
            public static final int USER_AGENT_ERROR_VALUE = 7;
            public static final Reason VUNGLE_OIT_CREATION_ERROR = null;
            public static final int VUNGLE_OIT_CREATION_ERROR_VALUE = 4000;
            public static final Reason WEBVIEW_ERROR = null;
            public static final int WEBVIEW_ERROR_VALUE = 320;
            public static final Reason WEB_VIEW_FAILED_NAVIGATION = null;
            public static final int WEB_VIEW_FAILED_NAVIGATION_VALUE = 2001;
            public static final Reason WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE = null;
            public static final int WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE_VALUE = 2000;
            private static final Internal.EnumLiteMap<Reason> internalValueMap = null;
            private final int value;

            public static final class ReasonVerifier implements Internal.EnumVerifier {
                public static final Internal.EnumVerifier INSTANCE = null;

                static {
                    INSTANCE = new ReasonVerifier();
                }

                private ReasonVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int r3) {
                    if (Reason.forNumber(r3) == null) goto L6;
                    return true;
                L6:
                    return false;
                }
            }

            static {
                Reason r3 = new Reason("UNKNOWN_ERROR", 0, 0);
                UNKNOWN_ERROR = r3;
                Reason r4 = new Reason("INVALID_APP_ID", 1, 2);
                INVALID_APP_ID = r4;
                Reason r5 = new Reason("CURRENTLY_INITIALIZING", 2, 3);
                CURRENTLY_INITIALIZING = r5;
                Reason r6 = new Reason("ALREADY_INITIALIZED", 3, 4);
                ALREADY_INITIALIZED = r6;
                Reason r7 = new Reason("SDK_NOT_INITIALIZED", 4, 6);
                SDK_NOT_INITIALIZED = r7;
                Reason r8 = new Reason("USER_AGENT_ERROR", 5, 7);
                USER_AGENT_ERROR = r8;
                Reason r9 = new Reason("API_REQUEST_ERROR", 6, 101);
                API_REQUEST_ERROR = r9;
                Reason r10 = new Reason("API_RESPONSE_DATA_ERROR", 7, 102);
                API_RESPONSE_DATA_ERROR = r10;
                Reason r11 = new Reason("API_RESPONSE_DECODE_ERROR", 8, 103);
                API_RESPONSE_DECODE_ERROR = r11;
                Reason r12 = new Reason("API_FAILED_STATUS_CODE", 9, 104);
                API_FAILED_STATUS_CODE = r12;
                Reason r13 = new Reason("INVALID_TEMPLATE_URL", 10, 105);
                INVALID_TEMPLATE_URL = r13;
                Reason r14 = new Reason("INVALID_REQUEST_BUILDER_ERROR", 11, 106);
                INVALID_REQUEST_BUILDER_ERROR = r14;
                Reason r15 = new Reason("TEMPLATE_UNZIP_ERROR", 12, 109);
                TEMPLATE_UNZIP_ERROR = r15;
                Reason r16 = new Reason("INVALID_CTA_URL", 13, 110);
                INVALID_CTA_URL = r16;
                Reason r17 = new Reason("INVALID_ASSET_URL", 14, 111);
                INVALID_ASSET_URL = r17;
                Reason r18 = new Reason("ASSET_REQUEST_ERROR", 15, ASSET_REQUEST_ERROR_VALUE);
                ASSET_REQUEST_ERROR = r18;
                Reason r19 = new Reason("ASSET_RESPONSE_DATA_ERROR", 16, ASSET_RESPONSE_DATA_ERROR_VALUE);
                ASSET_RESPONSE_DATA_ERROR = r19;
                Reason r20 = new Reason("ASSET_WRITE_ERROR", 17, ASSET_WRITE_ERROR_VALUE);
                ASSET_WRITE_ERROR = r20;
                Reason r21 = new Reason("INVALID_INDEX_URL", 18, INVALID_INDEX_URL_VALUE);
                INVALID_INDEX_URL = r21;
                Reason r22 = new Reason("GZIP_ENCODE_ERROR", 19, 116);
                GZIP_ENCODE_ERROR = r22;
                Reason r23 = new Reason("ASSET_FAILED_STATUS_CODE", 20, ASSET_FAILED_STATUS_CODE_VALUE);
                ASSET_FAILED_STATUS_CODE = r23;
                Reason r24 = new Reason("PROTOBUF_SERIALIZATION_ERROR", 21, PROTOBUF_SERIALIZATION_ERROR_VALUE);
                PROTOBUF_SERIALIZATION_ERROR = r24;
                Reason r25 = new Reason("JSON_ENCODE_ERROR", 22, JSON_ENCODE_ERROR_VALUE);
                JSON_ENCODE_ERROR = r25;
                Reason r26 = new Reason("TPAT_ERROR", 23, TPAT_ERROR_VALUE);
                TPAT_ERROR = r26;
                Reason r27 = new Reason("INVALID_ADS_ENDPOINT", 24, 122);
                INVALID_ADS_ENDPOINT = r27;
                Reason r28 = new Reason("INVALID_RI_ENDPOINT", 25, INVALID_RI_ENDPOINT_VALUE);
                INVALID_RI_ENDPOINT = r28;
                Reason r29 = new Reason("INVALID_LOG_ERROR_ENDPOINT", 26, INVALID_LOG_ERROR_ENDPOINT_VALUE);
                INVALID_LOG_ERROR_ENDPOINT = r29;
                Reason r30 = new Reason("INVALID_METRICS_ENDPOINT", 27, INVALID_METRICS_ENDPOINT_VALUE);
                INVALID_METRICS_ENDPOINT = r30;
                Reason r31 = new Reason("ASSET_FAILED_INSUFFICIENT_SPACE", 28, ASSET_FAILED_INSUFFICIENT_SPACE_VALUE);
                ASSET_FAILED_INSUFFICIENT_SPACE = r31;
                Reason r32 = new Reason("ASSET_FAILED_MAX_SPACE_EXCEEDED", 29, 127);
                ASSET_FAILED_MAX_SPACE_EXCEEDED = r32;
                Reason r33 = new Reason("INVALID_TPAT_KEY", 30, 128);
                INVALID_TPAT_KEY = r33;
                Reason r34 = new Reason("EMPTY_TPAT_ERROR", 31, 129);
                EMPTY_TPAT_ERROR = r34;
                Reason r35 = new Reason("MRAID_DOWNLOAD_JS_ERROR", 32, 130);
                MRAID_DOWNLOAD_JS_ERROR = r35;
                Reason r36 = new Reason("MRAID_JS_WRITE_FAILED", 33, 131);
                MRAID_JS_WRITE_FAILED = r36;
                Reason r37 = new Reason("OMSDK_DOWNLOAD_JS_ERROR", 34, 132);
                OMSDK_DOWNLOAD_JS_ERROR = r37;
                Reason r38 = new Reason("OMSDK_JS_WRITE_FAILED", 35, OMSDK_JS_WRITE_FAILED_VALUE);
                OMSDK_JS_WRITE_FAILED = r38;
                Reason r39 = new Reason("STORE_REGION_CODE_ERROR", 36, 134);
                STORE_REGION_CODE_ERROR = r39;
                Reason r40 = new Reason("INVALID_CONFIG_RESPONSE", 37, 135);
                INVALID_CONFIG_RESPONSE = r40;
                Reason r41 = new Reason("PRIVACY_URL_ERROR", 38, 136);
                PRIVACY_URL_ERROR = r41;
                Reason r42 = new Reason("TPAT_RETRY_FAILED", 39, TPAT_RETRY_FAILED_VALUE);
                TPAT_RETRY_FAILED = r42;
                Reason r43 = new Reason("CONFIG_REFRESH_FAILED", 40, 138);
                CONFIG_REFRESH_FAILED = r43;
                Reason r44 = new Reason("TEMPLATE_DOWNLOAD_ERROR", 41, 139);
                TEMPLATE_DOWNLOAD_ERROR = r44;
                Reason r45 = new Reason("INVALID_EVENT_ID_ERROR", 42, 200);
                INVALID_EVENT_ID_ERROR = r45;
                Reason r46 = new Reason("INVALID_PLACEMENT_ID", 43, 201);
                INVALID_PLACEMENT_ID = r46;
                Reason r47 = new Reason("AD_CONSUMED", 44, 202);
                AD_CONSUMED = r47;
                Reason r48 = new Reason("AD_IS_LOADING", 45, 203);
                AD_IS_LOADING = r48;
                Reason r49 = new Reason("AD_ALREADY_LOADED", 46, 204);
                AD_ALREADY_LOADED = r49;
                Reason r50 = new Reason("AD_IS_PLAYING", 47, 205);
                AD_IS_PLAYING = r50;
                Reason r51 = new Reason("AD_ALREADY_FAILED", 48, 206);
                AD_ALREADY_FAILED = r51;
                Reason r52 = new Reason("PLACEMENT_AD_TYPE_MISMATCH", 49, 207);
                PLACEMENT_AD_TYPE_MISMATCH = r52;
                Reason r53 = new Reason("INVALID_BID_PAYLOAD", 50, INVALID_BID_PAYLOAD_VALUE);
                INVALID_BID_PAYLOAD = r53;
                Reason r54 = new Reason("INVALID_JSON_BID_PAYLOAD", 51, INVALID_JSON_BID_PAYLOAD_VALUE);
                INVALID_JSON_BID_PAYLOAD = r54;
                Reason r55 = new Reason("AD_NOT_LOADED", 52, AD_NOT_LOADED_VALUE);
                AD_NOT_LOADED = r55;
                Reason r56 = new Reason("PLACEMENT_SLEEP", 53, PLACEMENT_SLEEP_VALUE);
                PLACEMENT_SLEEP = r56;
                Reason r57 = new Reason("INVALID_ADUNIT_BID_PAYLOAD", 54, INVALID_ADUNIT_BID_PAYLOAD_VALUE);
                INVALID_ADUNIT_BID_PAYLOAD = r57;
                Reason r58 = new Reason("INVALID_GZIP_BID_PAYLOAD", 55, INVALID_GZIP_BID_PAYLOAD_VALUE);
                INVALID_GZIP_BID_PAYLOAD = r58;
                Reason r59 = new Reason("AD_RESPONSE_EMPTY", 56, 215);
                AD_RESPONSE_EMPTY = r59;
                Reason r60 = new Reason("AD_RESPONSE_INVALID_TEMPLATE_TYPE", 57, AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE);
                AD_RESPONSE_INVALID_TEMPLATE_TYPE = r60;
                Reason r61 = new Reason("AD_RESPONSE_TIMED_OUT", 58, AD_RESPONSE_TIMED_OUT_VALUE);
                AD_RESPONSE_TIMED_OUT = r61;
                Reason r62 = new Reason("MRAID_JS_DOES_NOT_EXIST", 59, MRAID_JS_DOES_NOT_EXIST_VALUE);
                MRAID_JS_DOES_NOT_EXIST = r62;
                Reason r63 = new Reason("MRAID_JS_COPY_FAILED", 60, MRAID_JS_COPY_FAILED_VALUE);
                MRAID_JS_COPY_FAILED = r63;
                Reason r64 = new Reason("AD_RESPONSE_RETRY_AFTER", 61, AD_RESPONSE_RETRY_AFTER_VALUE);
                AD_RESPONSE_RETRY_AFTER = r64;
                Reason r65 = new Reason("AD_LOAD_FAIL_RETRY_AFTER", 62, AD_LOAD_FAIL_RETRY_AFTER_VALUE);
                AD_LOAD_FAIL_RETRY_AFTER = r65;
                Reason r66 = new Reason("INVALID_WATERFALL_PLACEMENT_ID", 63, INVALID_WATERFALL_PLACEMENT_ID_VALUE);
                INVALID_WATERFALL_PLACEMENT_ID = r66;
                Reason r67 = new Reason("STALE_CACHED_RESPONSE", 64, STALE_CACHED_RESPONSE_VALUE);
                STALE_CACHED_RESPONSE = r67;
                Reason r68 = new Reason("AD_LOAD_FAIL_EMPTY_BID_PAYLOAD", 65, 224);
                AD_LOAD_FAIL_EMPTY_BID_PAYLOAD = r68;
                Reason r69 = new Reason("AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH", 66, 225);
                AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH = r69;
                Reason r70 = new Reason("PRIVACY_ICON_FALLBACK_ERROR", 67, PRIVACY_ICON_FALLBACK_ERROR_VALUE);
                PRIVACY_ICON_FALLBACK_ERROR = r70;
                Reason r71 = new Reason("INVALID_CSB_DATA", 68, INVALID_CSB_DATA_VALUE);
                INVALID_CSB_DATA = r71;
                Reason r72 = new Reason("MRAID_ERROR", 69, 301);
                MRAID_ERROR = r72;
                Reason r73 = new Reason("INVALID_IFA_STATUS", 70, 302);
                INVALID_IFA_STATUS = r73;
                Reason r74 = new Reason("AD_EXPIRED", 71, 304);
                AD_EXPIRED = r74;
                Reason r75 = new Reason("MRAID_BRIDGE_ERROR", 72, 305);
                MRAID_BRIDGE_ERROR = r75;
                Reason r76 = new Reason("AD_EXPIRED_ON_PLAY", 73, 307);
                AD_EXPIRED_ON_PLAY = r76;
                Reason r77 = new Reason("AD_WIN_NOTIFICATION_ERROR", 74, 308);
                AD_WIN_NOTIFICATION_ERROR = r77;
                Reason r78 = new Reason("ASSET_FAILED_TO_DELETE", 75, 309);
                ASSET_FAILED_TO_DELETE = r78;
                Reason r79 = new Reason("AD_HTML_FAILED_TO_LOAD", 76, 310);
                AD_HTML_FAILED_TO_LOAD = r79;
                Reason r80 = new Reason("MRAID_JS_CALL_EMPTY", 77, 311);
                MRAID_JS_CALL_EMPTY = r80;
                Reason r81 = new Reason("DEEPLINK_OPEN_FAILED", 78, 312);
                DEEPLINK_OPEN_FAILED = r81;
                Reason r82 = new Reason("EVALUATE_JAVASCRIPT_FAILED", 79, 313);
                EVALUATE_JAVASCRIPT_FAILED = r82;
                Reason r83 = new Reason("LINK_COMMAND_OPEN_FAILED", 80, 314);
                LINK_COMMAND_OPEN_FAILED = r83;
                Reason r84 = new Reason("JSON_PARAMS_ENCODE_ERROR", 81, 315);
                JSON_PARAMS_ENCODE_ERROR = r84;
                Reason r85 = new Reason("GENERATE_JSON_DATA_ERROR", 82, 316);
                GENERATE_JSON_DATA_ERROR = r85;
                Reason r86 = new Reason("AD_CLOSED_TEMPLATE_ERROR", 83, 317);
                AD_CLOSED_TEMPLATE_ERROR = r86;
                Reason r87 = new Reason("AD_CLOSED_MISSING_HEARTBEAT", 84, 318);
                AD_CLOSED_MISSING_HEARTBEAT = r87;
                Reason r88 = new Reason("SILENT_MODE_MONITOR_ERROR", 85, SILENT_MODE_MONITOR_ERROR_VALUE);
                SILENT_MODE_MONITOR_ERROR = r88;
                Reason r89 = new Reason("WEBVIEW_ERROR", 86, 320);
                WEBVIEW_ERROR = r89;
                Reason r90 = new Reason("BLACK_SCREEN_DETECTION_ERROR", 87, 321);
                BLACK_SCREEN_DETECTION_ERROR = r90;
                Reason r91 = new Reason("MRAID_UNRECOGNIZED_COMMAND", 88, 322);
                MRAID_UNRECOGNIZED_COMMAND = r91;
                Reason r92 = new Reason("EMBEDDED_BROWSER_INVALID_INDEX", 89, EMBEDDED_BROWSER_INVALID_INDEX_VALUE);
                EMBEDDED_BROWSER_INVALID_INDEX = r92;
                Reason r93 = new Reason("EMBEDDED_BROWSER_INVALID_LANDING_URL", 90, EMBEDDED_BROWSER_INVALID_LANDING_URL_VALUE);
                EMBEDDED_BROWSER_INVALID_LANDING_URL = r93;
                Reason r94 = new Reason("EMBEDDED_BROWSER_PRESENTATION_FAILED", 91, EMBEDDED_BROWSER_PRESENTATION_FAILED_VALUE);
                EMBEDDED_BROWSER_PRESENTATION_FAILED = r94;
                Reason r95 = new Reason("EMBEDDED_BROWSER_INVALID_STORE_RULE", 92, EMBEDDED_BROWSER_INVALID_STORE_RULE_VALUE);
                EMBEDDED_BROWSER_INVALID_STORE_RULE = r95;
                Reason r96 = new Reason("EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED", 93, EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED_VALUE);
                EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED = r96;
                Reason r97 = new Reason("EMBEDDED_BROWSER_NAVIGATION_FAILED", 94, EMBEDDED_BROWSER_NAVIGATION_FAILED_VALUE);
                EMBEDDED_BROWSER_NAVIGATION_FAILED = r97;
                Reason r98 = new Reason("CONCURRENT_PLAYBACK_UNSUPPORTED", 95, 400);
                CONCURRENT_PLAYBACK_UNSUPPORTED = r98;
                Reason r99 = new Reason("BANNER_VIEW_INVALID_SIZE", 96, 500);
                BANNER_VIEW_INVALID_SIZE = r99;
                Reason r100 = new Reason("NATIVE_ASSET_ERROR", 97, 600);
                NATIVE_ASSET_ERROR = r100;
                Reason r101 = new Reason("NATIVE_VIDEO_PLAYBACK_ERROR", 98, 601);
                NATIVE_VIDEO_PLAYBACK_ERROR = r101;
                Reason r102 = new Reason("DNS_OVER_HTTP_FAILED", 99, 700);
                DNS_OVER_HTTP_FAILED = r102;
                Reason r103 = new Reason("DOH_FETCH_FAILED", 100, 701);
                DOH_FETCH_FAILED = r103;
                Reason r104 = new Reason("WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE", 101, 2000);
                WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE = r104;
                Reason r105 = new Reason("WEB_VIEW_FAILED_NAVIGATION", 102, 2001);
                WEB_VIEW_FAILED_NAVIGATION = r105;
                Reason r106 = new Reason("STORE_KIT_LOAD_ERROR", 103, 2002);
                STORE_KIT_LOAD_ERROR = r106;
                Reason r107 = new Reason("OMSDK_COPY_ERROR", 104, 2003);
                OMSDK_COPY_ERROR = r107;
                Reason r108 = new Reason("STORE_OVERLAY_LOAD_ERROR", 105, 2004);
                STORE_OVERLAY_LOAD_ERROR = r108;
                Reason r109 = new Reason("REACHABILITY_INITIALIZATION_FAILED", 106, 2005);
                REACHABILITY_INITIALIZATION_FAILED = r109;
                Reason r110 = new Reason("UNKNOWN_RADIO_ACCESS_TECHNOLOGY", 107, 2006);
                UNKNOWN_RADIO_ACCESS_TECHNOLOGY = r110;
                Reason r111 = new Reason("STORE_KIT_PRESENTATION_ERROR", 108, 2007);
                STORE_KIT_PRESENTATION_ERROR = r111;
                Reason r112 = new Reason("STORE_OVERLAY_PRESENTATION_ERROR", 109, 2008);
                STORE_OVERLAY_PRESENTATION_ERROR = r112;
                Reason r113 = new Reason("INVALID_PLAY_PARAMETER", 110, 2009);
                INVALID_PLAY_PARAMETER = r113;
                Reason r114 = new Reason("STORE_OVERLAY_DISMISSAL_ERROR", 111, 2010);
                STORE_OVERLAY_DISMISSAL_ERROR = r114;
                Reason r115 = new Reason("PRESENTER_DEALLOCATED_BEFORE_LOAD_COMPLETION", ASSET_REQUEST_ERROR_VALUE, 2011);
                PRESENTER_DEALLOCATED_BEFORE_LOAD_COMPLETION = r115;
                Reason r116 = new Reason("APP_IMPRESSION_CREATION_FAILED", ASSET_RESPONSE_DATA_ERROR_VALUE, 2012);
                APP_IMPRESSION_CREATION_FAILED = r116;
                Reason r117 = new Reason("HANDLE_TAP_FAILED", ASSET_WRITE_ERROR_VALUE, 2013);
                HANDLE_TAP_FAILED = r117;
                Reason r118 = new Reason("HAPTIC_ENGINE_ERROR", INVALID_INDEX_URL_VALUE, 2014);
                HAPTIC_ENGINE_ERROR = r118;
                Reason r119 = new Reason("OUT_OF_MEMORY", 116, 3001);
                OUT_OF_MEMORY = r119;
                Reason r120 = new Reason("INLINE_INSTALL_ERROR", ASSET_FAILED_STATUS_CODE_VALUE, 3002);
                INLINE_INSTALL_ERROR = r120;
                Reason r121 = new Reason("VUNGLE_OIT_CREATION_ERROR", PROTOBUF_SERIALIZATION_ERROR_VALUE, 4000);
                VUNGLE_OIT_CREATION_ERROR = r121;
                Reason r122 = new Reason("MEDIATION_ERROR", JSON_ENCODE_ERROR_VALUE, 5000);
                MEDIATION_ERROR = r122;
                Reason r123 = new Reason("AD_NO_FILL", AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 10001);
                AD_NO_FILL = r123;
                Reason r124 = new Reason("AD_LOAD_TOO_FREQUENTLY", TPAT_ERROR_VALUE, 10002);
                AD_LOAD_TOO_FREQUENTLY = r124;
                Reason r125 = new Reason("AD_SERVER_ERROR", 122, 20001);
                AD_SERVER_ERROR = r125;
                Reason r126 = new Reason("AD_PUBLISHER_MISMATCH", INVALID_RI_ENDPOINT_VALUE, AD_PUBLISHER_MISMATCH_VALUE);
                AD_PUBLISHER_MISMATCH = r126;
                Reason r127 = new Reason("AD_INTERNAL_INTEGRATION_ERROR", INVALID_LOG_ERROR_ENDPOINT_VALUE, AD_INTERNAL_INTEGRATION_ERROR_VALUE);
                AD_INTERNAL_INTEGRATION_ERROR = r127;
                Reason r128 = new Reason("CONFIG_NOT_FOUND_ERROR", INVALID_METRICS_ENDPOINT_VALUE, CONFIG_NOT_FOUND_ERROR_VALUE);
                CONFIG_NOT_FOUND_ERROR = r128;
                Reason r129 = new Reason("UNRECOGNIZED", ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, -1);
                UNRECOGNIZED = r129;
                $VALUES = new Reason[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129};
                internalValueMap = new AnonymousClass1();
            }

            private Reason(String r3, int r4, int r5) {
                super(r3, r4);
                this.value = r5;
            }

            public static Reason forNumber(int r3) {
                if (r3 == 2) goto L308;
                if (r3 == 3) goto L306;
                if (r3 == 4) goto L304;
                if (r3 == 6) goto L302;
                if (r3 == 7) goto L300;
                if (r3 == 301) goto L298;
                if (r3 == 302) goto L296;
                if (r3 == 304) goto L294;
                if (r3 == 305) goto L292;
                if (r3 == 0) goto L290;
                if (r3 == 400) goto L288;
                if (r3 == 500) goto L286;
                if (r3 == 4000) goto L284;
                if (r3 == 5000) goto L282;
                if (r3 == 20001) goto L280;
                if (r3 == 600) goto L278;
                if (r3 == 601) goto L276;
                if (r3 == 700) goto L274;
                if (r3 == 701) goto L272;
                if (r3 == 3001) goto L270;
                if (r3 == 3002) goto L268;
                if (r3 == 10001) goto L266;
                if (r3 == 10002) goto L264;
                switch(r3) {
                    case 307: goto L262;
                    case 308: goto L260;
                    case 309: goto L258;
                    case 310: goto L256;
                    case 311: goto L254;
                    case 312: goto L252;
                    case 313: goto L250;
                    case 314: goto L248;
                    case 315: goto L246;
                    case 316: goto L244;
                    case 317: goto L242;
                    case 318: goto L240;
                    case 319: goto L238;
                    case 320: goto L236;
                    case 321: goto L234;
                    case 322: goto L232;
                    case 323: goto L230;
                    case 324: goto L228;
                    case 325: goto L226;
                    case 326: goto L224;
                    case 327: goto L222;
                    case 328: goto L220;
                    default: goto L48;
                };
            L48:
                switch(r3) {
                    case 2000: goto L218;
                    case 2001: goto L216;
                    case 2002: goto L214;
                    case 2003: goto L212;
                    case 2004: goto L210;
                    case 2005: goto L208;
                    case 2006: goto L206;
                    case 2007: goto L204;
                    case 2008: goto L202;
                    case 2009: goto L200;
                    case 2010: goto L198;
                    case 2011: goto L196;
                    case 2012: goto L194;
                    case 2013: goto L192;
                    case 2014: goto L190;
                    default: goto L49;
                };
            L49:
                switch(r3) {
                    case 30001: goto L188;
                    case 30002: goto L186;
                    case 30003: goto L184;
                    default: goto L50;
                };
            L50:
                switch(r3) {
                    case 101: goto L182;
                    case 102: goto L180;
                    case 103: goto L178;
                    case 104: goto L176;
                    case 105: goto L174;
                    case 106: goto L172;
                    default: goto L51;
                };
            L51:
                switch(r3) {
                    case 109: goto L170;
                    case 110: goto L168;
                    case 111: goto L166;
                    case 112: goto L164;
                    case 113: goto L162;
                    case 114: goto L160;
                    case 115: goto L158;
                    case 116: goto L156;
                    case 117: goto L154;
                    case 118: goto L152;
                    case 119: goto L150;
                    default: goto L52;
                };
            L52:
                switch(r3) {
                    case 121: goto L148;
                    case 122: goto L146;
                    case 123: goto L144;
                    case 124: goto L142;
                    case 125: goto L140;
                    case 126: goto L138;
                    case 127: goto L136;
                    case 128: goto L134;
                    case 129: goto L132;
                    case 130: goto L130;
                    case 131: goto L128;
                    case 132: goto L126;
                    case 133: goto L124;
                    case 134: goto L122;
                    case 135: goto L120;
                    case 136: goto L118;
                    case 137: goto L116;
                    case 138: goto L114;
                    case 139: goto L112;
                    default: goto L53;
                };
            L53:
                switch(r3) {
                    case 200: goto L110;
                    case 201: goto L108;
                    case 202: goto L106;
                    case 203: goto L104;
                    case 204: goto L102;
                    case 205: goto L100;
                    case 206: goto L98;
                    case 207: goto L96;
                    case 208: goto L94;
                    case 209: goto L92;
                    case 210: goto L90;
                    default: goto L54;
                };
            L54:
                switch(r3) {
                    case 212: goto L88;
                    case 213: goto L86;
                    case 214: goto L84;
                    case 215: goto L82;
                    case 216: goto L80;
                    case 217: goto L78;
                    case 218: goto L76;
                    case 219: goto L74;
                    case 220: goto L72;
                    case 221: goto L70;
                    case 222: goto L68;
                    case 223: goto L66;
                    case 224: goto L64;
                    case 225: goto L62;
                    case 226: goto L60;
                    case 227: goto L58;
                    default: goto L55;
                };
            L55:
                return null;
            L58:
                return INVALID_CSB_DATA;
            L60:
                return PRIVACY_ICON_FALLBACK_ERROR;
            L62:
                return AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH;
            L64:
                return AD_LOAD_FAIL_EMPTY_BID_PAYLOAD;
            L66:
                return STALE_CACHED_RESPONSE;
            L68:
                return INVALID_WATERFALL_PLACEMENT_ID;
            L70:
                return AD_LOAD_FAIL_RETRY_AFTER;
            L72:
                return AD_RESPONSE_RETRY_AFTER;
            L74:
                return MRAID_JS_COPY_FAILED;
            L76:
                return MRAID_JS_DOES_NOT_EXIST;
            L78:
                return AD_RESPONSE_TIMED_OUT;
            L80:
                return AD_RESPONSE_INVALID_TEMPLATE_TYPE;
            L82:
                return AD_RESPONSE_EMPTY;
            L84:
                return INVALID_GZIP_BID_PAYLOAD;
            L86:
                return INVALID_ADUNIT_BID_PAYLOAD;
            L88:
                return PLACEMENT_SLEEP;
            L90:
                return AD_NOT_LOADED;
            L92:
                return INVALID_JSON_BID_PAYLOAD;
            L94:
                return INVALID_BID_PAYLOAD;
            L96:
                return PLACEMENT_AD_TYPE_MISMATCH;
            L98:
                return AD_ALREADY_FAILED;
            L100:
                return AD_IS_PLAYING;
            L102:
                return AD_ALREADY_LOADED;
            L104:
                return AD_IS_LOADING;
            L106:
                return AD_CONSUMED;
            L108:
                return INVALID_PLACEMENT_ID;
            L110:
                return INVALID_EVENT_ID_ERROR;
            L112:
                return TEMPLATE_DOWNLOAD_ERROR;
            L114:
                return CONFIG_REFRESH_FAILED;
            L116:
                return TPAT_RETRY_FAILED;
            L118:
                return PRIVACY_URL_ERROR;
            L120:
                return INVALID_CONFIG_RESPONSE;
            L122:
                return STORE_REGION_CODE_ERROR;
            L124:
                return OMSDK_JS_WRITE_FAILED;
            L126:
                return OMSDK_DOWNLOAD_JS_ERROR;
            L128:
                return MRAID_JS_WRITE_FAILED;
            L130:
                return MRAID_DOWNLOAD_JS_ERROR;
            L132:
                return EMPTY_TPAT_ERROR;
            L134:
                return INVALID_TPAT_KEY;
            L136:
                return ASSET_FAILED_MAX_SPACE_EXCEEDED;
            L138:
                return ASSET_FAILED_INSUFFICIENT_SPACE;
            L140:
                return INVALID_METRICS_ENDPOINT;
            L142:
                return INVALID_LOG_ERROR_ENDPOINT;
            L144:
                return INVALID_RI_ENDPOINT;
            L146:
                return INVALID_ADS_ENDPOINT;
            L148:
                return TPAT_ERROR;
            L150:
                return JSON_ENCODE_ERROR;
            L152:
                return PROTOBUF_SERIALIZATION_ERROR;
            L154:
                return ASSET_FAILED_STATUS_CODE;
            L156:
                return GZIP_ENCODE_ERROR;
            L158:
                return INVALID_INDEX_URL;
            L160:
                return ASSET_WRITE_ERROR;
            L162:
                return ASSET_RESPONSE_DATA_ERROR;
            L164:
                return ASSET_REQUEST_ERROR;
            L166:
                return INVALID_ASSET_URL;
            L168:
                return INVALID_CTA_URL;
            L170:
                return TEMPLATE_UNZIP_ERROR;
            L172:
                return INVALID_REQUEST_BUILDER_ERROR;
            L174:
                return INVALID_TEMPLATE_URL;
            L176:
                return API_FAILED_STATUS_CODE;
            L178:
                return API_RESPONSE_DECODE_ERROR;
            L180:
                return API_RESPONSE_DATA_ERROR;
            L182:
                return API_REQUEST_ERROR;
            L184:
                return CONFIG_NOT_FOUND_ERROR;
            L186:
                return AD_INTERNAL_INTEGRATION_ERROR;
            L188:
                return AD_PUBLISHER_MISMATCH;
            L190:
                return HAPTIC_ENGINE_ERROR;
            L192:
                return HANDLE_TAP_FAILED;
            L194:
                return APP_IMPRESSION_CREATION_FAILED;
            L196:
                return PRESENTER_DEALLOCATED_BEFORE_LOAD_COMPLETION;
            L198:
                return STORE_OVERLAY_DISMISSAL_ERROR;
            L200:
                return INVALID_PLAY_PARAMETER;
            L202:
                return STORE_OVERLAY_PRESENTATION_ERROR;
            L204:
                return STORE_KIT_PRESENTATION_ERROR;
            L206:
                return UNKNOWN_RADIO_ACCESS_TECHNOLOGY;
            L208:
                return REACHABILITY_INITIALIZATION_FAILED;
            L210:
                return STORE_OVERLAY_LOAD_ERROR;
            L212:
                return OMSDK_COPY_ERROR;
            L214:
                return STORE_KIT_LOAD_ERROR;
            L216:
                return WEB_VIEW_FAILED_NAVIGATION;
            L218:
                return WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE;
            L220:
                return EMBEDDED_BROWSER_NAVIGATION_FAILED;
            L222:
                return EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED;
            L224:
                return EMBEDDED_BROWSER_INVALID_STORE_RULE;
            L226:
                return EMBEDDED_BROWSER_PRESENTATION_FAILED;
            L228:
                return EMBEDDED_BROWSER_INVALID_LANDING_URL;
            L230:
                return EMBEDDED_BROWSER_INVALID_INDEX;
            L232:
                return MRAID_UNRECOGNIZED_COMMAND;
            L234:
                return BLACK_SCREEN_DETECTION_ERROR;
            L236:
                return WEBVIEW_ERROR;
            L238:
                return SILENT_MODE_MONITOR_ERROR;
            L240:
                return AD_CLOSED_MISSING_HEARTBEAT;
            L242:
                return AD_CLOSED_TEMPLATE_ERROR;
            L244:
                return GENERATE_JSON_DATA_ERROR;
            L246:
                return JSON_PARAMS_ENCODE_ERROR;
            L248:
                return LINK_COMMAND_OPEN_FAILED;
            L250:
                return EVALUATE_JAVASCRIPT_FAILED;
            L252:
                return DEEPLINK_OPEN_FAILED;
            L254:
                return MRAID_JS_CALL_EMPTY;
            L256:
                return AD_HTML_FAILED_TO_LOAD;
            L258:
                return ASSET_FAILED_TO_DELETE;
            L260:
                return AD_WIN_NOTIFICATION_ERROR;
            L262:
                return AD_EXPIRED_ON_PLAY;
            L264:
                return AD_LOAD_TOO_FREQUENTLY;
            L266:
                return AD_NO_FILL;
            L268:
                return INLINE_INSTALL_ERROR;
            L270:
                return OUT_OF_MEMORY;
            L272:
                return DOH_FETCH_FAILED;
            L274:
                return DNS_OVER_HTTP_FAILED;
            L276:
                return NATIVE_VIDEO_PLAYBACK_ERROR;
            L278:
                return NATIVE_ASSET_ERROR;
            L280:
                return AD_SERVER_ERROR;
            L282:
                return MEDIATION_ERROR;
            L284:
                return VUNGLE_OIT_CREATION_ERROR;
            L286:
                return BANNER_VIEW_INVALID_SIZE;
            L288:
                return CONCURRENT_PLAYBACK_UNSUPPORTED;
            L290:
                return UNKNOWN_ERROR;
            L292:
                return MRAID_BRIDGE_ERROR;
            L294:
                return AD_EXPIRED;
            L296:
                return INVALID_IFA_STATUS;
            L298:
                return MRAID_ERROR;
            L300:
                return USER_AGENT_ERROR;
            L302:
                return SDK_NOT_INITIALIZED;
            L304:
                return ALREADY_INITIALIZED;
            L306:
                return CURRENTLY_INITIALIZING;
            L308:
                return INVALID_APP_ID;
            }

            public static Internal.EnumLiteMap<Reason> internalGetValueMap() {
                return internalValueMap;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return ReasonVerifier.INSTANCE;
            }

            public static Reason valueOf(String r3) {
                return (Reason) Enum.valueOf(Reason.class, r3);
            }

            public static Reason[] values() {
                return (Reason[]) $VALUES.clone();
            }

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                if (this == UNRECOGNIZED) goto L7;
                return this.value;
            L7:
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static Reason valueOf(int r3) {
                return forNumber(r3);
            }
        }

        static {
            SDKError r3 = new SDKError();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(SDKError.class, r3);
        }

        private SDKError() {
            this.message_ = "";
            this.eventId_ = "";
            this.make_ = "";
            this.model_ = "";
            this.os_ = "";
            this.osVersion_ = "";
            this.connectionType_ = "";
            this.connectionTypeDetail_ = "";
            this.placementReferenceId_ = "";
            this.creativeId_ = "";
            this.sessionId_ = "";
            this.placementType_ = "";
            this.adSource_ = "";
            this.mediationName_ = "";
            this.vmVersion_ = "";
            this.adState_ = "";
            this.experiments_ = "";
            this.adapterAdFormat_ = "";
            this.connectionTypeDetailAndroid_ = "";
        }

        public static /* synthetic */ void access$1000(SDKError r3) {
            r3.clearAt();
        }

        public static /* synthetic */ void access$1100(SDKError r3, int r4) {
            r3.setReasonValue(r4);
        }

        public static /* synthetic */ void access$1200(SDKError r3, Reason r4) {
            r3.setReason(r4);
        }

        public static /* synthetic */ void access$1300(SDKError r3) {
            r3.clearReason();
        }

        public static /* synthetic */ void access$1400(SDKError r3, String r4) {
            r3.setMessage(r4);
        }

        public static /* synthetic */ void access$1500(SDKError r3) {
            r3.clearMessage();
        }

        public static /* synthetic */ void access$1600(SDKError r3, ByteString r4) {
            r3.setMessageBytes(r4);
        }

        public static /* synthetic */ void access$1700(SDKError r3, String r4) {
            r3.setEventId(r4);
        }

        public static /* synthetic */ void access$1800(SDKError r3) {
            r3.clearEventId();
        }

        public static /* synthetic */ void access$1900(SDKError r3, ByteString r4) {
            r3.setEventIdBytes(r4);
        }

        public static /* synthetic */ void access$2000(SDKError r3, String r4) {
            r3.setMake(r4);
        }

        public static /* synthetic */ void access$2100(SDKError r3) {
            r3.clearMake();
        }

        public static /* synthetic */ void access$2200(SDKError r3, ByteString r4) {
            r3.setMakeBytes(r4);
        }

        public static /* synthetic */ void access$2300(SDKError r3, String r4) {
            r3.setModel(r4);
        }

        public static /* synthetic */ void access$2400(SDKError r3) {
            r3.clearModel();
        }

        public static /* synthetic */ void access$2500(SDKError r3, ByteString r4) {
            r3.setModelBytes(r4);
        }

        public static /* synthetic */ void access$2600(SDKError r3, String r4) {
            r3.setOs(r4);
        }

        public static /* synthetic */ void access$2700(SDKError r3) {
            r3.clearOs();
        }

        public static /* synthetic */ void access$2800(SDKError r3, ByteString r4) {
            r3.setOsBytes(r4);
        }

        public static /* synthetic */ void access$2900(SDKError r3, String r4) {
            r3.setOsVersion(r4);
        }

        public static /* synthetic */ void access$3000(SDKError r3) {
            r3.clearOsVersion();
        }

        public static /* synthetic */ void access$3100(SDKError r3, ByteString r4) {
            r3.setOsVersionBytes(r4);
        }

        public static /* synthetic */ void access$3200(SDKError r3, String r4) {
            r3.setConnectionType(r4);
        }

        public static /* synthetic */ void access$3300(SDKError r3) {
            r3.clearConnectionType();
        }

        public static /* synthetic */ void access$3400(SDKError r3, ByteString r4) {
            r3.setConnectionTypeBytes(r4);
        }

        public static /* synthetic */ void access$3500(SDKError r3, String r4) {
            r3.setConnectionTypeDetail(r4);
        }

        public static /* synthetic */ void access$3600(SDKError r3) {
            r3.clearConnectionTypeDetail();
        }

        public static /* synthetic */ void access$3700(SDKError r3, ByteString r4) {
            r3.setConnectionTypeDetailBytes(r4);
        }

        public static /* synthetic */ void access$3800(SDKError r3, String r4) {
            r3.setPlacementReferenceId(r4);
        }

        public static /* synthetic */ void access$3900(SDKError r3) {
            r3.clearPlacementReferenceId();
        }

        public static /* synthetic */ void access$4000(SDKError r3, ByteString r4) {
            r3.setPlacementReferenceIdBytes(r4);
        }

        public static /* synthetic */ void access$4100(SDKError r3, String r4) {
            r3.setCreativeId(r4);
        }

        public static /* synthetic */ void access$4200(SDKError r3) {
            r3.clearCreativeId();
        }

        public static /* synthetic */ void access$4300(SDKError r3, ByteString r4) {
            r3.setCreativeIdBytes(r4);
        }

        public static /* synthetic */ void access$4400(SDKError r3, String r4) {
            r3.setSessionId(r4);
        }

        public static /* synthetic */ void access$4500(SDKError r3) {
            r3.clearSessionId();
        }

        public static /* synthetic */ void access$4600(SDKError r3, ByteString r4) {
            r3.setSessionIdBytes(r4);
        }

        public static /* synthetic */ void access$4700(SDKError r3, long r4) {
            r3.setIsHbPlacement(r4);
        }

        public static /* synthetic */ void access$4800(SDKError r3) {
            r3.clearIsHbPlacement();
        }

        public static /* synthetic */ void access$4900(SDKError r3, String r4) {
            r3.setPlacementType(r4);
        }

        public static /* synthetic */ void access$5000(SDKError r3) {
            r3.clearPlacementType();
        }

        public static /* synthetic */ void access$5100(SDKError r3, ByteString r4) {
            r3.setPlacementTypeBytes(r4);
        }

        public static /* synthetic */ void access$5200(SDKError r3, String r4) {
            r3.setAdSource(r4);
        }

        public static /* synthetic */ void access$5300(SDKError r3) {
            r3.clearAdSource();
        }

        public static /* synthetic */ void access$5400(SDKError r3, ByteString r4) {
            r3.setAdSourceBytes(r4);
        }

        public static /* synthetic */ void access$5500(SDKError r3, long r4) {
            r3.setAppState(r4);
        }

        public static /* synthetic */ void access$5600(SDKError r3) {
            r3.clearAppState();
        }

        public static /* synthetic */ void access$5700(SDKError r3, String r4) {
            r3.setMediationName(r4);
        }

        public static /* synthetic */ void access$5800(SDKError r3) {
            r3.clearMediationName();
        }

        public static /* synthetic */ void access$5900(SDKError r3, ByteString r4) {
            r3.setMediationNameBytes(r4);
        }

        public static /* synthetic */ void access$6000(SDKError r3, String r4) {
            r3.setVmVersion(r4);
        }

        public static /* synthetic */ void access$6100(SDKError r3) {
            r3.clearVmVersion();
        }

        public static /* synthetic */ void access$6200(SDKError r3, ByteString r4) {
            r3.setVmVersionBytes(r4);
        }

        public static /* synthetic */ void access$6300(SDKError r3, boolean r4) {
            r3.setIsAdoEnabled(r4);
        }

        public static /* synthetic */ void access$6400(SDKError r3) {
            r3.clearIsAdoEnabled();
        }

        public static /* synthetic */ void access$6500(SDKError r3, boolean r4) {
            r3.setIsPartialDownloadEnabled(r4);
        }

        public static /* synthetic */ void access$6600(SDKError r3) {
            r3.clearIsPartialDownloadEnabled();
        }

        public static /* synthetic */ void access$6700(SDKError r3, boolean r4) {
            r3.setIsAdPodding(r4);
        }

        public static /* synthetic */ void access$6800(SDKError r3) {
            r3.clearIsAdPodding();
        }

        public static /* synthetic */ void access$6900(SDKError r3, String r4) {
            r3.setAdState(r4);
        }

        public static /* synthetic */ void access$7000(SDKError r3) {
            r3.clearAdState();
        }

        public static /* synthetic */ void access$7100(SDKError r3, ByteString r4) {
            r3.setAdStateBytes(r4);
        }

        public static /* synthetic */ void access$7200(SDKError r3, String r4) {
            r3.setExperiments(r4);
        }

        public static /* synthetic */ void access$7300(SDKError r3) {
            r3.clearExperiments();
        }

        public static /* synthetic */ void access$7400(SDKError r3, ByteString r4) {
            r3.setExperimentsBytes(r4);
        }

        public static /* synthetic */ void access$7500(SDKError r3, long r4) {
            r3.setAdLoadType(r4);
        }

        public static /* synthetic */ void access$7600(SDKError r3) {
            r3.clearAdLoadType();
        }

        public static /* synthetic */ void access$7700(SDKError r3, String r4) {
            r3.setAdapterAdFormat(r4);
        }

        public static /* synthetic */ void access$7800(SDKError r3) {
            r3.clearAdapterAdFormat();
        }

        public static /* synthetic */ void access$7900(SDKError r3, ByteString r4) {
            r3.setAdapterAdFormatBytes(r4);
        }

        public static /* synthetic */ SDKError access$800() {
            return DEFAULT_INSTANCE;
        }

        public static /* synthetic */ void access$8000(SDKError r3, boolean r4) {
            r3.setIsWebViewPrewarmEnabled(r4);
        }

        public static /* synthetic */ void access$8100(SDKError r3) {
            r3.clearIsWebViewPrewarmEnabled();
        }

        public static /* synthetic */ void access$8200(SDKError r3, String r4) {
            r3.setConnectionTypeDetailAndroid(r4);
        }

        public static /* synthetic */ void access$8300(SDKError r3) {
            r3.clearConnectionTypeDetailAndroid();
        }

        public static /* synthetic */ void access$8400(SDKError r3, ByteString r4) {
            r3.setConnectionTypeDetailAndroidBytes(r4);
        }

        public static /* synthetic */ void access$8500(SDKError r3, boolean r4) {
            r3.setIsLowDataModeEnabled(r4);
        }

        public static /* synthetic */ void access$8600(SDKError r3) {
            r3.clearIsLowDataModeEnabled();
        }

        public static /* synthetic */ void access$900(SDKError r3, long r4) {
            r3.setAt(r4);
        }

        private void clearAdLoadType() {
            this.adLoadType_ = 0;
        }

        private void clearAdSource() {
            this.adSource_ = getDefaultInstance().getAdSource();
        }

        private void clearAdState() {
            this.adState_ = getDefaultInstance().getAdState();
        }

        private void clearAdapterAdFormat() {
            this.adapterAdFormat_ = getDefaultInstance().getAdapterAdFormat();
        }

        private void clearAppState() {
            this.appState_ = 0;
        }

        private void clearAt() {
            this.at_ = 0;
        }

        private void clearConnectionType() {
            this.connectionType_ = getDefaultInstance().getConnectionType();
        }

        private void clearConnectionTypeDetail() {
            this.connectionTypeDetail_ = getDefaultInstance().getConnectionTypeDetail();
        }

        private void clearConnectionTypeDetailAndroid() {
            this.connectionTypeDetailAndroid_ = getDefaultInstance().getConnectionTypeDetailAndroid();
        }

        private void clearCreativeId() {
            this.creativeId_ = getDefaultInstance().getCreativeId();
        }

        private void clearEventId() {
            this.eventId_ = getDefaultInstance().getEventId();
        }

        private void clearExperiments() {
            this.experiments_ = getDefaultInstance().getExperiments();
        }

        private void clearIsAdPodding() {
            this.isAdPodding_ = false;
        }

        private void clearIsAdoEnabled() {
            this.isAdoEnabled_ = false;
        }

        private void clearIsHbPlacement() {
            this.isHbPlacement_ = 0;
        }

        private void clearIsLowDataModeEnabled() {
            this.isLowDataModeEnabled_ = false;
        }

        private void clearIsPartialDownloadEnabled() {
            this.isPartialDownloadEnabled_ = false;
        }

        private void clearIsWebViewPrewarmEnabled() {
            this.isWebViewPrewarmEnabled_ = false;
        }

        private void clearMake() {
            this.make_ = getDefaultInstance().getMake();
        }

        private void clearMediationName() {
            this.mediationName_ = getDefaultInstance().getMediationName();
        }

        private void clearMessage() {
            this.message_ = getDefaultInstance().getMessage();
        }

        private void clearModel() {
            this.model_ = getDefaultInstance().getModel();
        }

        private void clearOs() {
            this.os_ = getDefaultInstance().getOs();
        }

        private void clearOsVersion() {
            this.osVersion_ = getDefaultInstance().getOsVersion();
        }

        private void clearPlacementReferenceId() {
            this.placementReferenceId_ = getDefaultInstance().getPlacementReferenceId();
        }

        private void clearPlacementType() {
            this.placementType_ = getDefaultInstance().getPlacementType();
        }

        private void clearReason() {
            this.reason_ = 0;
        }

        private void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        private void clearVmVersion() {
            this.vmVersion_ = getDefaultInstance().getVmVersion();
        }

        public static SDKError getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKError parseDelimitedFrom(InputStream r3) throws IOException {
            return (SDKError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKError parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<SDKError> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdLoadType(long r3) {
            this.adLoadType_ = r3;
        }

        private void setAdSource(String r3) {
            r3.getClass();
            this.adSource_ = r3;
        }

        private void setAdSourceBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.adSource_ = r3.toStringUtf8();
        }

        private void setAdState(String r3) {
            r3.getClass();
            this.adState_ = r3;
        }

        private void setAdStateBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.adState_ = r3.toStringUtf8();
        }

        private void setAdapterAdFormat(String r3) {
            r3.getClass();
            this.adapterAdFormat_ = r3;
        }

        private void setAdapterAdFormatBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.adapterAdFormat_ = r3.toStringUtf8();
        }

        private void setAppState(long r3) {
            this.appState_ = r3;
        }

        private void setAt(long r3) {
            this.at_ = r3;
        }

        private void setConnectionType(String r3) {
            r3.getClass();
            this.connectionType_ = r3;
        }

        private void setConnectionTypeBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.connectionType_ = r3.toStringUtf8();
        }

        private void setConnectionTypeDetail(String r3) {
            r3.getClass();
            this.connectionTypeDetail_ = r3;
        }

        private void setConnectionTypeDetailAndroid(String r3) {
            r3.getClass();
            this.connectionTypeDetailAndroid_ = r3;
        }

        private void setConnectionTypeDetailAndroidBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.connectionTypeDetailAndroid_ = r3.toStringUtf8();
        }

        private void setConnectionTypeDetailBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.connectionTypeDetail_ = r3.toStringUtf8();
        }

        private void setCreativeId(String r3) {
            r3.getClass();
            this.creativeId_ = r3;
        }

        private void setCreativeIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.creativeId_ = r3.toStringUtf8();
        }

        private void setEventId(String r3) {
            r3.getClass();
            this.eventId_ = r3;
        }

        private void setEventIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.eventId_ = r3.toStringUtf8();
        }

        private void setExperiments(String r3) {
            r3.getClass();
            this.experiments_ = r3;
        }

        private void setExperimentsBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.experiments_ = r3.toStringUtf8();
        }

        private void setIsAdPodding(boolean r3) {
            this.isAdPodding_ = r3;
        }

        private void setIsAdoEnabled(boolean r3) {
            this.isAdoEnabled_ = r3;
        }

        private void setIsHbPlacement(long r3) {
            this.isHbPlacement_ = r3;
        }

        private void setIsLowDataModeEnabled(boolean r3) {
            this.isLowDataModeEnabled_ = r3;
        }

        private void setIsPartialDownloadEnabled(boolean r3) {
            this.isPartialDownloadEnabled_ = r3;
        }

        private void setIsWebViewPrewarmEnabled(boolean r3) {
            this.isWebViewPrewarmEnabled_ = r3;
        }

        private void setMake(String r3) {
            r3.getClass();
            this.make_ = r3;
        }

        private void setMakeBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.make_ = r3.toStringUtf8();
        }

        private void setMediationName(String r3) {
            r3.getClass();
            this.mediationName_ = r3;
        }

        private void setMediationNameBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.mediationName_ = r3.toStringUtf8();
        }

        private void setMessage(String r3) {
            r3.getClass();
            this.message_ = r3;
        }

        private void setMessageBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.message_ = r3.toStringUtf8();
        }

        private void setModel(String r3) {
            r3.getClass();
            this.model_ = r3;
        }

        private void setModelBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.model_ = r3.toStringUtf8();
        }

        private void setOs(String r3) {
            r3.getClass();
            this.os_ = r3;
        }

        private void setOsBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.os_ = r3.toStringUtf8();
        }

        private void setOsVersion(String r3) {
            r3.getClass();
            this.osVersion_ = r3;
        }

        private void setOsVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.osVersion_ = r3.toStringUtf8();
        }

        private void setPlacementReferenceId(String r3) {
            r3.getClass();
            this.placementReferenceId_ = r3;
        }

        private void setPlacementReferenceIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.placementReferenceId_ = r3.toStringUtf8();
        }

        private void setPlacementType(String r3) {
            r3.getClass();
            this.placementType_ = r3;
        }

        private void setPlacementTypeBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.placementType_ = r3.toStringUtf8();
        }

        private void setReason(Reason r3) {
            this.reason_ = r3.getNumber();
        }

        private void setReasonValue(int r3) {
            this.reason_ = r3;
        }

        private void setSessionId(String r3) {
            r3.getClass();
            this.sessionId_ = r3;
        }

        private void setSessionIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.sessionId_ = r3.toStringUtf8();
        }

        private void setVmVersion(String r3) {
            r3.getClass();
            this.vmVersion_ = r3;
        }

        private void setVmVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.vmVersion_ = r3.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r32, Object r33, Object r34) {
            AnonymousClass1 r3 = null;
            switch(AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[r32.ordinal()]) {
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
            Parser<SDKError> r4 = PARSER;
            if (r4 == null) goto L12;
            return r4;
        L12:
            monitor-enter(SDKError.class);
            Parser r5 = PARSER;     // Catch: Throwable -> L16
            if (r5 != null) goto L18;
            r5 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r5;     // Catch: Throwable -> L16
        L18:
            monitor-exit(SDKError.class);     // Catch: Throwable -> L16
            return r5;
        L16:
            th = move-exception;
            throw th;
        L25:
            SDKError r6 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r6, "\u0000\u001d\u0000\u0000\u0001É\u001d\u0000\u0000\u0000\u0001\u0002\u0002\f\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈ\fȈ\rȈ\u000e\u0002\u000fȈ\u0010Ȉ\u0011\u0002\u0012Ȉ\u0013Ȉ\u0014\u0007\u0015\u0007\u0016\u0007\u0017Ȉ\u0018Ȉ\u0019\u0002\u001aȈ\u001b\u0007eȈÉ\u0007", new Object[]{"at_", "reason_", "message_", "eventId_", "make_", "model_", "os_", "osVersion_", "connectionType_", "connectionTypeDetail_", "placementReferenceId_", "creativeId_", "sessionId_", "isHbPlacement_", "placementType_", "adSource_", "appState_", "mediationName_", "vmVersion_", "isAdoEnabled_", "isPartialDownloadEnabled_", "isAdPodding_", "adState_", "experiments_", "adLoadType_", "adapterAdFormat_", "isWebViewPrewarmEnabled_", "connectionTypeDetailAndroid_", "isLowDataModeEnabled_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r3);
        L30:
            return new SDKError();
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public long getAdLoadType() {
            return this.adLoadType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getAdSource() {
            return this.adSource_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getAdSourceBytes() {
            return ByteString.copyFromUtf8(this.adSource_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getAdState() {
            return this.adState_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getAdStateBytes() {
            return ByteString.copyFromUtf8(this.adState_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getAdapterAdFormat() {
            return this.adapterAdFormat_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getAdapterAdFormatBytes() {
            return ByteString.copyFromUtf8(this.adapterAdFormat_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public long getAppState() {
            return this.appState_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public long getAt() {
            return this.at_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getConnectionType() {
            return this.connectionType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getConnectionTypeBytes() {
            return ByteString.copyFromUtf8(this.connectionType_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getConnectionTypeDetail() {
            return this.connectionTypeDetail_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getConnectionTypeDetailAndroid() {
            return this.connectionTypeDetailAndroid_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getConnectionTypeDetailAndroidBytes() {
            return ByteString.copyFromUtf8(this.connectionTypeDetailAndroid_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getConnectionTypeDetailBytes() {
            return ByteString.copyFromUtf8(this.connectionTypeDetail_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getCreativeId() {
            return this.creativeId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getCreativeIdBytes() {
            return ByteString.copyFromUtf8(this.creativeId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getEventId() {
            return this.eventId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getEventIdBytes() {
            return ByteString.copyFromUtf8(this.eventId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getExperiments() {
            return this.experiments_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getExperimentsBytes() {
            return ByteString.copyFromUtf8(this.experiments_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsAdPodding() {
            return this.isAdPodding_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsAdoEnabled() {
            return this.isAdoEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public long getIsHbPlacement() {
            return this.isHbPlacement_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsLowDataModeEnabled() {
            return this.isLowDataModeEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsPartialDownloadEnabled() {
            return this.isPartialDownloadEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public boolean getIsWebViewPrewarmEnabled() {
            return this.isWebViewPrewarmEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getMake() {
            return this.make_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getMakeBytes() {
            return ByteString.copyFromUtf8(this.make_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getMediationName() {
            return this.mediationName_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getMediationNameBytes() {
            return ByteString.copyFromUtf8(this.mediationName_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getMessage() {
            return this.message_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getMessageBytes() {
            return ByteString.copyFromUtf8(this.message_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getModel() {
            return this.model_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getModelBytes() {
            return ByteString.copyFromUtf8(this.model_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getOs() {
            return this.os_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getOsBytes() {
            return ByteString.copyFromUtf8(this.os_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getOsVersion() {
            return this.osVersion_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getOsVersionBytes() {
            return ByteString.copyFromUtf8(this.osVersion_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getPlacementReferenceId() {
            return this.placementReferenceId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getPlacementReferenceIdBytes() {
            return ByteString.copyFromUtf8(this.placementReferenceId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getPlacementType() {
            return this.placementType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getPlacementTypeBytes() {
            return ByteString.copyFromUtf8(this.placementType_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public Reason getReason() {
            Reason r3 = Reason.forNumber(this.reason_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return Reason.UNRECOGNIZED;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public int getReasonValue() {
            return this.reason_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getSessionId() {
            return this.sessionId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getSessionIdBytes() {
            return ByteString.copyFromUtf8(this.sessionId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public String getVmVersion() {
            return this.vmVersion_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorOrBuilder
        public ByteString getVmVersionBytes() {
            return ByteString.copyFromUtf8(this.vmVersion_);
        }

        public static Builder newBuilder(SDKError r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static SDKError parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (SDKError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKError parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKError parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKError parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKError parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKError parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKError parseFrom(InputStream r3) throws IOException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKError parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKError parseFrom(CodedInputStream r3) throws IOException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKError parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (SDKError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public static final class SDKErrorBatch extends GeneratedMessageLite<SDKErrorBatch, Builder> implements SDKErrorBatchOrBuilder {
        private static final SDKErrorBatch DEFAULT_INSTANCE = null;
        public static final int ERRORS_FIELD_NUMBER = 1;
        private static volatile Parser<SDKErrorBatch> PARSER;
        private Internal.ProtobufList<SDKError> errors_;

        public static final class Builder extends GeneratedMessageLite.Builder<SDKErrorBatch, Builder> implements SDKErrorBatchOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder addAllErrors(Iterable<? extends SDKError> r3) {
                copyOnWrite();
                SDKErrorBatch.access$400((SDKErrorBatch) this.instance, r3);
                return this;
            }

            public Builder addErrors(SDKError r3) {
                copyOnWrite();
                SDKErrorBatch.access$200((SDKErrorBatch) this.instance, r3);
                return this;
            }

            public Builder clearErrors() {
                copyOnWrite();
                SDKErrorBatch.access$500((SDKErrorBatch) this.instance);
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
            public SDKError getErrors(int r3) {
                return ((SDKErrorBatch) this.instance).getErrors(r3);
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
            public int getErrorsCount() {
                return ((SDKErrorBatch) this.instance).getErrorsCount();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
            public List<SDKError> getErrorsList() {
                return Collections.unmodifiableList(((SDKErrorBatch) this.instance).getErrorsList());
            }

            public Builder removeErrors(int r3) {
                copyOnWrite();
                SDKErrorBatch.access$600((SDKErrorBatch) this.instance, r3);
                return this;
            }

            public Builder setErrors(int r3, SDKError r4) {
                copyOnWrite();
                SDKErrorBatch.access$100((SDKErrorBatch) this.instance, r3, r4);
                return this;
            }

            private Builder() {
                super(SDKErrorBatch.access$000());
            }

            public Builder addErrors(int r3, SDKError r4) {
                copyOnWrite();
                SDKErrorBatch.access$300((SDKErrorBatch) this.instance, r3, r4);
                return this;
            }

            public Builder setErrors(int r3, SDKError.Builder r4) {
                copyOnWrite();
                SDKErrorBatch.access$100((SDKErrorBatch) this.instance, r3, r4.build());
                return this;
            }

            public Builder addErrors(SDKError.Builder r3) {
                copyOnWrite();
                SDKErrorBatch.access$200((SDKErrorBatch) this.instance, r3.build());
                return this;
            }

            public Builder addErrors(int r3, SDKError.Builder r4) {
                copyOnWrite();
                SDKErrorBatch.access$300((SDKErrorBatch) this.instance, r3, r4.build());
                return this;
            }
        }

        static {
            SDKErrorBatch r3 = new SDKErrorBatch();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(SDKErrorBatch.class, r3);
        }

        private SDKErrorBatch() {
            this.errors_ = GeneratedMessageLite.emptyProtobufList();
        }

        public static /* synthetic */ SDKErrorBatch access$000() {
            return DEFAULT_INSTANCE;
        }

        public static /* synthetic */ void access$100(SDKErrorBatch r3, int r4, SDKError r5) {
            r3.setErrors(r4, r5);
        }

        public static /* synthetic */ void access$200(SDKErrorBatch r3, SDKError r4) {
            r3.addErrors(r4);
        }

        public static /* synthetic */ void access$300(SDKErrorBatch r3, int r4, SDKError r5) {
            r3.addErrors(r4, r5);
        }

        public static /* synthetic */ void access$400(SDKErrorBatch r3, Iterable r4) {
            r3.addAllErrors(r4);
        }

        public static /* synthetic */ void access$500(SDKErrorBatch r3) {
            r3.clearErrors();
        }

        public static /* synthetic */ void access$600(SDKErrorBatch r3, int r4) {
            r3.removeErrors(r4);
        }

        private void addAllErrors(Iterable<? extends SDKError> r3) {
            ensureErrorsIsMutable();
            AbstractMessageLite.addAll(r3, this.errors_);
        }

        private void addErrors(SDKError r3) {
            r3.getClass();
            ensureErrorsIsMutable();
            this.errors_.add(r3);
        }

        private void clearErrors() {
            this.errors_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureErrorsIsMutable() {
            Internal.ProtobufList<SDKError> r3 = this.errors_;
            if (r3.isModifiable() == true) goto L6;
            this.errors_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        public static SDKErrorBatch getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKErrorBatch parseDelimitedFrom(InputStream r3) throws IOException {
            return (SDKErrorBatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKErrorBatch parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<SDKErrorBatch> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void removeErrors(int r3) {
            ensureErrorsIsMutable();
            this.errors_.remove(r3);
        }

        private void setErrors(int r3, SDKError r4) {
            r4.getClass();
            ensureErrorsIsMutable();
            this.errors_.set(r3, r4);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[r3.ordinal()]) {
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
            Parser<SDKErrorBatch> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(SDKErrorBatch.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(SDKErrorBatch.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            SDKErrorBatch r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"errors_", SDKError.class});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new SDKErrorBatch();
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
        public SDKError getErrors(int r3) {
            return this.errors_.get(r3);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
        public int getErrorsCount() {
            return this.errors_.size();
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKErrorBatchOrBuilder
        public List<SDKError> getErrorsList() {
            return this.errors_;
        }

        public SDKErrorOrBuilder getErrorsOrBuilder(int r3) {
            return this.errors_.get(r3);
        }

        public List<? extends SDKErrorOrBuilder> getErrorsOrBuilderList() {
            return this.errors_;
        }

        public static Builder newBuilder(SDKErrorBatch r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static SDKErrorBatch parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (SDKErrorBatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKErrorBatch parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKErrorBatch parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        private void addErrors(int r3, SDKError r4) {
            r4.getClass();
            ensureErrorsIsMutable();
            this.errors_.add(r3, r4);
        }

        public static SDKErrorBatch parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKErrorBatch parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKErrorBatch parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKErrorBatch parseFrom(InputStream r3) throws IOException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKErrorBatch parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKErrorBatch parseFrom(CodedInputStream r3) throws IOException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKErrorBatch parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface SDKErrorBatchOrBuilder extends MessageLiteOrBuilder {
        SDKError getErrors(int r3);

        int getErrorsCount();

        List<SDKError> getErrorsList();
    }

    public interface SDKErrorOrBuilder extends MessageLiteOrBuilder {
        long getAdLoadType();

        String getAdSource();

        ByteString getAdSourceBytes();

        String getAdState();

        ByteString getAdStateBytes();

        String getAdapterAdFormat();

        ByteString getAdapterAdFormatBytes();

        long getAppState();

        long getAt();

        String getConnectionType();

        ByteString getConnectionTypeBytes();

        String getConnectionTypeDetail();

        String getConnectionTypeDetailAndroid();

        ByteString getConnectionTypeDetailAndroidBytes();

        ByteString getConnectionTypeDetailBytes();

        String getCreativeId();

        ByteString getCreativeIdBytes();

        String getEventId();

        ByteString getEventIdBytes();

        String getExperiments();

        ByteString getExperimentsBytes();

        boolean getIsAdPodding();

        boolean getIsAdoEnabled();

        long getIsHbPlacement();

        boolean getIsLowDataModeEnabled();

        boolean getIsPartialDownloadEnabled();

        boolean getIsWebViewPrewarmEnabled();

        String getMake();

        ByteString getMakeBytes();

        String getMediationName();

        ByteString getMediationNameBytes();

        String getMessage();

        ByteString getMessageBytes();

        String getModel();

        ByteString getModelBytes();

        String getOs();

        ByteString getOsBytes();

        String getOsVersion();

        ByteString getOsVersionBytes();

        String getPlacementReferenceId();

        ByteString getPlacementReferenceIdBytes();

        String getPlacementType();

        ByteString getPlacementTypeBytes();

        SDKError.Reason getReason();

        int getReasonValue();

        String getSessionId();

        ByteString getSessionIdBytes();

        String getVmVersion();

        ByteString getVmVersionBytes();
    }

    public static final class SDKMetric extends GeneratedMessageLite<SDKMetric, Builder> implements SDKMetricOrBuilder {
        public static final int ADAPTERADFORMAT_FIELD_NUMBER = 26;
        public static final int ADLOADTYPE_FIELD_NUMBER = 25;
        public static final int ADSOURCE_FIELD_NUMBER = 16;
        public static final int ADSTATE_FIELD_NUMBER = 23;
        public static final int APPSTATE_FIELD_NUMBER = 18;
        public static final int CONNECTIONTYPEDETAIL_FIELD_NUMBER = 9;
        public static final int CONNECTIONTYPE_FIELD_NUMBER = 8;
        public static final int CREATIVEID_FIELD_NUMBER = 11;
        private static final SDKMetric DEFAULT_INSTANCE = null;
        public static final int EVENTID_FIELD_NUMBER = 12;
        public static final int EXPERIMENTS_FIELD_NUMBER = 24;
        public static final int ISADOENABLED_FIELD_NUMBER = 20;
        public static final int ISADPODDING_FIELD_NUMBER = 22;
        public static final int ISHBPLACEMENT_FIELD_NUMBER = 14;
        public static final int ISLOWDATAMODEENABLED_FIELD_NUMBER = 201;
        public static final int ISPARTIALDOWNLOADENABLED_FIELD_NUMBER = 21;
        public static final int ISWEBVIEWPREWARMENABLED_FIELD_NUMBER = 27;
        public static final int MAKE_FIELD_NUMBER = 4;
        public static final int MEDIATIONNAME_FIELD_NUMBER = 17;
        public static final int META_FIELD_NUMBER = 3;
        public static final int MODEL_FIELD_NUMBER = 5;
        public static final int OSVERSION_FIELD_NUMBER = 7;
        public static final int OS_FIELD_NUMBER = 6;
        private static volatile Parser<SDKMetric> PARSER = null;
        public static final int PLACEMENTREFERENCEID_FIELD_NUMBER = 10;
        public static final int PLACEMENTTYPE_FIELD_NUMBER = 15;
        public static final int SESSIONID_FIELD_NUMBER = 13;
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int VALUE_FIELD_NUMBER = 2;
        public static final int VMVERSION_FIELD_NUMBER = 19;
        private long adLoadType_;
        private String adSource_;
        private String adState_;
        private String adapterAdFormat_;
        private long appState_;
        private String connectionTypeDetail_;
        private String connectionType_;
        private String creativeId_;
        private String eventId_;
        private String experiments_;
        private boolean isAdPodding_;
        private boolean isAdoEnabled_;
        private long isHbPlacement_;
        private boolean isLowDataModeEnabled_;
        private boolean isPartialDownloadEnabled_;
        private boolean isWebViewPrewarmEnabled_;
        private String make_;
        private String mediationName_;
        private String meta_;
        private String model_;
        private String osVersion_;
        private String os_;
        private String placementReferenceId_;
        private String placementType_;
        private String sessionId_;
        private int type_;
        private long value_;
        private String vmVersion_;

        public static final class Builder extends GeneratedMessageLite.Builder<SDKMetric, Builder> implements SDKMetricOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearAdLoadType() {
                copyOnWrite();
                SDKMetric.access$16400((SDKMetric) this.instance);
                return this;
            }

            public Builder clearAdSource() {
                copyOnWrite();
                SDKMetric.access$14100((SDKMetric) this.instance);
                return this;
            }

            public Builder clearAdState() {
                copyOnWrite();
                SDKMetric.access$15800((SDKMetric) this.instance);
                return this;
            }

            public Builder clearAdapterAdFormat() {
                copyOnWrite();
                SDKMetric.access$16600((SDKMetric) this.instance);
                return this;
            }

            public Builder clearAppState() {
                copyOnWrite();
                SDKMetric.access$14700((SDKMetric) this.instance);
                return this;
            }

            public Builder clearConnectionType() {
                copyOnWrite();
                SDKMetric.access$11800((SDKMetric) this.instance);
                return this;
            }

            public Builder clearConnectionTypeDetail() {
                copyOnWrite();
                SDKMetric.access$12100((SDKMetric) this.instance);
                return this;
            }

            public Builder clearCreativeId() {
                copyOnWrite();
                SDKMetric.access$12700((SDKMetric) this.instance);
                return this;
            }

            public Builder clearEventId() {
                copyOnWrite();
                SDKMetric.access$13000((SDKMetric) this.instance);
                return this;
            }

            public Builder clearExperiments() {
                copyOnWrite();
                SDKMetric.access$16100((SDKMetric) this.instance);
                return this;
            }

            public Builder clearIsAdPodding() {
                copyOnWrite();
                SDKMetric.access$15600((SDKMetric) this.instance);
                return this;
            }

            public Builder clearIsAdoEnabled() {
                copyOnWrite();
                SDKMetric.access$15200((SDKMetric) this.instance);
                return this;
            }

            public Builder clearIsHbPlacement() {
                copyOnWrite();
                SDKMetric.access$13600((SDKMetric) this.instance);
                return this;
            }

            public Builder clearIsLowDataModeEnabled() {
                copyOnWrite();
                SDKMetric.access$17100((SDKMetric) this.instance);
                return this;
            }

            public Builder clearIsPartialDownloadEnabled() {
                copyOnWrite();
                SDKMetric.access$15400((SDKMetric) this.instance);
                return this;
            }

            public Builder clearIsWebViewPrewarmEnabled() {
                copyOnWrite();
                SDKMetric.access$16900((SDKMetric) this.instance);
                return this;
            }

            public Builder clearMake() {
                copyOnWrite();
                SDKMetric.access$10600((SDKMetric) this.instance);
                return this;
            }

            public Builder clearMediationName() {
                copyOnWrite();
                SDKMetric.access$14400((SDKMetric) this.instance);
                return this;
            }

            public Builder clearMeta() {
                copyOnWrite();
                SDKMetric.access$10300((SDKMetric) this.instance);
                return this;
            }

            public Builder clearModel() {
                copyOnWrite();
                SDKMetric.access$10900((SDKMetric) this.instance);
                return this;
            }

            public Builder clearOs() {
                copyOnWrite();
                SDKMetric.access$11200((SDKMetric) this.instance);
                return this;
            }

            public Builder clearOsVersion() {
                copyOnWrite();
                SDKMetric.access$11500((SDKMetric) this.instance);
                return this;
            }

            public Builder clearPlacementReferenceId() {
                copyOnWrite();
                SDKMetric.access$12400((SDKMetric) this.instance);
                return this;
            }

            public Builder clearPlacementType() {
                copyOnWrite();
                SDKMetric.access$13800((SDKMetric) this.instance);
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                SDKMetric.access$13300((SDKMetric) this.instance);
                return this;
            }

            public Builder clearType() {
                copyOnWrite();
                SDKMetric.access$9900((SDKMetric) this.instance);
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                SDKMetric.access$10100((SDKMetric) this.instance);
                return this;
            }

            public Builder clearVmVersion() {
                copyOnWrite();
                SDKMetric.access$14900((SDKMetric) this.instance);
                return this;
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public long getAdLoadType() {
                return ((SDKMetric) this.instance).getAdLoadType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getAdSource() {
                return ((SDKMetric) this.instance).getAdSource();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getAdSourceBytes() {
                return ((SDKMetric) this.instance).getAdSourceBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getAdState() {
                return ((SDKMetric) this.instance).getAdState();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getAdStateBytes() {
                return ((SDKMetric) this.instance).getAdStateBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getAdapterAdFormat() {
                return ((SDKMetric) this.instance).getAdapterAdFormat();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getAdapterAdFormatBytes() {
                return ((SDKMetric) this.instance).getAdapterAdFormatBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public long getAppState() {
                return ((SDKMetric) this.instance).getAppState();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getConnectionType() {
                return ((SDKMetric) this.instance).getConnectionType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getConnectionTypeBytes() {
                return ((SDKMetric) this.instance).getConnectionTypeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getConnectionTypeDetail() {
                return ((SDKMetric) this.instance).getConnectionTypeDetail();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getConnectionTypeDetailBytes() {
                return ((SDKMetric) this.instance).getConnectionTypeDetailBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getCreativeId() {
                return ((SDKMetric) this.instance).getCreativeId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getCreativeIdBytes() {
                return ((SDKMetric) this.instance).getCreativeIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getEventId() {
                return ((SDKMetric) this.instance).getEventId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getEventIdBytes() {
                return ((SDKMetric) this.instance).getEventIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getExperiments() {
                return ((SDKMetric) this.instance).getExperiments();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getExperimentsBytes() {
                return ((SDKMetric) this.instance).getExperimentsBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsAdPodding() {
                return ((SDKMetric) this.instance).getIsAdPodding();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsAdoEnabled() {
                return ((SDKMetric) this.instance).getIsAdoEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public long getIsHbPlacement() {
                return ((SDKMetric) this.instance).getIsHbPlacement();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsLowDataModeEnabled() {
                return ((SDKMetric) this.instance).getIsLowDataModeEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsPartialDownloadEnabled() {
                return ((SDKMetric) this.instance).getIsPartialDownloadEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public boolean getIsWebViewPrewarmEnabled() {
                return ((SDKMetric) this.instance).getIsWebViewPrewarmEnabled();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getMake() {
                return ((SDKMetric) this.instance).getMake();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getMakeBytes() {
                return ((SDKMetric) this.instance).getMakeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getMediationName() {
                return ((SDKMetric) this.instance).getMediationName();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getMediationNameBytes() {
                return ((SDKMetric) this.instance).getMediationNameBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getMeta() {
                return ((SDKMetric) this.instance).getMeta();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getMetaBytes() {
                return ((SDKMetric) this.instance).getMetaBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getModel() {
                return ((SDKMetric) this.instance).getModel();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getModelBytes() {
                return ((SDKMetric) this.instance).getModelBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getOs() {
                return ((SDKMetric) this.instance).getOs();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getOsBytes() {
                return ((SDKMetric) this.instance).getOsBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getOsVersion() {
                return ((SDKMetric) this.instance).getOsVersion();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getOsVersionBytes() {
                return ((SDKMetric) this.instance).getOsVersionBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getPlacementReferenceId() {
                return ((SDKMetric) this.instance).getPlacementReferenceId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getPlacementReferenceIdBytes() {
                return ((SDKMetric) this.instance).getPlacementReferenceIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getPlacementType() {
                return ((SDKMetric) this.instance).getPlacementType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getPlacementTypeBytes() {
                return ((SDKMetric) this.instance).getPlacementTypeBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getSessionId() {
                return ((SDKMetric) this.instance).getSessionId();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getSessionIdBytes() {
                return ((SDKMetric) this.instance).getSessionIdBytes();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public SDKMetricType getType() {
                return ((SDKMetric) this.instance).getType();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public int getTypeValue() {
                return ((SDKMetric) this.instance).getTypeValue();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public long getValue() {
                return ((SDKMetric) this.instance).getValue();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public String getVmVersion() {
                return ((SDKMetric) this.instance).getVmVersion();
            }

            @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
            public ByteString getVmVersionBytes() {
                return ((SDKMetric) this.instance).getVmVersionBytes();
            }

            public Builder setAdLoadType(long r3) {
                copyOnWrite();
                SDKMetric.access$16300((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setAdSource(String r3) {
                copyOnWrite();
                SDKMetric.access$14000((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setAdSourceBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$14200((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setAdState(String r3) {
                copyOnWrite();
                SDKMetric.access$15700((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setAdStateBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$15900((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setAdapterAdFormat(String r3) {
                copyOnWrite();
                SDKMetric.access$16500((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setAdapterAdFormatBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$16700((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setAppState(long r3) {
                copyOnWrite();
                SDKMetric.access$14600((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setConnectionType(String r3) {
                copyOnWrite();
                SDKMetric.access$11700((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setConnectionTypeBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$11900((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setConnectionTypeDetail(String r3) {
                copyOnWrite();
                SDKMetric.access$12000((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setConnectionTypeDetailBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$12200((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setCreativeId(String r3) {
                copyOnWrite();
                SDKMetric.access$12600((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setCreativeIdBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$12800((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setEventId(String r3) {
                copyOnWrite();
                SDKMetric.access$12900((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setEventIdBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$13100((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setExperiments(String r3) {
                copyOnWrite();
                SDKMetric.access$16000((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setExperimentsBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$16200((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setIsAdPodding(boolean r3) {
                copyOnWrite();
                SDKMetric.access$15500((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setIsAdoEnabled(boolean r3) {
                copyOnWrite();
                SDKMetric.access$15100((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setIsHbPlacement(long r3) {
                copyOnWrite();
                SDKMetric.access$13500((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setIsLowDataModeEnabled(boolean r3) {
                copyOnWrite();
                SDKMetric.access$17000((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setIsPartialDownloadEnabled(boolean r3) {
                copyOnWrite();
                SDKMetric.access$15300((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setIsWebViewPrewarmEnabled(boolean r3) {
                copyOnWrite();
                SDKMetric.access$16800((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setMake(String r3) {
                copyOnWrite();
                SDKMetric.access$10500((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setMakeBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$10700((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setMediationName(String r3) {
                copyOnWrite();
                SDKMetric.access$14300((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setMediationNameBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$14500((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setMeta(String r3) {
                copyOnWrite();
                SDKMetric.access$10200((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setMetaBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$10400((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setModel(String r3) {
                copyOnWrite();
                SDKMetric.access$10800((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setModelBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$11000((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setOs(String r3) {
                copyOnWrite();
                SDKMetric.access$11100((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setOsBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$11300((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setOsVersion(String r3) {
                copyOnWrite();
                SDKMetric.access$11400((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setOsVersionBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$11600((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setPlacementReferenceId(String r3) {
                copyOnWrite();
                SDKMetric.access$12300((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setPlacementReferenceIdBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$12500((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setPlacementType(String r3) {
                copyOnWrite();
                SDKMetric.access$13700((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setPlacementTypeBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$13900((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setSessionId(String r3) {
                copyOnWrite();
                SDKMetric.access$13200((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setSessionIdBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$13400((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setType(SDKMetricType r3) {
                copyOnWrite();
                SDKMetric.access$9800((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setTypeValue(int r3) {
                copyOnWrite();
                SDKMetric.access$9700((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setValue(long r3) {
                copyOnWrite();
                SDKMetric.access$10000((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setVmVersion(String r3) {
                copyOnWrite();
                SDKMetric.access$14800((SDKMetric) this.instance, r3);
                return this;
            }

            public Builder setVmVersionBytes(ByteString r3) {
                copyOnWrite();
                SDKMetric.access$15000((SDKMetric) this.instance, r3);
                return this;
            }

            private Builder() {
                super(SDKMetric.access$9600());
            }
        }

        public static final enum SDKMetricType extends Enum<SDKMetricType> implements Internal.EnumLite {
            private static final /* synthetic */ SDKMetricType[] $VALUES = null;
            public static final SDKMetricType AD_BACKGROUND_BEFORE_IMPRESSION = null;
            public static final int AD_BACKGROUND_BEFORE_IMPRESSION_VALUE = 54;
            public static final SDKMetricType AD_CLICK_EVENT = null;
            public static final int AD_CLICK_EVENT_VALUE = 47;
            public static final SDKMetricType AD_CLOSED_BEFORE_IMPRESSION = null;
            public static final int AD_CLOSED_BEFORE_IMPRESSION_VALUE = 55;
            public static final SDKMetricType AD_DISPLAY_TO_CLICK_DURATION_MS = null;
            public static final int AD_DISPLAY_TO_CLICK_DURATION_MS_VALUE = 4;

            @Deprecated
            public static final SDKMetricType AD_EXPIRED_BEFORE_PLAY = null;

            @Deprecated
            public static final int AD_EXPIRED_BEFORE_PLAY_VALUE = 22;
            public static final SDKMetricType AD_LEAVE_APPLICATION = null;
            public static final int AD_LEAVE_APPLICATION_VALUE = 50;
            public static final SDKMetricType AD_LOAD_FAIL = null;
            public static final int AD_LOAD_FAIL_VALUE = 24;
            public static final SDKMetricType AD_LOAD_TO_CALLBACK_ADO_DURATION_MS = null;
            public static final int AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE = 44;
            public static final SDKMetricType AD_LOAD_TO_CALLBACK_DURATION_MS = null;
            public static final int AD_LOAD_TO_CALLBACK_DURATION_MS_VALUE = 43;
            public static final SDKMetricType AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS = null;
            public static final int AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE = 41;
            public static final SDKMetricType AD_OPTIONAL_DOWNLOAD_DURATION_MS = null;
            public static final int AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE = 53;
            public static final SDKMetricType AD_PLAY_RESET_ON_DEINIT = null;
            public static final int AD_PLAY_RESET_ON_DEINIT_VALUE = 30;
            public static final SDKMetricType AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET = null;
            public static final int AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE = 63;
            public static final SDKMetricType AD_PRELOAD_TO_READY_DURATION_MS = null;
            public static final int AD_PRELOAD_TO_READY_DURATION_MS_VALUE = 64;
            public static final SDKMetricType AD_PRESENT_TO_DISPLAY_DURATION_MS = null;
            public static final int AD_PRESENT_TO_DISPLAY_DURATION_MS_VALUE = 37;
            public static final SDKMetricType AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS = null;
            public static final int AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS_VALUE = 12;
            public static final SDKMetricType AD_REQUEST_TO_CALLBACK_DURATION_MS = null;
            public static final int AD_REQUEST_TO_CALLBACK_DURATION_MS_VALUE = 11;
            public static final SDKMetricType AD_REQUEST_TO_RESPONSE_DURATION_MS = null;
            public static final int AD_REQUEST_TO_RESPONSE_DURATION_MS_VALUE = 1;
            public static final SDKMetricType AD_REQUIRED_DOWNLOAD_DURATION_MS = null;
            public static final int AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE = 52;
            public static final SDKMetricType AD_RESPONSE_TO_SHOW_DURATION_MS = null;
            public static final int AD_RESPONSE_TO_SHOW_DURATION_MS_VALUE = 2;
            public static final SDKMetricType AD_REWARD_USER = null;
            public static final int AD_REWARD_USER_VALUE = 51;
            public static final SDKMetricType AD_SHOW_TO_CLOSE_DURATION_MS = null;
            public static final int AD_SHOW_TO_CLOSE_DURATION_MS_VALUE = 42;
            public static final SDKMetricType AD_SHOW_TO_DISPLAY_DURATION_MS = null;
            public static final int AD_SHOW_TO_DISPLAY_DURATION_MS_VALUE = 3;
            public static final SDKMetricType AD_SHOW_TO_FAIL_DURATION_MS = null;
            public static final int AD_SHOW_TO_FAIL_DURATION_MS_VALUE = 36;

            @Deprecated
            public static final SDKMetricType AD_SHOW_TO_PRESENT_DURATION_MS = null;

            @Deprecated
            public static final int AD_SHOW_TO_PRESENT_DURATION_MS_VALUE = 35;
            public static final SDKMetricType AD_SHOW_TO_VALIDATION_DURATION_MS = null;
            public static final int AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE = 48;
            public static final SDKMetricType AD_START_EVENT = null;
            public static final int AD_START_EVENT_VALUE = 46;
            public static final SDKMetricType AD_START_TO_BACKGROUND_DURATION_MS = null;
            public static final int AD_START_TO_BACKGROUND_DURATION_MS_VALUE = 59;
            public static final SDKMetricType AD_VALIDATION_TO_PRESENT_DURATION_MS = null;
            public static final int AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE = 49;
            public static final SDKMetricType AD_VISIBILITY = null;
            public static final int AD_VISIBILITY_VALUE = 56;
            public static final SDKMetricType AD_VISIBLE_DURATION_MS = null;
            public static final int AD_VISIBLE_DURATION_MS_VALUE = 71;
            public static final SDKMetricType AD_WILL_CLOSE = null;
            public static final int AD_WILL_CLOSE_VALUE = 2010;
            public static final SDKMetricType APP_BACKGROUND_DURING_AD_LOAD = null;
            public static final int APP_BACKGROUND_DURING_AD_LOAD_VALUE = 61;
            public static final SDKMetricType APP_TERM_DURING_AD_BEFORE_IMPRESSION = null;
            public static final int APP_TERM_DURING_AD_BEFORE_IMPRESSION_VALUE = 2011;
            public static final SDKMetricType ASSET_DOWNLOAD_DURATION_MS = null;
            public static final int ASSET_DOWNLOAD_DURATION_MS_VALUE = 7;
            public static final SDKMetricType ASSET_DOWNLOAD_RETRY_STATUS = null;
            public static final int ASSET_DOWNLOAD_RETRY_STATUS_VALUE = 70;
            public static final SDKMetricType ASSET_FILE_SIZE = null;
            public static final int ASSET_FILE_SIZE_VALUE = 13;
            public static final SDKMetricType ASSET_PARTIAL_DOWNLOAD_DURATION_MS = null;
            public static final int ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE = 60;
            public static final SDKMetricType BANNER_AUTO_REDIRECT = null;
            public static final SDKMetricType BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL = null;
            public static final int BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL_VALUE = 3003;
            public static final int BANNER_AUTO_REDIRECT_VALUE = 3002;
            public static final SDKMetricType BANNER_SIZE_NEGOTIATED = null;
            public static final int BANNER_SIZE_NEGOTIATED_VALUE = 75;
            public static final SDKMetricType BID_TOKEN_REQUESTED = null;
            public static final int BID_TOKEN_REQUESTED_VALUE = 38;
            public static final SDKMetricType BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS = null;
            public static final int BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE = 40;
            public static final SDKMetricType BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS = null;
            public static final int BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS_VALUE = 39;
            public static final SDKMetricType BLACK_SCREEN_IS_DETECTED = null;
            public static final int BLACK_SCREEN_IS_DETECTED_VALUE = 66;
            public static final SDKMetricType CACHED_ASSETS_USED = null;
            public static final int CACHED_ASSETS_USED_VALUE = 16;
            public static final SDKMetricType CONCURRENT_CACHED_WEBVIEW_COUNT = null;
            public static final int CONCURRENT_CACHED_WEBVIEW_COUNT_VALUE = 65;
            public static final SDKMetricType CONFIG_LOADED_FROM_ADM_LOAD = null;
            public static final int CONFIG_LOADED_FROM_ADM_LOAD_VALUE = 34;
            public static final SDKMetricType CONFIG_LOADED_FROM_AD_LOAD = null;
            public static final int CONFIG_LOADED_FROM_AD_LOAD_VALUE = 33;
            public static final SDKMetricType CONFIG_LOADED_FROM_INIT = null;
            public static final int CONFIG_LOADED_FROM_INIT_VALUE = 32;
            public static final SDKMetricType CREATIVE_TRIGGERED_REDIRECT = null;
            public static final int CREATIVE_TRIGGERED_REDIRECT_VALUE = 74;
            public static final SDKMetricType DEPRECATED_API_USED = null;
            public static final int DEPRECATED_API_USED_VALUE = 62;
            public static final SDKMetricType DNS_OVER_HTTP_FLOW = null;
            public static final int DNS_OVER_HTTP_FLOW_VALUE = 76;
            public static final SDKMetricType EMBEDDED_BROWSER_APP_OPENED = null;
            public static final int EMBEDDED_BROWSER_APP_OPENED_VALUE = 85;
            public static final SDKMetricType EMBEDDED_BROWSER_DOWNLOAD_BLOCKED = null;
            public static final int EMBEDDED_BROWSER_DOWNLOAD_BLOCKED_VALUE = 3005;
            public static final SDKMetricType EMBEDDED_BROWSER_FALLBACK = null;
            public static final int EMBEDDED_BROWSER_FALLBACK_VALUE = 83;
            public static final SDKMetricType EMBEDDED_BROWSER_FIRST_PAGE = null;
            public static final int EMBEDDED_BROWSER_FIRST_PAGE_VALUE = 81;
            public static final SDKMetricType EMBEDDED_BROWSER_PRESENTED = null;
            public static final int EMBEDDED_BROWSER_PRESENTED_VALUE = 80;
            public static final SDKMetricType EMBEDDED_BROWSER_REQUEST = null;
            public static final int EMBEDDED_BROWSER_REQUEST_VALUE = 79;
            public static final SDKMetricType EMBEDDED_BROWSER_SESSION_DURATION_MS = null;
            public static final int EMBEDDED_BROWSER_SESSION_DURATION_MS_VALUE = 84;
            public static final SDKMetricType EMBEDDED_BROWSER_STORE_PRESENTED = null;
            public static final int EMBEDDED_BROWSER_STORE_PRESENTED_VALUE = 82;
            public static final SDKMetricType HANDLE_TAP_REQUEST = null;
            public static final int HANDLE_TAP_REQUEST_VALUE = 2012;
            public static final SDKMetricType HANDLE_TAP_SUCCESS = null;
            public static final int HANDLE_TAP_SUCCESS_VALUE = 2013;
            public static final SDKMetricType HARDWARE_ACCELERATE_DISABLED = null;
            public static final int HARDWARE_ACCELERATE_DISABLED_VALUE = 3001;
            public static final SDKMetricType IDFV_RESTRICTED = null;
            public static final int IDFV_RESTRICTED_VALUE = 2007;
            public static final SDKMetricType IDFV_VALUE_CHANGED = null;
            public static final int IDFV_VALUE_CHANGED_VALUE = 2009;
            public static final SDKMetricType INIT_REQUEST_TO_RESPONSE_DURATION_MS = null;
            public static final int INIT_REQUEST_TO_RESPONSE_DURATION_MS_VALUE = 6;
            public static final SDKMetricType INIT_TO_FAIL_CALLBACK_DURATION_MS = null;
            public static final int INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE = 58;
            public static final SDKMetricType INIT_TO_SUCCESS_CALLBACK_DURATION_MS = null;
            public static final int INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE = 57;
            public static final SDKMetricType INLINE_INSTALL_STATUS = null;
            public static final int INLINE_INSTALL_STATUS_VALUE = 3004;
            public static final SDKMetricType IOS_STORE_KIT_LOAD_TIME_MS = null;
            public static final int IOS_STORE_KIT_LOAD_TIME_MS_VALUE = 5;
            public static final SDKMetricType LAUNCH_SAFARI_REQUEST = null;
            public static final int LAUNCH_SAFARI_REQUEST_VALUE = 2006;
            public static final SDKMetricType LAUNCH_SKOVERLAY_REQUEST = null;
            public static final int LAUNCH_SKOVERLAY_REQUEST_VALUE = 2005;
            public static final SDKMetricType LAUNCH_STORE_KIT_REQUEST = null;
            public static final int LAUNCH_STORE_KIT_REQUEST_VALUE = 2004;
            public static final SDKMetricType LOAD_AD_API = null;
            public static final int LOAD_AD_API_VALUE = 17;

            @Deprecated
            public static final SDKMetricType LOCAL_ASSETS_USED = null;

            @Deprecated
            public static final int LOCAL_ASSETS_USED_VALUE = 8;
            public static final SDKMetricType MRAID_DOWNLOAD_JS_RETRY_SUCCESS = null;
            public static final int MRAID_DOWNLOAD_JS_RETRY_SUCCESS_VALUE = 26;
            public static final SDKMetricType MRAID_REDIRECT_USED = null;
            public static final int MRAID_REDIRECT_USED_VALUE = 2014;
            public static final SDKMetricType NATIVE_AD_DISPLAY_DURATION = null;
            public static final int NATIVE_AD_DISPLAY_DURATION_VALUE = 69;
            public static final SDKMetricType NATIVE_IMAGE_DOWNSAMPLED = null;
            public static final int NATIVE_IMAGE_DOWNSAMPLED_VALUE = 78;
            public static final SDKMetricType NATIVE_PLAY_ASSET_TYPE = null;
            public static final int NATIVE_PLAY_ASSET_TYPE_VALUE = 67;
            public static final SDKMetricType NATIVE_VIDEO_PREPARE_DURATION_MS = null;
            public static final int NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE = 68;
            public static final SDKMetricType NOTIFICATION_REDIRECT = null;
            public static final int NOTIFICATION_REDIRECT_VALUE = 29;
            public static final SDKMetricType NOTIFICATION_WAIT_FOR_CONNECTIVITY = null;
            public static final int NOTIFICATION_WAIT_FOR_CONNECTIVITY_VALUE = 2008;
            public static final SDKMetricType OMSDK_DOWNLOAD_JS_RETRY_SUCCESS = null;
            public static final int OMSDK_DOWNLOAD_JS_RETRY_SUCCESS_VALUE = 27;
            public static final SDKMetricType PLAY_AD_API = null;
            public static final int PLAY_AD_API_VALUE = 23;
            public static final SDKMetricType PRIVACY_URL_OPENED = null;
            public static final int PRIVACY_URL_OPENED_VALUE = 28;

            @Deprecated
            public static final SDKMetricType REMOTE_ASSETS_USED = null;

            @Deprecated
            public static final int REMOTE_ASSETS_USED_VALUE = 9;
            public static final SDKMetricType SAFARI_PRESENTED_FOR_AD = null;
            public static final int SAFARI_PRESENTED_FOR_AD_VALUE = 2001;
            public static final SDKMetricType SDK_INIT_API = null;
            public static final int SDK_INIT_API_VALUE = 45;
            public static final SDKMetricType SKOVERLAY_PRESENTED_FOR_AD = null;
            public static final int SKOVERLAY_PRESENTED_FOR_AD_VALUE = 2000;
            public static final SDKMetricType STORE_KIT_NOT_READY = null;
            public static final int STORE_KIT_NOT_READY_VALUE = 2003;
            public static final SDKMetricType STORE_KIT_PRESENTED_FOR_AD = null;
            public static final int STORE_KIT_PRESENTED_FOR_AD_VALUE = 2002;
            public static final SDKMetricType TEMPLATE_DOWNLOAD_DURATION_MS = null;
            public static final int TEMPLATE_DOWNLOAD_DURATION_MS_VALUE = 10;
            public static final SDKMetricType TEMPLATE_HTML_SIZE = null;
            public static final int TEMPLATE_HTML_SIZE_VALUE = 31;
            public static final SDKMetricType TEMPLATE_ZIP_SIZE = null;
            public static final int TEMPLATE_ZIP_SIZE_VALUE = 15;
            public static final SDKMetricType TEMP_PLACEMENT_BID_LOAD = null;
            public static final int TEMP_PLACEMENT_BID_LOAD_VALUE = 77;
            public static final SDKMetricType TPAT_FIRED = null;
            public static final int TPAT_FIRED_VALUE = 18;
            public static final SDKMetricType TPAT_SUCCESS = null;
            public static final int TPAT_SUCCESS_VALUE = 19;
            public static final SDKMetricType UNKNOWN_METRIC_TYPE = null;
            public static final int UNKNOWN_METRIC_TYPE_VALUE = 0;
            public static final SDKMetricType UNRECOGNIZED = null;
            public static final SDKMetricType USER_AGENT_LOAD_DURATION_MS = null;
            public static final int USER_AGENT_LOAD_DURATION_MS_VALUE = 14;

            @Deprecated
            public static final SDKMetricType VIEW_NOT_VISIBLE_ON_PLAY = null;

            @Deprecated
            public static final int VIEW_NOT_VISIBLE_ON_PLAY_VALUE = 25;
            public static final SDKMetricType VM_TEMPLATE_CACHE_HIT = null;
            public static final int VM_TEMPLATE_CACHE_HIT_VALUE = 72;
            public static final SDKMetricType VM_TEMPLATE_PRE_DOWNLOAD_STATUS = null;
            public static final int VM_TEMPLATE_PRE_DOWNLOAD_STATUS_VALUE = 73;
            public static final SDKMetricType WIN_NOTIF_FIRED = null;
            public static final int WIN_NOTIF_FIRED_VALUE = 20;
            public static final SDKMetricType WIN_NOTIF_SUCCESS = null;
            public static final int WIN_NOTIF_SUCCESS_VALUE = 21;
            private static final Internal.EnumLiteMap<SDKMetricType> internalValueMap = null;
            private final int value;

            public static final class SDKMetricTypeVerifier implements Internal.EnumVerifier {
                public static final Internal.EnumVerifier INSTANCE = null;

                static {
                    INSTANCE = new SDKMetricTypeVerifier();
                }

                private SDKMetricTypeVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int r3) {
                    if (SDKMetricType.forNumber(r3) == null) goto L6;
                    return true;
                L6:
                    return false;
                }
            }

            static {
                SDKMetricType r3 = new SDKMetricType("UNKNOWN_METRIC_TYPE", 0, 0);
                UNKNOWN_METRIC_TYPE = r3;
                SDKMetricType r4 = new SDKMetricType("AD_REQUEST_TO_RESPONSE_DURATION_MS", 1, 1);
                AD_REQUEST_TO_RESPONSE_DURATION_MS = r4;
                SDKMetricType r5 = new SDKMetricType("AD_RESPONSE_TO_SHOW_DURATION_MS", 2, 2);
                AD_RESPONSE_TO_SHOW_DURATION_MS = r5;
                SDKMetricType r6 = new SDKMetricType("AD_SHOW_TO_DISPLAY_DURATION_MS", 3, 3);
                AD_SHOW_TO_DISPLAY_DURATION_MS = r6;
                SDKMetricType r7 = new SDKMetricType("AD_DISPLAY_TO_CLICK_DURATION_MS", 4, 4);
                AD_DISPLAY_TO_CLICK_DURATION_MS = r7;
                SDKMetricType r8 = new SDKMetricType("IOS_STORE_KIT_LOAD_TIME_MS", 5, 5);
                IOS_STORE_KIT_LOAD_TIME_MS = r8;
                SDKMetricType r9 = new SDKMetricType("INIT_REQUEST_TO_RESPONSE_DURATION_MS", 6, 6);
                INIT_REQUEST_TO_RESPONSE_DURATION_MS = r9;
                SDKMetricType r10 = new SDKMetricType("ASSET_DOWNLOAD_DURATION_MS", 7, 7);
                ASSET_DOWNLOAD_DURATION_MS = r10;
                SDKMetricType r11 = new SDKMetricType("LOCAL_ASSETS_USED", 8, 8);
                LOCAL_ASSETS_USED = r11;
                SDKMetricType r12 = new SDKMetricType("REMOTE_ASSETS_USED", 9, 9);
                REMOTE_ASSETS_USED = r12;
                SDKMetricType r13 = new SDKMetricType("TEMPLATE_DOWNLOAD_DURATION_MS", 10, 10);
                TEMPLATE_DOWNLOAD_DURATION_MS = r13;
                SDKMetricType r14 = new SDKMetricType("AD_REQUEST_TO_CALLBACK_DURATION_MS", 11, 11);
                AD_REQUEST_TO_CALLBACK_DURATION_MS = r14;
                SDKMetricType r15 = new SDKMetricType("AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS", 12, 12);
                AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS = r15;
                SDKMetricType r16 = new SDKMetricType("ASSET_FILE_SIZE", 13, 13);
                ASSET_FILE_SIZE = r16;
                SDKMetricType r17 = new SDKMetricType("USER_AGENT_LOAD_DURATION_MS", 14, 14);
                USER_AGENT_LOAD_DURATION_MS = r17;
                SDKMetricType r18 = new SDKMetricType("TEMPLATE_ZIP_SIZE", 15, 15);
                TEMPLATE_ZIP_SIZE = r18;
                SDKMetricType r19 = new SDKMetricType("CACHED_ASSETS_USED", 16, 16);
                CACHED_ASSETS_USED = r19;
                SDKMetricType r20 = new SDKMetricType("LOAD_AD_API", 17, 17);
                LOAD_AD_API = r20;
                SDKMetricType r21 = new SDKMetricType("TPAT_FIRED", 18, 18);
                TPAT_FIRED = r21;
                SDKMetricType r22 = new SDKMetricType("TPAT_SUCCESS", 19, 19);
                TPAT_SUCCESS = r22;
                SDKMetricType r23 = new SDKMetricType("WIN_NOTIF_FIRED", 20, 20);
                WIN_NOTIF_FIRED = r23;
                SDKMetricType r24 = new SDKMetricType("WIN_NOTIF_SUCCESS", 21, 21);
                WIN_NOTIF_SUCCESS = r24;
                SDKMetricType r25 = new SDKMetricType("AD_EXPIRED_BEFORE_PLAY", 22, 22);
                AD_EXPIRED_BEFORE_PLAY = r25;
                SDKMetricType r26 = new SDKMetricType("PLAY_AD_API", 23, 23);
                PLAY_AD_API = r26;
                SDKMetricType r27 = new SDKMetricType("AD_LOAD_FAIL", 24, 24);
                AD_LOAD_FAIL = r27;
                SDKMetricType r28 = new SDKMetricType("VIEW_NOT_VISIBLE_ON_PLAY", 25, 25);
                VIEW_NOT_VISIBLE_ON_PLAY = r28;
                SDKMetricType r29 = new SDKMetricType("MRAID_DOWNLOAD_JS_RETRY_SUCCESS", 26, 26);
                MRAID_DOWNLOAD_JS_RETRY_SUCCESS = r29;
                SDKMetricType r30 = new SDKMetricType("OMSDK_DOWNLOAD_JS_RETRY_SUCCESS", 27, 27);
                OMSDK_DOWNLOAD_JS_RETRY_SUCCESS = r30;
                SDKMetricType r31 = new SDKMetricType("PRIVACY_URL_OPENED", 28, 28);
                PRIVACY_URL_OPENED = r31;
                SDKMetricType r32 = new SDKMetricType("NOTIFICATION_REDIRECT", 29, 29);
                NOTIFICATION_REDIRECT = r32;
                SDKMetricType r33 = new SDKMetricType("AD_PLAY_RESET_ON_DEINIT", 30, 30);
                AD_PLAY_RESET_ON_DEINIT = r33;
                SDKMetricType r34 = new SDKMetricType("TEMPLATE_HTML_SIZE", 31, 31);
                TEMPLATE_HTML_SIZE = r34;
                SDKMetricType r35 = new SDKMetricType("CONFIG_LOADED_FROM_INIT", 32, 32);
                CONFIG_LOADED_FROM_INIT = r35;
                SDKMetricType r36 = new SDKMetricType("CONFIG_LOADED_FROM_AD_LOAD", 33, 33);
                CONFIG_LOADED_FROM_AD_LOAD = r36;
                SDKMetricType r37 = new SDKMetricType("CONFIG_LOADED_FROM_ADM_LOAD", 34, 34);
                CONFIG_LOADED_FROM_ADM_LOAD = r37;
                SDKMetricType r38 = new SDKMetricType("AD_SHOW_TO_PRESENT_DURATION_MS", 35, 35);
                AD_SHOW_TO_PRESENT_DURATION_MS = r38;
                SDKMetricType r39 = new SDKMetricType("AD_SHOW_TO_FAIL_DURATION_MS", 36, 36);
                AD_SHOW_TO_FAIL_DURATION_MS = r39;
                SDKMetricType r40 = new SDKMetricType("AD_PRESENT_TO_DISPLAY_DURATION_MS", 37, 37);
                AD_PRESENT_TO_DISPLAY_DURATION_MS = r40;
                SDKMetricType r41 = new SDKMetricType("BID_TOKEN_REQUESTED", 38, 38);
                BID_TOKEN_REQUESTED = r41;
                SDKMetricType r42 = new SDKMetricType("BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS", 39, 39);
                BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS = r42;
                SDKMetricType r43 = new SDKMetricType("BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS", 40, 40);
                BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS = r43;
                SDKMetricType r44 = new SDKMetricType("AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS", 41, 41);
                AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS = r44;
                SDKMetricType r45 = new SDKMetricType("AD_SHOW_TO_CLOSE_DURATION_MS", 42, 42);
                AD_SHOW_TO_CLOSE_DURATION_MS = r45;
                SDKMetricType r46 = new SDKMetricType("AD_LOAD_TO_CALLBACK_DURATION_MS", 43, 43);
                AD_LOAD_TO_CALLBACK_DURATION_MS = r46;
                SDKMetricType r47 = new SDKMetricType("AD_LOAD_TO_CALLBACK_ADO_DURATION_MS", 44, 44);
                AD_LOAD_TO_CALLBACK_ADO_DURATION_MS = r47;
                SDKMetricType r48 = new SDKMetricType("SDK_INIT_API", 45, 45);
                SDK_INIT_API = r48;
                SDKMetricType r49 = new SDKMetricType("AD_START_EVENT", 46, 46);
                AD_START_EVENT = r49;
                SDKMetricType r50 = new SDKMetricType("AD_CLICK_EVENT", 47, 47);
                AD_CLICK_EVENT = r50;
                SDKMetricType r51 = new SDKMetricType("AD_SHOW_TO_VALIDATION_DURATION_MS", 48, 48);
                AD_SHOW_TO_VALIDATION_DURATION_MS = r51;
                SDKMetricType r52 = new SDKMetricType("AD_VALIDATION_TO_PRESENT_DURATION_MS", 49, 49);
                AD_VALIDATION_TO_PRESENT_DURATION_MS = r52;
                SDKMetricType r53 = new SDKMetricType("AD_LEAVE_APPLICATION", 50, 50);
                AD_LEAVE_APPLICATION = r53;
                SDKMetricType r54 = new SDKMetricType("AD_REWARD_USER", 51, 51);
                AD_REWARD_USER = r54;
                SDKMetricType r55 = new SDKMetricType("AD_REQUIRED_DOWNLOAD_DURATION_MS", 52, 52);
                AD_REQUIRED_DOWNLOAD_DURATION_MS = r55;
                SDKMetricType r56 = new SDKMetricType("AD_OPTIONAL_DOWNLOAD_DURATION_MS", 53, 53);
                AD_OPTIONAL_DOWNLOAD_DURATION_MS = r56;
                SDKMetricType r57 = new SDKMetricType("AD_BACKGROUND_BEFORE_IMPRESSION", 54, 54);
                AD_BACKGROUND_BEFORE_IMPRESSION = r57;
                SDKMetricType r58 = new SDKMetricType("AD_CLOSED_BEFORE_IMPRESSION", 55, 55);
                AD_CLOSED_BEFORE_IMPRESSION = r58;
                SDKMetricType r59 = new SDKMetricType("AD_VISIBILITY", 56, 56);
                AD_VISIBILITY = r59;
                SDKMetricType r60 = new SDKMetricType("INIT_TO_SUCCESS_CALLBACK_DURATION_MS", 57, 57);
                INIT_TO_SUCCESS_CALLBACK_DURATION_MS = r60;
                SDKMetricType r61 = new SDKMetricType("INIT_TO_FAIL_CALLBACK_DURATION_MS", 58, 58);
                INIT_TO_FAIL_CALLBACK_DURATION_MS = r61;
                SDKMetricType r62 = new SDKMetricType("AD_START_TO_BACKGROUND_DURATION_MS", 59, 59);
                AD_START_TO_BACKGROUND_DURATION_MS = r62;
                SDKMetricType r63 = new SDKMetricType("ASSET_PARTIAL_DOWNLOAD_DURATION_MS", 60, 60);
                ASSET_PARTIAL_DOWNLOAD_DURATION_MS = r63;
                SDKMetricType r64 = new SDKMetricType("APP_BACKGROUND_DURING_AD_LOAD", 61, 61);
                APP_BACKGROUND_DURING_AD_LOAD = r64;
                SDKMetricType r65 = new SDKMetricType("DEPRECATED_API_USED", 62, 62);
                DEPRECATED_API_USED = r65;
                SDKMetricType r66 = new SDKMetricType("AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET", 63, 63);
                AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET = r66;
                SDKMetricType r67 = new SDKMetricType("AD_PRELOAD_TO_READY_DURATION_MS", 64, 64);
                AD_PRELOAD_TO_READY_DURATION_MS = r67;
                SDKMetricType r68 = new SDKMetricType("CONCURRENT_CACHED_WEBVIEW_COUNT", 65, 65);
                CONCURRENT_CACHED_WEBVIEW_COUNT = r68;
                SDKMetricType r69 = new SDKMetricType("BLACK_SCREEN_IS_DETECTED", 66, 66);
                BLACK_SCREEN_IS_DETECTED = r69;
                SDKMetricType r70 = new SDKMetricType("NATIVE_PLAY_ASSET_TYPE", 67, 67);
                NATIVE_PLAY_ASSET_TYPE = r70;
                SDKMetricType r71 = new SDKMetricType("NATIVE_VIDEO_PREPARE_DURATION_MS", 68, 68);
                NATIVE_VIDEO_PREPARE_DURATION_MS = r71;
                SDKMetricType r72 = new SDKMetricType("NATIVE_AD_DISPLAY_DURATION", 69, 69);
                NATIVE_AD_DISPLAY_DURATION = r72;
                SDKMetricType r73 = new SDKMetricType("ASSET_DOWNLOAD_RETRY_STATUS", 70, 70);
                ASSET_DOWNLOAD_RETRY_STATUS = r73;
                SDKMetricType r74 = new SDKMetricType("AD_VISIBLE_DURATION_MS", 71, 71);
                AD_VISIBLE_DURATION_MS = r74;
                SDKMetricType r75 = new SDKMetricType("VM_TEMPLATE_CACHE_HIT", 72, 72);
                VM_TEMPLATE_CACHE_HIT = r75;
                SDKMetricType r76 = new SDKMetricType("VM_TEMPLATE_PRE_DOWNLOAD_STATUS", 73, 73);
                VM_TEMPLATE_PRE_DOWNLOAD_STATUS = r76;
                SDKMetricType r77 = new SDKMetricType("CREATIVE_TRIGGERED_REDIRECT", 74, 74);
                CREATIVE_TRIGGERED_REDIRECT = r77;
                SDKMetricType r78 = new SDKMetricType("BANNER_SIZE_NEGOTIATED", 75, 75);
                BANNER_SIZE_NEGOTIATED = r78;
                SDKMetricType r79 = new SDKMetricType("DNS_OVER_HTTP_FLOW", 76, 76);
                DNS_OVER_HTTP_FLOW = r79;
                SDKMetricType r80 = new SDKMetricType("TEMP_PLACEMENT_BID_LOAD", 77, 77);
                TEMP_PLACEMENT_BID_LOAD = r80;
                SDKMetricType r81 = new SDKMetricType("NATIVE_IMAGE_DOWNSAMPLED", 78, 78);
                NATIVE_IMAGE_DOWNSAMPLED = r81;
                SDKMetricType r82 = new SDKMetricType("EMBEDDED_BROWSER_REQUEST", 79, 79);
                EMBEDDED_BROWSER_REQUEST = r82;
                SDKMetricType r83 = new SDKMetricType("EMBEDDED_BROWSER_PRESENTED", 80, 80);
                EMBEDDED_BROWSER_PRESENTED = r83;
                SDKMetricType r84 = new SDKMetricType("EMBEDDED_BROWSER_FIRST_PAGE", 81, 81);
                EMBEDDED_BROWSER_FIRST_PAGE = r84;
                SDKMetricType r85 = new SDKMetricType("EMBEDDED_BROWSER_STORE_PRESENTED", 82, 82);
                EMBEDDED_BROWSER_STORE_PRESENTED = r85;
                SDKMetricType r86 = new SDKMetricType("EMBEDDED_BROWSER_FALLBACK", 83, 83);
                EMBEDDED_BROWSER_FALLBACK = r86;
                SDKMetricType r87 = new SDKMetricType("EMBEDDED_BROWSER_SESSION_DURATION_MS", 84, 84);
                EMBEDDED_BROWSER_SESSION_DURATION_MS = r87;
                SDKMetricType r88 = new SDKMetricType("EMBEDDED_BROWSER_APP_OPENED", 85, 85);
                EMBEDDED_BROWSER_APP_OPENED = r88;
                SDKMetricType r89 = new SDKMetricType("SKOVERLAY_PRESENTED_FOR_AD", 86, 2000);
                SKOVERLAY_PRESENTED_FOR_AD = r89;
                SDKMetricType r90 = new SDKMetricType("SAFARI_PRESENTED_FOR_AD", 87, 2001);
                SAFARI_PRESENTED_FOR_AD = r90;
                SDKMetricType r91 = new SDKMetricType("STORE_KIT_PRESENTED_FOR_AD", 88, 2002);
                STORE_KIT_PRESENTED_FOR_AD = r91;
                SDKMetricType r92 = new SDKMetricType("STORE_KIT_NOT_READY", 89, 2003);
                STORE_KIT_NOT_READY = r92;
                SDKMetricType r93 = new SDKMetricType("LAUNCH_STORE_KIT_REQUEST", 90, 2004);
                LAUNCH_STORE_KIT_REQUEST = r93;
                SDKMetricType r94 = new SDKMetricType("LAUNCH_SKOVERLAY_REQUEST", 91, 2005);
                LAUNCH_SKOVERLAY_REQUEST = r94;
                SDKMetricType r95 = new SDKMetricType("LAUNCH_SAFARI_REQUEST", 92, 2006);
                LAUNCH_SAFARI_REQUEST = r95;
                SDKMetricType r96 = new SDKMetricType("IDFV_RESTRICTED", 93, 2007);
                IDFV_RESTRICTED = r96;
                SDKMetricType r97 = new SDKMetricType("NOTIFICATION_WAIT_FOR_CONNECTIVITY", 94, 2008);
                NOTIFICATION_WAIT_FOR_CONNECTIVITY = r97;
                SDKMetricType r98 = new SDKMetricType("IDFV_VALUE_CHANGED", 95, 2009);
                IDFV_VALUE_CHANGED = r98;
                SDKMetricType r99 = new SDKMetricType("AD_WILL_CLOSE", 96, 2010);
                AD_WILL_CLOSE = r99;
                SDKMetricType r100 = new SDKMetricType("APP_TERM_DURING_AD_BEFORE_IMPRESSION", 97, 2011);
                APP_TERM_DURING_AD_BEFORE_IMPRESSION = r100;
                SDKMetricType r101 = new SDKMetricType("HANDLE_TAP_REQUEST", 98, 2012);
                HANDLE_TAP_REQUEST = r101;
                SDKMetricType r102 = new SDKMetricType("HANDLE_TAP_SUCCESS", 99, 2013);
                HANDLE_TAP_SUCCESS = r102;
                SDKMetricType r103 = new SDKMetricType("MRAID_REDIRECT_USED", 100, 2014);
                MRAID_REDIRECT_USED = r103;
                SDKMetricType r104 = new SDKMetricType("HARDWARE_ACCELERATE_DISABLED", 101, 3001);
                HARDWARE_ACCELERATE_DISABLED = r104;
                SDKMetricType r105 = new SDKMetricType("BANNER_AUTO_REDIRECT", 102, 3002);
                BANNER_AUTO_REDIRECT = r105;
                SDKMetricType r106 = new SDKMetricType("BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL", 103, 3003);
                BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL = r106;
                SDKMetricType r107 = new SDKMetricType("INLINE_INSTALL_STATUS", 104, 3004);
                INLINE_INSTALL_STATUS = r107;
                SDKMetricType r108 = new SDKMetricType("EMBEDDED_BROWSER_DOWNLOAD_BLOCKED", 105, 3005);
                EMBEDDED_BROWSER_DOWNLOAD_BLOCKED = r108;
                SDKMetricType r109 = new SDKMetricType("UNRECOGNIZED", 106, -1);
                UNRECOGNIZED = r109;
                $VALUES = new SDKMetricType[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109};
                internalValueMap = new AnonymousClass1();
            }

            private SDKMetricType(String r3, int r4, int r5) {
                super(r3, r4);
                this.value = r5;
            }

            public static SDKMetricType forNumber(int r3) {
                switch(r3) {
                    case 0: goto L218;
                    case 1: goto L216;
                    case 2: goto L214;
                    case 3: goto L212;
                    case 4: goto L210;
                    case 5: goto L208;
                    case 6: goto L206;
                    case 7: goto L204;
                    case 8: goto L202;
                    case 9: goto L200;
                    case 10: goto L198;
                    case 11: goto L196;
                    case 12: goto L194;
                    case 13: goto L192;
                    case 14: goto L190;
                    case 15: goto L188;
                    case 16: goto L186;
                    case 17: goto L184;
                    case 18: goto L182;
                    case 19: goto L180;
                    case 20: goto L178;
                    case 21: goto L176;
                    case 22: goto L174;
                    case 23: goto L172;
                    case 24: goto L170;
                    case 25: goto L168;
                    case 26: goto L166;
                    case 27: goto L164;
                    case 28: goto L162;
                    case 29: goto L160;
                    case 30: goto L158;
                    case 31: goto L156;
                    case 32: goto L154;
                    case 33: goto L152;
                    case 34: goto L150;
                    case 35: goto L148;
                    case 36: goto L146;
                    case 37: goto L144;
                    case 38: goto L142;
                    case 39: goto L140;
                    case 40: goto L138;
                    case 41: goto L136;
                    case 42: goto L134;
                    case 43: goto L132;
                    case 44: goto L130;
                    case 45: goto L128;
                    case 46: goto L126;
                    case 47: goto L124;
                    case 48: goto L122;
                    case 49: goto L120;
                    case 50: goto L118;
                    case 51: goto L116;
                    case 52: goto L114;
                    case 53: goto L112;
                    case 54: goto L110;
                    case 55: goto L108;
                    case 56: goto L106;
                    case 57: goto L104;
                    case 58: goto L102;
                    case 59: goto L100;
                    case 60: goto L98;
                    case 61: goto L96;
                    case 62: goto L94;
                    case 63: goto L92;
                    case 64: goto L90;
                    case 65: goto L88;
                    case 66: goto L86;
                    case 67: goto L84;
                    case 68: goto L82;
                    case 69: goto L80;
                    case 70: goto L78;
                    case 71: goto L76;
                    case 72: goto L74;
                    case 73: goto L72;
                    case 74: goto L70;
                    case 75: goto L68;
                    case 76: goto L66;
                    case 77: goto L64;
                    case 78: goto L62;
                    case 79: goto L60;
                    case 80: goto L58;
                    case 81: goto L56;
                    case 82: goto L54;
                    case 83: goto L52;
                    case 84: goto L50;
                    case 85: goto L48;
                    default: goto L3;
                };
            L3:
                switch(r3) {
                    case 2000: goto L46;
                    case 2001: goto L44;
                    case 2002: goto L42;
                    case 2003: goto L40;
                    case 2004: goto L38;
                    case 2005: goto L36;
                    case 2006: goto L34;
                    case 2007: goto L32;
                    case 2008: goto L30;
                    case 2009: goto L28;
                    case 2010: goto L26;
                    case 2011: goto L24;
                    case 2012: goto L22;
                    case 2013: goto L20;
                    case 2014: goto L18;
                    default: goto L4;
                };
            L4:
                switch(r3) {
                    case 3001: goto L16;
                    case 3002: goto L14;
                    case 3003: goto L12;
                    case 3004: goto L10;
                    case 3005: goto L8;
                    default: goto L5;
                };
            L5:
                return null;
            L8:
                return EMBEDDED_BROWSER_DOWNLOAD_BLOCKED;
            L10:
                return INLINE_INSTALL_STATUS;
            L12:
                return BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL;
            L14:
                return BANNER_AUTO_REDIRECT;
            L16:
                return HARDWARE_ACCELERATE_DISABLED;
            L18:
                return MRAID_REDIRECT_USED;
            L20:
                return HANDLE_TAP_SUCCESS;
            L22:
                return HANDLE_TAP_REQUEST;
            L24:
                return APP_TERM_DURING_AD_BEFORE_IMPRESSION;
            L26:
                return AD_WILL_CLOSE;
            L28:
                return IDFV_VALUE_CHANGED;
            L30:
                return NOTIFICATION_WAIT_FOR_CONNECTIVITY;
            L32:
                return IDFV_RESTRICTED;
            L34:
                return LAUNCH_SAFARI_REQUEST;
            L36:
                return LAUNCH_SKOVERLAY_REQUEST;
            L38:
                return LAUNCH_STORE_KIT_REQUEST;
            L40:
                return STORE_KIT_NOT_READY;
            L42:
                return STORE_KIT_PRESENTED_FOR_AD;
            L44:
                return SAFARI_PRESENTED_FOR_AD;
            L46:
                return SKOVERLAY_PRESENTED_FOR_AD;
            L48:
                return EMBEDDED_BROWSER_APP_OPENED;
            L50:
                return EMBEDDED_BROWSER_SESSION_DURATION_MS;
            L52:
                return EMBEDDED_BROWSER_FALLBACK;
            L54:
                return EMBEDDED_BROWSER_STORE_PRESENTED;
            L56:
                return EMBEDDED_BROWSER_FIRST_PAGE;
            L58:
                return EMBEDDED_BROWSER_PRESENTED;
            L60:
                return EMBEDDED_BROWSER_REQUEST;
            L62:
                return NATIVE_IMAGE_DOWNSAMPLED;
            L64:
                return TEMP_PLACEMENT_BID_LOAD;
            L66:
                return DNS_OVER_HTTP_FLOW;
            L68:
                return BANNER_SIZE_NEGOTIATED;
            L70:
                return CREATIVE_TRIGGERED_REDIRECT;
            L72:
                return VM_TEMPLATE_PRE_DOWNLOAD_STATUS;
            L74:
                return VM_TEMPLATE_CACHE_HIT;
            L76:
                return AD_VISIBLE_DURATION_MS;
            L78:
                return ASSET_DOWNLOAD_RETRY_STATUS;
            L80:
                return NATIVE_AD_DISPLAY_DURATION;
            L82:
                return NATIVE_VIDEO_PREPARE_DURATION_MS;
            L84:
                return NATIVE_PLAY_ASSET_TYPE;
            L86:
                return BLACK_SCREEN_IS_DETECTED;
            L88:
                return CONCURRENT_CACHED_WEBVIEW_COUNT;
            L90:
                return AD_PRELOAD_TO_READY_DURATION_MS;
            L92:
                return AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET;
            L94:
                return DEPRECATED_API_USED;
            L96:
                return APP_BACKGROUND_DURING_AD_LOAD;
            L98:
                return ASSET_PARTIAL_DOWNLOAD_DURATION_MS;
            L100:
                return AD_START_TO_BACKGROUND_DURATION_MS;
            L102:
                return INIT_TO_FAIL_CALLBACK_DURATION_MS;
            L104:
                return INIT_TO_SUCCESS_CALLBACK_DURATION_MS;
            L106:
                return AD_VISIBILITY;
            L108:
                return AD_CLOSED_BEFORE_IMPRESSION;
            L110:
                return AD_BACKGROUND_BEFORE_IMPRESSION;
            L112:
                return AD_OPTIONAL_DOWNLOAD_DURATION_MS;
            L114:
                return AD_REQUIRED_DOWNLOAD_DURATION_MS;
            L116:
                return AD_REWARD_USER;
            L118:
                return AD_LEAVE_APPLICATION;
            L120:
                return AD_VALIDATION_TO_PRESENT_DURATION_MS;
            L122:
                return AD_SHOW_TO_VALIDATION_DURATION_MS;
            L124:
                return AD_CLICK_EVENT;
            L126:
                return AD_START_EVENT;
            L128:
                return SDK_INIT_API;
            L130:
                return AD_LOAD_TO_CALLBACK_ADO_DURATION_MS;
            L132:
                return AD_LOAD_TO_CALLBACK_DURATION_MS;
            L134:
                return AD_SHOW_TO_CLOSE_DURATION_MS;
            L136:
                return AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS;
            L138:
                return BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS;
            L140:
                return BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS;
            L142:
                return BID_TOKEN_REQUESTED;
            L144:
                return AD_PRESENT_TO_DISPLAY_DURATION_MS;
            L146:
                return AD_SHOW_TO_FAIL_DURATION_MS;
            L148:
                return AD_SHOW_TO_PRESENT_DURATION_MS;
            L150:
                return CONFIG_LOADED_FROM_ADM_LOAD;
            L152:
                return CONFIG_LOADED_FROM_AD_LOAD;
            L154:
                return CONFIG_LOADED_FROM_INIT;
            L156:
                return TEMPLATE_HTML_SIZE;
            L158:
                return AD_PLAY_RESET_ON_DEINIT;
            L160:
                return NOTIFICATION_REDIRECT;
            L162:
                return PRIVACY_URL_OPENED;
            L164:
                return OMSDK_DOWNLOAD_JS_RETRY_SUCCESS;
            L166:
                return MRAID_DOWNLOAD_JS_RETRY_SUCCESS;
            L168:
                return VIEW_NOT_VISIBLE_ON_PLAY;
            L170:
                return AD_LOAD_FAIL;
            L172:
                return PLAY_AD_API;
            L174:
                return AD_EXPIRED_BEFORE_PLAY;
            L176:
                return WIN_NOTIF_SUCCESS;
            L178:
                return WIN_NOTIF_FIRED;
            L180:
                return TPAT_SUCCESS;
            L182:
                return TPAT_FIRED;
            L184:
                return LOAD_AD_API;
            L186:
                return CACHED_ASSETS_USED;
            L188:
                return TEMPLATE_ZIP_SIZE;
            L190:
                return USER_AGENT_LOAD_DURATION_MS;
            L192:
                return ASSET_FILE_SIZE;
            L194:
                return AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS;
            L196:
                return AD_REQUEST_TO_CALLBACK_DURATION_MS;
            L198:
                return TEMPLATE_DOWNLOAD_DURATION_MS;
            L200:
                return REMOTE_ASSETS_USED;
            L202:
                return LOCAL_ASSETS_USED;
            L204:
                return ASSET_DOWNLOAD_DURATION_MS;
            L206:
                return INIT_REQUEST_TO_RESPONSE_DURATION_MS;
            L208:
                return IOS_STORE_KIT_LOAD_TIME_MS;
            L210:
                return AD_DISPLAY_TO_CLICK_DURATION_MS;
            L212:
                return AD_SHOW_TO_DISPLAY_DURATION_MS;
            L214:
                return AD_RESPONSE_TO_SHOW_DURATION_MS;
            L216:
                return AD_REQUEST_TO_RESPONSE_DURATION_MS;
            L218:
                return UNKNOWN_METRIC_TYPE;
            }

            public static Internal.EnumLiteMap<SDKMetricType> internalGetValueMap() {
                return internalValueMap;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return SDKMetricTypeVerifier.INSTANCE;
            }

            public static SDKMetricType valueOf(String r3) {
                return (SDKMetricType) Enum.valueOf(SDKMetricType.class, r3);
            }

            public static SDKMetricType[] values() {
                return (SDKMetricType[]) $VALUES.clone();
            }

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                if (this == UNRECOGNIZED) goto L7;
                return this.value;
            L7:
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static SDKMetricType valueOf(int r3) {
                return forNumber(r3);
            }
        }

        static {
            SDKMetric r3 = new SDKMetric();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(SDKMetric.class, r3);
        }

        private SDKMetric() {
            this.meta_ = "";
            this.make_ = "";
            this.model_ = "";
            this.os_ = "";
            this.osVersion_ = "";
            this.connectionType_ = "";
            this.connectionTypeDetail_ = "";
            this.placementReferenceId_ = "";
            this.creativeId_ = "";
            this.eventId_ = "";
            this.sessionId_ = "";
            this.placementType_ = "";
            this.adSource_ = "";
            this.mediationName_ = "";
            this.vmVersion_ = "";
            this.adState_ = "";
            this.experiments_ = "";
            this.adapterAdFormat_ = "";
        }

        public static /* synthetic */ void access$10000(SDKMetric r3, long r4) {
            r3.setValue(r4);
        }

        public static /* synthetic */ void access$10100(SDKMetric r3) {
            r3.clearValue();
        }

        public static /* synthetic */ void access$10200(SDKMetric r3, String r4) {
            r3.setMeta(r4);
        }

        public static /* synthetic */ void access$10300(SDKMetric r3) {
            r3.clearMeta();
        }

        public static /* synthetic */ void access$10400(SDKMetric r3, ByteString r4) {
            r3.setMetaBytes(r4);
        }

        public static /* synthetic */ void access$10500(SDKMetric r3, String r4) {
            r3.setMake(r4);
        }

        public static /* synthetic */ void access$10600(SDKMetric r3) {
            r3.clearMake();
        }

        public static /* synthetic */ void access$10700(SDKMetric r3, ByteString r4) {
            r3.setMakeBytes(r4);
        }

        public static /* synthetic */ void access$10800(SDKMetric r3, String r4) {
            r3.setModel(r4);
        }

        public static /* synthetic */ void access$10900(SDKMetric r3) {
            r3.clearModel();
        }

        public static /* synthetic */ void access$11000(SDKMetric r3, ByteString r4) {
            r3.setModelBytes(r4);
        }

        public static /* synthetic */ void access$11100(SDKMetric r3, String r4) {
            r3.setOs(r4);
        }

        public static /* synthetic */ void access$11200(SDKMetric r3) {
            r3.clearOs();
        }

        public static /* synthetic */ void access$11300(SDKMetric r3, ByteString r4) {
            r3.setOsBytes(r4);
        }

        public static /* synthetic */ void access$11400(SDKMetric r3, String r4) {
            r3.setOsVersion(r4);
        }

        public static /* synthetic */ void access$11500(SDKMetric r3) {
            r3.clearOsVersion();
        }

        public static /* synthetic */ void access$11600(SDKMetric r3, ByteString r4) {
            r3.setOsVersionBytes(r4);
        }

        public static /* synthetic */ void access$11700(SDKMetric r3, String r4) {
            r3.setConnectionType(r4);
        }

        public static /* synthetic */ void access$11800(SDKMetric r3) {
            r3.clearConnectionType();
        }

        public static /* synthetic */ void access$11900(SDKMetric r3, ByteString r4) {
            r3.setConnectionTypeBytes(r4);
        }

        public static /* synthetic */ void access$12000(SDKMetric r3, String r4) {
            r3.setConnectionTypeDetail(r4);
        }

        public static /* synthetic */ void access$12100(SDKMetric r3) {
            r3.clearConnectionTypeDetail();
        }

        public static /* synthetic */ void access$12200(SDKMetric r3, ByteString r4) {
            r3.setConnectionTypeDetailBytes(r4);
        }

        public static /* synthetic */ void access$12300(SDKMetric r3, String r4) {
            r3.setPlacementReferenceId(r4);
        }

        public static /* synthetic */ void access$12400(SDKMetric r3) {
            r3.clearPlacementReferenceId();
        }

        public static /* synthetic */ void access$12500(SDKMetric r3, ByteString r4) {
            r3.setPlacementReferenceIdBytes(r4);
        }

        public static /* synthetic */ void access$12600(SDKMetric r3, String r4) {
            r3.setCreativeId(r4);
        }

        public static /* synthetic */ void access$12700(SDKMetric r3) {
            r3.clearCreativeId();
        }

        public static /* synthetic */ void access$12800(SDKMetric r3, ByteString r4) {
            r3.setCreativeIdBytes(r4);
        }

        public static /* synthetic */ void access$12900(SDKMetric r3, String r4) {
            r3.setEventId(r4);
        }

        public static /* synthetic */ void access$13000(SDKMetric r3) {
            r3.clearEventId();
        }

        public static /* synthetic */ void access$13100(SDKMetric r3, ByteString r4) {
            r3.setEventIdBytes(r4);
        }

        public static /* synthetic */ void access$13200(SDKMetric r3, String r4) {
            r3.setSessionId(r4);
        }

        public static /* synthetic */ void access$13300(SDKMetric r3) {
            r3.clearSessionId();
        }

        public static /* synthetic */ void access$13400(SDKMetric r3, ByteString r4) {
            r3.setSessionIdBytes(r4);
        }

        public static /* synthetic */ void access$13500(SDKMetric r3, long r4) {
            r3.setIsHbPlacement(r4);
        }

        public static /* synthetic */ void access$13600(SDKMetric r3) {
            r3.clearIsHbPlacement();
        }

        public static /* synthetic */ void access$13700(SDKMetric r3, String r4) {
            r3.setPlacementType(r4);
        }

        public static /* synthetic */ void access$13800(SDKMetric r3) {
            r3.clearPlacementType();
        }

        public static /* synthetic */ void access$13900(SDKMetric r3, ByteString r4) {
            r3.setPlacementTypeBytes(r4);
        }

        public static /* synthetic */ void access$14000(SDKMetric r3, String r4) {
            r3.setAdSource(r4);
        }

        public static /* synthetic */ void access$14100(SDKMetric r3) {
            r3.clearAdSource();
        }

        public static /* synthetic */ void access$14200(SDKMetric r3, ByteString r4) {
            r3.setAdSourceBytes(r4);
        }

        public static /* synthetic */ void access$14300(SDKMetric r3, String r4) {
            r3.setMediationName(r4);
        }

        public static /* synthetic */ void access$14400(SDKMetric r3) {
            r3.clearMediationName();
        }

        public static /* synthetic */ void access$14500(SDKMetric r3, ByteString r4) {
            r3.setMediationNameBytes(r4);
        }

        public static /* synthetic */ void access$14600(SDKMetric r3, long r4) {
            r3.setAppState(r4);
        }

        public static /* synthetic */ void access$14700(SDKMetric r3) {
            r3.clearAppState();
        }

        public static /* synthetic */ void access$14800(SDKMetric r3, String r4) {
            r3.setVmVersion(r4);
        }

        public static /* synthetic */ void access$14900(SDKMetric r3) {
            r3.clearVmVersion();
        }

        public static /* synthetic */ void access$15000(SDKMetric r3, ByteString r4) {
            r3.setVmVersionBytes(r4);
        }

        public static /* synthetic */ void access$15100(SDKMetric r3, boolean r4) {
            r3.setIsAdoEnabled(r4);
        }

        public static /* synthetic */ void access$15200(SDKMetric r3) {
            r3.clearIsAdoEnabled();
        }

        public static /* synthetic */ void access$15300(SDKMetric r3, boolean r4) {
            r3.setIsPartialDownloadEnabled(r4);
        }

        public static /* synthetic */ void access$15400(SDKMetric r3) {
            r3.clearIsPartialDownloadEnabled();
        }

        public static /* synthetic */ void access$15500(SDKMetric r3, boolean r4) {
            r3.setIsAdPodding(r4);
        }

        public static /* synthetic */ void access$15600(SDKMetric r3) {
            r3.clearIsAdPodding();
        }

        public static /* synthetic */ void access$15700(SDKMetric r3, String r4) {
            r3.setAdState(r4);
        }

        public static /* synthetic */ void access$15800(SDKMetric r3) {
            r3.clearAdState();
        }

        public static /* synthetic */ void access$15900(SDKMetric r3, ByteString r4) {
            r3.setAdStateBytes(r4);
        }

        public static /* synthetic */ void access$16000(SDKMetric r3, String r4) {
            r3.setExperiments(r4);
        }

        public static /* synthetic */ void access$16100(SDKMetric r3) {
            r3.clearExperiments();
        }

        public static /* synthetic */ void access$16200(SDKMetric r3, ByteString r4) {
            r3.setExperimentsBytes(r4);
        }

        public static /* synthetic */ void access$16300(SDKMetric r3, long r4) {
            r3.setAdLoadType(r4);
        }

        public static /* synthetic */ void access$16400(SDKMetric r3) {
            r3.clearAdLoadType();
        }

        public static /* synthetic */ void access$16500(SDKMetric r3, String r4) {
            r3.setAdapterAdFormat(r4);
        }

        public static /* synthetic */ void access$16600(SDKMetric r3) {
            r3.clearAdapterAdFormat();
        }

        public static /* synthetic */ void access$16700(SDKMetric r3, ByteString r4) {
            r3.setAdapterAdFormatBytes(r4);
        }

        public static /* synthetic */ void access$16800(SDKMetric r3, boolean r4) {
            r3.setIsWebViewPrewarmEnabled(r4);
        }

        public static /* synthetic */ void access$16900(SDKMetric r3) {
            r3.clearIsWebViewPrewarmEnabled();
        }

        public static /* synthetic */ void access$17000(SDKMetric r3, boolean r4) {
            r3.setIsLowDataModeEnabled(r4);
        }

        public static /* synthetic */ void access$17100(SDKMetric r3) {
            r3.clearIsLowDataModeEnabled();
        }

        public static /* synthetic */ SDKMetric access$9600() {
            return DEFAULT_INSTANCE;
        }

        public static /* synthetic */ void access$9700(SDKMetric r3, int r4) {
            r3.setTypeValue(r4);
        }

        public static /* synthetic */ void access$9800(SDKMetric r3, SDKMetricType r4) {
            r3.setType(r4);
        }

        public static /* synthetic */ void access$9900(SDKMetric r3) {
            r3.clearType();
        }

        private void clearAdLoadType() {
            this.adLoadType_ = 0;
        }

        private void clearAdSource() {
            this.adSource_ = getDefaultInstance().getAdSource();
        }

        private void clearAdState() {
            this.adState_ = getDefaultInstance().getAdState();
        }

        private void clearAdapterAdFormat() {
            this.adapterAdFormat_ = getDefaultInstance().getAdapterAdFormat();
        }

        private void clearAppState() {
            this.appState_ = 0;
        }

        private void clearConnectionType() {
            this.connectionType_ = getDefaultInstance().getConnectionType();
        }

        private void clearConnectionTypeDetail() {
            this.connectionTypeDetail_ = getDefaultInstance().getConnectionTypeDetail();
        }

        private void clearCreativeId() {
            this.creativeId_ = getDefaultInstance().getCreativeId();
        }

        private void clearEventId() {
            this.eventId_ = getDefaultInstance().getEventId();
        }

        private void clearExperiments() {
            this.experiments_ = getDefaultInstance().getExperiments();
        }

        private void clearIsAdPodding() {
            this.isAdPodding_ = false;
        }

        private void clearIsAdoEnabled() {
            this.isAdoEnabled_ = false;
        }

        private void clearIsHbPlacement() {
            this.isHbPlacement_ = 0;
        }

        private void clearIsLowDataModeEnabled() {
            this.isLowDataModeEnabled_ = false;
        }

        private void clearIsPartialDownloadEnabled() {
            this.isPartialDownloadEnabled_ = false;
        }

        private void clearIsWebViewPrewarmEnabled() {
            this.isWebViewPrewarmEnabled_ = false;
        }

        private void clearMake() {
            this.make_ = getDefaultInstance().getMake();
        }

        private void clearMediationName() {
            this.mediationName_ = getDefaultInstance().getMediationName();
        }

        private void clearMeta() {
            this.meta_ = getDefaultInstance().getMeta();
        }

        private void clearModel() {
            this.model_ = getDefaultInstance().getModel();
        }

        private void clearOs() {
            this.os_ = getDefaultInstance().getOs();
        }

        private void clearOsVersion() {
            this.osVersion_ = getDefaultInstance().getOsVersion();
        }

        private void clearPlacementReferenceId() {
            this.placementReferenceId_ = getDefaultInstance().getPlacementReferenceId();
        }

        private void clearPlacementType() {
            this.placementType_ = getDefaultInstance().getPlacementType();
        }

        private void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        private void clearType() {
            this.type_ = 0;
        }

        private void clearValue() {
            this.value_ = 0;
        }

        private void clearVmVersion() {
            this.vmVersion_ = getDefaultInstance().getVmVersion();
        }

        public static SDKMetric getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static SDKMetric parseDelimitedFrom(InputStream r3) throws IOException {
            return (SDKMetric) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKMetric parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<SDKMetric> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdLoadType(long r3) {
            this.adLoadType_ = r3;
        }

        private void setAdSource(String r3) {
            r3.getClass();
            this.adSource_ = r3;
        }

        private void setAdSourceBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.adSource_ = r3.toStringUtf8();
        }

        private void setAdState(String r3) {
            r3.getClass();
            this.adState_ = r3;
        }

        private void setAdStateBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.adState_ = r3.toStringUtf8();
        }

        private void setAdapterAdFormat(String r3) {
            r3.getClass();
            this.adapterAdFormat_ = r3;
        }

        private void setAdapterAdFormatBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.adapterAdFormat_ = r3.toStringUtf8();
        }

        private void setAppState(long r3) {
            this.appState_ = r3;
        }

        private void setConnectionType(String r3) {
            r3.getClass();
            this.connectionType_ = r3;
        }

        private void setConnectionTypeBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.connectionType_ = r3.toStringUtf8();
        }

        private void setConnectionTypeDetail(String r3) {
            r3.getClass();
            this.connectionTypeDetail_ = r3;
        }

        private void setConnectionTypeDetailBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.connectionTypeDetail_ = r3.toStringUtf8();
        }

        private void setCreativeId(String r3) {
            r3.getClass();
            this.creativeId_ = r3;
        }

        private void setCreativeIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.creativeId_ = r3.toStringUtf8();
        }

        private void setEventId(String r3) {
            r3.getClass();
            this.eventId_ = r3;
        }

        private void setEventIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.eventId_ = r3.toStringUtf8();
        }

        private void setExperiments(String r3) {
            r3.getClass();
            this.experiments_ = r3;
        }

        private void setExperimentsBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.experiments_ = r3.toStringUtf8();
        }

        private void setIsAdPodding(boolean r3) {
            this.isAdPodding_ = r3;
        }

        private void setIsAdoEnabled(boolean r3) {
            this.isAdoEnabled_ = r3;
        }

        private void setIsHbPlacement(long r3) {
            this.isHbPlacement_ = r3;
        }

        private void setIsLowDataModeEnabled(boolean r3) {
            this.isLowDataModeEnabled_ = r3;
        }

        private void setIsPartialDownloadEnabled(boolean r3) {
            this.isPartialDownloadEnabled_ = r3;
        }

        private void setIsWebViewPrewarmEnabled(boolean r3) {
            this.isWebViewPrewarmEnabled_ = r3;
        }

        private void setMake(String r3) {
            r3.getClass();
            this.make_ = r3;
        }

        private void setMakeBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.make_ = r3.toStringUtf8();
        }

        private void setMediationName(String r3) {
            r3.getClass();
            this.mediationName_ = r3;
        }

        private void setMediationNameBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.mediationName_ = r3.toStringUtf8();
        }

        private void setMeta(String r3) {
            r3.getClass();
            this.meta_ = r3;
        }

        private void setMetaBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.meta_ = r3.toStringUtf8();
        }

        private void setModel(String r3) {
            r3.getClass();
            this.model_ = r3;
        }

        private void setModelBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.model_ = r3.toStringUtf8();
        }

        private void setOs(String r3) {
            r3.getClass();
            this.os_ = r3;
        }

        private void setOsBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.os_ = r3.toStringUtf8();
        }

        private void setOsVersion(String r3) {
            r3.getClass();
            this.osVersion_ = r3;
        }

        private void setOsVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.osVersion_ = r3.toStringUtf8();
        }

        private void setPlacementReferenceId(String r3) {
            r3.getClass();
            this.placementReferenceId_ = r3;
        }

        private void setPlacementReferenceIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.placementReferenceId_ = r3.toStringUtf8();
        }

        private void setPlacementType(String r3) {
            r3.getClass();
            this.placementType_ = r3;
        }

        private void setPlacementTypeBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.placementType_ = r3.toStringUtf8();
        }

        private void setSessionId(String r3) {
            r3.getClass();
            this.sessionId_ = r3;
        }

        private void setSessionIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.sessionId_ = r3.toStringUtf8();
        }

        private void setType(SDKMetricType r3) {
            this.type_ = r3.getNumber();
        }

        private void setTypeValue(int r3) {
            this.type_ = r3;
        }

        private void setValue(long r3) {
            this.value_ = r3;
        }

        private void setVmVersion(String r3) {
            r3.getClass();
            this.vmVersion_ = r3;
        }

        private void setVmVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.vmVersion_ = r3.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r31, Object r32, Object r33) {
            AnonymousClass1 r3 = null;
            switch(AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[r31.ordinal()]) {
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
            Parser<SDKMetric> r4 = PARSER;
            if (r4 == null) goto L12;
            return r4;
        L12:
            monitor-enter(SDKMetric.class);
            Parser r5 = PARSER;     // Catch: Throwable -> L16
            if (r5 != null) goto L18;
            r5 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r5;     // Catch: Throwable -> L16
        L18:
            monitor-exit(SDKMetric.class);     // Catch: Throwable -> L16
            return r5;
        L16:
            th = move-exception;
            throw th;
        L25:
            SDKMetric r6 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r6, "\u0000\u001c\u0000\u0000\u0001É\u001c\u0000\u0000\u0000\u0001\f\u0002\u0002\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈ\fȈ\rȈ\u000e\u0002\u000fȈ\u0010Ȉ\u0011Ȉ\u0012\u0002\u0013Ȉ\u0014\u0007\u0015\u0007\u0016\u0007\u0017Ȉ\u0018Ȉ\u0019\u0002\u001aȈ\u001b\u0007É\u0007", new Object[]{"type_", "value_", "meta_", "make_", "model_", "os_", "osVersion_", "connectionType_", "connectionTypeDetail_", "placementReferenceId_", "creativeId_", "eventId_", "sessionId_", "isHbPlacement_", "placementType_", "adSource_", "mediationName_", "appState_", "vmVersion_", "isAdoEnabled_", "isPartialDownloadEnabled_", "isAdPodding_", "adState_", "experiments_", "adLoadType_", "adapterAdFormat_", "isWebViewPrewarmEnabled_", "isLowDataModeEnabled_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r3);
        L30:
            return new SDKMetric();
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public long getAdLoadType() {
            return this.adLoadType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getAdSource() {
            return this.adSource_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getAdSourceBytes() {
            return ByteString.copyFromUtf8(this.adSource_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getAdState() {
            return this.adState_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getAdStateBytes() {
            return ByteString.copyFromUtf8(this.adState_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getAdapterAdFormat() {
            return this.adapterAdFormat_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getAdapterAdFormatBytes() {
            return ByteString.copyFromUtf8(this.adapterAdFormat_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public long getAppState() {
            return this.appState_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getConnectionType() {
            return this.connectionType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getConnectionTypeBytes() {
            return ByteString.copyFromUtf8(this.connectionType_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getConnectionTypeDetail() {
            return this.connectionTypeDetail_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getConnectionTypeDetailBytes() {
            return ByteString.copyFromUtf8(this.connectionTypeDetail_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getCreativeId() {
            return this.creativeId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getCreativeIdBytes() {
            return ByteString.copyFromUtf8(this.creativeId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getEventId() {
            return this.eventId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getEventIdBytes() {
            return ByteString.copyFromUtf8(this.eventId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getExperiments() {
            return this.experiments_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getExperimentsBytes() {
            return ByteString.copyFromUtf8(this.experiments_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsAdPodding() {
            return this.isAdPodding_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsAdoEnabled() {
            return this.isAdoEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public long getIsHbPlacement() {
            return this.isHbPlacement_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsLowDataModeEnabled() {
            return this.isLowDataModeEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsPartialDownloadEnabled() {
            return this.isPartialDownloadEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public boolean getIsWebViewPrewarmEnabled() {
            return this.isWebViewPrewarmEnabled_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getMake() {
            return this.make_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getMakeBytes() {
            return ByteString.copyFromUtf8(this.make_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getMediationName() {
            return this.mediationName_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getMediationNameBytes() {
            return ByteString.copyFromUtf8(this.mediationName_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getMeta() {
            return this.meta_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getMetaBytes() {
            return ByteString.copyFromUtf8(this.meta_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getModel() {
            return this.model_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getModelBytes() {
            return ByteString.copyFromUtf8(this.model_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getOs() {
            return this.os_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getOsBytes() {
            return ByteString.copyFromUtf8(this.os_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getOsVersion() {
            return this.osVersion_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getOsVersionBytes() {
            return ByteString.copyFromUtf8(this.osVersion_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getPlacementReferenceId() {
            return this.placementReferenceId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getPlacementReferenceIdBytes() {
            return ByteString.copyFromUtf8(this.placementReferenceId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getPlacementType() {
            return this.placementType_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getPlacementTypeBytes() {
            return ByteString.copyFromUtf8(this.placementType_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getSessionId() {
            return this.sessionId_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getSessionIdBytes() {
            return ByteString.copyFromUtf8(this.sessionId_);
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public SDKMetricType getType() {
            SDKMetricType r3 = SDKMetricType.forNumber(this.type_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return SDKMetricType.UNRECOGNIZED;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public long getValue() {
            return this.value_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public String getVmVersion() {
            return this.vmVersion_;
        }

        @Override // com.vungle.ads.internal.protos.Sdk.SDKMetricOrBuilder
        public ByteString getVmVersionBytes() {
            return ByteString.copyFromUtf8(this.vmVersion_);
        }

        public static Builder newBuilder(SDKMetric r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static SDKMetric parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (SDKMetric) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKMetric parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKMetric parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKMetric parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKMetric parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKMetric parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKMetric parseFrom(InputStream r3) throws IOException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKMetric parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static SDKMetric parseFrom(CodedInputStream r3) throws IOException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static SDKMetric parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (SDKMetric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface SDKMetricOrBuilder extends MessageLiteOrBuilder {
        long getAdLoadType();

        String getAdSource();

        ByteString getAdSourceBytes();

        String getAdState();

        ByteString getAdStateBytes();

        String getAdapterAdFormat();

        ByteString getAdapterAdFormatBytes();

        long getAppState();

        String getConnectionType();

        ByteString getConnectionTypeBytes();

        String getConnectionTypeDetail();

        ByteString getConnectionTypeDetailBytes();

        String getCreativeId();

        ByteString getCreativeIdBytes();

        String getEventId();

        ByteString getEventIdBytes();

        String getExperiments();

        ByteString getExperimentsBytes();

        boolean getIsAdPodding();

        boolean getIsAdoEnabled();

        long getIsHbPlacement();

        boolean getIsLowDataModeEnabled();

        boolean getIsPartialDownloadEnabled();

        boolean getIsWebViewPrewarmEnabled();

        String getMake();

        ByteString getMakeBytes();

        String getMediationName();

        ByteString getMediationNameBytes();

        String getMeta();

        ByteString getMetaBytes();

        String getModel();

        ByteString getModelBytes();

        String getOs();

        ByteString getOsBytes();

        String getOsVersion();

        ByteString getOsVersionBytes();

        String getPlacementReferenceId();

        ByteString getPlacementReferenceIdBytes();

        String getPlacementType();

        ByteString getPlacementTypeBytes();

        String getSessionId();

        ByteString getSessionIdBytes();

        SDKMetric.SDKMetricType getType();

        int getTypeValue();

        long getValue();

        String getVmVersion();

        ByteString getVmVersionBytes();
    }

    private Sdk() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
