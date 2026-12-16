package com.malmstein.fenster;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a3\u0010\u000e\u001a\u00020\r*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroid/view/View;", "", CmcdData.STREAM_TYPE_LIVE, "(Landroid/view/View;)F", CampaignEx.JSON_KEY_AD_K, CmcdData.OBJECT_TYPE_MANIFEST, "j", "Lcom/malmstein/fenster/DraggableView$Mode;", "stickyAxis", "", "animated", "Lcom/malmstein/fenster/DraggableListener;", "draggableListener", "", "n", "(Landroid/view/View;Lcom/malmstein/fenster/DraggableView$Mode;ZLcom/malmstein/fenster/DraggableListener;)V", "texture_library_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MarginStartKt {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50315a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f50316b = null;

        static {
            int[] r3 = new int[DraggableView.Mode.values().length];
            r3[DraggableView.Mode.f50297b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L15
        L24:
            r3[DraggableView.Mode.f50298c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L16
        L30:
            r3[DraggableView.Mode.f50299d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L17
        L8:
            f50315a = r3;
            int[] r4 = new int[Draggable.STICKY.values().length];
            r4[Draggable.STICKY.f50282a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L18
        L26:
            r4[Draggable.STICKY.f50283b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L19
        L32:
            r4[Draggable.STICKY.f50284c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L20
        L22:
            r4[Draggable.STICKY.f50285d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L21
        L13:
            f50316b = r4;
        }
    }

    public static /* synthetic */ void a(DraggableListener r3, View r4, ValueAnimator r5) {
        p(r3, r4, r5);
    }

    public static /* synthetic */ void b(DraggableListener r3, View r4, ValueAnimator r5) {
        t(r3, r4, r5);
    }

    public static /* synthetic */ void c(DraggableListener r3, View r4, ValueAnimator r5) {
        r(r3, r4, r5);
    }

    public static /* synthetic */ void d(DraggableListener r3, View r4, ValueAnimator r5) {
        s(r3, r4, r5);
    }

    public static /* synthetic */ void e(DraggableListener r3, View r4, ValueAnimator r5) {
        q(r3, r4, r5);
    }

    public static /* synthetic */ void f(DraggableListener r3, View r4, ValueAnimator r5) {
        w(r3, r4, r5);
    }

    public static /* synthetic */ void g(DraggableListener r3, View r4, ValueAnimator r5) {
        u(r3, r4, r5);
    }

    public static /* synthetic */ void h(DraggableListener r3, View r4, ValueAnimator r5) {
        v(r3, r4, r5);
    }

    public static /* synthetic */ boolean i(float r3, float r4, Ref.FloatRef r5, Ref.FloatRef r6, Ref.FloatRef r7, Ref.FloatRef r8, float r9, float r10, DraggableListener r11, DraggableView.Mode r12, boolean r13, View r14, View r15, MotionEvent r16) {
        return o(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    }

    public static final float j(View r3) {
        Intrinsics.h(r3, "<this>");
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if ((r4 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) r4;
    L6:
        if (r5 == null) goto L8;
        int r6 = r5.bottomMargin;
    L10:
        return r6;
    L8:
        r6 = 0;
        goto L10
    L5:
        r5 = null;
        goto L6
    }

    public static final float k(View r3) {
        Intrinsics.h(r3, "<this>");
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if ((r4 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) r4;
    L6:
        if (r5 == null) goto L8;
        int r6 = r5.getMarginEnd();
    L10:
        return r6;
    L8:
        r6 = 0;
        goto L10
    L5:
        r5 = null;
        goto L6
    }

    public static final float l(View r3) {
        Intrinsics.h(r3, "<this>");
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if ((r4 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) r4;
    L6:
        if (r5 == null) goto L8;
        int r6 = r5.getMarginStart();
    L10:
        return r6;
    L8:
        r6 = 0;
        goto L10
    L5:
        r5 = null;
        goto L6
    }

    public static final float m(View r3) {
        Intrinsics.h(r3, "<this>");
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if ((r4 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) r4;
    L6:
        if (r5 == null) goto L8;
        int r6 = r5.topMargin;
    L10:
        return r6;
    L8:
        r6 = 0;
        goto L10
    L5:
        r5 = null;
        goto L6
    }

    public static final void n(final View r13, final DraggableView.Mode r14, final boolean r15, final DraggableListener r16) {
        Intrinsics.h(r13, "<this>");
        Intrinsics.h(r14, "stickyAxis");
        final Ref.FloatRef r5 = new Ref.FloatRef();
        final Ref.FloatRef r3 = new Ref.FloatRef();
        final Ref.FloatRef r6 = new Ref.FloatRef();
        final Ref.FloatRef r4 = new Ref.FloatRef();
        final float r7 = l(r13);
        final float r8 = m(r13);
        final float r9 = k(r13);
        final float r10 = j(r13);
        r13.setOnTouchListener(new b(r9, r10, r3, r4, r5, r6, r7, r8, r16, r14, r15, r13));
    }

    private static final boolean o(float r15, float r16, Ref.FloatRef r17, Ref.FloatRef r18, Ref.FloatRef r19, Ref.FloatRef r20, float r21, float r22, final DraggableListener r23, DraggableView.Mode r24, boolean r25, View r26, final View r27, MotionEvent r28) {
        Object r8 = r27.getParent();
        Intrinsics.f(r8, "null cannot be cast to non-null type android.view.View");
        View r9 = (View) r8;
        int r10 = r9.getHeight();
        int r11 = r9.getWidth();
        float r12 = (r11 - r27.getWidth()) - r15;
        int r13 = r11 / 2;
        float r14 = (r10 - r27.getHeight()) - r16;
        int r29 = r10 / 2;
        int r110 = r28.getActionMasked();
        if (r110 == 0) goto L54;
        if (r110 == 1) goto L11;
        if (r110 == 2) goto L8;
        return false;
    L8:
        r27.setX(Math.min(r12, Math.max(r21, r28.getRawX() + r17.f86627a)));
        r27.setY(Math.min(r14, Math.max(r22, r28.getRawY() + r18.f86627a)));
        if (r23 == null) goto L55;
        Intrinsics.e(r27);
        r23.onPositionChanged(r27);
    L55:
        return true;
    L11:
        int r3 = WhenMappings.f50315a[r24.ordinal()];
        if (r3 == 1) goto L42;
        if (r3 == 2) goto L34;
        if (r3 != 3) goto L50;
        if (r28.getRawX() < r13) goto L22;
        if (r25 == false) goto L21;
        r27.animate().x(r12).setDuration(250).setUpdateListener(new g(r23, r27)).start();
    L26:
        if (r28.getRawY() < r29) goto L30;
        if (r25 == false) goto L29;
        r27.animate().y(r14).setDuration(250).setUpdateListener(new i(r23, r27)).start();
        goto L50
    L29:
        r27.setY(r14);
        goto L50
    L30:
        if (r25 == false) goto L32;
        r27.animate().y(r22).setDuration(250).setUpdateListener(new j(r23, r27)).start();
        goto L50
    L32:
        r27.setY(r22);
        goto L50
    L21:
        r27.setX(r12);
        goto L26
    L22:
        if (r25 == false) goto L24;
        r27.animate().x(r21).setDuration(250).setUpdateListener(new h(r23, r27)).start();
    L24:
        r27.setX(r21);
    L50:
        if (Math.abs(r27.getX() - r19.f86627a) > 16.0f) goto L55;
        if (Math.abs(r27.getY() - r20.f86627a) > 16.0f) goto L55;
        r26.performClick();
        goto L55
    L34:
        if (r28.getRawY() < r29) goto L38;
        if (r25 == false) goto L37;
        r27.animate().y(r14).setDuration(250).setUpdateListener(new e(r23, r27)).start();
        goto L50
    L37:
        r27.setY(r14);
        goto L50
    L38:
        if (r25 == false) goto L40;
        r27.animate().y(r22).setDuration(250).setUpdateListener(new f(r23, r27)).start();
        goto L50
    L40:
        r27.setY(r22);
        goto L50
    L42:
        if (r28.getRawX() < r13) goto L46;
        if (r25 == false) goto L45;
        r27.animate().x(r12).setDuration(250).setUpdateListener(new c(r23, r27)).setListener(new MarginStartKt$setupDraggable$1$2()).start();
        goto L50
    L45:
        r27.setX(r12);
        goto L50
    L46:
        if (r25 == false) goto L48;
        r27.animate().x(r21).setDuration(250).setUpdateListener(new d(r23, r27)).start();
        goto L50
    L48:
        r27.setX(r21);
        goto L50
    L54:
        r17.f86627a = r27.getX() - r28.getRawX();
        r18.f86627a = r27.getY() - r28.getRawY();
        r19.f86627a = r27.getX();
        r20.f86627a = r27.getY();
        goto L55
    }

    private static final void p(DraggableListener r3, View r4, ValueAnimator r5) {
        Intrinsics.h(r5, "it");
        if (r3 == null) goto L6;
        Intrinsics.e(r4);
        r3.onPositionChanged(r4);
        return;
    }

    private static final void q(DraggableListener r3, View r4, ValueAnimator r5) {
        Intrinsics.h(r5, "it");
        if (r3 == null) goto L6;
        Intrinsics.e(r4);
        r3.onPositionChanged(r4);
        return;
    }

    private static final void r(DraggableListener r3, View r4, ValueAnimator r5) {
        Intrinsics.h(r5, "it");
        if (r3 == null) goto L6;
        Intrinsics.e(r4);
        r3.onPositionChanged(r4);
        return;
    }

    private static final void s(DraggableListener r3, View r4, ValueAnimator r5) {
        Intrinsics.h(r5, "it");
        if (r3 == null) goto L6;
        Intrinsics.e(r4);
        r3.onPositionChanged(r4);
        return;
    }

    private static final void t(DraggableListener r3, View r4, ValueAnimator r5) {
        Intrinsics.h(r5, "it");
        if (r3 == null) goto L6;
        Intrinsics.e(r4);
        r3.onPositionChanged(r4);
        return;
    }

    private static final void u(DraggableListener r3, View r4, ValueAnimator r5) {
        Intrinsics.h(r5, "it");
        if (r3 == null) goto L6;
        Intrinsics.e(r4);
        r3.onPositionChanged(r4);
        return;
    }

    private static final void v(DraggableListener r3, View r4, ValueAnimator r5) {
        Intrinsics.h(r5, "it");
        if (r3 == null) goto L6;
        Intrinsics.e(r4);
        r3.onPositionChanged(r4);
        return;
    }

    private static final void w(DraggableListener r3, View r4, ValueAnimator r5) {
        Intrinsics.h(r5, "it");
        if (r3 == null) goto L6;
        Intrinsics.e(r4);
        r3.onPositionChanged(r4);
        return;
    }
}
