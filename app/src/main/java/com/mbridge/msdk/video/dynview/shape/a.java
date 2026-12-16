package com.mbridge.msdk.video.dynview.shape;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;

/* JADX INFO: loaded from: classes5.dex */
public class a extends ShapeDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f57528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f57529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f57530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f57531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f57532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f57533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f57534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f57535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f57536i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Matrix f57537j;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.shape.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0329a {
    }

    public static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RectShape f57538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f57539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f57540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f57541d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f57542e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f57543f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f57544g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f57545h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f57546i;

        /* synthetic */ b(C0329a r3) {
            this();
        }

        static /* synthetic */ RectShape a(b r3) {
            return r3.f57538a;
        }

        static /* synthetic */ Bitmap b(b r3) {
            return r3.f57539b;
        }

        static /* synthetic */ Bitmap c(b r3) {
            return r3.f57540c;
        }

        static /* synthetic */ boolean d(b r3) {
            return r3.f57541d;
        }

        static /* synthetic */ int e(b r3) {
            return r3.f57542e;
        }

        static /* synthetic */ int f(b r3) {
            return r3.f57543f;
        }

        static /* synthetic */ int g(b r3) {
            return r3.f57544g;
        }

        static /* synthetic */ float h(b r3) {
            return r3.f57545h;
        }

        static /* synthetic */ float i(b r3) {
            return r3.f57546i;
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public a build() {
            return new a(this, null);
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c orientation(int r3) {
            this.f57542e = r3;
            return this;
        }

        private b() {
            this.f57543f = 100;
            this.f57544g = 10;
            this.f57538a = new RectShape();
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c a(Bitmap r3) {
            this.f57540c = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c b(Bitmap r3) {
            this.f57539b = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c a(boolean r3) {
            this.f57541d = r3;
            return this;
        }

        public c b(float r3) {
            this.f57545h = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c a(float r3) {
            this.f57546i = r3;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.shape.a.c
        public c a(int r3) {
            this.f57544g = r3;
            return this;
        }
    }

    public interface c {
        c a(float r3);

        c a(int r3);

        c a(Bitmap r3);

        c a(boolean r3);

        c b(Bitmap r3);

        a build();

        c orientation(int r3);
    }

    /* synthetic */ a(b r3, C0329a r4) {
        this(r3);
    }

    private void a(Canvas r6) {
        float r3 = this.f57529b / 2.0f;
        Path r4 = new Path();
        r4.moveTo(0.0f, 0.0f);
        r4.lineTo(0.0f, this.f57530c);
        r4.lineTo((r3 - this.f57531d) - this.f57532e, this.f57530c);
        r4.lineTo((this.f57531d + r3) - this.f57532e, 0.0f);
        if (this.f57535h == true) goto L35;
        Bitmap r5 = this.f57533f;
        if (r5 != null) goto L11;
    L16:
        Path r7 = new Path();
        r7.moveTo((this.f57531d + r3) + this.f57532e, 0.0f);
        r7.lineTo(this.f57529b, 0.0f);
        r7.lineTo(this.f57529b, this.f57530c);
        r7.lineTo((r3 - this.f57531d) + this.f57532e, this.f57530c);
        if (this.f57535h == true) goto L31;
        Bitmap r8 = this.f57534g;
        if (r8 != null) goto L25;
        return;
    L25:
        if (r8.isRecycled() == true) goto L41;
        a(r6, r7, this.f57534g);     // Catch: Exception -> L28
        return;
    L28:
        e = move-exception;
        e.printStackTrace();
        return;
    L41:
        return;
    L31:
        a(r6, r7);     // Catch: Exception -> L20
        return;
    L20:
        e = move-exception;
        e.printStackTrace();
        return;
    L11:
        if (r5.isRecycled() == true) goto L16;
        a(r6, r4, this.f57533f);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        e.printStackTrace();
        goto L16
    L35:
        a(r6, r4);     // Catch: Exception -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L16
    }

    private void b(Canvas r7) {
        float r3 = this.f57530c / 2.0f;
        Path r4 = new Path();
        r4.moveTo(0.0f, 0.0f);
        r4.lineTo(0.0f, (this.f57531d + r3) - this.f57532e);
        r4.lineTo(this.f57529b, (r3 - this.f57531d) - this.f57532e);
        r4.lineTo(this.f57529b, 0.0f);
        if (this.f57535h == true) goto L35;
        Bitmap r5 = this.f57533f;
        if (r5 != null) goto L11;
    L16:
        Path r6 = new Path();
        r6.moveTo(0.0f, (this.f57531d + r3) + this.f57532e);
        r6.lineTo(0.0f, this.f57530c);
        r6.lineTo(this.f57529b, this.f57530c);
        r6.lineTo(this.f57529b, (r3 - this.f57531d) + this.f57532e);
        if (this.f57535h == true) goto L31;
        Bitmap r8 = this.f57534g;
        if (r8 != null) goto L25;
        return;
    L25:
        if (r8.isRecycled() == true) goto L41;
        a(r7, r6, this.f57534g);     // Catch: Exception -> L28
        return;
    L28:
        e = move-exception;
        e.printStackTrace();
        return;
    L41:
        return;
    L31:
        a(r7, r6);     // Catch: Exception -> L20
        return;
    L20:
        e = move-exception;
        e.printStackTrace();
        return;
    L11:
        if (r5.isRecycled() == true) goto L16;
        a(r7, r4, this.f57533f);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        e.printStackTrace();
        goto L16
    L35:
        a(r7, r4);     // Catch: Exception -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L16
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas r3) {
        super.draw(r3);
        if (this.f57528a != 1) goto L6;
        b(r3);
        return;
    L6:
        a(r3);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    private a(b r3) {
        super(b.a(r3));
        this.f57535h = false;
        this.f57533f = b.b(r3);
        this.f57534g = b.c(r3);
        this.f57535h = b.d(r3);
        this.f57528a = b.e(r3);
        this.f57531d = b.f(r3);
        this.f57532e = b.g(r3);
        this.f57529b = b.h(r3);
        this.f57530c = b.i(r3);
        Paint r4 = new Paint();
        this.f57536i = r4;
        r4.setStyle(Paint.Style.FILL);
        this.f57536i.setAntiAlias(true);
        this.f57537j = new Matrix();
    }

    private void a(Canvas r4, Path r5, Bitmap r6) {
        if (r4 == null) goto L18;
        if (r5 == null) goto L19;
        if (r6 != null) goto L6;
        return;
    L6:
        if (r6.isRecycled() == false) goto L9;
        return;
    L9:
        if (r6.getWidth() != 0) goto L11;
    L16:
        Shader.TileMode r3 = Shader.TileMode.CLAMP;
        BitmapShader r7 = new BitmapShader(r6, r3, r3);
        r7.setLocalMatrix(this.f57537j);
        this.f57536i.setShader(r7);
        r4.drawPath(r5, this.f57536i);
        return;
    L11:
        if (r6.getHeight() == 0) goto L16;
        float r8 = Math.max(this.f57529b / r6.getWidth(), this.f57530c / r6.getHeight());
        if (this.f57537j != null) goto L15;
        this.f57537j = new Matrix();
    L15:
        this.f57537j.reset();
        this.f57537j.preScale(r8, r8);
        goto L16
    L19:
        return;
    }

    private void a(Canvas r3, Path r4) {
        this.f57536i.setColor(Color.parseColor("#40EAEAEA"));
        r3.drawPath(r4, this.f57536i);
    }

    public static b a() {
        return new b(null);
    }
}
