package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
class CardViewApi21Impl implements CardViewImpl {
    CardViewApi21Impl() {
    }

    private RoundRectDrawable getCardBackground(CardViewDelegate r3) {
        return (RoundRectDrawable) r3.getCardBackground();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public ColorStateList getBackgroundColor(CardViewDelegate r3) {
        return getCardBackground(r3).getColor();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float getElevation(CardViewDelegate r3) {
        return r3.getCardView().getElevation();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float getMaxElevation(CardViewDelegate r3) {
        return getCardBackground(r3).getPadding();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float getMinHeight(CardViewDelegate r3) {
        return getRadius(r3) * 2.0f;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float getMinWidth(CardViewDelegate r3) {
        return getRadius(r3) * 2.0f;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float getRadius(CardViewDelegate r3) {
        return getCardBackground(r3).getRadius();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void initStatic() {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void initialize(CardViewDelegate r3, Context r4, ColorStateList r5, float r6, float r7, float r8) {
        r3.setCardBackground(new RoundRectDrawable(r5, r6));
        View r9 = r3.getCardView();
        r9.setClipToOutline(true);
        r9.setElevation(r7);
        setMaxElevation(r3, r8);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void onCompatPaddingChanged(CardViewDelegate r3) {
        setMaxElevation(r3, getMaxElevation(r3));
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void onPreventCornerOverlapChanged(CardViewDelegate r3) {
        setMaxElevation(r3, getMaxElevation(r3));
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void setBackgroundColor(CardViewDelegate r3, @Nullable ColorStateList r4) {
        getCardBackground(r3).setColor(r4);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void setElevation(CardViewDelegate r3, float r4) {
        r3.getCardView().setElevation(r4);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void setMaxElevation(CardViewDelegate r4, float r5) {
        getCardBackground(r4).setPadding(r5, r4.getUseCompatPadding(), r4.getPreventCornerOverlap());
        updatePadding(r4);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void setRadius(CardViewDelegate r3, float r4) {
        getCardBackground(r3).setRadius(r4);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void updatePadding(CardViewDelegate r5) {
        if (r5.getUseCompatPadding() == true) goto L6;
        r5.setShadowPadding(0, 0, 0, 0);
        return;
    L6:
        float r3 = getMaxElevation(r5);
        float r4 = getRadius(r5);
        int r6 = (int) Math.ceil(RoundRectDrawableWithShadow.calculateHorizontalPadding(r3, r4, r5.getPreventCornerOverlap()));
        int r7 = (int) Math.ceil(RoundRectDrawableWithShadow.calculateVerticalPadding(r3, r4, r5.getPreventCornerOverlap()));
        r5.setShadowPadding(r6, r7, r6, r7);
    }
}
