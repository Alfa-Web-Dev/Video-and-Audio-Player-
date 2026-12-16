package com.google.android.gms.ads;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/google/android/gms/ads/VideoOptions;", "", "", "a", "Z", "getStartMuted", "()Z", "startMuted", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getCustomControlsRequested", "customControlsRequested", "c", "getClickToExpandRequested", "clickToExpandRequested", "Builder", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class VideoOptions {
    public static final boolean DEFAULT_START_MUTED = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f33403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f33404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f33405c;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\u0005J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/google/android/gms/ads/VideoOptions$Builder;", "", "", "startMuted", "setStartMuted", "(Z)Lcom/google/android/gms/ads/VideoOptions$Builder;", "customControlsRequested", "setCustomControlsRequested", "clickToExpandRequested", "setClickToExpandRequested", "Lcom/google/android/gms/ads/VideoOptions;", InAppPurchaseConstants.METHOD_BUILD, "()Lcom/google/android/gms/ads/VideoOptions;", "<init>", "()V", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f33406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f33407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f33408c;

        public Builder() {
            this.f33406a = true;
        }

        @NotNull
        public final VideoOptions build() {
            return new VideoOptions(this.f33406a, this.f33407b, this.f33408c, 0);
        }

        @NotNull
        public final Builder setClickToExpandRequested(boolean r3) {
            this.f33408c = r3;
            return this;
        }

        @NotNull
        public final Builder setCustomControlsRequested(boolean r3) {
            this.f33407b = r3;
            return this;
        }

        @NotNull
        public final Builder setStartMuted(boolean r3) {
            this.f33406a = r3;
            return this;
        }
    }

    public /* synthetic */ VideoOptions(boolean r3, boolean r4, boolean r5, int r6) {
        this(r3, r4, r5);
    }

    public final boolean getClickToExpandRequested() {
        return this.f33405c;
    }

    public final boolean getCustomControlsRequested() {
        return this.f33404b;
    }

    public final boolean getStartMuted() {
        return this.f33403a;
    }

    private VideoOptions(boolean r3, boolean r4, boolean r5) {
        this.f33403a = r3;
        this.f33404b = r4;
        this.f33405c = r5;
    }
}
