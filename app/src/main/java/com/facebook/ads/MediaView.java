package com.facebook.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdComponentViewApiProvider;
import com.facebook.ads.internal.api.AdNativeComponentView;
import com.facebook.ads.internal.api.AdViewConstructorParams;
import com.facebook.ads.internal.api.MediaViewApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@UiThread
@Nullsafe(Nullsafe.Mode.LOCAL)
public class MediaView extends AdNativeComponentView {
    private AdViewConstructorParams mConstructorParams;
    private MediaViewApi mMediaViewApi;

    public MediaView(Context r3) {
        super(r3);
        initializeSelf(new AdViewConstructorParams(r3));
    }

    static /* synthetic */ AdComponentViewApi access$002(MediaView r3, AdComponentViewApi r4) {
        r3.mAdComponentViewApi = r4;
        return r4;
    }

    static /* synthetic */ MediaViewApi access$100(MediaView r3) {
        return r3.mMediaViewApi;
    }

    static /* synthetic */ MediaViewApi access$102(MediaView r3, MediaViewApi r4) {
        r3.mMediaViewApi = r4;
        return r4;
    }

    static /* synthetic */ AdViewConstructorParams access$200(MediaView r3) {
        return r3.mConstructorParams;
    }

    static /* synthetic */ void access$300(MediaView r3, AdComponentViewApiProvider r4) {
        r3.attachAdComponentViewApi(r4);
    }

    private void initializeSelf(AdViewConstructorParams r3) {
        this.mConstructorParams = r3;
        MediaViewApi r4 = DynamicLoaderFactory.makeLoader(r3.getContext()).createMediaViewApi();
        this.mMediaViewApi = r4;
        attachAdComponentViewApi(r4);
        this.mMediaViewApi.initialize(r3, this);
    }

    public void destroy() {
        this.mMediaViewApi.destroy();
    }

    @Override // com.facebook.ads.internal.api.AdNativeComponentView
    public View getAdContentsView() {
        return this.mMediaViewApi.getAdContentsView();
    }

    public int getMediaHeight() {
        return this.mMediaViewApi.getMediaHeight();
    }

    public MediaViewApi getMediaViewApi() {
        return this.mMediaViewApi;
    }

    public int getMediaWidth() {
        return this.mMediaViewApi.getMediaWidth();
    }

    public int getVideoDuration() {
        return this.mMediaViewApi.getVideoDuration();
    }

    public boolean isVideoContent() {
        return this.mMediaViewApi.isVideoContent();
    }

    public void repair(Throwable r3) {
        post(new AnonymousClass1(this));
    }

    public void setListener(MediaViewListener r3) {
        this.mMediaViewApi.setListener(r3);
    }

    public void setVideoRenderer(MediaViewVideoRenderer r3) {
        this.mMediaViewApi.setVideoRenderer(r3);
    }

    public MediaView(Context r3, AttributeSet r4) {
        super(r3, r4);
        initializeSelf(new AdViewConstructorParams(r3, r4));
    }

    public MediaView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        initializeSelf(new AdViewConstructorParams(r3, r4, r5));
    }

    @TargetApi(21)
    public MediaView(Context r3, AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        initializeSelf(new AdViewConstructorParams(r3, r4, r5, r6));
    }
}
