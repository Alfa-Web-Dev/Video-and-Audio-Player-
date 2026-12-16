package com.airbnb.lottie.utils;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import androidx.core.graphics.BlendModeCompat;
import androidx.core.graphics.PaintCompat;
import com.airbnb.lottie.animation.LPaint;

/* JADX INFO: loaded from: classes2.dex */
public class OffscreenLayer {
    private static final Matrix B = null;
    private DropShadow A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Canvas f23265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ComposeOp f23266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RenderStrategy f23267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RectF f23268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RectF f23269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Rect f23270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RectF f23271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RectF f23272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Rect f23273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RectF f23274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint f23275k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Bitmap f23276l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Canvas f23277m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Rect f23278n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LPaint f23279o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Matrix f23280p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    float[] f23281q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Bitmap f23282r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Bitmap f23283s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Canvas f23284t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Canvas f23285u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LPaint f23286v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private BlurMaskFilter f23287w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f23288x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private RenderNode f23289y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private RenderNode f23290z;

    public static class ComposeOp {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public BlendModeCompat f23292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorFilter f23293c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public DropShadow f23294d;

        public ComposeOp() {
            f();
        }

        public boolean a() {
            BlendModeCompat r3 = this.f23292b;
            if (r3 != null) goto L5;
            return false;
        L5:
            if (r3 == BlendModeCompat.SRC_OVER) goto L10;
            return true;
        L10:
            return false;
        }

        public boolean b() {
            if (this.f23293c == null) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean c() {
            if (this.f23294d == null) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean d() {
            if (e() == false) goto L5;
            return false;
        L5:
            if (a() == false) goto L7;
            return false;
        L7:
            if (c() == false) goto L9;
            return false;
        L9:
            if (b() == true) goto L16;
            return true;
        L16:
            return false;
        }

        public boolean e() {
            if (this.f23291a >= 255) goto L6;
            return true;
        L6:
            return false;
        }

        public void f() {
            this.f23291a = 255;
            this.f23292b = null;
            this.f23293c = null;
            this.f23294d = null;
        }
    }

    protected static final enum RenderStrategy extends Enum<RenderStrategy> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final RenderStrategy f23295a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final RenderStrategy f23296b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final RenderStrategy f23297c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final RenderStrategy f23298d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ RenderStrategy[] f23299e = null;

        static {
            f23295a = new RenderStrategy("DIRECT", 0);
            f23296b = new RenderStrategy("SAVE_LAYER", 1);
            f23297c = new RenderStrategy("BITMAP", 2);
            f23298d = new RenderStrategy("RENDER_NODE", 3);
            f23299e = d();
        }

        private RenderStrategy(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ RenderStrategy[] d() {
            return new RenderStrategy[]{f23295a, f23296b, f23297c, f23298d};
        }

        public static RenderStrategy valueOf(String r3) {
            return (RenderStrategy) Enum.valueOf(RenderStrategy.class, r3);
        }

        public static RenderStrategy[] values() {
            return (RenderStrategy[]) f23299e.clone();
        }
    }

    static {
        B = new Matrix();
    }

    public OffscreenLayer() {
        this.f23288x = 0.0f;
    }

    private Bitmap a(RectF r7, Bitmap.Config r8) {
        return Bitmap.createBitmap((int) Math.ceil(((double) r7.width()) * 1.05d), (int) Math.ceil(((double) r7.height()) * 1.05d), r8);
    }

    private RectF b(RectF r5, DropShadow r6) {
        if (this.f23269e != null) goto L6;
        this.f23269e = new RectF();
    L6:
        if (this.f23271g != null) goto L8;
        this.f23271g = new RectF();
    L8:
        this.f23269e.set(r5);
        this.f23269e.offsetTo(r5.left + r6.f(), r5.top + r6.g());
        this.f23269e.inset(-r6.h(), -r6.h());
        this.f23271g.set(r5);
        this.f23269e.union(this.f23271g);
        return this.f23269e;
    }

    private RenderStrategy c(Canvas r3, ComposeOp r4) {
        if (r4.d() == false) goto L7;
        return RenderStrategy.f23295a;
    L7:
        if (r4.c() == false) goto L9;
        int r5 = Build.VERSION.SDK_INT;
        if (r5 < 29) goto L22;
        if (r3.isHardwareAccelerated() == false) goto L22;
        if (r5 > 31) goto L20;
        return RenderStrategy.f23297c;
    L20:
        return RenderStrategy.f23298d;
    L22:
        return RenderStrategy.f23297c;
    L9:
        return RenderStrategy.f23296b;
    }

    private void d(Bitmap r3) {
        r3.recycle();
    }

    private boolean f(Bitmap r5, RectF r6) {
        if (r5 != null) goto L6;
        return true;
    L6:
        if (r6.width() < r5.getWidth()) goto L8;
    L17:
        return true;
    L8:
        if (r6.height() >= r5.getHeight()) goto L17;
        if (r6.width() < (r5.getWidth() * 0.75f)) goto L17;
        if (r6.height() < (r5.getHeight() * 0.75f)) goto L17;
        return false;
    }

    private void g(Canvas r10, DropShadow r11) {
        RectF r3 = this.f23268d;
        if (r3 == null) goto L62;
        if (this.f23276l == null) goto L62;
        RectF r4 = b(r3, r11);
        if (this.f23270f != null) goto L9;
        this.f23270f = new Rect();
    L9:
        this.f23270f.set((int) Math.floor(r4.left), (int) Math.floor(r4.top), (int) Math.ceil(r4.right), (int) Math.ceil(r4.bottom));
        float[] r5 = this.f23281q;
        float r6 = 1.0f;
        if (r5 == null) goto L12;
        float r7 = r5[0];
    L13:
        if (r5 == null) goto L16;
        r6 = r5[4];
    L16:
        if (this.f23272h != null) goto L18;
        this.f23272h = new RectF();
    L18:
        this.f23272h.set(r4.left * r7, r4.top * r6, r4.right * r7, r4.bottom * r6);
        if (this.f23273i != null) goto L21;
        this.f23273i = new Rect();
    L21:
        this.f23273i.set(0, 0, Math.round(this.f23272h.width()), Math.round(this.f23272h.height()));
        if (f(this.f23282r, this.f23272h) == false) goto L30;
        Bitmap r8 = this.f23282r;
        if (r8 == null) goto L26;
        d(r8);
    L26:
        Bitmap r9 = this.f23283s;
        if (r9 == null) goto L29;
        d(r9);
    L29:
        this.f23282r = a(this.f23272h, Bitmap.Config.ARGB_8888);
        this.f23283s = a(this.f23272h, Bitmap.Config.ALPHA_8);
        this.f23284t = new Canvas(this.f23282r);
        this.f23285u = new Canvas(this.f23283s);
    L38:
        if (this.f23283s == null) goto L58;
        if (this.f23286v != null) goto L42;
        this.f23286v = new LPaint(1);
    L42:
        RectF r12 = this.f23268d;
        this.f23285u.drawBitmap(this.f23276l, Math.round((r12.left - r4.left) * r7), Math.round((r12.top - r4.top) * r6), null);
        if (this.f23287w != null) goto L45;
    L46:
        float r13 = (r11.h() * (r7 + r6)) / 2.0f;
        if (r13 <= 0.0f) goto L49;
        this.f23287w = new BlurMaskFilter(r13, BlurMaskFilter.Blur.NORMAL);
    L50:
        this.f23288x = r11.h();
    L51:
        this.f23286v.setColor(r11.e());
        if (r11.h() <= 0.0f) goto L54;
        this.f23286v.setMaskFilter(this.f23287w);
    L55:
        this.f23286v.setFilterBitmap(true);
        this.f23284t.drawBitmap(this.f23283s, Math.round(r11.f() * r7), Math.round(r11.g() * r6), this.f23286v);
        r10.drawBitmap(this.f23282r, this.f23273i, this.f23270f, this.f23275k);
        return;
    L54:
        this.f23286v.setMaskFilter(null);
        goto L55
    L49:
        this.f23287w = null;
        goto L50
    L45:
        if (this.f23288x == r11.h()) goto L51;
    L58:
        throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
    L30:
        Canvas r14 = this.f23284t;
        if (r14 == null) goto L60;
        if (this.f23285u == null) goto L60;
        LPaint r15 = this.f23279o;
        if (r15 == null) goto L60;
        r14.drawRect(this.f23273i, r15);
        this.f23285u.drawRect(this.f23273i, this.f23279o);
    L60:
        throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
    L12:
        r7 = 1.0f;
    L62:
        throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
    }

    private void h(Canvas r9, DropShadow r10) {
        if (this.f23289y == null) goto L27;
        if (this.f23290z == null) goto L27;
        if (Build.VERSION.SDK_INT < 31) goto L25;
        float[] r3 = this.f23281q;
        float r4 = 1.0f;
        if (r3 == null) goto L11;
        float r5 = r3[0];
    L12:
        if (r3 == null) goto L14;
        r4 = r3[4];
    L14:
        DropShadow r6 = this.A;
        if (r6 != null) goto L17;
    L18:
        RenderEffect r7 = l.a(new PorterDuffColorFilter(r10.e(), PorterDuff.Mode.SRC_IN));
        if (r10.h() <= 0.0f) goto L21;
        float r8 = (r10.h() * (r5 + r4)) / 2.0f;
        r7 = m.a(r8, r8, r7, Shader.TileMode.CLAMP);
    L21:
        d.a(this.f23290z, r7);
        this.A = r10;
    L22:
        RectF r11 = b(this.f23268d, r10);
        RectF r12 = new RectF(r11.left * r5, r11.top * r4, r11.right * r5, r11.bottom * r4);
        i.a(this.f23290z, 0, 0, (int) r12.width(), (int) r12.height());
        RecordingCanvas r13 = j.a(this.f23290z, (int) r12.width(), (int) r12.height());
        r13.translate((-r12.left) + (r10.f() * r5), (-r12.top) + (r10.g() * r4));
        e.a(r13, this.f23289y);
        c.a(this.f23290z);
        r9.save();
        r9.translate(r12.left, r12.top);
        e.a(r9, this.f23290z);
        r9.restore();
        return;
    L17:
        if (r10.j(r6) == true) goto L22;
    L11:
        r5 = 1.0f;
        goto L12
    L25:
        throw new RuntimeException("RenderEffect is not supported on API level <31");
    L27:
        throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
    }

    public void e() {
        if (this.f23265a == null) goto L47;
        if (this.f23266b == null) goto L47;
        if (this.f23281q == null) goto L47;
        if (this.f23268d == null) goto L47;
        int r3 = this.f23267c.ordinal();
        if (r3 != 0) goto L13;
        this.f23265a.restore();
    L44:
        this.f23265a = null;
        return;
    L13:
        if (r3 != 1) goto L15;
        this.f23265a.restore();
        goto L44
    L15:
        if (r3 == 2) goto L32;
        if (r3 != 3) goto L44;
        if (this.f23289y == null) goto L30;
        if (Build.VERSION.SDK_INT < 29) goto L28;
        this.f23265a.save();
        Canvas r4 = this.f23265a;
        float[] r5 = this.f23281q;
        r4.scale(1.0f / r5[0], 1.0f / r5[4]);
        c.a(this.f23289y);
        if (this.f23266b.c() == false) goto L26;
        h(this.f23265a, this.f23266b.f23294d);
    L26:
        e.a(this.f23265a, this.f23289y);
        this.f23265a.restore();
        goto L44
    L28:
        throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
    L30:
        throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
    L32:
        if (this.f23276l == null) goto L41;
        if (this.f23266b.c() == false) goto L37;
        g(this.f23265a, this.f23266b.f23294d);
    L37:
        if (this.f23278n != null) goto L39;
        this.f23278n = new Rect();
    L39:
        this.f23278n.set(0, 0, (int) (this.f23268d.width() * this.f23281q[0]), (int) (this.f23268d.height() * this.f23281q[4]));
        this.f23265a.drawBitmap(this.f23276l, this.f23278n, this.f23268d, this.f23275k);
        goto L44
    L41:
        throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
    L47:
        throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
    }

    public Canvas i(Canvas r10, RectF r11, ComposeOp r12) {
        if (this.f23265a != null) goto L88;
        if (this.f23281q != null) goto L8;
        this.f23281q = new float[9];
    L8:
        if (this.f23280p != null) goto L10;
        this.f23280p = new Matrix();
    L10:
        r10.getMatrix(this.f23280p);
        this.f23280p.getValues(this.f23281q);
        float[] r3 = this.f23281q;
        float r4 = r3[0];
        float r5 = r3[4];
        if (this.f23274j != null) goto L13;
        this.f23274j = new RectF();
    L13:
        this.f23274j.set(r11.left * r4, r11.top * r5, r11.right * r4, r11.bottom * r5);
        this.f23265a = r10;
        this.f23266b = r12;
        this.f23267c = c(r10, r12);
        if (this.f23268d != null) goto L16;
        this.f23268d = new RectF();
    L16:
        this.f23268d.set((int) r11.left, (int) r11.top, (int) r11.right, (int) r11.bottom);
        if (this.f23275k != null) goto L19;
        this.f23275k = new LPaint();
    L19:
        this.f23275k.reset();
        int r6 = this.f23267c.ordinal();
        if (r6 != 0) goto L22;
        r10.save();
        return r10;
    L22:
        if (r6 != 1) goto L24;
        this.f23275k.setAlpha(r12.f23291a);
        this.f23275k.setColorFilter(r12.f23293c);
        if (r12.a() == false) goto L83;
        PaintCompat.setBlendMode(this.f23275k, r12.f23292b);
    L83:
        Utils.n(r10, r11, this.f23275k);
        return r10;
    L24:
        if (r6 == 2) goto L65;
        if (r6 != 3) goto L63;
        if (Build.VERSION.SDK_INT < 29) goto L61;
        if (this.f23289y != null) goto L33;
        this.f23289y = k.a("OffscreenLayer.main");
    L33:
        if (r12.c() == false) goto L38;
        if (this.f23290z != null) goto L38;
        this.f23290z = k.a("OffscreenLayer.shadow");
        this.A = null;
    L38:
        if (r12.a() == true) goto L42;
        if (r12.b() == true) goto L42;
    L51:
        g.a(this.f23289y, r12.f23291a / 255.0f);
        if (r12.c() == false) goto L58;
        RenderNode r13 = this.f23290z;
        if (r13 == null) goto L57;
        g.a(r13, r12.f23291a / 255.0f);
        goto L58
    L57:
        throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
    L58:
        h.a(this.f23289y, true);
        RenderNode r14 = this.f23289y;
        RectF r15 = this.f23274j;
        i.a(r14, (int) r15.left, (int) r15.top, (int) r15.right, (int) r15.bottom);
        RecordingCanvas r16 = j.a(this.f23289y, (int) this.f23274j.width(), (int) this.f23274j.height());
        r16.setMatrix(B);
        r16.scale(r4, r5);
        r16.translate(-r11.left, -r11.top);
        return r16;
    L42:
        if (this.f23275k != null) goto L44;
        this.f23275k = new LPaint();
    L44:
        this.f23275k.reset();
        PaintCompat.setBlendMode(this.f23275k, r12.f23292b);
        this.f23275k.setColorFilter(r12.f23293c);
        f.a(this.f23289y, true, this.f23275k);
        if (r12.c() == false) goto L51;
        RenderNode r17 = this.f23290z;
        if (r17 == null) goto L50;
        f.a(r17, true, this.f23275k);
        goto L51
    L50:
        throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
    L61:
        throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
    L63:
        throw new RuntimeException("Invalid render strategy for OffscreenLayer");
    L65:
        if (this.f23279o != null) goto L68;
        LPaint r18 = new LPaint();
        this.f23279o = r18;
        r18.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    L68:
        if (f(this.f23276l, this.f23274j) == false) goto L73;
        Bitmap r19 = this.f23276l;
        if (r19 == null) goto L72;
        d(r19);
    L72:
        this.f23276l = a(this.f23274j, Bitmap.Config.ARGB_8888);
        this.f23277m = new Canvas(this.f23276l);
    L76:
        PaintCompat.setBlendMode(this.f23275k, r12.f23292b);
        this.f23275k.setColorFilter(r12.f23293c);
        this.f23275k.setAlpha(r12.f23291a);
        Canvas r110 = this.f23277m;
        r110.scale(r4, r5);
        r110.translate(-r11.left, -r11.top);
        return r110;
    L73:
        Canvas r111 = this.f23277m;
        if (r111 == null) goto L79;
        r111.setMatrix(B);
        this.f23277m.drawRect(-1.0f, -1.0f, this.f23274j.width() + 1.0f, this.f23274j.height() + 1.0f, this.f23279o);
        goto L76
    L79:
        throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
    L88:
        throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
    }
}
