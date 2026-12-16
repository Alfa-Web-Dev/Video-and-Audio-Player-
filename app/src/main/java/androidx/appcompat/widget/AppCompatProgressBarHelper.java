package androidx.appcompat.widget;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.graphics.drawable.WrappedDrawable;

/* JADX INFO: loaded from: classes.dex */
class AppCompatProgressBarHelper {
    private static final int[] TINT_ATTRS = null;
    private Bitmap mSampleTile;
    private final ProgressBar mView;

    @RequiresApi(23)
    private static class Api23Impl {
        private Api23Impl() {
        }

        public static void transferLayerProperties(LayerDrawable r3, LayerDrawable r4, int r5) {
            r4.setLayerGravity(r5, r3.getLayerGravity(r5));
            r4.setLayerWidth(r5, r3.getLayerWidth(r5));
            r4.setLayerHeight(r5, r3.getLayerHeight(r5));
            r4.setLayerInsetLeft(r5, r3.getLayerInsetLeft(r5));
            r4.setLayerInsetRight(r5, r3.getLayerInsetRight(r5));
            r4.setLayerInsetTop(r5, r3.getLayerInsetTop(r5));
            r4.setLayerInsetBottom(r5, r3.getLayerInsetBottom(r5));
            r4.setLayerInsetStart(r5, r3.getLayerInsetStart(r5));
            r4.setLayerInsetEnd(r5, r3.getLayerInsetEnd(r5));
        }
    }

    static {
        TINT_ATTRS = new int[]{R.attr.indeterminateDrawable, R.attr.progressDrawable};
    }

    AppCompatProgressBarHelper(ProgressBar r3) {
        this.mView = r3;
    }

    private Shape getDrawableShape() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    private Drawable tileifyIndeterminate(Drawable r7) {
        if ((r7 instanceof AnimationDrawable) == false) goto L10;
        AnimationDrawable r8 = (AnimationDrawable) r7;
        int r3 = r8.getNumberOfFrames();
        AnimationDrawable r4 = new AnimationDrawable();
        r4.setOneShot(r8.isOneShot());
        int r5 = 0;
    L6:
        if (r5 >= r3) goto L8;
        Drawable r6 = tileify(r8.getFrame(r5), true);
        r6.setLevel(10000);
        r4.addFrame(r6, r8.getDuration(r5));
        r5 = r5 + 1;
        goto L6
    L8:
        r4.setLevel(10000);
        return r4;
    L10:
        return r7;
    }

    Bitmap getSampleTile() {
        return this.mSampleTile;
    }

    void loadFromAttributes(AttributeSet r4, int r5) {
        TintTypedArray r6 = TintTypedArray.obtainStyledAttributes(this.mView.getContext(), r4, TINT_ATTRS, r5, 0);
        Drawable r7 = r6.getDrawableIfKnown(0);
        if (r7 == null) goto L5;
        this.mView.setIndeterminateDrawable(tileifyIndeterminate(r7));
    L5:
        Drawable r8 = r6.getDrawableIfKnown(1);
        if (r8 == null) goto L8;
        this.mView.setProgressDrawable(tileify(r8, false));
    L8:
        r6.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @VisibleForTesting
    Drawable tileify(Drawable r8, boolean r9) {
        if ((r8 instanceof WrappedDrawable) == false) goto L9;
        WrappedDrawable r3 = (WrappedDrawable) r8;
        Drawable r4 = r3.getWrappedDrawable();
        if (r4 == null) goto L34;
        r3.setWrappedDrawable(tileify(r4, r9));
        return r8;
    L34:
        return r8;
    L9:
        if ((r8 instanceof LayerDrawable) == false) goto L25;
        LayerDrawable r10 = (LayerDrawable) r8;
        int r11 = r10.getNumberOfLayers();
        Drawable[] r5 = new Drawable[r11];
        int r6 = 0;
        int r7 = 0;
    L11:
        if (r7 >= r11) goto L20;
        int r12 = r10.getId(r7);
        Drawable r13 = r10.getDrawable(r7);
        if (r12 != 16908301) goto L15;
    L18:
        boolean r14 = true;
    L19:
        r5[r7] = tileify(r13, r14);
        r7 = r7 + 1;
        goto L11
    L15:
        if (r12 == 16908303) goto L18;
        r14 = false;
        goto L19
    L20:
        LayerDrawable r15 = new LayerDrawable(r5);
    L21:
        if (r6 >= r11) goto L23;
        r15.setId(r6, r10.getId(r6));
        Api23Impl.transferLayerProperties(r10, r15, r6);
        r6 = r6 + 1;
        goto L21
    L23:
        return r15;
    L25:
        if ((r8 instanceof BitmapDrawable) == false) goto L34;
        BitmapDrawable r16 = (BitmapDrawable) r8;
        Bitmap r17 = r16.getBitmap();
        if (this.mSampleTile != null) goto L29;
        this.mSampleTile = r17;
    L29:
        ShapeDrawable r18 = new ShapeDrawable(getDrawableShape());
        r18.getPaint().setShader(new BitmapShader(r17, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
        r18.getPaint().setColorFilter(r16.getPaint().getColorFilter());
        if (r9 == true) goto L32;
        return r18;
    L32:
        return new ClipDrawable(r18, 3, 1);
    }
}
