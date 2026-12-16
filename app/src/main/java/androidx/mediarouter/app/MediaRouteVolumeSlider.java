package androidx.mediarouter.app;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.widget.AppCompatSeekBar;

/* JADX INFO: loaded from: classes2.dex */
class MediaRouteVolumeSlider extends AppCompatSeekBar {
    private static final String TAG = "MediaRouteVolumeSlider";
    private int mBackgroundColor;
    private final float mDisabledAlpha;
    private boolean mHideThumb;
    private int mProgressAndThumbColor;
    private Drawable mThumb;

    public MediaRouteVolumeSlider(Context r3) {
        this(r3, null);
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        if (isEnabled() == false) goto L5;
        int r3 = 255;
    L6:
        Drawable r4 = this.mThumb;
        int r5 = this.mProgressAndThumbColor;
        PorterDuff.Mode r6 = PorterDuff.Mode.SRC_IN;
        r4.setColorFilter(r5, r6);
        this.mThumb.setAlpha(r3);
        Drawable r7 = getProgressDrawable();
        if ((r7 instanceof LayerDrawable) == false) goto L9;
        LayerDrawable r8 = (LayerDrawable) getProgressDrawable();
        Drawable r9 = r8.findDrawableByLayerId(R.id.progress);
        r8.findDrawableByLayerId(R.id.background).setColorFilter(this.mBackgroundColor, r6);
        r7 = r9;
    L9:
        r7.setColorFilter(this.mProgressAndThumbColor, r6);
        r7.setAlpha(r3);
        return;
    L5:
        r3 = (int) (this.mDisabledAlpha * 255.0f);
        goto L6
    }

    public void setColor(int r3) {
        setColor(r3, r3);
    }

    public void setHideThumb(boolean r3) {
        if (this.mHideThumb != r3) goto L5;
        return;
    L5:
        this.mHideThumb = r3;
        if (r3 == false) goto L8;
        Drawable r4 = null;
    L9:
        super.setThumb(r4);
        return;
    L8:
        r4 = this.mThumb;
        goto L9
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable r3) {
        this.mThumb = r3;
        if (this.mHideThumb == false) goto L5;
        r3 = null;
    L5:
        super.setThumb(r3);
    }

    public MediaRouteVolumeSlider(Context r3, AttributeSet r4) {
        this(r3, r4, androidx.appcompat.R.attr.seekBarStyle);
    }

    public void setColor(int r5, int r6) {
        if (this.mProgressAndThumbColor == r5) goto L9;
        if (Color.alpha(r5) == 255) goto L7;
        Log.e(TAG, "Volume slider progress and thumb color cannot be translucent: #" + Integer.toHexString(r5));
    L7:
        this.mProgressAndThumbColor = r5;
    L9:
        if (this.mBackgroundColor != r6) goto L11;
        return;
    L11:
        if (Color.alpha(r6) == 255) goto L13;
        Log.e(TAG, "Volume slider background color cannot be translucent: #" + Integer.toHexString(r6));
    L13:
        this.mBackgroundColor = r6;
    }

    public MediaRouteVolumeSlider(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mDisabledAlpha = MediaRouterThemeHelper.getDisabledAlpha(r3);
    }
}
