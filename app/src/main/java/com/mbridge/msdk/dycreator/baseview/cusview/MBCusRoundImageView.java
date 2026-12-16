package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.engine.b;
import com.mbridge.msdk.dycreator.engine.c;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class MBCusRoundImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f52963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f52965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f52966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Xfermode f52967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f52968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f52969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f52970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f52971i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f52972j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f52973k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f52974l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f52975m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f52976n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float[] f52977o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float[] f52978p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RectF f52979q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RectF f52980r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f52981s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f52982t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Path f52983u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Paint f52984v;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f52985a = null;

        static {
            int[] r3 = new int[c.values().length];
            f52985a = r3;
            r3[c.f53259a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L20
        L56:
            f52985a[c.T.ordinal()] = 2;     // Catch: NoSuchFieldError -> L21
        L40:
            f52985a[c.Q.ordinal()] = 3;     // Catch: NoSuchFieldError -> L22
        L52:
            f52985a[c.W.ordinal()] = 4;     // Catch: NoSuchFieldError -> L23
        L58:
            f52985a[c.Y.ordinal()] = 5;     // Catch: NoSuchFieldError -> L24
        L42:
            f52985a[c.P.ordinal()] = 6;     // Catch: NoSuchFieldError -> L25
        L46:
            f52985a[c.X.ordinal()] = 7;     // Catch: NoSuchFieldError -> L26
        L66:
            f52985a[c.f53274h0.ordinal()] = 8;     // Catch: NoSuchFieldError -> L27
        L36:
            f52985a[c.f53276i0.ordinal()] = 9;     // Catch: NoSuchFieldError -> L28
        L60:
            f52985a[c.f53278j0.ordinal()] = 10;     // Catch: NoSuchFieldError -> L29
        L62:
            f52985a[c.f53280k0.ordinal()] = 11;     // Catch: NoSuchFieldError -> L30
        L48:
            f52985a[c.f53282l0.ordinal()] = 12;     // Catch: NoSuchFieldError -> L31
        L54:
            f52985a[c.f53261b.ordinal()] = 13;     // Catch: NoSuchFieldError -> L32
        L38:
            f52985a[c.f53263c.ordinal()] = 14;     // Catch: NoSuchFieldError -> L33
        L44:
            f52985a[c.U.ordinal()] = 15;     // Catch: NoSuchFieldError -> L34
        L64:
            f52985a[c.f53291r.ordinal()] = 16;     // Catch: NoSuchFieldError -> L35
            return;
        }
    }

    public MBCusRoundImageView(Context r3) {
        this(r3, null);
    }

    private void a(Canvas r7) {
        a(r7, this.f52975m, this.f52976n, this.f52980r, this.f52977o);
    }

    private void b() {
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (this.f52977o != null) goto L5;
        return;
    L5:
        if (this.f52978p == null) goto L31;
        int r3 = 0;
    L7:
        int r4 = 2;
        if (r3 >= 2) goto L12;
        float[] r5 = this.f52977o;     // Catch: Exception -> L10
        float r6 = this.f52971i;     // Catch: Exception -> L10
        r5[r3] = r6;     // Catch: Exception -> L10
        this.f52978p[r3] = r6 - (this.f52975m / 2.0f);     // Catch: Exception -> L10
        r3 = r3 + 1;     // Catch: Exception -> L10
    L12:
        int r7 = 4;
        if (r4 >= 4) goto L15;
        float[] r8 = this.f52977o;     // Catch: Exception -> L10
        float r9 = this.f52972j;     // Catch: Exception -> L10
        r8[r4] = r9;     // Catch: Exception -> L10
        this.f52978p[r4] = r9 - (this.f52975m / 2.0f);     // Catch: Exception -> L10
        r4 = r4 + 1;     // Catch: Exception -> L10
    L15:
        int r10 = 6;
        if (r7 >= 6) goto L19;
        float[] r11 = this.f52977o;     // Catch: Exception -> L10
        float r12 = this.f52973k;     // Catch: Exception -> L10
        r11[r7] = r12;     // Catch: Exception -> L10
        this.f52978p[r7] = r12 - (this.f52975m / 2.0f);     // Catch: Exception -> L10
        r7 = r7 + 1;     // Catch: Exception -> L10
    L19:
        if (r10 >= 8) goto L32;
        float[] r13 = this.f52977o;     // Catch: Exception -> L10
        float r14 = this.f52974l;     // Catch: Exception -> L10
        r13[r10] = r14;     // Catch: Exception -> L10
        this.f52978p[r10] = r14 - (this.f52975m / 2.0f);     // Catch: Exception -> L10
        r10 = r10 + 1;
        goto L19
    L32:
        return;
    }

    private void c() {
        RectF r3 = this.f52980r;
        if (r3 == null) goto L6;
        float r4 = this.f52975m / 2.0f;
        r3.set(r4, r4, this.f52968f - r4, this.f52969g - r4);
        return;
    }

    private void d() {
        RectF r3 = this.f52979q;
        if (r3 == null) goto L6;
        r3.set(0.0f, 0.0f, this.f52968f, this.f52969g);
        return;
    }

    public ViewGroup.LayoutParams generateLayoutParams(Context r11, AttributeSet r12) {
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-1, -1);
        HashMap<String, c> r3 = b.a().c();
        int r4 = r12.getAttributeCount();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L43;
        c r6 = r3.get(r12.getAttributeName(r5));
        if (r6 == null) goto L42;
        int r7 = AnonymousClass1.f52985a[r6.ordinal()];
        if (r7 != 6) goto L10;
        String r8 = r12.getAttributeValue(r5);
        if (TextUtils.isEmpty(r8) == true) goto L42;
        if (r8.equals("invisible") == false) goto L40;
        setVisibility(4);
        goto L42
    L40:
        if (r8.equalsIgnoreCase("gone") == false) goto L42;
        setVisibility(8);
        goto L42
    L10:
        if (r7 != 13) goto L12;
        String r9 = r12.getAttributeValue(r5);
        if (r9.startsWith("f") == false) goto L27;
    L33:
        r13.width = -1;
        goto L42
    L27:
        if (r9.startsWith(CmcdData.OBJECT_TYPE_MANIFEST) == true) goto L33;
        if (r9.startsWith("wrap") == false) goto L32;
        r13.width = -2;
        goto L42
    L32:
        r13.width = b.a().a(r9);
        goto L42
    L12:
        if (r7 != 14) goto L42;
        String r10 = r12.getAttributeValue(r5);
        if (r10.startsWith("f") == false) goto L17;
    L23:
        r13.height = -1;
        goto L42
    L17:
        if (r10.startsWith(CmcdData.OBJECT_TYPE_MANIFEST) == true) goto L23;
        if (r10.startsWith("wrap") == false) goto L22;
        r13.height = -2;
        goto L42
    L22:
        r13.height = b.a().a(r10);
    L42:
        r5 = r5 + 1;
        goto L3
    L43:
        return r13;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r7) {
        if (r7 == null) goto L24;
        r7.saveLayer(this.f52979q, null, 31);     // Catch: Exception -> L7
        int r3 = this.f52968f;     // Catch: Exception -> L7
        int r4 = this.f52975m * 2;     // Catch: Exception -> L7
        float r5 = (r3 - r4) * 1.0f;     // Catch: Exception -> L7
        float r6 = r3;
        int r8 = this.f52969g;     // Catch: Exception -> L7
        float r9 = r8;
        r7.scale(r5 / r6, ((r8 - r4) * 1.0f) / r9, r6 / 2.0f, r9 / 2.0f);     // Catch: Exception -> L7
        super.onDraw(r7);     // Catch: Exception -> L7
        Paint r10 = this.f52984v;     // Catch: Exception -> L7
        if (r10 == null) goto L9;
        r10.reset();     // Catch: Exception -> L7
        this.f52984v.setAntiAlias(true);     // Catch: Exception -> L7
        this.f52984v.setStyle(Paint.Style.FILL);     // Catch: Exception -> L7
        this.f52984v.setXfermode(this.f52967e);     // Catch: Exception -> L7
    L9:
        Path r11 = this.f52983u;     // Catch: Exception -> L7
        if (r11 == null) goto L12;
        r11.reset();     // Catch: Exception -> L7
        this.f52983u.addRoundRect(this.f52979q, this.f52978p, Path.Direction.CCW);     // Catch: Exception -> L7
    L12:
        r7.drawPath(this.f52983u, this.f52984v);     // Catch: Exception -> L7
        Paint r12 = this.f52984v;     // Catch: Exception -> L7
        if (r12 == null) goto L15;
        r12.setXfermode(null);     // Catch: Exception -> L7
    L15:
        r7.restore();     // Catch: Exception -> L7
        if (this.f52981s == false) goto L23;
        a(r7);     // Catch: Exception -> L7
        return;
    L23:
        return;
    L7:
        e = move-exception;
        q0.a("MBridgeImageView", e.getMessage());
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        this.f52968f = r3;     // Catch: Exception -> L6
        this.f52969g = r4;     // Catch: Exception -> L6
        if (this.f52982t == false) goto L8;
        b();     // Catch: Exception -> L6
    L9:
        c();     // Catch: Exception -> L6
        d();     // Catch: Exception -> L6
        return;
    L8:
        a();     // Catch: Exception -> L6
    L6:
        e = move-exception;
        q0.b("MBridgeImageView", e.getMessage());
    }

    public void setAttributeSet(AttributeSet r9) {
        HashMap<String, c> r3 = b.a().c();
        int r4 = r9.getAttributeCount();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L72;
        c r6 = r3.get(r9.getAttributeName(r5));
        if (r6 == null) goto L71;
        switch(AnonymousClass1.f52985a[r6.ordinal()]) {
            case 1: goto L68;
            case 2: goto L67;
            case 3: goto L46;
            case 4: goto L41;
            case 5: goto L34;
            case 6: goto L26;
            case 7: goto L15;
            case 8: goto L14;
            case 9: goto L13;
            case 10: goto L12;
            case 11: goto L11;
            case 12: goto L10;
            default: goto L71;
        };
    L10:
        int r7 = b.a().a(r9.getAttributeValue(r5));
        this.f52965c = r7;
        setPadding(this.f52963a, this.f52964b, r7, this.f52966d);
        goto L71
    L11:
        int r8 = b.a().a(r9.getAttributeValue(r5));
        this.f52963a = r8;
        setPadding(r8, this.f52964b, this.f52965c, this.f52966d);
        goto L71
    L12:
        int r10 = b.a().a(r9.getAttributeValue(r5));
        this.f52966d = r10;
        setPadding(this.f52963a, this.f52964b, this.f52965c, r10);
        goto L71
    L13:
        int r11 = b.a().a(r9.getAttributeValue(r5));
        this.f52964b = r11;
        setPadding(this.f52963a, r11, this.f52965c, this.f52966d);
        goto L71
    L14:
        int r12 = b.a().a(r9.getAttributeValue(r5));
        this.f52966d = r12;
        this.f52965c = r12;
        this.f52964b = r12;
        this.f52963a = r12;
        setPadding(r12, r12, r12, r12);
        goto L71
    L15:
        String r13 = r9.getAttributeValue(r5);
        if (TextUtils.isEmpty(r13) == true) goto L71;
        if (r13.equals("fitXY") == false) goto L21;
        setScaleType(ImageView.ScaleType.FIT_XY);
        goto L71
    L21:
        if (r13.equals("centerInside") == false) goto L24;
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        goto L71
    L24:
        if (r13.equals("centerCrop") == false) goto L71;
        setScaleType(ImageView.ScaleType.CENTER_CROP);
        goto L71
    L26:
        String r14 = r9.getAttributeValue(r5);
        if (TextUtils.isEmpty(r14) == true) goto L71;
        if (r14.equals("invisible") == false) goto L32;
        setVisibility(4);
        goto L71
    L32:
        if (r14.equalsIgnoreCase("gone") == false) goto L71;
        setVisibility(8);
        goto L71
    L34:
        String r15 = r9.getAttributeValue(r5);
        if (TextUtils.isEmpty(r15) == true) goto L71;
        String r16 = com.mbridge.msdk.dycreator.utils.b.f53322a.get(r15.substring(8));
        if (TextUtils.isEmpty(r16) == true) goto L71;
        setTag(r16);
        goto L71
    L41:
        String r17 = r9.getAttributeValue(r5);
        if (TextUtils.isEmpty(r17) == true) goto L71;
        CharSequence r18 = (String) com.mbridge.msdk.dycreator.utils.b.f53322a.get(r17.substring(8));
        if (TextUtils.isEmpty(r18) == true) goto L71;
        setContentDescription(r18);
        goto L71
    L46:
        String r19 = r9.getAttributeValue(r5);
        if (r19.startsWith("#") == false) goto L64;
        String[] r20 = r19.split("-");     // Catch: Exception -> L50
    L52:
        if (r20 != null) goto L54;
    L56:
        if (r20 != null) goto L58;
    L62:
        setBackgroundColor(b.a().d(r9.getAttributeValue(r5)));
        goto L71
    L58:
        if (r20.length != 3) goto L62;
        GradientDrawable r21 = new GradientDrawable(GradientOrientationUtils.getOrientation(r20[2]), new int[]{Color.parseColor(r20[0]), Color.parseColor(r20[1])});     // Catch: Exception -> L61
        r21.setGradientType(0);     // Catch: Exception -> L61
        setBackground(r21);     // Catch: Exception -> L61
    L61:
        setBackgroundColor(b.a().d(r9.getAttributeValue(r5)));
        goto L71
    L54:
        if (r20.length > 2) goto L56;
        setBackgroundColor(b.a().d(r9.getAttributeValue(r5)));
    L50:
        r20 = null;
        goto L52
    L64:
        if (r19.startsWith("@drawable/") == false) goto L66;
        r19 = r19.substring(10);
    L66:
        setBackgroundResource(getResources().getIdentifier(r19, "drawable", getContext().getPackageName()));
        goto L71
    L67:
        b.a().a(r9.getAttributeValue(r5), this);
        goto L71
    L68:
        String r22 = r9.getAttributeValue(r5);
        if (r22.startsWith("@+id/") == false) goto L71;
        setId(r22.substring(5).hashCode());
    L71:
        r5 = r5 + 1;
        goto L3
    }

    public void setBorder(int r3, int r4, int r5) {
        this.f52981s = true;
        this.f52975m = r4;
        this.f52976n = r5;
        this.f52970h = r3;
    }

    public void setCornerRadius(int r3) {
        this.f52970h = r3;
    }

    public void setCustomBorder(int r3, int r4, int r5, int r6, int r7, int r8) {
        this.f52981s = true;
        this.f52982t = true;
        this.f52975m = r7;
        this.f52976n = r8;
        this.f52971i = r3;
        this.f52973k = r5;
        this.f52972j = r4;
        this.f52974l = r6;
    }

    public MBCusRoundImageView(Context r3, @Nullable AttributeSet r4) {
        this(r3, null, 0);
        setAttributeSet(r4);     // Catch: Exception -> L5
        setLayoutParams(generateLayoutParams(r3, r4));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    private void a(Canvas r3, int r4, int r5, RectF r6, float[] r7) {
        a(r4, r5);     // Catch: Exception -> L5
        Path r8 = this.f52983u;     // Catch: Exception -> L5
        if (r8 == null) goto L7;
        r8.addRoundRect(r6, r7, Path.Direction.CCW);     // Catch: Exception -> L5
    L7:
        if (r3 == null) goto L14;
        r3.drawPath(this.f52983u, this.f52984v);     // Catch: Exception -> L5
        return;
    L14:
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    public MBCusRoundImageView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f52983u = new Path();
        this.f52984v = new Paint();
        this.f52977o = new float[8];
        this.f52978p = new float[8];
        this.f52980r = new RectF();
        this.f52979q = new RectF();
        this.f52967e = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    private void a(int r3, int r4) {
        Path r5 = this.f52983u;
        if (r5 == null) goto L5;
        r5.reset();
    L5:
        Paint r6 = this.f52984v;
        if (r6 == null) goto L9;
        r6.setStrokeWidth(r3);
        this.f52984v.setColor(r4);
        this.f52984v.setStyle(Paint.Style.STROKE);
        return;
    }

    private void a() {
        if (this.f52977o != null) goto L5;
        return;
    L5:
        if (this.f52978p == null) goto L18;
        int r3 = 0;
    L14:
        float[] r4 = this.f52977o;     // Catch: Exception -> L11
        if (r3 >= r4.length) goto L19;
        float r5 = this.f52970h;     // Catch: Exception -> L11
        r4[r3] = r5;     // Catch: Exception -> L11
        this.f52978p[r3] = r5 - (this.f52975m / 2.0f);     // Catch: Exception -> L11
        r3 = r3 + 1;
        goto L14
    L19:
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
        return;
    }
}
