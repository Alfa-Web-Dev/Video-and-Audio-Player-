package com.airbnb.lottie.animation.keyframe;

import android.view.animation.Interpolator;
import com.airbnb.lottie.L;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseKeyframeAnimation<K, A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f22680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KeyframesWrapper f22682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f22683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected LottieValueCallback f22684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f22685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f22686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f22687h;

    /* JADX INFO: renamed from: com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public interface AnimationListener {
        void d();
    }

    private static final class EmptyKeyframeWrapper<T> implements KeyframesWrapper<T> {
        private EmptyKeyframeWrapper() {
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public Keyframe a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public float b() {
            return 0.0f;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public boolean c(float r3) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public boolean d(float r3) {
            return false;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public float e() {
            return 1.0f;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public boolean isEmpty() {
            return true;
        }

        /* synthetic */ EmptyKeyframeWrapper(AnonymousClass1 r3) {
            this();
        }
    }

    private interface KeyframesWrapper<T> {
        Keyframe a();

        float b();

        boolean c(float r3);

        boolean d(float r3);

        float e();

        boolean isEmpty();
    }

    private static final class KeyframesWrapperImpl<T> implements KeyframesWrapper<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f22688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Keyframe f22689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Keyframe f22690c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f22691d;

        KeyframesWrapperImpl(List r3) {
            this.f22690c = null;
            this.f22691d = -1.0f;
            this.f22688a = r3;
            this.f22689b = f(0.0f);
        }

        private Keyframe f(float r5) {
            List r3 = this.f22688a;
            Keyframe r4 = (Keyframe) r3.get(r3.size() - 1);
            if (r5 < r4.f()) goto L5;
            return r4;
        L5:
            int r6 = this.f22688a.size() - 2;
        L6:
            if (r6 < 1) goto L15;
            Keyframe r7 = (Keyframe) this.f22688a.get(r6);
            if (this.f22689b == r7) goto L13;
            if (r7.a(r5) == false) goto L13;
            return r7;
        L13:
            r6 = r6 - 1;
            goto L6
        L15:
            return (Keyframe) this.f22688a.get(0);
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public Keyframe a() {
            return this.f22689b;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public float b() {
            return ((Keyframe) this.f22688a.get(0)).f();
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public boolean c(float r3) {
            Keyframe r4 = this.f22690c;
            Keyframe r5 = this.f22689b;
            if (r4 == r5) goto L5;
        L8:
            this.f22690c = r5;
            this.f22691d = r3;
            return false;
        L5:
            if (this.f22691d != r3) goto L8;
            return true;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public boolean d(float r3) {
            if (this.f22689b.a(r3) == true) goto L5;
            this.f22689b = f(r3);
            return true;
        L5:
            return !this.f22689b.i();
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public float e() {
            List r3 = this.f22688a;
            return ((Keyframe) r3.get(r3.size() - 1)).c();
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public boolean isEmpty() {
            return false;
        }
    }

    private static final class SingleKeyframeWrapper<T> implements KeyframesWrapper<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Keyframe f22692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f22693b;

        SingleKeyframeWrapper(List r3) {
            this.f22693b = -1.0f;
            this.f22692a = (Keyframe) r3.get(0);
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public Keyframe a() {
            return this.f22692a;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public float b() {
            return this.f22692a.f();
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public boolean c(float r3) {
            if (this.f22693b != r3) goto L6;
            return true;
        L6:
            this.f22693b = r3;
            return false;
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public boolean d(float r3) {
            return !this.f22692a.i();
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public float e() {
            return this.f22692a.c();
        }

        @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.KeyframesWrapper
        public boolean isEmpty() {
            return false;
        }
    }

    BaseKeyframeAnimation(List r3) {
        this.f22680a = new ArrayList(1);
        this.f22681b = false;
        this.f22683d = 0.0f;
        this.f22685f = null;
        this.f22686g = -1.0f;
        this.f22687h = -1.0f;
        this.f22682c = q(r3);
    }

    private float g() {
        if (this.f22686g != (-1.0f)) goto L6;
        this.f22686g = this.f22682c.b();
    L6:
        return this.f22686g;
    }

    private static KeyframesWrapper q(List r3) {
        if (r3.isEmpty() == false) goto L7;
        return new EmptyKeyframeWrapper(null);
    L7:
        if (r3.size() != 1) goto L11;
        return new SingleKeyframeWrapper(r3);
    L11:
        return new KeyframesWrapperImpl(r3);
    }

    public void a(AnimationListener r3) {
        this.f22680a.add(r3);
    }

    protected Keyframe b() {
        if (L.h() == false) goto L5;
        L.b("BaseKeyframeAnimation#getCurrentKeyframe");
    L5:
        Keyframe r3 = this.f22682c.a();
        if (L.h() == false) goto L8;
        L.c("BaseKeyframeAnimation#getCurrentKeyframe");
    L8:
        return r3;
    }

    float c() {
        if (this.f22687h != (-1.0f)) goto L6;
        this.f22687h = this.f22682c.e();
    L6:
        return this.f22687h;
    }

    protected float d() {
        Keyframe r3 = b();
        if (r3 != null) goto L5;
        return 0.0f;
    L5:
        if (r3.i() == true) goto L13;
        Interpolator r4 = r3.f23311d;
        if (r4 != null) goto L10;
        return 0.0f;
    L10:
        return r4.getInterpolation(e());
    L13:
        return 0.0f;
    }

    float e() {
        if (this.f22681b == false) goto L5;
        return 0.0f;
    L5:
        Keyframe r3 = b();
        if (r3.i() == false) goto L9;
        return 0.0f;
    L9:
        return (this.f22683d - r3.f()) / (r3.c() - r3.f());
    }

    public float f() {
        return this.f22683d;
    }

    public Object h() {
        float r3 = e();
        if (this.f22684e == null) goto L5;
    L10:
        Keyframe r4 = b();
        Interpolator r5 = r4.f23312e;
        if (r5 != null) goto L13;
    L15:
        Object r6 = i(r4, d());
    L16:
        this.f22685f = r6;
        return r6;
    L13:
        if (r4.f23313f == null) goto L15;
        r6 = j(r4, r3, r5.getInterpolation(r3), r4.f23313f.getInterpolation(r3));
        goto L16
    L5:
        if (this.f22682c.c(r3) == false) goto L10;
        if (p() == true) goto L10;
        return this.f22685f;
    }

    abstract Object i(Keyframe r3, float r4);

    protected Object j(Keyframe r3, float r4, float r5, float r6) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public boolean k() {
        if (this.f22684e == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void l() {
        if (L.h() == false) goto L5;
        L.b("BaseKeyframeAnimation#notifyListeners");
    L5:
        int r3 = 0;
    L7:
        if (r3 >= this.f22680a.size()) goto L10;
        ((AnimationListener) this.f22680a.get(r3)).d();
        r3 = r3 + 1;
        goto L7
    L10:
        if (L.h() == false) goto L14;
        L.c("BaseKeyframeAnimation#notifyListeners");
        return;
    }

    public void m() {
        this.f22681b = true;
    }

    public void n(float r3) {
        if (L.h() == false) goto L6;
        L.b("BaseKeyframeAnimation#setProgress");
    L6:
        if (this.f22682c.isEmpty() == false) goto L12;
        if (L.h() == false) goto L30;
        L.c("BaseKeyframeAnimation#setProgress");
        return;
    L30:
        return;
    L12:
        if (r3 >= g()) goto L15;
        r3 = g();
    L18:
        if (r3 == this.f22683d) goto L20;
        this.f22683d = r3;
        if (this.f22682c.d(r3) == false) goto L27;
        l();
    L27:
        if (L.h() == false) goto L32;
        L.c("BaseKeyframeAnimation#setProgress");
        return;
    L32:
        return;
    L20:
        if (L.h() == false) goto L31;
        L.c("BaseKeyframeAnimation#setProgress");
        return;
    L31:
        return;
    L15:
        if (r3 <= c()) goto L18;
        r3 = c();
        goto L18
    }

    public void o(LottieValueCallback r3) {
        LottieValueCallback r4 = this.f22684e;
        if (r4 == null) goto L5;
        r4.c(null);
    L5:
        this.f22684e = r3;
        if (r3 == null) goto L9;
        r3.c(this);
        return;
    }

    protected boolean p() {
        return false;
    }
}
