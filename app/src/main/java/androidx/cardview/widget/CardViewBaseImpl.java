package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
class CardViewBaseImpl implements CardViewImpl {
    final RectF mCornerRect;

    CardViewBaseImpl() {
        this.mCornerRect = new RectF();
    }

    private RoundRectDrawableWithShadow createBackground(Context r7, ColorStateList r8, float r9, float r10, float r11) {
        return new RoundRectDrawableWithShadow(r7.getResources(), r8, r9, r10, r11);
    }

    private RoundRectDrawableWithShadow getShadowBackground(CardViewDelegate r3) {
        return (RoundRectDrawableWithShadow) r3.getCardBackground();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public ColorStateList getBackgroundColor(CardViewDelegate r3) {
        return getShadowBackground(r3).getColor();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float getElevation(CardViewDelegate r3) {
        return getShadowBackground(r3).getShadowSize();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float getMaxElevation(CardViewDelegate r3) {
        return getShadowBackground(r3).getMaxShadowSize();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float getMinHeight(CardViewDelegate r3) {
        return getShadowBackground(r3).getMinHeight();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float getMinWidth(CardViewDelegate r3) {
        return getShadowBackground(r3).getMinWidth();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public float getRadius(CardViewDelegate r3) {
        return getShadowBackground(r3).getCornerRadius();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void initStatic() {
        RoundRectDrawableWithShadow.sRoundRectHelper = new AnonymousClass1(this);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void initialize(CardViewDelegate r7, Context r8, ColorStateList r9, float r10, float r11, float r12) {
        RoundRectDrawableWithShadow r13 = createBackground(r8, r9, r10, r11, r12);
        r13.setAddPaddingForCorners(r7.getPreventCornerOverlap());
        r7.setCardBackground(r13);
        updatePadding(r7);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void onCompatPaddingChanged(CardViewDelegate r3) {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void onPreventCornerOverlapChanged(CardViewDelegate r3) {
        getShadowBackground(r3).setAddPaddingForCorners(r3.getPreventCornerOverlap());
        updatePadding(r3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void setBackgroundColor(CardViewDelegate r3, @Nullable ColorStateList r4) {
        getShadowBackground(r3).setColor(r4);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void setElevation(CardViewDelegate r3, float r4) {
        getShadowBackground(r3).setShadowSize(r4);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void setMaxElevation(CardViewDelegate r3, float r4) {
        getShadowBackground(r3).setMaxShadowSize(r4);
        updatePadding(r3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void setRadius(CardViewDelegate r3, float r4) {
        getShadowBackground(r3).setCornerRadius(r4);
        updatePadding(r3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    public void updatePadding(CardViewDelegate r5) {
        Rect r3 = new Rect();
        getShadowBackground(r5).getMaxShadowAndCornerPadding(r3);
        r5.setMinWidthHeightInternal((int) Math.ceil(getMinWidth(r5)), (int) Math.ceil(getMinHeight(r5)));
        r5.setShadowPadding(r3.left, r3.top, r3.right, r3.bottom);
    }
}
