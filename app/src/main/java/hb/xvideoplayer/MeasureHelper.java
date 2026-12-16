package hb.xvideoplayer;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public final class MeasureHelper {
    private int mCurrentAspectRatio;
    private int mMeasuredHeight;
    private int mMeasuredWidth;
    private int mVideoHeight;
    private int mVideoRotationDegree;
    private int mVideoSarDen;
    private int mVideoSarNum;
    private int mVideoWidth;
    private WeakReference<View> mWeakView;

    public MeasureHelper(View r3) {
        this.mCurrentAspectRatio = 2;
        this.mWeakView = new WeakReference(r3);
    }

    public void doMeasure(int r11, int r12) {
        int r3 = this.mVideoRotationDegree;
        if (r3 == 90) goto L5;
        if (r3 == 270) goto L5;
    L6:
        int r4 = View.getDefaultSize(this.mVideoWidth, r11);
        int r5 = View.getDefaultSize(this.mVideoHeight, r12);
        if (this.mCurrentAspectRatio != 3) goto L10;
        r4 = View.MeasureSpec.getSize(r11);
        r5 = View.MeasureSpec.getSize(r12);
    L84:
        this.mMeasuredWidth = r4;
        this.mMeasuredHeight = r5;
        return;
    L10:
        if (this.mVideoWidth <= 0) goto L84;
        if (this.mVideoHeight <= 0) goto L84;
        int r6 = View.MeasureSpec.getMode(r11);
        int r13 = View.MeasureSpec.getSize(r11);
        int r7 = View.MeasureSpec.getMode(r12);
        int r14 = View.MeasureSpec.getSize(r12);
        if (r6 != 1073741824) goto L52;
        if (r7 != 1073741824) goto L52;
        float r8 = r13;
        float r9 = r14;
        float r10 = r8 / r9;
        int r15 = this.mCurrentAspectRatio;
        if (r15 == 4) goto L30;
        if (r15 == 5) goto L24;
        float r16 = this.mVideoWidth / this.mVideoHeight;
        int r17 = this.mVideoSarNum;
        if (r17 <= 0) goto L37;
        int r18 = this.mVideoSarDen;
        if (r18 <= 0) goto L37;
        r16 = (r16 * r17) / r18;
    L37:
        if (r16 <= r10) goto L39;
        boolean r19 = true;
    L40:
        if (r15 == 0) goto L50;
        if (r15 == 1) goto L47;
        if (r15 == 4) goto L50;
        if (r15 == 5) goto L50;
        if (r19 == false) goto L46;
        r13 = Math.min(this.mVideoWidth, r13);
        r14 = (int) (r13 / r16);
    L73:
        r4 = r13;
    L57:
        r5 = r14;
        goto L84
    L46:
        int r110 = Math.min(this.mVideoHeight, r14);
        r5 = r110;
        r4 = (int) (r110 * r16);
        goto L84
    L47:
        if (r19 == false) goto L49;
    L48:
        r13 = (int) (r9 * r16);
    L49:
        r14 = (int) (r8 / r16);
    L50:
        if (r19 == false) goto L48;
    L39:
        r19 = false;
        goto L40
    L24:
        int r20 = this.mVideoRotationDegree;
        if (r20 == 90) goto L29;
        if (r20 == 270) goto L29;
        r16 = 1.3333334f;
    L29:
        r16 = 0.75f;
        goto L37
    L30:
        int r21 = this.mVideoRotationDegree;
        if (r21 == 90) goto L35;
        if (r21 == 270) goto L35;
        r16 = 1.7777778f;
    L35:
        r16 = 0.5625f;
    L52:
        if (r6 != 1073741824) goto L63;
        if (r7 != 1073741824) goto L63;
        int r22 = this.mVideoWidth;
        int r23 = r22 * r14;
        int r24 = this.mVideoHeight;
        if (r23 >= (r13 * r24)) goto L59;
        r4 = (r22 * r14) / r24;
        goto L57
    L59:
        if ((r22 * r14) <= (r13 * r24)) goto L73;
        r5 = (r24 * r13) / r22;
    L61:
        r4 = r13;
    L63:
        if (r6 != 1073741824) goto L69;
        int r25 = (this.mVideoHeight * r13) / this.mVideoWidth;
        if (r7 != Integer.MIN_VALUE) goto L68;
        if (r25 > r14) goto L73;
    L68:
        r5 = r25;
        goto L61
    L69:
        if (r7 != 1073741824) goto L75;
        int r26 = (this.mVideoWidth * r14) / this.mVideoHeight;
        if (r6 != Integer.MIN_VALUE) goto L74;
        if (r26 > r13) goto L73;
    L74:
        r5 = r14;
        r4 = r26;
        goto L84
    L75:
        int r27 = this.mVideoWidth;
        int r28 = this.mVideoHeight;
        if (r7 != Integer.MIN_VALUE) goto L79;
        if (r28 <= r14) goto L79;
        int r29 = (r14 * r27) / r28;
    L80:
        if (r6 != Integer.MIN_VALUE) goto L83;
        if (r29 <= r13) goto L83;
        r5 = (r28 * r13) / r27;
    L83:
        r4 = r29;
    L79:
        r29 = r27;
        r14 = r28;
    L5:
        r12 = r11;
        r11 = r12;
        goto L6
    }

    public int getMeasuredHeight() {
        return this.mMeasuredHeight;
    }

    public int getMeasuredWidth() {
        return this.mMeasuredWidth;
    }

    public View getView() {
        WeakReference<View> r3 = this.mWeakView;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.get();
    }

    public void setAspectRatio(int r3) {
        this.mCurrentAspectRatio = r3;
    }

    public void setVideoRotation(int r3) {
        this.mVideoRotationDegree = r3;
    }

    public void setVideoSampleAspectRatio(int r3, int r4) {
        this.mVideoSarNum = r3;
        this.mVideoSarDen = r4;
    }

    public void setVideoSize(int r3, int r4) {
        this.mVideoWidth = r3;
        this.mVideoHeight = r4;
    }
}
