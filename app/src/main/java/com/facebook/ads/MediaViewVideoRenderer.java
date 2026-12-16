package com.facebook.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.AdComponentFrameLayout;
import com.facebook.ads.internal.api.AdViewConstructorParams;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public abstract class MediaViewVideoRenderer extends AdComponentFrameLayout {
    private MediaViewVideoRendererApi mMediaViewVideoRendererApi;

    @Nullable
    @Deprecated
    protected NativeAd nativeAd;

    @Deprecated
    protected VideoAutoplayBehavior videoAutoplayBehavior;

    public MediaViewVideoRenderer(Context r3) {
        super(r3);
        initialize(new AdViewConstructorParams(r3));
    }

    private void initialize(AdViewConstructorParams r3) {
        MediaViewVideoRendererApi r4 = DynamicLoaderFactory.makeLoader(r3.getContext()).createMediaViewVideoRendererApi();
        this.mMediaViewVideoRendererApi = r4;
        attachAdComponentViewApi(r4);
        this.mMediaViewVideoRendererApi.initialize(r3, this);
    }

    @Override // com.facebook.ads.internal.api.AdComponentFrameLayout, android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r3) {
    }

    @Deprecated
    public void destroy() {
    }

    public final void disengageSeek(VideoStartReason r3) {
        this.mMediaViewVideoRendererApi.disengageSeek(r3);
    }

    public final void engageSeek() {
        this.mMediaViewVideoRendererApi.engageSeek();
    }

    @IntRange(from = 0)
    public final int getCurrentTimeMs() {
        return this.mMediaViewVideoRendererApi.getCurrentTimeMs();
    }

    @IntRange(from = 0)
    public final int getDuration() {
        return this.mMediaViewVideoRendererApi.getDuration();
    }

    public MediaViewVideoRendererApi getMediaViewVideoRendererApi() {
        return this.mMediaViewVideoRendererApi;
    }

    @Deprecated
    final View getVideoView() {
        return this.mMediaViewVideoRendererApi.getVideoView();
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public final float getVolume() {
        return this.mMediaViewVideoRendererApi.getVolume();
    }

    public void onCompleted() {
    }

    public void onError() {
    }

    public void onPaused() {
    }

    public void onPlayed() {
    }

    public void onPrepared() {
    }

    public void onSeek() {
    }

    public void onSeekDisengaged() {
    }

    public void onSeekEngaged() {
    }

    public void onVolumeChanged() {
    }

    public final void pause(boolean r3) {
        this.mMediaViewVideoRendererApi.pause(r3);
    }

    public final void play(VideoStartReason r3) {
        this.mMediaViewVideoRendererApi.play(r3);
    }

    public final void seekTo(@IntRange(from = 0) int r3) {
        this.mMediaViewVideoRendererApi.seekTo(r3);
    }

    @Deprecated
    final void setListener(Object r3) {
    }

    @Deprecated
    public void setNativeAd(NativeAd r3) {
        this.nativeAd = r3;
        this.videoAutoplayBehavior = r3.getVideoAutoplayBehavior();
    }

    public final void setVolume(@FloatRange(from = 0.0d, to = 1.0d) float r3) {
        this.mMediaViewVideoRendererApi.setVolume(r3);
    }

    public boolean shouldAllowBackgroundPlayback() {
        return false;
    }

    public final boolean shouldAutoplay() {
        return this.mMediaViewVideoRendererApi.shouldAutoplay();
    }

    @Deprecated
    public void unsetNativeAd() {
        this.nativeAd = null;
        this.videoAutoplayBehavior = VideoAutoplayBehavior.DEFAULT;
    }

    @Override // com.facebook.ads.internal.api.AdComponentFrameLayout, android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r3, int r4) {
    }

    public MediaViewVideoRenderer(Context r3, AttributeSet r4) {
        super(r3, r4);
        initialize(new AdViewConstructorParams(r3, r4));
    }

    @Override // com.facebook.ads.internal.api.AdComponentFrameLayout, android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r3, int r4, int r5) {
    }

    @Override // com.facebook.ads.internal.api.AdComponentFrameLayout, android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r3, int r4, ViewGroup.LayoutParams r5) {
    }

    public MediaViewVideoRenderer(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        initialize(new AdViewConstructorParams(r3, r4, r5));
    }

    @Override // com.facebook.ads.internal.api.AdComponentFrameLayout, android.view.ViewGroup, android.view.ViewManager, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r3, ViewGroup.LayoutParams r4) {
    }

    @TargetApi(21)
    public MediaViewVideoRenderer(Context r3, AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        initialize(new AdViewConstructorParams(r3, r4, r5, r6));
    }
}
