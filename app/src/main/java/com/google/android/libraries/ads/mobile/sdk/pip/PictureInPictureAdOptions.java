package com.google.android.libraries.ads.mobile.sdk.pip;

import com.google.android.libraries.ads.mobile.sdk.common.ExperimentalApi;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@ExperimentalApi
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\r"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdOptions;", "", "Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdPresentationScope;", "a", "Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdPresentationScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdPresentationScope;", "presentationScope", "Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdPosition;", "Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdPosition;", "()Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdPosition;", "position", "Builder", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class PictureInPictureAdOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PictureInPictureAdPresentationScope f33970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PictureInPictureAdPosition f33971b;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdOptions$Builder;", "", "<init>", "()V", "Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdPresentationScope;", "presentationScope", "c", "(Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdPresentationScope;)Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdOptions$Builder;", "Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdPosition;", "position", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdPosition;)Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdOptions$Builder;", "Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdOptions;", "a", "()Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdOptions;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private PictureInPictureAdPresentationScope f33972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PictureInPictureAdPosition f33973b;

        public Builder() {
            this.f33972a = PictureInPictureAdPresentationScope.f33980a;
            this.f33973b = PictureInPictureAdPosition.f33974a;
        }

        public final PictureInPictureAdOptions a() {
            return new PictureInPictureAdOptions(this.f33972a, this.f33973b, 0);
        }

        public final Builder b(PictureInPictureAdPosition r3) {
            Intrinsics.h(r3, "position");
            this.f33973b = r3;
            return this;
        }

        public final Builder c(PictureInPictureAdPresentationScope r3) {
            Intrinsics.h(r3, "presentationScope");
            this.f33972a = r3;
            return this;
        }
    }

    public /* synthetic */ PictureInPictureAdOptions(PictureInPictureAdPresentationScope r3, PictureInPictureAdPosition r4, int r5) {
        this(r3, r4);
    }

    public final PictureInPictureAdPosition a() {
        return this.f33971b;
    }

    public final PictureInPictureAdPresentationScope b() {
        return this.f33970a;
    }

    private PictureInPictureAdOptions(PictureInPictureAdPresentationScope r3, PictureInPictureAdPosition r4) {
        this.f33970a = r3;
        this.f33971b = r4;
    }
}
