package com.facebook.ads.internal.api;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public abstract class AdNativeComponentView extends RelativeLayout implements AdComponentView {

    @Nullable
    protected AdComponentViewApi mAdComponentViewApi;
    private final AdComponentViewParentApi mAdComponentViewParentApi;

    public AdNativeComponentView(Context r3) {
        super(r3);
        this.mAdComponentViewParentApi = new AnonymousClass1(this);
    }

    static /* synthetic */ void access$001(AdNativeComponentView r3, ViewGroup.LayoutParams r4) {
        super.setLayoutParams(r4);
    }

    static /* synthetic */ void access$1001(AdNativeComponentView r3, View r4, int r5) {
        super.addView(r4, r5);
    }

    static /* synthetic */ void access$101(AdNativeComponentView r3, int r4, int r5) {
        super.onMeasure(r4, r5);
    }

    static /* synthetic */ void access$1101(AdNativeComponentView r3, View r4, ViewGroup.LayoutParams r5) {
        super.addView(r4, r5);
    }

    static /* synthetic */ void access$1201(AdNativeComponentView r3, View r4, int r5, int r6) {
        super.addView(r4, r5, r6);
    }

    static /* synthetic */ void access$201(AdNativeComponentView r3, int r4, int r5) {
        super.setMeasuredDimension(r4, r5);
    }

    static /* synthetic */ void access$301(AdNativeComponentView r3) {
        super.onAttachedToWindow();
    }

    static /* synthetic */ void access$401(AdNativeComponentView r3) {
        super.onDetachedFromWindow();
    }

    static /* synthetic */ void access$501(AdNativeComponentView r3, View r4) {
        super.bringChildToFront(r4);
    }

    static /* synthetic */ void access$601(AdNativeComponentView r3, boolean r4) {
        super.onWindowFocusChanged(r4);
    }

    static /* synthetic */ void access$701(AdNativeComponentView r3, View r4, int r5) {
        super.onVisibilityChanged(r4, r5);
    }

    static /* synthetic */ void access$801(AdNativeComponentView r3, View r4, int r5, ViewGroup.LayoutParams r6) {
        super.addView(r4, r5, r6);
    }

    static /* synthetic */ void access$901(AdNativeComponentView r3, View r4) {
        super.addView(r4);
    }

    @Override // android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r3) {
        AdComponentViewApi r4 = this.mAdComponentViewApi;
        if (r4 == null) goto L6;
        r4.addView(r3);
        return;
    L6:
        super.addView(r3);
    }

    protected void attachAdComponentViewApi(AdComponentViewApiProvider r3) {
        if (DynamicLoaderFactory.isFallbackMode() == false) goto L6;
        return;
    L6:
        if (this.mAdComponentViewApi != null) goto L10;
        r3.getAdComponentViewApi().onAttachedToView(this, this.mAdComponentViewParentApi);
        this.mAdComponentViewApi = r3.getAdComponentViewApi();
        return;
    L10:
        throw new IllegalStateException("AdComponentViewApi can't be attached more then once.");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void bringChildToFront(View r3) {
        AdComponentViewApi r4 = this.mAdComponentViewApi;
        if (r4 == null) goto L6;
        r4.bringChildToFront(r3);
        return;
    L6:
        super.bringChildToFront(r3);
    }

    public abstract View getAdContentsView();

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"MissingSuperCall"})
    protected void onAttachedToWindow() {
        AdComponentViewApi r3 = this.mAdComponentViewApi;
        if (r3 == null) goto L6;
        r3.onAttachedToWindow();
        return;
    L6:
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"MissingSuperCall"})
    protected void onDetachedFromWindow() {
        AdComponentViewApi r3 = this.mAdComponentViewApi;
        if (r3 == null) goto L6;
        r3.onDetachedFromWindow();
        return;
    L6:
        super.onDetachedFromWindow();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int r3, int r4) {
        AdComponentViewApi r5 = this.mAdComponentViewApi;
        if (r5 == null) goto L6;
        r5.onMeasure(r3, r4);
        return;
    L6:
        super.onMeasure(r3, r4);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View r3, int r4) {
        AdComponentViewApi r5 = this.mAdComponentViewApi;
        if (r5 == null) goto L6;
        r5.onVisibilityChanged(r3, r4);
        return;
    L6:
        super.onVisibilityChanged(r3, r4);
    }

    @Override // android.view.View, com.facebook.ads.internal.api.AdComponentView
    public void onWindowFocusChanged(boolean r3) {
        AdComponentViewApi r4 = this.mAdComponentViewApi;
        if (r4 == null) goto L6;
        r4.onWindowFocusChanged(r3);
        return;
    L6:
        super.onWindowFocusChanged(r3);
    }

    @Override // android.view.View, com.facebook.ads.internal.api.AdComponentView
    public void setLayoutParams(ViewGroup.LayoutParams r3) {
        AdComponentViewApi r4 = this.mAdComponentViewApi;
        if (r4 == null) goto L6;
        r4.setLayoutParams(r3);
        return;
    L6:
        super.setLayoutParams(r3);
    }

    public AdNativeComponentView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.mAdComponentViewParentApi = new AnonymousClass1(this);
    }

    @Override // android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r3, int r4) {
        AdComponentViewApi r5 = this.mAdComponentViewApi;
        if (r5 == null) goto L6;
        r5.addView(r3, r4);
        return;
    L6:
        super.addView(r3, r4);
    }

    public AdNativeComponentView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mAdComponentViewParentApi = new AnonymousClass1(this);
    }

    @RequiresApi(api = 21)
    public AdNativeComponentView(Context r3, AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        this.mAdComponentViewParentApi = new AnonymousClass1(this);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r3, ViewGroup.LayoutParams r4) {
        AdComponentViewApi r5 = this.mAdComponentViewApi;
        if (r5 == null) goto L6;
        r5.addView(r3, r4);
        return;
    L6:
        super.addView(r3, r4);
    }

    @Override // android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r3, int r4, int r5) {
        AdComponentViewApi r6 = this.mAdComponentViewApi;
        if (r6 == null) goto L6;
        r6.addView(r3, r4, r5);
        return;
    L6:
        super.addView(r3, r4, r5);
    }

    @Override // android.view.ViewGroup, com.facebook.ads.internal.api.AdComponentView
    public void addView(View r3, int r4, ViewGroup.LayoutParams r5) {
        AdComponentViewApi r6 = this.mAdComponentViewApi;
        if (r6 == null) goto L6;
        r6.addView(r3, r4, r5);
        return;
    L6:
        super.addView(r3, r4, r5);
    }
}
