package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {
    private static final int[] COLOR_BACKGROUND_ATTR = null;
    private static final CardViewImpl IMPL = null;
    private final CardViewDelegate mCardViewDelegate;
    private boolean mCompatPadding;
    final Rect mContentPadding;
    private boolean mPreventCornerOverlap;
    final Rect mShadowBounds;
    int mUserSetMinHeight;
    int mUserSetMinWidth;

    static {
        COLOR_BACKGROUND_ATTR = new int[]{R.attr.colorBackground};
        CardViewApi21Impl r3 = new CardViewApi21Impl();
        IMPL = r3;
        r3.initStatic();
    }

    public CardView(@NonNull Context r3) {
        this(r3, null);
    }

    static /* synthetic */ void access$001(CardView r3, int r4, int r5, int r6, int r7) {
        super.setPadding(r4, r5, r6, r7);
    }

    static /* synthetic */ void access$101(CardView r3, int r4) {
        super.setMinimumWidth(r4);
    }

    static /* synthetic */ void access$201(CardView r3, int r4) {
        super.setMinimumHeight(r4);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return IMPL.getBackgroundColor(this.mCardViewDelegate);
    }

    public float getCardElevation() {
        return IMPL.getElevation(this.mCardViewDelegate);
    }

    @Px
    public int getContentPaddingBottom() {
        return this.mContentPadding.bottom;
    }

    @Px
    public int getContentPaddingLeft() {
        return this.mContentPadding.left;
    }

    @Px
    public int getContentPaddingRight() {
        return this.mContentPadding.right;
    }

    @Px
    public int getContentPaddingTop() {
        return this.mContentPadding.top;
    }

    public float getMaxCardElevation() {
        return IMPL.getMaxElevation(this.mCardViewDelegate);
    }

    public boolean getPreventCornerOverlap() {
        return this.mPreventCornerOverlap;
    }

    public float getRadius() {
        return IMPL.getRadius(this.mCardViewDelegate);
    }

    public boolean getUseCompatPadding() {
        return this.mCompatPadding;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r7, int r8) {
        CardViewImpl r3 = IMPL;
        if ((r3 instanceof CardViewApi21Impl) == true) goto L16;
        int r4 = View.MeasureSpec.getMode(r7);
        if (r4 == Integer.MIN_VALUE) goto L8;
        if (r4 == 1073741824) goto L8;
    L9:
        int r5 = View.MeasureSpec.getMode(r8);
        if (r5 == Integer.MIN_VALUE) goto L13;
        if (r5 == 1073741824) goto L13;
    L14:
        super.onMeasure(r7, r8);
        return;
    L13:
        r8 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r3.getMinHeight(this.mCardViewDelegate)), View.MeasureSpec.getSize(r8)), r5);
    L8:
        r7 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r3.getMinWidth(this.mCardViewDelegate)), View.MeasureSpec.getSize(r7)), r4);
        goto L9
    L16:
        super.onMeasure(r7, r8);
    }

    public void setCardBackgroundColor(@ColorInt int r3) {
        IMPL.setBackgroundColor(this.mCardViewDelegate, ColorStateList.valueOf(r3));
    }

    public void setCardElevation(float r3) {
        IMPL.setElevation(this.mCardViewDelegate, r3);
    }

    public void setContentPadding(@Px int r3, @Px int r4, @Px int r5, @Px int r6) {
        this.mContentPadding.set(r3, r4, r5, r6);
        IMPL.updatePadding(this.mCardViewDelegate);
    }

    public void setMaxCardElevation(float r3) {
        IMPL.setMaxElevation(this.mCardViewDelegate, r3);
    }

    @Override // android.view.View
    public void setMinimumHeight(int r3) {
        this.mUserSetMinHeight = r3;
        super.setMinimumHeight(r3);
    }

    @Override // android.view.View
    public void setMinimumWidth(int r3) {
        this.mUserSetMinWidth = r3;
        super.setMinimumWidth(r3);
    }

    @Override // android.view.View
    public void setPadding(int r3, int r4, int r5, int r6) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int r3, int r4, int r5, int r6) {
    }

    public void setPreventCornerOverlap(boolean r3) {
        if (r3 == this.mPreventCornerOverlap) goto L6;
        this.mPreventCornerOverlap = r3;
        IMPL.onPreventCornerOverlapChanged(this.mCardViewDelegate);
        return;
    }

    public void setRadius(float r3) {
        IMPL.setRadius(this.mCardViewDelegate, r3);
    }

    public void setUseCompatPadding(boolean r3) {
        if (this.mCompatPadding == r3) goto L6;
        this.mCompatPadding = r3;
        IMPL.onCompatPaddingChanged(this.mCardViewDelegate);
        return;
    }

    public CardView(@NonNull Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, androidx.cardview.R.attr.cardViewStyle);
    }

    public void setCardBackgroundColor(@Nullable ColorStateList r3) {
        IMPL.setBackgroundColor(this.mCardViewDelegate, r3);
    }

    public CardView(@NonNull Context r10, @Nullable AttributeSet r11, int r12) {
        super(r10, r11, r12);
        Rect r3 = new Rect();
        this.mContentPadding = r3;
        this.mShadowBounds = new Rect();
        CardViewDelegate r4 = new AnonymousClass1(this);
        this.mCardViewDelegate = r4;
        TypedArray r13 = r10.obtainStyledAttributes(r11, androidx.cardview.R.styleable.CardView, r12, androidx.cardview.R.style.CardView);
        if (r13.hasValue(androidx.cardview.R.styleable.CardView_cardBackgroundColor) == false) goto L6;
        ColorStateList r14 = r13.getColorStateList(androidx.cardview.R.styleable.CardView_cardBackgroundColor);
    L5:
        ColorStateList r5 = r14;
        float r6 = r13.getDimension(androidx.cardview.R.styleable.CardView_cardCornerRadius, 0.0f);
        float r7 = r13.getDimension(androidx.cardview.R.styleable.CardView_cardElevation, 0.0f);
        float r15 = r13.getDimension(androidx.cardview.R.styleable.CardView_cardMaxElevation, 0.0f);
        this.mCompatPadding = r13.getBoolean(androidx.cardview.R.styleable.CardView_cardUseCompatPadding, false);
        this.mPreventCornerOverlap = r13.getBoolean(androidx.cardview.R.styleable.CardView_cardPreventCornerOverlap, true);
        int r8 = r13.getDimensionPixelSize(androidx.cardview.R.styleable.CardView_contentPadding, 0);
        r3.left = r13.getDimensionPixelSize(androidx.cardview.R.styleable.CardView_contentPaddingLeft, r8);
        r3.top = r13.getDimensionPixelSize(androidx.cardview.R.styleable.CardView_contentPaddingTop, r8);
        r3.right = r13.getDimensionPixelSize(androidx.cardview.R.styleable.CardView_contentPaddingRight, r8);
        r3.bottom = r13.getDimensionPixelSize(androidx.cardview.R.styleable.CardView_contentPaddingBottom, r8);
        if (r7 <= r15) goto L14;
        float r9 = r7;
    L15:
        this.mUserSetMinWidth = r13.getDimensionPixelSize(androidx.cardview.R.styleable.CardView_android_minWidth, 0);
        this.mUserSetMinHeight = r13.getDimensionPixelSize(androidx.cardview.R.styleable.CardView_android_minHeight, 0);
        r13.recycle();
        IMPL.initialize(r4, r10, r5, r6, r7, r9);
        return;
    L14:
        r9 = r15;
        goto L15
    L6:
        TypedArray r16 = getContext().obtainStyledAttributes(COLOR_BACKGROUND_ATTR);
        int r17 = r16.getColor(0, 0);
        r16.recycle();
        float[] r18 = new float[3];
        Color.colorToHSV(r17, r18);
        if (r18[2] <= 0.5f) goto L9;
        int r19 = getResources().getColor(androidx.cardview.R.color.cardview_light_background);
    L10:
        r14 = ColorStateList.valueOf(r19);
        goto L5
    L9:
        r19 = getResources().getColor(androidx.cardview.R.color.cardview_dark_background);
        goto L10
    }
}
