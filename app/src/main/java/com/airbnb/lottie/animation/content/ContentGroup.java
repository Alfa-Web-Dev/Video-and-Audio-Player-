package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.DropShadow;
import com.airbnb.lottie.utils.OffscreenLayer;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ContentGroup implements DrawingContent, PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OffscreenLayer.ComposeOp f22548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f22549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final OffscreenLayer f22550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f22551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f22552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f22553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f22554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f22555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f22556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LottieDrawable f22557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f22558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TransformKeyframeAnimation f22559l;

    public ContentGroup(LottieDrawable r8, BaseLayer r9, ShapeGroup r10, LottieComposition r11) {
        this(r8, r9, r10.c(), r10.d(), c(r8, r11, r9, r10.b()), j(r10.b()));
    }

    private static List c(LottieDrawable r3, LottieComposition r4, BaseLayer r5, List r6) {
        ArrayList r7 = new ArrayList(r6.size());
        int r8 = 0;
    L4:
        if (r8 >= r6.size()) goto L9;
        Content r9 = ((ContentModel) r6.get(r8)).a(r3, r4, r5);
        if (r9 == null) goto L8;
        r7.add(r9);
    L8:
        r8 = r8 + 1;
        goto L4
    L9:
        return r7;
    }

    static AnimatableTransform j(List r3) {
        int r4 = 0;
    L4:
        if (r4 >= r3.size()) goto L10;
        ContentModel r5 = (ContentModel) r3.get(r4);
        if ((r5 instanceof AnimatableTransform) == true) goto L8;
        r4 = r4 + 1;
        goto L4
    L8:
        return (AnimatableTransform) r5;
    L10:
        return null;
    }

    private boolean n() {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= this.f22556i.size()) goto L12;
        if ((this.f22556i.get(r3) instanceof DrawingContent) == false) goto L11;
        r4 = r4 + 1;
        if (r4 < 2) goto L11;
        return true;
    L11:
        r3 = r3 + 1;
        goto L4
    L12:
        return false;
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void b(RectF r4, Matrix r5, boolean r6) {
        this.f22551d.set(r5);
        TransformKeyframeAnimation r7 = this.f22559l;
        if (r7 == null) goto L5;
        this.f22551d.preConcat(r7.f());
    L5:
        this.f22553f.set(0.0f, 0.0f, 0.0f, 0.0f);
        int r8 = this.f22556i.size() - 1;
    L6:
        if (r8 < 0) goto L11;
        Content r3 = (Content) this.f22556i.get(r8);
        if ((r3 instanceof DrawingContent) == false) goto L10;
        ((DrawingContent) r3).b(this.f22553f, this.f22551d, r6);
        r4.union(this.f22553f);
    L10:
        r8 = r8 - 1;
        goto L6
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void d() {
        this.f22557j.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void e(List r4, List r5) {
        ArrayList r6 = new ArrayList(r4.size() + this.f22556i.size());
        r6.addAll(r4);
        int r7 = this.f22556i.size() - 1;
    L3:
        if (r7 < 0) goto L5;
        Content r3 = (Content) this.f22556i.get(r7);
        r3.e(r6, this.f22556i.subList(0, r7));
        r6.add(r3);
        r7 = r7 - 1;
        goto L3
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void g(Object r3, LottieValueCallback r4) {
        TransformKeyframeAnimation r5 = this.f22559l;
        if (r5 == null) goto L6;
        r5.c(r3, r4);
        return;
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.f22554g;
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        this.f22551d.reset();
        TransformKeyframeAnimation r3 = this.f22559l;
        if (r3 == null) goto L5;
        this.f22551d.set(r3.f());
    L5:
        this.f22552e.reset();
        if (this.f22555h == true) goto L8;
        int r4 = this.f22556i.size() - 1;
    L10:
        if (r4 < 0) goto L16;
        Content r5 = (Content) this.f22556i.get(r4);
        if ((r5 instanceof PathContent) == false) goto L14;
        this.f22552e.addPath(((PathContent) r5).getPath(), this.f22551d);
    L14:
        r4 = r4 - 1;
        goto L10
    L16:
        return this.f22552e;
    L8:
        return this.f22552e;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void h(KeyPath r4, int r5, List r6, KeyPath r7) {
        if (r4.g(getName(), r5) == true) goto L8;
        if ("__container".equals(getName()) == true) goto L8;
        return;
    L8:
        if ("__container".equals(getName()) == true) goto L13;
        r7 = r7.a(getName());
        if (r4.c(getName(), r5) == false) goto L13;
        r6.add(r7.i(this));
    L13:
        if (r4.h(getName(), r5) == false) goto L21;
        int r8 = r5 + r4.e(getName(), r5);
        int r3 = 0;
    L16:
        if (r3 >= this.f22556i.size()) goto L26;
        Content r9 = (Content) this.f22556i.get(r3);
        if ((r9 instanceof KeyPathElement) == false) goto L20;
        ((KeyPathElement) r9).h(r4, r8, r6, r7);
    L20:
        r3 = r3 + 1;
        goto L16
    L26:
        return;
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void i(Canvas r6, Matrix r7, int r8, DropShadow r9) {
        if (this.f22555h == true) goto L48;
        this.f22551d.set(r7);
        TransformKeyframeAnimation r3 = this.f22559l;
        if (r3 == null) goto L12;
        this.f22551d.preConcat(r3.f());
        if (this.f22559l.h() != null) goto L10;
        int r4 = 100;
    L11:
        r8 = (int) ((((r4 / 100.0f) * r8) / 255.0f) * 255.0f);
        goto L12
    L10:
        r4 = ((Integer) this.f22559l.h().h()).intValue();
    L12:
        int r5 = 255;
        if (this.f22557j.e0() == true) goto L15;
    L17:
        if (r9 != null) goto L19;
    L23:
        boolean r10 = false;
    L24:
        if (r10 == true) goto L27;
        r5 = r8;
    L27:
        if (r10 == false) goto L33;
        this.f22549b.set(0.0f, 0.0f, 0.0f, 0.0f);
        b(this.f22549b, r7, true);
        OffscreenLayer.ComposeOp r11 = this.f22548a;
        r11.f23291a = r8;
        if (r9 == null) goto L31;
        r9.b(r11);
        r9 = null;
    L32:
        r6 = this.f22550c.i(r6, this.f22549b, this.f22548a);
    L35:
        int r12 = this.f22556i.size() - 1;
    L36:
        if (r12 < 0) goto L41;
        Object r13 = this.f22556i.get(r12);
        if ((r13 instanceof DrawingContent) == false) goto L40;
        ((DrawingContent) r13).i(r6, this.f22551d, r5, r9);
    L40:
        r12 = r12 - 1;
        goto L36
    L41:
        if (r10 == false) goto L47;
        this.f22550c.e();
        return;
    L47:
        return;
    L31:
        r11.f23294d = null;
        goto L32
    L33:
        if (r9 == null) goto L35;
        DropShadow r14 = new DropShadow(r9);
        r14.i(r5);
        r9 = r14;
        goto L35
    L19:
        if (this.f22557j.f0() == false) goto L23;
        if (n() == false) goto L23;
    L22:
        r10 = true;
        goto L24
    L15:
        if (n() == false) goto L17;
        if (r8 != 255) goto L22;
    }

    public List k() {
        return this.f22556i;
    }

    List l() {
        if (this.f22558k != null) goto L12;
        this.f22558k = new ArrayList();
        int r3 = 0;
    L6:
        if (r3 >= this.f22556i.size()) goto L12;
        Content r4 = (Content) this.f22556i.get(r3);
        if ((r4 instanceof PathContent) == false) goto L10;
        this.f22558k.add((PathContent) r4);
    L10:
        r3 = r3 + 1;
    L12:
        return this.f22558k;
    }

    Matrix m() {
        TransformKeyframeAnimation r3 = this.f22559l;
        if (r3 != null) goto L5;
        this.f22551d.reset();
        return this.f22551d;
    L5:
        return r3.f();
    }

    ContentGroup(LottieDrawable r3, BaseLayer r4, String r5, boolean r6, List r7, AnimatableTransform r8) {
        this.f22548a = new OffscreenLayer.ComposeOp();
        this.f22549b = new RectF();
        this.f22550c = new OffscreenLayer();
        this.f22551d = new Matrix();
        this.f22552e = new Path();
        this.f22553f = new RectF();
        this.f22554g = r5;
        this.f22557j = r3;
        this.f22555h = r6;
        this.f22556i = r7;
        if (r8 == null) goto L5;
        TransformKeyframeAnimation r9 = r8.b();
        this.f22559l = r9;
        r9.a(r4);
        this.f22559l.b(this);
    L5:
        ArrayList r10 = new ArrayList();
        int r11 = r7.size() - 1;
    L6:
        if (r11 < 0) goto L11;
        Content r12 = (Content) r7.get(r11);
        if ((r12 instanceof GreedyContent) == false) goto L10;
        r10.add((GreedyContent) r12);
    L10:
        r11 = r11 - 1;
        goto L6
    L11:
        int r13 = r10.size() - 1;
    L12:
        if (r13 < 0) goto L14;
        ((GreedyContent) r10.get(r13)).c(r7.listIterator(r7.size()));
        r13 = r13 - 1;
        goto L12
    }
}
