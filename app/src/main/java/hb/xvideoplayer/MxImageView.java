package hb.xvideoplayer;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes7.dex */
public class MxImageView extends ImageView {
    protected static final boolean DEBUG = false;
    protected static final String TAG = "MxImageView";
    protected Point mVideoSize;

    public MxImageView(Context r3) {
        this(r3, null);
    }

    protected void init() {
        this.mVideoSize = new Point(0, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r8, int r9) {
        int r3 = (int) getRotation();
        if (r3 != 90) goto L5;
    L6:
        r9 = r8;
        r8 = r9;
    L7:
        Point r4 = this.mVideoSize;
        int r5 = r4.x;
        int r6 = r4.y;
        int r7 = View.getDefaultSize(r5, r8);
        int r10 = View.getDefaultSize(r6, r9);
        if (r5 <= 0) goto L41;
        if (r6 <= 0) goto L41;
        int r11 = View.MeasureSpec.getMode(r8);
        int r12 = View.MeasureSpec.getSize(r8);
        int r13 = View.MeasureSpec.getMode(r9);
        int r14 = View.MeasureSpec.getSize(r9);
        if (r11 != 1073741824) goto L22;
        if (r13 != 1073741824) goto L22;
        int r15 = r5 * r14;
        int r16 = r12 * r6;
        if (r15 >= r16) goto L17;
        r7 = r15 / r6;
    L16:
        r10 = r14;
        goto L41
    L17:
        if (r15 <= r16) goto L20;
        r10 = r16 / r5;
    L19:
        r7 = r12;
        goto L41
    L20:
        r7 = r12;
    L22:
        if (r11 != 1073741824) goto L28;
        int r17 = (r12 * r6) / r5;
        if (r13 != Integer.MIN_VALUE) goto L27;
        if (r17 <= r14) goto L27;
        r7 = (r5 * r14) / r6;
    L27:
        r10 = r17;
        goto L19
    L28:
        if (r13 != 1073741824) goto L34;
        int r18 = (r14 * r5) / r6;
        if (r11 != Integer.MIN_VALUE) goto L33;
        if (r18 <= r12) goto L33;
        r10 = (r6 * r12) / r5;
    L33:
        r7 = r18;
        goto L16
    L34:
        if (r13 != Integer.MIN_VALUE) goto L37;
        if (r6 <= r14) goto L37;
        r18 = (r14 * r5) / r6;
    L38:
        if (r11 != Integer.MIN_VALUE) goto L33;
        if (r18 <= r12) goto L33;
        r10 = (r6 * r12) / r5;
    L37:
        r14 = r6;
        r18 = r5;
    L41:
        setMeasuredDimension(r7, r10);
        return;
    L5:
        if (r3 != 270) goto L7;
        goto L6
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
        requestLayout();
        return;
    }

    public MxImageView(Context r3, AttributeSet r4) {
        super(r3, r4);
        init();
    }
}
