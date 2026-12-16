package com.google.android.libraries.ads.mobile.sdk.common;

import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\u001cB\u0099\u0001\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest;", "Lcom/google/android/libraries/ads/mobile/sdk/common/BaseRequest;", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "categoryExclusions", "contentUrl", "", "customTargeting", "Landroid/os/Bundle;", "googleExtrasBundle", "keywords", "neighboringContentUrls", "adSourceExtrasBundles", "publisherProvidedId", "requestAgent", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "", "skipUninitializedAdapters", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/util/Map;Landroid/os/Bundle;Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;JZ)V", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "t", "()Ljava/lang/String;", "Builder", "ErrorCode", "com/google/android/libraries/ads/mobile/sdk/common/b", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public class AdRequest extends BaseRequest {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f33651m;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0000H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest$Builder;", "Lcom/google/android/libraries/ads/mobile/sdk/common/BaseAdRequestBuilder;", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "<init>", "(Ljava/lang/String;)V", "v", "()Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest$Builder;", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest;", "u", "()Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Builder extends BaseAdRequestBuilder<Builder> {
        public Builder(String r3) {
            Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
            super(r3);
        }

        @Override // com.google.android.libraries.ads.mobile.sdk.common.BaseRequestBuilder
        public final /* bridge */ /* synthetic */ BaseRequestBuilder p() {
            return v();
        }

        public final AdRequest u() {
            String r3 = d();
            if (r3 == null) goto L7;
            return new AdRequest(r3, e(), f(), g(), h(), i(), j(), a(), l(), m(), k(), n());
        L7:
            throw new IllegalArgumentException("Ad unit ID cannot be null.");
        }

        protected Builder v() {
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0004\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest$ErrorCode;", "", "<init>", "()V", "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface ErrorCode {

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest$ErrorCode$Companion;", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
        public static final class Companion {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ Companion f33652a = null;

            static {
                f33652a = new Companion();
            }

            private Companion() {
            }
        }
    }

    protected AdRequest(String r3, Set r4, String r5, Map r6, Bundle r7, Set r8, Set r9, Map r10, String r11, String r12, long r13, boolean r14) {
        Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
        Intrinsics.h(r4, "categoryExclusions");
        Intrinsics.h(r6, "customTargeting");
        Intrinsics.h(r7, "googleExtrasBundle");
        Intrinsics.h(r8, "keywords");
        Intrinsics.h(r9, "neighboringContentUrls");
        Intrinsics.h(r10, "adSourceExtrasBundles");
        super(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
        this.f33651m = r3;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.BaseRequest
    public String t() {
        return this.f33651m;
    }
}
