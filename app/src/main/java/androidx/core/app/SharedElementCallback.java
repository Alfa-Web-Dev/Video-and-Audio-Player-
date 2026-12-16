package androidx.core.app;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class SharedElementCallback {
    private static final String BUNDLE_SNAPSHOT_BITMAP = "sharedElement:snapshot:bitmap";
    private static final String BUNDLE_SNAPSHOT_IMAGE_MATRIX = "sharedElement:snapshot:imageMatrix";
    private static final String BUNDLE_SNAPSHOT_IMAGE_SCALETYPE = "sharedElement:snapshot:imageScaleType";
    private static final int MAX_IMAGE_SIZE = 1048576;
    private Matrix mTempMatrix;

    public interface OnSharedElementsReadyListener {
        void onSharedElementsReady();
    }

    public SharedElementCallback() {
    }

    private static Bitmap createDrawableBitmap(Drawable r9) {
        int r3 = r9.getIntrinsicWidth();
        int r4 = r9.getIntrinsicHeight();
        if (r3 <= 0) goto L14;
        if (r4 <= 0) goto L16;
        float r5 = Math.min(1.0f, 1048576.0f / (r3 * r4));
        if ((r9 instanceof BitmapDrawable) == true) goto L9;
    L12:
        int r6 = (int) (r3 * r5);
        int r7 = (int) (r4 * r5);
        Bitmap r8 = Bitmap.createBitmap(r6, r7, Bitmap.Config.ARGB_8888);
        Canvas r10 = new Canvas(r8);
        Rect r11 = r9.getBounds();
        int r12 = r11.left;
        int r13 = r11.top;
        int r14 = r11.right;
        int r15 = r11.bottom;
        r9.setBounds(0, 0, r6, r7);
        r9.draw(r10);
        r9.setBounds(r12, r13, r14, r15);
        return r8;
    L9:
        if (r5 != 1.0f) goto L12;
        return ((BitmapDrawable) r9).getBitmap();
    L16:
        return null;
    L14:
        return null;
    }

    public Parcelable onCaptureSharedElementSnapshot(View r5, Matrix r6, RectF r7) {
        if ((r5 instanceof ImageView) == false) goto L13;
        ImageView r3 = (ImageView) r5;
        Drawable r4 = r3.getDrawable();
        Drawable r8 = r3.getBackground();
        if (r4 == null) goto L13;
        if (r8 != null) goto L13;
        Bitmap r9 = createDrawableBitmap(r4);
        if (r9 == null) goto L13;
        Bundle r10 = new Bundle();
        r10.putParcelable(BUNDLE_SNAPSHOT_BITMAP, r9);
        r10.putString(BUNDLE_SNAPSHOT_IMAGE_SCALETYPE, r3.getScaleType().toString());
        if (r3.getScaleType() != ImageView.ScaleType.MATRIX) goto L12;
        float[] r11 = new float[9];
        r3.getImageMatrix().getValues(r11);
        r10.putFloatArray(BUNDLE_SNAPSHOT_IMAGE_MATRIX, r11);
    L12:
        return r10;
    L13:
        int r12 = Math.round(r7.width());
        int r13 = Math.round(r7.height());
        if (r12 <= 0) goto L21;
        if (r13 <= 0) goto L23;
        float r14 = Math.min(1.0f, 1048576.0f / (r12 * r13));
        int r15 = (int) (r12 * r14);
        int r16 = (int) (r13 * r14);
        if (this.mTempMatrix != null) goto L19;
        this.mTempMatrix = new Matrix();
    L19:
        this.mTempMatrix.set(r6);
        this.mTempMatrix.postTranslate(-r7.left, -r7.top);
        this.mTempMatrix.postScale(r14, r14);
        Bitmap r17 = Bitmap.createBitmap(r15, r16, Bitmap.Config.ARGB_8888);
        Canvas r18 = new Canvas(r17);
        r18.concat(this.mTempMatrix);
        r5.draw(r18);
        return r17;
    L23:
        return null;
    L21:
        return null;
    }

    public View onCreateSnapshotView(Context r3, Parcelable r4) {
        if ((r4 instanceof Bundle) == false) goto L12;
        Bundle r5 = (Bundle) r4;
        Bitmap r6 = (Bitmap) r5.getParcelable(BUNDLE_SNAPSHOT_BITMAP);
        if (r6 != null) goto L7;
        return null;
    L7:
        ImageView r7 = new ImageView(r3);
        r7.setImageBitmap(r6);
        r7.setScaleType(ImageView.ScaleType.valueOf(r5.getString(BUNDLE_SNAPSHOT_IMAGE_SCALETYPE)));
        if (r7.getScaleType() != ImageView.ScaleType.MATRIX) goto L10;
        float[] r8 = r5.getFloatArray(BUNDLE_SNAPSHOT_IMAGE_MATRIX);
        Matrix r9 = new Matrix();
        r9.setValues(r8);
        r7.setImageMatrix(r9);
    L10:
        return r7;
    L12:
        if ((r4 instanceof Bitmap) == false) goto L15;
        ImageView r10 = new ImageView(r3);
        r10.setImageBitmap((Bitmap) r4);
        return r10;
    L15:
        return null;
    }

    public void onMapSharedElements(List<String> r3, Map<String, View> r4) {
    }

    public void onRejectSharedElements(List<View> r3) {
    }

    public void onSharedElementEnd(List<String> r3, List<View> r4, List<View> r5) {
    }

    public void onSharedElementStart(List<String> r3, List<View> r4, List<View> r5) {
    }

    public void onSharedElementsArrived(List<String> r3, List<View> r4, OnSharedElementsReadyListener r5) {
        r5.onSharedElementsReady();
    }
}
