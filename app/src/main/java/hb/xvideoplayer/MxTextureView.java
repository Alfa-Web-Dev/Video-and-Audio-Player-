package hb.xvideoplayer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.TextureView;

/* JADX INFO: loaded from: classes7.dex */
public class MxTextureView extends TextureView {
    protected static final boolean DEBUG = false;
    protected static final String TAG = "MxTextureView";
    protected boolean mHasUpdated;
    protected MeasureHelper mMeasureHelper;
    protected Point mVideoSize;

    public MxTextureView(Context r3) {
        this(r3, null);
    }

    private void init() {
        this.mVideoSize = new Point(0, 0);
    }

    @Override // android.view.TextureView
    public Bitmap getBitmap() {
        if (this.mHasUpdated == true) goto L5;
        return null;
    L5:
        return super.getBitmap();
    }

    @Override // android.view.View
    protected void onMeasure(int r4, int r5) {
        Point r3 = this.mVideoSize;
        int r6 = r3.x;
        int r7 = r3.y;
        this.mMeasureHelper.setVideoSize(r6, r7);
        this.mMeasureHelper.doMeasure(r4, r5);
        setMeasuredDimension(this.mMeasureHelper.getMeasuredWidth(), this.mMeasureHelper.getMeasuredHeight());
    }

    public void setAspectRatio(int r3) {
        MeasureHelper r4 = this.mMeasureHelper;
        if (r4 == null) goto L5;
        r4.setAspectRatio(r3);
    L5:
        requestLayout();
    }

    public void setHasUpdated() {
        this.mHasUpdated = true;
    }

    @Override // android.view.View
    public void setRotation(float r3) {
        if (r3 == getRotation()) goto L6;
        super.setRotation(r3);
        requestLayout();
        return;
    }

    public void setVideoSize(Point r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (this.mVideoSize.equals(r3) == true) goto L8;
        this.mVideoSize = r3;
        int r4 = r3.x;
        int r5 = r3.y;
        this.mMeasureHelper.setVideoSize(r4, r5);
        requestLayout();
        return;
    }

    public MxTextureView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.mMeasureHelper = new MeasureHelper(this);
        init();
    }

    @Override // android.view.TextureView
    public Bitmap getBitmap(int r3, int r4) {
        if (this.mHasUpdated == true) goto L5;
        return null;
    L5:
        return super.getBitmap(r3, r4);
    }

    @Override // android.view.TextureView
    public Bitmap getBitmap(Bitmap r3) {
        if (this.mHasUpdated == true) goto L5;
        return null;
    L5:
        return super.getBitmap(r3);
    }
}
