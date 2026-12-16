package com.rocks.themelibrary.ui;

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
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes6.dex */
public class CheckView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f76634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f76635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f76636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f76637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f76638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextPaint f76639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f76640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Drawable f76641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f76642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f76643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f76644k;

    public CheckView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f76644k = true;
        a(r3);
    }

    private void a(Context r5) {
        this.f76642i = r5.getResources().getDisplayMetrics().density;
        Paint r3 = new Paint();
        this.f76637d = r3;
        r3.setAntiAlias(true);
        this.f76637d.setStyle(Paint.Style.STROKE);
        this.f76637d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.f76637d.setStrokeWidth(this.f76642i * 1.4f);
        TypedArray r4 = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.item_checkCircle_borderColor});
        int r6 = r4.getColor(0, ResourcesCompat.getColor(getResources(), R.color.nit_common_color, getContext().getTheme()));
        r4.recycle();
        this.f76637d.setColor(r6);
        this.f76641h = ResourcesCompat.getDrawable(r5.getResources(), R.drawable.ic_done_white_18dp, r5.getTheme());
    }

    private void b() {
        if (this.f76638e != null) goto L6;
        Paint r3 = new Paint();
        this.f76638e = r3;
        r3.setAntiAlias(true);
        this.f76638e.setStyle(Paint.Style.FILL);
        TypedArray r4 = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.item_checkCircle_backgroundColor});
        int r5 = r4.getColor(0, ResourcesCompat.getColor(getResources(), R.color.nit_common_color, getContext().getTheme()));
        r4.recycle();
        this.f76638e.setColor(r5);
        return;
    }

    private void c() {
        if (this.f76640g != null) goto L6;
        Paint r3 = new Paint();
        this.f76640g = r3;
        r3.setAntiAlias(true);
        Paint r4 = this.f76640g;
        float r5 = this.f76642i;
        r4.setShader(new RadialGradient((r5 * 32.0f) / 2.0f, (32.0f * r5) / 2.0f, 15.2f * r5, new int[]{Color.parseColor("#00000000"), Color.parseColor("#0D000000"), Color.parseColor("#0D000000"), Color.parseColor("#00000000")}, new float[]{0.11842103f, 0.5131579f, 0.6052632f, 1.0f}, Shader.TileMode.CLAMP));
        return;
    }

    private void d() {
        if (this.f76639f != null) goto L6;
        TextPaint r3 = new TextPaint();
        this.f76639f = r3;
        r3.setAntiAlias(true);
        this.f76639f.setColor(-1);
        this.f76639f.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        this.f76639f.setTextSize(this.f76642i * 12.0f);
        return;
    }

    private Rect getCheckRect() {
        if (this.f76643j != null) goto L6;
        float r3 = this.f76642i;
        int r4 = (int) (((r3 * 32.0f) / 2.0f) - ((r3 * 16.0f) / 2.0f));
        float r5 = this.f76642i;
        float r6 = r4;
        this.f76643j = new Rect(r4, r4, (int) ((r5 * 32.0f) - r6), (int) ((r5 * 32.0f) - r6));
    L6:
        return this.f76643j;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r7) {
        super.onDraw(r7);
        c();
        float r3 = this.f76642i;
        r7.drawCircle((r3 * 32.0f) / 2.0f, (r3 * 32.0f) / 2.0f, r3 * 15.2f, this.f76640g);
        float r4 = this.f76642i;
        r7.drawCircle((r4 * 32.0f) / 2.0f, (r4 * 32.0f) / 2.0f, r4 * 8.5f, this.f76637d);
        if (this.f76634a == false) goto L8;
        if (this.f76636c == Integer.MIN_VALUE) goto L11;
        b();
        float r5 = this.f76642i;
        r7.drawCircle((r5 * 32.0f) / 2.0f, (32.0f * r5) / 2.0f, r5 * 8.0f, this.f76638e);
        d();
        String r6 = String.valueOf(this.f76636c);
        r7.drawText(r6, ((int) (r7.getWidth() - this.f76639f.measureText(r6))) / 2, ((int) ((r7.getHeight() - this.f76639f.descent()) - this.f76639f.ascent())) / 2, this.f76639f);
    L11:
        if (this.f76644k == false) goto L13;
        float r8 = 1.0f;
    L14:
        setAlpha(r8);
        return;
    L13:
        r8 = 0.5f;
        goto L14
    L8:
        if (this.f76635b == false) goto L11;
        b();
        float r9 = this.f76642i;
        r7.drawCircle((r9 * 32.0f) / 2.0f, (32.0f * r9) / 2.0f, r9 * 8.0f, this.f76638e);
        this.f76641h.setBounds(getCheckRect());
        this.f76641h.draw(r7);
        goto L11
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        int r5 = View.MeasureSpec.makeMeasureSpec((int) (this.f76642i * 32.0f), 1073741824);
        super.onMeasure(r5, r5);
    }

    public void setChecked(boolean r3) {
        if (this.f76634a == true) goto L7;
        this.f76635b = r3;
        invalidate();
        return;
    L7:
        throw new IllegalStateException("CheckView is countable, call setCheckedNum() instead.");
    }

    public void setCheckedNum(int r3) {
        if (this.f76634a == false) goto L13;
        if (r3 == Integer.MIN_VALUE) goto L10;
        if (r3 > 0) goto L10;
        throw new IllegalArgumentException("checked num can't be negative.");
    L10:
        this.f76636c = r3;
        invalidate();
        return;
    L13:
        throw new IllegalStateException("CheckView is not countable, call setChecked() instead.");
    }

    public void setCountable(boolean r3) {
        this.f76634a = r3;
    }

    @Override // android.view.View
    public void setEnabled(boolean r3) {
        if (this.f76644k == r3) goto L6;
        this.f76644k = r3;
        invalidate();
        return;
    }
}
