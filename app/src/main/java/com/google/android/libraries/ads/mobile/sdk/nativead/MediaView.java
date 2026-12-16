package com.google.android.libraries.ads.mobile.sdk.nativead;

import ads_mobile_sdk.my1;
import ads_mobile_sdk.x62;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bR.\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R.\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\n\u001a\u0004\u0018\u00010\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/nativead/MediaView;", "Lcom/google/android/gms/ads/nativead/MediaView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/widget/ImageView$ScaleType;", "value", "a", "Landroid/widget/ImageView$ScaleType;", "getImageScaleType", "()Landroid/widget/ImageView$ScaleType;", "setImageScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "imageScaleType", "Lcom/google/android/libraries/ads/mobile/sdk/nativead/MediaContent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/android/libraries/ads/mobile/sdk/nativead/MediaContent;", "getMediaContent", "()Lcom/google/android/libraries/ads/mobile/sdk/nativead/MediaContent;", "setMediaContent", "(Lcom/google/android/libraries/ads/mobile/sdk/nativead/MediaContent;)V", "mediaContent", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension
public final class MediaView extends com.google.android.gms.ads.nativead.MediaView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView.ScaleType f33883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaContent f33884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private my1 f33885c;

    public MediaView(Context r3) {
        Intrinsics.h(r3, "context");
        super(r3);
    }

    public final void a(x62 r3) {
        monitor-enter(this);
        this.f33885c = r3;     // Catch: Throwable -> L9
        Unit r4 = Unit.f86163a;     // Catch: Throwable -> L9
        monitor-exit(this);
        ImageView.ScaleType r5 = this.f33883a;
        if (r5 == null) goto L14;
        r3.a(r5);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final ImageView.ScaleType getImageScaleType() {
        return this.f33883a;
    }

    @Nullable
    public final MediaContent getMediaContent() {
        return this.f33884b;
    }

    public final void setImageScaleType(@Nullable ImageView.ScaleType r3) {
        this.f33883a = r3;
        if (r3 == null) goto L13;
        monitor-enter(this);
        my1 r4 = this.f33885c;     // Catch: Throwable -> L10
        monitor-exit(this);
        if (r4 == null) goto L16;
        ((x62) r4).a(r3);
        return;
    L16:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final void setMediaContent(@Nullable MediaContent r3) {
        this.f33884b = r3;
        if (r3 == null) goto L8;
        InternalNativeAd r4 = r3.a();
        if (r4 == null) goto L9;
        r4.h(this);
        return;
    L9:
        return;
    }

    public MediaView(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "attrs");
        super(r3, r4);
    }
}
