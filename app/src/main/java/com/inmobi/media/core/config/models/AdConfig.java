package com.inmobi.media.core.config.models;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import com.inmobi.media.AbstractC2917fi;
import com.inmobi.media.C3397z;
import com.inmobi.media.F3;
import com.inmobi.media.H6;
import com.inmobi.media.N0;
import com.inmobi.unification.sdk.model.initialization.TimeoutConfigurations;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.b;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b(\b\u0007\u0018\u0000 «\u00012\u00020\u0001:D¬\u0001\u00ad\u0001®\u0001¯\u0001°\u0001±\u0001²\u0001³\u0001´\u0001µ\u0001¶\u0001·\u0001¸\u0001¹\u0001º\u0001»\u0001¼\u0001½\u0001¾\u0001¿\u0001À\u0001Á\u0001Â\u0001Ã\u0001Ä\u0001Å\u0001Æ\u0001Ç\u0001È\u0001É\u0001Ê\u0001Ë\u0001Ì\u0001Í\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\tJ\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010$R\"\u0010%\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\t\"\u0004\b(\u0010)R\"\u0010*\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010&\u001a\u0004\b+\u0010\t\"\u0004\b,\u0010)R\"\u0010-\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010&\u001a\u0004\b.\u0010\t\"\u0004\b/\u0010)R\"\u00100\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010&\u001a\u0004\b1\u0010\t\"\u0004\b2\u0010)R$\u00104\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010:\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010\u001f\u001a\u0004\b;\u0010\f\"\u0004\b<\u0010=R\"\u0010>\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010\u001f\u001a\u0004\b?\u0010\f\"\u0004\b@\u0010=R\u0016\u0010A\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010&R\"\u0010B\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010&\u001a\u0004\bC\u0010\t\"\u0004\bD\u0010)R$\u0010F\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bF\u0010&\u001a\u0004\bG\u0010\tR\"\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010e\u001a\u00020d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010s\u001a\u00020r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\"\u0010z\u001a\u00020y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u0019\u0010\u0080\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001d\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0006¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0019\u0010\u0087\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R*\u0010\u008a\u0001\u001a\u00030\u0089\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R*\u0010\u0091\u0001\u001a\u00030\u0090\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R*\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001a\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010!R,\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u00018F@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R\u001d\u0010§\u0001\u001a\u00030¦\u00018\u0006¢\u0006\u0010\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001¨\u0006Î\u0001"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig;", "Lcom/inmobi/media/core/config/models/Config;", "<init>", "()V", "", "getType", "()Ljava/lang/String;", "", "isValid", "()Z", "", "getMaxPoolSize", "()I", "adType", "Lcom/inmobi/media/core/config/models/AdConfig$CacheConfig;", "getCacheConfig", "(Ljava/lang/String;)Lcom/inmobi/media/core/config/models/AdConfig$CacheConfig;", "Lcom/inmobi/media/core/config/models/AdConfig$ImaiConfig;", "getImaiConfig", "()Lcom/inmobi/media/core/config/models/AdConfig$ImaiConfig;", "Lcom/inmobi/media/core/config/models/AdConfig$MraidConfig;", "getMraidConfig", "()Lcom/inmobi/media/core/config/models/AdConfig$MraidConfig;", "isCCTEnabled", "Lcom/inmobi/media/core/config/models/AdConfig$Mraid3Config;", "getMraid3Config", "()Lcom/inmobi/media/core/config/models/AdConfig$Mraid3Config;", "Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config;", "getPingsV2Config", "()Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config;", "maxPoolSize", "I", "url", "Ljava/lang/String;", "getUrl", "setUrl", "(Ljava/lang/String;)V", "applyGzipReq", "Z", "getApplyGzipReq", "setApplyGzipReq", "(Z)V", "skipNetCheckHB", "getSkipNetCheckHB", "setSkipNetCheckHB", "enableCookiesOnInAppBrowser", "getEnableCookiesOnInAppBrowser", "setEnableCookiesOnInAppBrowser", "skipNetworkValidationFeatureEnabled", "getSkipNetworkValidationFeatureEnabled", "setSkipNetworkValidationFeatureEnabled", "Lcom/inmobi/media/core/config/models/AdConfig$CustomNetworkValidation;", "customNwValidation", "Lcom/inmobi/media/core/config/models/AdConfig$CustomNetworkValidation;", "getCustomNwValidation", "()Lcom/inmobi/media/core/config/models/AdConfig$CustomNetworkValidation;", "setCustomNwValidation", "(Lcom/inmobi/media/core/config/models/AdConfig$CustomNetworkValidation;)V", "minimumRefreshInterval", "getMinimumRefreshInterval", "setMinimumRefreshInterval", "(I)V", "defaultRefreshInterval", "getDefaultRefreshInterval", "setDefaultRefreshInterval", "cctEnabled", "partialTabsEnabled", "getPartialTabsEnabled", "setPartialTabsEnabled", "value", "watermarkEnabled", "getWatermarkEnabled", "", "cache", "Ljava/util/Map;", "imai", "Lcom/inmobi/media/core/config/models/AdConfig$ImaiConfig;", "Lcom/inmobi/media/core/config/models/AdConfig$RenderingConfig;", "rendering", "Lcom/inmobi/media/core/config/models/AdConfig$RenderingConfig;", "getRendering", "()Lcom/inmobi/media/core/config/models/AdConfig$RenderingConfig;", "setRendering", "(Lcom/inmobi/media/core/config/models/AdConfig$RenderingConfig;)V", CampaignEx.JSON_KEY_MRAID, "Lcom/inmobi/media/core/config/models/AdConfig$MraidConfig;", "Lcom/inmobi/media/core/config/models/AdConfig$ViewabilityConfig;", "viewability", "Lcom/inmobi/media/core/config/models/AdConfig$ViewabilityConfig;", "getViewability", "()Lcom/inmobi/media/core/config/models/AdConfig$ViewabilityConfig;", "setViewability", "(Lcom/inmobi/media/core/config/models/AdConfig$ViewabilityConfig;)V", "Lcom/inmobi/media/core/config/models/AdConfig$ContextualDataConfig;", "contextualData", "Lcom/inmobi/media/core/config/models/AdConfig$ContextualDataConfig;", "getContextualData", "()Lcom/inmobi/media/core/config/models/AdConfig$ContextualDataConfig;", "setContextualData", "(Lcom/inmobi/media/core/config/models/AdConfig$ContextualDataConfig;)V", "Lcom/inmobi/media/core/config/models/AdConfig$AdQualityConfig;", "adQuality", "Lcom/inmobi/media/core/config/models/AdConfig$AdQualityConfig;", "getAdQuality", "()Lcom/inmobi/media/core/config/models/AdConfig$AdQualityConfig;", "setAdQuality", "(Lcom/inmobi/media/core/config/models/AdConfig$AdQualityConfig;)V", "Lcom/inmobi/media/core/config/models/AdConfig$AdReportConfig;", "adReport", "Lcom/inmobi/media/core/config/models/AdConfig$AdReportConfig;", "getAdReport", "()Lcom/inmobi/media/core/config/models/AdConfig$AdReportConfig;", "setAdReport", "(Lcom/inmobi/media/core/config/models/AdConfig$AdReportConfig;)V", "Lcom/inmobi/media/core/config/models/AdConfig$AudioConfig;", "audio", "Lcom/inmobi/media/core/config/models/AdConfig$AudioConfig;", "getAudio", "()Lcom/inmobi/media/core/config/models/AdConfig$AudioConfig;", "setAudio", "(Lcom/inmobi/media/core/config/models/AdConfig$AudioConfig;)V", "Lcom/inmobi/media/core/config/models/AdConfig$WebAssetCacheConfig;", "webAssetCache", "Lcom/inmobi/media/core/config/models/AdConfig$WebAssetCacheConfig;", "getWebAssetCache", "()Lcom/inmobi/media/core/config/models/AdConfig$WebAssetCacheConfig;", "setWebAssetCache", "(Lcom/inmobi/media/core/config/models/AdConfig$WebAssetCacheConfig;)V", "mraid3", "Lcom/inmobi/media/core/config/models/AdConfig$Mraid3Config;", "Lcom/inmobi/media/core/config/models/AdConfig$NativeConfig;", AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE, "Lcom/inmobi/media/core/config/models/AdConfig$NativeConfig;", "getNative", "()Lcom/inmobi/media/core/config/models/AdConfig$NativeConfig;", "pingV2", "Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config;", "Lcom/inmobi/media/core/config/models/AdConfig$VastVideoConfig;", "vastVideo", "Lcom/inmobi/media/core/config/models/AdConfig$VastVideoConfig;", "getVastVideo", "()Lcom/inmobi/media/core/config/models/AdConfig$VastVideoConfig;", "setVastVideo", "(Lcom/inmobi/media/core/config/models/AdConfig$VastVideoConfig;)V", "Lcom/inmobi/media/core/config/models/AdConfig$HybridNativeConfig;", "hybridNative", "Lcom/inmobi/media/core/config/models/AdConfig$HybridNativeConfig;", "getHybridNative", "()Lcom/inmobi/media/core/config/models/AdConfig$HybridNativeConfig;", "setHybridNative", "(Lcom/inmobi/media/core/config/models/AdConfig$HybridNativeConfig;)V", "Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations;", "timeouts", "Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations;", "getTimeouts", "()Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations;", "setTimeouts", "(Lcom/inmobi/unification/sdk/model/initialization/TimeoutConfigurations;)V", "deprecate", "Lcom/inmobi/media/N0;", "adReqDeprecateChecker", "Lcom/inmobi/media/N0;", "getAdReqDeprecateChecker", "()Lcom/inmobi/media/N0;", "setAdReqDeprecateChecker", "(Lcom/inmobi/media/N0;)V", "Lcom/inmobi/media/core/config/models/AdConfig$InlineInstaller;", "inlineInstaller", "Lcom/inmobi/media/core/config/models/AdConfig$InlineInstaller;", "getInlineInstaller", "()Lcom/inmobi/media/core/config/models/AdConfig$InlineInstaller;", "Companion", "com/inmobi/media/z", "CacheConfig", "BitRateConfig", "CustomNetworkValidation", "PingsV2Config", "ImaiConfig", "Mraid3Config", "RenderingConfig", "AudioConfig", "MraidConfig", "OmidConfig", "VideoViewabilityConfig", "CompanionViewabilityConfig", "AudioViewabilityConfig", "WebViewabilityConfig", "BannerImpressionTypeConfig", "InterstitialImpressionTypeConfig", "NativeConfig", "AdChoiceConfig", "NativeAssetConfig", "VideoPlayerConfig", "VideoPlayerProgressConfig", "VideoPlayerAudioConfig", "VideoPlayerViewabilityConfig", "NativeViewabilityConfig", "ContextualDataConfig", "AdQualityConfig", "AdReportConfig", "ViewabilityConfig", "VastVideoConfig", "WebAssetCacheConfig", "HybridNativeConfig", "VideoCacheConfig", "InlineInstaller", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class AdConfig extends Config {

    @NotNull
    public static final C3397z Companion = null;
    public static final long DEFAULT_AD_LOAD_RETRY_INTERVAL = 1000;
    public static final boolean DEFAULT_AD_QUALITY_KILL_SWITCH = true;
    public static final int DEFAULT_AD_QUALITY_MAX_IMAGE_SIZE = 153600;
    public static final int DEFAULT_AD_QUALITY_MAX_RETRIES = 3;
    public static final int DEFAULT_AD_QUALITY_RESIZE_PERCENTAGE = 100;
    public static final long DEFAULT_AD_QUALITY_RETRY_INTERVAL = 5000;
    public static final boolean DEFAULT_AD_REPORT_KILL_SWITCH = true;
    public static final int DEFAULT_AD_REPORT_LIST_SIZE = 10;

    @NotNull
    public static final String DEFAULT_AD_SERVER_URL = "https://ads.inmobi.com/sdk";
    public static final long DEFAULT_AUDIO_PROCESSING_INTERVAL = 500;
    public static final boolean DEFAULT_CCT_ENABLED = false;
    public static final int DEFAULT_CONTEXTUAL_DATA_EXPIRY_TIME = 86400;
    public static final int DEFAULT_CONTEXTUAL_DATA_MAX_RECORDS = 1;

    @NotNull
    private static final List<String> DEFAULT_CONTEXTUAL_DATA_SKIP_FIELDS = null;
    public static final long DEFAULT_EXPOSURE_PROCESSING_INTERVAL = 500;
    public static final int DEFAULT_MAX_POOL_SIZE = 10;
    public static final int DEFAULT_MINIMUM_AUDIO_REFRESH_INTERVAL = 20;
    public static final int DEFAULT_MINIMUM_REFRESH_INTERVAL = 20;
    public static final int DEFAULT_MIN_VOLUME_AUDIO_REQUEST = 30;
    public static final int DEFAULT_NATIVE_ICON_MIN_DIM = 34;
    public static final short DEFAULT_NETWORK_LOAD_LIMIT = 50;
    public static final int DEFAULT_PING_V2_CALL_TIMEOUT = 60;
    public static final int DEFAULT_PING_V2_CONNECT_TIMEOUT = 30;
    public static final boolean DEFAULT_PING_V2_ENABLE = false;
    public static final int DEFAULT_PING_V2_EXPIRY_HIGH = 172800;
    public static final int DEFAULT_PING_V2_EXPIRY_NORMAL = 86400;
    public static final int DEFAULT_PING_V2_HIGH_MAX_BATCH_SIZE = 64;
    public static final int DEFAULT_PING_V2_INTERVAL_HIGH = 30;
    public static final int DEFAULT_PING_V2_INTERVAL_NORMAL = 120;
    public static final int DEFAULT_PING_V2_MAX_ENTRIES = 1000;
    public static final int DEFAULT_PING_V2_NORMAL_MAX_BATCH_SIZE = 20;
    public static final int DEFAULT_PING_V2_READ_TIMEOUT = 30;
    public static final double DEFAULT_PING_V2_RETRY_HIGH_FACTOR = 1.0d;
    public static final int DEFAULT_PING_V2_RETRY_HIGH_MAX_RETRIES = 5;
    public static final long DEFAULT_PING_V2_RETRY_HIGH_RETRY_INTERVAL = 10;
    public static final double DEFAULT_PING_V2_RETRY_NORMAL_FACTOR = 2.0d;
    public static final int DEFAULT_PING_V2_RETRY_NORMAL_MAX_RETRIES = 3;
    public static final long DEFAULT_PING_V2_RETRY_NORMAL_RETRY_INTERVAL = 120;
    public static final int DEFAULT_REFRESH_INTERVAL = 60;
    public static final long DEFAULT_SCROLL_THROTTLE_INTERVAL = 500;
    public static final int DEFAULT_TOUCH_RESET_TIME = 4;
    public static final int DEFAULT_UPPER_BOUND_FOR_ACTIVITY_CONTEXT = 10;
    public static final boolean DEFAULT_WATERMARK_KILL_SWITCH = true;
    private static final long DEFAULT_WINDOW_POLLING_INTERVAL = 500;
    public static final int MIN_IMPRESSION_POLL_INTERVAL_MILLIS = 50;
    public static final int MIN_VISIBILITY_THROTTLE_INTERVAL_MILLIS = 50;
    public static final byte NETWORK_LOAD_LIMIT_DISABLED = -1;
    private static final String TAG = "AdConfig";

    @NotNull
    private AdQualityConfig adQuality;

    @NotNull
    private AdReportConfig adReport;

    @Nullable
    private N0 adReqDeprecateChecker;
    private boolean applyGzipReq;

    @NotNull
    private AudioConfig audio;

    @NotNull
    private Map<String, CacheConfig> cache;
    private boolean cctEnabled;

    @NotNull
    private ContextualDataConfig contextualData;

    @Nullable
    private CustomNetworkValidation customNwValidation;
    private int defaultRefreshInterval;

    @Nullable
    private String deprecate;
    private boolean enableCookiesOnInAppBrowser;

    @NotNull
    private HybridNativeConfig hybridNative;

    @NotNull
    private ImaiConfig imai;

    @NotNull
    private final InlineInstaller inlineInstaller;
    private int maxPoolSize;
    private int minimumRefreshInterval;

    @NotNull
    private MraidConfig mraid;

    @NotNull
    private Mraid3Config mraid3;

    /* JADX INFO: renamed from: native, reason: not valid java name */
    @NotNull
    private final NativeConfig f2native;
    private boolean partialTabsEnabled;

    @NotNull
    private PingsV2Config pingV2;

    @NotNull
    private RenderingConfig rendering;
    private boolean skipNetCheckHB;
    private boolean skipNetworkValidationFeatureEnabled;

    @NotNull
    private TimeoutConfigurations timeouts;

    @NotNull
    private String url;

    @NotNull
    private VastVideoConfig vastVideo;

    @NotNull
    private ViewabilityConfig viewability;
    private boolean watermarkEnabled;

    @NotNull
    private WebAssetCacheConfig webAssetCache;

    @Keep
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$AdChoiceConfig;", "", "<init>", "()V", "width", "", "getWidth", "()I", "height", "getHeight", "url", "", "getUrl", "()Ljava/lang/String;", "link", "getLink", "openMode", "getOpenMode", "loadTimeout", "getLoadTimeout", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AdChoiceConfig {
        private final int height;

        @NotNull
        private final String link;
        private final int loadTimeout;

        @NotNull
        private final String openMode;

        @NotNull
        private final String url;
        private final int width;

        public AdChoiceConfig() {
            this.url = "https://supply.inmobicdn.net/lagom-icons/AdChoices-11.png";
            this.link = "https://www.inmobi.com";
            this.openMode = "DEFAULT";
            this.loadTimeout = 5000;
        }

        public final int getHeight() {
            return this.height;
        }

        @NotNull
        public final String getLink() {
            return this.link;
        }

        public final int getLoadTimeout() {
            return this.loadTimeout;
        }

        @NotNull
        public final String getOpenMode() {
            return this.openMode;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final int getWidth() {
            return this.width;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0015\u001a\u00020\u0005J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005H\u0007J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\tH\u0007R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$AdQualityConfig;", "", "<init>", "()V", "value", "", "enabled", "getEnabled", "()Z", "", "maxRetries", "getMaxRetries", "()I", "", "retryInterval", "getRetryInterval", "()J", "maxImageSize", "getMaxImageSize", "resizedPercentage", "getResizedPercentage", "isValid", "setEnableAdQuality", "", "enable", "setMaxImageSize", "size", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AdQualityConfig {
        private boolean enabled;
        private int maxImageSize;
        private int maxRetries;
        private final int resizedPercentage;
        private long retryInterval;

        public AdQualityConfig() {
            this.enabled = true;
            this.maxRetries = 3;
            this.retryInterval = 5000;
            this.maxImageSize = AdConfig.DEFAULT_AD_QUALITY_MAX_IMAGE_SIZE;
            this.resizedPercentage = 100;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final int getMaxImageSize() {
            return this.maxImageSize;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final int getResizedPercentage() {
            return this.resizedPercentage;
        }

        public final long getRetryInterval() {
            return this.retryInterval;
        }

        public final boolean isValid() {
            if (this.maxRetries >= 0) goto L5;
            return false;
        L5:
            if (this.retryInterval >= 0) goto L7;
            return false;
        L7:
            if (this.maxImageSize >= 1) goto L9;
            return false;
        L9:
            if (this.resizedPercentage > 100) goto L15;
            return true;
        L15:
            return false;
        }

        @VisibleForTesting(otherwise = 2)
        public final void setEnableAdQuality(boolean r3) {
            this.enabled = r3;
        }

        @VisibleForTesting(otherwise = 2)
        public final void setMaxImageSize(int r3) {
            this.maxImageSize = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$AdReportConfig;", "", "<init>", "()V", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "cridls", "", "getCridls", "()I", "setCridls", "(I)V", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AdReportConfig {
        private int cridls;
        private boolean enabled;

        public AdReportConfig() {
            this.enabled = true;
            this.cridls = 10;
        }

        public final int getCridls() {
            return this.cridls;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final void setCridls(int r3) {
            this.cridls = r3;
        }

        public final void setEnabled(boolean r3) {
            this.enabled = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0013\u001a\u00020\u0005R$\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\n@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\n@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$AudioConfig;", "", "<init>", "()V", "value", "", "isAudioEnabled", "()Z", "setAudioEnabled", "(Z)V", "", "minDeviceVolume", "getMinDeviceVolume", "()I", "setMinDeviceVolume", "(I)V", "minRefreshInterval", "getMinRefreshInterval", "setMinRefreshInterval", "isValid", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AudioConfig {
        private boolean isAudioEnabled;
        private int minDeviceVolume;
        private int minRefreshInterval;

        public AudioConfig() {
            this.isAudioEnabled = true;
            this.minDeviceVolume = 30;
            this.minRefreshInterval = 20;
        }

        public final int getMinDeviceVolume() {
            return this.minDeviceVolume;
        }

        public final int getMinRefreshInterval() {
            return this.minRefreshInterval;
        }

        public final boolean isAudioEnabled() {
            return this.isAudioEnabled;
        }

        public final boolean isValid() {
            if (this.minDeviceVolume > 0) goto L5;
            return false;
        L5:
            if (this.minRefreshInterval <= 0) goto L10;
            return true;
        L10:
            return false;
        }

        @VisibleForTesting(otherwise = 2)
        public final void setAudioEnabled(boolean r3) {
            this.isAudioEnabled = r3;
        }

        @VisibleForTesting(otherwise = 2)
        public final void setMinDeviceVolume(int r3) {
            this.minDeviceVolume = r3;
        }

        @VisibleForTesting(otherwise = 2)
        public final void setMinRefreshInterval(int r3) {
            this.minRefreshInterval = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$AudioViewabilityConfig;", "", "<init>", "()V", "impressionType", "", "getImpressionType", "()B", "setImpressionType", "(B)V", "impressionMinPercentageViewed", "", "getImpressionMinPercentageViewed", "()I", "setImpressionMinPercentageViewed", "(I)V", "impressionMinTimeViewed", "getImpressionMinTimeViewed", "setImpressionMinTimeViewed", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AudioViewabilityConfig {
        private int impressionMinPercentageViewed;
        private int impressionMinTimeViewed;
        private byte impressionType;

        public AudioViewabilityConfig() {
            this.impressionType = 1;
            this.impressionMinPercentageViewed = 90;
            this.impressionMinTimeViewed = 2000;
        }

        public final int getImpressionMinPercentageViewed() {
            return this.impressionMinPercentageViewed;
        }

        public final int getImpressionMinTimeViewed() {
            return this.impressionMinTimeViewed;
        }

        public final byte getImpressionType() {
            return this.impressionType;
        }

        public final void setImpressionMinPercentageViewed(int r3) {
            this.impressionMinPercentageViewed = r3;
        }

        public final void setImpressionMinTimeViewed(int r3) {
            this.impressionMinTimeViewed = r3;
        }

        public final void setImpressionType(byte r3) {
            this.impressionType = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$BannerImpressionTypeConfig;", "", "<init>", "()V", "impressionType", "", "getImpressionType", "()B", "setImpressionType", "(B)V", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BannerImpressionTypeConfig {
        private byte impressionType;

        public BannerImpressionTypeConfig() {
        }

        public final byte getImpressionType() {
            return this.impressionType;
        }

        public final void setImpressionType(byte r3) {
            this.impressionType = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$BitRateConfig;", "", "<init>", "()V", "bitrate_mandatory", "", "getBitrate_mandatory", "()Z", "headerTimeout", "", "getHeaderTimeout", "()J", "fetchFromHead", "getFetchFromHead", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BitRateConfig {
        private final boolean bitrate_mandatory;
        private final boolean fetchFromHead;
        private final long headerTimeout;

        public BitRateConfig() {
            this.headerTimeout = 2000;
        }

        public final boolean getBitrate_mandatory() {
            return this.bitrate_mandatory;
        }

        public final boolean getFetchFromHead() {
            return this.fetchFromHead;
        }

        public final long getHeaderTimeout() {
            return this.headerTimeout;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$CacheConfig;", "", "<init>", "()V", "timeToLive", "", "getTimeToLive", "()J", "setTimeToLive", "(J)V", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CacheConfig {
        private long timeToLive;

        public CacheConfig() {
            this.timeToLive = 3300;
        }

        public final long getTimeToLive() {
            return this.timeToLive;
        }

        public final boolean isValid() {
            if (this.timeToLive < 0) goto L6;
            return true;
        L6:
            return false;
        }

        public final void setTimeToLive(long r3) {
            this.timeToLive = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$CompanionViewabilityConfig;", "", "<init>", "()V", "impressionMinPercentageViewed", "", "getImpressionMinPercentageViewed", "()I", "setImpressionMinPercentageViewed", "(I)V", "visibilityPollIntervalMillis", "getVisibilityPollIntervalMillis", "setVisibilityPollIntervalMillis", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CompanionViewabilityConfig {
        private int impressionMinPercentageViewed;
        private int visibilityPollIntervalMillis;

        public CompanionViewabilityConfig() {
            this.impressionMinPercentageViewed = 10;
            this.visibilityPollIntervalMillis = 500;
        }

        public final int getImpressionMinPercentageViewed() {
            return this.impressionMinPercentageViewed;
        }

        public final int getVisibilityPollIntervalMillis() {
            return this.visibilityPollIntervalMillis;
        }

        public final void setImpressionMinPercentageViewed(int r3) {
            this.impressionMinPercentageViewed = r3;
        }

        public final void setVisibilityPollIntervalMillis(int r3) {
            this.visibilityPollIntervalMillis = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0011R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\n0\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$ContextualDataConfig;", "", "<init>", "()V", "value", "", "maxAdRecords", "getMaxAdRecords", "()I", "", "", "skipFields", "getSkipFields", "()Ljava/util/List;", "expiryTime", "getExpiryTime", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ContextualDataConfig {
        private int expiryTime;
        private int maxAdRecords;

        @NotNull
        private List<String> skipFields;

        public ContextualDataConfig() {
            this.maxAdRecords = 1;
            AdConfig.Companion.getClass();
            this.skipFields = AdConfig.access$getDEFAULT_CONTEXTUAL_DATA_SKIP_FIELDS$cp();
            this.expiryTime = 86400;
        }

        public final int getExpiryTime() {
            return this.expiryTime;
        }

        public final int getMaxAdRecords() {
            return this.maxAdRecords;
        }

        @NotNull
        public final List<String> getSkipFields() {
            return this.skipFields;
        }

        public final boolean isValid() {
            if (this.maxAdRecords >= 0) goto L5;
            return false;
        L5:
            if (this.expiryTime < 0) goto L10;
            return true;
        L10:
            return false;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$CustomNetworkValidation;", "", "<init>", "()V", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "urlDomain", "", "getUrlDomain", "()Ljava/lang/String;", "setUrlDomain", "(Ljava/lang/String;)V", "refreshDebounceTime", "", "getRefreshDebounceTime", "()J", "setRefreshDebounceTime", "(J)V", "validatedExpiry", "getValidatedExpiry", "setValidatedExpiry", "nonValidatedExpiry", "getNonValidatedExpiry", "setNonValidatedExpiry", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CustomNetworkValidation {
        private boolean enabled;
        private long nonValidatedExpiry;
        private long refreshDebounceTime;

        @NotNull
        private String urlDomain;
        private long validatedExpiry;

        public CustomNetworkValidation() {
            this.urlDomain = "supply.inmobicdn.net";
            this.refreshDebounceTime = 1000;
            this.validatedExpiry = UnityAdsConstants.Timeout.INIT_TIMEOUT_MS;
            this.nonValidatedExpiry = 30000;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final long getNonValidatedExpiry() {
            return this.nonValidatedExpiry;
        }

        public final long getRefreshDebounceTime() {
            return this.refreshDebounceTime;
        }

        @NotNull
        public final String getUrlDomain() {
            return this.urlDomain;
        }

        public final long getValidatedExpiry() {
            return this.validatedExpiry;
        }

        public final void setEnabled(boolean r3) {
            this.enabled = r3;
        }

        public final void setNonValidatedExpiry(long r3) {
            this.nonValidatedExpiry = r3;
        }

        public final void setRefreshDebounceTime(long r3) {
            this.refreshDebounceTime = r3;
        }

        public final void setUrlDomain(@NotNull String r3) {
            Intrinsics.h(r3, "<set-?>");
            this.urlDomain = r3;
        }

        public final void setValidatedExpiry(long r3) {
            this.validatedExpiry = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$HybridNativeConfig;", "", "<init>", "()V", "isEnabled", "", "()Z", "minProgressInterval", "", "getMinProgressInterval", "()J", "maxSupportedPlayerVersion", "", "getMaxSupportedPlayerVersion", "()Ljava/lang/String;", "videoCache", "Lcom/inmobi/media/core/config/models/AdConfig$VideoCacheConfig;", "getVideoCache", "()Lcom/inmobi/media/core/config/models/AdConfig$VideoCacheConfig;", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class HybridNativeConfig {
        private final boolean isEnabled;

        @Nullable
        private final String maxSupportedPlayerVersion;
        private final long minProgressInterval;

        @NotNull
        private final VideoCacheConfig videoCache;

        public HybridNativeConfig() {
            this.isEnabled = true;
            this.minProgressInterval = 500;
            this.videoCache = new VideoCacheConfig();
        }

        @Nullable
        public final String getMaxSupportedPlayerVersion() {
            return this.maxSupportedPlayerVersion;
        }

        public final long getMinProgressInterval() {
            return this.minProgressInterval;
        }

        @NotNull
        public final VideoCacheConfig getVideoCache() {
            return this.videoCache;
        }

        public final boolean isEnabled() {
            return this.isEnabled;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u000bJ\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$ImaiConfig;", "", "<init>", "()V", "maxRetries", "", "pingInterval", "pingTimeout", "maxDbEvents", "maxEventBatch", "pingCacheExpiry", "", "getMaxRetries", "getPingInterval", "getPingTimeout", "getMaxDbEvents", "getMaxEventBatch", "getPingCacheExpiry", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ImaiConfig {
        private int maxDbEvents;
        private int maxEventBatch;
        private int maxRetries;
        private long pingCacheExpiry;
        private int pingInterval;
        private int pingTimeout;

        public ImaiConfig() {
            this.maxRetries = 3;
            this.pingInterval = 60;
            this.pingTimeout = AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL;
            this.maxDbEvents = 500;
            this.maxEventBatch = 10;
            this.pingCacheExpiry = 10800;
        }

        public final int getMaxDbEvents() {
            return this.maxDbEvents;
        }

        public final int getMaxEventBatch() {
            return this.maxEventBatch;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final long getPingCacheExpiry() {
            return this.pingCacheExpiry;
        }

        public final int getPingInterval() {
            return this.pingInterval;
        }

        public final int getPingTimeout() {
            return this.pingTimeout;
        }

        public final boolean isValid() {
            if (getMaxDbEvents() >= 0) goto L5;
            return false;
        L5:
            if (getMaxEventBatch() >= 0) goto L7;
            return false;
        L7:
            if (getMaxRetries() >= 0) goto L9;
            return false;
        L9:
            if (getPingInterval() >= 0) goto L11;
            return false;
        L11:
            if (getPingTimeout() > 0) goto L13;
            return false;
        L13:
            if (getPingCacheExpiry() <= 0) goto L22;
            return true;
        L22:
            return false;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$InlineInstaller;", "", "<init>", "()V", "shouldPingInWebView", "", "getShouldPingInWebView", "()Z", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InlineInstaller {
        private final boolean shouldPingInWebView;

        public InlineInstaller() {
            this.shouldPingInWebView = true;
        }

        public final boolean getShouldPingInWebView() {
            return this.shouldPingInWebView;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$InterstitialImpressionTypeConfig;", "", "<init>", "()V", "value", "", "impressionType", "getImpressionType", "()B", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InterstitialImpressionTypeConfig {
        private byte impressionType;

        public InterstitialImpressionTypeConfig() {
            this.impressionType = 1;
        }

        public final byte getImpressionType() {
            return this.impressionType;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$Mraid3Config;", "", "<init>", "()V", "bannerEnabled", "", "getBannerEnabled", "()Z", "setBannerEnabled", "(Z)V", "interstitialEnabled", "getInterstitialEnabled", "setInterstitialEnabled", "exposureChangeInterval", "", "getExposureChangeInterval", "()J", "setExposureChangeInterval", "(J)V", "muteChangeInterval", "getMuteChangeInterval", "setMuteChangeInterval", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Mraid3Config {
        private boolean bannerEnabled;
        private long exposureChangeInterval;
        private boolean interstitialEnabled;
        private long muteChangeInterval;

        public Mraid3Config() {
            this.bannerEnabled = true;
            this.interstitialEnabled = true;
            this.exposureChangeInterval = 500;
            this.muteChangeInterval = 500;
        }

        public final boolean getBannerEnabled() {
            return this.bannerEnabled;
        }

        public final long getExposureChangeInterval() {
            return this.exposureChangeInterval;
        }

        public final boolean getInterstitialEnabled() {
            return this.interstitialEnabled;
        }

        public final long getMuteChangeInterval() {
            return this.muteChangeInterval;
        }

        public final void setBannerEnabled(boolean r3) {
            this.bannerEnabled = r3;
        }

        public final void setExposureChangeInterval(long r3) {
            this.exposureChangeInterval = r3;
        }

        public final void setInterstitialEnabled(boolean r3) {
            this.interstitialEnabled = r3;
        }

        public final void setMuteChangeInterval(long r3) {
            this.muteChangeInterval = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u0007J\u0006\u0010\u000e\u001a\u00020\nJ\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$MraidConfig;", "", "<init>", "()V", "expiry", "", "maxRetries", "", "retryInterval", "url", "", "getExpiry", "getMaxRetries", "getRetryInterval", "getUrl", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MraidConfig {
        private long expiry;
        private int maxRetries;
        private int retryInterval;

        @NotNull
        private String url;

        public MraidConfig() {
            this.expiry = 432000;
            this.maxRetries = 3;
            this.retryInterval = 60;
            this.url = "https://supply.inmobicdn.net/sdk/sdk/1110/android/mraid.js";
        }

        public final long getExpiry() {
            return this.expiry;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final int getRetryInterval() {
            return this.retryInterval;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final boolean isValid() {
            if (getExpiry() >= 0) goto L5;
            return false;
        L5:
            if (getRetryInterval() >= 0) goto L7;
            return false;
        L7:
            if (getMaxRetries() >= 0) goto L9;
            return false;
        L9:
            if (H6.a(this.url) == true) goto L16;
            return true;
        L16:
            return false;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$NativeAssetConfig;", "", "<init>", "()V", "maxImageSize", "", "getMaxImageSize", "()I", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NativeAssetConfig {
        private final int maxImageSize;

        public NativeAssetConfig() {
            this.maxImageSize = 10;
        }

        public final int getMaxImageSize() {
            return this.maxImageSize;
        }
    }

    @Keep
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0014\u001a\u00020\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$NativeConfig;", "", "<init>", "()V", "adChoiceConfig", "Lcom/inmobi/media/core/config/models/AdConfig$AdChoiceConfig;", "getAdChoiceConfig", "()Lcom/inmobi/media/core/config/models/AdConfig$AdChoiceConfig;", "videoPlayerConfig", "Lcom/inmobi/media/core/config/models/AdConfig$VideoPlayerConfig;", "getVideoPlayerConfig", "()Lcom/inmobi/media/core/config/models/AdConfig$VideoPlayerConfig;", "viewabilityConfig", "Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig;", "getViewabilityConfig", "()Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig;", "assetConfig", "Lcom/inmobi/media/core/config/models/AdConfig$NativeAssetConfig;", "getAssetConfig", "()Lcom/inmobi/media/core/config/models/AdConfig$NativeAssetConfig;", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NativeConfig {

        @NotNull
        private final AdChoiceConfig adChoiceConfig;

        @NotNull
        private final NativeAssetConfig assetConfig;

        @NotNull
        private final VideoPlayerConfig videoPlayerConfig;

        @NotNull
        private final NativeViewabilityConfig viewabilityConfig;

        public NativeConfig() {
            this.adChoiceConfig = new AdChoiceConfig();
            this.videoPlayerConfig = new VideoPlayerConfig();
            this.viewabilityConfig = new NativeViewabilityConfig();
            this.assetConfig = new NativeAssetConfig();
        }

        @NotNull
        public final AdChoiceConfig getAdChoiceConfig() {
            return this.adChoiceConfig;
        }

        @NotNull
        public final NativeAssetConfig getAssetConfig() {
            return this.assetConfig;
        }

        @NotNull
        public final VideoPlayerConfig getVideoPlayerConfig() {
            return this.videoPlayerConfig;
        }

        @NotNull
        public final NativeViewabilityConfig getViewabilityConfig() {
            return this.viewabilityConfig;
        }

        public final boolean isValid() {
            if (this.viewabilityConfig.isValid() == true) goto L5;
            return false;
        L5:
            if (this.videoPlayerConfig.isValid() == false) goto L10;
            return true;
        L10:
            return false;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003\u001e\u001f B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001c\u001a\u00020\u001dR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015¨\u0006!"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig;", "", "<init>", "()V", HandleInvocationsFromAdViewer.KEY_IMPRESSION_CONFIG, "Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig$ImpressionConfig;", "getImpressionConfig", "()Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig$ImpressionConfig;", "setImpressionConfig", "(Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig$ImpressionConfig;)V", "mrc50Config", "Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig$MRC50Config;", "getMrc50Config", "()Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig$MRC50Config;", "setMrc50Config", "(Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig$MRC50Config;)V", "parentMinDimension", "Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig$DimensionConfig;", "getParentMinDimension", "()Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig$DimensionConfig;", "setParentMinDimension", "(Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig$DimensionConfig;)V", "iconMinDimension", "getIconMinDimension", "setIconMinDimension", "mediaMinDimension", "getMediaMinDimension", "setMediaMinDimension", "isValid", "", "ImpressionConfig", "MRC50Config", "DimensionConfig", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NativeViewabilityConfig {

        @NotNull
        private DimensionConfig iconMinDimension;

        @NotNull
        private ImpressionConfig impressionConfig;

        @NotNull
        private DimensionConfig mediaMinDimension;

        @NotNull
        private MRC50Config mrc50Config;

        @NotNull
        private DimensionConfig parentMinDimension;

        @Keep
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig$DimensionConfig;", "", "<init>", "()V", "dimensions", "", "", "getDimensions", "()Ljava/util/List;", "setDimensions", "(Ljava/util/List;)V", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class DimensionConfig {

            @NotNull
            private List<Integer> dimensions;

            public DimensionConfig() {
                ArrayList r3 = new ArrayList(2);
                int r4 = 0;
            L3:
                if (r4 >= 2) goto L5;
                r3.add(34);
                r4 = r4 + 1;
                goto L3
            L5:
                this.dimensions = r3;
            }

            @NotNull
            public final List<Integer> getDimensions() {
                return this.dimensions;
            }

            public final void setDimensions(@NotNull List<Integer> r3) {
                Intrinsics.h(r3, "<set-?>");
                this.dimensions = r3;
            }
        }

        @Keep
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig$ImpressionConfig;", "", "<init>", "()V", "impressionType", "", "getImpressionType", "()B", "setImpressionType", "(B)V", "minPercentageViewed", "", "getMinPercentageViewed", "()I", "setMinPercentageViewed", "(I)V", "minTimeViewed", "getMinTimeViewed", "setMinTimeViewed", "videoMinTimeViewed", "getVideoMinTimeViewed", "setVideoMinTimeViewed", "pollInterval", "getPollInterval", "setPollInterval", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ImpressionConfig {
            private byte impressionType;
            private int minPercentageViewed;
            private int minTimeViewed;
            private int pollInterval;
            private int videoMinTimeViewed;

            public ImpressionConfig() {
                this.impressionType = 1;
                this.minPercentageViewed = 1;
                this.minTimeViewed = 1000;
                this.videoMinTimeViewed = 2000;
                this.pollInterval = 500;
            }

            public final byte getImpressionType() {
                return this.impressionType;
            }

            public final int getMinPercentageViewed() {
                return this.minPercentageViewed;
            }

            public final int getMinTimeViewed() {
                return this.minTimeViewed;
            }

            public final int getPollInterval() {
                return this.pollInterval;
            }

            public final int getVideoMinTimeViewed() {
                return this.videoMinTimeViewed;
            }

            public final void setImpressionType(byte r3) {
                this.impressionType = r3;
            }

            public final void setMinPercentageViewed(int r3) {
                this.minPercentageViewed = r3;
            }

            public final void setMinTimeViewed(int r3) {
                this.minTimeViewed = r3;
            }

            public final void setPollInterval(int r3) {
                this.pollInterval = r3;
            }

            public final void setVideoMinTimeViewed(int r3) {
                this.videoMinTimeViewed = r3;
            }
        }

        @Keep
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$NativeViewabilityConfig$MRC50Config;", "", "<init>", "()V", "minTimeViewed", "", "getMinTimeViewed", "()I", "setMinTimeViewed", "(I)V", "videoMinTimeViewed", "getVideoMinTimeViewed", "setVideoMinTimeViewed", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class MRC50Config {
            private int minTimeViewed;
            private int videoMinTimeViewed;

            public MRC50Config() {
                this.minTimeViewed = 1000;
                this.videoMinTimeViewed = 2000;
            }

            public final int getMinTimeViewed() {
                return this.minTimeViewed;
            }

            public final int getVideoMinTimeViewed() {
                return this.videoMinTimeViewed;
            }

            public final void setMinTimeViewed(int r3) {
                this.minTimeViewed = r3;
            }

            public final void setVideoMinTimeViewed(int r3) {
                this.videoMinTimeViewed = r3;
            }
        }

        public NativeViewabilityConfig() {
            this.impressionConfig = new ImpressionConfig();
            this.mrc50Config = new MRC50Config();
            this.parentMinDimension = new DimensionConfig();
            this.iconMinDimension = new DimensionConfig();
            this.mediaMinDimension = new DimensionConfig();
        }

        @NotNull
        public final DimensionConfig getIconMinDimension() {
            return this.iconMinDimension;
        }

        @NotNull
        public final ImpressionConfig getImpressionConfig() {
            return this.impressionConfig;
        }

        @NotNull
        public final DimensionConfig getMediaMinDimension() {
            return this.mediaMinDimension;
        }

        @NotNull
        public final MRC50Config getMrc50Config() {
            return this.mrc50Config;
        }

        @NotNull
        public final DimensionConfig getParentMinDimension() {
            return this.parentMinDimension;
        }

        public final boolean isValid() {
            if (this.mediaMinDimension.getDimensions().size() == 2) goto L5;
            return false;
        L5:
            if (this.iconMinDimension.getDimensions().size() == 2) goto L7;
            return false;
        L7:
            if (this.parentMinDimension.getDimensions().size() != 2) goto L13;
            return true;
        L13:
            return false;
        }

        public final void setIconMinDimension(@NotNull DimensionConfig r3) {
            Intrinsics.h(r3, "<set-?>");
            this.iconMinDimension = r3;
        }

        public final void setImpressionConfig(@NotNull ImpressionConfig r3) {
            Intrinsics.h(r3, "<set-?>");
            this.impressionConfig = r3;
        }

        public final void setMediaMinDimension(@NotNull DimensionConfig r3) {
            Intrinsics.h(r3, "<set-?>");
            this.mediaMinDimension = r3;
        }

        public final void setMrc50Config(@NotNull MRC50Config r3) {
            Intrinsics.h(r3, "<set-?>");
            this.mrc50Config = r3;
        }

        public final void setParentMinDimension(@NotNull DimensionConfig r3) {
            Intrinsics.h(r3, "<set-?>");
            this.parentMinDimension = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0013\u001a\u00020\nJ\u0006\u0010\u0014\u001a\u00020\u0005J\u0006\u0010\u0015\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\u0007J\u0006\u0010\u0017\u001a\u00020\nJ\u0006\u0010\u0018\u001a\u00020\rJ\u0006\u0010\u0019\u001a\u00020\u0005J\u0006\u0010\u001a\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$OmidConfig;", "", "<init>", "()V", "expiry", "", "maxRetries", "", "retryInterval", "partnerKey", "", "url", "omidEnabled", "", "getOmidEnabled", "()Z", "setOmidEnabled", "(Z)V", "webViewRetainTime", "getPartnerKey", "getExpiry", "getMaxRetries", "getRetryInterval", "getUrl", "isOmidEnabled", "getWebViewRetainTime", "isValid", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OmidConfig {
        private long expiry;
        private int maxRetries;
        private boolean omidEnabled;

        @NotNull
        private String partnerKey;
        private int retryInterval;

        @NotNull
        private String url;
        private long webViewRetainTime;

        public OmidConfig() {
            this.expiry = 432000;
            this.maxRetries = 3;
            this.retryInterval = 60;
            this.partnerKey = "Inmobi";
            this.url = "https://supply.inmobicdn.net/javascript/1.5.7/omsdk-service.js";
            this.omidEnabled = true;
            this.webViewRetainTime = 1000;
        }

        public final long getExpiry() {
            return this.expiry;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final boolean getOmidEnabled() {
            return this.omidEnabled;
        }

        @NotNull
        public final String getPartnerKey() {
            return this.partnerKey;
        }

        public final int getRetryInterval() {
            return this.retryInterval;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final long getWebViewRetainTime() {
            return this.webViewRetainTime;
        }

        public final boolean isOmidEnabled() {
            return this.omidEnabled;
        }

        public final boolean isValid() {
            if (getMaxRetries() >= 0) goto L5;
            return false;
        L5:
            if (getRetryInterval() >= 0) goto L7;
            return false;
        L7:
            if (F3.a(StringsKt.x1(this.url).toString()) == true) goto L9;
            return false;
        L9:
            if (TextUtils.isEmpty(getPartnerKey()) == true) goto L16;
            return true;
        L16:
            return false;
        }

        public final void setOmidEnabled(boolean r3) {
            this.omidEnabled = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0004\"#$%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config;", "", "<init>", "()V", "enabled", "", "getEnabled", "()Z", "maxEntries", "", "getMaxEntries", "()I", "maxBatchSize", "Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingBatchSizeConfig;", "getMaxBatchSize", "()Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingBatchSizeConfig;", "readTimeout", "getReadTimeout", "connectTimeout", "getConnectTimeout", "callTimeout", "getCallTimeout", "expiry", "Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingExpiryConfig;", "getExpiry", "()Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingExpiryConfig;", "retryConfig", "Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingRetryConfig;", "getRetryConfig", "()Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingRetryConfig;", "interval", "Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingIntervalConfig;", "getInterval", "()Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingIntervalConfig;", "PingExpiryConfig", "PingBatchSizeConfig", "PingRetryConfig", "PingIntervalConfig", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PingsV2Config {
        private final int callTimeout;
        private final int connectTimeout;
        private final boolean enabled;

        @NotNull
        private final PingExpiryConfig expiry;

        @NotNull
        private final PingIntervalConfig interval;

        @NotNull
        private final PingBatchSizeConfig maxBatchSize;
        private final int maxEntries;
        private final int readTimeout;

        @NotNull
        private final PingRetryConfig retryConfig;

        @Keep
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingBatchSizeConfig;", "", "<init>", "()V", "normal", "", "getNormal", "()I", "high", "getHigh", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class PingBatchSizeConfig {
            private final int high;
            private final int normal;

            public PingBatchSizeConfig() {
                this.normal = 20;
                this.high = 64;
            }

            public final int getHigh() {
                return this.high;
            }

            public final int getNormal() {
                return this.normal;
            }
        }

        @Keep
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingExpiryConfig;", "", "<init>", "()V", "normal", "", "getNormal", "()I", "high", "getHigh", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class PingExpiryConfig {
            private final int high;
            private final int normal;

            public PingExpiryConfig() {
                this.normal = 86400;
                this.high = AdConfig.DEFAULT_PING_V2_EXPIRY_HIGH;
            }

            public final int getHigh() {
                return this.high;
            }

            public final int getNormal() {
                return this.normal;
            }
        }

        @Keep
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingIntervalConfig;", "", "<init>", "()V", "normal", "", "getNormal", "()I", "setNormal", "(I)V", "high", "getHigh", "setHigh", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class PingIntervalConfig {
            private int high;
            private int normal;

            public PingIntervalConfig() {
                this.normal = AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL;
                this.high = 30;
            }

            public final int getHigh() {
                return this.high;
            }

            public final int getNormal() {
                return this.normal;
            }

            public final void setHigh(int r3) {
                this.high = r3;
            }

            public final void setNormal(int r3) {
                this.normal = r3;
            }
        }

        @Keep
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingRetryConfig;", "", "<init>", "()V", "normal", "Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingRetryConfig$PriorityRetryConfig;", "getNormal", "()Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingRetryConfig$PriorityRetryConfig;", "setNormal", "(Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingRetryConfig$PriorityRetryConfig;)V", "high", "getHigh", "setHigh", "PriorityRetryConfig", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class PingRetryConfig {

            @NotNull
            private PriorityRetryConfig high;

            @NotNull
            private PriorityRetryConfig normal;

            @Keep
            @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$PingsV2Config$PingRetryConfig$PriorityRetryConfig;", "", "maxRetries", "", "retryInterval", "", "factor", "", "<init>", "(IJD)V", "getMaxRetries", "()I", "setMaxRetries", "(I)V", "getRetryInterval", "()J", "setRetryInterval", "(J)V", "getFactor", "()D", "setFactor", "(D)V", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class PriorityRetryConfig {
                private double factor;
                private int maxRetries;
                private long retryInterval;

                public PriorityRetryConfig(int r3, long r4, double r5) {
                    this.maxRetries = r3;
                    this.retryInterval = r4;
                    this.factor = r5;
                }

                public final double getFactor() {
                    return this.factor;
                }

                public final int getMaxRetries() {
                    return this.maxRetries;
                }

                public final long getRetryInterval() {
                    return this.retryInterval;
                }

                public final void setFactor(double r3) {
                    this.factor = r3;
                }

                public final void setMaxRetries(int r3) {
                    this.maxRetries = r3;
                }

                public final void setRetryInterval(long r3) {
                    this.retryInterval = r3;
                }
            }

            public PingRetryConfig() {
                this.normal = new PriorityRetryConfig(3, 120, 2.0d);
                this.high = new PriorityRetryConfig(5, 10, 1.0d);
            }

            @NotNull
            public final PriorityRetryConfig getHigh() {
                return this.high;
            }

            @NotNull
            public final PriorityRetryConfig getNormal() {
                return this.normal;
            }

            public final void setHigh(@NotNull PriorityRetryConfig r3) {
                Intrinsics.h(r3, "<set-?>");
                this.high = r3;
            }

            public final void setNormal(@NotNull PriorityRetryConfig r3) {
                Intrinsics.h(r3, "<set-?>");
                this.normal = r3;
            }
        }

        public PingsV2Config() {
            this.maxEntries = 1000;
            this.maxBatchSize = new PingBatchSizeConfig();
            this.readTimeout = 30;
            this.connectTimeout = 30;
            this.callTimeout = 60;
            this.expiry = new PingExpiryConfig();
            this.retryConfig = new PingRetryConfig();
            this.interval = new PingIntervalConfig();
        }

        public final int getCallTimeout() {
            return this.callTimeout;
        }

        public final int getConnectTimeout() {
            return this.connectTimeout;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        @NotNull
        public final PingExpiryConfig getExpiry() {
            return this.expiry;
        }

        @NotNull
        public final PingIntervalConfig getInterval() {
            return this.interval;
        }

        @NotNull
        public final PingBatchSizeConfig getMaxBatchSize() {
            return this.maxBatchSize;
        }

        public final int getMaxEntries() {
            return this.maxEntries;
        }

        public final int getReadTimeout() {
            return this.readTimeout;
        }

        @NotNull
        public final PingRetryConfig getRetryConfig() {
            return this.retryConfig;
        }
    }

    @Keep
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010'\u001a\u00020\u0012J\u0006\u0010(\u001a\u00020\u0012J\u0006\u0010)\u001a\u00020\u0007J\u0006\u0010*\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010+\u001a\u00020\u0012J\u0006\u0010,\u001a\u00020\u0012J\u0006\u0010-\u001a\u00020\u0012J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120/J\u0006\u00100\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000eR\u001e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000eR\u001e\u0010 \u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u000eR\u001e\u0010%\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u000e¨\u00061"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$RenderingConfig;", "", "<init>", "()V", "webviewBackground", "", "autoRedirectionEnforcement", "", "userTouchResetTime", "", "shouldRenderPopup", "value", "enablePubMuteControl", "getEnablePubMuteControl", "()Z", "enableDomStorage", "getEnableDomStorage", "bannerNetworkLoadsLimit", "", "audioNetworkLoadsLimit", "otherNetworkLoadsLimit", "gestures", "", "scrollThrottleInterval", "getScrollThrottleInterval", "()J", "setScrollThrottleInterval", "(J)V", "enableImmersive", "getEnableImmersive", "enableActivityContextOnBannerAttach", "getEnableActivityContextOnBannerAttach", "upperBoundForActivityContext", "getUpperBoundForActivityContext", "()I", "useDispatchTouchEvent", "getUseDispatchTouchEvent", "disableShowCustomView", "getDisableShowCustomView", "parseColor", "getWebviewBackgroundColor", "getAutoRedirectionEnforcement", "getUserTouchResetTime", "getBannerNetworkLoadsLimit", "getAudioNetworkLoadsLimit", "getOtherNetworkLoadsLimit", "getSupportedGestures", "", "isValid", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RenderingConfig {
        private int audioNetworkLoadsLimit;
        private boolean autoRedirectionEnforcement;
        private int bannerNetworkLoadsLimit;
        private boolean disableShowCustomView;
        private boolean enableActivityContextOnBannerAttach;
        private boolean enableDomStorage;
        private boolean enableImmersive;
        private boolean enablePubMuteControl;

        @NotNull
        private List<Integer> gestures;
        private int otherNetworkLoadsLimit;
        private long scrollThrottleInterval;
        private boolean shouldRenderPopup;
        private int upperBoundForActivityContext;
        private boolean useDispatchTouchEvent;
        private long userTouchResetTime;

        @NotNull
        private String webviewBackground;

        public RenderingConfig() {
            this.webviewBackground = "#00000000";
            this.autoRedirectionEnforcement = true;
            this.userTouchResetTime = 4;
            this.bannerNetworkLoadsLimit = 50;
            this.audioNetworkLoadsLimit = 50;
            this.otherNetworkLoadsLimit = -1;
            this.gestures = CollectionsKt.t(new Integer[]{0, 1, 2, 3, 4, 5});
            this.scrollThrottleInterval = 500;
            this.upperBoundForActivityContext = 10;
            this.disableShowCustomView = true;
        }

        public final int getAudioNetworkLoadsLimit() {
            return this.audioNetworkLoadsLimit;
        }

        public final boolean getAutoRedirectionEnforcement() {
            return this.autoRedirectionEnforcement;
        }

        public final int getBannerNetworkLoadsLimit() {
            return this.bannerNetworkLoadsLimit;
        }

        public final boolean getDisableShowCustomView() {
            return this.disableShowCustomView;
        }

        public final boolean getEnableActivityContextOnBannerAttach() {
            return this.enableActivityContextOnBannerAttach;
        }

        public final boolean getEnableDomStorage() {
            return this.enableDomStorage;
        }

        public final boolean getEnableImmersive() {
            return this.enableImmersive;
        }

        public final boolean getEnablePubMuteControl() {
            return this.enablePubMuteControl;
        }

        public final int getOtherNetworkLoadsLimit() {
            return this.otherNetworkLoadsLimit;
        }

        public final long getScrollThrottleInterval() {
            return this.scrollThrottleInterval;
        }

        @NotNull
        public final List<Integer> getSupportedGestures() {
            return this.gestures;
        }

        public final int getUpperBoundForActivityContext() {
            return this.upperBoundForActivityContext;
        }

        public final boolean getUseDispatchTouchEvent() {
            return this.useDispatchTouchEvent;
        }

        public final long getUserTouchResetTime() {
            return this.userTouchResetTime * ((long) 1000);
        }

        public final int getWebviewBackgroundColor() {
            return parseColor();
        L4:
            AdConfig.access$getTAG$cp();
            return Color.parseColor("#00000000");
        }

        public final boolean isValid() {
            if (StringsKt.x1(this.webviewBackground).toString().length() != 0) goto L6;
        L14:
            return false;
        L6:
            if (getUserTouchResetTime() < 0) goto L14;
            if (getSupportedGestures().isEmpty() == true) goto L14;
            parseColor();     // Catch: IllegalArgumentException -> L13
            return true;
        L13:
            AdConfig.access$getTAG$cp();
            goto L14
        }

        public final int parseColor() throws IllegalArgumentException {
            return Color.parseColor(this.webviewBackground);
        }

        public final void setScrollThrottleInterval(long r3) {
            this.scrollThrottleInterval = r3;
        }

        public final boolean shouldRenderPopup() {
            return this.shouldRenderPopup;
        }
    }

    @Keep
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0019\u001a\u00020\u001aR\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$VastVideoConfig;", "", "<init>", "()V", "maxWrapperLimit", "", "getMaxWrapperLimit", "()I", "optimalVastVideoSize", "", "getOptimalVastVideoSize", "()J", "vastMaxAssetSize", "getVastMaxAssetSize", "bitRate", "Lcom/inmobi/media/core/config/models/AdConfig$BitRateConfig;", "getBitRate", "()Lcom/inmobi/media/core/config/models/AdConfig$BitRateConfig;", "allowedContentType", "", "", "getAllowedContentType", "()Ljava/util/List;", "allowedCompanionType", "getAllowedCompanionType", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class VastVideoConfig {

        @NotNull
        private final List<String> allowedCompanionType;

        @NotNull
        private final List<String> allowedContentType;

        @NotNull
        private final BitRateConfig bitRate;
        private final int maxWrapperLimit;
        private final long optimalVastVideoSize;
        private final long vastMaxAssetSize;

        public VastVideoConfig() {
            this.maxWrapperLimit = 5;
            this.optimalVastVideoSize = 3145728;
            this.vastMaxAssetSize = 31457280;
            this.bitRate = new BitRateConfig();
            this.allowedContentType = CollectionsKt.t(new String[]{"video/mp4", "video/3gp", "video/3gpp", "video/webm"});
            this.allowedCompanionType = CollectionsKt.t(new String[]{"image/jpeg", ImageFormats.MIME_TYPE_JPG, "image/png"});
        }

        @NotNull
        public final List<String> getAllowedCompanionType() {
            return this.allowedCompanionType;
        }

        @NotNull
        public final List<String> getAllowedContentType() {
            return this.allowedContentType;
        }

        @NotNull
        public final BitRateConfig getBitRate() {
            return this.bitRate;
        }

        public final int getMaxWrapperLimit() {
            return this.maxWrapperLimit;
        }

        public final long getOptimalVastVideoSize() {
            return this.optimalVastVideoSize;
        }

        public final long getVastMaxAssetSize() {
            return this.vastMaxAssetSize;
        }

        public final boolean isValid() {
            long r3 = this.optimalVastVideoSize;
            if (r3 <= 31457280) goto L5;
            return false;
        L5:
            if (r3 > 0) goto L7;
            return false;
        L7:
            if (this.maxWrapperLimit < 0) goto L17;
            long r4 = this.vastMaxAssetSize;
            if (r4 > 0) goto L11;
            return false;
        L11:
            if (r4 > 31457280) goto L19;
            return true;
        L19:
            return false;
        L17:
            return false;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$VideoCacheConfig;", "", "<init>", "()V", "isEnabled", "", "()Z", "maxSize", "", "getMaxSize", "()J", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class VideoCacheConfig {
        private final boolean isEnabled;
        private final long maxSize;

        public VideoCacheConfig() {
            this.isEnabled = true;
            this.maxSize = 100;
        }

        public final long getMaxSize() {
            return this.maxSize;
        }

        public final boolean isEnabled() {
            return this.isEnabled;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0014\u001a\u00020\u0005R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$VideoPlayerAudioConfig;", "", "<init>", "()V", "startMuted", "", "getStartMuted", "()Z", "muteIconWidth", "", "getMuteIconWidth", "()I", "muteIconHeight", "getMuteIconHeight", "muteIconMargin", "", "getMuteIconMargin", "()Ljava/util/List;", "muteIconPosition", "getMuteIconPosition", "isValid", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class VideoPlayerAudioConfig {
        private final int muteIconHeight;

        @NotNull
        private final List<Integer> muteIconMargin;
        private final int muteIconPosition;
        private final int muteIconWidth;
        private final boolean startMuted;

        public VideoPlayerAudioConfig() {
            this.startMuted = true;
            this.muteIconWidth = 25;
            this.muteIconHeight = 25;
            ArrayList r3 = new ArrayList(4);
            int r4 = 0;
        L3:
            if (r4 >= 4) goto L5;
            r3.add(10);
            r4 = r4 + 1;
            goto L3
        L5:
            this.muteIconMargin = r3;
        }

        public final int getMuteIconHeight() {
            return this.muteIconHeight;
        }

        @NotNull
        public final List<Integer> getMuteIconMargin() {
            return this.muteIconMargin;
        }

        public final int getMuteIconPosition() {
            return this.muteIconPosition;
        }

        public final int getMuteIconWidth() {
            return this.muteIconWidth;
        }

        public final boolean getStartMuted() {
            return this.startMuted;
        }

        public final boolean isValid() {
            if (this.muteIconMargin.size() != 4) goto L6;
            return true;
        L6:
            return false;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0014\u001a\u00020\u0005R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$VideoPlayerConfig;", "", "<init>", "()V", "loopVideoOnComplete", "", "getLoopVideoOnComplete", "()Z", "progressConfig", "Lcom/inmobi/media/core/config/models/AdConfig$VideoPlayerProgressConfig;", "getProgressConfig", "()Lcom/inmobi/media/core/config/models/AdConfig$VideoPlayerProgressConfig;", "audioConfig", "Lcom/inmobi/media/core/config/models/AdConfig$VideoPlayerAudioConfig;", "getAudioConfig", "()Lcom/inmobi/media/core/config/models/AdConfig$VideoPlayerAudioConfig;", "viewability", "Lcom/inmobi/media/core/config/models/AdConfig$VideoPlayerViewabilityConfig;", "getViewability", "()Lcom/inmobi/media/core/config/models/AdConfig$VideoPlayerViewabilityConfig;", "isValid", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class VideoPlayerConfig {

        @NotNull
        private final VideoPlayerAudioConfig audioConfig;
        private final boolean loopVideoOnComplete;

        @NotNull
        private final VideoPlayerProgressConfig progressConfig;

        @NotNull
        private final VideoPlayerViewabilityConfig viewability;

        public VideoPlayerConfig() {
            this.progressConfig = new VideoPlayerProgressConfig();
            this.audioConfig = new VideoPlayerAudioConfig();
            this.viewability = new VideoPlayerViewabilityConfig();
        }

        @NotNull
        public final VideoPlayerAudioConfig getAudioConfig() {
            return this.audioConfig;
        }

        public final boolean getLoopVideoOnComplete() {
            return this.loopVideoOnComplete;
        }

        @NotNull
        public final VideoPlayerProgressConfig getProgressConfig() {
            return this.progressConfig;
        }

        @NotNull
        public final VideoPlayerViewabilityConfig getViewability() {
            return this.viewability;
        }

        public final boolean isValid() {
            if (this.progressConfig.isValid() == true) goto L5;
            return false;
        L5:
            if (this.audioConfig.isValid() == true) goto L7;
            return false;
        L7:
            if (this.viewability.isValid() == false) goto L13;
            return true;
        L13:
            return false;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0005R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$VideoPlayerProgressConfig;", "", "<init>", "()V", "showProgress", "", "getShowProgress", "()Z", "foregroundColor", "", "", "getForegroundColor", "()Ljava/util/List;", "backgroundColor", "getBackgroundColor", "height", "getHeight", "()I", "progressPolling", "", "getProgressPolling", "()J", "isValid", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class VideoPlayerProgressConfig {

        @NotNull
        private final List<Integer> backgroundColor;

        @NotNull
        private final List<Integer> foregroundColor;
        private final int height;
        private final long progressPolling;
        private final boolean showProgress;

        public VideoPlayerProgressConfig() {
            ArrayList r3 = new ArrayList(4);
            int r4 = 0;
        L3:
            if (r4 >= 4) goto L5;
            r3.add(255);
            r4 = r4 + 1;
            goto L3
        L5:
            this.foregroundColor = r3;
            ArrayList r5 = new ArrayList(4);
            int r6 = 0;
        L6:
            if (r6 >= 4) goto L8;
            r5.add(0);
            r6 = r6 + 1;
            goto L6
        L8:
            this.backgroundColor = r5;
            this.height = 4;
            this.progressPolling = 100;
        }

        @NotNull
        public final List<Integer> getBackgroundColor() {
            return this.backgroundColor;
        }

        @NotNull
        public final List<Integer> getForegroundColor() {
            return this.foregroundColor;
        }

        public final int getHeight() {
            return this.height;
        }

        public final long getProgressPolling() {
            return this.progressPolling;
        }

        public final boolean getShowProgress() {
            return this.showProgress;
        }

        public final boolean isValid() {
            if (this.foregroundColor.size() == 4) goto L5;
            return false;
        L5:
            if (this.backgroundColor.size() != 4) goto L10;
            return true;
        L10:
            return false;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$VideoPlayerViewabilityConfig;", "", "<init>", "()V", "minPercentageVisible", "", "getMinPercentageVisible", "()I", "pollingInterval", "getPollingInterval", "minDimensions", "", "getMinDimensions", "()Ljava/util/List;", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class VideoPlayerViewabilityConfig {

        @NotNull
        private final List<Integer> minDimensions;
        private final int minPercentageVisible;
        private final int pollingInterval;

        public VideoPlayerViewabilityConfig() {
            this.minPercentageVisible = 50;
            this.pollingInterval = 200;
            ArrayList r3 = new ArrayList(2);
            int r4 = 0;
        L3:
            if (r4 >= 2) goto L5;
            r3.add(50);
            r4 = r4 + 1;
            goto L3
        L5:
            this.minDimensions = r3;
        }

        @NotNull
        public final List<Integer> getMinDimensions() {
            return this.minDimensions;
        }

        public final int getMinPercentageVisible() {
            return this.minPercentageVisible;
        }

        public final int getPollingInterval() {
            return this.pollingInterval;
        }

        public final boolean isValid() {
            if (this.minDimensions.size() != 2) goto L6;
            return true;
        L6:
            return false;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$VideoViewabilityConfig;", "", "<init>", "()V", "impressionMinPercentageViewed", "", "getImpressionMinPercentageViewed", "()I", "setImpressionMinPercentageViewed", "(I)V", "impressionMinTimeViewed", "getImpressionMinTimeViewed", "setImpressionMinTimeViewed", "videoMinPercentagePlay", "getVideoMinPercentagePlay", "setVideoMinPercentagePlay", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class VideoViewabilityConfig {
        private int impressionMinPercentageViewed;
        private int impressionMinTimeViewed;
        private int videoMinPercentagePlay;

        public VideoViewabilityConfig() {
            this.impressionMinPercentageViewed = 50;
            this.impressionMinTimeViewed = 2000;
            this.videoMinPercentagePlay = 50;
        }

        public final int getImpressionMinPercentageViewed() {
            return this.impressionMinPercentageViewed;
        }

        public final int getImpressionMinTimeViewed() {
            return this.impressionMinTimeViewed;
        }

        public final int getVideoMinPercentagePlay() {
            return this.videoMinPercentagePlay;
        }

        public final void setImpressionMinPercentageViewed(int r3) {
            this.impressionMinPercentageViewed = r3;
        }

        public final void setImpressionMinTimeViewed(int r3) {
            this.impressionMinTimeViewed = r3;
        }

        public final void setVideoMinPercentagePlay(int r3) {
            this.videoMinPercentagePlay = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001e\u001a\u00020\nJ\u0006\u0010\u001f\u001a\u00020\nJ\u0006\u0010 \u001a\u00020\nJ\u0006\u0010!\u001a\u00020\nJ\u0006\u0010\"\u001a\u00020\nJ\u0006\u0010#\u001a\u00020\nJ\u0006\u0010$\u001a\u00020\nJ\u0006\u0010%\u001a\u00020\nJ\u0006\u0010&\u001a\u00020\nJ\u0006\u0010'\u001a\u00020\nJ\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020)J\u0006\u0010+\u001a\u00020)J\u0006\u0010,\u001a\u00020\nJ\u0006\u0010-\u001a\u00020\nJ\u0006\u0010.\u001a\u00020/R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$ViewabilityConfig;", "", "<init>", "()V", "value", "", "windowPollingInterval", "getWindowPollingInterval", "()J", "visibilityThrottleMillis", "", "impressionPollIntervalMillis", "video", "Lcom/inmobi/media/core/config/models/AdConfig$VideoViewabilityConfig;", "audio", "Lcom/inmobi/media/core/config/models/AdConfig$AudioViewabilityConfig;", "web", "Lcom/inmobi/media/core/config/models/AdConfig$WebViewabilityConfig;", "omidConfig", "Lcom/inmobi/media/core/config/models/AdConfig$OmidConfig;", "getOmidConfig", "()Lcom/inmobi/media/core/config/models/AdConfig$OmidConfig;", "setOmidConfig", "(Lcom/inmobi/media/core/config/models/AdConfig$OmidConfig;)V", "banner", "Lcom/inmobi/media/core/config/models/AdConfig$BannerImpressionTypeConfig;", "int", "Lcom/inmobi/media/core/config/models/AdConfig$InterstitialImpressionTypeConfig;", "companion", "Lcom/inmobi/media/core/config/models/AdConfig$CompanionViewabilityConfig;", "getVideoImpressionMinPercentageViewed", "getVideoImpressionMinTimeViewed", "getVideoMinPercentagePlay", "getVisibilityThrottleMillis", "getImpressionPollIntervalMillis", "getWebImpressionMinPercentageViewed", "getWebImpressionMinTimeViewed", "getWebVisibilityThrottleMillis", "getAudioImpressionMinPercentageViewed", "getAudioImpressionMinTimeViewed", "getBannerImpressionType", "", "getAudioImpressionType", "getInterstitialImpressionType", "getCompanionVisibilityMinPercentageViewed", "getCompanionVisibilityThrottleMillis", "isValid", "", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ViewabilityConfig {

        @NotNull
        private AudioViewabilityConfig audio;

        @NotNull
        private BannerImpressionTypeConfig banner;

        @NotNull
        private CompanionViewabilityConfig companion;
        private int impressionPollIntervalMillis;

        /* JADX INFO: renamed from: int, reason: not valid java name */
        @NotNull
        private InterstitialImpressionTypeConfig f3int;

        @NotNull
        private OmidConfig omidConfig;

        @NotNull
        private VideoViewabilityConfig video;
        private int visibilityThrottleMillis;

        @NotNull
        private WebViewabilityConfig web;
        private long windowPollingInterval;

        public ViewabilityConfig() {
            this.windowPollingInterval = 500;
            this.visibilityThrottleMillis = 100;
            this.impressionPollIntervalMillis = 250;
            this.video = new VideoViewabilityConfig();
            this.audio = new AudioViewabilityConfig();
            this.web = new WebViewabilityConfig();
            this.omidConfig = new OmidConfig();
            this.banner = new BannerImpressionTypeConfig();
            this.f3int = new InterstitialImpressionTypeConfig();
            this.companion = new CompanionViewabilityConfig();
        }

        public final int getAudioImpressionMinPercentageViewed() {
            return this.audio.getImpressionMinPercentageViewed();
        }

        public final int getAudioImpressionMinTimeViewed() {
            return this.audio.getImpressionMinTimeViewed();
        }

        public final byte getAudioImpressionType() {
            return this.audio.getImpressionType();
        }

        public final byte getBannerImpressionType() {
            return this.banner.getImpressionType();
        }

        public final int getCompanionVisibilityMinPercentageViewed() {
            return this.companion.getImpressionMinPercentageViewed();
        }

        public final int getCompanionVisibilityThrottleMillis() {
            return this.companion.getVisibilityPollIntervalMillis();
        }

        public final int getImpressionPollIntervalMillis() {
            return this.impressionPollIntervalMillis;
        }

        public final byte getInterstitialImpressionType() {
            return this.f3int.getImpressionType();
        }

        @NotNull
        public final OmidConfig getOmidConfig() {
            return this.omidConfig;
        }

        public final int getVideoImpressionMinPercentageViewed() {
            return this.video.getImpressionMinPercentageViewed();
        }

        public final int getVideoImpressionMinTimeViewed() {
            return this.video.getImpressionMinTimeViewed();
        }

        public final int getVideoMinPercentagePlay() {
            return this.video.getVideoMinPercentagePlay();
        }

        public final int getVisibilityThrottleMillis() {
            return this.visibilityThrottleMillis;
        }

        public final int getWebImpressionMinPercentageViewed() {
            return this.web.getImpressionMinPercentageViewed();
        }

        public final int getWebImpressionMinTimeViewed() {
            return this.web.getImpressionMinTimeViewed();
        }

        public final int getWebVisibilityThrottleMillis() {
            return this.web.getImpressionPollIntervalMillis();
        }

        public final long getWindowPollingInterval() {
            return this.windowPollingInterval;
        }

        public final boolean isValid() {
            if (getVideoImpressionMinPercentageViewed() > 0) goto L5;
            return false;
        L5:
            if (getVideoImpressionMinPercentageViewed() <= 100) goto L7;
            return false;
        L7:
            if (getWebImpressionMinPercentageViewed() > 0) goto L9;
            return false;
        L9:
            if (getWebImpressionMinPercentageViewed() <= 100) goto L11;
            return false;
        L11:
            if (getWebVisibilityThrottleMillis() > 0) goto L13;
            return false;
        L13:
            if (getWebImpressionMinTimeViewed() >= 0) goto L15;
            return false;
        L15:
            if (getVideoImpressionMinTimeViewed() >= 0) goto L17;
            return false;
        L17:
            if (getCompanionVisibilityMinPercentageViewed() >= 0) goto L19;
            return false;
        L19:
            if (getVideoMinPercentagePlay() > 0) goto L21;
            return false;
        L21:
            if (getVideoMinPercentagePlay() <= 100) goto L23;
            return false;
        L23:
            if (getVisibilityThrottleMillis() >= 50) goto L25;
            return false;
        L25:
            if (getImpressionPollIntervalMillis() >= 50) goto L27;
            return false;
        L27:
            if (getCompanionVisibilityThrottleMillis() >= 50) goto L29;
            return false;
        L29:
            if (this.omidConfig.isValid() == false) goto L46;
            return true;
        L46:
            return false;
        }

        public final void setOmidConfig(@NotNull OmidConfig r3) {
            Intrinsics.h(r3, "<set-?>");
            this.omidConfig = r3;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001!B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b¨\u0006\""}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$WebAssetCacheConfig;", "", "", "cacheSize", "timeout", "maxRetries", "minAvailableDiskSpace", "cacheSizeToDiskSpaceMaxPercent", "<init>", "(IIIII)V", "component1", "()I", "component2", "component3", "component4", "component5", "copy", "(IIIII)Lcom/inmobi/media/core/config/models/AdConfig$WebAssetCacheConfig;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getCacheSize", "getTimeout", "getMaxRetries", "getMinAvailableDiskSpace", "getCacheSizeToDiskSpaceMaxPercent", "Companion", "com/inmobi/media/core/config/models/a", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WebAssetCacheConfig {

        @NotNull
        public static final a Companion = null;
        private static final int DEFAULT_CACHE_SIZE_MB = 15;
        private static final int DEFAULT_CACHE_SIZE_TO_DISK_SPACE_PERCENT = 10;
        private static final int DEFAULT_MAX_RETRIES = 1;
        private static final int DEFAULT_MIN_AVAILABLE_DISK_SPACE = 50;
        private static final int DEFAULT_TIMEOUT_MS = 5000;
        private final int cacheSize;
        private final int cacheSizeToDiskSpaceMaxPercent;
        private final int maxRetries;
        private final int minAvailableDiskSpace;
        private final int timeout;

        static {
            Companion = new a();
        }

        public WebAssetCacheConfig() {
            int r3 = 0;
            int r4 = 0;
            int r5 = 0;
            int r6 = 0;
            int r7 = 0;
            this(r3, r4, r5, r6, r7, 31, null);
        }

        public static /* synthetic */ WebAssetCacheConfig copy$default(WebAssetCacheConfig r3, int r4, int r5, int r6, int r7, int r8, int r9, Object r10) {
            if ((r9 & 1) == 0) goto L6;
            r4 = r3.cacheSize;
        L6:
            if ((r9 & 2) == 0) goto L9;
            r5 = r3.timeout;
        L9:
            if ((r9 & 4) == 0) goto L12;
            r6 = r3.maxRetries;
        L12:
            if ((r9 & 8) == 0) goto L15;
            r7 = r3.minAvailableDiskSpace;
        L15:
            if ((r9 & 16) == 0) goto L17;
            r8 = r3.cacheSizeToDiskSpaceMaxPercent;
        L17:
            int r11 = r7;
            int r12 = r8;
            int r13 = r6;
            int r14 = r4;
            return r3.copy(r14, r5, r13, r11, r12);
        }

        public final int component1() {
            return this.cacheSize;
        }

        public final int component2() {
            return this.timeout;
        }

        public final int component3() {
            return this.maxRetries;
        }

        public final int component4() {
            return this.minAvailableDiskSpace;
        }

        public final int component5() {
            return this.cacheSizeToDiskSpaceMaxPercent;
        }

        @NotNull
        public final WebAssetCacheConfig copy(int r7, int r8, int r9, int r10, int r11) {
            return new WebAssetCacheConfig(r7, r8, r9, r10, r11);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof WebAssetCacheConfig) == true) goto L8;
            return false;
        L8:
            WebAssetCacheConfig r6 = (WebAssetCacheConfig) r5;
            if (this.cacheSize == r6.cacheSize) goto L12;
            return false;
        L12:
            if (this.timeout == r6.timeout) goto L15;
            return false;
        L15:
            if (this.maxRetries == r6.maxRetries) goto L18;
            return false;
        L18:
            if (this.minAvailableDiskSpace == r6.minAvailableDiskSpace) goto L21;
            return false;
        L21:
            if (this.cacheSizeToDiskSpaceMaxPercent == r6.cacheSizeToDiskSpaceMaxPercent) goto L23;
            return false;
        L23:
            return true;
        }

        public final int getCacheSize() {
            return this.cacheSize;
        }

        public final int getCacheSizeToDiskSpaceMaxPercent() {
            return this.cacheSizeToDiskSpaceMaxPercent;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final int getMinAvailableDiskSpace() {
            return this.minAvailableDiskSpace;
        }

        public final int getTimeout() {
            return this.timeout;
        }

        public int hashCode() {
            int r3 = Integer.hashCode(this.cacheSize) * 31;
            int r4 = AbstractC2917fi.a(this.timeout, r3, 31);
            int r5 = AbstractC2917fi.a(this.maxRetries, r4, 31);
            int r6 = AbstractC2917fi.a(this.minAvailableDiskSpace, r5, 31);
            return Integer.hashCode(this.cacheSizeToDiskSpaceMaxPercent) + r6;
        }

        @NotNull
        public String toString() {
            return "WebAssetCacheConfig(cacheSize=" + this.cacheSize + ", timeout=" + this.timeout + ", maxRetries=" + this.maxRetries + ", minAvailableDiskSpace=" + this.minAvailableDiskSpace + ", cacheSizeToDiskSpaceMaxPercent=" + this.cacheSizeToDiskSpaceMaxPercent + ")";
        }

        public WebAssetCacheConfig(int r3, int r4, int r5, int r6, int r7) {
            this.cacheSize = r3;
            this.timeout = r4;
            this.maxRetries = r5;
            this.minAvailableDiskSpace = r6;
            this.cacheSizeToDiskSpaceMaxPercent = r7;
        }

        public /* synthetic */ WebAssetCacheConfig(int r3, int r4, int r5, int r6, int r7, int r8, DefaultConstructorMarker r9) {
            if ((r8 & 1) == 0) goto L6;
            r3 = 15;
        L6:
            if ((r8 & 2) == 0) goto L9;
            r4 = 5000;
        L9:
            if ((r8 & 4) == 0) goto L12;
            r5 = 1;
        L12:
            if ((r8 & 8) == 0) goto L15;
            r6 = 50;
        L15:
            if ((r8 & 16) == 0) goto L17;
            r7 = 10;
        L17:
            int r10 = r6;
            int r11 = r7;
            int r12 = r5;
            int r13 = r3;
            this(r13, r4, r12, r10, r11);
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/inmobi/media/core/config/models/AdConfig$WebViewabilityConfig;", "", "<init>", "()V", "impressionMinPercentageViewed", "", "getImpressionMinPercentageViewed", "()I", "setImpressionMinPercentageViewed", "(I)V", "impressionMinTimeViewed", "getImpressionMinTimeViewed", "setImpressionMinTimeViewed", "impressionPollIntervalMillis", "getImpressionPollIntervalMillis", "setImpressionPollIntervalMillis", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WebViewabilityConfig {
        private int impressionMinPercentageViewed;
        private int impressionMinTimeViewed;
        private int impressionPollIntervalMillis;

        public WebViewabilityConfig() {
            this.impressionMinPercentageViewed = 50;
            this.impressionMinTimeViewed = 1000;
            this.impressionPollIntervalMillis = 1000;
        }

        public final int getImpressionMinPercentageViewed() {
            return this.impressionMinPercentageViewed;
        }

        public final int getImpressionMinTimeViewed() {
            return this.impressionMinTimeViewed;
        }

        public final int getImpressionPollIntervalMillis() {
            return this.impressionPollIntervalMillis;
        }

        public final void setImpressionMinPercentageViewed(int r3) {
            this.impressionMinPercentageViewed = r3;
        }

        public final void setImpressionMinTimeViewed(int r3) {
            this.impressionMinTimeViewed = r3;
        }

        public final void setImpressionPollIntervalMillis(int r3) {
            this.impressionPollIntervalMillis = r3;
        }
    }

    static {
        Companion = new C3397z();
        DEFAULT_CONTEXTUAL_DATA_SKIP_FIELDS = CollectionsKt.n();
    }

    public AdConfig() {
        this.maxPoolSize = 10;
        this.url = DEFAULT_AD_SERVER_URL;
        this.customNwValidation = new CustomNetworkValidation();
        this.minimumRefreshInterval = 20;
        this.defaultRefreshInterval = 60;
        this.watermarkEnabled = true;
        this.mraid3 = new Mraid3Config();
        this.f2native = new NativeConfig();
        this.pingV2 = new PingsV2Config();
        this.hybridNative = new HybridNativeConfig();
        TimeoutConfigurations.Companion.getClass();
        TimeoutConfigurations r3 = new TimeoutConfigurations();
        r3.a0();
        this.timeouts = r3;
        this.inlineInstaller = new InlineInstaller();
        this.imai = new ImaiConfig();
        this.rendering = new RenderingConfig();
        this.mraid = new MraidConfig();
        this.viewability = new ViewabilityConfig();
        this.vastVideo = new VastVideoConfig();
        this.contextualData = new ContextualDataConfig();
        this.adQuality = new AdQualityConfig();
        this.adReport = new AdReportConfig();
        this.audio = new AudioConfig();
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
        int r8 = 0;
        this.webAssetCache = new WebAssetCacheConfig(r4, r5, r6, r7, r8, 31, null);
        this.cache = MapsKt.p(new Pair[]{TuplesKt.a(TtmlNode.RUBY_BASE, new CacheConfig()), TuplesKt.a("banner", new CacheConfig()), TuplesKt.a("audio", new CacheConfig()), TuplesKt.a("int", new CacheConfig()), TuplesKt.a(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE, new CacheConfig())});
    }

    public static final /* synthetic */ List access$getDEFAULT_CONTEXTUAL_DATA_SKIP_FIELDS$cp() {
        return DEFAULT_CONTEXTUAL_DATA_SKIP_FIELDS;
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return TAG;
    }

    @NotNull
    public final AdQualityConfig getAdQuality() {
        return this.adQuality;
    }

    @NotNull
    public final AdReportConfig getAdReport() {
        return this.adReport;
    }

    @Nullable
    public final N0 getAdReqDeprecateChecker() {
        if (this.adReqDeprecateChecker != null) goto L14;
        String r3 = this.deprecate;
        N0 r4 = null;
        if (r3 != null) goto L7;
    L12:
        this.adReqDeprecateChecker = r4;
        goto L14
    L7:
        if (F3.a(r3) == true) goto L10;
        r3 = null;
    L10:
        if (r3 == null) goto L12;
        r4 = new N0(r3);
    L14:
        return this.adReqDeprecateChecker;
    }

    public final boolean getApplyGzipReq() {
        return this.applyGzipReq;
    }

    @NotNull
    public final AudioConfig getAudio() {
        return this.audio;
    }

    @NotNull
    public final CacheConfig getCacheConfig(@NotNull String r3) {
        Intrinsics.h(r3, "adType");
        CacheConfig r4 = this.cache.get(r3);
        if (r4 != null) goto L8;
        CacheConfig r5 = this.cache.get(TtmlNode.RUBY_BASE);
        if (r5 == null) goto L7;
        return r5;
    L7:
        return new CacheConfig();
    L8:
        return r4;
    }

    @NotNull
    public final ContextualDataConfig getContextualData() {
        return this.contextualData;
    }

    @Nullable
    public final CustomNetworkValidation getCustomNwValidation() {
        return this.customNwValidation;
    }

    public final int getDefaultRefreshInterval() {
        return this.defaultRefreshInterval;
    }

    public final boolean getEnableCookiesOnInAppBrowser() {
        return this.enableCookiesOnInAppBrowser;
    }

    @NotNull
    public final HybridNativeConfig getHybridNative() {
        return this.hybridNative;
    }

    @NotNull
    public final ImaiConfig getImaiConfig() {
        return this.imai;
    }

    @NotNull
    public final InlineInstaller getInlineInstaller() {
        return this.inlineInstaller;
    }

    public final int getMaxPoolSize() {
        return this.maxPoolSize;
    }

    public final int getMinimumRefreshInterval() {
        return this.minimumRefreshInterval;
    }

    @NotNull
    public final Mraid3Config getMraid3Config() {
        return this.mraid3;
    }

    @NotNull
    public final MraidConfig getMraidConfig() {
        return this.mraid;
    }

    @NotNull
    public final NativeConfig getNative() {
        return this.f2native;
    }

    public final boolean getPartialTabsEnabled() {
        return this.partialTabsEnabled;
    }

    @NotNull
    public final PingsV2Config getPingsV2Config() {
        return this.pingV2;
    }

    @NotNull
    public final RenderingConfig getRendering() {
        return this.rendering;
    }

    public final boolean getSkipNetCheckHB() {
        return this.skipNetCheckHB;
    }

    public final boolean getSkipNetworkValidationFeatureEnabled() {
        return this.skipNetworkValidationFeatureEnabled;
    }

    @NotNull
    public final TimeoutConfigurations getTimeouts() {
        return this.timeouts;
    }

    @Override // com.inmobi.media.core.config.models.Config
    @NotNull
    public String getType() {
        return b.JSON_KEY_ADS;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final VastVideoConfig getVastVideo() {
        return this.vastVideo;
    }

    @NotNull
    public final ViewabilityConfig getViewability() {
        return this.viewability;
    }

    public final boolean getWatermarkEnabled() {
        return this.watermarkEnabled;
    }

    @NotNull
    public final WebAssetCacheConfig getWebAssetCache() {
        return this.webAssetCache;
    }

    public final boolean isCCTEnabled() {
        return this.cctEnabled;
    }

    @Override // com.inmobi.media.core.config.models.Config
    public boolean isValid() {
        if (this.maxPoolSize > 0) goto L5;
    L41:
        return false;
    L5:
        if (H6.a(this.url) == true) goto L41;
        int r3 = this.minimumRefreshInterval;
        if (r3 < 0) goto L41;
        int r4 = this.defaultRefreshInterval;
        if (r4 < 0) goto L41;
        if (r3 > r4) goto L41;
        Iterator<Map.Entry<String, CacheConfig>> r5 = this.cache.entrySet().iterator();
    L15:
        if (r5.hasNext() == false) goto L19;
        if (r5.next().getValue().isValid() == true) goto L15;
        return false;
    L19:
        this.timeouts.a0();
        if (this.contextualData.isValid() == false) goto L41;
        if (this.adQuality.isValid() == false) goto L41;
        if (this.imai.isValid() == false) goto L41;
        if (this.mraid.isValid() == false) goto L41;
        if (this.timeouts.Z() == false) goto L41;
        if (this.rendering.isValid() == false) goto L41;
        if (this.vastVideo.isValid() == false) goto L41;
        if (this.viewability.isValid() == false) goto L41;
        if (this.audio.isValid() == false) goto L41;
        if (this.f2native.isValid() == false) goto L41;
        return true;
    }

    public final void setAdQuality(@NotNull AdQualityConfig r3) {
        Intrinsics.h(r3, "<set-?>");
        this.adQuality = r3;
    }

    public final void setAdReport(@NotNull AdReportConfig r3) {
        Intrinsics.h(r3, "<set-?>");
        this.adReport = r3;
    }

    public final void setAdReqDeprecateChecker(@Nullable N0 r3) {
        this.adReqDeprecateChecker = r3;
    }

    public final void setApplyGzipReq(boolean r3) {
        this.applyGzipReq = r3;
    }

    public final void setAudio(@NotNull AudioConfig r3) {
        Intrinsics.h(r3, "<set-?>");
        this.audio = r3;
    }

    public final void setContextualData(@NotNull ContextualDataConfig r3) {
        Intrinsics.h(r3, "<set-?>");
        this.contextualData = r3;
    }

    public final void setCustomNwValidation(@Nullable CustomNetworkValidation r3) {
        this.customNwValidation = r3;
    }

    public final void setDefaultRefreshInterval(int r3) {
        this.defaultRefreshInterval = r3;
    }

    public final void setEnableCookiesOnInAppBrowser(boolean r3) {
        this.enableCookiesOnInAppBrowser = r3;
    }

    public final void setHybridNative(@NotNull HybridNativeConfig r3) {
        Intrinsics.h(r3, "<set-?>");
        this.hybridNative = r3;
    }

    public final void setMinimumRefreshInterval(int r3) {
        this.minimumRefreshInterval = r3;
    }

    public final void setPartialTabsEnabled(boolean r3) {
        this.partialTabsEnabled = r3;
    }

    public final void setRendering(@NotNull RenderingConfig r3) {
        Intrinsics.h(r3, "<set-?>");
        this.rendering = r3;
    }

    public final void setSkipNetCheckHB(boolean r3) {
        this.skipNetCheckHB = r3;
    }

    public final void setSkipNetworkValidationFeatureEnabled(boolean r3) {
        this.skipNetworkValidationFeatureEnabled = r3;
    }

    public final void setTimeouts(@NotNull TimeoutConfigurations r3) {
        Intrinsics.h(r3, "<set-?>");
        this.timeouts = r3;
    }

    public final void setUrl(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.url = r3;
    }

    public final void setVastVideo(@NotNull VastVideoConfig r3) {
        Intrinsics.h(r3, "<set-?>");
        this.vastVideo = r3;
    }

    public final void setViewability(@NotNull ViewabilityConfig r3) {
        Intrinsics.h(r3, "<set-?>");
        this.viewability = r3;
    }

    public final void setWebAssetCache(@NotNull WebAssetCacheConfig r3) {
        Intrinsics.h(r3, "<set-?>");
        this.webAssetCache = r3;
    }
}
