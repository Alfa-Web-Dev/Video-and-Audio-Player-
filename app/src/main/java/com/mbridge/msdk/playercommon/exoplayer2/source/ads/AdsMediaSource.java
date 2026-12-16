package com.mbridge.msdk.playercommon.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.DeferredMediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class AdsMediaSource extends CompositeMediaSource<MediaSource.MediaPeriodId> {
    private static final String TAG = "AdsMediaSource";
    private long[][] adDurationsUs;
    private MediaSource[][] adGroupMediaSources;
    private final MediaSourceFactory adMediaSourceFactory;
    private AdPlaybackState adPlaybackState;
    private final ViewGroup adUiViewGroup;
    private final AdsLoader adsLoader;
    private ComponentListener componentListener;
    private Object contentManifest;
    private final MediaSource contentMediaSource;
    private Timeline contentTimeline;
    private final Map<MediaSource, List<DeferredMediaPeriod>> deferredMediaPeriodByAdMediaSource;

    @Nullable
    private final Handler eventHandler;

    @Nullable
    private final EventListener eventListener;
    private final Handler mainHandler;
    private final Timeline.Period period;

    public static final class AdLoadException extends IOException {
        public static final int TYPE_AD = 0;
        public static final int TYPE_AD_GROUP = 1;
        public static final int TYPE_ALL_ADS = 2;
        public static final int TYPE_UNEXPECTED = 3;
        public final int type;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }

        private AdLoadException(int r3, Exception r4) {
            super(r4);
            this.type = r3;
        }

        public static AdLoadException createForAd(Exception r3) {
            return new AdLoadException(0, r3);
        }

        public static AdLoadException createForAdGroup(Exception r4, int r5) {
            return new AdLoadException(1, new IOException("Failed to load ad group " + r5, r4));
        }

        public static AdLoadException createForAllAds(Exception r3) {
            return new AdLoadException(2, r3);
        }

        public static AdLoadException createForUnexpected(RuntimeException r3) {
            return new AdLoadException(3, r3);
        }

        public RuntimeException getRuntimeExceptionForUnexpected() {
            if (this.type != 3) goto L5;
            boolean r3 = true;
        L6:
            Assertions.checkState(r3);
            return (RuntimeException) getCause();
        L5:
            r3 = false;
            goto L6
        }
    }

    private final class AdPrepareErrorListener implements DeferredMediaPeriod.PrepareErrorListener {
        private final int adGroupIndex;
        private final int adIndexInAdGroup;
        private final Uri adUri;
        final /* synthetic */ AdsMediaSource this$0;

        public AdPrepareErrorListener(AdsMediaSource r3, Uri r4, int r5, int r6) {
            this.this$0 = r3;
            this.adUri = r4;
            this.adGroupIndex = r5;
            this.adIndexInAdGroup = r6;
        }

        static /* synthetic */ int access$800(AdPrepareErrorListener r3) {
            return r3.adGroupIndex;
        }

        static /* synthetic */ int access$900(AdPrepareErrorListener r3) {
            return r3.adIndexInAdGroup;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.DeferredMediaPeriod.PrepareErrorListener
        public void onPrepareError(MediaSource.MediaPeriodId r13, final IOException r14) {
            AdsMediaSource.access$700(this.this$0, r13).loadError(new DataSpec(this.adUri), 6, -1, 0, 0, AdLoadException.createForAd(r14), true);
            AdsMediaSource.access$1000(this.this$0).post(new AnonymousClass1(this, r14));
        }
    }

    private final class ComponentListener implements AdsLoader.EventListener {
        private final Handler playerHandler;
        private volatile boolean released;
        final /* synthetic */ AdsMediaSource this$0;

        public ComponentListener(AdsMediaSource r3) {
            this.this$0 = r3;
            this.playerHandler = new Handler();
        }

        static /* synthetic */ boolean access$200(ComponentListener r3) {
            return r3.released;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdsLoader.EventListener
        public void onAdClicked() {
            if (this.released == false) goto L6;
            return;
        L6:
            if (AdsMediaSource.access$400(this.this$0) != null) goto L8;
            return;
        L8:
            if (AdsMediaSource.access$500(this.this$0) == null) goto L12;
            AdsMediaSource.access$400(this.this$0).post(new AnonymousClass2(this));
            return;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdsLoader.EventListener
        public void onAdLoadError(final AdLoadException r14, DataSpec r15) {
            if (this.released == true) goto L13;
            AdsMediaSource.access$600(this.this$0, null).loadError(r15, 6, -1, 0, 0, r14, true);
            if (AdsMediaSource.access$400(this.this$0) != null) goto L8;
            return;
        L8:
            if (AdsMediaSource.access$500(this.this$0) == null) goto L12;
            AdsMediaSource.access$400(this.this$0).post(new AnonymousClass4(this, r14));
            return;
        L12:
            return;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdsLoader.EventListener
        public void onAdPlaybackState(final AdPlaybackState r3) {
            if (this.released == false) goto L5;
            return;
        L5:
            this.playerHandler.post(new AnonymousClass1(this, r3));
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdsLoader.EventListener
        public void onAdTapped() {
            if (this.released == false) goto L6;
            return;
        L6:
            if (AdsMediaSource.access$400(this.this$0) != null) goto L8;
            return;
        L8:
            if (AdsMediaSource.access$500(this.this$0) == null) goto L12;
            AdsMediaSource.access$400(this.this$0).post(new AnonymousClass3(this));
            return;
        }

        public void release() {
            this.released = true;
            this.playerHandler.removeCallbacksAndMessages(null);
        }
    }

    @Deprecated
    public interface EventListener {
        void onAdClicked();

        void onAdLoadError(IOException r3);

        void onAdTapped();

        void onInternalAdLoadError(RuntimeException r3);
    }

    public interface MediaSourceFactory {
        MediaSource createMediaSource(Uri r3);

        int[] getSupportedTypes();
    }

    public AdsMediaSource(MediaSource r8, DataSource.Factory r9, AdsLoader r10, ViewGroup r11) {
        this(r8, new ExtractorMediaSource.Factory(r9), r10, r11, null, null);
    }

    static /* synthetic */ ViewGroup access$000(AdsMediaSource r3) {
        return r3.adUiViewGroup;
    }

    static /* synthetic */ AdsLoader access$100(AdsMediaSource r3) {
        return r3.adsLoader;
    }

    static /* synthetic */ Handler access$1000(AdsMediaSource r3) {
        return r3.mainHandler;
    }

    static /* synthetic */ void access$300(AdsMediaSource r3, AdPlaybackState r4) {
        r3.onAdPlaybackState(r4);
    }

    static /* synthetic */ Handler access$400(AdsMediaSource r3) {
        return r3.eventHandler;
    }

    static /* synthetic */ EventListener access$500(AdsMediaSource r3) {
        return r3.eventListener;
    }

    static /* synthetic */ MediaSourceEventListener.EventDispatcher access$600(AdsMediaSource r3, MediaSource.MediaPeriodId r4) {
        return r3.createEventDispatcher(r4);
    }

    static /* synthetic */ MediaSourceEventListener.EventDispatcher access$700(AdsMediaSource r3, MediaSource.MediaPeriodId r4) {
        return r3.createEventDispatcher(r4);
    }

    private void maybeUpdateSourceInfo() {
        AdPlaybackState r3 = this.adPlaybackState;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.contentTimeline == null) goto L13;
        AdPlaybackState r4 = r3.withAdDurationsUs(this.adDurationsUs);
        this.adPlaybackState = r4;
        if (r4.adGroupCount != 0) goto L9;
        Timeline r5 = this.contentTimeline;
    L10:
        refreshSourceInfo(r5, this.contentManifest);
        return;
    L9:
        r5 = new SinglePeriodAdTimeline(this.contentTimeline, this.adPlaybackState);
        goto L10
    }

    private void onAdPlaybackState(AdPlaybackState r4) {
        if (this.adPlaybackState != null) goto L5;
        MediaSource[][] r3 = new MediaSource[r4.adGroupCount][];
        this.adGroupMediaSources = r3;
        Arrays.fill(r3, new MediaSource[0]);
        long[][] r5 = new long[r4.adGroupCount][];
        this.adDurationsUs = r5;
        Arrays.fill(r5, new long[0]);
    L5:
        this.adPlaybackState = r4;
        maybeUpdateSourceInfo();
    }

    private void onAdSourceInfoRefreshed(MediaSource r5, int r6, int r7, Timeline r8) {
        int r3 = 0;
        boolean r4 = true;
        if (r8.getPeriodCount() == 1) goto L6;
        r4 = false;
    L6:
        Assertions.checkArgument(r4);
        this.adDurationsUs[r6][r7] = r8.getPeriod(0, this.period).getDurationUs();
        if (this.deferredMediaPeriodByAdMediaSource.containsKey(r5) == false) goto L13;
        List<DeferredMediaPeriod> r9 = this.deferredMediaPeriodByAdMediaSource.get(r5);
    L10:
        if (r3 >= r9.size()) goto L12;
        r9.get(r3).createPeriod();
        r3 = r3 + 1;
        goto L10
    L12:
        this.deferredMediaPeriodByAdMediaSource.remove(r5);
    L13:
        maybeUpdateSourceInfo();
    }

    private void onContentSourceInfoRefreshed(Timeline r3, Object r4) {
        this.contentTimeline = r3;
        this.contentManifest = r4;
        maybeUpdateSourceInfo();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
    public MediaPeriod createPeriod(MediaSource.MediaPeriodId r11, Allocator r12) {
        if (this.adPlaybackState.adGroupCount > 0) goto L5;
    L18:
        DeferredMediaPeriod r3 = new DeferredMediaPeriod(this.contentMediaSource, r11, r12);
        r3.createPeriod();
        return r3;
    L5:
        if (r11.isAd() == false) goto L18;
        int r4 = r11.adGroupIndex;
        int r5 = r11.adIndexInAdGroup;
        Uri r6 = this.adPlaybackState.adGroups[r4].uris[r5];
        if (this.adGroupMediaSources[r4].length > r5) goto L12;
        MediaSource r7 = this.adMediaSourceFactory.createMediaSource(r6);
        MediaSource[][] r8 = this.adGroupMediaSources;
        MediaSource[] r9 = r8[r4];
        int r10 = r9.length;
        if (r5 < r10) goto L11;
        int r13 = r5 + 1;
        r8[r4] = (MediaSource[]) Arrays.copyOf(r9, r13);
        long[][] r14 = this.adDurationsUs;
        r14[r4] = Arrays.copyOf(r14[r4], r13);
        Arrays.fill(this.adDurationsUs[r4], r10, r13, -9223372036854775807L);
    L11:
        this.adGroupMediaSources[r4][r5] = r7;
        this.deferredMediaPeriodByAdMediaSource.put(r7, new ArrayList());
        prepareChildSource(r11, r7);
    L12:
        MediaSource r15 = this.adGroupMediaSources[r4][r5];
        DeferredMediaPeriod r16 = new DeferredMediaPeriod(r15, new MediaSource.MediaPeriodId(0, r11.windowSequenceNumber), r12);
        r16.setPrepareErrorListener(new AdPrepareErrorListener(this, r6, r4, r5));
        List<DeferredMediaPeriod> r17 = this.deferredMediaPeriodByAdMediaSource.get(r15);
        if (r17 != null) goto L16;
        r16.createPeriod();
        return r16;
    L16:
        r17.add(r16);
        return r16;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource
    @Nullable
    protected /* bridge */ /* synthetic */ MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(MediaSource.MediaPeriodId r3, MediaSource.MediaPeriodId r4) {
        return getMediaPeriodIdForChildMediaPeriodId2(r3, r4);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource
    protected /* bridge */ /* synthetic */ void onChildSourceInfoRefreshed(MediaSource.MediaPeriodId r3, MediaSource r4, Timeline r5, @Nullable Object r6) {
        onChildSourceInfoRefreshed2(r3, r4, r5, r6);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource, com.mbridge.msdk.playercommon.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(final ExoPlayer r3, boolean r4) {
        super.prepareSourceInternal(r3, r4);
        Assertions.checkArgument(r4);
        final ComponentListener r5 = new ComponentListener(this);
        this.componentListener = r5;
        prepareChildSource(new MediaSource.MediaPeriodId(0), this.contentMediaSource);
        this.mainHandler.post(new AnonymousClass1(this, r3, r5));
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
    public void releasePeriod(MediaPeriod r3) {
        DeferredMediaPeriod r4 = (DeferredMediaPeriod) r3;
        List<DeferredMediaPeriod> r5 = this.deferredMediaPeriodByAdMediaSource.get(r4.mediaSource);
        if (r5 == null) goto L5;
        r5.remove(r4);
    L5:
        r4.releasePeriod();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource, com.mbridge.msdk.playercommon.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.componentListener.release();
        this.componentListener = null;
        this.deferredMediaPeriodByAdMediaSource.clear();
        this.contentTimeline = null;
        this.contentManifest = null;
        this.adPlaybackState = null;
        this.adGroupMediaSources = new MediaSource[0][];
        this.adDurationsUs = new long[0][];
        this.mainHandler.post(new AnonymousClass2(this));
    }

    public AdsMediaSource(MediaSource r8, MediaSourceFactory r9, AdsLoader r10, ViewGroup r11) {
        this(r8, r9, r10, r11, null, null);
    }

    @Nullable
    /* JADX INFO: renamed from: getMediaPeriodIdForChildMediaPeriodId, reason: avoid collision after fix types in other method */
    protected MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId2(MediaSource.MediaPeriodId r3, MediaSource.MediaPeriodId r4) {
        if (r3.isAd() == false) goto L5;
        return r3;
    L5:
        return r4;
    }

    /* JADX INFO: renamed from: onChildSourceInfoRefreshed, reason: avoid collision after fix types in other method */
    protected void onChildSourceInfoRefreshed2(MediaSource.MediaPeriodId r3, MediaSource r4, Timeline r5, @Nullable Object r6) {
        if (r3.isAd() == false) goto L6;
        onAdSourceInfoRefreshed(r4, r3.adGroupIndex, r3.adIndexInAdGroup, r5);
        return;
    L6:
        onContentSourceInfoRefreshed(r5, r6);
    }

    @Deprecated
    public AdsMediaSource(MediaSource r8, DataSource.Factory r9, AdsLoader r10, ViewGroup r11, @Nullable Handler r12, @Nullable EventListener r13) {
        this(r8, new ExtractorMediaSource.Factory(r9), r10, r11, r12, r13);
    }

    @Deprecated
    public AdsMediaSource(MediaSource r3, MediaSourceFactory r4, AdsLoader r5, ViewGroup r6, @Nullable Handler r7, @Nullable EventListener r8) {
        this.contentMediaSource = r3;
        this.adMediaSourceFactory = r4;
        this.adsLoader = r5;
        this.adUiViewGroup = r6;
        this.eventHandler = r7;
        this.eventListener = r8;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.deferredMediaPeriodByAdMediaSource = new HashMap();
        this.period = new Timeline.Period();
        this.adGroupMediaSources = new MediaSource[0][];
        this.adDurationsUs = new long[0][];
        r5.setSupportedContentTypes(r4.getSupportedTypes());
    }
}
