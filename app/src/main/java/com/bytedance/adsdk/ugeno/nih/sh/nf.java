package com.bytedance.adsdk.ugeno.nih.sh;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class nf extends Drawable {
    private ColorStateList bb;
    private boolean cd;
    private final RectF dvi;
    private final Paint jdl;
    private final RectF lej;
    private Shader.TileMode mug;
    private final RectF nf;
    private final Matrix nih;
    private final int no;
    private Shader.TileMode oe;
    private final RectF qam;
    private final RectF qgq;
    private float qi;
    private float qz;
    private final boolean[] rmk;
    private final Bitmap sh;
    private ImageView.ScaleType vpf;
    private final int wc;
    private final Paint xi;
    private boolean xp;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.nih.sh.nf$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] qam = null;

        static {
            int[] r3 = new int[ImageView.ScaleType.values().length];
            qam = r3;
            r3[ImageView.ScaleType.CENTER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            qam[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            qam[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            qam[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            qam[ImageView.ScaleType.FIT_END.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            qam[ImageView.ScaleType.FIT_START.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            qam[ImageView.ScaleType.FIT_XY.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public nf(Bitmap r6) {
        this.qam = new RectF();
        this.nf = new RectF();
        RectF r3 = new RectF();
        this.lej = r3;
        this.qgq = new RectF();
        this.nih = new Matrix();
        this.dvi = new RectF();
        Shader.TileMode r4 = Shader.TileMode.CLAMP;
        this.oe = r4;
        this.mug = r4;
        this.cd = true;
        this.qi = 0.0f;
        this.rmk = new boolean[]{true, true, true, true};
        this.xp = false;
        this.qz = 0.0f;
        this.bb = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.vpf = ImageView.ScaleType.FIT_CENTER;
        this.sh = r6;
        int r5 = r6.getWidth();
        this.wc = r5;
        int r7 = r6.getHeight();
        this.no = r7;
        r3.set(0.0f, 0.0f, r5, r7);
        Paint r8 = new Paint();
        this.jdl = r8;
        r8.setStyle(Paint.Style.FILL);
        r8.setAntiAlias(true);
        Paint r9 = new Paint();
        this.xi = r9;
        r9.setStyle(Paint.Style.STROKE);
        r9.setAntiAlias(true);
        r9.setColor(this.bb.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        r9.setStrokeWidth(this.qz);
    }

    public static Bitmap nf(Drawable r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if ((r6 instanceof BitmapDrawable) == true) goto L8;
        int r3 = Math.max(r6.getIntrinsicWidth(), 2);
        int r4 = Math.max(r6.getIntrinsicHeight(), 2);
        Bitmap r5 = Bitmap.createBitmap(r3, r4, Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L12
        Canvas r7 = new Canvas(r5);     // Catch: Throwable -> L12
        r6.setBounds(0, 0, r7.getWidth(), r7.getHeight());     // Catch: Throwable -> L12
        r6.draw(r7);     // Catch: Throwable -> L12
        return r5;
    L12:
        Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
        return null;
    L8:
        return ((BitmapDrawable) r6).getBitmap();
    }

    public static nf qam(Bitmap r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return new nf(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        if (this.cd == false) goto L11;
        BitmapShader r3 = new BitmapShader(this.sh, this.oe, this.mug);
        Shader.TileMode r4 = this.oe;
        Shader.TileMode r6 = Shader.TileMode.CLAMP;
        if (r4 == r6) goto L7;
    L9:
        this.jdl.setShader(r3);
        this.cd = false;
        goto L11
    L7:
        if (this.mug != r6) goto L9;
        r3.setLocalMatrix(this.nih);
    L11:
        if (this.xp == false) goto L19;
        if (this.qz <= 0.0f) goto L16;
        r5.drawOval(this.nf, this.jdl);
        r5.drawOval(this.qgq, this.xi);
        return;
    L16:
        r5.drawOval(this.nf, this.jdl);
        return;
    L19:
        if (qam(this.rmk) == false) goto L26;
        float r7 = this.qi;
        if (this.qz <= 0.0f) goto L24;
        r5.drawRoundRect(this.nf, r7, r7, this.jdl);
        r5.drawRoundRect(this.qgq, r7, r7, this.xi);
        qam(r5);
        nf(r5);
        return;
    L24:
        r5.drawRoundRect(this.nf, r7, r7, this.jdl);
        qam(r5);
        return;
    L26:
        r5.drawRect(this.nf, this.jdl);
        if (this.qz <= 0.0f) goto L30;
        r5.drawRect(this.qgq, this.xi);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.jdl.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.jdl.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.no;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.wc;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.bb.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r3) {
        super.onBoundsChange(r3);
        this.qam.set(r3);
        qam();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r3) {
        int r4 = this.bb.getColorForState(r3, 0);
        if (this.xi.getColor() == r4) goto L7;
        this.xi.setColor(r4);
        return true;
    L7:
        return super.onStateChange(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        this.jdl.setAlpha(r3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.jdl.setColorFilter(r3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean r3) {
        this.jdl.setDither(r3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean r3) {
        this.jdl.setFilterBitmap(r3);
        invalidateSelf();
    }

    public static Drawable qam(Drawable r4) {
        if (r4 != null) goto L4;
    L20:
        Bitmap r3 = nf(r4);
        if (r3 != null) goto L23;
        return r4;
    L23:
        return new nf(r3);
    L4:
        if ((r4 instanceof nf) == false) goto L7;
        return r4;
    L7:
        if (Build.VERSION.SDK_INT < 28) goto L12;
        if (com.bumptech.glide.load.resource.drawable.a.a(r4) == false) goto L12;
        return r4;
    L12:
        if ((r4 instanceof LayerDrawable) == false) goto L20;
        Drawable.ConstantState r5 = r4.mutate().getConstantState();
        if (r5 == null) goto L16;
        r4 = r5.newDrawable();
    L16:
        LayerDrawable r6 = (LayerDrawable) r4;
        int r7 = r6.getNumberOfLayers();
        int r8 = 0;
    L17:
        if (r8 >= r7) goto L19;
        Drawable r9 = r6.getDrawable(r8);
        r6.setDrawableByLayerId(r6.getId(r8), qam(r9));
        r8 = r8 + 1;
        goto L17
    L19:
        return r6;
    }

    private void nf(Canvas r17) {
        if (nf(this.rmk) == false) goto L6;
        return;
    L6:
        if (this.qi == 0.0f) goto L25;
        RectF r3 = this.nf;
        float r4 = r3.left;
        float r6 = r3.top;
        float r5 = r3.width() + r4;
        float r13 = r6 + this.nf.height();
        float r14 = this.qi;
        float r15 = this.qz / 2.0f;
        if (this.rmk[0] == true) goto L11;
        float r8 = r6;
        r17.drawLine(r4 - r15, r6, r4 + r14, r8, this.xi);
        r17.drawLine(r4, r8 - r15, r4, r8 + r14, this.xi);
    L13:
        if (this.rmk[1] == true) goto L16;
        float r7 = r8;
        r17.drawLine((r5 - r14) - r15, r7, r5, r8, this.xi);
        r17.drawLine(r5, r7 - r15, r5, r7 + r14, this.xi);
        r5 = r5;
    L16:
        if (this.rmk[2] == true) goto L18;
        r17.drawLine((r5 - r14) - r15, r13, r5 + r15, r13, this.xi);
        float r10 = r5;
        float r9 = r5;
        r17.drawLine(r9, r13 - r14, r10, r13, this.xi);
        float r11 = r13;
    L20:
        if (this.rmk[3] == true) goto L23;
        float r12 = r11;
        r17.drawLine(r4 - r15, r11, r4 + r14, r12, this.xi);
        float r16 = r11;
        r17.drawLine(r4, r11 - r14, r4, r16, this.xi);
        return;
    L23:
        return;
    L18:
        r11 = r13;
        goto L20
    L11:
        r8 = r6;
        goto L13
    }

    private void qam() {
        int r3 = AnonymousClass1.qam[this.vpf.ordinal()];
        if (r3 != 1) goto L5;
        this.qgq.set(this.qam);
        RectF r4 = this.qgq;
        float r5 = this.qz;
        r4.inset(r5 / 2.0f, r5 / 2.0f);
        this.nih.reset();
        this.nih.setTranslate((int) (((this.qgq.width() - this.wc) * 0.5f) + 0.5f), (int) (((this.qgq.height() - this.no) * 0.5f) + 0.5f));
    L31:
        this.nf.set(this.qgq);
        this.cd = true;
        return;
    L5:
        if (r3 != 2) goto L7;
        this.qgq.set(this.qam);
        RectF r6 = this.qgq;
        float r7 = this.qz;
        r6.inset(r7 / 2.0f, r7 / 2.0f);
        this.nih.reset();
        float r8 = 0.0f;
        if ((this.wc * this.qgq.height()) <= (this.qgq.width() * this.no)) goto L28;
        float r9 = this.qgq.height() / this.no;
        float r10 = 0.0f;
        r8 = (this.qgq.width() - (this.wc * r9)) * 0.5f;
    L29:
        this.nih.setScale(r9, r9);
        Matrix r11 = this.nih;
        float r12 = this.qz;
        r11.postTranslate(((int) (r8 + 0.5f)) + (r12 / 2.0f), ((int) (r10 + 0.5f)) + (r12 / 2.0f));
        goto L31
    L28:
        r9 = this.qgq.width() / this.wc;
        r10 = (this.qgq.height() - (this.no * r9)) * 0.5f;
        goto L29
    L7:
        if (r3 != 3) goto L9;
        this.nih.reset();
        if (this.wc <= this.qam.width()) goto L21;
    L23:
        float r13 = Math.min(this.qam.width() / this.wc, this.qam.height() / this.no);
    L24:
        float r14 = (int) (((this.qam.width() - (this.wc * r13)) * 0.5f) + 0.5f);
        float r15 = (int) (((this.qam.height() - (this.no * r13)) * 0.5f) + 0.5f);
        this.nih.setScale(r13, r13);
        this.nih.postTranslate(r14, r15);
        this.qgq.set(this.lej);
        this.nih.mapRect(this.qgq);
        RectF r16 = this.qgq;
        float r17 = this.qz;
        r16.inset(r17 / 2.0f, r17 / 2.0f);
        this.nih.setRectToRect(this.lej, this.qgq, Matrix.ScaleToFit.FILL);
        goto L31
    L21:
        if (this.no > this.qam.height()) goto L23;
        r13 = 1.0f;
        goto L24
    L9:
        if (r3 != 5) goto L11;
        this.qgq.set(this.lej);
        this.nih.setRectToRect(this.lej, this.qam, Matrix.ScaleToFit.END);
        this.nih.mapRect(this.qgq);
        RectF r18 = this.qgq;
        float r19 = this.qz;
        r18.inset(r19 / 2.0f, r19 / 2.0f);
        this.nih.setRectToRect(this.lej, this.qgq, Matrix.ScaleToFit.FILL);
        goto L31
    L11:
        if (r3 != 6) goto L13;
        this.qgq.set(this.lej);
        this.nih.setRectToRect(this.lej, this.qam, Matrix.ScaleToFit.START);
        this.nih.mapRect(this.qgq);
        RectF r20 = this.qgq;
        float r21 = this.qz;
        r20.inset(r21 / 2.0f, r21 / 2.0f);
        this.nih.setRectToRect(this.lej, this.qgq, Matrix.ScaleToFit.FILL);
        goto L31
    L13:
        if (r3 == 7) goto L15;
        this.qgq.set(this.lej);
        this.nih.setRectToRect(this.lej, this.qam, Matrix.ScaleToFit.CENTER);
        this.nih.mapRect(this.qgq);
        RectF r22 = this.qgq;
        float r23 = this.qz;
        r22.inset(r23 / 2.0f, r23 / 2.0f);
        this.nih.setRectToRect(this.lej, this.qgq, Matrix.ScaleToFit.FILL);
        goto L31
    L15:
        this.qgq.set(this.qam);
        RectF r24 = this.qgq;
        float r25 = this.qz;
        r24.inset(r25 / 2.0f, r25 / 2.0f);
        this.nih.reset();
        this.nih.setRectToRect(this.lej, this.qgq, Matrix.ScaleToFit.FILL);
        goto L31
    }

    public nf nf(Shader.TileMode r3) {
        if (this.mug == r3) goto L5;
        this.mug = r3;
        this.cd = true;
        invalidateSelf();
    L5:
        return this;
    }

    private static boolean nf(boolean[] r4) {
        int r3 = r4.length;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L8;
        if (r4[r5] == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    private void qam(Canvas r9) {
        if (nf(this.rmk) == false) goto L6;
        return;
    L6:
        if (this.qi == 0.0f) goto L23;
        RectF r3 = this.nf;
        float r4 = r3.left;
        float r5 = r3.top;
        float r6 = r3.width() + r4;
        float r7 = this.nf.height() + r5;
        float r8 = this.qi;
        if (this.rmk[0] == true) goto L12;
        this.dvi.set(r4, r5, r4 + r8, r5 + r8);
        r9.drawRect(this.dvi, this.jdl);
    L12:
        if (this.rmk[1] == true) goto L15;
        this.dvi.set(r6 - r8, r5, r6, r8);
        r9.drawRect(this.dvi, this.jdl);
    L15:
        if (this.rmk[2] == true) goto L18;
        this.dvi.set(r6 - r8, r7 - r8, r6, r7);
        r9.drawRect(this.dvi, this.jdl);
    L18:
        if (this.rmk[3] == true) goto L21;
        this.dvi.set(r4, r7 - r8, r8 + r4, r7);
        r9.drawRect(this.dvi, this.jdl);
        return;
    L21:
        return;
    }

    public nf qam(float r5, float r6, float r7, float r8) {
        HashSet r3 = new HashSet(4);
        r3.add(Float.valueOf(r5));
        r3.add(Float.valueOf(r6));
        r3.add(Float.valueOf(r7));
        r3.add(Float.valueOf(r8));
        r3.remove(Float.valueOf(0.0f));
        boolean r4 = true;
        if (r3.size() > 1) goto L35;
        if (r3.isEmpty() == true) goto L15;
        float r9 = ((Float) r3.iterator().next()).floatValue();
        if (Float.isInfinite(r9) == true) goto L14;
        if (Float.isNaN(r9) == true) goto L14;
        if (r9 < 0.0f) goto L14;
        this.qi = r9;
    L16:
        boolean[] r10 = this.rmk;
        if (r5 <= 0.0f) goto L19;
        boolean r11 = true;
    L20:
        r10[0] = r11;
        if (r6 <= 0.0f) goto L23;
        boolean r12 = true;
    L24:
        r10[1] = r12;
        if (r7 <= 0.0f) goto L27;
        boolean r13 = true;
    L28:
        r10[2] = r13;
        if (r8 > 0.0f) goto L32;
        r4 = false;
    L32:
        r10[3] = r4;
        return this;
    L27:
        r13 = false;
        goto L28
    L23:
        r12 = false;
        goto L24
    L19:
        r11 = false;
    L14:
        throw new IllegalArgumentException("Invalid radius value: ".concat(String.valueOf(r9)));
    L15:
        this.qi = 0.0f;
        goto L16
    L35:
        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
    }

    public nf qam(float r3) {
        this.qz = r3;
        this.xi.setStrokeWidth(r3);
        return this;
    }

    public nf qam(ColorStateList r4) {
        if (r4 != null) goto L5;
        r4 = ColorStateList.valueOf(0);
    L5:
        this.bb = r4;
        this.xi.setColor(r4.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        return this;
    }

    public nf qam(boolean r3) {
        this.xp = r3;
        return this;
    }

    public nf qam(ImageView.ScaleType r3) {
        if (r3 != null) goto L5;
        r3 = ImageView.ScaleType.FIT_CENTER;
    L5:
        if (this.vpf == r3) goto L7;
        this.vpf = r3;
        qam();
    L7:
        return this;
    }

    public nf qam(Shader.TileMode r3) {
        if (this.oe == r3) goto L5;
        this.oe = r3;
        this.cd = true;
        invalidateSelf();
    L5:
        return this;
    }

    private static boolean qam(boolean[] r4) {
        int r3 = r4.length;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L9;
        if (r4[r5] == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }
}
