package com.google.android.libraries.ads.mobile.sdk.appopen;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseAdRequestBuilder;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\nR \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/appopen/AppOpenAdRequest;", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest;", "", "o", "Z", "F", "()Z", "getAdPersistenceEnabled$annotations", "()V", "adPersistenceEnabled", "Builder", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class AppOpenAdRequest extends AdRequest {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f33578n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f33579o;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u000f\u0010\u0002\u001a\u00020\u0000H\u0014¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/appopen/AppOpenAdRequest$Builder;", "Lcom/google/android/libraries/ads/mobile/sdk/common/BaseAdRequestBuilder;", "u", "()Lcom/google/android/libraries/ads/mobile/sdk/appopen/AppOpenAdRequest$Builder;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension
    public static final class Builder extends BaseAdRequestBuilder<Builder> {
        @Override // com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder
        public final /* bridge */ /* synthetic */ BaseRequestBuilder p() {
            return u();
        }

        protected Builder u() {
            return this;
        }
    }

    public final /* synthetic */ boolean E() {
        return this.f33578n;
    }

    public final boolean F() {
        return this.f33579o;
    }
}
