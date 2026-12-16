package com.google.android.libraries.ads.mobile.sdk.common;

import ads_mobile_sdk.a72;
import ads_mobile_sdk.v14;
import ads_mobile_sdk.vm0;
import ads_mobile_sdk.w42;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.internal.NativeProtocol;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0012\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0017\u0010\u000bJ\u0019\u0010\u0018\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\u00020\u001e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010'\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b%\u0010&R(\u0010,\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u0016R(\u0010/\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010*\"\u0004\b.\u0010\u0016R(\u00102\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010*\"\u0004\b1\u0010\u0016R(\u00105\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u0010*\"\u0004\b4\u0010\u0016R(\u0010;\u001a\u0004\u0018\u0001062\b\u0010(\u001a\u0004\u0018\u0001068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/BaseAdAssetViewContainer;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "Landroid/view/View;", "child", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "Landroid/view/ViewGroup$LayoutParams;", NativeProtocol.WEB_DIALOG_PARAMS, "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "view", "removeView", "(Landroid/view/View;)V", "removeAllViews", "bringChildToFront", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lads_mobile_sdk/a72;", "a", "Lads_mobile_sdk/a72;", "getNativeAdViewContainer", "()Lads_mobile_sdk/a72;", "nativeAdViewContainer", "Landroid/widget/FrameLayout;", "getOverlayFrame", "()Landroid/widget/FrameLayout;", "overlayFrame", "value", "getHeadlineView", "()Landroid/view/View;", "setHeadlineView", "headlineView", "getCallToActionView", "setCallToActionView", "callToActionView", "getIconView", "setIconView", "iconView", "getStarRatingView", "setStarRatingView", "starRatingView", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdChoicesView;", "getAdChoicesView", "()Lcom/google/android/libraries/ads/mobile/sdk/common/AdChoicesView;", "setAdChoicesView", "(Lcom/google/android/libraries/ads/mobile/sdk/common/AdChoicesView;)V", "adChoicesView", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public abstract class BaseAdAssetViewContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a72 f33669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FrameLayout f33670b;

    public BaseAdAssetViewContainer(Context r3) {
        Intrinsics.h(r3, "context");
        super(r3);
        FrameLayout r4 = a(r3);
        this.f33670b = r4;
        this.f33669a = new a72(this, r4);
    }

    private final FrameLayout a(Context r3) {
        FrameLayout r4 = new FrameLayout(r3);
        r4.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(r4);
        return r4;
    }

    @Override // android.view.ViewGroup
    public void addView(View r3, int r4, ViewGroup.LayoutParams r5) {
        super.addView(r3, r4, r5);
        super.bringChildToFront(this.f33670b);
    }

    public final void b() {
        a72 r3 = this.f33669a;
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (r3.f180d.get() == false) goto L8;
        monitor-exit(r3);
        return;
    L8:
        InternalNativeAd r4 = r3.f185i;     // Catch: Throwable -> L11
        if (r4 == null) goto L13;
        r3.c(r4);     // Catch: Throwable -> L11
    L13:
        r3.f185i = null;     // Catch: Throwable -> L11
        FrameLayout r5 = r3.f178b;     // Catch: Throwable -> L11
        if (r5 == null) goto L16;
        r5.setOnClickListener(null);     // Catch: Throwable -> L11
    L16:
        FrameLayout r6 = r3.f178b;     // Catch: Throwable -> L11
        if (r6 == null) goto L19;
        r6.setOnTouchListener(null);     // Catch: Throwable -> L11
    L19:
        r3.f184h.clear();     // Catch: Throwable -> L11
        FrameLayout r7 = r3.f178b;     // Catch: Throwable -> L11
        if (r7 == null) goto L22;
        r7.removeAllViews();     // Catch: Throwable -> L11
    L22:
        FrameLayout r8 = r3.f179c;     // Catch: Throwable -> L11
        if (r8 == null) goto L25;
        r8.removeAllViews();     // Catch: Throwable -> L11
    L25:
        r3.f181e = null;     // Catch: Throwable -> L11
        r3.f178b = null;     // Catch: Throwable -> L11
        r3.f179c = null;     // Catch: Throwable -> L11
        r3.f180d.set(true);     // Catch: Throwable -> L11
        r3.f183g = null;     // Catch: Throwable -> L11
        Unit r9 = Unit.f86163a;     // Catch: Throwable -> L11
        monitor-exit(r3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void bringChildToFront(View r3) {
        super.bringChildToFront(r3);
        if (Intrinsics.c(this.f33670b, r3) == true) goto L6;
        super.bringChildToFront(this.f33670b);
        return;
    }

    @Nullable
    public final AdChoicesView getAdChoicesView() {
        View r3 = this.f33669a.b("3011");
        if ((r3 instanceof AdChoicesView) == true) goto L5;
        return null;
    L5:
        return (AdChoicesView) r3;
    }

    @Nullable
    public final View getCallToActionView() {
        return this.f33669a.b("3002");
    }

    @Nullable
    public final View getHeadlineView() {
        return this.f33669a.b("3001");
    }

    @Nullable
    public final View getIconView() {
        return this.f33669a.b("3003");
    }

    @NotNull
    protected final a72 getNativeAdViewContainer() {
        return this.f33669a;
    }

    @NotNull
    public final FrameLayout getOverlayFrame() {
        return this.f33670b;
    }

    @Nullable
    public final View getStarRatingView() {
        return this.f33669a.b("3009");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r5) {
        Intrinsics.h(r5, "ev");
        a72 r3 = this.f33669a;
        r3.getClass();
        Intrinsics.h(this, "view");
        Intrinsics.h(r5, "motionEvent");
        monitor-enter(r3);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (r3.f180d.get() == false) goto L8;
        monitor-exit(r3);
        return false;
    L8:
        InternalNativeAd r4 = r3.f185i;     // Catch: Throwable -> L18
        if (r4 == null) goto L44;
        w42 r6 = r4.s();     // Catch: Throwable -> L18
        if (r6 == null) goto L44;
        InternalNativeAd r7 = r3.f185i;     // Catch: Throwable -> L18
        if (r7 != null) goto L16;
    L20:
        InternalNativeAd r8 = r3.f185i;     // Catch: Throwable -> L18
        if (r8 != null) goto L23;
    L42:
        monitor-exit(r3);
        return false;
    L23:
        if (r8.w() != true) goto L42;
        InternalNativeAd r9 = r3.f185i;     // Catch: Throwable -> L18
        if (r9 == null) goto L30;
        if (r9.k() != true) goto L30;
        a72.a(r6, this, r5);     // Catch: Throwable -> L18
    L32:
        InternalNativeAd r10 = r3.f185i;     // Catch: Throwable -> L18
        if (r10 == null) goto L38;
        v14 r11 = r10.p();     // Catch: Throwable -> L18
        if (r11 == null) goto L38;
        ((vm0) r11).a(r5);     // Catch: Throwable -> L18
    L38:
        if (r6.e() == 0) goto L42;
        GestureDetector r12 = r3.f183g;     // Catch: Throwable -> L18
        if (r12 == null) goto L42;
        r12.onTouchEvent(r5);     // Catch: Throwable -> L18
    L30:
        if (r6.e() == 0) goto L32;
        WeakReference r13 = new WeakReference(this);     // Catch: Throwable -> L18
        Intrinsics.h(r13, "<set-?>");     // Catch: Throwable -> L18
        r6.f17377f = r13;     // Catch: Throwable -> L18
        goto L32
    L16:
        if (r7.x() != true) goto L20;
        r6.a(r3.f178b, r5);     // Catch: Throwable -> L18
    L44:
        monitor-exit(r3);
        return false;
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        super.addView(this.f33670b);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View r3) {
        if (Intrinsics.c(this.f33670b, r3) == false) goto L5;
        return;
    L5:
        super.removeView(r3);
    }

    public final void setAdChoicesView(@Nullable AdChoicesView r3) {
        this.f33669a.a(r3, "3011");
    }

    public final void setCallToActionView(@Nullable View r3) {
        this.f33669a.a(r3, "3002");
    }

    public final void setHeadlineView(@Nullable View r3) {
        this.f33669a.a(r3, "3001");
    }

    public final void setIconView(@Nullable View r3) {
        this.f33669a.a(r3, "3003");
    }

    public final void setStarRatingView(@Nullable View r3) {
        this.f33669a.a(r3, "3009");
    }

    public BaseAdAssetViewContainer(Context r3, AttributeSet r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "attrs");
        super(r3, r4);
        FrameLayout r5 = a(r3);
        this.f33670b = r5;
        this.f33669a = new a72(this, r5);
    }
}
