package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.InlineMe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaItem {
    public static final String DEFAULT_MEDIA_ID = "";
    public static final MediaItem EMPTY = null;
    private static final String FIELD_CLIPPING_PROPERTIES = null;
    private static final String FIELD_LIVE_CONFIGURATION = null;
    private static final String FIELD_LOCAL_CONFIGURATION = null;
    private static final String FIELD_MEDIA_ID = null;
    private static final String FIELD_MEDIA_METADATA = null;
    private static final String FIELD_REQUEST_METADATA = null;
    public final ClippingConfiguration clippingConfiguration;

    @UnstableApi
    @Deprecated
    public final ClippingProperties clippingProperties;
    public final LiveConfiguration liveConfiguration;

    @Nullable
    public final LocalConfiguration localConfiguration;
    public final String mediaId;
    public final MediaMetadata mediaMetadata;

    @Nullable
    @UnstableApi
    @Deprecated
    public final LocalConfiguration playbackProperties;
    public final RequestMetadata requestMetadata;

    /* JADX INFO: renamed from: androidx.media3.common.MediaItem$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class AdsConfiguration {
        private static final String FIELD_AD_TAG_URI = null;
        public final Uri adTagUri;

        @Nullable
        public final Object adsId;

        public static final class Builder {
            private Uri adTagUri;

            @Nullable
            private Object adsId;

            public Builder(Uri r3) {
                this.adTagUri = r3;
            }

            static /* synthetic */ Uri access$1600(Builder r3) {
                return r3.adTagUri;
            }

            static /* synthetic */ Object access$1700(Builder r3) {
                return r3.adsId;
            }

            public AdsConfiguration build() {
                return new AdsConfiguration(this, null);
            }

            @CanIgnoreReturnValue
            public Builder setAdTagUri(Uri r3) {
                this.adTagUri = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setAdsId(@Nullable Object r3) {
                this.adsId = r3;
                return this;
            }
        }

        static {
            FIELD_AD_TAG_URI = Util.intToStringMaxRadix(0);
        }

        /* synthetic */ AdsConfiguration(Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        @UnstableApi
        public static AdsConfiguration fromBundle(Bundle r3) {
            Uri r4 = (Uri) r3.getParcelable(FIELD_AD_TAG_URI);
            Preconditions.t(r4);
            return new Builder(r4).build();
        }

        public Builder buildUpon() {
            return new Builder(this.adTagUri).setAdsId(this.adsId);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof AdsConfiguration) == true) goto L8;
            return false;
        L8:
            AdsConfiguration r6 = (AdsConfiguration) r5;
            if (this.adTagUri.equals(r6.adTagUri) == true) goto L11;
        L13:
            return false;
        L11:
            if (Objects.equals(this.adsId, r6.adsId) == false) goto L13;
            return true;
        }

        public int hashCode() {
            int r3 = this.adTagUri.hashCode() * 31;
            Object r4 = this.adsId;
            if (r4 == null) goto L5;
            int r5 = r4.hashCode();
        L7:
            return r3 + r5;
        L5:
            r5 = 0;
            goto L7
        }

        @UnstableApi
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putParcelable(FIELD_AD_TAG_URI, this.adTagUri);
            return r3;
        }

        private AdsConfiguration(Builder r3) {
            this.adTagUri = Builder.access$1600(r3);
            this.adsId = Builder.access$1700(r3);
        }
    }

    public static final class Builder {

        @Nullable
        private AdsConfiguration adsConfiguration;
        private ClippingConfiguration.Builder clippingConfiguration;

        @Nullable
        private String customCacheKey;
        private DrmConfiguration.Builder drmConfiguration;
        private long imageDurationMs;
        private LiveConfiguration.Builder liveConfiguration;

        @Nullable
        private String mediaId;

        @Nullable
        private MediaMetadata mediaMetadata;

        @Nullable
        private String mimeType;
        private RequestMetadata requestMetadata;
        private List<StreamKey> streamKeys;
        private ImmutableList<SubtitleConfiguration> subtitleConfigurations;

        @Nullable
        private Object tag;

        @Nullable
        private Uri uri;

        /* synthetic */ Builder(MediaItem r3, AnonymousClass1 r4) {
            this(r3);
        }

        public MediaItem build() {
            if (DrmConfiguration.Builder.access$200(this.drmConfiguration) != null) goto L5;
        L8:
            boolean r3 = true;
        L9:
            Preconditions.z(r3);
            Uri r4 = this.uri;
            DrmConfiguration r5 = null;
            if (r4 == null) goto L15;
            String r6 = this.mimeType;
            if (DrmConfiguration.Builder.access$300(this.drmConfiguration) == null) goto L14;
            r5 = this.drmConfiguration.build();
        L14:
            LocalConfiguration r7 = new LocalConfiguration(r4, r6, r5, this.adsConfiguration, this.streamKeys, this.customCacheKey, this.subtitleConfigurations, this.tag, this.imageDurationMs, null);
        L16:
            String r8 = this.mediaId;
            if (r8 == null) goto L19;
        L18:
            String r9 = r8;
            ClippingProperties r10 = this.clippingConfiguration.buildClippingProperties();
            LiveConfiguration r11 = this.liveConfiguration.build();
            MediaMetadata r12 = this.mediaMetadata;
            if (r12 != null) goto L25;
            r12 = MediaMetadata.EMPTY;
        L25:
            return new MediaItem(r9, r10, r7, r11, r12, this.requestMetadata, null);
        L19:
            r8 = "";
            goto L18
        L15:
            r7 = null;
            goto L16
        L5:
            if (DrmConfiguration.Builder.access$300(this.drmConfiguration) != null) goto L8;
            r3 = false;
            goto L9
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setAdTagUri(@Nullable String r3) {
            if (r3 == null) goto L4;
            Uri r4 = Uri.parse(r3);
        L6:
            return setAdTagUri(r4);
        L4:
            r4 = null;
            goto L6
        }

        @CanIgnoreReturnValue
        public Builder setAdsConfiguration(@Nullable AdsConfiguration r3) {
            this.adsConfiguration = r3;
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setClipEndPositionMs(long r3) {
            this.clippingConfiguration.setEndPositionMs(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setClipRelativeToDefaultPosition(boolean r3) {
            this.clippingConfiguration.setRelativeToDefaultPosition(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setClipRelativeToLiveWindow(boolean r3) {
            this.clippingConfiguration.setRelativeToLiveWindow(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setClipStartPositionMs(@IntRange(from = 0) long r3) {
            this.clippingConfiguration.setStartPositionMs(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setClipStartsAtKeyFrame(boolean r3) {
            this.clippingConfiguration.setStartsAtKeyFrame(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setClippingConfiguration(ClippingConfiguration r3) {
            this.clippingConfiguration = r3.buildUpon();
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        public Builder setCustomCacheKey(@Nullable String r3) {
            this.customCacheKey = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setDrmConfiguration(@Nullable DrmConfiguration r3) {
            if (r3 == null) goto L4;
            DrmConfiguration.Builder r4 = r3.buildUpon();
        L5:
            this.drmConfiguration = r4;
            return this;
        L4:
            r4 = new DrmConfiguration.Builder(null);
            goto L5
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setDrmForceDefaultLicenseUri(boolean r3) {
            this.drmConfiguration.setForceDefaultLicenseUri(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setDrmKeySetId(@Nullable byte[] r3) {
            this.drmConfiguration.setKeySetId(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setDrmLicenseRequestHeaders(@Nullable Map<String, String> r3) {
            DrmConfiguration.Builder r4 = this.drmConfiguration;
            if (r3 != null) goto L6;
            r3 = ImmutableMap.t();
        L6:
            r4.setLicenseRequestHeaders(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setDrmLicenseUri(@Nullable Uri r3) {
            this.drmConfiguration.setLicenseUri(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setDrmMultiSession(boolean r3) {
            this.drmConfiguration.setMultiSession(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setDrmPlayClearContentWithoutKey(boolean r3) {
            this.drmConfiguration.setPlayClearContentWithoutKey(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setDrmSessionForClearPeriods(boolean r3) {
            this.drmConfiguration.setForceSessionsForAudioAndVideoTracks(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setDrmSessionForClearTypes(@Nullable List<Integer> r3) {
            DrmConfiguration.Builder r4 = this.drmConfiguration;
            if (r3 != null) goto L6;
            r3 = ImmutableList.F();
        L6:
            r4.setForcedSessionTrackTypes(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setDrmUuid(@Nullable UUID r3) {
            DrmConfiguration.Builder.access$100(this.drmConfiguration, r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        public Builder setImageDurationMs(long r3) {
            if (r3 <= 0) goto L5;
        L8:
            boolean r4 = true;
        L9:
            Preconditions.d(r4);
            this.imageDurationMs = r3;
            return this;
        L5:
            if (r3 == (-9223372036854775807L)) goto L8;
            r4 = false;
            goto L9
        }

        @CanIgnoreReturnValue
        public Builder setLiveConfiguration(LiveConfiguration r3) {
            this.liveConfiguration = r3.buildUpon();
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setLiveMaxOffsetMs(long r3) {
            this.liveConfiguration.setMaxOffsetMs(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setLiveMaxPlaybackSpeed(float r3) {
            this.liveConfiguration.setMaxPlaybackSpeed(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setLiveMinOffsetMs(long r3) {
            this.liveConfiguration.setMinOffsetMs(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setLiveMinPlaybackSpeed(float r3) {
            this.liveConfiguration.setMinPlaybackSpeed(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setLiveTargetOffsetMs(long r3) {
            this.liveConfiguration.setTargetOffsetMs(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMediaId(String r3) {
            this.mediaId = (String) Preconditions.t(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMediaMetadata(MediaMetadata r3) {
            this.mediaMetadata = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMimeType(@Nullable String r3) {
            this.mimeType = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setRequestMetadata(RequestMetadata r3) {
            this.requestMetadata = r3;
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        public Builder setStreamKeys(@Nullable List<StreamKey> r3) {
            if (r3 != null) goto L4;
        L6:
            List<StreamKey> r4 = Collections.EMPTY_LIST;
        L7:
            this.streamKeys = r4;
            return this;
        L4:
            if (r3.isEmpty() == true) goto L6;
            r4 = Collections.unmodifiableList(new ArrayList(r3));
            goto L7
        }

        @CanIgnoreReturnValue
        public Builder setSubtitleConfigurations(List<SubtitleConfiguration> r3) {
            this.subtitleConfigurations = ImmutableList.y(r3);
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setSubtitles(@Nullable List<Subtitle> r3) {
            if (r3 == null) goto L4;
            ImmutableList<SubtitleConfiguration> r4 = ImmutableList.y(r3);
        L5:
            this.subtitleConfigurations = r4;
            return this;
        L4:
            r4 = ImmutableList.F();
            goto L5
        }

        @CanIgnoreReturnValue
        public Builder setTag(@Nullable Object r3) {
            this.tag = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setUri(@Nullable String r3) {
            if (r3 != null) goto L4;
            Uri r4 = null;
        L6:
            return setUri(r4);
        L4:
            r4 = Uri.parse(r3);
            goto L6
        }

        public Builder() {
            this.clippingConfiguration = new ClippingConfiguration.Builder();
            this.drmConfiguration = new DrmConfiguration.Builder(null);
            this.streamKeys = Collections.EMPTY_LIST;
            this.subtitleConfigurations = ImmutableList.F();
            this.liveConfiguration = new LiveConfiguration.Builder();
            this.requestMetadata = RequestMetadata.EMPTY;
            this.imageDurationMs = -9223372036854775807L;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setAdTagUri(@Nullable Uri r3) {
            return setAdTagUri(r3, null);
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setDrmLicenseUri(@Nullable String r3) {
            this.drmConfiguration.setLicenseUri(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setUri(@Nullable Uri r3) {
            this.uri = r3;
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        @Deprecated
        public Builder setAdTagUri(@Nullable Uri r3, @Nullable Object r4) {
            if (r3 == null) goto L4;
            AdsConfiguration r5 = new AdsConfiguration.Builder(r3).setAdsId(r4).build();
        L5:
            this.adsConfiguration = r5;
            return this;
        L4:
            r5 = null;
            goto L5
        }

        private Builder(MediaItem r3) {
            this();
            this.clippingConfiguration = r3.clippingConfiguration.buildUpon();
            this.mediaId = r3.mediaId;
            this.mediaMetadata = r3.mediaMetadata;
            this.liveConfiguration = r3.liveConfiguration.buildUpon();
            this.requestMetadata = r3.requestMetadata;
            LocalConfiguration r4 = r3.localConfiguration;
            if (r4 == null) goto L10;
            this.customCacheKey = r4.customCacheKey;
            this.mimeType = r4.mimeType;
            this.uri = r4.uri;
            this.streamKeys = r4.streamKeys;
            this.subtitleConfigurations = r4.subtitleConfigurations;
            this.tag = r4.tag;
            DrmConfiguration r5 = r4.drmConfiguration;
            if (r5 == null) goto L7;
            DrmConfiguration.Builder r6 = r5.buildUpon();
        L8:
            this.drmConfiguration = r6;
            this.adsConfiguration = r4.adsConfiguration;
            this.imageDurationMs = r4.imageDurationMs;
            return;
        L7:
            r6 = new DrmConfiguration.Builder(null);
            goto L8
        }
    }

    public static class ClippingConfiguration {
        private static final String FIELD_ALLOW_UNSEEKABLE_MEDIA = null;
        private static final String FIELD_END_POSITION_MS = null;

        @VisibleForTesting
        static final String FIELD_END_POSITION_US = null;
        private static final String FIELD_RELATIVE_TO_DEFAULT_POSITION = null;
        private static final String FIELD_RELATIVE_TO_LIVE_WINDOW = null;
        private static final String FIELD_STARTS_AT_KEY_FRAME = null;
        private static final String FIELD_START_POSITION_MS = null;

        @VisibleForTesting
        static final String FIELD_START_POSITION_US = null;
        public static final ClippingConfiguration UNSET = null;

        @UnstableApi
        public final boolean allowUnseekableMedia;
        public final long endPositionMs;

        @UnstableApi
        public final long endPositionUs;
        public final boolean relativeToDefaultPosition;
        public final boolean relativeToLiveWindow;

        @IntRange(from = 0)
        public final long startPositionMs;

        @IntRange(from = 0)
        @UnstableApi
        public final long startPositionUs;
        public final boolean startsAtKeyFrame;

        public static final class Builder {
            private boolean allowUnseekableMedia;
            private long endPositionUs;
            private boolean relativeToDefaultPosition;
            private boolean relativeToLiveWindow;
            private long startPositionUs;
            private boolean startsAtKeyFrame;

            /* synthetic */ Builder(ClippingConfiguration r3, AnonymousClass1 r4) {
                this(r3);
            }

            static /* synthetic */ long access$3900(Builder r3) {
                return r3.startPositionUs;
            }

            static /* synthetic */ long access$4000(Builder r3) {
                return r3.endPositionUs;
            }

            static /* synthetic */ boolean access$4100(Builder r3) {
                return r3.relativeToLiveWindow;
            }

            static /* synthetic */ boolean access$4200(Builder r3) {
                return r3.relativeToDefaultPosition;
            }

            static /* synthetic */ boolean access$4300(Builder r3) {
                return r3.startsAtKeyFrame;
            }

            static /* synthetic */ boolean access$4400(Builder r3) {
                return r3.allowUnseekableMedia;
            }

            public ClippingConfiguration build() {
                return new ClippingConfiguration(this, null);
            }

            @UnstableApi
            @Deprecated
            public ClippingProperties buildClippingProperties() {
                return new ClippingProperties(this, null);
            }

            @CanIgnoreReturnValue
            @UnstableApi
            public Builder setAllowUnseekableMedia(boolean r3) {
                this.allowUnseekableMedia = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setEndPositionMs(long r3) {
                return setEndPositionUs(Util.msToUs(r3));
            }

            @CanIgnoreReturnValue
            @UnstableApi
            public Builder setEndPositionUs(long r3) {
                if (r3 != Long.MIN_VALUE) goto L5;
            L8:
                boolean r4 = true;
            L9:
                Preconditions.d(r4);
                this.endPositionUs = r3;
                return this;
            L5:
                if (r3 >= 0) goto L8;
                r4 = false;
                goto L9
            }

            @CanIgnoreReturnValue
            public Builder setRelativeToDefaultPosition(boolean r3) {
                this.relativeToDefaultPosition = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setRelativeToLiveWindow(boolean r3) {
                this.relativeToLiveWindow = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setStartPositionMs(@IntRange(from = 0) long r3) {
                return setStartPositionUs(Util.msToUs(r3));
            }

            @CanIgnoreReturnValue
            @UnstableApi
            public Builder setStartPositionUs(@IntRange(from = 0) long r3) {
                if (r3 < 0) goto L5;
                boolean r4 = true;
            L6:
                Preconditions.d(r4);
                this.startPositionUs = r3;
                return this;
            L5:
                r4 = false;
                goto L6
            }

            @CanIgnoreReturnValue
            public Builder setStartsAtKeyFrame(boolean r3) {
                this.startsAtKeyFrame = r3;
                return this;
            }

            public Builder() {
                this.endPositionUs = Long.MIN_VALUE;
            }

            private Builder(ClippingConfiguration r3) {
                this.startPositionUs = r3.startPositionUs;
                this.endPositionUs = r3.endPositionUs;
                this.relativeToLiveWindow = r3.relativeToLiveWindow;
                this.relativeToDefaultPosition = r3.relativeToDefaultPosition;
                this.startsAtKeyFrame = r3.startsAtKeyFrame;
                this.allowUnseekableMedia = r3.allowUnseekableMedia;
            }
        }

        static {
            UNSET = new Builder().build();
            FIELD_START_POSITION_MS = Util.intToStringMaxRadix(0);
            FIELD_END_POSITION_MS = Util.intToStringMaxRadix(1);
            FIELD_RELATIVE_TO_LIVE_WINDOW = Util.intToStringMaxRadix(2);
            FIELD_RELATIVE_TO_DEFAULT_POSITION = Util.intToStringMaxRadix(3);
            FIELD_STARTS_AT_KEY_FRAME = Util.intToStringMaxRadix(4);
            FIELD_START_POSITION_US = Util.intToStringMaxRadix(5);
            FIELD_END_POSITION_US = Util.intToStringMaxRadix(6);
            FIELD_ALLOW_UNSEEKABLE_MEDIA = Util.intToStringMaxRadix(7);
        }

        /* synthetic */ ClippingConfiguration(Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        @UnstableApi
        public static ClippingProperties fromBundle(Bundle r7) {
            Builder r3 = new Builder();
            String r4 = FIELD_START_POSITION_MS;
            ClippingConfiguration r5 = UNSET;
            Builder r6 = r3.setStartPositionMs(r7.getLong(r4, r5.startPositionMs)).setEndPositionMs(r7.getLong(FIELD_END_POSITION_MS, r5.endPositionMs)).setRelativeToLiveWindow(r7.getBoolean(FIELD_RELATIVE_TO_LIVE_WINDOW, r5.relativeToLiveWindow)).setRelativeToDefaultPosition(r7.getBoolean(FIELD_RELATIVE_TO_DEFAULT_POSITION, r5.relativeToDefaultPosition)).setStartsAtKeyFrame(r7.getBoolean(FIELD_STARTS_AT_KEY_FRAME, r5.startsAtKeyFrame)).setAllowUnseekableMedia(r7.getBoolean(FIELD_ALLOW_UNSEEKABLE_MEDIA, r5.allowUnseekableMedia));
            long r8 = r7.getLong(FIELD_START_POSITION_US, r5.startPositionUs);
            if (r8 == r5.startPositionUs) goto L5;
            r6.setStartPositionUs(r8);
        L5:
            long r9 = r7.getLong(FIELD_END_POSITION_US, r5.endPositionUs);
            if (r9 == r5.endPositionUs) goto L9;
            r6.setEndPositionUs(r9);
        L9:
            return r6.buildClippingProperties();
        }

        public Builder buildUpon() {
            return new Builder(this, null);
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof ClippingConfiguration) == true) goto L8;
            return false;
        L8:
            ClippingConfiguration r9 = (ClippingConfiguration) r8;
            if (this.startPositionUs == r9.startPositionUs) goto L11;
        L21:
            return false;
        L11:
            if (this.endPositionUs != r9.endPositionUs) goto L21;
            if (this.relativeToLiveWindow != r9.relativeToLiveWindow) goto L21;
            if (this.relativeToDefaultPosition != r9.relativeToDefaultPosition) goto L21;
            if (this.startsAtKeyFrame != r9.startsAtKeyFrame) goto L21;
            if (this.allowUnseekableMedia != r9.allowUnseekableMedia) goto L21;
            return true;
        }

        public int hashCode() {
            long r3 = this.startPositionUs;
            int r4 = ((int) (r3 ^ (r3 >>> 32))) * 31;
            long r5 = this.endPositionUs;
            return ((((((((r4 + ((int) ((r5 >>> 32) ^ r5))) * 31) + (this.relativeToLiveWindow ? 1 : 0)) * 31) + (this.relativeToDefaultPosition ? 1 : 0)) * 31) + (this.startsAtKeyFrame ? 1 : 0)) * 31) + (this.allowUnseekableMedia ? 1 : 0);
        }

        @UnstableApi
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            long r4 = this.startPositionMs;
            ClippingConfiguration r5 = UNSET;
            if (r4 == r5.startPositionMs) goto L5;
            r3.putLong(FIELD_START_POSITION_MS, r4);
        L5:
            long r6 = this.endPositionMs;
            if (r6 == r5.endPositionMs) goto L8;
            r3.putLong(FIELD_END_POSITION_MS, r6);
        L8:
            long r7 = this.startPositionUs;
            if (r7 == r5.startPositionUs) goto L11;
            r3.putLong(FIELD_START_POSITION_US, r7);
        L11:
            long r8 = this.endPositionUs;
            if (r8 == r5.endPositionUs) goto L14;
            r3.putLong(FIELD_END_POSITION_US, r8);
        L14:
            boolean r9 = this.relativeToLiveWindow;
            if (r9 == r5.relativeToLiveWindow) goto L17;
            r3.putBoolean(FIELD_RELATIVE_TO_LIVE_WINDOW, r9);
        L17:
            boolean r10 = this.relativeToDefaultPosition;
            if (r10 == r5.relativeToDefaultPosition) goto L20;
            r3.putBoolean(FIELD_RELATIVE_TO_DEFAULT_POSITION, r10);
        L20:
            boolean r11 = this.startsAtKeyFrame;
            if (r11 == r5.startsAtKeyFrame) goto L23;
            r3.putBoolean(FIELD_STARTS_AT_KEY_FRAME, r11);
        L23:
            boolean r12 = this.allowUnseekableMedia;
            if (r12 == r5.allowUnseekableMedia) goto L26;
            r3.putBoolean(FIELD_ALLOW_UNSEEKABLE_MEDIA, r12);
        L26:
            return r3;
        }

        private ClippingConfiguration(Builder r3) {
            this.startPositionMs = Util.usToMs(Builder.access$3900(r3));
            this.endPositionMs = Util.usToMs(Builder.access$4000(r3));
            this.startPositionUs = Builder.access$3900(r3);
            this.endPositionUs = Builder.access$4000(r3);
            this.relativeToLiveWindow = Builder.access$4100(r3);
            this.relativeToDefaultPosition = Builder.access$4200(r3);
            this.startsAtKeyFrame = Builder.access$4300(r3);
            this.allowUnseekableMedia = Builder.access$4400(r3);
        }
    }

    @UnstableApi
    @Deprecated
    public static final class ClippingProperties extends ClippingConfiguration {
        public static final ClippingProperties UNSET = null;

        static {
            UNSET = new ClippingConfiguration.Builder().buildClippingProperties();
        }

        /* synthetic */ ClippingProperties(ClippingConfiguration.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private ClippingProperties(ClippingConfiguration.Builder r3) {
            super(r3, null);
        }
    }

    public static final class DrmConfiguration {
        private static final String FIELD_FORCED_SESSION_TRACK_TYPES = null;
        private static final String FIELD_FORCE_DEFAULT_LICENSE_URI = null;
        private static final String FIELD_KEY_SET_ID = null;
        private static final String FIELD_LICENSE_REQUEST_HEADERS = null;
        private static final String FIELD_LICENSE_URI = null;
        private static final String FIELD_MULTI_SESSION = null;

        @VisibleForTesting
        static final String FIELD_PLAY_CLEAR_CONTENT_WITHOUT_KEY = null;
        private static final String FIELD_SCHEME = null;
        public final boolean forceDefaultLicenseUri;
        public final ImmutableList<Integer> forcedSessionTrackTypes;

        @Nullable
        private final byte[] keySetId;
        public final ImmutableMap<String, String> licenseRequestHeaders;

        @Nullable
        public final Uri licenseUri;
        public final boolean multiSession;
        public final boolean playClearContentWithoutKey;

        @UnstableApi
        @Deprecated
        public final ImmutableMap<String, String> requestHeaders;
        public final UUID scheme;

        @UnstableApi
        @Deprecated
        public final ImmutableList<Integer> sessionForClearTypes;

        @UnstableApi
        @Deprecated
        public final UUID uuid;

        public static final class Builder {
            private boolean forceDefaultLicenseUri;
            private ImmutableList<Integer> forcedSessionTrackTypes;

            @Nullable
            private byte[] keySetId;
            private ImmutableMap<String, String> licenseRequestHeaders;

            @Nullable
            private Uri licenseUri;
            private boolean multiSession;
            private boolean playClearContentWithoutKey;

            @Nullable
            private UUID scheme;

            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            static /* synthetic */ Builder access$100(Builder r3, UUID r4) {
                return r3.setNullableScheme(r4);
            }

            static /* synthetic */ boolean access$1000(Builder r3) {
                return r3.multiSession;
            }

            static /* synthetic */ boolean access$1100(Builder r3) {
                return r3.playClearContentWithoutKey;
            }

            static /* synthetic */ ImmutableList access$1200(Builder r3) {
                return r3.forcedSessionTrackTypes;
            }

            static /* synthetic */ byte[] access$1300(Builder r3) {
                return r3.keySetId;
            }

            static /* synthetic */ Uri access$200(Builder r3) {
                return r3.licenseUri;
            }

            static /* synthetic */ UUID access$300(Builder r3) {
                return r3.scheme;
            }

            static /* synthetic */ boolean access$800(Builder r3) {
                return r3.forceDefaultLicenseUri;
            }

            static /* synthetic */ ImmutableMap access$900(Builder r3) {
                return r3.licenseRequestHeaders;
            }

            @CanIgnoreReturnValue
            @Deprecated
            private Builder setNullableScheme(@Nullable UUID r3) {
                this.scheme = r3;
                return this;
            }

            public DrmConfiguration build() {
                return new DrmConfiguration(this, null);
            }

            @Deprecated
            @CanIgnoreReturnValue
            @InlineMe
            @UnstableApi
            public Builder forceSessionsForAudioAndVideoTracks(boolean r3) {
                return setForceSessionsForAudioAndVideoTracks(r3);
            }

            @CanIgnoreReturnValue
            public Builder setForceDefaultLicenseUri(boolean r3) {
                this.forceDefaultLicenseUri = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setForceSessionsForAudioAndVideoTracks(boolean r3) {
                if (r3 == false) goto L4;
                ImmutableList r4 = ImmutableList.H(2, 1);
            L5:
                setForcedSessionTrackTypes(r4);
                return this;
            L4:
                r4 = ImmutableList.F();
                goto L5
            }

            @CanIgnoreReturnValue
            public Builder setForcedSessionTrackTypes(List<Integer> r3) {
                this.forcedSessionTrackTypes = ImmutableList.y(r3);
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setKeySetId(@Nullable byte[] r3) {
                if (r3 == null) goto L4;
                byte[] r4 = Arrays.copyOf(r3, r3.length);
            L5:
                this.keySetId = r4;
                return this;
            L4:
                r4 = null;
                goto L5
            }

            @CanIgnoreReturnValue
            public Builder setLicenseRequestHeaders(Map<String, String> r3) {
                this.licenseRequestHeaders = ImmutableMap.j(r3);
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setLicenseUri(@Nullable Uri r3) {
                this.licenseUri = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setMultiSession(boolean r3) {
                this.multiSession = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setPlayClearContentWithoutKey(boolean r3) {
                this.playClearContentWithoutKey = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setScheme(UUID r3) {
                this.scheme = r3;
                return this;
            }

            /* synthetic */ Builder(DrmConfiguration r3, AnonymousClass1 r4) {
                this(r3);
            }

            @CanIgnoreReturnValue
            public Builder setLicenseUri(@Nullable String r3) {
                if (r3 != null) goto L4;
                Uri r4 = null;
            L5:
                this.licenseUri = r4;
                return this;
            L4:
                r4 = Uri.parse(r3);
                goto L5
            }

            public Builder(UUID r3) {
                this();
                this.scheme = r3;
            }

            @Deprecated
            private Builder() {
                this.licenseRequestHeaders = ImmutableMap.t();
                this.playClearContentWithoutKey = true;
                this.forcedSessionTrackTypes = ImmutableList.F();
            }

            private Builder(DrmConfiguration r3) {
                this.scheme = r3.scheme;
                this.licenseUri = r3.licenseUri;
                this.licenseRequestHeaders = r3.licenseRequestHeaders;
                this.multiSession = r3.multiSession;
                this.playClearContentWithoutKey = r3.playClearContentWithoutKey;
                this.forceDefaultLicenseUri = r3.forceDefaultLicenseUri;
                this.forcedSessionTrackTypes = r3.forcedSessionTrackTypes;
                this.keySetId = DrmConfiguration.access$600(r3);
            }
        }

        static {
            FIELD_SCHEME = Util.intToStringMaxRadix(0);
            FIELD_LICENSE_URI = Util.intToStringMaxRadix(1);
            FIELD_LICENSE_REQUEST_HEADERS = Util.intToStringMaxRadix(2);
            FIELD_MULTI_SESSION = Util.intToStringMaxRadix(3);
            FIELD_PLAY_CLEAR_CONTENT_WITHOUT_KEY = Util.intToStringMaxRadix(4);
            FIELD_FORCE_DEFAULT_LICENSE_URI = Util.intToStringMaxRadix(5);
            FIELD_FORCED_SESSION_TRACK_TYPES = Util.intToStringMaxRadix(6);
            FIELD_KEY_SET_ID = Util.intToStringMaxRadix(7);
        }

        /* synthetic */ DrmConfiguration(Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        static /* synthetic */ byte[] access$600(DrmConfiguration r3) {
            return r3.keySetId;
        }

        @UnstableApi
        public static DrmConfiguration fromBundle(Bundle r8) {
            UUID r3 = UUID.fromString((String) Preconditions.t(r8.getString(FIELD_SCHEME)));
            Uri r4 = (Uri) r8.getParcelable(FIELD_LICENSE_URI);
            ImmutableMap<String, String> r5 = BundleCollectionUtil.bundleToStringImmutableMap(BundleCollectionUtil.getBundleWithDefault(r8, FIELD_LICENSE_REQUEST_HEADERS, Bundle.EMPTY));
            boolean r6 = r8.getBoolean(FIELD_MULTI_SESSION, false);
            boolean r7 = r8.getBoolean(FIELD_PLAY_CLEAR_CONTENT_WITHOUT_KEY, false);
            boolean r9 = r8.getBoolean(FIELD_FORCE_DEFAULT_LICENSE_URI, false);
            ImmutableList r10 = ImmutableList.y(BundleCollectionUtil.getIntegerArrayListWithDefault(r8, FIELD_FORCED_SESSION_TRACK_TYPES, new ArrayList()));
            byte[] r11 = r8.getByteArray(FIELD_KEY_SET_ID);
            return new Builder(r3).setLicenseUri(r4).setLicenseRequestHeaders(r5).setMultiSession(r6).setForceDefaultLicenseUri(r9).setPlayClearContentWithoutKey(r7).setForcedSessionTrackTypes(r10).setKeySetId(r11).build();
        }

        public Builder buildUpon() {
            return new Builder(this, null);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof DrmConfiguration) == true) goto L8;
            return false;
        L8:
            DrmConfiguration r6 = (DrmConfiguration) r5;
            if (this.scheme.equals(r6.scheme) == true) goto L11;
        L25:
            return false;
        L11:
            if (Objects.equals(this.licenseUri, r6.licenseUri) == false) goto L25;
            if (Objects.equals(this.licenseRequestHeaders, r6.licenseRequestHeaders) == false) goto L25;
            if (this.multiSession != r6.multiSession) goto L25;
            if (this.forceDefaultLicenseUri != r6.forceDefaultLicenseUri) goto L25;
            if (this.playClearContentWithoutKey != r6.playClearContentWithoutKey) goto L25;
            if (this.forcedSessionTrackTypes.equals(r6.forcedSessionTrackTypes) == false) goto L25;
            if (Arrays.equals(this.keySetId, r6.keySetId) == false) goto L25;
            return true;
        }

        @Nullable
        public byte[] getKeySetId() {
            byte[] r3 = this.keySetId;
            if (r3 != null) goto L5;
            return null;
        L5:
            return Arrays.copyOf(r3, r3.length);
        }

        public int hashCode() {
            int r3 = this.scheme.hashCode() * 31;
            Uri r4 = this.licenseUri;
            if (r4 == null) goto L5;
            int r5 = r4.hashCode();
        L7:
            return ((((((((((((r3 + r5) * 31) + this.licenseRequestHeaders.hashCode()) * 31) + (this.multiSession ? 1 : 0)) * 31) + (this.forceDefaultLicenseUri ? 1 : 0)) * 31) + (this.playClearContentWithoutKey ? 1 : 0)) * 31) + this.forcedSessionTrackTypes.hashCode()) * 31) + Arrays.hashCode(this.keySetId);
        L5:
            r5 = 0;
            goto L7
        }

        @UnstableApi
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putString(FIELD_SCHEME, this.scheme.toString());
            Uri r4 = this.licenseUri;
            if (r4 == null) goto L6;
            r3.putParcelable(FIELD_LICENSE_URI, r4);
        L6:
            if (this.licenseRequestHeaders.isEmpty() == true) goto L8;
            r3.putBundle(FIELD_LICENSE_REQUEST_HEADERS, BundleCollectionUtil.stringMapToBundle(this.licenseRequestHeaders));
        L8:
            boolean r5 = this.multiSession;
            if (r5 == false) goto L11;
            r3.putBoolean(FIELD_MULTI_SESSION, r5);
        L11:
            boolean r6 = this.playClearContentWithoutKey;
            if (r6 == false) goto L14;
            r3.putBoolean(FIELD_PLAY_CLEAR_CONTENT_WITHOUT_KEY, r6);
        L14:
            boolean r7 = this.forceDefaultLicenseUri;
            if (r7 == false) goto L18;
            r3.putBoolean(FIELD_FORCE_DEFAULT_LICENSE_URI, r7);
        L18:
            if (this.forcedSessionTrackTypes.isEmpty() == true) goto L20;
            r3.putIntegerArrayList(FIELD_FORCED_SESSION_TRACK_TYPES, new ArrayList(this.forcedSessionTrackTypes));
        L20:
            byte[] r8 = this.keySetId;
            if (r8 == null) goto L23;
            r3.putByteArray(FIELD_KEY_SET_ID, r8);
        L23:
            return r3;
        }

        private DrmConfiguration(Builder r3) {
            if (Builder.access$800(r3) == true) goto L5;
        L8:
            boolean r4 = true;
        L9:
            Preconditions.z(r4);
            UUID r5 = (UUID) Preconditions.t(Builder.access$300(r3));
            this.scheme = r5;
            this.uuid = r5;
            this.licenseUri = Builder.access$200(r3);
            this.requestHeaders = Builder.access$900(r3);
            this.licenseRequestHeaders = Builder.access$900(r3);
            this.multiSession = Builder.access$1000(r3);
            this.forceDefaultLicenseUri = Builder.access$800(r3);
            this.playClearContentWithoutKey = Builder.access$1100(r3);
            this.sessionForClearTypes = Builder.access$1200(r3);
            this.forcedSessionTrackTypes = Builder.access$1200(r3);
            if (Builder.access$1300(r3) == null) goto L12;
            byte[] r6 = Arrays.copyOf(Builder.access$1300(r3), Builder.access$1300(r3).length);
        L13:
            this.keySetId = r6;
            return;
        L12:
            r6 = null;
            goto L13
        L5:
            if (Builder.access$200(r3) != null) goto L8;
            r4 = false;
            goto L9
        }
    }

    public static final class LiveConfiguration {
        private static final String FIELD_MAX_OFFSET_MS = null;
        private static final String FIELD_MAX_PLAYBACK_SPEED = null;
        private static final String FIELD_MIN_OFFSET_MS = null;
        private static final String FIELD_MIN_PLAYBACK_SPEED = null;
        private static final String FIELD_TARGET_OFFSET_MS = null;
        public static final LiveConfiguration UNSET = null;
        public final long maxOffsetMs;
        public final float maxPlaybackSpeed;
        public final long minOffsetMs;
        public final float minPlaybackSpeed;
        public final long targetOffsetMs;

        public static final class Builder {
            private long maxOffsetMs;
            private float maxPlaybackSpeed;
            private long minOffsetMs;
            private float minPlaybackSpeed;
            private long targetOffsetMs;

            /* synthetic */ Builder(LiveConfiguration r3, AnonymousClass1 r4) {
                this(r3);
            }

            static /* synthetic */ long access$2000(Builder r3) {
                return r3.targetOffsetMs;
            }

            static /* synthetic */ long access$2100(Builder r3) {
                return r3.minOffsetMs;
            }

            static /* synthetic */ long access$2200(Builder r3) {
                return r3.maxOffsetMs;
            }

            static /* synthetic */ float access$2300(Builder r3) {
                return r3.minPlaybackSpeed;
            }

            static /* synthetic */ float access$2400(Builder r3) {
                return r3.maxPlaybackSpeed;
            }

            public LiveConfiguration build() {
                return new LiveConfiguration(this, null);
            }

            @CanIgnoreReturnValue
            public Builder setMaxOffsetMs(long r3) {
                this.maxOffsetMs = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setMaxPlaybackSpeed(float r3) {
                this.maxPlaybackSpeed = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setMinOffsetMs(long r3) {
                this.minOffsetMs = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setMinPlaybackSpeed(float r3) {
                this.minPlaybackSpeed = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setTargetOffsetMs(long r3) {
                this.targetOffsetMs = r3;
                return this;
            }

            public Builder() {
                this.targetOffsetMs = -9223372036854775807L;
                this.minOffsetMs = -9223372036854775807L;
                this.maxOffsetMs = -9223372036854775807L;
                this.minPlaybackSpeed = -3.4028235E38f;
                this.maxPlaybackSpeed = -3.4028235E38f;
            }

            private Builder(LiveConfiguration r3) {
                this.targetOffsetMs = r3.targetOffsetMs;
                this.minOffsetMs = r3.minOffsetMs;
                this.maxOffsetMs = r3.maxOffsetMs;
                this.minPlaybackSpeed = r3.minPlaybackSpeed;
                this.maxPlaybackSpeed = r3.maxPlaybackSpeed;
            }
        }

        static {
            UNSET = new Builder().build();
            FIELD_TARGET_OFFSET_MS = Util.intToStringMaxRadix(0);
            FIELD_MIN_OFFSET_MS = Util.intToStringMaxRadix(1);
            FIELD_MAX_OFFSET_MS = Util.intToStringMaxRadix(2);
            FIELD_MIN_PLAYBACK_SPEED = Util.intToStringMaxRadix(3);
            FIELD_MAX_PLAYBACK_SPEED = Util.intToStringMaxRadix(4);
        }

        /* synthetic */ LiveConfiguration(Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        @UnstableApi
        public static LiveConfiguration fromBundle(Bundle r5) {
            Builder r3 = new Builder();
            String r4 = FIELD_TARGET_OFFSET_MS;
            LiveConfiguration r6 = UNSET;
            return r3.setTargetOffsetMs(r5.getLong(r4, r6.targetOffsetMs)).setMinOffsetMs(r5.getLong(FIELD_MIN_OFFSET_MS, r6.minOffsetMs)).setMaxOffsetMs(r5.getLong(FIELD_MAX_OFFSET_MS, r6.maxOffsetMs)).setMinPlaybackSpeed(r5.getFloat(FIELD_MIN_PLAYBACK_SPEED, r6.minPlaybackSpeed)).setMaxPlaybackSpeed(r5.getFloat(FIELD_MAX_PLAYBACK_SPEED, r6.maxPlaybackSpeed)).build();
        }

        public Builder buildUpon() {
            return new Builder(this, null);
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof LiveConfiguration) == true) goto L8;
            return false;
        L8:
            LiveConfiguration r9 = (LiveConfiguration) r8;
            if (this.targetOffsetMs == r9.targetOffsetMs) goto L11;
        L19:
            return false;
        L11:
            if (this.minOffsetMs != r9.minOffsetMs) goto L19;
            if (this.maxOffsetMs != r9.maxOffsetMs) goto L19;
            if (this.minPlaybackSpeed != r9.minPlaybackSpeed) goto L19;
            if (this.maxPlaybackSpeed != r9.maxPlaybackSpeed) goto L19;
            return true;
        }

        public int hashCode() {
            long r3 = this.targetOffsetMs;
            long r4 = this.minOffsetMs;
            int r5 = ((((int) (r3 ^ (r3 >>> 32))) * 31) + ((int) (r4 ^ (r4 >>> 32)))) * 31;
            long r6 = this.maxOffsetMs;
            int r7 = (r5 + ((int) ((r6 >>> 32) ^ r6))) * 31;
            float r8 = this.minPlaybackSpeed;
            int r9 = 0;
            if (r8 == 0.0f) goto L5;
            int r10 = Float.floatToIntBits(r8);
        L6:
            int r11 = (r7 + r10) * 31;
            float r12 = this.maxPlaybackSpeed;
            if (r12 == 0.0f) goto L10;
            r9 = Float.floatToIntBits(r12);
        L10:
            return r11 + r9;
        L5:
            r10 = 0;
            goto L6
        }

        @UnstableApi
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            long r4 = this.targetOffsetMs;
            LiveConfiguration r5 = UNSET;
            if (r4 == r5.targetOffsetMs) goto L5;
            r3.putLong(FIELD_TARGET_OFFSET_MS, r4);
        L5:
            long r6 = this.minOffsetMs;
            if (r6 == r5.minOffsetMs) goto L8;
            r3.putLong(FIELD_MIN_OFFSET_MS, r6);
        L8:
            long r7 = this.maxOffsetMs;
            if (r7 == r5.maxOffsetMs) goto L11;
            r3.putLong(FIELD_MAX_OFFSET_MS, r7);
        L11:
            float r8 = this.minPlaybackSpeed;
            if (r8 == r5.minPlaybackSpeed) goto L14;
            r3.putFloat(FIELD_MIN_PLAYBACK_SPEED, r8);
        L14:
            float r9 = this.maxPlaybackSpeed;
            if (r9 == r5.maxPlaybackSpeed) goto L17;
            r3.putFloat(FIELD_MAX_PLAYBACK_SPEED, r9);
        L17:
            return r3;
        }

        private LiveConfiguration(Builder r10) {
            this(Builder.access$2000(r10), Builder.access$2100(r10), Builder.access$2200(r10), Builder.access$2300(r10), Builder.access$2400(r10));
        }

        @UnstableApi
        @Deprecated
        public LiveConfiguration(long r3, long r4, long r5, float r7, float r8) {
            this.targetOffsetMs = r3;
            this.minOffsetMs = r4;
            this.maxOffsetMs = r5;
            this.minPlaybackSpeed = r7;
            this.maxPlaybackSpeed = r8;
        }
    }

    public static final class LocalConfiguration {
        private static final String FIELD_ADS_CONFIGURATION = null;
        private static final String FIELD_CUSTOM_CACHE_KEY = null;
        private static final String FIELD_DRM_CONFIGURATION = null;
        private static final String FIELD_IMAGE_DURATION_MS = null;
        private static final String FIELD_MIME_TYPE = null;
        private static final String FIELD_STREAM_KEYS = null;
        private static final String FIELD_SUBTITLE_CONFIGURATION = null;
        private static final String FIELD_URI = null;

        @Nullable
        public final AdsConfiguration adsConfiguration;

        @Nullable
        @UnstableApi
        public final String customCacheKey;

        @Nullable
        public final DrmConfiguration drmConfiguration;

        @UnstableApi
        public final long imageDurationMs;

        @Nullable
        public final String mimeType;

        @UnstableApi
        public final List<StreamKey> streamKeys;
        public final ImmutableList<SubtitleConfiguration> subtitleConfigurations;

        @UnstableApi
        @Deprecated
        public final List<Subtitle> subtitles;

        @Nullable
        public final Object tag;
        public final Uri uri;

        static {
            FIELD_URI = Util.intToStringMaxRadix(0);
            FIELD_MIME_TYPE = Util.intToStringMaxRadix(1);
            FIELD_DRM_CONFIGURATION = Util.intToStringMaxRadix(2);
            FIELD_ADS_CONFIGURATION = Util.intToStringMaxRadix(3);
            FIELD_STREAM_KEYS = Util.intToStringMaxRadix(4);
            FIELD_CUSTOM_CACHE_KEY = Util.intToStringMaxRadix(5);
            FIELD_SUBTITLE_CONFIGURATION = Util.intToStringMaxRadix(6);
            FIELD_IMAGE_DURATION_MS = Util.intToStringMaxRadix(7);
        }

        /* synthetic */ LocalConfiguration(Uri r3, String r4, DrmConfiguration r5, AdsConfiguration r6, List r7, String r8, ImmutableList r9, Object r10, long r11, AnonymousClass1 r12) {
            this(r3, r4, r5, r6, r7, r8, r9, r10, r11);
        }

        @UnstableApi
        public static LocalConfiguration fromBundle(Bundle r13) {
            Bundle r3 = r13.getBundle(FIELD_DRM_CONFIGURATION);
            AdsConfiguration r4 = null;
            if (r3 != null) goto L5;
            DrmConfiguration r5 = null;
        L6:
            Bundle r6 = r13.getBundle(FIELD_ADS_CONFIGURATION);
            if (r6 != null) goto L9;
        L8:
            AdsConfiguration r7 = r4;
            ArrayList r8 = r13.getParcelableArrayList(FIELD_STREAM_KEYS);
            if (r8 != null) goto L14;
            ImmutableList r9 = ImmutableList.F();
        L13:
            ImmutableList r10 = r9;
            ArrayList r11 = r13.getParcelableArrayList(FIELD_SUBTITLE_CONFIGURATION);
            if (r11 != null) goto L19;
            ImmutableList r12 = ImmutableList.F();
        L21:
            return new LocalConfiguration((Uri) Preconditions.t((Uri) r13.getParcelable(FIELD_URI)), r13.getString(FIELD_MIME_TYPE), r5, r7, r10, r13.getString(FIELD_CUSTOM_CACHE_KEY), r12, null, r13.getLong(FIELD_IMAGE_DURATION_MS, -9223372036854775807L));
        L19:
            r12 = BundleCollectionUtil.fromBundleList(new x(), r11);
            goto L21
        L14:
            r9 = BundleCollectionUtil.fromBundleList(new w(), r8);
            goto L13
        L9:
            r4 = AdsConfiguration.fromBundle(r6);
            goto L8
        L5:
            r5 = DrmConfiguration.fromBundle(r3);
            goto L6
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof LocalConfiguration) == true) goto L8;
            return false;
        L8:
            LocalConfiguration r9 = (LocalConfiguration) r8;
            if (this.uri.equals(r9.uri) == true) goto L11;
        L27:
            return false;
        L11:
            if (Objects.equals(this.mimeType, r9.mimeType) == false) goto L27;
            if (Objects.equals(this.drmConfiguration, r9.drmConfiguration) == false) goto L27;
            if (Objects.equals(this.adsConfiguration, r9.adsConfiguration) == false) goto L27;
            if (this.streamKeys.equals(r9.streamKeys) == false) goto L27;
            if (Objects.equals(this.customCacheKey, r9.customCacheKey) == false) goto L27;
            if (this.subtitleConfigurations.equals(r9.subtitleConfigurations) == false) goto L27;
            if (Objects.equals(this.tag, r9.tag) == false) goto L27;
            if (this.imageDurationMs != r9.imageDurationMs) goto L27;
            return true;
        }

        public int hashCode() {
            int r3 = this.uri.hashCode() * 31;
            String r4 = this.mimeType;
            int r5 = 0;
            if (r4 != null) goto L5;
            int r6 = 0;
        L6:
            int r7 = (r3 + r6) * 31;
            DrmConfiguration r8 = this.drmConfiguration;
            if (r8 != null) goto L9;
            int r9 = 0;
        L10:
            int r10 = (r7 + r9) * 31;
            AdsConfiguration r11 = this.adsConfiguration;
            if (r11 != null) goto L13;
            int r12 = 0;
        L14:
            int r13 = (((r10 + r12) * 31) + this.streamKeys.hashCode()) * 31;
            String r14 = this.customCacheKey;
            if (r14 != null) goto L17;
            int r15 = 0;
        L18:
            int r16 = (((r13 + r15) * 31) + this.subtitleConfigurations.hashCode()) * 31;
            Object r17 = this.tag;
            if (r17 == null) goto L23;
            r5 = r17.hashCode();
        L23:
            return (int) ((((long) (r16 + r5)) * 31) + this.imageDurationMs);
        L17:
            r15 = r14.hashCode();
            goto L18
        L13:
            r12 = r11.hashCode();
            goto L14
        L9:
            r9 = r8.hashCode();
            goto L10
        L5:
            r6 = r4.hashCode();
            goto L6
        }

        @UnstableApi
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putParcelable(FIELD_URI, this.uri);
            String r4 = this.mimeType;
            if (r4 == null) goto L5;
            r3.putString(FIELD_MIME_TYPE, r4);
        L5:
            DrmConfiguration r5 = this.drmConfiguration;
            if (r5 == null) goto L8;
            r3.putBundle(FIELD_DRM_CONFIGURATION, r5.toBundle());
        L8:
            AdsConfiguration r6 = this.adsConfiguration;
            if (r6 == null) goto L12;
            r3.putBundle(FIELD_ADS_CONFIGURATION, r6.toBundle());
        L12:
            if (this.streamKeys.isEmpty() == true) goto L14;
            r3.putParcelableArrayList(FIELD_STREAM_KEYS, BundleCollectionUtil.toBundleArrayList(this.streamKeys, new u()));
        L14:
            String r7 = this.customCacheKey;
            if (r7 == null) goto L18;
            r3.putString(FIELD_CUSTOM_CACHE_KEY, r7);
        L18:
            if (this.subtitleConfigurations.isEmpty() == true) goto L20;
            r3.putParcelableArrayList(FIELD_SUBTITLE_CONFIGURATION, BundleCollectionUtil.toBundleArrayList(this.subtitleConfigurations, new v()));
        L20:
            long r8 = this.imageDurationMs;
            if (r8 == (-9223372036854775807L)) goto L23;
            r3.putLong(FIELD_IMAGE_DURATION_MS, r8);
        L23:
            return r3;
        }

        private LocalConfiguration(Uri r3, @Nullable String r4, @Nullable DrmConfiguration r5, @Nullable AdsConfiguration r6, List<StreamKey> r7, @Nullable String r8, ImmutableList<SubtitleConfiguration> r9, @Nullable Object r10, long r11) {
            this.uri = r3;
            this.mimeType = MimeTypes.normalizeMimeType(r4);
            this.drmConfiguration = r5;
            this.adsConfiguration = r6;
            this.streamKeys = r7;
            this.customCacheKey = r8;
            this.subtitleConfigurations = r9;
            ImmutableList.Builder r12 = ImmutableList.u();
            int r13 = 0;
        L4:
            if (r13 >= r9.size()) goto L6;
            r12.i(SubtitleConfiguration.Builder.access$1800(r9.get(r13).buildUpon()));
            r13 = r13 + 1;
            goto L4
        L6:
            this.subtitles = r12.m();
            this.tag = r10;
            this.imageDurationMs = r11;
        }
    }

    public static final class RequestMetadata {
        public static final RequestMetadata EMPTY = null;
        private static final String FIELD_EXTRAS = null;
        private static final String FIELD_MEDIA_URI = null;
        private static final String FIELD_SEARCH_QUERY = null;

        @Nullable
        public final Bundle extras;

        @Nullable
        public final Uri mediaUri;

        @Nullable
        public final String searchQuery;

        public static final class Builder {

            @Nullable
            private Bundle extras;

            @Nullable
            private Uri mediaUri;

            @Nullable
            private String searchQuery;

            /* synthetic */ Builder(RequestMetadata r3, AnonymousClass1 r4) {
                this(r3);
            }

            static /* synthetic */ Uri access$4700(Builder r3) {
                return r3.mediaUri;
            }

            static /* synthetic */ String access$4800(Builder r3) {
                return r3.searchQuery;
            }

            static /* synthetic */ Bundle access$4900(Builder r3) {
                return r3.extras;
            }

            public RequestMetadata build() {
                return new RequestMetadata(this, null);
            }

            @CanIgnoreReturnValue
            public Builder setExtras(@Nullable Bundle r3) {
                this.extras = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setMediaUri(@Nullable Uri r3) {
                this.mediaUri = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setSearchQuery(@Nullable String r3) {
                this.searchQuery = r3;
                return this;
            }

            public Builder() {
            }

            private Builder(RequestMetadata r3) {
                this.mediaUri = r3.mediaUri;
                this.searchQuery = r3.searchQuery;
                this.extras = r3.extras;
            }
        }

        static {
            EMPTY = new Builder().build();
            FIELD_MEDIA_URI = Util.intToStringMaxRadix(0);
            FIELD_SEARCH_QUERY = Util.intToStringMaxRadix(1);
            FIELD_EXTRAS = Util.intToStringMaxRadix(2);
        }

        /* synthetic */ RequestMetadata(Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        @UnstableApi
        public static RequestMetadata fromBundle(Bundle r3) {
            return new Builder().setMediaUri((Uri) r3.getParcelable(FIELD_MEDIA_URI)).setSearchQuery(r3.getString(FIELD_SEARCH_QUERY)).setExtras(Util.convertToNullIfInvalid(r3.getBundle(FIELD_EXTRAS))).build();
        }

        public Builder buildUpon() {
            return new Builder(this, null);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof RequestMetadata) == true) goto L8;
            return false;
        L8:
            RequestMetadata r6 = (RequestMetadata) r5;
            if (Objects.equals(this.mediaUri, r6.mediaUri) == true) goto L11;
        L22:
            return false;
        L11:
            if (Objects.equals(this.searchQuery, r6.searchQuery) == false) goto L22;
            if (this.extras != null) goto L15;
            boolean r3 = true;
        L17:
            if (r6.extras != null) goto L19;
            boolean r7 = true;
        L20:
            if (r3 != r7) goto L22;
            return true;
        L19:
            r7 = false;
            goto L20
        L15:
            r3 = false;
            goto L17
        }

        public int hashCode() {
            Uri r3 = this.mediaUri;
            int r4 = 0;
            if (r3 != null) goto L5;
            int r5 = 0;
        L6:
            int r6 = r5 * 31;
            String r7 = this.searchQuery;
            if (r7 != null) goto L9;
            int r8 = 0;
        L10:
            int r9 = (r6 + r8) * 31;
            if (this.extras == null) goto L15;
            r4 = 1;
        L15:
            return r9 + r4;
        L9:
            r8 = r7.hashCode();
            goto L10
        L5:
            r5 = r3.hashCode();
            goto L6
        }

        @UnstableApi
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            Uri r4 = this.mediaUri;
            if (r4 == null) goto L5;
            r3.putParcelable(FIELD_MEDIA_URI, r4);
        L5:
            String r5 = this.searchQuery;
            if (r5 == null) goto L8;
            r3.putString(FIELD_SEARCH_QUERY, r5);
        L8:
            Bundle r6 = this.extras;
            if (r6 == null) goto L11;
            r3.putBundle(FIELD_EXTRAS, r6);
        L11:
            return r3;
        }

        private RequestMetadata(Builder r3) {
            this.mediaUri = Builder.access$4700(r3);
            this.searchQuery = Builder.access$4800(r3);
            this.extras = Builder.access$4900(r3);
        }
    }

    @UnstableApi
    @Deprecated
    public static final class Subtitle extends SubtitleConfiguration {
        /* synthetic */ Subtitle(SubtitleConfiguration.Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        @UnstableApi
        @Deprecated
        public Subtitle(Uri r3, String r4, @Nullable String r5) {
            this(r3, r4, r5, 0);
        }

        @UnstableApi
        @Deprecated
        public Subtitle(Uri r8, String r9, @Nullable String r10, int r11) {
            this(r8, r9, r10, r11, 0, null);
        }

        @UnstableApi
        @Deprecated
        public Subtitle(Uri r10, String r11, @Nullable String r12, int r13, int r14, @Nullable String r15) {
            super(r10, r11, r12, r13, r14, r15, null, null);
        }

        private Subtitle(SubtitleConfiguration.Builder r3) {
            super(r3, null);
        }
    }

    public static class SubtitleConfiguration {
        private static final String FIELD_ID = null;
        private static final String FIELD_LABEL = null;
        private static final String FIELD_LANGUAGE = null;
        private static final String FIELD_MIME_TYPE = null;
        private static final String FIELD_ROLE_FLAGS = null;
        private static final String FIELD_SELECTION_FLAGS = null;
        private static final String FIELD_URI = null;

        @Nullable
        public final String id;

        @Nullable
        public final String label;

        @Nullable
        public final String language;

        @Nullable
        public final String mimeType;
        public final int roleFlags;
        public final int selectionFlags;
        public final Uri uri;

        public static final class Builder {

            @Nullable
            private String id;

            @Nullable
            private String label;

            @Nullable
            private String language;

            @Nullable
            private String mimeType;
            private int roleFlags;
            private int selectionFlags;
            private Uri uri;

            /* synthetic */ Builder(SubtitleConfiguration r3, AnonymousClass1 r4) {
                this(r3);
            }

            static /* synthetic */ Subtitle access$1800(Builder r3) {
                return r3.buildSubtitle();
            }

            static /* synthetic */ Uri access$2800(Builder r3) {
                return r3.uri;
            }

            static /* synthetic */ String access$2900(Builder r3) {
                return r3.mimeType;
            }

            static /* synthetic */ String access$3000(Builder r3) {
                return r3.language;
            }

            static /* synthetic */ int access$3100(Builder r3) {
                return r3.selectionFlags;
            }

            static /* synthetic */ int access$3200(Builder r3) {
                return r3.roleFlags;
            }

            static /* synthetic */ String access$3300(Builder r3) {
                return r3.label;
            }

            static /* synthetic */ String access$3400(Builder r3) {
                return r3.id;
            }

            private Subtitle buildSubtitle() {
                return new Subtitle(this, null);
            }

            public SubtitleConfiguration build() {
                return new SubtitleConfiguration(this, null);
            }

            @CanIgnoreReturnValue
            public Builder setId(@Nullable String r3) {
                this.id = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setLabel(@Nullable String r3) {
                this.label = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setLanguage(@Nullable String r3) {
                this.language = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setMimeType(@Nullable String r3) {
                this.mimeType = MimeTypes.normalizeMimeType(r3);
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setRoleFlags(int r3) {
                this.roleFlags = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setSelectionFlags(int r3) {
                this.selectionFlags = r3;
                return this;
            }

            @CanIgnoreReturnValue
            public Builder setUri(Uri r3) {
                this.uri = r3;
                return this;
            }

            public Builder(Uri r3) {
                this.uri = r3;
            }

            private Builder(SubtitleConfiguration r3) {
                this.uri = r3.uri;
                this.mimeType = r3.mimeType;
                this.language = r3.language;
                this.selectionFlags = r3.selectionFlags;
                this.roleFlags = r3.roleFlags;
                this.label = r3.label;
                this.id = r3.id;
            }
        }

        static {
            FIELD_URI = Util.intToStringMaxRadix(0);
            FIELD_MIME_TYPE = Util.intToStringMaxRadix(1);
            FIELD_LANGUAGE = Util.intToStringMaxRadix(2);
            FIELD_SELECTION_FLAGS = Util.intToStringMaxRadix(3);
            FIELD_ROLE_FLAGS = Util.intToStringMaxRadix(4);
            FIELD_LABEL = Util.intToStringMaxRadix(5);
            FIELD_ID = Util.intToStringMaxRadix(6);
        }

        /* synthetic */ SubtitleConfiguration(Uri r3, String r4, String r5, int r6, int r7, String r8, String r9, AnonymousClass1 r10) {
            this(r3, r4, r5, r6, r7, r8, r9);
        }

        @UnstableApi
        public static SubtitleConfiguration fromBundle(Bundle r7) {
            Uri r3 = (Uri) Preconditions.t((Uri) r7.getParcelable(FIELD_URI));
            String r4 = r7.getString(FIELD_MIME_TYPE);
            String r5 = r7.getString(FIELD_LANGUAGE);
            int r6 = r7.getInt(FIELD_SELECTION_FLAGS, 0);
            int r8 = r7.getInt(FIELD_ROLE_FLAGS, 0);
            String r9 = r7.getString(FIELD_LABEL);
            String r10 = r7.getString(FIELD_ID);
            return new Builder(r3).setMimeType(r4).setLanguage(r5).setSelectionFlags(r6).setRoleFlags(r8).setLabel(r9).setId(r10).build();
        }

        public Builder buildUpon() {
            return new Builder(this, null);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof SubtitleConfiguration) == true) goto L8;
            return false;
        L8:
            SubtitleConfiguration r6 = (SubtitleConfiguration) r5;
            if (this.uri.equals(r6.uri) == true) goto L11;
        L23:
            return false;
        L11:
            if (Objects.equals(this.mimeType, r6.mimeType) == false) goto L23;
            if (Objects.equals(this.language, r6.language) == false) goto L23;
            if (this.selectionFlags != r6.selectionFlags) goto L23;
            if (this.roleFlags != r6.roleFlags) goto L23;
            if (Objects.equals(this.label, r6.label) == false) goto L23;
            if (Objects.equals(this.id, r6.id) == false) goto L23;
            return true;
        }

        public int hashCode() {
            int r3 = this.uri.hashCode() * 31;
            String r4 = this.mimeType;
            int r5 = 0;
            if (r4 != null) goto L5;
            int r6 = 0;
        L6:
            int r7 = (r3 + r6) * 31;
            String r8 = this.language;
            if (r8 != null) goto L9;
            int r9 = 0;
        L10:
            int r10 = (((((r7 + r9) * 31) + this.selectionFlags) * 31) + this.roleFlags) * 31;
            String r11 = this.label;
            if (r11 != null) goto L13;
            int r12 = 0;
        L14:
            int r13 = (r10 + r12) * 31;
            String r14 = this.id;
            if (r14 == null) goto L19;
            r5 = r14.hashCode();
        L19:
            return r13 + r5;
        L13:
            r12 = r11.hashCode();
            goto L14
        L9:
            r9 = r8.hashCode();
            goto L10
        L5:
            r6 = r4.hashCode();
            goto L6
        }

        @UnstableApi
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putParcelable(FIELD_URI, this.uri);
            String r4 = this.mimeType;
            if (r4 == null) goto L5;
            r3.putString(FIELD_MIME_TYPE, r4);
        L5:
            String r5 = this.language;
            if (r5 == null) goto L8;
            r3.putString(FIELD_LANGUAGE, r5);
        L8:
            int r6 = this.selectionFlags;
            if (r6 == 0) goto L11;
            r3.putInt(FIELD_SELECTION_FLAGS, r6);
        L11:
            int r7 = this.roleFlags;
            if (r7 == 0) goto L14;
            r3.putInt(FIELD_ROLE_FLAGS, r7);
        L14:
            String r8 = this.label;
            if (r8 == null) goto L17;
            r3.putString(FIELD_LABEL, r8);
        L17:
            String r9 = this.id;
            if (r9 == null) goto L20;
            r3.putString(FIELD_ID, r9);
        L20:
            return r3;
        }

        /* synthetic */ SubtitleConfiguration(Builder r3, AnonymousClass1 r4) {
            this(r3);
        }

        private SubtitleConfiguration(Uri r3, String r4, @Nullable String r5, int r6, int r7, @Nullable String r8, @Nullable String r9) {
            this.uri = r3;
            this.mimeType = MimeTypes.normalizeMimeType(r4);
            this.language = r5;
            this.selectionFlags = r6;
            this.roleFlags = r7;
            this.label = r8;
            this.id = r9;
        }

        private SubtitleConfiguration(Builder r3) {
            this.uri = Builder.access$2800(r3);
            this.mimeType = Builder.access$2900(r3);
            this.language = Builder.access$3000(r3);
            this.selectionFlags = Builder.access$3100(r3);
            this.roleFlags = Builder.access$3200(r3);
            this.label = Builder.access$3300(r3);
            this.id = Builder.access$3400(r3);
        }
    }

    static {
        EMPTY = new Builder().build();
        FIELD_MEDIA_ID = Util.intToStringMaxRadix(0);
        FIELD_LIVE_CONFIGURATION = Util.intToStringMaxRadix(1);
        FIELD_MEDIA_METADATA = Util.intToStringMaxRadix(2);
        FIELD_CLIPPING_PROPERTIES = Util.intToStringMaxRadix(3);
        FIELD_REQUEST_METADATA = Util.intToStringMaxRadix(4);
        FIELD_LOCAL_CONFIGURATION = Util.intToStringMaxRadix(5);
    }

    /* synthetic */ MediaItem(String r3, ClippingProperties r4, LocalConfiguration r5, LiveConfiguration r6, MediaMetadata r7, RequestMetadata r8, AnonymousClass1 r9) {
        this(r3, r4, r5, r6, r7, r8);
    }

    @UnstableApi
    public static MediaItem fromBundle(Bundle r8) {
        String r3 = (String) Preconditions.t(r8.getString(FIELD_MEDIA_ID, ""));
        Bundle r4 = r8.getBundle(FIELD_LIVE_CONFIGURATION);
        if (r4 != null) goto L6;
        LiveConfiguration r5 = LiveConfiguration.UNSET;
    L5:
        LiveConfiguration r6 = r5;
        Bundle r7 = r8.getBundle(FIELD_MEDIA_METADATA);
        if (r7 != null) goto L11;
        MediaMetadata r9 = MediaMetadata.EMPTY;
    L10:
        MediaMetadata r10 = r9;
        Bundle r11 = r8.getBundle(FIELD_CLIPPING_PROPERTIES);
        if (r11 != null) goto L16;
        ClippingProperties r12 = ClippingProperties.UNSET;
    L15:
        ClippingProperties r13 = r12;
        Bundle r14 = r8.getBundle(FIELD_REQUEST_METADATA);
        if (r14 != null) goto L21;
        RequestMetadata r15 = RequestMetadata.EMPTY;
    L20:
        RequestMetadata r16 = r15;
        Bundle r17 = r8.getBundle(FIELD_LOCAL_CONFIGURATION);
        if (r17 != null) goto L26;
        LocalConfiguration r18 = null;
    L28:
        return new MediaItem(r3, r13, r18, r6, r10, r16);
    L26:
        r18 = LocalConfiguration.fromBundle(r17);
        goto L28
    L21:
        r15 = RequestMetadata.fromBundle(r14);
        goto L20
    L16:
        r12 = ClippingConfiguration.fromBundle(r11);
        goto L15
    L11:
        r9 = MediaMetadata.fromBundle(r7);
        goto L10
    L6:
        r5 = LiveConfiguration.fromBundle(r4);
        goto L5
    }

    public static MediaItem fromUri(String r3) {
        return new Builder().setUri(r3).build();
    }

    @UnstableApi
    private Bundle toBundle(boolean r4) {
        Bundle r3 = new Bundle();
        if (this.mediaId.equals("") == true) goto L6;
        r3.putString(FIELD_MEDIA_ID, this.mediaId);
    L6:
        if (this.liveConfiguration.equals(LiveConfiguration.UNSET) == true) goto L9;
        r3.putBundle(FIELD_LIVE_CONFIGURATION, this.liveConfiguration.toBundle());
    L9:
        if (this.mediaMetadata.equals(MediaMetadata.EMPTY) == true) goto L12;
        r3.putBundle(FIELD_MEDIA_METADATA, this.mediaMetadata.toBundle());
    L12:
        if (this.clippingConfiguration.equals(ClippingConfiguration.UNSET) == true) goto L15;
        r3.putBundle(FIELD_CLIPPING_PROPERTIES, this.clippingConfiguration.toBundle());
    L15:
        if (this.requestMetadata.equals(RequestMetadata.EMPTY) == true) goto L17;
        r3.putBundle(FIELD_REQUEST_METADATA, this.requestMetadata.toBundle());
    L17:
        if (r4 == false) goto L21;
        LocalConfiguration r5 = this.localConfiguration;
        if (r5 == null) goto L21;
        r3.putBundle(FIELD_LOCAL_CONFIGURATION, r5.toBundle());
    L21:
        return r3;
    }

    public Builder buildUpon() {
        return new Builder(this, null);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof MediaItem) == true) goto L8;
        return false;
    L8:
        MediaItem r6 = (MediaItem) r5;
        if (Objects.equals(this.mediaId, r6.mediaId) == true) goto L11;
    L21:
        return false;
    L11:
        if (this.clippingConfiguration.equals(r6.clippingConfiguration) == false) goto L21;
        if (Objects.equals(this.localConfiguration, r6.localConfiguration) == false) goto L21;
        if (Objects.equals(this.liveConfiguration, r6.liveConfiguration) == false) goto L21;
        if (Objects.equals(this.mediaMetadata, r6.mediaMetadata) == false) goto L21;
        if (Objects.equals(this.requestMetadata, r6.requestMetadata) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r3 = this.mediaId.hashCode() * 31;
        LocalConfiguration r4 = this.localConfiguration;
        if (r4 == null) goto L5;
        int r5 = r4.hashCode();
    L7:
        return ((((((((r3 + r5) * 31) + this.liveConfiguration.hashCode()) * 31) + this.clippingConfiguration.hashCode()) * 31) + this.mediaMetadata.hashCode()) * 31) + this.requestMetadata.hashCode();
    L5:
        r5 = 0;
        goto L7
    }

    @UnstableApi
    public Bundle toBundleIncludeLocalConfiguration() {
        return toBundle(true);
    }

    private MediaItem(String r3, ClippingProperties r4, @Nullable LocalConfiguration r5, LiveConfiguration r6, MediaMetadata r7, RequestMetadata r8) {
        this.mediaId = r3;
        this.localConfiguration = r5;
        this.playbackProperties = r5;
        this.liveConfiguration = r6;
        this.mediaMetadata = r7;
        this.clippingConfiguration = r4;
        this.clippingProperties = r4;
        this.requestMetadata = r8;
    }

    public static MediaItem fromUri(Uri r3) {
        return new Builder().setUri(r3).build();
    }

    @UnstableApi
    public Bundle toBundle() {
        return toBundle(false);
    }
}
