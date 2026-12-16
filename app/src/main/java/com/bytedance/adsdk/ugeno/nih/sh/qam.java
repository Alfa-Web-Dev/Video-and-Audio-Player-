package com.bytedance.adsdk.ugeno.nih.sh;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.jdl;
import com.bytedance.adsdk.ugeno.qam.no;
import com.bytedance.adsdk.ugeno.qam.qgq;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends ImageView implements IAnimation, no {
    static final /* synthetic */ boolean nf = true;
    public static final Shader.TileMode qam = null;
    private static final ImageView.ScaleType[] sh = null;
    private float as;
    private Shader.TileMode bb;
    private boolean cd;
    private Drawable dvi;
    private boolean ev;
    private Paint gow;
    private Canvas hvj;
    private final float[] jdl;
    private qgq jgs;
    private float lej;
    private boolean mug;
    private boolean nih;
    private ColorStateList no;
    private boolean oe;
    private float qgq;
    private int qi;
    private Shader.TileMode qz;
    private int rmk;
    private Path sks;
    private final RectF ssv;
    private float szh;
    private jdl vpf;
    private Drawable wc;
    private float xb;
    private Bitmap xg;
    private ColorFilter xi;
    private ImageView.ScaleType xp;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.nih.sh.qam$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] qam = null;

        static {
            int[] r3 = new int[ImageView.ScaleType.values().length];
            qam = r3;
            r3[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            qam[ImageView.ScaleType.FIT_START.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            qam[ImageView.ScaleType.FIT_END.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            qam[ImageView.ScaleType.FIT_XY.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            qam[ImageView.ScaleType.CENTER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            qam[ImageView.ScaleType.CENTER_CROP.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            qam[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    static {
        qam = Shader.TileMode.CLAMP;
        sh = new ImageView.ScaleType[]{ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    }

    public qam(Context r3) {
        super(r3);
        this.jdl = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.no = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.qgq = 0.0f;
        this.xi = null;
        this.nih = false;
        this.oe = false;
        this.mug = false;
        this.cd = false;
        Shader.TileMode r4 = qam;
        this.qz = r4;
        this.bb = r4;
        this.ev = false;
        this.as = 50.0f;
        this.ssv = new RectF();
        this.jgs = new qgq(this);
    }

    private void lej() {
        qam(this.dvi, this.xp);
    }

    private Drawable nf() {
        Resources r3 = getResources();
        Drawable r4 = null;
        if (r3 != null) goto L5;
        return null;
    L5:
        int r5 = this.rmk;
        if (r5 == 0) goto L12;
        r4 = r3.getDrawable(r5);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        Log.w("RoundedImageView", "Unable to find resource: " + this.rmk, e);
        this.rmk = 0;
    L12:
        return nf.qam(r4);
    }

    private Drawable qam() {
        Resources r3 = getResources();
        Drawable r4 = null;
        if (r3 != null) goto L5;
        return null;
    L5:
        int r5 = this.qi;
        if (r5 == 0) goto L12;
        r4 = r3.getDrawable(r5);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        Log.w("RoundedImageView", "Unable to find resource: " + this.qi, e);
        this.qi = 0;
    L12:
        return nf.qam(r4);
    }

    private void sh() {
        Drawable r3 = this.dvi;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.nih == false) goto L11;
        Drawable r4 = r3.mutate();
        this.dvi = r4;
        if (this.oe == false) goto L12;
        r4.setColorFilter(this.xi);
        return;
    L12:
        return;
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas r3) {
        super.dispatchDraw(r3);
        jdl r4 = this.vpf;
        if (r4 == null) goto L6;
        r4.nf(r3);
        return;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public int getBorderColor() {
        return this.no.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.no;
    }

    public float getBorderRadius() {
        return this.jgs.qam();
    }

    public float getBorderWidth() {
        return this.qgq;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float[] r3 = this.jdl;
        int r4 = r3.length;
        float r5 = 0.0f;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r5 = Math.max(r3[r6], r5);
        r6 = r6 + 1;
        goto L3
    L5:
        return r5;
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation, com.bytedance.adsdk.ugeno.qam.no
    public float getRipple() {
        return this.lej;
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getRubIn() {
        return this.jgs.getRubIn();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.xp;
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getShine() {
        return this.jgs.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getStretch() {
        return this.jgs.getStretch();
    }

    public Shader.TileMode getTileModeX() {
        return this.qz;
    }

    public Shader.TileMode getTileModeY() {
        return this.bb;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        jdl r3 = this.vpf;
        if (r3 == null) goto L6;
        r3.no();
        return;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jdl r3 = this.vpf;
        if (r3 == null) goto L5;
        r3.qgq();
    L5:
        Canvas r4 = this.hvj;
        if (r4 == null) goto L8;
        r4.setBitmap(null);
    L8:
        Bitmap r5 = this.xg;
        if (r5 == null) goto L12;
        r5.recycle();
        this.hvj = null;
        return;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r4) {
        if (this.ev == false) goto L9;
        Canvas r3 = this.hvj;
        if (r3 == null) goto L9;
        if (this.xg == null) goto L9;
        super.onDraw(r3);
        this.hvj.drawPath(this.sks, this.gow);
        r4.drawBitmap(this.xg, 0.0f, 0.0f, null);
    L10:
        jdl r5 = this.vpf;
        if (r5 == null) goto L14;
        r5.qam(r4, this);
        this.vpf.qam(r4);
        return;
    L14:
        return;
    L9:
        super.onDraw(r4);
        goto L10
    }

    @Override // android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        jdl r8 = this.vpf;
        if (r8 == null) goto L5;
        r8.qam(r4, r5, r6, r7);
    L5:
        super.onLayout(r3, r4, r5, r6, r7);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r3, int r4) {
        jdl r5 = this.vpf;
        if (r5 == null) goto L6;
        int[] r6 = r5.qam(r3, r4);
        super.onMeasure(r6[0], r6[1]);
        return;
    L6:
        super.onMeasure(r3, r4);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        jdl r7 = this.vpf;
        if (r7 == null) goto L5;
        r7.nf(r3, r4, r5, r5);
    L5:
        if (r3 <= 0) goto L11;
        if (r4 > 0) goto L8;
        return;
    L8:
        if (this.ev == false) goto L13;
        this.xg = Bitmap.createBitmap(r3, r4, Bitmap.Config.ARGB_8888);
        this.hvj = new Canvas(this.xg);
        return;
    L13:
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r8) {
        if (this.ev == false) goto L28;
        this.vpf.no();
        float r3 = r8.getX();
        float r4 = r8.getY();
        int r9 = r8.getAction();
        if (r9 != 0) goto L7;
        this.sks.moveTo(r3, r4);
        this.szh = r3;
        this.xb = r4;
        HashMap r10 = new HashMap();
        r10.put("state", 1);
        this.vpf.qam("eraseState", r10);
    L25:
        postInvalidate();
        return true;
    L7:
        if (r9 == 1) goto L19;
        if (r9 != 2) goto L25;
        if (r3 <= 0.0f) goto L25;
        if (r3 >= getWidth()) goto L25;
        if (r4 <= 0.0f) goto L25;
        if (r4 >= getHeight()) goto L25;
        float r11 = this.szh;
        float r5 = this.xb;
        this.sks.quadTo(r11, r5, (r11 + r3) / 2.0f, (r5 + r4) / 2.0f);
        this.szh = r3;
        this.xb = r4;
        goto L25
    L19:
        this.sks.computeBounds(this.ssv, true);
        int r12 = (int) (((this.ssv.width() * this.ssv.height()) / (getWidth() * getHeight())) * 100.0f);
    L23:
        HashMap r6 = new HashMap();
        r6.put("state", 2);
        r6.put("percent", Integer.valueOf(r12));
        this.vpf.qam("eraseState", r6);
    L22:
        r12 = 0;
        goto L23
    L28:
        return super.onTouchEvent(r8);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r3) {
        super.onWindowFocusChanged(r3);
        jdl r4 = this.vpf;
        if (r4 == null) goto L6;
        r4.qam(r3);
        return;
    }

    @Override // android.view.View
    public void setBackground(Drawable r3) {
        setBackgroundDrawable(r3);
    }

    @Override // android.view.View
    public void setBackgroundColor(int r3) {
        ColorDrawable r4 = new ColorDrawable(r3);
        this.wc = r4;
        setBackgroundDrawable(r4);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable r3) {
        this.wc = r3;
        qam(true);
        super.setBackgroundDrawable(this.wc);
    }

    @Override // android.view.View
    public void setBackgroundResource(int r3) {
        if (this.rmk == r3) goto L6;
        this.rmk = r3;
        Drawable r4 = nf();
        this.wc = r4;
        setBackgroundDrawable(r4);
        return;
    }

    public void setBorderColor(int r3) {
        setBorderColor(ColorStateList.valueOf(r3));
    }

    public void setBorderRadius(float r3) {
        qgq r4 = this.jgs;
        if (r4 == null) goto L6;
        r4.qam(r3);
        return;
    }

    public void setBorderWidth(int r3) {
        setBorderWidth(getResources().getDimension(r3));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter r3) {
        if (this.xi == r3) goto L6;
        this.xi = r3;
        this.oe = true;
        this.nih = true;
        sh();
        invalidate();
        return;
    }

    public void setCornerRadius(float r3) {
        qam(r3, r3, r3, r3);
    }

    public void setCornerRadiusDimen(int r3) {
        float r4 = getResources().getDimension(r3);
        qam(r4, r4, r4, r4);
    }

    public void setEraseEnabled(boolean r5) {
        if (r5 == false) goto L5;
        this.sks = new Path();
        Paint r6 = new Paint();
        this.gow = r6;
        r6.setAntiAlias(true);
        this.gow.setDither(true);
        this.gow.setStyle(Paint.Style.STROKE);
        this.gow.setStrokeWidth(this.as * 2.0f);
        this.gow.setStrokeCap(Paint.Cap.ROUND);
        this.gow.setStrokeJoin(Paint.Join.ROUND);
        this.gow.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.gow.setColor(0);
        this.ev = true;
    L6:
        postInvalidate();
        return;
    L5:
        this.ev = false;
        goto L6
    }

    public void setEraseRadius(float r3) {
        this.as = r3;
        Paint r4 = this.gow;
        if (r4 == null) goto L6;
        r4.setStrokeWidth(r3 * 2.0f);
        return;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap r3) {
        this.qi = 0;
        this.dvi = nf.qam(r3);
        lej();
        super.setImageDrawable(this.dvi);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable r3) {
        this.qi = 0;
        this.dvi = nf.qam(r3);
        lej();
        super.setImageDrawable(r3);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int r3) {
        if (this.qi == r3) goto L6;
        this.qi = r3;
        this.dvi = qam();
        lej();
        super.setImageDrawable(this.dvi);
        return;
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri r3) {
        super.setImageURI(r3);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean r3) {
        this.mug = r3;
        lej();
        qam(false);
        invalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float r3) {
        this.lej = r3;
        qgq r4 = this.jgs;
        if (r4 == null) goto L5;
        r4.nf(r3);
    L5:
        postInvalidate();
    }

    public void setRubIn(float r3) {
        qgq r4 = this.jgs;
        if (r4 == null) goto L6;
        r4.jdl(r3);
        return;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType r3) {
        if (nf == true) goto L9;
        if (r3 != null) goto L9;
        throw new AssertionError();
    L9:
        if (this.xp == r3) goto L22;
        this.xp = r3;
        int r4 = AnonymousClass1.qam[r3.ordinal()];
        if (r4 != 1) goto L13;
    L19:
        super.setScaleType(r3);
    L20:
        lej();
        qam(false);
        invalidate();
        return;
    L13:
        if (r4 == 2) goto L19;
        if (r4 == 3) goto L19;
        if (r4 == 4) goto L19;
        super.setScaleType(ImageView.ScaleType.FIT_XY);
        goto L20
    }

    public void setShine(float r3) {
        qgq r4 = this.jgs;
        if (r4 == null) goto L6;
        r4.lej(r3);
        return;
    }

    public void setStretch(float r3) {
        qgq r4 = this.jgs;
        if (r4 == null) goto L6;
        r4.sh(r3);
        return;
    }

    public void setTileModeX(Shader.TileMode r3) {
        if (this.qz != r3) goto L5;
        return;
    L5:
        this.qz = r3;
        lej();
        qam(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode r3) {
        if (this.bb != r3) goto L5;
        return;
    L5:
        this.bb = r3;
        lej();
        qam(false);
        invalidate();
    }

    public void setBorderColor(ColorStateList r3) {
        if (this.no.equals(r3) == true) goto L13;
        if (r3 != null) goto L8;
        r3 = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
    L8:
        this.no = r3;
        lej();
        qam(false);
        if (this.qgq <= 0.0f) goto L12;
        invalidate();
        return;
    L12:
        return;
    }

    public void setBorderWidth(float r3) {
        if (this.qgq != r3) goto L5;
        return;
    L5:
        this.qgq = r3;
        lej();
        qam(false);
        invalidate();
    }

    private void qam(boolean r3) {
        if (this.cd == false) goto L8;
        if (r3 == false) goto L6;
        this.wc = nf.qam(this.wc);
    L6:
        qam(this.wc, ImageView.ScaleType.FIT_XY);
        return;
    }

    private void qam(Drawable r5, ImageView.ScaleType r6) {
        if (r5 == null) goto L18;
        int r3 = 0;
        if ((r5 instanceof nf) == false) goto L12;
        nf r7 = (nf) r5;
        r7.qam(r6).qam(this.qgq).qam(this.no).qam(this.mug).qam(this.qz).nf(this.bb);
        float[] r8 = this.jdl;
        if (r8 == null) goto L9;
        r7.qam(r8[0], r8[1], r8[2], r8[3]);
    L9:
        sh();
        return;
    L12:
        if ((r5 instanceof LayerDrawable) == false) goto L16;
        LayerDrawable r9 = (LayerDrawable) r5;
        int r4 = r9.getNumberOfLayers();
    L14:
        if (r3 >= r4) goto L19;
        qam(r9.getDrawable(r3), r6);
        r3 = r3 + 1;
        goto L14
    L19:
        return;
    L16:
        return;
    }

    public void qam(float r7, float r8, float r9, float r10) {
        float[] r3 = this.jdl;
        if (r3[0] == r7) goto L5;
    L11:
        r3[0] = r7;
        r3[1] = r8;
        r3[3] = r9;
        r3[2] = r10;
        lej();
        qam(false);
        invalidate();
        return;
    L5:
        if (r3[1] != r8) goto L11;
        if (r3[2] != r10) goto L11;
        if (r3[3] != r9) goto L11;
    }

    public void qam(jdl r3) {
        this.vpf = r3;
    }
}
