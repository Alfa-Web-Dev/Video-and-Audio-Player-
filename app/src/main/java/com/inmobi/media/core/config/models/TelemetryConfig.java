package com.inmobi.media.core.config.models;

import androidx.annotation.Keep;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.internal.AnalyticsEvents;
import com.inmobi.media.C2828c6;
import com.inmobi.media.H6;
import com.inmobi.media.Qe;
import com.inmobi.media.Xj;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 R2\u00020\u0001:\u0007STUVWXYB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000eJ\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000eJ\r\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u000bJ\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020 ¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020\u0019¢\u0006\u0004\b$\u0010\u001bJ\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\bR\"\u0010)\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u000b\"\u0004\b,\u0010-R\u001a\u0010/\u001a\u00020.8\u0006X\u0086D¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0016\u00103\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00104R\u0016\u00106\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00100R$\u00108\u001a\u00020 2\u0006\u00107\u001a\u00020 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b9\u0010\"R\u0016\u0010:\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00100R\u0016\u0010=\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\t0\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010;R\u0016\u0010L\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010>R$\u0010N\u001a\u00020M2\u0006\u00107\u001a\u00020M8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q¨\u0006Z"}, d2 = {"Lcom/inmobi/media/core/config/models/TelemetryConfig;", "Lcom/inmobi/media/core/config/models/Config;", "<init>", "()V", "", "setDefaultNetworkConfig", "Lcom/inmobi/media/core/config/models/TelemetryConfig$AssetReportingConfig;", "getDefaultAssetReportingConfig", "()Lcom/inmobi/media/core/config/models/TelemetryConfig$AssetReportingConfig;", "", "getType", "()Ljava/lang/String;", "", "isValid", "()Z", "Lcom/inmobi/media/Qe$a;", "getMobileConfig", "()Lcom/inmobi/media/Qe$a;", "getWifiConfig", "isGeneralEventsDisabled", "", "getPriorityEventsList", "()Ljava/util/List;", "getEnabled", "getUrl", "", "getSamplingFactor", "()D", "shouldSendCrashEvents", "Lcom/inmobi/media/core/config/models/TelemetryConfig$LoggingConfig;", "getLoggingConfig", "()Lcom/inmobi/media/core/config/models/TelemetryConfig$LoggingConfig;", "", "getMaxRetryCount", "()I", "getMaxEventsToPersist", "getPingSamplingFactor", "Lcom/inmobi/media/c6;", "getEventConfig", "()Lcom/inmobi/media/c6;", "getAssetConfig", "telemetryUrl", "Ljava/lang/String;", "getTelemetryUrl", "setTelemetryUrl", "(Ljava/lang/String;)V", "", "processingInterval", "J", "getProcessingInterval", "()J", "maxRetryCount", "I", "maxEventsToPersist", "eventTTL", "value", "maxTemplateEvents", "getMaxTemplateEvents", "disableAllGeneralEvents", "Z", "txLatency", "samplingFactor", "D", "priorityEvents", "Ljava/util/List;", "Lcom/inmobi/media/core/config/models/TelemetryConfig$Base;", TtmlNode.RUBY_BASE, "Lcom/inmobi/media/core/config/models/TelemetryConfig$Base;", "Lcom/inmobi/media/Qe;", "networkType", "Lcom/inmobi/media/Qe;", "assetReporting", "Lcom/inmobi/media/core/config/models/TelemetryConfig$AssetReportingConfig;", "loggingConfig", "Lcom/inmobi/media/core/config/models/TelemetryConfig$LoggingConfig;", "sendCrashEvents", "pingSamplingFactor", "Lcom/inmobi/media/core/config/models/TelemetryConfig$LandingPageConfig;", "lpConfig", "Lcom/inmobi/media/core/config/models/TelemetryConfig$LandingPageConfig;", "getLpConfig", "()Lcom/inmobi/media/core/config/models/TelemetryConfig$LandingPageConfig;", "Companion", "com/inmobi/media/Xj", "LandingPageConfig", "LoggingConfig", "AdTypeLoggingConfig", "PlacementTypeLoggingConfig", "AssetReportingConfig", "Base", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TelemetryConfig extends Config {

    @NotNull
    public static final Xj Companion = null;
    public static final long DEFAULT_DEEPLINK_FALLBACK_INTERVAL = 1000;
    public static final boolean DEFAULT_DISABLE_GENERAL_EVENTS = false;
    public static final long DEFAULT_EVENT_TTL_SEC = 604800;
    public static final long DEFAULT_INGESTION_LATENCY_SEC = 86400;
    public static final boolean DEFAULT_IS_ENABLED = true;
    public static final boolean DEFAULT_LOG_ENABLED = false;
    public static final long DEFAULT_LOG_EXPIRY = 86400;

    @NotNull
    private static final String DEFAULT_LOG_LEVEL = "ERROR";
    public static final int DEFAULT_LOG_MAX_RETRIES = 3;
    public static final long DEFAULT_LOG_RETRY_INTERVAL = 5000;
    public static final double DEFAULT_LOG_SAMPLING_FACTOR = 0.0d;

    @NotNull
    public static final String DEFAULT_LOG_URL = "https://log-activity.templates.inmobi.com/api/v1/ingest";
    public static final int DEFAULT_MAX_BATCH_SIZE = 20;
    public static final int DEFAULT_MAX_ENTRIES = 20;
    public static final int DEFAULT_MAX_EVENTS_TO_PERSIST = 1000;
    public static final int DEFAULT_MAX_RETRIES = 1;
    public static final int DEFAULT_MAX_TEMPLATE_EVENTS = 50;
    public static final int DEFAULT_MIN_BATCH_SIZE = 5;
    public static final long DEFAULT_PROCESSING_INTERVAL_SEC = 30;
    public static final long DEFAULT_REDIRECTION_INTERVAL = 1000;
    public static final long DEFAULT_RETRY_INTERVAL_SEC = 60;
    public static final double DEFAULT_SAMPLING_FACTOR = 0.0d;

    @NotNull
    public static final String DEFAULT_URL = "https://telemetry.sdk.inmobi.com/metrics";

    @NotNull
    private AssetReportingConfig assetReporting;

    @NotNull
    private Base base;
    private boolean disableAllGeneralEvents;
    private long eventTTL;

    @NotNull
    private LoggingConfig loggingConfig;

    @NotNull
    private LandingPageConfig lpConfig;
    private int maxEventsToPersist;
    private int maxRetryCount;
    private int maxTemplateEvents;

    @NotNull
    private Qe networkType;
    private double pingSamplingFactor;

    @NotNull
    private List<String> priorityEvents;
    private final long processingInterval;
    private double samplingFactor;
    private boolean sendCrashEvents;

    @NotNull
    private String telemetryUrl;
    private long txLatency;

    @Keep
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/inmobi/media/core/config/models/TelemetryConfig$AdTypeLoggingConfig;", "", "<init>", "()V", "value", "Lcom/inmobi/media/core/config/models/TelemetryConfig$PlacementTypeLoggingConfig;", "ab", "getAb", "()Lcom/inmobi/media/core/config/models/TelemetryConfig$PlacementTypeLoggingConfig;", "nonAb", "getNonAb", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AdTypeLoggingConfig {

        @NotNull
        private PlacementTypeLoggingConfig ab;

        @NotNull
        private PlacementTypeLoggingConfig nonAb;

        public AdTypeLoggingConfig() {
            this.ab = new PlacementTypeLoggingConfig();
            this.nonAb = new PlacementTypeLoggingConfig();
        }

        @NotNull
        public final PlacementTypeLoggingConfig getAb() {
            return this.ab;
        }

        @NotNull
        public final PlacementTypeLoggingConfig getNonAb() {
            return this.nonAb;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u0005J\u0006\u0010\u0012\u001a\u00020\u0005R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/inmobi/media/core/config/models/TelemetryConfig$AssetReportingConfig;", "", "<init>", "()V", "video", "", "getVideo", "()Z", "setVideo", "(Z)V", "image", "getImage", "setImage", "gif", "getGif", "setGif", "isGifEnabled", "isImageEnabled", "isVideoEnabled", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AssetReportingConfig {
        private boolean gif;
        private boolean image;
        private boolean video;

        public AssetReportingConfig() {
        }

        public final boolean getGif() {
            return this.gif;
        }

        public final boolean getImage() {
            return this.image;
        }

        public final boolean getVideo() {
            return this.video;
        }

        public final boolean isGifEnabled() {
            return this.gif;
        }

        public final boolean isImageEnabled() {
            return this.image;
        }

        public final boolean isVideoEnabled() {
            return this.video;
        }

        public final void setGif(boolean r3) {
            this.gif = r3;
        }

        public final void setImage(boolean r3) {
            this.image = r3;
        }

        public final void setVideo(boolean r3) {
            this.video = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/inmobi/media/core/config/models/TelemetryConfig$Base;", "", "<init>", "()V", "enabled", "", "getEnabled", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Base {
        private boolean enabled;

        public Base() {
            this.enabled = true;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/inmobi/media/core/config/models/TelemetryConfig$LandingPageConfig;", "", "<init>", "()V", "nativeEnabled", "", "getNativeEnabled", "()Z", "setNativeEnabled", "(Z)V", "maxFunnelsToTrackPerAd", "", "getMaxFunnelsToTrackPerAd", "()I", "setMaxFunnelsToTrackPerAd", "(I)V", "enableOnLpLifeCycleEvent", "getEnableOnLpLifeCycleEvent", "setEnableOnLpLifeCycleEvent", "universalLinkEnabled", "getUniversalLinkEnabled", "setUniversalLinkEnabled", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LandingPageConfig {
        private boolean enableOnLpLifeCycleEvent;
        private int maxFunnelsToTrackPerAd;
        private boolean nativeEnabled;
        private boolean universalLinkEnabled;

        public LandingPageConfig() {
            this.maxFunnelsToTrackPerAd = 10;
            this.universalLinkEnabled = true;
        }

        public final boolean getEnableOnLpLifeCycleEvent() {
            return this.enableOnLpLifeCycleEvent;
        }

        public final int getMaxFunnelsToTrackPerAd() {
            return this.maxFunnelsToTrackPerAd;
        }

        public final boolean getNativeEnabled() {
            return this.nativeEnabled;
        }

        public final boolean getUniversalLinkEnabled() {
            return this.universalLinkEnabled;
        }

        public final void setEnableOnLpLifeCycleEvent(boolean r3) {
            this.enableOnLpLifeCycleEvent = r3;
        }

        public final void setMaxFunnelsToTrackPerAd(int r3) {
            this.maxFunnelsToTrackPerAd = r3;
        }

        public final void setNativeEnabled(boolean r3) {
            this.nativeEnabled = r3;
        }

        public final void setUniversalLinkEnabled(boolean r3) {
            this.universalLinkEnabled = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u001e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u001e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u001e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u001e\u0010!\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u001e\u0010#\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u001e\u0010&\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020%@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/inmobi/media/core/config/models/TelemetryConfig$LoggingConfig;", "", "<init>", "()V", "value", "", "enabled", "getEnabled", "()Z", "", "loggingUrl", "getLoggingUrl", "()Ljava/lang/String;", "", "maxNoOfEntries", "getMaxNoOfEntries", "()I", "", "expiry", "getExpiry", "()J", "maxRetries", "getMaxRetries", "retryInterval", "getRetryInterval", "Lcom/inmobi/media/core/config/models/TelemetryConfig$AdTypeLoggingConfig;", "banner", "getBanner", "()Lcom/inmobi/media/core/config/models/TelemetryConfig$AdTypeLoggingConfig;", "audio", "getAudio", "int_html", "getInt_html", "int_native", "getInt_native", AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE, "getNative", "Lcom/inmobi/media/core/config/models/TelemetryConfig$PlacementTypeLoggingConfig;", "getToken", "getGetToken", "()Lcom/inmobi/media/core/config/models/TelemetryConfig$PlacementTypeLoggingConfig;", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LoggingConfig {

        @NotNull
        private AdTypeLoggingConfig audio;

        @NotNull
        private AdTypeLoggingConfig banner;
        private boolean enabled;
        private long expiry;

        @NotNull
        private PlacementTypeLoggingConfig getToken;

        @NotNull
        private AdTypeLoggingConfig int_html;

        @NotNull
        private AdTypeLoggingConfig int_native;

        @NotNull
        private String loggingUrl;
        private int maxNoOfEntries;
        private int maxRetries;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        @NotNull
        private AdTypeLoggingConfig f4native;
        private long retryInterval;

        public LoggingConfig() {
            this.loggingUrl = TelemetryConfig.DEFAULT_LOG_URL;
            this.maxNoOfEntries = 20;
            this.expiry = 86400;
            this.maxRetries = 3;
            this.retryInterval = 5000;
            this.banner = new AdTypeLoggingConfig();
            this.audio = new AdTypeLoggingConfig();
            this.int_html = new AdTypeLoggingConfig();
            this.int_native = new AdTypeLoggingConfig();
            this.f4native = new AdTypeLoggingConfig();
            this.getToken = new PlacementTypeLoggingConfig();
        }

        @NotNull
        public final AdTypeLoggingConfig getAudio() {
            return this.audio;
        }

        @NotNull
        public final AdTypeLoggingConfig getBanner() {
            return this.banner;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final long getExpiry() {
            return this.expiry;
        }

        @NotNull
        public final PlacementTypeLoggingConfig getGetToken() {
            return this.getToken;
        }

        @NotNull
        public final AdTypeLoggingConfig getInt_html() {
            return this.int_html;
        }

        @NotNull
        public final AdTypeLoggingConfig getInt_native() {
            return this.int_native;
        }

        @NotNull
        public final String getLoggingUrl() {
            return this.loggingUrl;
        }

        public final int getMaxNoOfEntries() {
            return this.maxNoOfEntries;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        @NotNull
        public final AdTypeLoggingConfig getNative() {
            return this.f4native;
        }

        public final long getRetryInterval() {
            return this.retryInterval;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/inmobi/media/core/config/models/TelemetryConfig$PlacementTypeLoggingConfig;", "", "<init>", "()V", "value", "", "samplePercent", "getSamplePercent", "()D", "", "logLevel", "getLogLevel", "()Ljava/lang/String;", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PlacementTypeLoggingConfig {

        @NotNull
        private String logLevel;
        private double samplePercent;

        public PlacementTypeLoggingConfig() {
            TelemetryConfig.Companion.getClass();
            this.logLevel = TelemetryConfig.access$getDEFAULT_LOG_LEVEL$cp();
        }

        @NotNull
        public final String getLogLevel() {
            return this.logLevel;
        }

        public final double getSamplePercent() {
            return this.samplePercent;
        }
    }

    static {
        Companion = new Xj();
    }

    public TelemetryConfig() {
        this.telemetryUrl = DEFAULT_URL;
        this.processingInterval = 30;
        this.maxRetryCount = 1;
        this.maxEventsToPersist = 1000;
        this.eventTTL = DEFAULT_EVENT_TTL_SEC;
        this.maxTemplateEvents = 50;
        this.txLatency = 86400;
        Companion.getClass();
        this.priorityEvents = CollectionsKt.t(new String[]{"ServerFill", "ServerNoFill", "ServerError", "AdLoadFailed", "AdLoadSuccessful", "BlockAutoRedirection", "AssetDownloaded", "CrashEventOccurred", "InvalidConfig", "ConfigFetched", "SdkInitialized", "AdGetSignalsFailed", "AdGetSignalsSucceeded", "AdShowFailed", "AdLoadCalled", "AdLoadDroppedAtSDK", "AdShowCalled", "AdShowSuccessful", "AdGetSignalsCalled", "AdRequestPayloadCalled", "UnifiedIdNetworkCallRequested", "UnifiedIdNetworkResponseFailure", "FetchApiInvoked", "FetchCallbackFailure", "AdImpressionSuccessful", "RenderSuccess", "MUTTSuccess", "ParseSuccess", "WebViewLoadCalled", "PageStarted", "WebViewLoadFinished", "FireAdReady", "FireAdFailed", "TemplateEventDropped", "NetworkLoadLimitExceeded", "clickStartCalled", "landingsStartSuccess", "landingsStartFailed", "browserOpenFailed", "landingsPageStarted", "landingsCompleteSuccess", "landingsCompleteFailed"});
        this.base = new Base();
        this.networkType = new Qe();
        this.loggingConfig = new LoggingConfig();
        this.lpConfig = new LandingPageConfig();
        setDefaultNetworkConfig();
        this.assetReporting = getDefaultAssetReportingConfig();
    }

    public static final /* synthetic */ String access$getDEFAULT_LOG_LEVEL$cp() {
        return DEFAULT_LOG_LEVEL;
    }

    private final AssetReportingConfig getDefaultAssetReportingConfig() {
        AssetReportingConfig r3 = new AssetReportingConfig();
        r3.setVideo(true);
        r3.setImage(false);
        r3.setGif(false);
        return r3;
    }

    private final void setDefaultNetworkConfig() {
        Qe r3 = this.networkType;
        Qe.a r4 = new Qe.a();
        r4.a(60);
        r4.c(5);
        r4.b(20);
        r3.getClass();
        Intrinsics.h(r4, "<set-?>");
        r3.wifi = r4;
        Qe r5 = this.networkType;
        Qe.a r6 = new Qe.a();
        r6.a(60);
        r6.c(5);
        r6.b(20);
        r5.getClass();
        Intrinsics.h(r6, "<set-?>");
        r5.others = r6;
    }

    @NotNull
    public final AssetReportingConfig getAssetConfig() {
        return this.assetReporting;
    }

    public final boolean getEnabled() {
        return this.base.getEnabled();
    }

    @NotNull
    public final C2828c6 getEventConfig() {
        return new C2828c6(this.maxRetryCount, this.eventTTL, this.processingInterval, this.txLatency, getWifiConfig().b(), getWifiConfig().a(), getMobileConfig().b(), getMobileConfig().a(), getWifiConfig().c(), getMobileConfig().c());
    }

    @NotNull
    public final LoggingConfig getLoggingConfig() {
        return this.loggingConfig;
    }

    @NotNull
    public final LandingPageConfig getLpConfig() {
        return this.lpConfig;
    }

    public final int getMaxEventsToPersist() {
        return this.maxEventsToPersist;
    }

    public final int getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public final int getMaxTemplateEvents() {
        return this.maxTemplateEvents;
    }

    @NotNull
    public final Qe.a getMobileConfig() {
        Qe.a r3 = this.networkType.others;
        if (r3 == null) goto L5;
        return r3;
    L5:
        Intrinsics.y("others");
        return null;
    }

    public final double getPingSamplingFactor() {
        return this.pingSamplingFactor;
    }

    @NotNull
    public final List<String> getPriorityEventsList() {
        return this.priorityEvents;
    }

    public final long getProcessingInterval() {
        return this.processingInterval;
    }

    public final double getSamplingFactor() {
        return this.samplingFactor;
    }

    @NotNull
    public final String getTelemetryUrl() {
        return this.telemetryUrl;
    }

    @Override // com.inmobi.media.core.config.models.Config
    @NotNull
    public String getType() {
        return "telemetry";
    }

    @NotNull
    public final String getUrl() {
        return this.telemetryUrl;
    }

    @NotNull
    public final Qe.a getWifiConfig() {
        Qe.a r3 = this.networkType.wifi;
        if (r3 == null) goto L5;
        return r3;
    L5:
        Intrinsics.y("wifi");
        return null;
    }

    public final boolean isGeneralEventsDisabled() {
        return this.disableAllGeneralEvents;
    }

    @Override // com.inmobi.media.core.config.models.Config
    public boolean isValid() {
        if (H6.a(this.telemetryUrl) == false) goto L5;
        return false;
    L5:
        long r3 = this.txLatency;
        if (r3 >= this.processingInterval) goto L8;
    L36:
        return false;
    L8:
        if (r3 > this.eventTTL) goto L36;
        Qe r4 = this.networkType;
        int r5 = this.maxEventsToPersist;
        Qe.a r6 = r4.wifi;
        Qe.a r7 = null;
        if (r6 != null) goto L15;
        Intrinsics.y("wifi");
        r6 = null;
    L15:
        if (r6.a(r5) == false) goto L36;
        Qe.a r8 = r4.others;
        if (r8 == null) goto L19;
        r7 = r8;
    L21:
        if (r7.a(r5) == false) goto L36;
        if (this.processingInterval <= 0) goto L36;
        if (this.maxRetryCount < 0) goto L36;
        if (this.txLatency <= 0) goto L36;
        if (this.eventTTL <= 0) goto L36;
        if (this.maxEventsToPersist <= 0) goto L36;
        if (this.samplingFactor < 0.0d) goto L36;
        return true;
    L19:
        Intrinsics.y("others");
        goto L21
    }

    public final void setTelemetryUrl(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.telemetryUrl = r3;
    }

    public final boolean shouldSendCrashEvents() {
        return this.sendCrashEvents;
    }
}
