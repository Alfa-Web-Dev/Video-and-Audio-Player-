package me.zhanghai.android.materialprogressbar;

/* JADX INFO: loaded from: classes7.dex */
abstract class BaseProgressDrawable extends BasePaintDrawable implements IntrinsicPaddingDrawable {
    protected boolean mUseIntrinsicPadding;

    BaseProgressDrawable() {
        this.mUseIntrinsicPadding = true;
    }

    @Override // me.zhanghai.android.materialprogressbar.IntrinsicPaddingDrawable
    public boolean getUseIntrinsicPadding() {
        return this.mUseIntrinsicPadding;
    }

    @Override // me.zhanghai.android.materialprogressbar.IntrinsicPaddingDrawable
    public void setUseIntrinsicPadding(boolean r3) {
        if (this.mUseIntrinsicPadding == r3) goto L6;
        this.mUseIntrinsicPadding = r3;
        invalidateSelf();
        return;
    }
}
