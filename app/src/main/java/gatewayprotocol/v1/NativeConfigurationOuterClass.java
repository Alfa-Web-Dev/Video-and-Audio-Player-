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
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class NativeConfigurationOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.NativeConfigurationOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81870a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81870a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81870a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81870a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81870a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81870a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81870a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81870a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class AccelerometerCollectionConfiguration extends GeneratedMessageLite<AccelerometerCollectionConfiguration, Builder> implements AccelerometerCollectionConfigurationOrBuilder {
        private static final AccelerometerCollectionConfiguration DEFAULT_INSTANCE = null;
        public static final int MAX_SAMPLES_FIELD_NUMBER = 2;
        private static volatile Parser<AccelerometerCollectionConfiguration> PARSER = null;
        public static final int SAMPLING_INTERVAL_MS_FIELD_NUMBER = 1;
        private int maxSamples_;
        private int samplingIntervalMs_;

        public static final class Builder extends GeneratedMessageLite.Builder<AccelerometerCollectionConfiguration, Builder> implements AccelerometerCollectionConfigurationOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearMaxSamples() {
                copyOnWrite();
                AccelerometerCollectionConfiguration.access$6300((AccelerometerCollectionConfiguration) this.instance);
                return this;
            }

            public Builder clearSamplingIntervalMs() {
                copyOnWrite();
                AccelerometerCollectionConfiguration.access$6100((AccelerometerCollectionConfiguration) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.AccelerometerCollectionConfigurationOrBuilder
            public int getMaxSamples() {
                return ((AccelerometerCollectionConfiguration) this.instance).getMaxSamples();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.AccelerometerCollectionConfigurationOrBuilder
            public int getSamplingIntervalMs() {
                return ((AccelerometerCollectionConfiguration) this.instance).getSamplingIntervalMs();
            }

            public Builder setMaxSamples(int r3) {
                copyOnWrite();
                AccelerometerCollectionConfiguration.access$6200((AccelerometerCollectionConfiguration) this.instance, r3);
                return this;
            }

            public Builder setSamplingIntervalMs(int r3) {
                copyOnWrite();
                AccelerometerCollectionConfiguration.access$6000((AccelerometerCollectionConfiguration) this.instance, r3);
                return this;
            }

            private Builder() {
                super(AccelerometerCollectionConfiguration.access$5900());
            }
        }

        static {
            AccelerometerCollectionConfiguration r3 = new AccelerometerCollectionConfiguration();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(AccelerometerCollectionConfiguration.class, r3);
        }

        private AccelerometerCollectionConfiguration() {
        }

        static /* synthetic */ AccelerometerCollectionConfiguration access$5900() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$6000(AccelerometerCollectionConfiguration r3, int r4) {
            r3.setSamplingIntervalMs(r4);
        }

        static /* synthetic */ void access$6100(AccelerometerCollectionConfiguration r3) {
            r3.clearSamplingIntervalMs();
        }

        static /* synthetic */ void access$6200(AccelerometerCollectionConfiguration r3, int r4) {
            r3.setMaxSamples(r4);
        }

        static /* synthetic */ void access$6300(AccelerometerCollectionConfiguration r3) {
            r3.clearMaxSamples();
        }

        private void clearMaxSamples() {
            this.maxSamples_ = 0;
        }

        private void clearSamplingIntervalMs() {
            this.samplingIntervalMs_ = 0;
        }

        public static AccelerometerCollectionConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AccelerometerCollectionConfiguration parseDelimitedFrom(InputStream r3) throws IOException {
            return (AccelerometerCollectionConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static AccelerometerCollectionConfiguration parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (AccelerometerCollectionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<AccelerometerCollectionConfiguration> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setMaxSamples(int r3) {
            this.maxSamples_ = r3;
        }

        private void setSamplingIntervalMs(int r3) {
            this.samplingIntervalMs_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81870a[r3.ordinal()]) {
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
            Parser<AccelerometerCollectionConfiguration> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(AccelerometerCollectionConfiguration.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(AccelerometerCollectionConfiguration.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            AccelerometerCollectionConfiguration r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\u0004", new Object[]{"samplingIntervalMs_", "maxSamples_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new AccelerometerCollectionConfiguration();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.AccelerometerCollectionConfigurationOrBuilder
        public int getMaxSamples() {
            return this.maxSamples_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.AccelerometerCollectionConfigurationOrBuilder
        public int getSamplingIntervalMs() {
            return this.samplingIntervalMs_;
        }

        public static Builder newBuilder(AccelerometerCollectionConfiguration r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static AccelerometerCollectionConfiguration parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AccelerometerCollectionConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AccelerometerCollectionConfiguration parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AccelerometerCollectionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AccelerometerCollectionConfiguration parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (AccelerometerCollectionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AccelerometerCollectionConfiguration parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AccelerometerCollectionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AccelerometerCollectionConfiguration parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (AccelerometerCollectionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AccelerometerCollectionConfiguration parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AccelerometerCollectionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AccelerometerCollectionConfiguration parseFrom(InputStream r3) throws IOException {
            return (AccelerometerCollectionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AccelerometerCollectionConfiguration parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AccelerometerCollectionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AccelerometerCollectionConfiguration parseFrom(CodedInputStream r3) throws IOException {
            return (AccelerometerCollectionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AccelerometerCollectionConfiguration parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AccelerometerCollectionConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface AccelerometerCollectionConfigurationOrBuilder extends MessageLiteOrBuilder {
        int getMaxSamples();

        int getSamplingIntervalMs();
    }

    public static final class AdOperationsConfiguration extends GeneratedMessageLite<AdOperationsConfiguration, Builder> implements AdOperationsConfigurationOrBuilder {
        private static final AdOperationsConfiguration DEFAULT_INSTANCE = null;
        public static final int GET_TOKEN_TIMEOUT_MS_FIELD_NUMBER = 3;
        public static final int LOAD_TIMEOUT_MS_FIELD_NUMBER = 1;
        private static volatile Parser<AdOperationsConfiguration> PARSER = null;
        public static final int SHOW_TIMEOUT_MS_FIELD_NUMBER = 2;
        private int getTokenTimeoutMs_;
        private int loadTimeoutMs_;
        private int showTimeoutMs_;

        public static final class Builder extends GeneratedMessageLite.Builder<AdOperationsConfiguration, Builder> implements AdOperationsConfigurationOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearGetTokenTimeoutMs() {
                copyOnWrite();
                AdOperationsConfiguration.access$7100((AdOperationsConfiguration) this.instance);
                return this;
            }

            public Builder clearLoadTimeoutMs() {
                copyOnWrite();
                AdOperationsConfiguration.access$6700((AdOperationsConfiguration) this.instance);
                return this;
            }

            public Builder clearShowTimeoutMs() {
                copyOnWrite();
                AdOperationsConfiguration.access$6900((AdOperationsConfiguration) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.AdOperationsConfigurationOrBuilder
            public int getGetTokenTimeoutMs() {
                return ((AdOperationsConfiguration) this.instance).getGetTokenTimeoutMs();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.AdOperationsConfigurationOrBuilder
            public int getLoadTimeoutMs() {
                return ((AdOperationsConfiguration) this.instance).getLoadTimeoutMs();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.AdOperationsConfigurationOrBuilder
            public int getShowTimeoutMs() {
                return ((AdOperationsConfiguration) this.instance).getShowTimeoutMs();
            }

            public Builder setGetTokenTimeoutMs(int r3) {
                copyOnWrite();
                AdOperationsConfiguration.access$7000((AdOperationsConfiguration) this.instance, r3);
                return this;
            }

            public Builder setLoadTimeoutMs(int r3) {
                copyOnWrite();
                AdOperationsConfiguration.access$6600((AdOperationsConfiguration) this.instance, r3);
                return this;
            }

            public Builder setShowTimeoutMs(int r3) {
                copyOnWrite();
                AdOperationsConfiguration.access$6800((AdOperationsConfiguration) this.instance, r3);
                return this;
            }

            private Builder() {
                super(AdOperationsConfiguration.access$6500());
            }
        }

        static {
            AdOperationsConfiguration r3 = new AdOperationsConfiguration();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(AdOperationsConfiguration.class, r3);
        }

        private AdOperationsConfiguration() {
        }

        static /* synthetic */ AdOperationsConfiguration access$6500() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$6600(AdOperationsConfiguration r3, int r4) {
            r3.setLoadTimeoutMs(r4);
        }

        static /* synthetic */ void access$6700(AdOperationsConfiguration r3) {
            r3.clearLoadTimeoutMs();
        }

        static /* synthetic */ void access$6800(AdOperationsConfiguration r3, int r4) {
            r3.setShowTimeoutMs(r4);
        }

        static /* synthetic */ void access$6900(AdOperationsConfiguration r3) {
            r3.clearShowTimeoutMs();
        }

        static /* synthetic */ void access$7000(AdOperationsConfiguration r3, int r4) {
            r3.setGetTokenTimeoutMs(r4);
        }

        static /* synthetic */ void access$7100(AdOperationsConfiguration r3) {
            r3.clearGetTokenTimeoutMs();
        }

        private void clearGetTokenTimeoutMs() {
            this.getTokenTimeoutMs_ = 0;
        }

        private void clearLoadTimeoutMs() {
            this.loadTimeoutMs_ = 0;
        }

        private void clearShowTimeoutMs() {
            this.showTimeoutMs_ = 0;
        }

        public static AdOperationsConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AdOperationsConfiguration parseDelimitedFrom(InputStream r3) throws IOException {
            return (AdOperationsConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdOperationsConfiguration parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (AdOperationsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<AdOperationsConfiguration> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setGetTokenTimeoutMs(int r3) {
            this.getTokenTimeoutMs_ = r3;
        }

        private void setLoadTimeoutMs(int r3) {
            this.loadTimeoutMs_ = r3;
        }

        private void setShowTimeoutMs(int r3) {
            this.showTimeoutMs_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81870a[r3.ordinal()]) {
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
            Parser<AdOperationsConfiguration> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(AdOperationsConfiguration.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(AdOperationsConfiguration.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            AdOperationsConfiguration r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004", new Object[]{"loadTimeoutMs_", "showTimeoutMs_", "getTokenTimeoutMs_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new AdOperationsConfiguration();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.AdOperationsConfigurationOrBuilder
        public int getGetTokenTimeoutMs() {
            return this.getTokenTimeoutMs_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.AdOperationsConfigurationOrBuilder
        public int getLoadTimeoutMs() {
            return this.loadTimeoutMs_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.AdOperationsConfigurationOrBuilder
        public int getShowTimeoutMs() {
            return this.showTimeoutMs_;
        }

        public static Builder newBuilder(AdOperationsConfiguration r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static AdOperationsConfiguration parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdOperationsConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdOperationsConfiguration parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdOperationsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdOperationsConfiguration parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (AdOperationsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdOperationsConfiguration parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdOperationsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdOperationsConfiguration parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (AdOperationsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdOperationsConfiguration parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AdOperationsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdOperationsConfiguration parseFrom(InputStream r3) throws IOException {
            return (AdOperationsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdOperationsConfiguration parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdOperationsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AdOperationsConfiguration parseFrom(CodedInputStream r3) throws IOException {
            return (AdOperationsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AdOperationsConfiguration parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AdOperationsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface AdOperationsConfigurationOrBuilder extends MessageLiteOrBuilder {
        int getGetTokenTimeoutMs();

        int getLoadTimeoutMs();

        int getShowTimeoutMs();
    }

    public static final class CachedAssetsConfiguration extends GeneratedMessageLite<CachedAssetsConfiguration, Builder> implements CachedAssetsConfigurationOrBuilder {
        private static final CachedAssetsConfiguration DEFAULT_INSTANCE = null;
        public static final int MAX_CACHED_ASSET_AGE_MS_FIELD_NUMBER = 1;
        public static final int MAX_CACHED_ASSET_SIZE_MB_FIELD_NUMBER = 2;
        private static volatile Parser<CachedAssetsConfiguration> PARSER;
        private long maxCachedAssetAgeMs_;
        private int maxCachedAssetSizeMb_;

        public static final class Builder extends GeneratedMessageLite.Builder<CachedAssetsConfiguration, Builder> implements CachedAssetsConfigurationOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearMaxCachedAssetAgeMs() {
                copyOnWrite();
                CachedAssetsConfiguration.access$7500((CachedAssetsConfiguration) this.instance);
                return this;
            }

            public Builder clearMaxCachedAssetSizeMb() {
                copyOnWrite();
                CachedAssetsConfiguration.access$7700((CachedAssetsConfiguration) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.CachedAssetsConfigurationOrBuilder
            public long getMaxCachedAssetAgeMs() {
                return ((CachedAssetsConfiguration) this.instance).getMaxCachedAssetAgeMs();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.CachedAssetsConfigurationOrBuilder
            public int getMaxCachedAssetSizeMb() {
                return ((CachedAssetsConfiguration) this.instance).getMaxCachedAssetSizeMb();
            }

            public Builder setMaxCachedAssetAgeMs(long r3) {
                copyOnWrite();
                CachedAssetsConfiguration.access$7400((CachedAssetsConfiguration) this.instance, r3);
                return this;
            }

            public Builder setMaxCachedAssetSizeMb(int r3) {
                copyOnWrite();
                CachedAssetsConfiguration.access$7600((CachedAssetsConfiguration) this.instance, r3);
                return this;
            }

            private Builder() {
                super(CachedAssetsConfiguration.access$7300());
            }
        }

        static {
            CachedAssetsConfiguration r3 = new CachedAssetsConfiguration();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(CachedAssetsConfiguration.class, r3);
        }

        private CachedAssetsConfiguration() {
        }

        static /* synthetic */ CachedAssetsConfiguration access$7300() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$7400(CachedAssetsConfiguration r3, long r4) {
            r3.setMaxCachedAssetAgeMs(r4);
        }

        static /* synthetic */ void access$7500(CachedAssetsConfiguration r3) {
            r3.clearMaxCachedAssetAgeMs();
        }

        static /* synthetic */ void access$7600(CachedAssetsConfiguration r3, int r4) {
            r3.setMaxCachedAssetSizeMb(r4);
        }

        static /* synthetic */ void access$7700(CachedAssetsConfiguration r3) {
            r3.clearMaxCachedAssetSizeMb();
        }

        private void clearMaxCachedAssetAgeMs() {
            this.maxCachedAssetAgeMs_ = 0;
        }

        private void clearMaxCachedAssetSizeMb() {
            this.maxCachedAssetSizeMb_ = 0;
        }

        public static CachedAssetsConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static CachedAssetsConfiguration parseDelimitedFrom(InputStream r3) throws IOException {
            return (CachedAssetsConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static CachedAssetsConfiguration parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (CachedAssetsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<CachedAssetsConfiguration> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setMaxCachedAssetAgeMs(long r3) {
            this.maxCachedAssetAgeMs_ = r3;
        }

        private void setMaxCachedAssetSizeMb(int r3) {
            this.maxCachedAssetSizeMb_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81870a[r3.ordinal()]) {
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
            Parser<CachedAssetsConfiguration> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(CachedAssetsConfiguration.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(CachedAssetsConfiguration.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            CachedAssetsConfiguration r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"maxCachedAssetAgeMs_", "maxCachedAssetSizeMb_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new CachedAssetsConfiguration();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.CachedAssetsConfigurationOrBuilder
        public long getMaxCachedAssetAgeMs() {
            return this.maxCachedAssetAgeMs_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.CachedAssetsConfigurationOrBuilder
        public int getMaxCachedAssetSizeMb() {
            return this.maxCachedAssetSizeMb_;
        }

        public static Builder newBuilder(CachedAssetsConfiguration r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static CachedAssetsConfiguration parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (CachedAssetsConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static CachedAssetsConfiguration parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (CachedAssetsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static CachedAssetsConfiguration parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (CachedAssetsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static CachedAssetsConfiguration parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (CachedAssetsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static CachedAssetsConfiguration parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (CachedAssetsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static CachedAssetsConfiguration parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (CachedAssetsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static CachedAssetsConfiguration parseFrom(InputStream r3) throws IOException {
            return (CachedAssetsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static CachedAssetsConfiguration parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (CachedAssetsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static CachedAssetsConfiguration parseFrom(CodedInputStream r3) throws IOException {
            return (CachedAssetsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static CachedAssetsConfiguration parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (CachedAssetsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface CachedAssetsConfigurationOrBuilder extends MessageLiteOrBuilder {
        long getMaxCachedAssetAgeMs();

        int getMaxCachedAssetSizeMb();
    }

    public static final class DebugSettings extends GeneratedMessageLite<DebugSettings, Builder> implements DebugSettingsOrBuilder {
        public static final int CLEAN_CACHE_FIELD_NUMBER = 3;
        private static final DebugSettings DEFAULT_INSTANCE = null;
        public static final int ENABLE_TRACING_FIELD_NUMBER = 2;
        private static volatile Parser<DebugSettings> PARSER = null;
        public static final int WEBVIEW_INSPECTABLE_FIELD_NUMBER = 1;
        private boolean cleanCache_;
        private boolean enableTracing_;
        private boolean webviewInspectable_;

        public static final class Builder extends GeneratedMessageLite.Builder<DebugSettings, Builder> implements DebugSettingsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearCleanCache() {
                copyOnWrite();
                DebugSettings.access$21900((DebugSettings) this.instance);
                return this;
            }

            public Builder clearEnableTracing() {
                copyOnWrite();
                DebugSettings.access$21700((DebugSettings) this.instance);
                return this;
            }

            public Builder clearWebviewInspectable() {
                copyOnWrite();
                DebugSettings.access$21500((DebugSettings) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DebugSettingsOrBuilder
            public boolean getCleanCache() {
                return ((DebugSettings) this.instance).getCleanCache();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DebugSettingsOrBuilder
            public boolean getEnableTracing() {
                return ((DebugSettings) this.instance).getEnableTracing();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DebugSettingsOrBuilder
            public boolean getWebviewInspectable() {
                return ((DebugSettings) this.instance).getWebviewInspectable();
            }

            public Builder setCleanCache(boolean r3) {
                copyOnWrite();
                DebugSettings.access$21800((DebugSettings) this.instance, r3);
                return this;
            }

            public Builder setEnableTracing(boolean r3) {
                copyOnWrite();
                DebugSettings.access$21600((DebugSettings) this.instance, r3);
                return this;
            }

            public Builder setWebviewInspectable(boolean r3) {
                copyOnWrite();
                DebugSettings.access$21400((DebugSettings) this.instance, r3);
                return this;
            }

            private Builder() {
                super(DebugSettings.access$21300());
            }
        }

        static {
            DebugSettings r3 = new DebugSettings();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(DebugSettings.class, r3);
        }

        private DebugSettings() {
        }

        static /* synthetic */ DebugSettings access$21300() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$21400(DebugSettings r3, boolean r4) {
            r3.setWebviewInspectable(r4);
        }

        static /* synthetic */ void access$21500(DebugSettings r3) {
            r3.clearWebviewInspectable();
        }

        static /* synthetic */ void access$21600(DebugSettings r3, boolean r4) {
            r3.setEnableTracing(r4);
        }

        static /* synthetic */ void access$21700(DebugSettings r3) {
            r3.clearEnableTracing();
        }

        static /* synthetic */ void access$21800(DebugSettings r3, boolean r4) {
            r3.setCleanCache(r4);
        }

        static /* synthetic */ void access$21900(DebugSettings r3) {
            r3.clearCleanCache();
        }

        private void clearCleanCache() {
            this.cleanCache_ = false;
        }

        private void clearEnableTracing() {
            this.enableTracing_ = false;
        }

        private void clearWebviewInspectable() {
            this.webviewInspectable_ = false;
        }

        public static DebugSettings getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DebugSettings parseDelimitedFrom(InputStream r3) throws IOException {
            return (DebugSettings) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static DebugSettings parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (DebugSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<DebugSettings> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setCleanCache(boolean r3) {
            this.cleanCache_ = r3;
        }

        private void setEnableTracing(boolean r3) {
            this.enableTracing_ = r3;
        }

        private void setWebviewInspectable(boolean r3) {
            this.webviewInspectable_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81870a[r3.ordinal()]) {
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
            Parser<DebugSettings> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(DebugSettings.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(DebugSettings.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            DebugSettings r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007", new Object[]{"webviewInspectable_", "enableTracing_", "cleanCache_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new DebugSettings();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DebugSettingsOrBuilder
        public boolean getCleanCache() {
            return this.cleanCache_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DebugSettingsOrBuilder
        public boolean getEnableTracing() {
            return this.enableTracing_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DebugSettingsOrBuilder
        public boolean getWebviewInspectable() {
            return this.webviewInspectable_;
        }

        public static Builder newBuilder(DebugSettings r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static DebugSettings parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DebugSettings) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DebugSettings parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DebugSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DebugSettings parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (DebugSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DebugSettings parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DebugSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DebugSettings parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (DebugSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DebugSettings parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DebugSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DebugSettings parseFrom(InputStream r3) throws IOException {
            return (DebugSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DebugSettings parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DebugSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DebugSettings parseFrom(CodedInputStream r3) throws IOException {
            return (DebugSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DebugSettings parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DebugSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface DebugSettingsOrBuilder extends MessageLiteOrBuilder {
        boolean getCleanCache();

        boolean getEnableTracing();

        boolean getWebviewInspectable();
    }

    public static final class DiagnosticEventsConfiguration extends GeneratedMessageLite<DiagnosticEventsConfiguration, Builder> implements DiagnosticEventsConfigurationOrBuilder {
        public static final int ALLOWED_EVENTS_FIELD_NUMBER = 6;
        public static final int BLOCKED_EVENTS_FIELD_NUMBER = 7;
        private static final DiagnosticEventsConfiguration DEFAULT_INSTANCE = null;
        public static final int ENABLED_FIELD_NUMBER = 1;
        public static final int MAX_BATCH_INTERVAL_MS_FIELD_NUMBER = 3;
        public static final int MAX_BATCH_SIZE_FIELD_NUMBER = 2;
        private static volatile Parser<DiagnosticEventsConfiguration> PARSER = null;
        public static final int SEVERITY_FIELD_NUMBER = 5;
        public static final int TTM_ENABLED_FIELD_NUMBER = 4;
        private static final Internal.ListAdapter.Converter<Integer, DiagnosticEventRequestOuterClass.DiagnosticEventType> allowedEvents_converter_ = null;
        private static final Internal.ListAdapter.Converter<Integer, DiagnosticEventRequestOuterClass.DiagnosticEventType> blockedEvents_converter_ = null;
        private int allowedEventsMemoizedSerializedSize;
        private Internal.IntList allowedEvents_;
        private int blockedEventsMemoizedSerializedSize;
        private Internal.IntList blockedEvents_;
        private boolean enabled_;
        private int maxBatchIntervalMs_;
        private int maxBatchSize_;
        private int severity_;
        private boolean ttmEnabled_;

        public static final class Builder extends GeneratedMessageLite.Builder<DiagnosticEventsConfiguration, Builder> implements DiagnosticEventsConfigurationOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder addAllAllowedEvents(Iterable<? extends DiagnosticEventRequestOuterClass.DiagnosticEventType> r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$4600((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            public Builder addAllAllowedEventsValue(Iterable<Integer> r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$5000((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            public Builder addAllBlockedEvents(Iterable<? extends DiagnosticEventRequestOuterClass.DiagnosticEventType> r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$5300((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            public Builder addAllBlockedEventsValue(Iterable<Integer> r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$5700((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            public Builder addAllowedEvents(DiagnosticEventRequestOuterClass.DiagnosticEventType r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$4500((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            public Builder addAllowedEventsValue(int r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$4900((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            public Builder addBlockedEvents(DiagnosticEventRequestOuterClass.DiagnosticEventType r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$5200((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            public Builder addBlockedEventsValue(int r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$5600((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            public Builder clearAllowedEvents() {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$4700((DiagnosticEventsConfiguration) this.instance);
                return this;
            }

            public Builder clearBlockedEvents() {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$5400((DiagnosticEventsConfiguration) this.instance);
                return this;
            }

            public Builder clearEnabled() {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$3400((DiagnosticEventsConfiguration) this.instance);
                return this;
            }

            public Builder clearMaxBatchIntervalMs() {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$3800((DiagnosticEventsConfiguration) this.instance);
                return this;
            }

            public Builder clearMaxBatchSize() {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$3600((DiagnosticEventsConfiguration) this.instance);
                return this;
            }

            public Builder clearSeverity() {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$4300((DiagnosticEventsConfiguration) this.instance);
                return this;
            }

            public Builder clearTtmEnabled() {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$4000((DiagnosticEventsConfiguration) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public DiagnosticEventRequestOuterClass.DiagnosticEventType getAllowedEvents(int r3) {
                return ((DiagnosticEventsConfiguration) this.instance).getAllowedEvents(r3);
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public int getAllowedEventsCount() {
                return ((DiagnosticEventsConfiguration) this.instance).getAllowedEventsCount();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public List<DiagnosticEventRequestOuterClass.DiagnosticEventType> getAllowedEventsList() {
                return ((DiagnosticEventsConfiguration) this.instance).getAllowedEventsList();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public int getAllowedEventsValue(int r3) {
                return ((DiagnosticEventsConfiguration) this.instance).getAllowedEventsValue(r3);
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public List<Integer> getAllowedEventsValueList() {
                return Collections.unmodifiableList(((DiagnosticEventsConfiguration) this.instance).getAllowedEventsValueList());
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public DiagnosticEventRequestOuterClass.DiagnosticEventType getBlockedEvents(int r3) {
                return ((DiagnosticEventsConfiguration) this.instance).getBlockedEvents(r3);
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public int getBlockedEventsCount() {
                return ((DiagnosticEventsConfiguration) this.instance).getBlockedEventsCount();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public List<DiagnosticEventRequestOuterClass.DiagnosticEventType> getBlockedEventsList() {
                return ((DiagnosticEventsConfiguration) this.instance).getBlockedEventsList();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public int getBlockedEventsValue(int r3) {
                return ((DiagnosticEventsConfiguration) this.instance).getBlockedEventsValue(r3);
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public List<Integer> getBlockedEventsValueList() {
                return Collections.unmodifiableList(((DiagnosticEventsConfiguration) this.instance).getBlockedEventsValueList());
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public boolean getEnabled() {
                return ((DiagnosticEventsConfiguration) this.instance).getEnabled();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public int getMaxBatchIntervalMs() {
                return ((DiagnosticEventsConfiguration) this.instance).getMaxBatchIntervalMs();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public int getMaxBatchSize() {
                return ((DiagnosticEventsConfiguration) this.instance).getMaxBatchSize();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public DiagnosticEventRequestOuterClass.DiagnosticEventsSeverity getSeverity() {
                return ((DiagnosticEventsConfiguration) this.instance).getSeverity();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public int getSeverityValue() {
                return ((DiagnosticEventsConfiguration) this.instance).getSeverityValue();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
            public boolean getTtmEnabled() {
                return ((DiagnosticEventsConfiguration) this.instance).getTtmEnabled();
            }

            public Builder setAllowedEvents(int r3, DiagnosticEventRequestOuterClass.DiagnosticEventType r4) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$4400((DiagnosticEventsConfiguration) this.instance, r3, r4);
                return this;
            }

            public Builder setAllowedEventsValue(int r3, int r4) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$4800((DiagnosticEventsConfiguration) this.instance, r3, r4);
                return this;
            }

            public Builder setBlockedEvents(int r3, DiagnosticEventRequestOuterClass.DiagnosticEventType r4) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$5100((DiagnosticEventsConfiguration) this.instance, r3, r4);
                return this;
            }

            public Builder setBlockedEventsValue(int r3, int r4) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$5500((DiagnosticEventsConfiguration) this.instance, r3, r4);
                return this;
            }

            public Builder setEnabled(boolean r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$3300((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            public Builder setMaxBatchIntervalMs(int r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$3700((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            public Builder setMaxBatchSize(int r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$3500((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            public Builder setSeverity(DiagnosticEventRequestOuterClass.DiagnosticEventsSeverity r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$4200((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            public Builder setSeverityValue(int r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$4100((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            public Builder setTtmEnabled(boolean r3) {
                copyOnWrite();
                DiagnosticEventsConfiguration.access$3900((DiagnosticEventsConfiguration) this.instance, r3);
                return this;
            }

            private Builder() {
                super(DiagnosticEventsConfiguration.access$3200());
            }
        }

        static {
            allowedEvents_converter_ = new AnonymousClass1();
            blockedEvents_converter_ = new AnonymousClass2();
            DiagnosticEventsConfiguration r3 = new DiagnosticEventsConfiguration();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(DiagnosticEventsConfiguration.class, r3);
        }

        private DiagnosticEventsConfiguration() {
            this.allowedEvents_ = GeneratedMessageLite.emptyIntList();
            this.blockedEvents_ = GeneratedMessageLite.emptyIntList();
        }

        static /* synthetic */ DiagnosticEventsConfiguration access$3200() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$3300(DiagnosticEventsConfiguration r3, boolean r4) {
            r3.setEnabled(r4);
        }

        static /* synthetic */ void access$3400(DiagnosticEventsConfiguration r3) {
            r3.clearEnabled();
        }

        static /* synthetic */ void access$3500(DiagnosticEventsConfiguration r3, int r4) {
            r3.setMaxBatchSize(r4);
        }

        static /* synthetic */ void access$3600(DiagnosticEventsConfiguration r3) {
            r3.clearMaxBatchSize();
        }

        static /* synthetic */ void access$3700(DiagnosticEventsConfiguration r3, int r4) {
            r3.setMaxBatchIntervalMs(r4);
        }

        static /* synthetic */ void access$3800(DiagnosticEventsConfiguration r3) {
            r3.clearMaxBatchIntervalMs();
        }

        static /* synthetic */ void access$3900(DiagnosticEventsConfiguration r3, boolean r4) {
            r3.setTtmEnabled(r4);
        }

        static /* synthetic */ void access$4000(DiagnosticEventsConfiguration r3) {
            r3.clearTtmEnabled();
        }

        static /* synthetic */ void access$4100(DiagnosticEventsConfiguration r3, int r4) {
            r3.setSeverityValue(r4);
        }

        static /* synthetic */ void access$4200(DiagnosticEventsConfiguration r3, DiagnosticEventRequestOuterClass.DiagnosticEventsSeverity r4) {
            r3.setSeverity(r4);
        }

        static /* synthetic */ void access$4300(DiagnosticEventsConfiguration r3) {
            r3.clearSeverity();
        }

        static /* synthetic */ void access$4400(DiagnosticEventsConfiguration r3, int r4, DiagnosticEventRequestOuterClass.DiagnosticEventType r5) {
            r3.setAllowedEvents(r4, r5);
        }

        static /* synthetic */ void access$4500(DiagnosticEventsConfiguration r3, DiagnosticEventRequestOuterClass.DiagnosticEventType r4) {
            r3.addAllowedEvents(r4);
        }

        static /* synthetic */ void access$4600(DiagnosticEventsConfiguration r3, Iterable r4) {
            r3.addAllAllowedEvents(r4);
        }

        static /* synthetic */ void access$4700(DiagnosticEventsConfiguration r3) {
            r3.clearAllowedEvents();
        }

        static /* synthetic */ void access$4800(DiagnosticEventsConfiguration r3, int r4, int r5) {
            r3.setAllowedEventsValue(r4, r5);
        }

        static /* synthetic */ void access$4900(DiagnosticEventsConfiguration r3, int r4) {
            r3.addAllowedEventsValue(r4);
        }

        static /* synthetic */ void access$5000(DiagnosticEventsConfiguration r3, Iterable r4) {
            r3.addAllAllowedEventsValue(r4);
        }

        static /* synthetic */ void access$5100(DiagnosticEventsConfiguration r3, int r4, DiagnosticEventRequestOuterClass.DiagnosticEventType r5) {
            r3.setBlockedEvents(r4, r5);
        }

        static /* synthetic */ void access$5200(DiagnosticEventsConfiguration r3, DiagnosticEventRequestOuterClass.DiagnosticEventType r4) {
            r3.addBlockedEvents(r4);
        }

        static /* synthetic */ void access$5300(DiagnosticEventsConfiguration r3, Iterable r4) {
            r3.addAllBlockedEvents(r4);
        }

        static /* synthetic */ void access$5400(DiagnosticEventsConfiguration r3) {
            r3.clearBlockedEvents();
        }

        static /* synthetic */ void access$5500(DiagnosticEventsConfiguration r3, int r4, int r5) {
            r3.setBlockedEventsValue(r4, r5);
        }

        static /* synthetic */ void access$5600(DiagnosticEventsConfiguration r3, int r4) {
            r3.addBlockedEventsValue(r4);
        }

        static /* synthetic */ void access$5700(DiagnosticEventsConfiguration r3, Iterable r4) {
            r3.addAllBlockedEventsValue(r4);
        }

        private void addAllAllowedEvents(Iterable<? extends DiagnosticEventRequestOuterClass.DiagnosticEventType> r3) {
            ensureAllowedEventsIsMutable();
            Iterator<? extends DiagnosticEventRequestOuterClass.DiagnosticEventType> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            DiagnosticEventRequestOuterClass.DiagnosticEventType r5 = r4.next();
            this.allowedEvents_.addInt(r5.getNumber());
            goto L4
        }

        private void addAllAllowedEventsValue(Iterable<Integer> r3) {
            ensureAllowedEventsIsMutable();
            Iterator<Integer> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            int r5 = r4.next().intValue();
            this.allowedEvents_.addInt(r5);
            goto L4
        }

        private void addAllBlockedEvents(Iterable<? extends DiagnosticEventRequestOuterClass.DiagnosticEventType> r3) {
            ensureBlockedEventsIsMutable();
            Iterator<? extends DiagnosticEventRequestOuterClass.DiagnosticEventType> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            DiagnosticEventRequestOuterClass.DiagnosticEventType r5 = r4.next();
            this.blockedEvents_.addInt(r5.getNumber());
            goto L4
        }

        private void addAllBlockedEventsValue(Iterable<Integer> r3) {
            ensureBlockedEventsIsMutable();
            Iterator<Integer> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            int r5 = r4.next().intValue();
            this.blockedEvents_.addInt(r5);
            goto L4
        }

        private void addAllowedEvents(DiagnosticEventRequestOuterClass.DiagnosticEventType r3) {
            r3.getClass();
            ensureAllowedEventsIsMutable();
            this.allowedEvents_.addInt(r3.getNumber());
        }

        private void addAllowedEventsValue(int r3) {
            ensureAllowedEventsIsMutable();
            this.allowedEvents_.addInt(r3);
        }

        private void addBlockedEvents(DiagnosticEventRequestOuterClass.DiagnosticEventType r3) {
            r3.getClass();
            ensureBlockedEventsIsMutable();
            this.blockedEvents_.addInt(r3.getNumber());
        }

        private void addBlockedEventsValue(int r3) {
            ensureBlockedEventsIsMutable();
            this.blockedEvents_.addInt(r3);
        }

        private void clearAllowedEvents() {
            this.allowedEvents_ = GeneratedMessageLite.emptyIntList();
        }

        private void clearBlockedEvents() {
            this.blockedEvents_ = GeneratedMessageLite.emptyIntList();
        }

        private void clearEnabled() {
            this.enabled_ = false;
        }

        private void clearMaxBatchIntervalMs() {
            this.maxBatchIntervalMs_ = 0;
        }

        private void clearMaxBatchSize() {
            this.maxBatchSize_ = 0;
        }

        private void clearSeverity() {
            this.severity_ = 0;
        }

        private void clearTtmEnabled() {
            this.ttmEnabled_ = false;
        }

        private void ensureAllowedEventsIsMutable() {
            Internal.IntList r3 = this.allowedEvents_;
            if (r3.isModifiable() == true) goto L6;
            this.allowedEvents_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        private void ensureBlockedEventsIsMutable() {
            Internal.IntList r3 = this.blockedEvents_;
            if (r3.isModifiable() == true) goto L6;
            this.blockedEvents_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        public static DiagnosticEventsConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DiagnosticEventsConfiguration parseDelimitedFrom(InputStream r3) throws IOException {
            return (DiagnosticEventsConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static DiagnosticEventsConfiguration parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (DiagnosticEventsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<DiagnosticEventsConfiguration> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAllowedEvents(int r3, DiagnosticEventRequestOuterClass.DiagnosticEventType r4) {
            r4.getClass();
            ensureAllowedEventsIsMutable();
            this.allowedEvents_.setInt(r3, r4.getNumber());
        }

        private void setAllowedEventsValue(int r3, int r4) {
            ensureAllowedEventsIsMutable();
            this.allowedEvents_.setInt(r3, r4);
        }

        private void setBlockedEvents(int r3, DiagnosticEventRequestOuterClass.DiagnosticEventType r4) {
            r4.getClass();
            ensureBlockedEventsIsMutable();
            this.blockedEvents_.setInt(r3, r4.getNumber());
        }

        private void setBlockedEventsValue(int r3, int r4) {
            ensureBlockedEventsIsMutable();
            this.blockedEvents_.setInt(r3, r4);
        }

        private void setEnabled(boolean r3) {
            this.enabled_ = r3;
        }

        private void setMaxBatchIntervalMs(int r3) {
            this.maxBatchIntervalMs_ = r3;
        }

        private void setMaxBatchSize(int r3) {
            this.maxBatchSize_ = r3;
        }

        private void setSeverity(DiagnosticEventRequestOuterClass.DiagnosticEventsSeverity r3) {
            this.severity_ = r3.getNumber();
        }

        private void setSeverityValue(int r3) {
            this.severity_ = r3;
        }

        private void setTtmEnabled(boolean r3) {
            this.ttmEnabled_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r8, Object r9, Object r10) {
            AnonymousClass1 r11 = null;
            switch(AnonymousClass1.f81870a[r8.ordinal()]) {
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
            Parser<DiagnosticEventsConfiguration> r12 = PARSER;
            if (r12 == null) goto L12;
            return r12;
        L12:
            monitor-enter(DiagnosticEventsConfiguration.class);
            Parser r13 = PARSER;     // Catch: Throwable -> L16
            if (r13 != null) goto L18;
            r13 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r13;     // Catch: Throwable -> L16
        L18:
            monitor-exit(DiagnosticEventsConfiguration.class);     // Catch: Throwable -> L16
            return r13;
        L16:
            th = move-exception;
            throw th;
        L25:
            DiagnosticEventsConfiguration r14 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r14, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0002\u0000\u0001\u0007\u0002\u0004\u0003\u0004\u0004\u0007\u0005\f\u0006,\u0007,", new Object[]{"enabled_", "maxBatchSize_", "maxBatchIntervalMs_", "ttmEnabled_", "severity_", "allowedEvents_", "blockedEvents_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r11);
        L30:
            return new DiagnosticEventsConfiguration();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public DiagnosticEventRequestOuterClass.DiagnosticEventType getAllowedEvents(int r3) {
            DiagnosticEventRequestOuterClass.DiagnosticEventType r4 = DiagnosticEventRequestOuterClass.DiagnosticEventType.forNumber(this.allowedEvents_.getInt(r3));
            if (r4 == null) goto L5;
            return r4;
        L5:
            return DiagnosticEventRequestOuterClass.DiagnosticEventType.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public int getAllowedEventsCount() {
            return this.allowedEvents_.size();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public List<DiagnosticEventRequestOuterClass.DiagnosticEventType> getAllowedEventsList() {
            return new Internal.ListAdapter(this.allowedEvents_, allowedEvents_converter_);
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public int getAllowedEventsValue(int r3) {
            return this.allowedEvents_.getInt(r3);
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public List<Integer> getAllowedEventsValueList() {
            return this.allowedEvents_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public DiagnosticEventRequestOuterClass.DiagnosticEventType getBlockedEvents(int r3) {
            DiagnosticEventRequestOuterClass.DiagnosticEventType r4 = DiagnosticEventRequestOuterClass.DiagnosticEventType.forNumber(this.blockedEvents_.getInt(r3));
            if (r4 == null) goto L5;
            return r4;
        L5:
            return DiagnosticEventRequestOuterClass.DiagnosticEventType.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public int getBlockedEventsCount() {
            return this.blockedEvents_.size();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public List<DiagnosticEventRequestOuterClass.DiagnosticEventType> getBlockedEventsList() {
            return new Internal.ListAdapter(this.blockedEvents_, blockedEvents_converter_);
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public int getBlockedEventsValue(int r3) {
            return this.blockedEvents_.getInt(r3);
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public List<Integer> getBlockedEventsValueList() {
            return this.blockedEvents_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public boolean getEnabled() {
            return this.enabled_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public int getMaxBatchIntervalMs() {
            return this.maxBatchIntervalMs_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public int getMaxBatchSize() {
            return this.maxBatchSize_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public DiagnosticEventRequestOuterClass.DiagnosticEventsSeverity getSeverity() {
            DiagnosticEventRequestOuterClass.DiagnosticEventsSeverity r3 = DiagnosticEventRequestOuterClass.DiagnosticEventsSeverity.forNumber(this.severity_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return DiagnosticEventRequestOuterClass.DiagnosticEventsSeverity.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public int getSeverityValue() {
            return this.severity_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.DiagnosticEventsConfigurationOrBuilder
        public boolean getTtmEnabled() {
            return this.ttmEnabled_;
        }

        public static Builder newBuilder(DiagnosticEventsConfiguration r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static DiagnosticEventsConfiguration parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DiagnosticEventsConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DiagnosticEventsConfiguration parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DiagnosticEventsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DiagnosticEventsConfiguration parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (DiagnosticEventsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DiagnosticEventsConfiguration parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DiagnosticEventsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DiagnosticEventsConfiguration parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (DiagnosticEventsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DiagnosticEventsConfiguration parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DiagnosticEventsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DiagnosticEventsConfiguration parseFrom(InputStream r3) throws IOException {
            return (DiagnosticEventsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DiagnosticEventsConfiguration parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DiagnosticEventsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DiagnosticEventsConfiguration parseFrom(CodedInputStream r3) throws IOException {
            return (DiagnosticEventsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DiagnosticEventsConfiguration parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DiagnosticEventsConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface DiagnosticEventsConfigurationOrBuilder extends MessageLiteOrBuilder {
        DiagnosticEventRequestOuterClass.DiagnosticEventType getAllowedEvents(int r3);

        int getAllowedEventsCount();

        List<DiagnosticEventRequestOuterClass.DiagnosticEventType> getAllowedEventsList();

        int getAllowedEventsValue(int r3);

        List<Integer> getAllowedEventsValueList();

        DiagnosticEventRequestOuterClass.DiagnosticEventType getBlockedEvents(int r3);

        int getBlockedEventsCount();

        List<DiagnosticEventRequestOuterClass.DiagnosticEventType> getBlockedEventsList();

        int getBlockedEventsValue(int r3);

        List<Integer> getBlockedEventsValueList();

        boolean getEnabled();

        int getMaxBatchIntervalMs();

        int getMaxBatchSize();

        DiagnosticEventRequestOuterClass.DiagnosticEventsSeverity getSeverity();

        int getSeverityValue();

        boolean getTtmEnabled();
    }

    public static final class FeatureFlags extends GeneratedMessageLite<FeatureFlags, Builder> implements FeatureFlagsOrBuilder {
        public static final int APP_SHEET_BUG_CHECK_ENABLED_FIELD_NUMBER = 4;
        public static final int BOLD_SDK_NEXT_SESSION_ENABLED_FIELD_NUMBER = 3;
        public static final int COLLECT_ACCELEROMETER_FIELD_NUMBER = 22;
        public static final int COLLECT_GOOGLE_APP_ID_FIELD_NUMBER = 18;
        public static final int COLLECT_ILR_DATA_FIELD_NUMBER = 8;
        public static final int COLLECT_LIFECYCLE_EVENTS_FIELD_NUMBER = 15;
        private static final FeatureFlags DEFAULT_INSTANCE = null;
        public static final int DISABLE_CUSTOM_SCHEME_FIELD_NUMBER = 10;
        public static final int DISABLE_GRID_COLLECTION_FIELD_NUMBER = 9;
        public static final int ENABLE_COHERENCE_LIBRARY_FIELD_NUMBER = 19;
        public static final int ENSURE_CACHE_FOLDER_EXISTENCES_FIELD_NUMBER = 13;
        public static final int FULLSCREEN_NAV_BAR_MODE_FIELD_NUMBER = 20;
        public static final int MEASURE_BRIDGE_PERFORMANCE_FIELD_NUMBER = 24;
        public static final int NATIVE_START_MODE_FIELD_NUMBER = 16;
        public static final int OPENGL_GPU_ENABLED_FIELD_NUMBER = 1;
        public static final int OPPORTUNITY_ID_PLACEMENT_VALIDATION_FIELD_NUMBER = 2;
        private static volatile Parser<FeatureFlags> PARSER = null;
        public static final int PRE_SHOW_WEBVIEW_STRATEGY_FIELD_NUMBER = 25;
        public static final int RECOVER_TERMINATED_WEBVIEWS_FIELD_NUMBER = 5;
        public static final int RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER = 28;
        public static final int SHOULD_ALLOW_FETCH_TO_ACCESS_CACHE_FIELD_NUMBER = 23;
        public static final int SHOULD_HANDLE_WEBVIEW_CACHING_FIELD_NUMBER = 6;
        public static final int SHOULD_INIT_ADQ_WITH_GAME_ID_FIELD_NUMBER = 21;
        public static final int SHOULD_SEND_IAP_HISTORY_FIELD_NUMBER = 7;
        public static final int USE_CURRENT_ACTIVITY_FOR_SHOW_FIELD_NUMBER = 27;
        public static final int USE_FILES_DIR_FIELD_NUMBER = 11;
        public static final int USE_OPTIMISTIC_WEBVIEW_CACHE_FIELD_NUMBER = 17;
        public static final int USE_TRY_CATCH_IN_DOWNLOAD_QUEUE_FIELD_NUMBER = 12;
        public static final int WEBVIEW_LESS_LOAD_PARALLEL_ACTIVITY_LAUNCH_FIELD_NUMBER = 14;
        public static final int WEBVIEW_POOL_SIZE_FIELD_NUMBER = 26;
        private boolean appSheetBugCheckEnabled_;
        private boolean boldSdkNextSessionEnabled_;
        private boolean collectAccelerometer_;
        private boolean collectGoogleAppId_;
        private boolean collectIlrData_;
        private boolean collectLifecycleEvents_;
        private boolean disableCustomScheme_;
        private boolean disableGridCollection_;
        private boolean enableCoherenceLibrary_;
        private boolean ensureCacheFolderExistences_;
        private int fullscreenNavBarMode_;
        private boolean measureBridgePerformance_;
        private int nativeStartMode_;
        private boolean openglGpuEnabled_;
        private boolean opportunityIdPlacementValidation_;
        private int preShowWebviewStrategy_;
        private boolean recoverTerminatedWebviews_;
        private boolean retryShowWithCurrentActivity_;
        private boolean shouldAllowFetchToAccessCache_;
        private boolean shouldHandleWebviewCaching_;
        private boolean shouldInitAdqWithGameId_;
        private boolean shouldSendIapHistory_;
        private boolean useCurrentActivityForShow_;
        private boolean useFilesDir_;
        private boolean useOptimisticWebviewCache_;
        private boolean useTryCatchInDownloadQueue_;
        private boolean webviewLessLoadParallelActivityLaunch_;
        private int webviewPoolSize_;

        public static final class Builder extends GeneratedMessageLite.Builder<FeatureFlags, Builder> implements FeatureFlagsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearAppSheetBugCheckEnabled() {
                copyOnWrite();
                FeatureFlags.access$16000((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearBoldSdkNextSessionEnabled() {
                copyOnWrite();
                FeatureFlags.access$15800((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearCollectAccelerometer() {
                copyOnWrite();
                FeatureFlags.access$19800((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearCollectGoogleAppId() {
                copyOnWrite();
                FeatureFlags.access$18900((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearCollectIlrData() {
                copyOnWrite();
                FeatureFlags.access$16800((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearCollectLifecycleEvents() {
                copyOnWrite();
                FeatureFlags.access$18200((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearDisableCustomScheme() {
                copyOnWrite();
                FeatureFlags.access$17200((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearDisableGridCollection() {
                copyOnWrite();
                FeatureFlags.access$17000((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearEnableCoherenceLibrary() {
                copyOnWrite();
                FeatureFlags.access$19100((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearEnsureCacheFolderExistences() {
                copyOnWrite();
                FeatureFlags.access$17800((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearFullscreenNavBarMode() {
                copyOnWrite();
                FeatureFlags.access$19400((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearMeasureBridgePerformance() {
                copyOnWrite();
                FeatureFlags.access$20200((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearNativeStartMode() {
                copyOnWrite();
                FeatureFlags.access$18500((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearOpenglGpuEnabled() {
                copyOnWrite();
                FeatureFlags.access$15400((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearOpportunityIdPlacementValidation() {
                copyOnWrite();
                FeatureFlags.access$15600((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearPreShowWebviewStrategy() {
                copyOnWrite();
                FeatureFlags.access$20500((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearRecoverTerminatedWebviews() {
                copyOnWrite();
                FeatureFlags.access$16200((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearRetryShowWithCurrentActivity() {
                copyOnWrite();
                FeatureFlags.access$21100((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearShouldAllowFetchToAccessCache() {
                copyOnWrite();
                FeatureFlags.access$20000((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearShouldHandleWebviewCaching() {
                copyOnWrite();
                FeatureFlags.access$16400((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearShouldInitAdqWithGameId() {
                copyOnWrite();
                FeatureFlags.access$19600((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearShouldSendIapHistory() {
                copyOnWrite();
                FeatureFlags.access$16600((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearUseCurrentActivityForShow() {
                copyOnWrite();
                FeatureFlags.access$20900((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearUseFilesDir() {
                copyOnWrite();
                FeatureFlags.access$17400((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearUseOptimisticWebviewCache() {
                copyOnWrite();
                FeatureFlags.access$18700((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearUseTryCatchInDownloadQueue() {
                copyOnWrite();
                FeatureFlags.access$17600((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearWebviewLessLoadParallelActivityLaunch() {
                copyOnWrite();
                FeatureFlags.access$18000((FeatureFlags) this.instance);
                return this;
            }

            public Builder clearWebviewPoolSize() {
                copyOnWrite();
                FeatureFlags.access$20700((FeatureFlags) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getAppSheetBugCheckEnabled() {
                return ((FeatureFlags) this.instance).getAppSheetBugCheckEnabled();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getBoldSdkNextSessionEnabled() {
                return ((FeatureFlags) this.instance).getBoldSdkNextSessionEnabled();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getCollectAccelerometer() {
                return ((FeatureFlags) this.instance).getCollectAccelerometer();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getCollectGoogleAppId() {
                return ((FeatureFlags) this.instance).getCollectGoogleAppId();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getCollectIlrData() {
                return ((FeatureFlags) this.instance).getCollectIlrData();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getCollectLifecycleEvents() {
                return ((FeatureFlags) this.instance).getCollectLifecycleEvents();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getDisableCustomScheme() {
                return ((FeatureFlags) this.instance).getDisableCustomScheme();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getDisableGridCollection() {
                return ((FeatureFlags) this.instance).getDisableGridCollection();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getEnableCoherenceLibrary() {
                return ((FeatureFlags) this.instance).getEnableCoherenceLibrary();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getEnsureCacheFolderExistences() {
                return ((FeatureFlags) this.instance).getEnsureCacheFolderExistences();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public FullscreenNavBarMode getFullscreenNavBarMode() {
                return ((FeatureFlags) this.instance).getFullscreenNavBarMode();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public int getFullscreenNavBarModeValue() {
                return ((FeatureFlags) this.instance).getFullscreenNavBarModeValue();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getMeasureBridgePerformance() {
                return ((FeatureFlags) this.instance).getMeasureBridgePerformance();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public NativeStartMode getNativeStartMode() {
                return ((FeatureFlags) this.instance).getNativeStartMode();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public int getNativeStartModeValue() {
                return ((FeatureFlags) this.instance).getNativeStartModeValue();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getOpenglGpuEnabled() {
                return ((FeatureFlags) this.instance).getOpenglGpuEnabled();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getOpportunityIdPlacementValidation() {
                return ((FeatureFlags) this.instance).getOpportunityIdPlacementValidation();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public PreShowWebViewStrategy getPreShowWebviewStrategy() {
                return ((FeatureFlags) this.instance).getPreShowWebviewStrategy();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public int getPreShowWebviewStrategyValue() {
                return ((FeatureFlags) this.instance).getPreShowWebviewStrategyValue();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getRecoverTerminatedWebviews() {
                return ((FeatureFlags) this.instance).getRecoverTerminatedWebviews();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getRetryShowWithCurrentActivity() {
                return ((FeatureFlags) this.instance).getRetryShowWithCurrentActivity();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getShouldAllowFetchToAccessCache() {
                return ((FeatureFlags) this.instance).getShouldAllowFetchToAccessCache();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getShouldHandleWebviewCaching() {
                return ((FeatureFlags) this.instance).getShouldHandleWebviewCaching();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getShouldInitAdqWithGameId() {
                return ((FeatureFlags) this.instance).getShouldInitAdqWithGameId();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getShouldSendIapHistory() {
                return ((FeatureFlags) this.instance).getShouldSendIapHistory();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getUseCurrentActivityForShow() {
                return ((FeatureFlags) this.instance).getUseCurrentActivityForShow();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getUseFilesDir() {
                return ((FeatureFlags) this.instance).getUseFilesDir();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getUseOptimisticWebviewCache() {
                return ((FeatureFlags) this.instance).getUseOptimisticWebviewCache();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getUseTryCatchInDownloadQueue() {
                return ((FeatureFlags) this.instance).getUseTryCatchInDownloadQueue();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public boolean getWebviewLessLoadParallelActivityLaunch() {
                return ((FeatureFlags) this.instance).getWebviewLessLoadParallelActivityLaunch();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
            public int getWebviewPoolSize() {
                return ((FeatureFlags) this.instance).getWebviewPoolSize();
            }

            public Builder setAppSheetBugCheckEnabled(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$15900((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setBoldSdkNextSessionEnabled(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$15700((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setCollectAccelerometer(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$19700((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setCollectGoogleAppId(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$18800((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setCollectIlrData(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$16700((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setCollectLifecycleEvents(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$18100((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setDisableCustomScheme(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$17100((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setDisableGridCollection(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$16900((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setEnableCoherenceLibrary(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$19000((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setEnsureCacheFolderExistences(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$17700((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setFullscreenNavBarMode(FullscreenNavBarMode r3) {
                copyOnWrite();
                FeatureFlags.access$19300((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setFullscreenNavBarModeValue(int r3) {
                copyOnWrite();
                FeatureFlags.access$19200((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setMeasureBridgePerformance(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$20100((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setNativeStartMode(NativeStartMode r3) {
                copyOnWrite();
                FeatureFlags.access$18400((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setNativeStartModeValue(int r3) {
                copyOnWrite();
                FeatureFlags.access$18300((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setOpenglGpuEnabled(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$15300((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setOpportunityIdPlacementValidation(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$15500((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setPreShowWebviewStrategy(PreShowWebViewStrategy r3) {
                copyOnWrite();
                FeatureFlags.access$20400((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setPreShowWebviewStrategyValue(int r3) {
                copyOnWrite();
                FeatureFlags.access$20300((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setRecoverTerminatedWebviews(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$16100((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setRetryShowWithCurrentActivity(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$21000((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setShouldAllowFetchToAccessCache(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$19900((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setShouldHandleWebviewCaching(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$16300((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setShouldInitAdqWithGameId(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$19500((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setShouldSendIapHistory(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$16500((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setUseCurrentActivityForShow(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$20800((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setUseFilesDir(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$17300((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setUseOptimisticWebviewCache(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$18600((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setUseTryCatchInDownloadQueue(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$17500((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setWebviewLessLoadParallelActivityLaunch(boolean r3) {
                copyOnWrite();
                FeatureFlags.access$17900((FeatureFlags) this.instance, r3);
                return this;
            }

            public Builder setWebviewPoolSize(int r3) {
                copyOnWrite();
                FeatureFlags.access$20600((FeatureFlags) this.instance, r3);
                return this;
            }

            private Builder() {
                super(FeatureFlags.access$15200());
            }
        }

        static {
            FeatureFlags r3 = new FeatureFlags();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(FeatureFlags.class, r3);
        }

        private FeatureFlags() {
        }

        static /* synthetic */ FeatureFlags access$15200() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$15300(FeatureFlags r3, boolean r4) {
            r3.setOpenglGpuEnabled(r4);
        }

        static /* synthetic */ void access$15400(FeatureFlags r3) {
            r3.clearOpenglGpuEnabled();
        }

        static /* synthetic */ void access$15500(FeatureFlags r3, boolean r4) {
            r3.setOpportunityIdPlacementValidation(r4);
        }

        static /* synthetic */ void access$15600(FeatureFlags r3) {
            r3.clearOpportunityIdPlacementValidation();
        }

        static /* synthetic */ void access$15700(FeatureFlags r3, boolean r4) {
            r3.setBoldSdkNextSessionEnabled(r4);
        }

        static /* synthetic */ void access$15800(FeatureFlags r3) {
            r3.clearBoldSdkNextSessionEnabled();
        }

        static /* synthetic */ void access$15900(FeatureFlags r3, boolean r4) {
            r3.setAppSheetBugCheckEnabled(r4);
        }

        static /* synthetic */ void access$16000(FeatureFlags r3) {
            r3.clearAppSheetBugCheckEnabled();
        }

        static /* synthetic */ void access$16100(FeatureFlags r3, boolean r4) {
            r3.setRecoverTerminatedWebviews(r4);
        }

        static /* synthetic */ void access$16200(FeatureFlags r3) {
            r3.clearRecoverTerminatedWebviews();
        }

        static /* synthetic */ void access$16300(FeatureFlags r3, boolean r4) {
            r3.setShouldHandleWebviewCaching(r4);
        }

        static /* synthetic */ void access$16400(FeatureFlags r3) {
            r3.clearShouldHandleWebviewCaching();
        }

        static /* synthetic */ void access$16500(FeatureFlags r3, boolean r4) {
            r3.setShouldSendIapHistory(r4);
        }

        static /* synthetic */ void access$16600(FeatureFlags r3) {
            r3.clearShouldSendIapHistory();
        }

        static /* synthetic */ void access$16700(FeatureFlags r3, boolean r4) {
            r3.setCollectIlrData(r4);
        }

        static /* synthetic */ void access$16800(FeatureFlags r3) {
            r3.clearCollectIlrData();
        }

        static /* synthetic */ void access$16900(FeatureFlags r3, boolean r4) {
            r3.setDisableGridCollection(r4);
        }

        static /* synthetic */ void access$17000(FeatureFlags r3) {
            r3.clearDisableGridCollection();
        }

        static /* synthetic */ void access$17100(FeatureFlags r3, boolean r4) {
            r3.setDisableCustomScheme(r4);
        }

        static /* synthetic */ void access$17200(FeatureFlags r3) {
            r3.clearDisableCustomScheme();
        }

        static /* synthetic */ void access$17300(FeatureFlags r3, boolean r4) {
            r3.setUseFilesDir(r4);
        }

        static /* synthetic */ void access$17400(FeatureFlags r3) {
            r3.clearUseFilesDir();
        }

        static /* synthetic */ void access$17500(FeatureFlags r3, boolean r4) {
            r3.setUseTryCatchInDownloadQueue(r4);
        }

        static /* synthetic */ void access$17600(FeatureFlags r3) {
            r3.clearUseTryCatchInDownloadQueue();
        }

        static /* synthetic */ void access$17700(FeatureFlags r3, boolean r4) {
            r3.setEnsureCacheFolderExistences(r4);
        }

        static /* synthetic */ void access$17800(FeatureFlags r3) {
            r3.clearEnsureCacheFolderExistences();
        }

        static /* synthetic */ void access$17900(FeatureFlags r3, boolean r4) {
            r3.setWebviewLessLoadParallelActivityLaunch(r4);
        }

        static /* synthetic */ void access$18000(FeatureFlags r3) {
            r3.clearWebviewLessLoadParallelActivityLaunch();
        }

        static /* synthetic */ void access$18100(FeatureFlags r3, boolean r4) {
            r3.setCollectLifecycleEvents(r4);
        }

        static /* synthetic */ void access$18200(FeatureFlags r3) {
            r3.clearCollectLifecycleEvents();
        }

        static /* synthetic */ void access$18300(FeatureFlags r3, int r4) {
            r3.setNativeStartModeValue(r4);
        }

        static /* synthetic */ void access$18400(FeatureFlags r3, NativeStartMode r4) {
            r3.setNativeStartMode(r4);
        }

        static /* synthetic */ void access$18500(FeatureFlags r3) {
            r3.clearNativeStartMode();
        }

        static /* synthetic */ void access$18600(FeatureFlags r3, boolean r4) {
            r3.setUseOptimisticWebviewCache(r4);
        }

        static /* synthetic */ void access$18700(FeatureFlags r3) {
            r3.clearUseOptimisticWebviewCache();
        }

        static /* synthetic */ void access$18800(FeatureFlags r3, boolean r4) {
            r3.setCollectGoogleAppId(r4);
        }

        static /* synthetic */ void access$18900(FeatureFlags r3) {
            r3.clearCollectGoogleAppId();
        }

        static /* synthetic */ void access$19000(FeatureFlags r3, boolean r4) {
            r3.setEnableCoherenceLibrary(r4);
        }

        static /* synthetic */ void access$19100(FeatureFlags r3) {
            r3.clearEnableCoherenceLibrary();
        }

        static /* synthetic */ void access$19200(FeatureFlags r3, int r4) {
            r3.setFullscreenNavBarModeValue(r4);
        }

        static /* synthetic */ void access$19300(FeatureFlags r3, FullscreenNavBarMode r4) {
            r3.setFullscreenNavBarMode(r4);
        }

        static /* synthetic */ void access$19400(FeatureFlags r3) {
            r3.clearFullscreenNavBarMode();
        }

        static /* synthetic */ void access$19500(FeatureFlags r3, boolean r4) {
            r3.setShouldInitAdqWithGameId(r4);
        }

        static /* synthetic */ void access$19600(FeatureFlags r3) {
            r3.clearShouldInitAdqWithGameId();
        }

        static /* synthetic */ void access$19700(FeatureFlags r3, boolean r4) {
            r3.setCollectAccelerometer(r4);
        }

        static /* synthetic */ void access$19800(FeatureFlags r3) {
            r3.clearCollectAccelerometer();
        }

        static /* synthetic */ void access$19900(FeatureFlags r3, boolean r4) {
            r3.setShouldAllowFetchToAccessCache(r4);
        }

        static /* synthetic */ void access$20000(FeatureFlags r3) {
            r3.clearShouldAllowFetchToAccessCache();
        }

        static /* synthetic */ void access$20100(FeatureFlags r3, boolean r4) {
            r3.setMeasureBridgePerformance(r4);
        }

        static /* synthetic */ void access$20200(FeatureFlags r3) {
            r3.clearMeasureBridgePerformance();
        }

        static /* synthetic */ void access$20300(FeatureFlags r3, int r4) {
            r3.setPreShowWebviewStrategyValue(r4);
        }

        static /* synthetic */ void access$20400(FeatureFlags r3, PreShowWebViewStrategy r4) {
            r3.setPreShowWebviewStrategy(r4);
        }

        static /* synthetic */ void access$20500(FeatureFlags r3) {
            r3.clearPreShowWebviewStrategy();
        }

        static /* synthetic */ void access$20600(FeatureFlags r3, int r4) {
            r3.setWebviewPoolSize(r4);
        }

        static /* synthetic */ void access$20700(FeatureFlags r3) {
            r3.clearWebviewPoolSize();
        }

        static /* synthetic */ void access$20800(FeatureFlags r3, boolean r4) {
            r3.setUseCurrentActivityForShow(r4);
        }

        static /* synthetic */ void access$20900(FeatureFlags r3) {
            r3.clearUseCurrentActivityForShow();
        }

        static /* synthetic */ void access$21000(FeatureFlags r3, boolean r4) {
            r3.setRetryShowWithCurrentActivity(r4);
        }

        static /* synthetic */ void access$21100(FeatureFlags r3) {
            r3.clearRetryShowWithCurrentActivity();
        }

        private void clearAppSheetBugCheckEnabled() {
            this.appSheetBugCheckEnabled_ = false;
        }

        private void clearBoldSdkNextSessionEnabled() {
            this.boldSdkNextSessionEnabled_ = false;
        }

        private void clearCollectAccelerometer() {
            this.collectAccelerometer_ = false;
        }

        private void clearCollectGoogleAppId() {
            this.collectGoogleAppId_ = false;
        }

        private void clearCollectIlrData() {
            this.collectIlrData_ = false;
        }

        private void clearCollectLifecycleEvents() {
            this.collectLifecycleEvents_ = false;
        }

        private void clearDisableCustomScheme() {
            this.disableCustomScheme_ = false;
        }

        private void clearDisableGridCollection() {
            this.disableGridCollection_ = false;
        }

        private void clearEnableCoherenceLibrary() {
            this.enableCoherenceLibrary_ = false;
        }

        private void clearEnsureCacheFolderExistences() {
            this.ensureCacheFolderExistences_ = false;
        }

        private void clearFullscreenNavBarMode() {
            this.fullscreenNavBarMode_ = 0;
        }

        private void clearMeasureBridgePerformance() {
            this.measureBridgePerformance_ = false;
        }

        private void clearNativeStartMode() {
            this.nativeStartMode_ = 0;
        }

        private void clearOpenglGpuEnabled() {
            this.openglGpuEnabled_ = false;
        }

        private void clearOpportunityIdPlacementValidation() {
            this.opportunityIdPlacementValidation_ = false;
        }

        private void clearPreShowWebviewStrategy() {
            this.preShowWebviewStrategy_ = 0;
        }

        private void clearRecoverTerminatedWebviews() {
            this.recoverTerminatedWebviews_ = false;
        }

        private void clearRetryShowWithCurrentActivity() {
            this.retryShowWithCurrentActivity_ = false;
        }

        private void clearShouldAllowFetchToAccessCache() {
            this.shouldAllowFetchToAccessCache_ = false;
        }

        private void clearShouldHandleWebviewCaching() {
            this.shouldHandleWebviewCaching_ = false;
        }

        private void clearShouldInitAdqWithGameId() {
            this.shouldInitAdqWithGameId_ = false;
        }

        private void clearShouldSendIapHistory() {
            this.shouldSendIapHistory_ = false;
        }

        private void clearUseCurrentActivityForShow() {
            this.useCurrentActivityForShow_ = false;
        }

        private void clearUseFilesDir() {
            this.useFilesDir_ = false;
        }

        private void clearUseOptimisticWebviewCache() {
            this.useOptimisticWebviewCache_ = false;
        }

        private void clearUseTryCatchInDownloadQueue() {
            this.useTryCatchInDownloadQueue_ = false;
        }

        private void clearWebviewLessLoadParallelActivityLaunch() {
            this.webviewLessLoadParallelActivityLaunch_ = false;
        }

        private void clearWebviewPoolSize() {
            this.webviewPoolSize_ = 0;
        }

        public static FeatureFlags getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static FeatureFlags parseDelimitedFrom(InputStream r3) throws IOException {
            return (FeatureFlags) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static FeatureFlags parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (FeatureFlags) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<FeatureFlags> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAppSheetBugCheckEnabled(boolean r3) {
            this.appSheetBugCheckEnabled_ = r3;
        }

        private void setBoldSdkNextSessionEnabled(boolean r3) {
            this.boldSdkNextSessionEnabled_ = r3;
        }

        private void setCollectAccelerometer(boolean r3) {
            this.collectAccelerometer_ = r3;
        }

        private void setCollectGoogleAppId(boolean r3) {
            this.collectGoogleAppId_ = r3;
        }

        private void setCollectIlrData(boolean r3) {
            this.collectIlrData_ = r3;
        }

        private void setCollectLifecycleEvents(boolean r3) {
            this.collectLifecycleEvents_ = r3;
        }

        private void setDisableCustomScheme(boolean r3) {
            this.disableCustomScheme_ = r3;
        }

        private void setDisableGridCollection(boolean r3) {
            this.disableGridCollection_ = r3;
        }

        private void setEnableCoherenceLibrary(boolean r3) {
            this.enableCoherenceLibrary_ = r3;
        }

        private void setEnsureCacheFolderExistences(boolean r3) {
            this.ensureCacheFolderExistences_ = r3;
        }

        private void setFullscreenNavBarMode(FullscreenNavBarMode r3) {
            this.fullscreenNavBarMode_ = r3.getNumber();
        }

        private void setFullscreenNavBarModeValue(int r3) {
            this.fullscreenNavBarMode_ = r3;
        }

        private void setMeasureBridgePerformance(boolean r3) {
            this.measureBridgePerformance_ = r3;
        }

        private void setNativeStartMode(NativeStartMode r3) {
            this.nativeStartMode_ = r3.getNumber();
        }

        private void setNativeStartModeValue(int r3) {
            this.nativeStartMode_ = r3;
        }

        private void setOpenglGpuEnabled(boolean r3) {
            this.openglGpuEnabled_ = r3;
        }

        private void setOpportunityIdPlacementValidation(boolean r3) {
            this.opportunityIdPlacementValidation_ = r3;
        }

        private void setPreShowWebviewStrategy(PreShowWebViewStrategy r3) {
            this.preShowWebviewStrategy_ = r3.getNumber();
        }

        private void setPreShowWebviewStrategyValue(int r3) {
            this.preShowWebviewStrategy_ = r3;
        }

        private void setRecoverTerminatedWebviews(boolean r3) {
            this.recoverTerminatedWebviews_ = r3;
        }

        private void setRetryShowWithCurrentActivity(boolean r3) {
            this.retryShowWithCurrentActivity_ = r3;
        }

        private void setShouldAllowFetchToAccessCache(boolean r3) {
            this.shouldAllowFetchToAccessCache_ = r3;
        }

        private void setShouldHandleWebviewCaching(boolean r3) {
            this.shouldHandleWebviewCaching_ = r3;
        }

        private void setShouldInitAdqWithGameId(boolean r3) {
            this.shouldInitAdqWithGameId_ = r3;
        }

        private void setShouldSendIapHistory(boolean r3) {
            this.shouldSendIapHistory_ = r3;
        }

        private void setUseCurrentActivityForShow(boolean r3) {
            this.useCurrentActivityForShow_ = r3;
        }

        private void setUseFilesDir(boolean r3) {
            this.useFilesDir_ = r3;
        }

        private void setUseOptimisticWebviewCache(boolean r3) {
            this.useOptimisticWebviewCache_ = r3;
        }

        private void setUseTryCatchInDownloadQueue(boolean r3) {
            this.useTryCatchInDownloadQueue_ = r3;
        }

        private void setWebviewLessLoadParallelActivityLaunch(boolean r3) {
            this.webviewLessLoadParallelActivityLaunch_ = r3;
        }

        private void setWebviewPoolSize(int r3) {
            this.webviewPoolSize_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r31, Object r32, Object r33) {
            AnonymousClass1 r3 = null;
            switch(AnonymousClass1.f81870a[r31.ordinal()]) {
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
            Parser<FeatureFlags> r4 = PARSER;
            if (r4 == null) goto L12;
            return r4;
        L12:
            monitor-enter(FeatureFlags.class);
            Parser r5 = PARSER;     // Catch: Throwable -> L16
            if (r5 != null) goto L18;
            r5 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r5;     // Catch: Throwable -> L16
        L18:
            monitor-exit(FeatureFlags.class);     // Catch: Throwable -> L16
            return r5;
        L16:
            th = move-exception;
            throw th;
        L25:
            FeatureFlags r6 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r6, "\u0000\u001c\u0000\u0000\u0001\u001c\u001c\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007\u0004\u0007\u0005\u0007\u0006\u0007\u0007\u0007\b\u0007\t\u0007\n\u0007\u000b\u0007\f\u0007\r\u0007\u000e\u0007\u000f\u0007\u0010\f\u0011\u0007\u0012\u0007\u0013\u0007\u0014\f\u0015\u0007\u0016\u0007\u0017\u0007\u0018\u0007\u0019\f\u001a\u0004\u001b\u0007\u001c\u0007", new Object[]{"openglGpuEnabled_", "opportunityIdPlacementValidation_", "boldSdkNextSessionEnabled_", "appSheetBugCheckEnabled_", "recoverTerminatedWebviews_", "shouldHandleWebviewCaching_", "shouldSendIapHistory_", "collectIlrData_", "disableGridCollection_", "disableCustomScheme_", "useFilesDir_", "useTryCatchInDownloadQueue_", "ensureCacheFolderExistences_", "webviewLessLoadParallelActivityLaunch_", "collectLifecycleEvents_", "nativeStartMode_", "useOptimisticWebviewCache_", "collectGoogleAppId_", "enableCoherenceLibrary_", "fullscreenNavBarMode_", "shouldInitAdqWithGameId_", "collectAccelerometer_", "shouldAllowFetchToAccessCache_", "measureBridgePerformance_", "preShowWebviewStrategy_", "webviewPoolSize_", "useCurrentActivityForShow_", "retryShowWithCurrentActivity_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r3);
        L30:
            return new FeatureFlags();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getAppSheetBugCheckEnabled() {
            return this.appSheetBugCheckEnabled_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getBoldSdkNextSessionEnabled() {
            return this.boldSdkNextSessionEnabled_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getCollectAccelerometer() {
            return this.collectAccelerometer_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getCollectGoogleAppId() {
            return this.collectGoogleAppId_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getCollectIlrData() {
            return this.collectIlrData_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getCollectLifecycleEvents() {
            return this.collectLifecycleEvents_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getDisableCustomScheme() {
            return this.disableCustomScheme_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getDisableGridCollection() {
            return this.disableGridCollection_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getEnableCoherenceLibrary() {
            return this.enableCoherenceLibrary_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getEnsureCacheFolderExistences() {
            return this.ensureCacheFolderExistences_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public FullscreenNavBarMode getFullscreenNavBarMode() {
            FullscreenNavBarMode r3 = FullscreenNavBarMode.forNumber(this.fullscreenNavBarMode_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return FullscreenNavBarMode.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public int getFullscreenNavBarModeValue() {
            return this.fullscreenNavBarMode_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getMeasureBridgePerformance() {
            return this.measureBridgePerformance_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public NativeStartMode getNativeStartMode() {
            NativeStartMode r3 = NativeStartMode.forNumber(this.nativeStartMode_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return NativeStartMode.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public int getNativeStartModeValue() {
            return this.nativeStartMode_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getOpenglGpuEnabled() {
            return this.openglGpuEnabled_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getOpportunityIdPlacementValidation() {
            return this.opportunityIdPlacementValidation_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public PreShowWebViewStrategy getPreShowWebviewStrategy() {
            PreShowWebViewStrategy r3 = PreShowWebViewStrategy.forNumber(this.preShowWebviewStrategy_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return PreShowWebViewStrategy.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public int getPreShowWebviewStrategyValue() {
            return this.preShowWebviewStrategy_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getRecoverTerminatedWebviews() {
            return this.recoverTerminatedWebviews_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getRetryShowWithCurrentActivity() {
            return this.retryShowWithCurrentActivity_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getShouldAllowFetchToAccessCache() {
            return this.shouldAllowFetchToAccessCache_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getShouldHandleWebviewCaching() {
            return this.shouldHandleWebviewCaching_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getShouldInitAdqWithGameId() {
            return this.shouldInitAdqWithGameId_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getShouldSendIapHistory() {
            return this.shouldSendIapHistory_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getUseCurrentActivityForShow() {
            return this.useCurrentActivityForShow_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getUseFilesDir() {
            return this.useFilesDir_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getUseOptimisticWebviewCache() {
            return this.useOptimisticWebviewCache_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getUseTryCatchInDownloadQueue() {
            return this.useTryCatchInDownloadQueue_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public boolean getWebviewLessLoadParallelActivityLaunch() {
            return this.webviewLessLoadParallelActivityLaunch_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.FeatureFlagsOrBuilder
        public int getWebviewPoolSize() {
            return this.webviewPoolSize_;
        }

        public static Builder newBuilder(FeatureFlags r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static FeatureFlags parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (FeatureFlags) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static FeatureFlags parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (FeatureFlags) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static FeatureFlags parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (FeatureFlags) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static FeatureFlags parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (FeatureFlags) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static FeatureFlags parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (FeatureFlags) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static FeatureFlags parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (FeatureFlags) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static FeatureFlags parseFrom(InputStream r3) throws IOException {
            return (FeatureFlags) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static FeatureFlags parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (FeatureFlags) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static FeatureFlags parseFrom(CodedInputStream r3) throws IOException {
            return (FeatureFlags) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static FeatureFlags parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (FeatureFlags) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface FeatureFlagsOrBuilder extends MessageLiteOrBuilder {
        boolean getAppSheetBugCheckEnabled();

        boolean getBoldSdkNextSessionEnabled();

        boolean getCollectAccelerometer();

        boolean getCollectGoogleAppId();

        boolean getCollectIlrData();

        boolean getCollectLifecycleEvents();

        boolean getDisableCustomScheme();

        boolean getDisableGridCollection();

        boolean getEnableCoherenceLibrary();

        boolean getEnsureCacheFolderExistences();

        FullscreenNavBarMode getFullscreenNavBarMode();

        int getFullscreenNavBarModeValue();

        boolean getMeasureBridgePerformance();

        NativeStartMode getNativeStartMode();

        int getNativeStartModeValue();

        boolean getOpenglGpuEnabled();

        boolean getOpportunityIdPlacementValidation();

        PreShowWebViewStrategy getPreShowWebviewStrategy();

        int getPreShowWebviewStrategyValue();

        boolean getRecoverTerminatedWebviews();

        boolean getRetryShowWithCurrentActivity();

        boolean getShouldAllowFetchToAccessCache();

        boolean getShouldHandleWebviewCaching();

        boolean getShouldInitAdqWithGameId();

        boolean getShouldSendIapHistory();

        boolean getUseCurrentActivityForShow();

        boolean getUseFilesDir();

        boolean getUseOptimisticWebviewCache();

        boolean getUseTryCatchInDownloadQueue();

        boolean getWebviewLessLoadParallelActivityLaunch();

        int getWebviewPoolSize();
    }

    public static final enum FullscreenNavBarMode extends Enum<FullscreenNavBarMode> implements Internal.EnumLite {
        private static final /* synthetic */ FullscreenNavBarMode[] $VALUES = null;
        public static final FullscreenNavBarMode FULLSCREEN_NAV_BAR_MODE_HIDDEN = null;
        public static final int FULLSCREEN_NAV_BAR_MODE_HIDDEN_VALUE = 2;
        public static final FullscreenNavBarMode FULLSCREEN_NAV_BAR_MODE_TRANSPARENT = null;
        public static final int FULLSCREEN_NAV_BAR_MODE_TRANSPARENT_VALUE = 1;
        public static final FullscreenNavBarMode FULLSCREEN_NAV_BAR_MODE_UNSPECIFIED = null;
        public static final int FULLSCREEN_NAV_BAR_MODE_UNSPECIFIED_VALUE = 0;
        public static final FullscreenNavBarMode UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<FullscreenNavBarMode> internalValueMap = null;
        private final int value;

        private static final class FullscreenNavBarModeVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81871a = null;

            static {
                f81871a = new FullscreenNavBarModeVerifier();
            }

            private FullscreenNavBarModeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (FullscreenNavBarMode.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ FullscreenNavBarMode[] $values() {
            return new FullscreenNavBarMode[]{FULLSCREEN_NAV_BAR_MODE_UNSPECIFIED, FULLSCREEN_NAV_BAR_MODE_TRANSPARENT, FULLSCREEN_NAV_BAR_MODE_HIDDEN, UNRECOGNIZED};
        }

        static {
            FULLSCREEN_NAV_BAR_MODE_UNSPECIFIED = new FullscreenNavBarMode("FULLSCREEN_NAV_BAR_MODE_UNSPECIFIED", 0, 0);
            FULLSCREEN_NAV_BAR_MODE_TRANSPARENT = new FullscreenNavBarMode("FULLSCREEN_NAV_BAR_MODE_TRANSPARENT", 1, 1);
            FULLSCREEN_NAV_BAR_MODE_HIDDEN = new FullscreenNavBarMode("FULLSCREEN_NAV_BAR_MODE_HIDDEN", 2, 2);
            UNRECOGNIZED = new FullscreenNavBarMode("UNRECOGNIZED", 3, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private FullscreenNavBarMode(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static FullscreenNavBarMode forNumber(int r3) {
            if (r3 == 0) goto L14;
            if (r3 == 1) goto L12;
            if (r3 == 2) goto L10;
            return null;
        L10:
            return FULLSCREEN_NAV_BAR_MODE_HIDDEN;
        L12:
            return FULLSCREEN_NAV_BAR_MODE_TRANSPARENT;
        L14:
            return FULLSCREEN_NAV_BAR_MODE_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<FullscreenNavBarMode> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return FullscreenNavBarModeVerifier.f81871a;
        }

        public static FullscreenNavBarMode valueOf(String r3) {
            return (FullscreenNavBarMode) Enum.valueOf(FullscreenNavBarMode.class, r3);
        }

        public static FullscreenNavBarMode[] values() {
            return (FullscreenNavBarMode[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static FullscreenNavBarMode valueOf(int r3) {
            return forNumber(r3);
        }
    }

    public static final class NativeConfiguration extends GeneratedMessageLite<NativeConfiguration, Builder> implements NativeConfigurationOrBuilder {
        public static final int ACCELEROMETER_COLLECTION_FIELD_NUMBER = 23;
        public static final int ADDITIONAL_STORE_PACKAGES_FIELD_NUMBER = 10;
        public static final int AD_OPERATIONS_FIELD_NUMBER = 6;
        public static final int AD_POLICY_FIELD_NUMBER = 3;
        public static final int CACHED_ASSETS_CONFIGURATION_FIELD_NUMBER = 11;
        public static final int CACHED_WEBVIEW_FILES_CONFIGURATION_FIELD_NUMBER = 13;
        public static final int DEBUG_SETTINGS_FIELD_NUMBER = 16;
        private static final NativeConfiguration DEFAULT_INSTANCE = null;
        public static final int DEFAULT_SHOW_COMPLETION_STATE_FIELD_NUMBER = 14;
        public static final int DIAGNOSTIC_EVENTS_FIELD_NUMBER = 1;
        public static final int DOWNLOAD_POLICY_FIELD_NUMBER = 15;
        public static final int ENABLE_IAP_EVENT_FIELD_NUMBER = 8;
        public static final int ENABLE_OM_FIELD_NUMBER = 9;
        public static final int FEATURE_FLAGS_FIELD_NUMBER = 7;
        public static final int INIT_POLICY_FIELD_NUMBER = 2;
        public static final int LEVEL_PLAY_APP_KEY_FIELD_NUMBER = 22;
        public static final int MAX_EXTRAS_SIZE_KB_FIELD_NUMBER = 17;
        public static final int MAX_RECEIPT_SIZE_MB_FIELD_NUMBER = 18;
        public static final int MONITORING_IDS_FIELD_NUMBER = 21;
        public static final int OBSERVABLE_ANDROID_ACTIVITIES_FIELD_NUMBER = 12;
        public static final int OBSERVABLE_VIEW_CONTROLLERS_FIELD_NUMBER = 20;
        public static final int OPERATIVE_EVENT_POLICY_FIELD_NUMBER = 4;
        public static final int OPTIMISTIC_INIT_DELAY_MS_FIELD_NUMBER = 24;
        public static final int OTHER_POLICY_FIELD_NUMBER = 5;
        public static final int OVERWRITE_INTENT_FLAG_ACTIVITY_FIELD_NUMBER = 19;
        private static volatile Parser<NativeConfiguration> PARSER;
        private AccelerometerCollectionConfiguration accelerometerCollection_;
        private AdOperationsConfiguration adOperations_;
        private RequestPolicy adPolicy_;
        private Internal.ProtobufList<String> additionalStorePackages_;
        private int bitField0_;
        private CachedAssetsConfiguration cachedAssetsConfiguration_;
        private CachedAssetsConfiguration cachedWebviewFilesConfiguration_;
        private DebugSettings debugSettings_;
        private int defaultShowCompletionState_;
        private DiagnosticEventsConfiguration diagnosticEvents_;
        private RequestPolicy downloadPolicy_;
        private boolean enableIapEvent_;
        private boolean enableOm_;
        private FeatureFlags featureFlags_;
        private RequestPolicy initPolicy_;
        private String levelPlayAppKey_;
        private int maxExtrasSizeKb_;
        private int maxReceiptSizeMb_;
        private int monitoringIdsMemoizedSerializedSize;
        private Internal.IntList monitoringIds_;
        private Internal.ProtobufList<ByteString> observableAndroidActivities_;
        private Internal.ProtobufList<ByteString> observableViewControllers_;
        private RequestPolicy operativeEventPolicy_;
        private int optimisticInitDelayMs_;
        private RequestPolicy otherPolicy_;
        private int overwriteIntentFlagActivity_;

        public static final class Builder extends GeneratedMessageLite.Builder<NativeConfiguration, Builder> implements NativeConfigurationOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder addAdditionalStorePackages(String r3) {
                copyOnWrite();
                NativeConfiguration.access$10600((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder addAdditionalStorePackagesBytes(ByteString r3) {
                copyOnWrite();
                NativeConfiguration.access$10900((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder addAllAdditionalStorePackages(Iterable<String> r3) {
                copyOnWrite();
                NativeConfiguration.access$10700((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder addAllMonitoringIds(Iterable<? extends Integer> r3) {
                copyOnWrite();
                NativeConfiguration.access$14100((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder addAllObservableAndroidActivities(Iterable<? extends ByteString> r3) {
                copyOnWrite();
                NativeConfiguration.access$11500((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder addAllObservableViewControllers(Iterable<? extends ByteString> r3) {
                copyOnWrite();
                NativeConfiguration.access$13700((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder addMonitoringIds(int r3) {
                copyOnWrite();
                NativeConfiguration.access$14000((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder addObservableAndroidActivities(ByteString r3) {
                copyOnWrite();
                NativeConfiguration.access$11400((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder addObservableViewControllers(ByteString r3) {
                copyOnWrite();
                NativeConfiguration.access$13600((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder clearAccelerometerCollection() {
                copyOnWrite();
                NativeConfiguration.access$14800((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearAdOperations() {
                copyOnWrite();
                NativeConfiguration.access$9700((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearAdPolicy() {
                copyOnWrite();
                NativeConfiguration.access$8800((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearAdditionalStorePackages() {
                copyOnWrite();
                NativeConfiguration.access$10800((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearCachedAssetsConfiguration() {
                copyOnWrite();
                NativeConfiguration.access$11200((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearCachedWebviewFilesConfiguration() {
                copyOnWrite();
                NativeConfiguration.access$11900((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearDebugSettings() {
                copyOnWrite();
                NativeConfiguration.access$12800((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearDefaultShowCompletionState() {
                copyOnWrite();
                NativeConfiguration.access$12200((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearDiagnosticEvents() {
                copyOnWrite();
                NativeConfiguration.access$8200((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearDownloadPolicy() {
                copyOnWrite();
                NativeConfiguration.access$12500((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearEnableIapEvent() {
                copyOnWrite();
                NativeConfiguration.access$10200((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearEnableOm() {
                copyOnWrite();
                NativeConfiguration.access$10400((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearFeatureFlags() {
                copyOnWrite();
                NativeConfiguration.access$10000((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearInitPolicy() {
                copyOnWrite();
                NativeConfiguration.access$8500((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearLevelPlayAppKey() {
                copyOnWrite();
                NativeConfiguration.access$14400((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearMaxExtrasSizeKb() {
                copyOnWrite();
                NativeConfiguration.access$13000((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearMaxReceiptSizeMb() {
                copyOnWrite();
                NativeConfiguration.access$13200((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearMonitoringIds() {
                copyOnWrite();
                NativeConfiguration.access$14200((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearObservableAndroidActivities() {
                copyOnWrite();
                NativeConfiguration.access$11600((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearObservableViewControllers() {
                copyOnWrite();
                NativeConfiguration.access$13800((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearOperativeEventPolicy() {
                copyOnWrite();
                NativeConfiguration.access$9100((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearOptimisticInitDelayMs() {
                copyOnWrite();
                NativeConfiguration.access$15000((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearOtherPolicy() {
                copyOnWrite();
                NativeConfiguration.access$9400((NativeConfiguration) this.instance);
                return this;
            }

            public Builder clearOverwriteIntentFlagActivity() {
                copyOnWrite();
                NativeConfiguration.access$13400((NativeConfiguration) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public AccelerometerCollectionConfiguration getAccelerometerCollection() {
                return ((NativeConfiguration) this.instance).getAccelerometerCollection();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public AdOperationsConfiguration getAdOperations() {
                return ((NativeConfiguration) this.instance).getAdOperations();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public RequestPolicy getAdPolicy() {
                return ((NativeConfiguration) this.instance).getAdPolicy();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public String getAdditionalStorePackages(int r3) {
                return ((NativeConfiguration) this.instance).getAdditionalStorePackages(r3);
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public ByteString getAdditionalStorePackagesBytes(int r3) {
                return ((NativeConfiguration) this.instance).getAdditionalStorePackagesBytes(r3);
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public int getAdditionalStorePackagesCount() {
                return ((NativeConfiguration) this.instance).getAdditionalStorePackagesCount();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public List<String> getAdditionalStorePackagesList() {
                return Collections.unmodifiableList(((NativeConfiguration) this.instance).getAdditionalStorePackagesList());
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public CachedAssetsConfiguration getCachedAssetsConfiguration() {
                return ((NativeConfiguration) this.instance).getCachedAssetsConfiguration();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public CachedAssetsConfiguration getCachedWebviewFilesConfiguration() {
                return ((NativeConfiguration) this.instance).getCachedWebviewFilesConfiguration();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public DebugSettings getDebugSettings() {
                return ((NativeConfiguration) this.instance).getDebugSettings();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public ShowCompletionState getDefaultShowCompletionState() {
                return ((NativeConfiguration) this.instance).getDefaultShowCompletionState();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public int getDefaultShowCompletionStateValue() {
                return ((NativeConfiguration) this.instance).getDefaultShowCompletionStateValue();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public DiagnosticEventsConfiguration getDiagnosticEvents() {
                return ((NativeConfiguration) this.instance).getDiagnosticEvents();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public RequestPolicy getDownloadPolicy() {
                return ((NativeConfiguration) this.instance).getDownloadPolicy();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean getEnableIapEvent() {
                return ((NativeConfiguration) this.instance).getEnableIapEvent();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean getEnableOm() {
                return ((NativeConfiguration) this.instance).getEnableOm();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public FeatureFlags getFeatureFlags() {
                return ((NativeConfiguration) this.instance).getFeatureFlags();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public RequestPolicy getInitPolicy() {
                return ((NativeConfiguration) this.instance).getInitPolicy();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public String getLevelPlayAppKey() {
                return ((NativeConfiguration) this.instance).getLevelPlayAppKey();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public ByteString getLevelPlayAppKeyBytes() {
                return ((NativeConfiguration) this.instance).getLevelPlayAppKeyBytes();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public int getMaxExtrasSizeKb() {
                return ((NativeConfiguration) this.instance).getMaxExtrasSizeKb();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public int getMaxReceiptSizeMb() {
                return ((NativeConfiguration) this.instance).getMaxReceiptSizeMb();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public int getMonitoringIds(int r3) {
                return ((NativeConfiguration) this.instance).getMonitoringIds(r3);
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public int getMonitoringIdsCount() {
                return ((NativeConfiguration) this.instance).getMonitoringIdsCount();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public List<Integer> getMonitoringIdsList() {
                return Collections.unmodifiableList(((NativeConfiguration) this.instance).getMonitoringIdsList());
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public ByteString getObservableAndroidActivities(int r3) {
                return ((NativeConfiguration) this.instance).getObservableAndroidActivities(r3);
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public int getObservableAndroidActivitiesCount() {
                return ((NativeConfiguration) this.instance).getObservableAndroidActivitiesCount();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public List<ByteString> getObservableAndroidActivitiesList() {
                return Collections.unmodifiableList(((NativeConfiguration) this.instance).getObservableAndroidActivitiesList());
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public ByteString getObservableViewControllers(int r3) {
                return ((NativeConfiguration) this.instance).getObservableViewControllers(r3);
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public int getObservableViewControllersCount() {
                return ((NativeConfiguration) this.instance).getObservableViewControllersCount();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public List<ByteString> getObservableViewControllersList() {
                return Collections.unmodifiableList(((NativeConfiguration) this.instance).getObservableViewControllersList());
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public RequestPolicy getOperativeEventPolicy() {
                return ((NativeConfiguration) this.instance).getOperativeEventPolicy();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public int getOptimisticInitDelayMs() {
                return ((NativeConfiguration) this.instance).getOptimisticInitDelayMs();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public RequestPolicy getOtherPolicy() {
                return ((NativeConfiguration) this.instance).getOtherPolicy();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public int getOverwriteIntentFlagActivity() {
                return ((NativeConfiguration) this.instance).getOverwriteIntentFlagActivity();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasAccelerometerCollection() {
                return ((NativeConfiguration) this.instance).hasAccelerometerCollection();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasAdOperations() {
                return ((NativeConfiguration) this.instance).hasAdOperations();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasAdPolicy() {
                return ((NativeConfiguration) this.instance).hasAdPolicy();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasCachedAssetsConfiguration() {
                return ((NativeConfiguration) this.instance).hasCachedAssetsConfiguration();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasCachedWebviewFilesConfiguration() {
                return ((NativeConfiguration) this.instance).hasCachedWebviewFilesConfiguration();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasDebugSettings() {
                return ((NativeConfiguration) this.instance).hasDebugSettings();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasDiagnosticEvents() {
                return ((NativeConfiguration) this.instance).hasDiagnosticEvents();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasDownloadPolicy() {
                return ((NativeConfiguration) this.instance).hasDownloadPolicy();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasFeatureFlags() {
                return ((NativeConfiguration) this.instance).hasFeatureFlags();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasInitPolicy() {
                return ((NativeConfiguration) this.instance).hasInitPolicy();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasLevelPlayAppKey() {
                return ((NativeConfiguration) this.instance).hasLevelPlayAppKey();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasOperativeEventPolicy() {
                return ((NativeConfiguration) this.instance).hasOperativeEventPolicy();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasOptimisticInitDelayMs() {
                return ((NativeConfiguration) this.instance).hasOptimisticInitDelayMs();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
            public boolean hasOtherPolicy() {
                return ((NativeConfiguration) this.instance).hasOtherPolicy();
            }

            public Builder mergeAccelerometerCollection(AccelerometerCollectionConfiguration r3) {
                copyOnWrite();
                NativeConfiguration.access$14700((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder mergeAdOperations(AdOperationsConfiguration r3) {
                copyOnWrite();
                NativeConfiguration.access$9600((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder mergeAdPolicy(RequestPolicy r3) {
                copyOnWrite();
                NativeConfiguration.access$8700((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder mergeCachedAssetsConfiguration(CachedAssetsConfiguration r3) {
                copyOnWrite();
                NativeConfiguration.access$11100((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder mergeCachedWebviewFilesConfiguration(CachedAssetsConfiguration r3) {
                copyOnWrite();
                NativeConfiguration.access$11800((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder mergeDebugSettings(DebugSettings r3) {
                copyOnWrite();
                NativeConfiguration.access$12700((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder mergeDiagnosticEvents(DiagnosticEventsConfiguration r3) {
                copyOnWrite();
                NativeConfiguration.access$8100((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder mergeDownloadPolicy(RequestPolicy r3) {
                copyOnWrite();
                NativeConfiguration.access$12400((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder mergeFeatureFlags(FeatureFlags r3) {
                copyOnWrite();
                NativeConfiguration.access$9900((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder mergeInitPolicy(RequestPolicy r3) {
                copyOnWrite();
                NativeConfiguration.access$8400((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder mergeOperativeEventPolicy(RequestPolicy r3) {
                copyOnWrite();
                NativeConfiguration.access$9000((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder mergeOtherPolicy(RequestPolicy r3) {
                copyOnWrite();
                NativeConfiguration.access$9300((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setAccelerometerCollection(AccelerometerCollectionConfiguration r3) {
                copyOnWrite();
                NativeConfiguration.access$14600((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setAdOperations(AdOperationsConfiguration r3) {
                copyOnWrite();
                NativeConfiguration.access$9500((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setAdPolicy(RequestPolicy r3) {
                copyOnWrite();
                NativeConfiguration.access$8600((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setAdditionalStorePackages(int r3, String r4) {
                copyOnWrite();
                NativeConfiguration.access$10500((NativeConfiguration) this.instance, r3, r4);
                return this;
            }

            public Builder setCachedAssetsConfiguration(CachedAssetsConfiguration r3) {
                copyOnWrite();
                NativeConfiguration.access$11000((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setCachedWebviewFilesConfiguration(CachedAssetsConfiguration r3) {
                copyOnWrite();
                NativeConfiguration.access$11700((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setDebugSettings(DebugSettings r3) {
                copyOnWrite();
                NativeConfiguration.access$12600((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setDefaultShowCompletionState(ShowCompletionState r3) {
                copyOnWrite();
                NativeConfiguration.access$12100((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setDefaultShowCompletionStateValue(int r3) {
                copyOnWrite();
                NativeConfiguration.access$12000((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setDiagnosticEvents(DiagnosticEventsConfiguration r3) {
                copyOnWrite();
                NativeConfiguration.access$8000((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setDownloadPolicy(RequestPolicy r3) {
                copyOnWrite();
                NativeConfiguration.access$12300((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setEnableIapEvent(boolean r3) {
                copyOnWrite();
                NativeConfiguration.access$10100((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setEnableOm(boolean r3) {
                copyOnWrite();
                NativeConfiguration.access$10300((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setFeatureFlags(FeatureFlags r3) {
                copyOnWrite();
                NativeConfiguration.access$9800((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setInitPolicy(RequestPolicy r3) {
                copyOnWrite();
                NativeConfiguration.access$8300((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setLevelPlayAppKey(String r3) {
                copyOnWrite();
                NativeConfiguration.access$14300((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setLevelPlayAppKeyBytes(ByteString r3) {
                copyOnWrite();
                NativeConfiguration.access$14500((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setMaxExtrasSizeKb(int r3) {
                copyOnWrite();
                NativeConfiguration.access$12900((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setMaxReceiptSizeMb(int r3) {
                copyOnWrite();
                NativeConfiguration.access$13100((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setMonitoringIds(int r3, int r4) {
                copyOnWrite();
                NativeConfiguration.access$13900((NativeConfiguration) this.instance, r3, r4);
                return this;
            }

            public Builder setObservableAndroidActivities(int r3, ByteString r4) {
                copyOnWrite();
                NativeConfiguration.access$11300((NativeConfiguration) this.instance, r3, r4);
                return this;
            }

            public Builder setObservableViewControllers(int r3, ByteString r4) {
                copyOnWrite();
                NativeConfiguration.access$13500((NativeConfiguration) this.instance, r3, r4);
                return this;
            }

            public Builder setOperativeEventPolicy(RequestPolicy r3) {
                copyOnWrite();
                NativeConfiguration.access$8900((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setOptimisticInitDelayMs(int r3) {
                copyOnWrite();
                NativeConfiguration.access$14900((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setOtherPolicy(RequestPolicy r3) {
                copyOnWrite();
                NativeConfiguration.access$9200((NativeConfiguration) this.instance, r3);
                return this;
            }

            public Builder setOverwriteIntentFlagActivity(int r3) {
                copyOnWrite();
                NativeConfiguration.access$13300((NativeConfiguration) this.instance, r3);
                return this;
            }

            private Builder() {
                super(NativeConfiguration.access$7900());
            }

            public Builder setAccelerometerCollection(AccelerometerCollectionConfiguration.Builder r3) {
                copyOnWrite();
                NativeConfiguration.access$14600((NativeConfiguration) this.instance, r3.build());
                return this;
            }

            public Builder setAdOperations(AdOperationsConfiguration.Builder r3) {
                copyOnWrite();
                NativeConfiguration.access$9500((NativeConfiguration) this.instance, r3.build());
                return this;
            }

            public Builder setAdPolicy(RequestPolicy.Builder r3) {
                copyOnWrite();
                NativeConfiguration.access$8600((NativeConfiguration) this.instance, r3.build());
                return this;
            }

            public Builder setCachedAssetsConfiguration(CachedAssetsConfiguration.Builder r3) {
                copyOnWrite();
                NativeConfiguration.access$11000((NativeConfiguration) this.instance, r3.build());
                return this;
            }

            public Builder setCachedWebviewFilesConfiguration(CachedAssetsConfiguration.Builder r3) {
                copyOnWrite();
                NativeConfiguration.access$11700((NativeConfiguration) this.instance, r3.build());
                return this;
            }

            public Builder setDebugSettings(DebugSettings.Builder r3) {
                copyOnWrite();
                NativeConfiguration.access$12600((NativeConfiguration) this.instance, r3.build());
                return this;
            }

            public Builder setDiagnosticEvents(DiagnosticEventsConfiguration.Builder r3) {
                copyOnWrite();
                NativeConfiguration.access$8000((NativeConfiguration) this.instance, r3.build());
                return this;
            }

            public Builder setDownloadPolicy(RequestPolicy.Builder r3) {
                copyOnWrite();
                NativeConfiguration.access$12300((NativeConfiguration) this.instance, r3.build());
                return this;
            }

            public Builder setFeatureFlags(FeatureFlags.Builder r3) {
                copyOnWrite();
                NativeConfiguration.access$9800((NativeConfiguration) this.instance, r3.build());
                return this;
            }

            public Builder setInitPolicy(RequestPolicy.Builder r3) {
                copyOnWrite();
                NativeConfiguration.access$8300((NativeConfiguration) this.instance, r3.build());
                return this;
            }

            public Builder setOperativeEventPolicy(RequestPolicy.Builder r3) {
                copyOnWrite();
                NativeConfiguration.access$8900((NativeConfiguration) this.instance, r3.build());
                return this;
            }

            public Builder setOtherPolicy(RequestPolicy.Builder r3) {
                copyOnWrite();
                NativeConfiguration.access$9200((NativeConfiguration) this.instance, r3.build());
                return this;
            }
        }

        static {
            NativeConfiguration r3 = new NativeConfiguration();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(NativeConfiguration.class, r3);
        }

        private NativeConfiguration() {
            this.monitoringIdsMemoizedSerializedSize = -1;
            this.additionalStorePackages_ = GeneratedMessageLite.emptyProtobufList();
            this.observableAndroidActivities_ = GeneratedMessageLite.emptyProtobufList();
            this.observableViewControllers_ = GeneratedMessageLite.emptyProtobufList();
            this.monitoringIds_ = GeneratedMessageLite.emptyIntList();
            this.levelPlayAppKey_ = "";
        }

        static /* synthetic */ void access$10000(NativeConfiguration r3) {
            r3.clearFeatureFlags();
        }

        static /* synthetic */ void access$10100(NativeConfiguration r3, boolean r4) {
            r3.setEnableIapEvent(r4);
        }

        static /* synthetic */ void access$10200(NativeConfiguration r3) {
            r3.clearEnableIapEvent();
        }

        static /* synthetic */ void access$10300(NativeConfiguration r3, boolean r4) {
            r3.setEnableOm(r4);
        }

        static /* synthetic */ void access$10400(NativeConfiguration r3) {
            r3.clearEnableOm();
        }

        static /* synthetic */ void access$10500(NativeConfiguration r3, int r4, String r5) {
            r3.setAdditionalStorePackages(r4, r5);
        }

        static /* synthetic */ void access$10600(NativeConfiguration r3, String r4) {
            r3.addAdditionalStorePackages(r4);
        }

        static /* synthetic */ void access$10700(NativeConfiguration r3, Iterable r4) {
            r3.addAllAdditionalStorePackages(r4);
        }

        static /* synthetic */ void access$10800(NativeConfiguration r3) {
            r3.clearAdditionalStorePackages();
        }

        static /* synthetic */ void access$10900(NativeConfiguration r3, ByteString r4) {
            r3.addAdditionalStorePackagesBytes(r4);
        }

        static /* synthetic */ void access$11000(NativeConfiguration r3, CachedAssetsConfiguration r4) {
            r3.setCachedAssetsConfiguration(r4);
        }

        static /* synthetic */ void access$11100(NativeConfiguration r3, CachedAssetsConfiguration r4) {
            r3.mergeCachedAssetsConfiguration(r4);
        }

        static /* synthetic */ void access$11200(NativeConfiguration r3) {
            r3.clearCachedAssetsConfiguration();
        }

        static /* synthetic */ void access$11300(NativeConfiguration r3, int r4, ByteString r5) {
            r3.setObservableAndroidActivities(r4, r5);
        }

        static /* synthetic */ void access$11400(NativeConfiguration r3, ByteString r4) {
            r3.addObservableAndroidActivities(r4);
        }

        static /* synthetic */ void access$11500(NativeConfiguration r3, Iterable r4) {
            r3.addAllObservableAndroidActivities(r4);
        }

        static /* synthetic */ void access$11600(NativeConfiguration r3) {
            r3.clearObservableAndroidActivities();
        }

        static /* synthetic */ void access$11700(NativeConfiguration r3, CachedAssetsConfiguration r4) {
            r3.setCachedWebviewFilesConfiguration(r4);
        }

        static /* synthetic */ void access$11800(NativeConfiguration r3, CachedAssetsConfiguration r4) {
            r3.mergeCachedWebviewFilesConfiguration(r4);
        }

        static /* synthetic */ void access$11900(NativeConfiguration r3) {
            r3.clearCachedWebviewFilesConfiguration();
        }

        static /* synthetic */ void access$12000(NativeConfiguration r3, int r4) {
            r3.setDefaultShowCompletionStateValue(r4);
        }

        static /* synthetic */ void access$12100(NativeConfiguration r3, ShowCompletionState r4) {
            r3.setDefaultShowCompletionState(r4);
        }

        static /* synthetic */ void access$12200(NativeConfiguration r3) {
            r3.clearDefaultShowCompletionState();
        }

        static /* synthetic */ void access$12300(NativeConfiguration r3, RequestPolicy r4) {
            r3.setDownloadPolicy(r4);
        }

        static /* synthetic */ void access$12400(NativeConfiguration r3, RequestPolicy r4) {
            r3.mergeDownloadPolicy(r4);
        }

        static /* synthetic */ void access$12500(NativeConfiguration r3) {
            r3.clearDownloadPolicy();
        }

        static /* synthetic */ void access$12600(NativeConfiguration r3, DebugSettings r4) {
            r3.setDebugSettings(r4);
        }

        static /* synthetic */ void access$12700(NativeConfiguration r3, DebugSettings r4) {
            r3.mergeDebugSettings(r4);
        }

        static /* synthetic */ void access$12800(NativeConfiguration r3) {
            r3.clearDebugSettings();
        }

        static /* synthetic */ void access$12900(NativeConfiguration r3, int r4) {
            r3.setMaxExtrasSizeKb(r4);
        }

        static /* synthetic */ void access$13000(NativeConfiguration r3) {
            r3.clearMaxExtrasSizeKb();
        }

        static /* synthetic */ void access$13100(NativeConfiguration r3, int r4) {
            r3.setMaxReceiptSizeMb(r4);
        }

        static /* synthetic */ void access$13200(NativeConfiguration r3) {
            r3.clearMaxReceiptSizeMb();
        }

        static /* synthetic */ void access$13300(NativeConfiguration r3, int r4) {
            r3.setOverwriteIntentFlagActivity(r4);
        }

        static /* synthetic */ void access$13400(NativeConfiguration r3) {
            r3.clearOverwriteIntentFlagActivity();
        }

        static /* synthetic */ void access$13500(NativeConfiguration r3, int r4, ByteString r5) {
            r3.setObservableViewControllers(r4, r5);
        }

        static /* synthetic */ void access$13600(NativeConfiguration r3, ByteString r4) {
            r3.addObservableViewControllers(r4);
        }

        static /* synthetic */ void access$13700(NativeConfiguration r3, Iterable r4) {
            r3.addAllObservableViewControllers(r4);
        }

        static /* synthetic */ void access$13800(NativeConfiguration r3) {
            r3.clearObservableViewControllers();
        }

        static /* synthetic */ void access$13900(NativeConfiguration r3, int r4, int r5) {
            r3.setMonitoringIds(r4, r5);
        }

        static /* synthetic */ void access$14000(NativeConfiguration r3, int r4) {
            r3.addMonitoringIds(r4);
        }

        static /* synthetic */ void access$14100(NativeConfiguration r3, Iterable r4) {
            r3.addAllMonitoringIds(r4);
        }

        static /* synthetic */ void access$14200(NativeConfiguration r3) {
            r3.clearMonitoringIds();
        }

        static /* synthetic */ void access$14300(NativeConfiguration r3, String r4) {
            r3.setLevelPlayAppKey(r4);
        }

        static /* synthetic */ void access$14400(NativeConfiguration r3) {
            r3.clearLevelPlayAppKey();
        }

        static /* synthetic */ void access$14500(NativeConfiguration r3, ByteString r4) {
            r3.setLevelPlayAppKeyBytes(r4);
        }

        static /* synthetic */ void access$14600(NativeConfiguration r3, AccelerometerCollectionConfiguration r4) {
            r3.setAccelerometerCollection(r4);
        }

        static /* synthetic */ void access$14700(NativeConfiguration r3, AccelerometerCollectionConfiguration r4) {
            r3.mergeAccelerometerCollection(r4);
        }

        static /* synthetic */ void access$14800(NativeConfiguration r3) {
            r3.clearAccelerometerCollection();
        }

        static /* synthetic */ void access$14900(NativeConfiguration r3, int r4) {
            r3.setOptimisticInitDelayMs(r4);
        }

        static /* synthetic */ void access$15000(NativeConfiguration r3) {
            r3.clearOptimisticInitDelayMs();
        }

        static /* synthetic */ NativeConfiguration access$7900() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$8000(NativeConfiguration r3, DiagnosticEventsConfiguration r4) {
            r3.setDiagnosticEvents(r4);
        }

        static /* synthetic */ void access$8100(NativeConfiguration r3, DiagnosticEventsConfiguration r4) {
            r3.mergeDiagnosticEvents(r4);
        }

        static /* synthetic */ void access$8200(NativeConfiguration r3) {
            r3.clearDiagnosticEvents();
        }

        static /* synthetic */ void access$8300(NativeConfiguration r3, RequestPolicy r4) {
            r3.setInitPolicy(r4);
        }

        static /* synthetic */ void access$8400(NativeConfiguration r3, RequestPolicy r4) {
            r3.mergeInitPolicy(r4);
        }

        static /* synthetic */ void access$8500(NativeConfiguration r3) {
            r3.clearInitPolicy();
        }

        static /* synthetic */ void access$8600(NativeConfiguration r3, RequestPolicy r4) {
            r3.setAdPolicy(r4);
        }

        static /* synthetic */ void access$8700(NativeConfiguration r3, RequestPolicy r4) {
            r3.mergeAdPolicy(r4);
        }

        static /* synthetic */ void access$8800(NativeConfiguration r3) {
            r3.clearAdPolicy();
        }

        static /* synthetic */ void access$8900(NativeConfiguration r3, RequestPolicy r4) {
            r3.setOperativeEventPolicy(r4);
        }

        static /* synthetic */ void access$9000(NativeConfiguration r3, RequestPolicy r4) {
            r3.mergeOperativeEventPolicy(r4);
        }

        static /* synthetic */ void access$9100(NativeConfiguration r3) {
            r3.clearOperativeEventPolicy();
        }

        static /* synthetic */ void access$9200(NativeConfiguration r3, RequestPolicy r4) {
            r3.setOtherPolicy(r4);
        }

        static /* synthetic */ void access$9300(NativeConfiguration r3, RequestPolicy r4) {
            r3.mergeOtherPolicy(r4);
        }

        static /* synthetic */ void access$9400(NativeConfiguration r3) {
            r3.clearOtherPolicy();
        }

        static /* synthetic */ void access$9500(NativeConfiguration r3, AdOperationsConfiguration r4) {
            r3.setAdOperations(r4);
        }

        static /* synthetic */ void access$9600(NativeConfiguration r3, AdOperationsConfiguration r4) {
            r3.mergeAdOperations(r4);
        }

        static /* synthetic */ void access$9700(NativeConfiguration r3) {
            r3.clearAdOperations();
        }

        static /* synthetic */ void access$9800(NativeConfiguration r3, FeatureFlags r4) {
            r3.setFeatureFlags(r4);
        }

        static /* synthetic */ void access$9900(NativeConfiguration r3, FeatureFlags r4) {
            r3.mergeFeatureFlags(r4);
        }

        private void addAdditionalStorePackages(String r3) {
            r3.getClass();
            ensureAdditionalStorePackagesIsMutable();
            this.additionalStorePackages_.add(r3);
        }

        private void addAdditionalStorePackagesBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            ensureAdditionalStorePackagesIsMutable();
            this.additionalStorePackages_.add(r3.toStringUtf8());
        }

        private void addAllAdditionalStorePackages(Iterable<String> r3) {
            ensureAdditionalStorePackagesIsMutable();
            AbstractMessageLite.addAll(r3, this.additionalStorePackages_);
        }

        private void addAllMonitoringIds(Iterable<? extends Integer> r3) {
            ensureMonitoringIdsIsMutable();
            AbstractMessageLite.addAll(r3, this.monitoringIds_);
        }

        private void addAllObservableAndroidActivities(Iterable<? extends ByteString> r3) {
            ensureObservableAndroidActivitiesIsMutable();
            AbstractMessageLite.addAll(r3, this.observableAndroidActivities_);
        }

        private void addAllObservableViewControllers(Iterable<? extends ByteString> r3) {
            ensureObservableViewControllersIsMutable();
            AbstractMessageLite.addAll(r3, this.observableViewControllers_);
        }

        private void addMonitoringIds(int r3) {
            ensureMonitoringIdsIsMutable();
            this.monitoringIds_.addInt(r3);
        }

        private void addObservableAndroidActivities(ByteString r3) {
            r3.getClass();
            ensureObservableAndroidActivitiesIsMutable();
            this.observableAndroidActivities_.add(r3);
        }

        private void addObservableViewControllers(ByteString r3) {
            r3.getClass();
            ensureObservableViewControllersIsMutable();
            this.observableViewControllers_.add(r3);
        }

        private void clearAccelerometerCollection() {
            this.accelerometerCollection_ = null;
            this.bitField0_ &= -4097;
        }

        private void clearAdOperations() {
            this.adOperations_ = null;
            this.bitField0_ &= -33;
        }

        private void clearAdPolicy() {
            this.adPolicy_ = null;
            this.bitField0_ &= -5;
        }

        private void clearAdditionalStorePackages() {
            this.additionalStorePackages_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void clearCachedAssetsConfiguration() {
            this.cachedAssetsConfiguration_ = null;
            this.bitField0_ &= -129;
        }

        private void clearCachedWebviewFilesConfiguration() {
            this.cachedWebviewFilesConfiguration_ = null;
            this.bitField0_ &= -257;
        }

        private void clearDebugSettings() {
            this.debugSettings_ = null;
            this.bitField0_ &= -1025;
        }

        private void clearDefaultShowCompletionState() {
            this.defaultShowCompletionState_ = 0;
        }

        private void clearDiagnosticEvents() {
            this.diagnosticEvents_ = null;
            this.bitField0_ &= -2;
        }

        private void clearDownloadPolicy() {
            this.downloadPolicy_ = null;
            this.bitField0_ &= -513;
        }

        private void clearEnableIapEvent() {
            this.enableIapEvent_ = false;
        }

        private void clearEnableOm() {
            this.enableOm_ = false;
        }

        private void clearFeatureFlags() {
            this.featureFlags_ = null;
            this.bitField0_ &= -65;
        }

        private void clearInitPolicy() {
            this.initPolicy_ = null;
            this.bitField0_ &= -3;
        }

        private void clearLevelPlayAppKey() {
            this.bitField0_ &= -2049;
            this.levelPlayAppKey_ = getDefaultInstance().getLevelPlayAppKey();
        }

        private void clearMaxExtrasSizeKb() {
            this.maxExtrasSizeKb_ = 0;
        }

        private void clearMaxReceiptSizeMb() {
            this.maxReceiptSizeMb_ = 0;
        }

        private void clearMonitoringIds() {
            this.monitoringIds_ = GeneratedMessageLite.emptyIntList();
        }

        private void clearObservableAndroidActivities() {
            this.observableAndroidActivities_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void clearObservableViewControllers() {
            this.observableViewControllers_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void clearOperativeEventPolicy() {
            this.operativeEventPolicy_ = null;
            this.bitField0_ &= -9;
        }

        private void clearOptimisticInitDelayMs() {
            this.bitField0_ &= -8193;
            this.optimisticInitDelayMs_ = 0;
        }

        private void clearOtherPolicy() {
            this.otherPolicy_ = null;
            this.bitField0_ &= -17;
        }

        private void clearOverwriteIntentFlagActivity() {
            this.overwriteIntentFlagActivity_ = 0;
        }

        private void ensureAdditionalStorePackagesIsMutable() {
            Internal.ProtobufList<String> r3 = this.additionalStorePackages_;
            if (r3.isModifiable() == true) goto L6;
            this.additionalStorePackages_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        private void ensureMonitoringIdsIsMutable() {
            Internal.IntList r3 = this.monitoringIds_;
            if (r3.isModifiable() == true) goto L6;
            this.monitoringIds_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        private void ensureObservableAndroidActivitiesIsMutable() {
            Internal.ProtobufList<ByteString> r3 = this.observableAndroidActivities_;
            if (r3.isModifiable() == true) goto L6;
            this.observableAndroidActivities_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        private void ensureObservableViewControllersIsMutable() {
            Internal.ProtobufList<ByteString> r3 = this.observableViewControllers_;
            if (r3.isModifiable() == true) goto L6;
            this.observableViewControllers_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        public static NativeConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeAccelerometerCollection(AccelerometerCollectionConfiguration r3) {
            r3.getClass();
            AccelerometerCollectionConfiguration r4 = this.accelerometerCollection_;
            if (r4 != null) goto L5;
        L7:
            this.accelerometerCollection_ = r3;
        L8:
            this.bitField0_ |= 4096;
            return;
        L5:
            if (r4 == AccelerometerCollectionConfiguration.getDefaultInstance()) goto L7;
            this.accelerometerCollection_ = AccelerometerCollectionConfiguration.newBuilder(this.accelerometerCollection_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeAdOperations(AdOperationsConfiguration r3) {
            r3.getClass();
            AdOperationsConfiguration r4 = this.adOperations_;
            if (r4 != null) goto L5;
        L7:
            this.adOperations_ = r3;
        L8:
            this.bitField0_ |= 32;
            return;
        L5:
            if (r4 == AdOperationsConfiguration.getDefaultInstance()) goto L7;
            this.adOperations_ = AdOperationsConfiguration.newBuilder(this.adOperations_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeAdPolicy(RequestPolicy r3) {
            r3.getClass();
            RequestPolicy r4 = this.adPolicy_;
            if (r4 != null) goto L5;
        L7:
            this.adPolicy_ = r3;
        L8:
            this.bitField0_ |= 4;
            return;
        L5:
            if (r4 == RequestPolicy.getDefaultInstance()) goto L7;
            this.adPolicy_ = RequestPolicy.newBuilder(this.adPolicy_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeCachedAssetsConfiguration(CachedAssetsConfiguration r3) {
            r3.getClass();
            CachedAssetsConfiguration r4 = this.cachedAssetsConfiguration_;
            if (r4 != null) goto L5;
        L7:
            this.cachedAssetsConfiguration_ = r3;
        L8:
            this.bitField0_ |= 128;
            return;
        L5:
            if (r4 == CachedAssetsConfiguration.getDefaultInstance()) goto L7;
            this.cachedAssetsConfiguration_ = CachedAssetsConfiguration.newBuilder(this.cachedAssetsConfiguration_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeCachedWebviewFilesConfiguration(CachedAssetsConfiguration r3) {
            r3.getClass();
            CachedAssetsConfiguration r4 = this.cachedWebviewFilesConfiguration_;
            if (r4 != null) goto L5;
        L7:
            this.cachedWebviewFilesConfiguration_ = r3;
        L8:
            this.bitField0_ |= 256;
            return;
        L5:
            if (r4 == CachedAssetsConfiguration.getDefaultInstance()) goto L7;
            this.cachedWebviewFilesConfiguration_ = CachedAssetsConfiguration.newBuilder(this.cachedWebviewFilesConfiguration_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeDebugSettings(DebugSettings r3) {
            r3.getClass();
            DebugSettings r4 = this.debugSettings_;
            if (r4 != null) goto L5;
        L7:
            this.debugSettings_ = r3;
        L8:
            this.bitField0_ |= 1024;
            return;
        L5:
            if (r4 == DebugSettings.getDefaultInstance()) goto L7;
            this.debugSettings_ = DebugSettings.newBuilder(this.debugSettings_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeDiagnosticEvents(DiagnosticEventsConfiguration r3) {
            r3.getClass();
            DiagnosticEventsConfiguration r4 = this.diagnosticEvents_;
            if (r4 != null) goto L5;
        L7:
            this.diagnosticEvents_ = r3;
        L8:
            this.bitField0_ |= 1;
            return;
        L5:
            if (r4 == DiagnosticEventsConfiguration.getDefaultInstance()) goto L7;
            this.diagnosticEvents_ = DiagnosticEventsConfiguration.newBuilder(this.diagnosticEvents_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeDownloadPolicy(RequestPolicy r3) {
            r3.getClass();
            RequestPolicy r4 = this.downloadPolicy_;
            if (r4 != null) goto L5;
        L7:
            this.downloadPolicy_ = r3;
        L8:
            this.bitField0_ |= 512;
            return;
        L5:
            if (r4 == RequestPolicy.getDefaultInstance()) goto L7;
            this.downloadPolicy_ = RequestPolicy.newBuilder(this.downloadPolicy_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeFeatureFlags(FeatureFlags r3) {
            r3.getClass();
            FeatureFlags r4 = this.featureFlags_;
            if (r4 != null) goto L5;
        L7:
            this.featureFlags_ = r3;
        L8:
            this.bitField0_ |= 64;
            return;
        L5:
            if (r4 == FeatureFlags.getDefaultInstance()) goto L7;
            this.featureFlags_ = FeatureFlags.newBuilder(this.featureFlags_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeInitPolicy(RequestPolicy r3) {
            r3.getClass();
            RequestPolicy r4 = this.initPolicy_;
            if (r4 != null) goto L5;
        L7:
            this.initPolicy_ = r3;
        L8:
            this.bitField0_ |= 2;
            return;
        L5:
            if (r4 == RequestPolicy.getDefaultInstance()) goto L7;
            this.initPolicy_ = RequestPolicy.newBuilder(this.initPolicy_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeOperativeEventPolicy(RequestPolicy r3) {
            r3.getClass();
            RequestPolicy r4 = this.operativeEventPolicy_;
            if (r4 != null) goto L5;
        L7:
            this.operativeEventPolicy_ = r3;
        L8:
            this.bitField0_ |= 8;
            return;
        L5:
            if (r4 == RequestPolicy.getDefaultInstance()) goto L7;
            this.operativeEventPolicy_ = RequestPolicy.newBuilder(this.operativeEventPolicy_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeOtherPolicy(RequestPolicy r3) {
            r3.getClass();
            RequestPolicy r4 = this.otherPolicy_;
            if (r4 != null) goto L5;
        L7:
            this.otherPolicy_ = r3;
        L8:
            this.bitField0_ |= 16;
            return;
        L5:
            if (r4 == RequestPolicy.getDefaultInstance()) goto L7;
            this.otherPolicy_ = RequestPolicy.newBuilder(this.otherPolicy_).mergeFrom(r3).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static NativeConfiguration parseDelimitedFrom(InputStream r3) throws IOException {
            return (NativeConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static NativeConfiguration parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (NativeConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<NativeConfiguration> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAccelerometerCollection(AccelerometerCollectionConfiguration r3) {
            r3.getClass();
            this.accelerometerCollection_ = r3;
            this.bitField0_ |= 4096;
        }

        private void setAdOperations(AdOperationsConfiguration r3) {
            r3.getClass();
            this.adOperations_ = r3;
            this.bitField0_ |= 32;
        }

        private void setAdPolicy(RequestPolicy r3) {
            r3.getClass();
            this.adPolicy_ = r3;
            this.bitField0_ |= 4;
        }

        private void setAdditionalStorePackages(int r3, String r4) {
            r4.getClass();
            ensureAdditionalStorePackagesIsMutable();
            this.additionalStorePackages_.set(r3, r4);
        }

        private void setCachedAssetsConfiguration(CachedAssetsConfiguration r3) {
            r3.getClass();
            this.cachedAssetsConfiguration_ = r3;
            this.bitField0_ |= 128;
        }

        private void setCachedWebviewFilesConfiguration(CachedAssetsConfiguration r3) {
            r3.getClass();
            this.cachedWebviewFilesConfiguration_ = r3;
            this.bitField0_ |= 256;
        }

        private void setDebugSettings(DebugSettings r3) {
            r3.getClass();
            this.debugSettings_ = r3;
            this.bitField0_ |= 1024;
        }

        private void setDefaultShowCompletionState(ShowCompletionState r3) {
            this.defaultShowCompletionState_ = r3.getNumber();
        }

        private void setDefaultShowCompletionStateValue(int r3) {
            this.defaultShowCompletionState_ = r3;
        }

        private void setDiagnosticEvents(DiagnosticEventsConfiguration r3) {
            r3.getClass();
            this.diagnosticEvents_ = r3;
            this.bitField0_ |= 1;
        }

        private void setDownloadPolicy(RequestPolicy r3) {
            r3.getClass();
            this.downloadPolicy_ = r3;
            this.bitField0_ |= 512;
        }

        private void setEnableIapEvent(boolean r3) {
            this.enableIapEvent_ = r3;
        }

        private void setEnableOm(boolean r3) {
            this.enableOm_ = r3;
        }

        private void setFeatureFlags(FeatureFlags r3) {
            r3.getClass();
            this.featureFlags_ = r3;
            this.bitField0_ |= 64;
        }

        private void setInitPolicy(RequestPolicy r3) {
            r3.getClass();
            this.initPolicy_ = r3;
            this.bitField0_ |= 2;
        }

        private void setLevelPlayAppKey(String r3) {
            r3.getClass();
            this.bitField0_ |= 2048;
            this.levelPlayAppKey_ = r3;
        }

        private void setLevelPlayAppKeyBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.levelPlayAppKey_ = r3.toStringUtf8();
            this.bitField0_ |= 2048;
        }

        private void setMaxExtrasSizeKb(int r3) {
            this.maxExtrasSizeKb_ = r3;
        }

        private void setMaxReceiptSizeMb(int r3) {
            this.maxReceiptSizeMb_ = r3;
        }

        private void setMonitoringIds(int r3, int r4) {
            ensureMonitoringIdsIsMutable();
            this.monitoringIds_.setInt(r3, r4);
        }

        private void setObservableAndroidActivities(int r3, ByteString r4) {
            r4.getClass();
            ensureObservableAndroidActivitiesIsMutable();
            this.observableAndroidActivities_.set(r3, r4);
        }

        private void setObservableViewControllers(int r3, ByteString r4) {
            r4.getClass();
            ensureObservableViewControllersIsMutable();
            this.observableViewControllers_.set(r3, r4);
        }

        private void setOperativeEventPolicy(RequestPolicy r3) {
            r3.getClass();
            this.operativeEventPolicy_ = r3;
            this.bitField0_ |= 8;
        }

        private void setOptimisticInitDelayMs(int r3) {
            this.bitField0_ |= 8192;
            this.optimisticInitDelayMs_ = r3;
        }

        private void setOtherPolicy(RequestPolicy r3) {
            r3.getClass();
            this.otherPolicy_ = r3;
            this.bitField0_ |= 16;
        }

        private void setOverwriteIntentFlagActivity(int r3) {
            this.overwriteIntentFlagActivity_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r28, Object r29, Object r30) {
            AnonymousClass1 r3 = null;
            switch(AnonymousClass1.f81870a[r28.ordinal()]) {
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
            Parser<NativeConfiguration> r4 = PARSER;
            if (r4 == null) goto L12;
            return r4;
        L12:
            monitor-enter(NativeConfiguration.class);
            Parser r5 = PARSER;     // Catch: Throwable -> L16
            if (r5 != null) goto L18;
            r5 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r5;     // Catch: Throwable -> L16
        L18:
            monitor-exit(NativeConfiguration.class);     // Catch: Throwable -> L16
            return r5;
        L16:
            th = move-exception;
            throw th;
        L25:
            NativeConfiguration r6 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r6, "\u0000\u0018\u0000\u0001\u0001\u0018\u0018\u0000\u0004\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\b\u0007\t\u0007\nȚ\u000bဉ\u0007\f\u001c\rဉ\b\u000e\f\u000fဉ\t\u0010ဉ\n\u0011\u0004\u0012\u0004\u0013\u0004\u0014\u001c\u0015'\u0016ለ\u000b\u0017ဉ\f\u0018င\r", new Object[]{"bitField0_", "diagnosticEvents_", "initPolicy_", "adPolicy_", "operativeEventPolicy_", "otherPolicy_", "adOperations_", "featureFlags_", "enableIapEvent_", "enableOm_", "additionalStorePackages_", "cachedAssetsConfiguration_", "observableAndroidActivities_", "cachedWebviewFilesConfiguration_", "defaultShowCompletionState_", "downloadPolicy_", "debugSettings_", "maxExtrasSizeKb_", "maxReceiptSizeMb_", "overwriteIntentFlagActivity_", "observableViewControllers_", "monitoringIds_", "levelPlayAppKey_", "accelerometerCollection_", "optimisticInitDelayMs_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r3);
        L30:
            return new NativeConfiguration();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public AccelerometerCollectionConfiguration getAccelerometerCollection() {
            AccelerometerCollectionConfiguration r3 = this.accelerometerCollection_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return AccelerometerCollectionConfiguration.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public AdOperationsConfiguration getAdOperations() {
            AdOperationsConfiguration r3 = this.adOperations_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return AdOperationsConfiguration.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public RequestPolicy getAdPolicy() {
            RequestPolicy r3 = this.adPolicy_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return RequestPolicy.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public String getAdditionalStorePackages(int r3) {
            return this.additionalStorePackages_.get(r3);
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public ByteString getAdditionalStorePackagesBytes(int r3) {
            return ByteString.copyFromUtf8(this.additionalStorePackages_.get(r3));
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public int getAdditionalStorePackagesCount() {
            return this.additionalStorePackages_.size();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public List<String> getAdditionalStorePackagesList() {
            return this.additionalStorePackages_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public CachedAssetsConfiguration getCachedAssetsConfiguration() {
            CachedAssetsConfiguration r3 = this.cachedAssetsConfiguration_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return CachedAssetsConfiguration.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public CachedAssetsConfiguration getCachedWebviewFilesConfiguration() {
            CachedAssetsConfiguration r3 = this.cachedWebviewFilesConfiguration_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return CachedAssetsConfiguration.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public DebugSettings getDebugSettings() {
            DebugSettings r3 = this.debugSettings_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return DebugSettings.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public ShowCompletionState getDefaultShowCompletionState() {
            ShowCompletionState r3 = ShowCompletionState.forNumber(this.defaultShowCompletionState_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return ShowCompletionState.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public int getDefaultShowCompletionStateValue() {
            return this.defaultShowCompletionState_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public DiagnosticEventsConfiguration getDiagnosticEvents() {
            DiagnosticEventsConfiguration r3 = this.diagnosticEvents_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return DiagnosticEventsConfiguration.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public RequestPolicy getDownloadPolicy() {
            RequestPolicy r3 = this.downloadPolicy_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return RequestPolicy.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean getEnableIapEvent() {
            return this.enableIapEvent_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean getEnableOm() {
            return this.enableOm_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public FeatureFlags getFeatureFlags() {
            FeatureFlags r3 = this.featureFlags_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return FeatureFlags.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public RequestPolicy getInitPolicy() {
            RequestPolicy r3 = this.initPolicy_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return RequestPolicy.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public String getLevelPlayAppKey() {
            return this.levelPlayAppKey_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public ByteString getLevelPlayAppKeyBytes() {
            return ByteString.copyFromUtf8(this.levelPlayAppKey_);
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public int getMaxExtrasSizeKb() {
            return this.maxExtrasSizeKb_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public int getMaxReceiptSizeMb() {
            return this.maxReceiptSizeMb_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public int getMonitoringIds(int r3) {
            return this.monitoringIds_.getInt(r3);
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public int getMonitoringIdsCount() {
            return this.monitoringIds_.size();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public List<Integer> getMonitoringIdsList() {
            return this.monitoringIds_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public ByteString getObservableAndroidActivities(int r3) {
            return this.observableAndroidActivities_.get(r3);
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public int getObservableAndroidActivitiesCount() {
            return this.observableAndroidActivities_.size();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public List<ByteString> getObservableAndroidActivitiesList() {
            return this.observableAndroidActivities_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public ByteString getObservableViewControllers(int r3) {
            return this.observableViewControllers_.get(r3);
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public int getObservableViewControllersCount() {
            return this.observableViewControllers_.size();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public List<ByteString> getObservableViewControllersList() {
            return this.observableViewControllers_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public RequestPolicy getOperativeEventPolicy() {
            RequestPolicy r3 = this.operativeEventPolicy_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return RequestPolicy.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public int getOptimisticInitDelayMs() {
            return this.optimisticInitDelayMs_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public RequestPolicy getOtherPolicy() {
            RequestPolicy r3 = this.otherPolicy_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return RequestPolicy.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public int getOverwriteIntentFlagActivity() {
            return this.overwriteIntentFlagActivity_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasAccelerometerCollection() {
            if ((this.bitField0_ & 4096) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasAdOperations() {
            if ((this.bitField0_ & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasAdPolicy() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasCachedAssetsConfiguration() {
            if ((this.bitField0_ & 128) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasCachedWebviewFilesConfiguration() {
            if ((this.bitField0_ & 256) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasDebugSettings() {
            if ((this.bitField0_ & 1024) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasDiagnosticEvents() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasDownloadPolicy() {
            if ((this.bitField0_ & 512) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasFeatureFlags() {
            if ((this.bitField0_ & 64) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasInitPolicy() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasLevelPlayAppKey() {
            if ((this.bitField0_ & 2048) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasOperativeEventPolicy() {
            if ((this.bitField0_ & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasOptimisticInitDelayMs() {
            if ((this.bitField0_ & 8192) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.NativeConfigurationOrBuilder
        public boolean hasOtherPolicy() {
            if ((this.bitField0_ & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public static Builder newBuilder(NativeConfiguration r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static NativeConfiguration parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (NativeConfiguration) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static NativeConfiguration parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (NativeConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static NativeConfiguration parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (NativeConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static NativeConfiguration parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (NativeConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static NativeConfiguration parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (NativeConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static NativeConfiguration parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (NativeConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static NativeConfiguration parseFrom(InputStream r3) throws IOException {
            return (NativeConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static NativeConfiguration parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (NativeConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static NativeConfiguration parseFrom(CodedInputStream r3) throws IOException {
            return (NativeConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static NativeConfiguration parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (NativeConfiguration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface NativeConfigurationOrBuilder extends MessageLiteOrBuilder {
        AccelerometerCollectionConfiguration getAccelerometerCollection();

        AdOperationsConfiguration getAdOperations();

        RequestPolicy getAdPolicy();

        String getAdditionalStorePackages(int r3);

        ByteString getAdditionalStorePackagesBytes(int r3);

        int getAdditionalStorePackagesCount();

        List<String> getAdditionalStorePackagesList();

        CachedAssetsConfiguration getCachedAssetsConfiguration();

        CachedAssetsConfiguration getCachedWebviewFilesConfiguration();

        DebugSettings getDebugSettings();

        ShowCompletionState getDefaultShowCompletionState();

        int getDefaultShowCompletionStateValue();

        DiagnosticEventsConfiguration getDiagnosticEvents();

        RequestPolicy getDownloadPolicy();

        boolean getEnableIapEvent();

        boolean getEnableOm();

        FeatureFlags getFeatureFlags();

        RequestPolicy getInitPolicy();

        String getLevelPlayAppKey();

        ByteString getLevelPlayAppKeyBytes();

        int getMaxExtrasSizeKb();

        int getMaxReceiptSizeMb();

        int getMonitoringIds(int r3);

        int getMonitoringIdsCount();

        List<Integer> getMonitoringIdsList();

        ByteString getObservableAndroidActivities(int r3);

        int getObservableAndroidActivitiesCount();

        List<ByteString> getObservableAndroidActivitiesList();

        ByteString getObservableViewControllers(int r3);

        int getObservableViewControllersCount();

        List<ByteString> getObservableViewControllersList();

        RequestPolicy getOperativeEventPolicy();

        int getOptimisticInitDelayMs();

        RequestPolicy getOtherPolicy();

        int getOverwriteIntentFlagActivity();

        boolean hasAccelerometerCollection();

        boolean hasAdOperations();

        boolean hasAdPolicy();

        boolean hasCachedAssetsConfiguration();

        boolean hasCachedWebviewFilesConfiguration();

        boolean hasDebugSettings();

        boolean hasDiagnosticEvents();

        boolean hasDownloadPolicy();

        boolean hasFeatureFlags();

        boolean hasInitPolicy();

        boolean hasLevelPlayAppKey();

        boolean hasOperativeEventPolicy();

        boolean hasOptimisticInitDelayMs();

        boolean hasOtherPolicy();
    }

    public static final enum NativeStartMode extends Enum<NativeStartMode> implements Internal.EnumLite {
        private static final /* synthetic */ NativeStartMode[] $VALUES = null;
        public static final NativeStartMode NATIVE_START_MODE_DRY_RUN_ON_DISPLAY = null;
        public static final int NATIVE_START_MODE_DRY_RUN_ON_DISPLAY_VALUE = 2;
        public static final NativeStartMode NATIVE_START_MODE_DRY_RUN_ON_SHOW = null;
        public static final int NATIVE_START_MODE_DRY_RUN_ON_SHOW_VALUE = 1;
        public static final NativeStartMode NATIVE_START_MODE_ON_DISPLAY = null;
        public static final int NATIVE_START_MODE_ON_DISPLAY_VALUE = 4;
        public static final NativeStartMode NATIVE_START_MODE_ON_SHOW = null;
        public static final int NATIVE_START_MODE_ON_SHOW_VALUE = 3;
        public static final NativeStartMode NATIVE_START_MODE_UNSPECIFIED = null;
        public static final int NATIVE_START_MODE_UNSPECIFIED_VALUE = 0;
        public static final NativeStartMode UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<NativeStartMode> internalValueMap = null;
        private final int value;

        private static final class NativeStartModeVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81872a = null;

            static {
                f81872a = new NativeStartModeVerifier();
            }

            private NativeStartModeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (NativeStartMode.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ NativeStartMode[] $values() {
            return new NativeStartMode[]{NATIVE_START_MODE_UNSPECIFIED, NATIVE_START_MODE_DRY_RUN_ON_SHOW, NATIVE_START_MODE_DRY_RUN_ON_DISPLAY, NATIVE_START_MODE_ON_SHOW, NATIVE_START_MODE_ON_DISPLAY, UNRECOGNIZED};
        }

        static {
            NATIVE_START_MODE_UNSPECIFIED = new NativeStartMode("NATIVE_START_MODE_UNSPECIFIED", 0, 0);
            NATIVE_START_MODE_DRY_RUN_ON_SHOW = new NativeStartMode("NATIVE_START_MODE_DRY_RUN_ON_SHOW", 1, 1);
            NATIVE_START_MODE_DRY_RUN_ON_DISPLAY = new NativeStartMode("NATIVE_START_MODE_DRY_RUN_ON_DISPLAY", 2, 2);
            NATIVE_START_MODE_ON_SHOW = new NativeStartMode("NATIVE_START_MODE_ON_SHOW", 3, 3);
            NATIVE_START_MODE_ON_DISPLAY = new NativeStartMode("NATIVE_START_MODE_ON_DISPLAY", 4, 4);
            UNRECOGNIZED = new NativeStartMode("UNRECOGNIZED", 5, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private NativeStartMode(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static NativeStartMode forNumber(int r3) {
            if (r3 == 0) goto L22;
            if (r3 == 1) goto L20;
            if (r3 == 2) goto L18;
            if (r3 == 3) goto L16;
            if (r3 == 4) goto L14;
            return null;
        L14:
            return NATIVE_START_MODE_ON_DISPLAY;
        L16:
            return NATIVE_START_MODE_ON_SHOW;
        L18:
            return NATIVE_START_MODE_DRY_RUN_ON_DISPLAY;
        L20:
            return NATIVE_START_MODE_DRY_RUN_ON_SHOW;
        L22:
            return NATIVE_START_MODE_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<NativeStartMode> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return NativeStartModeVerifier.f81872a;
        }

        public static NativeStartMode valueOf(String r3) {
            return (NativeStartMode) Enum.valueOf(NativeStartMode.class, r3);
        }

        public static NativeStartMode[] values() {
            return (NativeStartMode[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static NativeStartMode valueOf(int r3) {
            return forNumber(r3);
        }
    }

    public static final enum PreShowWebViewStrategy extends Enum<PreShowWebViewStrategy> implements Internal.EnumLite {
        private static final /* synthetic */ PreShowWebViewStrategy[] $VALUES = null;
        public static final PreShowWebViewStrategy PRE_SHOW_WEB_VIEW_STRATEGY_EAGER = null;
        public static final int PRE_SHOW_WEB_VIEW_STRATEGY_EAGER_VALUE = 1;
        public static final PreShowWebViewStrategy PRE_SHOW_WEB_VIEW_STRATEGY_POOL_ACQUIRE_AT_SHOW = null;
        public static final int PRE_SHOW_WEB_VIEW_STRATEGY_POOL_ACQUIRE_AT_SHOW_VALUE = 2;
        public static final PreShowWebViewStrategy PRE_SHOW_WEB_VIEW_STRATEGY_POOL_PRELOAD_ON_LOAD = null;
        public static final int PRE_SHOW_WEB_VIEW_STRATEGY_POOL_PRELOAD_ON_LOAD_VALUE = 3;
        public static final PreShowWebViewStrategy PRE_SHOW_WEB_VIEW_STRATEGY_UNSPECIFIED = null;
        public static final int PRE_SHOW_WEB_VIEW_STRATEGY_UNSPECIFIED_VALUE = 0;
        public static final PreShowWebViewStrategy UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<PreShowWebViewStrategy> internalValueMap = null;
        private final int value;

        private static final class PreShowWebViewStrategyVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81873a = null;

            static {
                f81873a = new PreShowWebViewStrategyVerifier();
            }

            private PreShowWebViewStrategyVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (PreShowWebViewStrategy.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ PreShowWebViewStrategy[] $values() {
            return new PreShowWebViewStrategy[]{PRE_SHOW_WEB_VIEW_STRATEGY_UNSPECIFIED, PRE_SHOW_WEB_VIEW_STRATEGY_EAGER, PRE_SHOW_WEB_VIEW_STRATEGY_POOL_ACQUIRE_AT_SHOW, PRE_SHOW_WEB_VIEW_STRATEGY_POOL_PRELOAD_ON_LOAD, UNRECOGNIZED};
        }

        static {
            PRE_SHOW_WEB_VIEW_STRATEGY_UNSPECIFIED = new PreShowWebViewStrategy("PRE_SHOW_WEB_VIEW_STRATEGY_UNSPECIFIED", 0, 0);
            PRE_SHOW_WEB_VIEW_STRATEGY_EAGER = new PreShowWebViewStrategy("PRE_SHOW_WEB_VIEW_STRATEGY_EAGER", 1, 1);
            PRE_SHOW_WEB_VIEW_STRATEGY_POOL_ACQUIRE_AT_SHOW = new PreShowWebViewStrategy("PRE_SHOW_WEB_VIEW_STRATEGY_POOL_ACQUIRE_AT_SHOW", 2, 2);
            PRE_SHOW_WEB_VIEW_STRATEGY_POOL_PRELOAD_ON_LOAD = new PreShowWebViewStrategy("PRE_SHOW_WEB_VIEW_STRATEGY_POOL_PRELOAD_ON_LOAD", 3, 3);
            UNRECOGNIZED = new PreShowWebViewStrategy("UNRECOGNIZED", 4, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private PreShowWebViewStrategy(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static PreShowWebViewStrategy forNumber(int r3) {
            if (r3 == 0) goto L18;
            if (r3 == 1) goto L16;
            if (r3 == 2) goto L14;
            if (r3 == 3) goto L12;
            return null;
        L12:
            return PRE_SHOW_WEB_VIEW_STRATEGY_POOL_PRELOAD_ON_LOAD;
        L14:
            return PRE_SHOW_WEB_VIEW_STRATEGY_POOL_ACQUIRE_AT_SHOW;
        L16:
            return PRE_SHOW_WEB_VIEW_STRATEGY_EAGER;
        L18:
            return PRE_SHOW_WEB_VIEW_STRATEGY_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<PreShowWebViewStrategy> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return PreShowWebViewStrategyVerifier.f81873a;
        }

        public static PreShowWebViewStrategy valueOf(String r3) {
            return (PreShowWebViewStrategy) Enum.valueOf(PreShowWebViewStrategy.class, r3);
        }

        public static PreShowWebViewStrategy[] values() {
            return (PreShowWebViewStrategy[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static PreShowWebViewStrategy valueOf(int r3) {
            return forNumber(r3);
        }
    }

    public static final class RequestPolicy extends GeneratedMessageLite<RequestPolicy, Builder> implements RequestPolicyOrBuilder {
        private static final RequestPolicy DEFAULT_INSTANCE = null;
        private static volatile Parser<RequestPolicy> PARSER = null;
        public static final int RETRY_POLICY_FIELD_NUMBER = 1;
        public static final int TIMEOUT_POLICY_FIELD_NUMBER = 2;
        private int bitField0_;
        private RequestRetryPolicy retryPolicy_;
        private RequestTimeoutPolicy timeoutPolicy_;

        public static final class Builder extends GeneratedMessageLite.Builder<RequestPolicy, Builder> implements RequestPolicyOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearRetryPolicy() {
                copyOnWrite();
                RequestPolicy.access$2700((RequestPolicy) this.instance);
                return this;
            }

            public Builder clearTimeoutPolicy() {
                copyOnWrite();
                RequestPolicy.access$3000((RequestPolicy) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestPolicyOrBuilder
            public RequestRetryPolicy getRetryPolicy() {
                return ((RequestPolicy) this.instance).getRetryPolicy();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestPolicyOrBuilder
            public RequestTimeoutPolicy getTimeoutPolicy() {
                return ((RequestPolicy) this.instance).getTimeoutPolicy();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestPolicyOrBuilder
            public boolean hasRetryPolicy() {
                return ((RequestPolicy) this.instance).hasRetryPolicy();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestPolicyOrBuilder
            public boolean hasTimeoutPolicy() {
                return ((RequestPolicy) this.instance).hasTimeoutPolicy();
            }

            public Builder mergeRetryPolicy(RequestRetryPolicy r3) {
                copyOnWrite();
                RequestPolicy.access$2600((RequestPolicy) this.instance, r3);
                return this;
            }

            public Builder mergeTimeoutPolicy(RequestTimeoutPolicy r3) {
                copyOnWrite();
                RequestPolicy.access$2900((RequestPolicy) this.instance, r3);
                return this;
            }

            public Builder setRetryPolicy(RequestRetryPolicy r3) {
                copyOnWrite();
                RequestPolicy.access$2500((RequestPolicy) this.instance, r3);
                return this;
            }

            public Builder setTimeoutPolicy(RequestTimeoutPolicy r3) {
                copyOnWrite();
                RequestPolicy.access$2800((RequestPolicy) this.instance, r3);
                return this;
            }

            private Builder() {
                super(RequestPolicy.access$2400());
            }

            public Builder setRetryPolicy(RequestRetryPolicy.Builder r3) {
                copyOnWrite();
                RequestPolicy.access$2500((RequestPolicy) this.instance, r3.build());
                return this;
            }

            public Builder setTimeoutPolicy(RequestTimeoutPolicy.Builder r3) {
                copyOnWrite();
                RequestPolicy.access$2800((RequestPolicy) this.instance, r3.build());
                return this;
            }
        }

        static {
            RequestPolicy r3 = new RequestPolicy();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(RequestPolicy.class, r3);
        }

        private RequestPolicy() {
        }

        static /* synthetic */ RequestPolicy access$2400() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$2500(RequestPolicy r3, RequestRetryPolicy r4) {
            r3.setRetryPolicy(r4);
        }

        static /* synthetic */ void access$2600(RequestPolicy r3, RequestRetryPolicy r4) {
            r3.mergeRetryPolicy(r4);
        }

        static /* synthetic */ void access$2700(RequestPolicy r3) {
            r3.clearRetryPolicy();
        }

        static /* synthetic */ void access$2800(RequestPolicy r3, RequestTimeoutPolicy r4) {
            r3.setTimeoutPolicy(r4);
        }

        static /* synthetic */ void access$2900(RequestPolicy r3, RequestTimeoutPolicy r4) {
            r3.mergeTimeoutPolicy(r4);
        }

        static /* synthetic */ void access$3000(RequestPolicy r3) {
            r3.clearTimeoutPolicy();
        }

        private void clearRetryPolicy() {
            this.retryPolicy_ = null;
            this.bitField0_ &= -2;
        }

        private void clearTimeoutPolicy() {
            this.timeoutPolicy_ = null;
            this.bitField0_ &= -3;
        }

        public static RequestPolicy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeRetryPolicy(RequestRetryPolicy r3) {
            r3.getClass();
            RequestRetryPolicy r4 = this.retryPolicy_;
            if (r4 != null) goto L5;
        L7:
            this.retryPolicy_ = r3;
        L8:
            this.bitField0_ |= 1;
            return;
        L5:
            if (r4 == RequestRetryPolicy.getDefaultInstance()) goto L7;
            this.retryPolicy_ = RequestRetryPolicy.newBuilder(this.retryPolicy_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeTimeoutPolicy(RequestTimeoutPolicy r3) {
            r3.getClass();
            RequestTimeoutPolicy r4 = this.timeoutPolicy_;
            if (r4 != null) goto L5;
        L7:
            this.timeoutPolicy_ = r3;
        L8:
            this.bitField0_ |= 2;
            return;
        L5:
            if (r4 == RequestTimeoutPolicy.getDefaultInstance()) goto L7;
            this.timeoutPolicy_ = RequestTimeoutPolicy.newBuilder(this.timeoutPolicy_).mergeFrom(r3).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static RequestPolicy parseDelimitedFrom(InputStream r3) throws IOException {
            return (RequestPolicy) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestPolicy parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (RequestPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<RequestPolicy> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setRetryPolicy(RequestRetryPolicy r3) {
            r3.getClass();
            this.retryPolicy_ = r3;
            this.bitField0_ |= 1;
        }

        private void setTimeoutPolicy(RequestTimeoutPolicy r3) {
            r3.getClass();
            this.timeoutPolicy_ = r3;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81870a[r3.ordinal()]) {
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
            Parser<RequestPolicy> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(RequestPolicy.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(RequestPolicy.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            RequestPolicy r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "retryPolicy_", "timeoutPolicy_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new RequestPolicy();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestPolicyOrBuilder
        public RequestRetryPolicy getRetryPolicy() {
            RequestRetryPolicy r3 = this.retryPolicy_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return RequestRetryPolicy.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestPolicyOrBuilder
        public RequestTimeoutPolicy getTimeoutPolicy() {
            RequestTimeoutPolicy r3 = this.timeoutPolicy_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return RequestTimeoutPolicy.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestPolicyOrBuilder
        public boolean hasRetryPolicy() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestPolicyOrBuilder
        public boolean hasTimeoutPolicy() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public static Builder newBuilder(RequestPolicy r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static RequestPolicy parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (RequestPolicy) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestPolicy parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (RequestPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestPolicy parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (RequestPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestPolicy parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (RequestPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestPolicy parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (RequestPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestPolicy parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (RequestPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestPolicy parseFrom(InputStream r3) throws IOException {
            return (RequestPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestPolicy parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (RequestPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestPolicy parseFrom(CodedInputStream r3) throws IOException {
            return (RequestPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestPolicy parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (RequestPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface RequestPolicyOrBuilder extends MessageLiteOrBuilder {
        RequestRetryPolicy getRetryPolicy();

        RequestTimeoutPolicy getTimeoutPolicy();

        boolean hasRetryPolicy();

        boolean hasTimeoutPolicy();
    }

    public static final class RequestRetryPolicy extends GeneratedMessageLite<RequestRetryPolicy, Builder> implements RequestRetryPolicyOrBuilder {
        private static final RequestRetryPolicy DEFAULT_INSTANCE = null;
        public static final int MAX_DURATION_FIELD_NUMBER = 1;
        private static volatile Parser<RequestRetryPolicy> PARSER = null;
        public static final int RETRY_JITTER_PCT_FIELD_NUMBER = 4;
        public static final int RETRY_MAX_INTERVAL_FIELD_NUMBER = 3;
        public static final int RETRY_SCALING_FACTOR_FIELD_NUMBER = 5;
        public static final int RETRY_WAIT_BASE_FIELD_NUMBER = 2;
        public static final int SHOULD_STORE_LOCALLY_FIELD_NUMBER = 6;
        private int maxDuration_;
        private float retryJitterPct_;
        private int retryMaxInterval_;
        private float retryScalingFactor_;
        private int retryWaitBase_;
        private boolean shouldStoreLocally_;

        public static final class Builder extends GeneratedMessageLite.Builder<RequestRetryPolicy, Builder> implements RequestRetryPolicyOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearMaxDuration() {
                copyOnWrite();
                RequestRetryPolicy.access$200((RequestRetryPolicy) this.instance);
                return this;
            }

            public Builder clearRetryJitterPct() {
                copyOnWrite();
                RequestRetryPolicy.access$800((RequestRetryPolicy) this.instance);
                return this;
            }

            public Builder clearRetryMaxInterval() {
                copyOnWrite();
                RequestRetryPolicy.access$600((RequestRetryPolicy) this.instance);
                return this;
            }

            public Builder clearRetryScalingFactor() {
                copyOnWrite();
                RequestRetryPolicy.access$1000((RequestRetryPolicy) this.instance);
                return this;
            }

            public Builder clearRetryWaitBase() {
                copyOnWrite();
                RequestRetryPolicy.access$400((RequestRetryPolicy) this.instance);
                return this;
            }

            public Builder clearShouldStoreLocally() {
                copyOnWrite();
                RequestRetryPolicy.access$1200((RequestRetryPolicy) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestRetryPolicyOrBuilder
            public int getMaxDuration() {
                return ((RequestRetryPolicy) this.instance).getMaxDuration();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestRetryPolicyOrBuilder
            public float getRetryJitterPct() {
                return ((RequestRetryPolicy) this.instance).getRetryJitterPct();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestRetryPolicyOrBuilder
            public int getRetryMaxInterval() {
                return ((RequestRetryPolicy) this.instance).getRetryMaxInterval();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestRetryPolicyOrBuilder
            public float getRetryScalingFactor() {
                return ((RequestRetryPolicy) this.instance).getRetryScalingFactor();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestRetryPolicyOrBuilder
            public int getRetryWaitBase() {
                return ((RequestRetryPolicy) this.instance).getRetryWaitBase();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestRetryPolicyOrBuilder
            public boolean getShouldStoreLocally() {
                return ((RequestRetryPolicy) this.instance).getShouldStoreLocally();
            }

            public Builder setMaxDuration(int r3) {
                copyOnWrite();
                RequestRetryPolicy.access$100((RequestRetryPolicy) this.instance, r3);
                return this;
            }

            public Builder setRetryJitterPct(float r3) {
                copyOnWrite();
                RequestRetryPolicy.access$700((RequestRetryPolicy) this.instance, r3);
                return this;
            }

            public Builder setRetryMaxInterval(int r3) {
                copyOnWrite();
                RequestRetryPolicy.access$500((RequestRetryPolicy) this.instance, r3);
                return this;
            }

            public Builder setRetryScalingFactor(float r3) {
                copyOnWrite();
                RequestRetryPolicy.access$900((RequestRetryPolicy) this.instance, r3);
                return this;
            }

            public Builder setRetryWaitBase(int r3) {
                copyOnWrite();
                RequestRetryPolicy.access$300((RequestRetryPolicy) this.instance, r3);
                return this;
            }

            public Builder setShouldStoreLocally(boolean r3) {
                copyOnWrite();
                RequestRetryPolicy.access$1100((RequestRetryPolicy) this.instance, r3);
                return this;
            }

            private Builder() {
                super(RequestRetryPolicy.access$000());
            }
        }

        static {
            RequestRetryPolicy r3 = new RequestRetryPolicy();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(RequestRetryPolicy.class, r3);
        }

        private RequestRetryPolicy() {
        }

        static /* synthetic */ RequestRetryPolicy access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(RequestRetryPolicy r3, int r4) {
            r3.setMaxDuration(r4);
        }

        static /* synthetic */ void access$1000(RequestRetryPolicy r3) {
            r3.clearRetryScalingFactor();
        }

        static /* synthetic */ void access$1100(RequestRetryPolicy r3, boolean r4) {
            r3.setShouldStoreLocally(r4);
        }

        static /* synthetic */ void access$1200(RequestRetryPolicy r3) {
            r3.clearShouldStoreLocally();
        }

        static /* synthetic */ void access$200(RequestRetryPolicy r3) {
            r3.clearMaxDuration();
        }

        static /* synthetic */ void access$300(RequestRetryPolicy r3, int r4) {
            r3.setRetryWaitBase(r4);
        }

        static /* synthetic */ void access$400(RequestRetryPolicy r3) {
            r3.clearRetryWaitBase();
        }

        static /* synthetic */ void access$500(RequestRetryPolicy r3, int r4) {
            r3.setRetryMaxInterval(r4);
        }

        static /* synthetic */ void access$600(RequestRetryPolicy r3) {
            r3.clearRetryMaxInterval();
        }

        static /* synthetic */ void access$700(RequestRetryPolicy r3, float r4) {
            r3.setRetryJitterPct(r4);
        }

        static /* synthetic */ void access$800(RequestRetryPolicy r3) {
            r3.clearRetryJitterPct();
        }

        static /* synthetic */ void access$900(RequestRetryPolicy r3, float r4) {
            r3.setRetryScalingFactor(r4);
        }

        private void clearMaxDuration() {
            this.maxDuration_ = 0;
        }

        private void clearRetryJitterPct() {
            this.retryJitterPct_ = 0.0f;
        }

        private void clearRetryMaxInterval() {
            this.retryMaxInterval_ = 0;
        }

        private void clearRetryScalingFactor() {
            this.retryScalingFactor_ = 0.0f;
        }

        private void clearRetryWaitBase() {
            this.retryWaitBase_ = 0;
        }

        private void clearShouldStoreLocally() {
            this.shouldStoreLocally_ = false;
        }

        public static RequestRetryPolicy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static RequestRetryPolicy parseDelimitedFrom(InputStream r3) throws IOException {
            return (RequestRetryPolicy) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestRetryPolicy parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (RequestRetryPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<RequestRetryPolicy> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setMaxDuration(int r3) {
            this.maxDuration_ = r3;
        }

        private void setRetryJitterPct(float r3) {
            this.retryJitterPct_ = r3;
        }

        private void setRetryMaxInterval(int r3) {
            this.retryMaxInterval_ = r3;
        }

        private void setRetryScalingFactor(float r3) {
            this.retryScalingFactor_ = r3;
        }

        private void setRetryWaitBase(int r3) {
            this.retryWaitBase_ = r3;
        }

        private void setShouldStoreLocally(boolean r3) {
            this.shouldStoreLocally_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r7, Object r8, Object r9) {
            AnonymousClass1 r10 = null;
            switch(AnonymousClass1.f81870a[r7.ordinal()]) {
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
            Parser<RequestRetryPolicy> r11 = PARSER;
            if (r11 == null) goto L12;
            return r11;
        L12:
            monitor-enter(RequestRetryPolicy.class);
            Parser r12 = PARSER;     // Catch: Throwable -> L16
            if (r12 != null) goto L18;
            r12 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r12;     // Catch: Throwable -> L16
        L18:
            monitor-exit(RequestRetryPolicy.class);     // Catch: Throwable -> L16
            return r12;
        L16:
            th = move-exception;
            throw th;
        L25:
            RequestRetryPolicy r13 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r13, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0001\u0005\u0001\u0006\u0007", new Object[]{"maxDuration_", "retryWaitBase_", "retryMaxInterval_", "retryJitterPct_", "retryScalingFactor_", "shouldStoreLocally_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r10);
        L30:
            return new RequestRetryPolicy();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestRetryPolicyOrBuilder
        public int getMaxDuration() {
            return this.maxDuration_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestRetryPolicyOrBuilder
        public float getRetryJitterPct() {
            return this.retryJitterPct_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestRetryPolicyOrBuilder
        public int getRetryMaxInterval() {
            return this.retryMaxInterval_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestRetryPolicyOrBuilder
        public float getRetryScalingFactor() {
            return this.retryScalingFactor_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestRetryPolicyOrBuilder
        public int getRetryWaitBase() {
            return this.retryWaitBase_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestRetryPolicyOrBuilder
        public boolean getShouldStoreLocally() {
            return this.shouldStoreLocally_;
        }

        public static Builder newBuilder(RequestRetryPolicy r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static RequestRetryPolicy parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (RequestRetryPolicy) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestRetryPolicy parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (RequestRetryPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestRetryPolicy parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (RequestRetryPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestRetryPolicy parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (RequestRetryPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestRetryPolicy parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (RequestRetryPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestRetryPolicy parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (RequestRetryPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestRetryPolicy parseFrom(InputStream r3) throws IOException {
            return (RequestRetryPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestRetryPolicy parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (RequestRetryPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestRetryPolicy parseFrom(CodedInputStream r3) throws IOException {
            return (RequestRetryPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestRetryPolicy parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (RequestRetryPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface RequestRetryPolicyOrBuilder extends MessageLiteOrBuilder {
        int getMaxDuration();

        float getRetryJitterPct();

        int getRetryMaxInterval();

        float getRetryScalingFactor();

        int getRetryWaitBase();

        boolean getShouldStoreLocally();
    }

    public static final class RequestTimeoutPolicy extends GeneratedMessageLite<RequestTimeoutPolicy, Builder> implements RequestTimeoutPolicyOrBuilder {
        public static final int CONNECT_TIMEOUT_MS_FIELD_NUMBER = 1;
        private static final RequestTimeoutPolicy DEFAULT_INSTANCE = null;
        public static final int OVERALL_TIMEOUT_MS_FIELD_NUMBER = 4;
        private static volatile Parser<RequestTimeoutPolicy> PARSER = null;
        public static final int READ_TIMEOUT_MS_FIELD_NUMBER = 2;
        public static final int WRITE_TIMEOUT_MS_FIELD_NUMBER = 3;
        private int connectTimeoutMs_;
        private int overallTimeoutMs_;
        private int readTimeoutMs_;
        private int writeTimeoutMs_;

        public static final class Builder extends GeneratedMessageLite.Builder<RequestTimeoutPolicy, Builder> implements RequestTimeoutPolicyOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearConnectTimeoutMs() {
                copyOnWrite();
                RequestTimeoutPolicy.access$1600((RequestTimeoutPolicy) this.instance);
                return this;
            }

            public Builder clearOverallTimeoutMs() {
                copyOnWrite();
                RequestTimeoutPolicy.access$2200((RequestTimeoutPolicy) this.instance);
                return this;
            }

            public Builder clearReadTimeoutMs() {
                copyOnWrite();
                RequestTimeoutPolicy.access$1800((RequestTimeoutPolicy) this.instance);
                return this;
            }

            public Builder clearWriteTimeoutMs() {
                copyOnWrite();
                RequestTimeoutPolicy.access$2000((RequestTimeoutPolicy) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestTimeoutPolicyOrBuilder
            public int getConnectTimeoutMs() {
                return ((RequestTimeoutPolicy) this.instance).getConnectTimeoutMs();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestTimeoutPolicyOrBuilder
            public int getOverallTimeoutMs() {
                return ((RequestTimeoutPolicy) this.instance).getOverallTimeoutMs();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestTimeoutPolicyOrBuilder
            public int getReadTimeoutMs() {
                return ((RequestTimeoutPolicy) this.instance).getReadTimeoutMs();
            }

            @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestTimeoutPolicyOrBuilder
            public int getWriteTimeoutMs() {
                return ((RequestTimeoutPolicy) this.instance).getWriteTimeoutMs();
            }

            public Builder setConnectTimeoutMs(int r3) {
                copyOnWrite();
                RequestTimeoutPolicy.access$1500((RequestTimeoutPolicy) this.instance, r3);
                return this;
            }

            public Builder setOverallTimeoutMs(int r3) {
                copyOnWrite();
                RequestTimeoutPolicy.access$2100((RequestTimeoutPolicy) this.instance, r3);
                return this;
            }

            public Builder setReadTimeoutMs(int r3) {
                copyOnWrite();
                RequestTimeoutPolicy.access$1700((RequestTimeoutPolicy) this.instance, r3);
                return this;
            }

            public Builder setWriteTimeoutMs(int r3) {
                copyOnWrite();
                RequestTimeoutPolicy.access$1900((RequestTimeoutPolicy) this.instance, r3);
                return this;
            }

            private Builder() {
                super(RequestTimeoutPolicy.access$1400());
            }
        }

        static {
            RequestTimeoutPolicy r3 = new RequestTimeoutPolicy();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(RequestTimeoutPolicy.class, r3);
        }

        private RequestTimeoutPolicy() {
        }

        static /* synthetic */ RequestTimeoutPolicy access$1400() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$1500(RequestTimeoutPolicy r3, int r4) {
            r3.setConnectTimeoutMs(r4);
        }

        static /* synthetic */ void access$1600(RequestTimeoutPolicy r3) {
            r3.clearConnectTimeoutMs();
        }

        static /* synthetic */ void access$1700(RequestTimeoutPolicy r3, int r4) {
            r3.setReadTimeoutMs(r4);
        }

        static /* synthetic */ void access$1800(RequestTimeoutPolicy r3) {
            r3.clearReadTimeoutMs();
        }

        static /* synthetic */ void access$1900(RequestTimeoutPolicy r3, int r4) {
            r3.setWriteTimeoutMs(r4);
        }

        static /* synthetic */ void access$2000(RequestTimeoutPolicy r3) {
            r3.clearWriteTimeoutMs();
        }

        static /* synthetic */ void access$2100(RequestTimeoutPolicy r3, int r4) {
            r3.setOverallTimeoutMs(r4);
        }

        static /* synthetic */ void access$2200(RequestTimeoutPolicy r3) {
            r3.clearOverallTimeoutMs();
        }

        private void clearConnectTimeoutMs() {
            this.connectTimeoutMs_ = 0;
        }

        private void clearOverallTimeoutMs() {
            this.overallTimeoutMs_ = 0;
        }

        private void clearReadTimeoutMs() {
            this.readTimeoutMs_ = 0;
        }

        private void clearWriteTimeoutMs() {
            this.writeTimeoutMs_ = 0;
        }

        public static RequestTimeoutPolicy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static RequestTimeoutPolicy parseDelimitedFrom(InputStream r3) throws IOException {
            return (RequestTimeoutPolicy) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestTimeoutPolicy parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (RequestTimeoutPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<RequestTimeoutPolicy> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setConnectTimeoutMs(int r3) {
            this.connectTimeoutMs_ = r3;
        }

        private void setOverallTimeoutMs(int r3) {
            this.overallTimeoutMs_ = r3;
        }

        private void setReadTimeoutMs(int r3) {
            this.readTimeoutMs_ = r3;
        }

        private void setWriteTimeoutMs(int r3) {
            this.writeTimeoutMs_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81870a[r3.ordinal()]) {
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
            Parser<RequestTimeoutPolicy> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(RequestTimeoutPolicy.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(RequestTimeoutPolicy.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            RequestTimeoutPolicy r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004", new Object[]{"connectTimeoutMs_", "readTimeoutMs_", "writeTimeoutMs_", "overallTimeoutMs_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new RequestTimeoutPolicy();
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestTimeoutPolicyOrBuilder
        public int getConnectTimeoutMs() {
            return this.connectTimeoutMs_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestTimeoutPolicyOrBuilder
        public int getOverallTimeoutMs() {
            return this.overallTimeoutMs_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestTimeoutPolicyOrBuilder
        public int getReadTimeoutMs() {
            return this.readTimeoutMs_;
        }

        @Override // gatewayprotocol.v1.NativeConfigurationOuterClass.RequestTimeoutPolicyOrBuilder
        public int getWriteTimeoutMs() {
            return this.writeTimeoutMs_;
        }

        public static Builder newBuilder(RequestTimeoutPolicy r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static RequestTimeoutPolicy parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (RequestTimeoutPolicy) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestTimeoutPolicy parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (RequestTimeoutPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestTimeoutPolicy parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (RequestTimeoutPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestTimeoutPolicy parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (RequestTimeoutPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestTimeoutPolicy parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (RequestTimeoutPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestTimeoutPolicy parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (RequestTimeoutPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestTimeoutPolicy parseFrom(InputStream r3) throws IOException {
            return (RequestTimeoutPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestTimeoutPolicy parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (RequestTimeoutPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static RequestTimeoutPolicy parseFrom(CodedInputStream r3) throws IOException {
            return (RequestTimeoutPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static RequestTimeoutPolicy parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (RequestTimeoutPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface RequestTimeoutPolicyOrBuilder extends MessageLiteOrBuilder {
        int getConnectTimeoutMs();

        int getOverallTimeoutMs();

        int getReadTimeoutMs();

        int getWriteTimeoutMs();
    }

    public static final enum ShowCompletionState extends Enum<ShowCompletionState> implements Internal.EnumLite {
        private static final /* synthetic */ ShowCompletionState[] $VALUES = null;
        public static final ShowCompletionState SHOW_COMPLETION_STATE_COMPLETED = null;
        public static final int SHOW_COMPLETION_STATE_COMPLETED_VALUE = 2;
        public static final ShowCompletionState SHOW_COMPLETION_STATE_SKIPPED = null;
        public static final int SHOW_COMPLETION_STATE_SKIPPED_VALUE = 1;
        public static final ShowCompletionState SHOW_COMPLETION_STATE_UNSPECIFIED = null;
        public static final int SHOW_COMPLETION_STATE_UNSPECIFIED_VALUE = 0;
        public static final ShowCompletionState UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<ShowCompletionState> internalValueMap = null;
        private final int value;

        private static final class ShowCompletionStateVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81874a = null;

            static {
                f81874a = new ShowCompletionStateVerifier();
            }

            private ShowCompletionStateVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (ShowCompletionState.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ ShowCompletionState[] $values() {
            return new ShowCompletionState[]{SHOW_COMPLETION_STATE_UNSPECIFIED, SHOW_COMPLETION_STATE_SKIPPED, SHOW_COMPLETION_STATE_COMPLETED, UNRECOGNIZED};
        }

        static {
            SHOW_COMPLETION_STATE_UNSPECIFIED = new ShowCompletionState("SHOW_COMPLETION_STATE_UNSPECIFIED", 0, 0);
            SHOW_COMPLETION_STATE_SKIPPED = new ShowCompletionState("SHOW_COMPLETION_STATE_SKIPPED", 1, 1);
            SHOW_COMPLETION_STATE_COMPLETED = new ShowCompletionState("SHOW_COMPLETION_STATE_COMPLETED", 2, 2);
            UNRECOGNIZED = new ShowCompletionState("UNRECOGNIZED", 3, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private ShowCompletionState(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static ShowCompletionState forNumber(int r3) {
            if (r3 == 0) goto L14;
            if (r3 == 1) goto L12;
            if (r3 == 2) goto L10;
            return null;
        L10:
            return SHOW_COMPLETION_STATE_COMPLETED;
        L12:
            return SHOW_COMPLETION_STATE_SKIPPED;
        L14:
            return SHOW_COMPLETION_STATE_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<ShowCompletionState> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ShowCompletionStateVerifier.f81874a;
        }

        public static ShowCompletionState valueOf(String r3) {
            return (ShowCompletionState) Enum.valueOf(ShowCompletionState.class, r3);
        }

        public static ShowCompletionState[] values() {
            return (ShowCompletionState[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ShowCompletionState valueOf(int r3) {
            return forNumber(r3);
        }
    }

    static {
    }

    private NativeConfigurationOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
