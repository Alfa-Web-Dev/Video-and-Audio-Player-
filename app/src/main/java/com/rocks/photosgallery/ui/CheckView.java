package com.rocks.photosgallery.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import com.rocks.photosgallery.R;

/* JADX INFO: loaded from: classes6.dex */
public class CheckView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f73090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f73091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f73093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f73094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextPaint f73095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f73096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Drawable f73097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f73098i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f73099j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f73100k;

    public CheckView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f73100k = true;
        a(r3);
    }

    private void a(Context r5) {
        this.f73098i = r5.getResources().getDisplayMetrics().density;
        Paint r3 = new Paint();
        this.f73093d = r3;
        r3.setAntiAlias(true);
        this.f73093d.setStyle(Paint.Style.STROKE);
        this.f73093d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.f73093d.setStrokeWidth(this.f73098i * 2.0f);
        TypedArray r4 = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.item_checkCircle_borderColor});
        int r6 = r4.getColor(0, ResourcesCompat.getColor(getResources(), com.rocks.themelibrary.R.color.nit_common_color, getContext().getTheme()));
        r4.recycle();
        this.f73093d.setColor(r6);
        this.f73097h = ResourcesCompat.getDrawable(r5.getResources(), com.rocks.themelibrary.R.drawable.ic_done1_white_24dp, r5.getTheme());
    }

    private void b() {
        if (this.f73094e != null) goto L6;
        Paint r3 = new Paint();
        this.f73094e = r3;
        r3.setAntiAlias(true);
        this.f73094e.setStyle(Paint.Style.FILL);
        TypedArray r4 = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.item_checkCircle_backgroundColor});
        int r5 = r4.getColor(0, ResourcesCompat.getColor(getResources(), com.rocks.themelibrary.R.color.nit_common_color, getContext().getTheme()));
        r4.recycle();
        this.f73094e.setColor(r5);
        return;
    }

    private void c() {
        if (this.f73096g != null) goto L6;
        Paint r3 = new Paint();
        this.f73096g = r3;
        r3.setAntiAlias(true);
        Paint r4 = this.f73096g;
        float r5 = this.f73098i;
        r4.setShader(new RadialGradient((r5 * 32.0f) / 2.0f, (32.0f * r5) / 2.0f, 15.5f * r5, new int[]{Color.parseColor("#00000000"), Color.parseColor("#0D000000"), Color.parseColor("#0D000000"), Color.parseColor("#00000000")}, new float[]{0.09677419f, 0.48387095f, 0.61290324f, 1.0f}, Shader.TileMode.CLAMP));
        return;
    }

    private void d() {
        if (this.f73095f != null) goto L6;
        TextPaint r3 = new TextPaint();
        this.f73095f = r3;
        r3.setAntiAlias(true);
        this.f73095f.setColor(-1);
        this.f73095f.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        this.f73095f.setTextSize(this.f73098i * 12.0f);
        return;
    }

    private Rect getCheckRect() {
        if (this.f73099j != null) goto L6;
        float r3 = this.f73098i;
        int r4 = (int) (((r3 * 32.0f) / 2.0f) - ((r3 * 16.0f) / 2.0f));
        float r5 = this.f73098i;
        float r6 = r4;
        this.f73099j = new Rect(r4, r4, (int) ((r5 * 32.0f) - r6), (int) ((r5 * 32.0f) - r6));
    L6:
        return this.f73099j;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r7) {
        super.onDraw(r7);
        c();
        float r3 = this.f73098i;
        r7.drawCircle((r3 * 32.0f) / 2.0f, (r3 * 32.0f) / 2.0f, r3 * 15.5f, this.f73096g);
        float r4 = this.f73098i;
        r7.drawCircle((r4 * 32.0f) / 2.0f, (r4 * 32.0f) / 2.0f, r4 * 8.5f, this.f73093d);
        if (this.f73090a == false) goto L8;
        if (this.f73092c == Integer.MIN_VALUE) goto L11;
        b();
        float r5 = this.f73098i;
        r7.drawCircle((r5 * 32.0f) / 2.0f, (32.0f * r5) / 2.0f, r5 * 8.0f, this.f73094e);
        d();
        String r6 = String.valueOf(this.f73092c);
        r7.drawText(r6, ((int) (r7.getWidth() - this.f73095f.measureText(r6))) / 2, ((int) ((r7.getHeight() - this.f73095f.descent()) - this.f73095f.ascent())) / 2, this.f73095f);
    L11:
        if (this.f73100k == false) goto L13;
        float r8 = 1.0f;
    L14:
        setAlpha(r8);
        return;
    L13:
        r8 = 0.5f;
        goto L14
    L8:
        if (this.f73091b == false) goto L11;
        b();
        float r9 = this.f73098i;
        r7.drawCircle((r9 * 32.0f) / 2.0f, (32.0f * r9) / 2.0f, r9 * 8.0f, this.f73094e);
        this.f73097h.setBounds(getCheckRect());
        this.f73097h.draw(r7);
        goto L11
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        int r5 = View.MeasureSpec.makeMeasureSpec((int) (this.f73098i * 32.0f), 1073741824);
        super.onMeasure(r5, r5);
    }

    public void setChecked(boolean r3) {
        if (this.f73090a == true) goto L7;
        this.f73091b = r3;
        invalidate();
        return;
    L7:
        throw new IllegalStateException("CheckView is countable, call setCheckedNum() instead.");
    }

    public void setCheckedNum(int r3) {
        if (this.f73090a == false) goto L13;
        if (r3 == Integer.MIN_VALUE) goto L10;
        if (r3 > 0) goto L10;
        throw new IllegalArgumentException("checked num can't be negative.");
    L10:
        this.f73092c = r3;
        invalidate();
        return;
    L13:
        throw new IllegalStateException("CheckView is not countable, call setChecked() instead.");
    }

    public void setCountable(boolean r3) {
        this.f73090a = r3;
    }

    @Override // android.view.View
    public void setEnabled(boolean r3) {
        if (this.f73100k == r3) goto L6;
        this.f73100k = r3;
        invalidate();
        return;
    }
}
