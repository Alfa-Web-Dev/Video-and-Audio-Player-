package com.isseiaoki.simplecropview.crop.horizontalwheel;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l0.a;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001?B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010!J1\u0010'\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u001a2\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J1\u0010+\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u001a2\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020$H\u0016¢\u0006\u0004\b+\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00101R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00104R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00106R\u0016\u00108\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00107R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010:R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010=¨\u0006@"}, d2 = {"Lcom/isseiaoki/simplecropview/crop/horizontalwheel/TouchHandler;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Lcom/isseiaoki/simplecropview/crop/horizontalwheel/HorizontalWheelView;", "view", "<init>", "(Lcom/isseiaoki/simplecropview/crop/horizontalwheel/HorizontalWheelView;)V", "", "newState", "", "j", "(I)V", "", "angle", "d", "(D)D", "endAngle", "g", "(D)V", "Lcom/isseiaoki/simplecropview/crop/horizontalwheel/HorizontalWheelView$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, CmcdData.STREAMING_FORMAT_HLS, "(Lcom/isseiaoki/simplecropview/crop/horizontalwheel/HorizontalWheelView$Listener;)V", "", "snapToMarks", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Z)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "f", "(Landroid/view/MotionEvent;)Z", "e", "onDown", "c", "()V", "e1", "e2", "", "distanceX", "distanceY", "onScroll", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z", "velocityX", "velocityY", "onFling", "a", "Lcom/isseiaoki/simplecropview/crop/horizontalwheel/HorizontalWheelView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/isseiaoki/simplecropview/crop/horizontalwheel/HorizontalWheelView$Listener;", "Landroid/view/GestureDetector;", "Landroid/view/GestureDetector;", "gestureDetector", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "settlingAnimator", "Z", "I", "scrollState", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "flingAnimatorListener", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator$AnimatorListener;", "animatorListener", "Companion", "cropLibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TouchHandler extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Companion f50149i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Interpolator f50150j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HorizontalWheelView f50151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HorizontalWheelView.Listener f50152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private GestureDetector f50153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ValueAnimator f50154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f50155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f50156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ValueAnimator.AnimatorUpdateListener f50157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Animator.AnimatorListener f50158h;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/isseiaoki/simplecropview/crop/horizontalwheel/TouchHandler$Companion;", "", "<init>", "()V", "SCROLL_ANGLE_MULTIPLIER", "", "FLING_ANGLE_MULTIPLIER", "SETTLING_DURATION_MULTIPLIER", "", "INTERPOLATOR", "Landroid/view/animation/Interpolator;", "cropLibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f50149i = new Companion(null);
        f50150j = new DecelerateInterpolator(2.5f);
    }

    public TouchHandler(HorizontalWheelView r3) {
        Intrinsics.h(r3, "view");
        this.f50151a = r3;
        this.f50157g = new a(this);
        this.f50158h = new TouchHandler$animatorListener$1(this);
        this.f50153c = new GestureDetector(r3.getContext(), this);
    }

    public static /* synthetic */ void a(TouchHandler r3, ValueAnimator r4) {
        e(r3, r4);
    }

    public static final /* synthetic */ void b(TouchHandler r3, int r4) {
        r3.j(r4);
    }

    private final double d(double r5) {
        Integer r3 = this.f50151a.getMarksCount();
        Intrinsics.e(r3);
        double r4 = 6.283185307179586d / ((double) r3.intValue());
        return Math.round(r5 / r4) * r4;
    }

    private static final void e(TouchHandler r3, ValueAnimator r4) {
        Intrinsics.h(r4, "animation");
        HorizontalWheelView r5 = r3.f50151a;
        Object r6 = r4.getAnimatedValue();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Float");
        r5.setRadiansAngle(((Float) r6).floatValue());
    }

    private final void g(double r8) {
        j(2);
        double r3 = this.f50151a.getRadiansAngle();
        ValueAnimator r9 = ValueAnimator.ofFloat(new float[]{(float) r3, (float) r8}).setDuration((int) (Math.abs(r3 - r8) * ((double) 1000)));
        this.f50154d = r9;
        if (r9 == null) goto L5;
        r9.setInterpolator(f50150j);
    L5:
        ValueAnimator r10 = this.f50154d;
        if (r10 == null) goto L8;
        r10.addUpdateListener(this.f50157g);
    L8:
        ValueAnimator r11 = this.f50154d;
        if (r11 == null) goto L11;
        r11.addListener(this.f50158h);
    L11:
        ValueAnimator r12 = this.f50154d;
        if (r12 == null) goto L15;
        r12.start();
        return;
    }

    private final void j(int r3) {
        HorizontalWheelView.Listener r4 = this.f50152b;
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.f50156f == r3) goto L9;
        this.f50156f = r3;
        Intrinsics.e(r4);
        r4.b(r3);
        return;
    }

    public final void c() {
        if (this.f50156f != 2) goto L6;
        ValueAnimator r3 = this.f50154d;
        Intrinsics.e(r3);
        r3.cancel();
        return;
    }

    public final boolean f(MotionEvent r4) {
        Intrinsics.h(r4, NotificationCompat.CATEGORY_EVENT);
        GestureDetector r3 = this.f50153c;
        if (r3 == null) goto L5;
        r3.onTouchEvent(r4);
    L5:
        int r5 = r4.getActionMasked();
        if (this.f50156f == 2) goto L14;
        if (r5 == 1) goto L11;
        if (r5 != 3) goto L14;
    L11:
        if (this.f50155e == false) goto L13;
        g(d(this.f50151a.getRadiansAngle()));
        goto L14
    L13:
        j(0);
    L14:
        return true;
    }

    public final void h(HorizontalWheelView.Listener r3) {
        this.f50152b = r3;
    }

    public final void i(boolean r3) {
        this.f50155e = r3;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent r3) {
        Intrinsics.h(r3, "e");
        c();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent r3, MotionEvent r4, float r5, float r6) {
        Intrinsics.h(r4, "e2");
        double r7 = this.f50151a.getRadiansAngle() - ((double) (r5 * 2.0E-4f));
        if (this.f50155e == false) goto L5;
        r7 = (float) d(r7);
    L5:
        g(r7);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent r3, MotionEvent r4, float r5, float r6) {
        Intrinsics.h(r4, "e2");
        double r7 = this.f50151a.getRadiansAngle() + ((double) (r5 * 0.002f));
        this.f50151a.setRadiansAngle(r7);
        j(1);
        return true;
    }
}
