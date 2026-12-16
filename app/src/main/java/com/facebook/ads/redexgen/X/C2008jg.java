package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.internal.api.AdComponentView;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdComponentViewParentApi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2008jg implements AdComponentViewApi {
    public static String[] A04;
    public AdComponentView A00;
    public AdComponentViewParentApi A01;
    public AdComponentViewParentApi A02;
    public boolean A03;

    static {
        A04 = new String[]{"", "DtktONWnXEY5FzVbssK3HUcX82Hc8dPM", "VYSkBw2", "Sk9LBYg", "zsSx1Kr51XMvStaGQs4t", "dpmwV6mETINkPbyFQBJp66qCpa0Du", "", "XIAhU79E3TcXoEefCY9V"};
    }

    public C2008jg() {
    }

    public final void A00(AdComponentViewApi r4) {
        this.A02 = r4;
        ((AdComponentViewApi) this.A02).onAttachedToView(this.A00, this.A01);
    }

    public final void A01(boolean r3) {
        this.A03 = r3;
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public final void addView(View r3) {
        if (this.A03 == true) goto L6;
        this.A02.addView(r3);
        return;
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public final void addView(View r5, int r6) {
        if (this.A03 == true) goto L10;
        AdComponentViewParentApi r3 = this.A02;
        if (A04[5].length() == 17) goto L9;
        A04[1] = "2ikQI8hSZFFed3t7z6895TIzQQBAwMh9";
        r3.addView(r5, r6);
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public final void addView(View r3, int r4, int r5) {
        if (this.A03 == true) goto L6;
        this.A02.addView(r3, r4, r5);
        return;
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public final void addView(View r3, int r4, ViewGroup.LayoutParams r5) {
        this.A02.addView(r3, r4, r5);
    }

    @Override // com.facebook.ads.internal.api.AdComponentView, android.view.ViewManager
    public final void addView(View r3, ViewGroup.LayoutParams r4) {
        if (this.A03 == true) goto L6;
        this.A02.addView(r3, r4);
        return;
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void bringChildToFront(View r3) {
        this.A02.bringChildToFront(r3);
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewApi
    public void onAttachedToView(AdComponentView r3, AdComponentViewParentApi r4) {
        this.A01 = r4;
        this.A00 = r3;
        this.A02 = r4;
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void onAttachedToWindow() {
        this.A02.onAttachedToWindow();
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void onDetachedFromWindow() {
        this.A02.onDetachedFromWindow();
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void onMeasure(int r3, int r4) {
        this.A02.onMeasure(r3, r4);
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void onVisibilityChanged(View r3, int r4) {
        this.A02.onVisibilityChanged(r3, r4);
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void onWindowFocusChanged(boolean r3) {
        this.A02.onWindowFocusChanged(r3);
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void setLayoutParams(ViewGroup.LayoutParams r3) {
        this.A02.setLayoutParams(r3);
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void setMeasuredDimension(int r3, int r4) {
        this.A02.setMeasuredDimension(r3, r4);
    }
}
