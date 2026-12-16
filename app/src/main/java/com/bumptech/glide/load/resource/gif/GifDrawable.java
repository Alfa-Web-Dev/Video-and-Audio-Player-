package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.util.Preconditions;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GifDrawable extends Drawable implements GifFrameLoader.FrameCallback, Animatable, Animatable2Compat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GifState f25271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f25272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f25274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f25275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f25276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f25277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f25278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f25279i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f25280j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f25281k;

    static final class GifState extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final GifFrameLoader f25282a;

        GifState(GifFrameLoader r3) {
            this.f25282a = r3;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources r3) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new GifDrawable(this);
        }
    }

    public GifDrawable(Context r9, GifDecoder r10, Transformation r11, int r12, int r13, Bitmap r14) {
        this(new GifState(new GifFrameLoader(Glide.c(r9), r10, r12, r13, r11, r14)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback b() {
        Drawable.Callback r3 = getCallback();
    L4:
        if ((r3 instanceof Drawable) == false) goto L6;
        r3 = ((Drawable) r3).getCallback();
        goto L4
    L6:
        return r3;
    }

    private Rect d() {
        if (this.f25280j != null) goto L6;
        this.f25280j = new Rect();
    L6:
        return this.f25280j;
    }

    private Paint h() {
        if (this.f25279i != null) goto L6;
        this.f25279i = new Paint(2);
    L6:
        return this.f25279i;
    }

    private void j() {
        List r3 = this.f25281k;
        if (r3 == null) goto L7;
        int r4 = r3.size();
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L9;
        ((Animatable2Compat.AnimationCallback) this.f25281k.get(r5)).onAnimationEnd(this);
        r5 = r5 + 1;
        goto L5
    L9:
        return;
    }

    private void l() {
        this.f25276f = 0;
    }

    private void n() {
        Preconditions.a(!this.f25274d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f25271a.f25282a.f() != 1) goto L7;
        invalidateSelf();
        return;
    L7:
        if (this.f25272b == true) goto L10;
        this.f25272b = true;
        this.f25271a.f25282a.r(this);
        invalidateSelf();
        return;
    }

    private void o() {
        this.f25272b = false;
        this.f25271a.f25282a.s(this);
    }

    @Override // com.bumptech.glide.load.resource.gif.GifFrameLoader.FrameCallback
    public void a() {
        if (b() != null) goto L6;
        stop();
        invalidateSelf();
        return;
    L6:
        invalidateSelf();
        if (g() != (f() - 1)) goto L9;
        this.f25276f++;
    L9:
        int r3 = this.f25277g;
        if (r3 != (-1)) goto L12;
        return;
    L12:
        if (this.f25276f < r3) goto L16;
        j();
        stop();
        return;
    }

    public ByteBuffer c() {
        return this.f25271a.f25282a.b();
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void clearAnimationCallbacks() {
        List r3 = this.f25281k;
        if (r3 == null) goto L6;
        r3.clear();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r6) {
        if (this.f25274d == false) goto L6;
        return;
    L6:
        if (this.f25278h == false) goto L8;
        Gravity.apply(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
        this.f25278h = false;
    L8:
        r6.drawBitmap(this.f25271a.f25282a.c(), null, d(), h());
    }

    public Bitmap e() {
        return this.f25271a.f25282a.e();
    }

    public int f() {
        return this.f25271a.f25282a.f();
    }

    public int g() {
        return this.f25271a.f25282a.d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f25271a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f25271a.f25282a.h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f25271a.f25282a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f25271a.f25282a.j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f25272b;
    }

    public void k() {
        this.f25274d = true;
        this.f25271a.f25282a.a();
    }

    public void m(Transformation r3, Bitmap r4) {
        this.f25271a.f25282a.o(r3, r4);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r3) {
        super.onBoundsChange(r3);
        this.f25278h = true;
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public void registerAnimationCallback(Animatable2Compat.AnimationCallback r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.f25281k != null) goto L7;
        this.f25281k = new ArrayList();
    L7:
        this.f25281k.add(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        h().setAlpha(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        h().setColorFilter(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean r3, boolean r4) {
        Preconditions.a(!this.f25274d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f25275e = r3;
        if (r3 == true) goto L6;
        o();
    L9:
        return super.setVisible(r3, r4);
    L6:
        if (this.f25273c == false) goto L9;
        n();
        goto L9
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f25273c = true;
        l();
        if (this.f25275e == false) goto L6;
        n();
        return;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f25273c = false;
        o();
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public boolean unregisterAnimationCallback(Animatable2Compat.AnimationCallback r3) {
        List r4 = this.f25281k;
        if (r4 == null) goto L8;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r4.remove(r3);
    L8:
        return false;
    }

    GifDrawable(GifState r3) {
        this.f25275e = true;
        this.f25277g = -1;
        this.f25271a = (GifState) Preconditions.d(r3);
    }
}
