package com.sothree.slidinguppanel;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.widget.ScrollerCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class ViewDragHelper {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Interpolator f79489w = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f79490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f79492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f79493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f79494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f79495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f79496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f79497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f79498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f79499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f79500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f79501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f79502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f79503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f79504o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f79505p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ScrollerCompat f79506q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Callback f79507r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f79508s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f79509t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ViewGroup f79510u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f79511v;

    /* JADX INFO: renamed from: com.sothree.slidinguppanel.ViewDragHelper$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewDragHelper f79512a;

        @Override // java.lang.Runnable
        public void run() {
            this.f79512a.D(0);
        }
    }

    public static abstract class Callback {
        public int a(View r3, int r4, int r5) {
            return 0;
        }

        public int b(View r3, int r4, int r5) {
            return 0;
        }

        public int c(int r3) {
            return r3;
        }

        public int d(View r3) {
            return 0;
        }

        public int e(View r3) {
            return 0;
        }

        public void f(int r3, int r4) {
        }

        public boolean g(int r3) {
            return false;
        }

        public void h(int r3, int r4) {
        }

        public void i(View r3, int r4) {
        }

        public void j(int r3) {
        }

        public void k(View r3, int r4, int r5, int r6, int r7) {
        }

        public void l(View r3, float r4, float r5) {
        }

        public abstract boolean m(View r3, int r4);
    }

    static {
        f79489w = new AnonymousClass1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.sothree.slidinguppanel.ViewDragHelper$Callback] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void A(float r3, float r4, int r5) {
        boolean r6 = d(r3, r4, r5, 1);
        ?? r7 = r6;
        if (d(r4, r3, r5, 4) == false) goto L5;
        r7 = (r6 ? 1 : 0) | 4;
    L5:
        ?? r8 = r7;
        if (d(r3, r4, r5, 2) == false) goto L8;
        r8 = (r7 == true ? 1 : 0) | 2;
    L8:
        ?? r9 = r8;
        if (d(r4, r3, r5, 8) == false) goto L11;
        r9 = (r8 == true ? 1 : 0) | 8;
    L11:
        if (r9 == 0) goto L14;
        int[] r10 = this.f79498i;
        r10[r5] = (r10[r5] | r9) == true ? 1 : 0;
        this.f79507r.f(r9, r5);
        return;
    }

    private void B(float r3, float r4, int r5) {
        p(r5);
        float[] r6 = this.f79493d;
        this.f79495f[r5] = r3;
        r6[r5] = r3;
        float[] r7 = this.f79494e;
        this.f79496g[r5] = r4;
        r7[r5] = r4;
        this.f79497h[r5] = s((int) r3, (int) r4);
        this.f79500k |= 1 << r5;
    }

    private void C(MotionEvent r9) {
        int r3 = MotionEventCompat.getPointerCount(r9);
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L14;
        int r5 = MotionEventCompat.getPointerId(r9, r4);
        float r6 = MotionEventCompat.getX(r9, r4);
        float r7 = MotionEventCompat.getY(r9, r4);
        float[] r8 = this.f79495f;
        if (r8 == null) goto L13;
        float[] r10 = this.f79496g;
        if (r10 == null) goto L13;
        if (r8.length <= r5) goto L13;
        if (r10.length <= r5) goto L13;
        r8[r5] = r6;
        r10[r5] = r7;
    L13:
        r4 = r4 + 1;
        goto L3
    }

    private boolean d(float r4, float r5, int r6, int r7) {
        float r8 = Math.abs(r4);
        float r9 = Math.abs(r5);
        if ((this.f79497h[r6] & r7) == r7) goto L5;
    L27:
        return false;
    L5:
        if ((this.f79505p & r7) == 0) goto L27;
        if ((this.f79499j[r6] & r7) == r7) goto L27;
        if ((this.f79498i[r6] & r7) == r7) goto L27;
        int r3 = this.f79491b;
        if (r8 > r3) goto L16;
        if (r9 <= r3) goto L27;
    L16:
        if (r8 >= (r9 * 0.5f)) goto L22;
        if (this.f79507r.g(r7) == false) goto L22;
        int[] r10 = this.f79499j;
        r10[r6] = r10[r6] | r7;
        return false;
    L22:
        if ((this.f79498i[r6] & r7) != 0) goto L27;
        if (r8 <= this.f79491b) goto L27;
        return true;
    }

    private boolean e(View r5, float r6, float r7) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (this.f79507r.d(r5) <= 0) goto L8;
        boolean r3 = true;
    L10:
        if (this.f79507r.e(r5) <= 0) goto L12;
        boolean r8 = true;
    L13:
        if (r3 == false) goto L19;
        if (r8 == false) goto L19;
        float r9 = (r6 * r6) + (r7 * r7);
        int r10 = this.f79491b;
        if (r9 <= (r10 * r10)) goto L18;
        return true;
    L18:
        return false;
    L19:
        if (r3 == true) goto L21;
        if (r8 == true) goto L26;
    L28:
        return false;
    L26:
        if (Math.abs(r7) <= this.f79491b) goto L28;
        return true;
    L21:
        if (Math.abs(r6) <= this.f79491b) goto L23;
        return true;
    L23:
        return false;
    L12:
        r8 = false;
        goto L13
    L8:
        r3 = false;
        goto L10
    }

    private float f(float r3, float r4, float r5) {
        float r6 = Math.abs(r3);
        if (r6 >= r4) goto L6;
        return 0.0f;
    L6:
        if (r6 > r5) goto L8;
        return r3;
    L8:
        if (r3 <= 0.0f) goto L11;
        return r5;
    L11:
        return -r5;
    }

    private int g(int r3, int r4, int r5) {
        int r6 = Math.abs(r3);
        if (r6 >= r4) goto L6;
        return 0;
    L6:
        if (r6 <= r5) goto L11;
        if (r3 <= 0) goto L10;
        return r5;
    L10:
        return -r5;
    L11:
        return r3;
    }

    private void h() {
        float[] r3 = this.f79493d;
        if (r3 != null) goto L5;
        return;
    L5:
        Arrays.fill(r3, 0.0f);
        Arrays.fill(this.f79494e, 0.0f);
        Arrays.fill(this.f79495f, 0.0f);
        Arrays.fill(this.f79496g, 0.0f);
        Arrays.fill(this.f79497h, 0);
        Arrays.fill(this.f79498i, 0);
        Arrays.fill(this.f79499j, 0);
        this.f79500k = 0;
    }

    private void i(int r3) {
        float[] r4 = this.f79493d;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.length <= r3) goto L10;
        r4[r3] = 0.0f;
        this.f79494e[r3] = 0.0f;
        this.f79495f[r3] = 0.0f;
        this.f79496g[r3] = 0.0f;
        this.f79497h[r3] = 0;
        this.f79498i[r3] = 0;
        this.f79499j[r3] = 0;
        int r5 = this.f79500k;
        this.f79500k = (~(1 << r3)) & r5;
        return;
    }

    private int j(int r4, int r5, int r6) {
        if (r4 != 0) goto L5;
        return 0;
    L5:
        int r3 = this.f79510u.getWidth();
        float r7 = r3 / 2;
        float r8 = r7 + (n(Math.min(1.0f, Math.abs(r4) / r3)) * r7);
        int r9 = Math.abs(r5);
        if (r9 <= 0) goto L8;
        int r10 = Math.round(Math.abs(r8 / r9) * 1000.0f) * 4;
    L10:
        return Math.min(r10, 600);
    L8:
        r10 = (int) (((Math.abs(r4) / r6) + 1.0f) * 256.0f);
        goto L10
    }

    private int k(View r7, int r8, int r9, int r10, int r11) {
        int r12 = g(r10, (int) this.f79503n, (int) this.f79502m);
        int r13 = g(r11, (int) this.f79503n, (int) this.f79502m);
        int r3 = Math.abs(r8);
        int r4 = Math.abs(r9);
        int r5 = Math.abs(r12);
        int r6 = Math.abs(r13);
        int r14 = r5 + r6;
        int r15 = r3 + r4;
        if (r12 == 0) goto L6;
        float r16 = r5;
        float r17 = r14;
    L5:
        float r18 = r16 / r17;
        if (r13 == 0) goto L10;
        float r19 = r6;
        float r20 = r14;
    L9:
        float r21 = r19 / r20;
        return (int) ((j(r8, r12, this.f79507r.d(r7)) * r18) + (j(r9, r13, this.f79507r.e(r7)) * r21));
    L10:
        r19 = r4;
        r20 = r15;
        goto L9
    L6:
        r16 = r3;
        r17 = r15;
        goto L5
    }

    private void m(float r4, float r5) {
        this.f79509t = true;
        this.f79507r.l(this.f79508s, r4, r5);
        this.f79509t = false;
        if (this.f79490a != 1) goto L6;
        D(0);
        return;
    }

    private float n(float r5) {
        return (float) Math.sin((float) (((double) (r5 - 0.5f)) * 0.4712389167638204d));
    }

    private void o(int r11, int r12, int r13, int r14) {
        int r3 = this.f79508s.getLeft();
        int r4 = this.f79508s.getTop();
        if (r13 == 0) goto L5;
        r11 = this.f79507r.a(this.f79508s, r11, r13);
        this.f79508s.offsetLeftAndRight(r11 - r3);
    L5:
        int r6 = r11;
        if (r14 == 0) goto L8;
        r12 = this.f79507r.b(this.f79508s, r12, r14);
        this.f79508s.offsetTopAndBottom(r12 - r4);
    L8:
        int r7 = r12;
        if (r13 != 0) goto L13;
        if (r14 != 0) goto L13;
        return;
    L13:
        Callback r5 = this.f79507r;
        View r8 = this.f79508s;
        r5.k(r8, r6, r7, r6 - r3, r7 - r4);
    }

    private void p(int r10) {
        float[] r3 = this.f79493d;
        if (r3 != null) goto L5;
    L8:
        int r11 = r10 + 1;
        float[] r4 = new float[r11];
        float[] r5 = new float[r11];
        float[] r6 = new float[r11];
        float[] r7 = new float[r11];
        int[] r8 = new int[r11];
        int[] r9 = new int[r11];
        int[] r12 = new int[r11];
        if (r3 == null) goto L11;
        System.arraycopy(r3, 0, r4, 0, r3.length);
        float[] r13 = this.f79494e;
        System.arraycopy(r13, 0, r5, 0, r13.length);
        float[] r14 = this.f79495f;
        System.arraycopy(r14, 0, r6, 0, r14.length);
        float[] r15 = this.f79496g;
        System.arraycopy(r15, 0, r7, 0, r15.length);
        int[] r16 = this.f79497h;
        System.arraycopy(r16, 0, r8, 0, r16.length);
        int[] r17 = this.f79498i;
        System.arraycopy(r17, 0, r9, 0, r17.length);
        int[] r18 = this.f79499j;
        System.arraycopy(r18, 0, r12, 0, r18.length);
    L11:
        this.f79493d = r4;
        this.f79494e = r5;
        this.f79495f = r6;
        this.f79496g = r7;
        this.f79497h = r8;
        this.f79498i = r9;
        this.f79499j = r12;
        return;
    L5:
        if (r3.length <= r10) goto L8;
    }

    private boolean r(int r11, int r12, int r13, int r14) {
        int r3 = this.f79508s.getLeft();
        int r4 = this.f79508s.getTop();
        int r5 = r11 - r3;
        int r6 = r12 - r4;
        if (r5 != 0) goto L7;
        if (r6 != 0) goto L7;
        this.f79506q.abortAnimation();
        D(0);
        return false;
    L7:
        int r15 = k(this.f79508s, r5, r6, r13, r14);
        this.f79506q.startScroll(r3, r4, r5, r6, r15);
        D(2);
        return true;
    }

    private int s(int r4, int r5) {
        if (r4 >= (this.f79510u.getLeft() + this.f79504o)) goto L5;
        int r3 = 1;
    L7:
        if (r5 >= (this.f79510u.getTop() + this.f79504o)) goto L10;
        r3 = r3 | 4;
    L10:
        if (r4 <= (this.f79510u.getRight() - this.f79504o)) goto L13;
        r3 = r3 | 2;
    L13:
        if (r5 > (this.f79510u.getBottom() - this.f79504o)) goto L15;
        return r3;
    L15:
        return r3 | 8;
    L5:
        r3 = 0;
        goto L7
    }

    private void z() {
        this.f79501l.computeCurrentVelocity(1000, this.f79502m);
        m(f(VelocityTrackerCompat.getXVelocity(this.f79501l, this.f79492c), this.f79503n, this.f79502m), f(VelocityTrackerCompat.getYVelocity(this.f79501l, this.f79492c), this.f79503n, this.f79502m));
    }

    void D(int r3) {
        if (this.f79490a == r3) goto L8;
        this.f79490a = r3;
        this.f79507r.j(r3);
        if (this.f79490a != 0) goto L9;
        this.f79508s = null;
        return;
    L9:
        return;
    }

    public boolean E(int r4, int r5) {
        if (this.f79509t == false) goto L7;
        return r(r4, r5, (int) VelocityTrackerCompat.getXVelocity(this.f79501l, this.f79492c), (int) VelocityTrackerCompat.getYVelocity(this.f79501l, this.f79492c));
    L7:
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    public boolean F(MotionEvent r10) {
        int r3 = MotionEventCompat.getActionMasked(r10);
        int r4 = MotionEventCompat.getActionIndex(r10);
        if (r3 != 0) goto L6;
        b();
    L6:
        if (this.f79501l != null) goto L8;
        this.f79501l = VelocityTracker.obtain();
    L8:
        this.f79501l.addMovement(r10);
        if (r3 == 0) goto L53;
        if (r3 == 1) goto L52;
        if (r3 != 2) goto L13;
        int r5 = MotionEventCompat.getPointerCount(r10);
        int r6 = 0;
    L30:
        if (r6 >= r5) goto L51;
        if (this.f79493d == null) goto L51;
        if (this.f79494e == null) goto L51;
        int r7 = MotionEventCompat.getPointerId(r10, r6);
        if (r7 >= this.f79493d.length) goto L50;
        if (r7 >= this.f79494e.length) goto L50;
        float r8 = MotionEventCompat.getX(r10, r6);
        float r9 = MotionEventCompat.getY(r10, r6);
        float r11 = r8 - this.f79493d[r7];
        float r12 = r9 - this.f79494e[r7];
        A(r11, r12, r7);
        if (this.f79490a == 1) goto L51;
        View r13 = q((int) this.f79493d[r7], (int) this.f79494e[r7]);
        if (r13 == null) goto L50;
        if (e(r13, r11, r12) == false) goto L50;
        if (H(r13, r7) == true) goto L51;
    L50:
        r6 = r6 + 1;
    L51:
        C(r10);
    L62:
        if (this.f79490a != 1) goto L64;
        return true;
    L64:
        return false;
    L13:
        if (r3 == 3) goto L52;
        if (r3 != 5) goto L17;
        int r14 = MotionEventCompat.getPointerId(r10, r4);
        float r15 = MotionEventCompat.getX(r10, r4);
        float r16 = MotionEventCompat.getY(r10, r4);
        B(r15, r16, r14);
        int r17 = this.f79490a;
        if (r17 != 0) goto L25;
        int r18 = this.f79497h[r14];
        int r19 = this.f79505p;
        if ((r18 & r19) == 0) goto L62;
        this.f79507r.h(r18 & r19, r14);
        goto L62
    L25:
        if (r17 != 2) goto L62;
        View r110 = q((int) r15, (int) r16);
        if (r110 != this.f79508s) goto L62;
        H(r110, r14);
        goto L62
    L17:
        if (r3 != 6) goto L62;
        i(MotionEventCompat.getPointerId(r10, r4));
    L52:
        b();
        goto L62
    L53:
        float r20 = r10.getX();
        float r21 = r10.getY();
        int r111 = MotionEventCompat.getPointerId(r10, 0);
        B(r20, r21, r111);
        View r22 = q((int) r20, (int) r21);
        if (r22 == this.f79508s) goto L56;
    L58:
        int r23 = this.f79497h[r111];
        int r24 = this.f79505p;
        if ((r23 & r24) == 0) goto L62;
        this.f79507r.h(r23 & r24, r111);
        goto L62
    L56:
        if (this.f79490a != 2) goto L58;
        H(r22, r111);
        goto L58
    }

    public boolean G(View r3, int r4, int r5) {
        this.f79508s = r3;
        this.f79492c = -1;
        return r(r4, r5, 0, 0);
    }

    boolean H(View r3, int r4) {
        if (r3 == this.f79508s) goto L5;
    L7:
        if (r3 != null) goto L9;
        return false;
    L9:
        if (this.f79507r.m(r3, r4) == false) goto L14;
        this.f79492c = r4;
        c(r3, r4);
        return true;
    L14:
        return false;
    L5:
        if (this.f79492c != r4) goto L7;
        return true;
    }

    public void a() {
        b();
        if (this.f79490a != 2) goto L5;
        int r3 = this.f79506q.getCurrX();
        int r4 = this.f79506q.getCurrY();
        this.f79506q.abortAnimation();
        int r5 = this.f79506q.getCurrX();
        int r6 = this.f79506q.getCurrY();
        this.f79507r.k(this.f79508s, r5, r6, r5 - r3, r6 - r4);
    L5:
        D(0);
    }

    public void b() {
        this.f79492c = -1;
        h();
        VelocityTracker r3 = this.f79501l;
        if (r3 == null) goto L6;
        r3.recycle();
        this.f79501l = null;
        return;
    }

    public void c(View r3, int r4) {
        if (r3.getParent() != this.f79510u) goto L7;
        this.f79508s = r3;
        this.f79492c = r4;
        this.f79507r.i(r3, r4);
        D(1);
        return;
    L7:
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f79510u + ")");
    }

    public boolean l(boolean r12) {
        if (this.f79508s != null) goto L6;
        return false;
    L6:
        if (this.f79490a != 2) goto L30;
        boolean r3 = this.f79506q.computeScrollOffset();
        int r7 = this.f79506q.getCurrX();
        int r8 = this.f79506q.getCurrY();
        int r9 = r7 - this.f79508s.getLeft();
        int r10 = r8 - this.f79508s.getTop();
        if (r3 == true) goto L12;
        if (r10 == 0) goto L12;
        this.f79508s.setTop(0);
        return true;
    L12:
        if (r9 == 0) goto L14;
        this.f79508s.offsetLeftAndRight(r9);
    L14:
        if (r10 == 0) goto L16;
        this.f79508s.offsetTopAndBottom(r10);
    L16:
        if (r9 != 0) goto L18;
        if (r10 != 0) goto L18;
    L19:
        if (r3 == true) goto L21;
    L25:
        if (r3 == true) goto L30;
        if (r12 == false) goto L28;
        this.f79510u.post(this.f79511v);
        goto L30
    L28:
        D(0);
        goto L30
    L21:
        if (r7 != this.f79506q.getFinalX()) goto L25;
        if (r8 != this.f79506q.getFinalY()) goto L25;
        this.f79506q.abortAnimation();
        r3 = this.f79506q.isFinished();
    L18:
        this.f79507r.k(this.f79508s, r7, r8, r9, r10);
    L30:
        if (this.f79490a != 2) goto L32;
        return true;
    L32:
        return false;
    }

    public View q(int r4, int r5) {
        int r3 = this.f79510u.getChildCount() - 1;
    L3:
        if (r3 < 0) goto L14;
        View r6 = this.f79510u.getChildAt(this.f79507r.c(r3));
        if (r4 < r6.getLeft()) goto L13;
        if (r4 >= r6.getRight()) goto L13;
        if (r5 < r6.getTop()) goto L13;
        if (r5 >= r6.getBottom()) goto L13;
        return r6;
    L13:
        r3 = r3 - 1;
        goto L3
    L14:
        return null;
    }

    public int t() {
        return this.f79491b;
    }

    public int u() {
        return this.f79490a;
    }

    public boolean v(int r3, int r4) {
        return x(this.f79508s, r3, r4);
    }

    public boolean w() {
        if (this.f79490a != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean x(View r3, int r4, int r5) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r4 >= r3.getLeft()) goto L8;
    L15:
        return false;
    L8:
        if (r4 >= r3.getRight()) goto L15;
        if (r5 < r3.getTop()) goto L15;
        if (r5 >= r3.getBottom()) goto L15;
        return true;
    }

    public void y(MotionEvent r9) {
        int r3 = MotionEventCompat.getActionMasked(r9);
        int r4 = MotionEventCompat.getActionIndex(r9);
        if (r3 != 0) goto L6;
        b();
    L6:
        if (this.f79501l != null) goto L8;
        this.f79501l = VelocityTracker.obtain();
    L8:
        this.f79501l.addMovement(r9);
        int r5 = 0;
        if (r3 != 0) goto L11;
        float r6 = r9.getX();
        float r7 = r9.getY();
        int r10 = MotionEventCompat.getPointerId(r9, 0);
        View r8 = q((int) r6, (int) r7);
        B(r6, r7, r10);
        H(r8, r10);
        int r11 = this.f79497h[r10];
        int r12 = this.f79505p;
        if ((r11 & r12) == 0) goto L95;
        this.f79507r.h(r11 & r12, r10);
        return;
    L95:
        return;
    L11:
        if (r3 == 1) goto L75;
        if (r3 == 2) goto L58;
        if (r3 == 3) goto L53;
        if (r3 != 5) goto L19;
        int r13 = MotionEventCompat.getPointerId(r9, r4);
        float r14 = MotionEventCompat.getX(r9, r4);
        float r15 = MotionEventCompat.getY(r9, r4);
        B(r14, r15, r13);
        if (this.f79490a != 0) goto L49;
        H(q((int) r14, (int) r15), r13);
        int r16 = this.f79497h[r13];
        int r17 = this.f79505p;
        if ((r16 & r17) == 0) goto L93;
        this.f79507r.h(r16 & r17, r13);
        return;
    L93:
        return;
    L49:
        if (v((int) r14, (int) r15) == false) goto L94;
        H(this.f79508s, r13);
        return;
    L94:
        return;
    L19:
        if (r3 != 6) goto L96;
        int r18 = MotionEventCompat.getPointerId(r9, r4);
        if (this.f79490a == 1) goto L24;
    L40:
        i(r18);
        return;
    L24:
        if (r18 != this.f79492c) goto L40;
        int r19 = MotionEventCompat.getPointerCount(r9);
    L27:
        if (r5 >= r19) goto L37;
        int r20 = MotionEventCompat.getPointerId(r9, r5);
        if (r20 == this.f79492c) goto L36;
        View r21 = q((int) MotionEventCompat.getX(r9, r5), (int) MotionEventCompat.getY(r9, r5));
        View r22 = this.f79508s;
        if (r21 != r22) goto L36;
        if (H(r22, r20) == false) goto L36;
        int r23 = this.f79492c;
    L38:
        if (r23 != (-1)) goto L40;
        z();
    L36:
        r5 = r5 + 1;
        goto L27
    L37:
        r23 = -1;
        goto L38
    L96:
        return;
    L53:
        if (this.f79490a != 1) goto L55;
        m(0.0f, 0.0f);
    L55:
        b();
        return;
    L58:
        if (this.f79490a != 1) goto L61;
        int r24 = MotionEventCompat.findPointerIndex(r9, this.f79492c);
        float r25 = MotionEventCompat.getX(r9, r24);
        float r26 = MotionEventCompat.getY(r9, r24);
        float[] r27 = this.f79495f;
        int r28 = this.f79492c;
        int r29 = (int) (r25 - r27[r28]);
        int r30 = (int) (r26 - this.f79496g[r28]);
        o(this.f79508s.getLeft() + r29, this.f79508s.getTop() + r30, r29, r30);
        C(r9);
        return;
    L61:
        int r31 = MotionEventCompat.getPointerCount(r9);
    L62:
        if (r5 >= r31) goto L72;
        int r32 = MotionEventCompat.getPointerId(r9, r5);
        float r33 = MotionEventCompat.getX(r9, r5);
        float r34 = MotionEventCompat.getY(r9, r5);
        float r35 = r33 - this.f79493d[r32];
        float r36 = r34 - this.f79494e[r32];
        A(r35, r36, r32);
        if (this.f79490a == 1) goto L72;
        View r37 = q((int) this.f79493d[r32], (int) this.f79494e[r32]);
        if (e(r37, r35, r36) == false) goto L71;
        if (H(r37, r32) == true) goto L72;
    L71:
        r5 = r5 + 1;
    L72:
        C(r9);
        return;
    L75:
        if (this.f79490a != 1) goto L77;
        z();
    L77:
        b();
    }
}
