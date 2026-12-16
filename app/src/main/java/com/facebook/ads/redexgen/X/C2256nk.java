package com.facebook.ads.redexgen.X;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.internal.api.NativeAdViewAttributesApi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2256nk implements NativeAdViewAttributesApi {
    public static final int A07 = 0;
    public static final int A08 = 0;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Typeface A06;

    static {
        A08 = (int) (AbstractC2388px.A02 * 4.0f);
        A07 = (int) (AbstractC2388px.A02 * 1.0f);
    }

    public C2256nk() {
        this.A06 = Typeface.create(Typeface.SANS_SERIF, 0);
        this.A00 = -1;
        this.A04 = -14868183;
        this.A05 = -10393744;
        this.A01 = -1;
        this.A03 = -12420889;
        this.A02 = this.A03;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final int A02() {
        return this.A02;
    }

    public final int A03() {
        return this.A03;
    }

    public final int A04(float r4) {
        int r3 = (this.A01 & ViewCompat.MEASURED_STATE_MASK) | ((~this.A01) & ViewCompat.MEASURED_SIZE_MASK);
        int textColor = this.A01;
        return AbstractC1843gx.A05(r3, textColor, r4);
    }

    public final void A05(TextView r9) {
        r9.setTextSize(2, 14.0f);
        r9.setTypeface(this.A06, 1);
        r9.setGravity(17);
        GradientDrawable r7 = new GradientDrawable();
        r7.setColor(this.A01);
        r7.setCornerRadius(A08);
        r7.setStroke(A07, this.A02);
        GradientDrawable r3 = new GradientDrawable();
        r3.setColor(this.A03);
        r3.setCornerRadius(A08);
        r3.setStroke(A07, this.A02);
        StateListDrawable r4 = new StateListDrawable();
        r4.addState(new int[]{R.attr.state_pressed}, r3);
        r4.addState(new int[0], r7);
        AbstractC2428qc.A0W(r9, r4);
        r9.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{this.A01, this.A03}));
    }

    public final void A06(TextView r3) {
        r3.setTextColor(this.A05);
        r3.setTextSize(14.0f);
        r3.setTypeface(this.A06);
        r3.setEllipsize(TextUtils.TruncateAt.END);
    }

    public final void A07(TextView r3) {
        r3.setTextColor(this.A04);
        r3.setTextSize(16.0f);
        r3.setTypeface(this.A06, 1);
        r3.setEllipsize(TextUtils.TruncateAt.END);
    }

    public final void A08(TextView r3) {
        r3.setTextColor(this.A04);
        r3.setTextSize(16.0f);
        r3.setTypeface(this.A06, 1);
        r3.setEllipsize(TextUtils.TruncateAt.END);
    }

    public final void A09(AdOptionsView r3, int r4) {
        r3.setIconColor(this.A04);
        r3.setIconSizeDp(r4);
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setBackgroundColor(int r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setCTABackgroundColor(int r3) {
        this.A01 = r3;
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setCTABorderColor(int r3) {
        this.A02 = r3;
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setCTATextColor(int r3) {
        this.A03 = r3;
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setPrimaryTextColor(int r3) {
        this.A04 = r3;
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setSecondaryTextColor(int r3) {
        this.A05 = r3;
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setTypeface(Typeface r3) {
        this.A06 = r3;
    }
}
