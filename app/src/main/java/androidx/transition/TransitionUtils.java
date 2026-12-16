package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TypeEvaluator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
class TransitionUtils {
    private static final boolean HAS_PICTURE_BITMAP = false;
    private static final int MAX_IMAGE_SIZE = 1048576;

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        @DoNotInline
        static Bitmap createBitmap(Picture r3) {
            return Bitmap.createBitmap(r3);
        }
    }

    static class MatrixEvaluator implements TypeEvaluator<Matrix> {
        final float[] mTempEndValues;
        final Matrix mTempMatrix;
        final float[] mTempStartValues;

        MatrixEvaluator() {
            this.mTempStartValues = new float[9];
            this.mTempEndValues = new float[9];
            this.mTempMatrix = new Matrix();
        }

        @Override // android.animation.TypeEvaluator
        public /* bridge */ /* synthetic */ Matrix evaluate(float r3, Matrix r4, Matrix r5) {
            return evaluate2(r3, r4, r5);
        }

        /* JADX INFO: renamed from: evaluate, reason: avoid collision after fix types in other method */
        public Matrix evaluate2(float r3, Matrix r4, Matrix r5) {
            r4.getValues(this.mTempStartValues);
            r5.getValues(this.mTempEndValues);
            int r6 = 0;
        L4:
            if (r6 >= 9) goto L6;
            float[] r7 = this.mTempEndValues;
            float r8 = r7[r6];
            float r9 = this.mTempStartValues[r6];
            r7[r6] = r9 + ((r8 - r9) * r3);
            r6 = r6 + 1;
            goto L4
        L6:
            this.mTempMatrix.setValues(this.mTempEndValues);
            return this.mTempMatrix;
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        boolean r3 = true;
    L6:
        HAS_PICTURE_BITMAP = r3;
        return;
    L5:
        r3 = false;
        goto L6
    }

    private TransitionUtils() {
    }

    static View copyViewImage(ViewGroup r7, View r8, View r9) {
        Matrix r3 = new Matrix();
        r3.setTranslate(-r9.getScrollX(), -r9.getScrollY());
        ViewUtils.transformMatrixToGlobal(r8, r3);
        ViewUtils.transformMatrixToLocal(r7, r3);
        RectF r10 = new RectF(0.0f, 0.0f, r8.getWidth(), r8.getHeight());
        r3.mapRect(r10);
        int r4 = Math.round(r10.left);
        int r5 = Math.round(r10.top);
        int r6 = Math.round(r10.right);
        int r11 = Math.round(r10.bottom);
        ImageView r12 = new ImageView(r8.getContext());
        r12.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Bitmap r13 = createViewBitmap(r8, r3, r10, r7);
        if (r13 == null) goto L5;
        r12.setImageBitmap(r13);
    L5:
        r12.measure(View.MeasureSpec.makeMeasureSpec(r6 - r4, 1073741824), View.MeasureSpec.makeMeasureSpec(r11 - r5, 1073741824));
        r12.layout(r4, r5, r6, r11);
        return r12;
    }

    private static Bitmap createViewBitmap(View r7, Matrix r8, RectF r9, ViewGroup r10) {
        boolean r3 = r7.isAttachedToWindow();
        if (r10 != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        Bitmap r5 = null;
        if (r3 == true) goto L13;
        if (r4 == true) goto L12;
        return null;
    L12:
        ViewGroup r6 = (ViewGroup) r7.getParent();
        int r11 = r6.indexOfChild(r7);
        r10.getOverlay().add(r7);
    L14:
        int r12 = Math.round(r9.width());
        int r13 = Math.round(r9.height());
        if (r12 <= 0) goto L21;
        if (r13 <= 0) goto L21;
        float r14 = Math.min(1.0f, 1048576.0f / (r12 * r13));
        int r15 = Math.round(r12 * r14);
        int r16 = Math.round(r13 * r14);
        r8.postTranslate(-r9.left, -r9.top);
        r8.postScale(r14, r14);
        if (HAS_PICTURE_BITMAP == false) goto L20;
        Picture r17 = new Picture();
        Canvas r18 = r17.beginRecording(r15, r16);
        r18.concat(r8);
        r7.draw(r18);
        r17.endRecording();
        r5 = Api28Impl.createBitmap(r17);
        goto L21
    L20:
        r5 = Bitmap.createBitmap(r15, r16, Bitmap.Config.ARGB_8888);
        Canvas r19 = new Canvas(r5);
        r19.concat(r8);
        r7.draw(r19);
    L21:
        if (r3 == true) goto L23;
        r10.getOverlay().remove(r7);
        r6.addView(r7, r11);
    L23:
        return r5;
    L13:
        r11 = 0;
        r6 = null;
        goto L14
    L5:
        if (r10.isAttachedToWindow() == false) goto L7;
        r4 = true;
        goto L8
    }

    static Animator mergeAnimators(Animator r3, Animator r4) {
        if (r3 != null) goto L4;
        return r4;
    L4:
        if (r4 != null) goto L6;
        return r3;
    L6:
        AnimatorSet r5 = new AnimatorSet();
        r5.playTogether(new Animator[]{r3, r4});
        return r5;
    }
}
