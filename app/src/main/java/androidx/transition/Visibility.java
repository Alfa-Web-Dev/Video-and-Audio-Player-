package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.TypedArrayUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Visibility extends Transition {
    public static final int MODE_IN = 1;
    public static final int MODE_OUT = 2;
    private static final String PROPNAME_PARENT = "android:visibility:parent";
    private static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
    static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
    private static final String[] sTransitionProperties = null;
    private int mMode;

    private static class DisappearListener extends AnimatorListenerAdapter implements Transition.TransitionListener {
        boolean mCanceled;
        private final int mFinalVisibility;
        private boolean mLayoutSuppressed;
        private final ViewGroup mParent;
        private final boolean mSuppressLayout;
        private final View mView;

        DisappearListener(View r3, int r4, boolean r5) {
            this.mCanceled = false;
            this.mView = r3;
            this.mFinalVisibility = r4;
            this.mParent = (ViewGroup) r3.getParent();
            this.mSuppressLayout = r5;
            suppressLayout(true);
        }

        private void hideViewWhenNotCanceled() {
            if (this.mCanceled == true) goto L7;
            ViewUtils.setTransitionVisibility(this.mView, this.mFinalVisibility);
            ViewGroup r3 = this.mParent;
            if (r3 == null) goto L7;
            r3.invalidate();
        L7:
            suppressLayout(false);
        }

        private void suppressLayout(boolean r3) {
            if (this.mSuppressLayout == true) goto L5;
            return;
        L5:
            if (this.mLayoutSuppressed == r3) goto L11;
            ViewGroup r4 = this.mParent;
            if (r4 == null) goto L12;
            this.mLayoutSuppressed = r3;
            ViewGroupUtils.suppressLayout(r4, r3);
            return;
        L12:
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r3) {
            this.mCanceled = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            hideViewWhenNotCanceled();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r3) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r3) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionCancel(@NonNull Transition r3) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionEnd(@NonNull Transition r3) {
            r3.removeListener(this);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionPause(@NonNull Transition r3) {
            suppressLayout(false);
            if (this.mCanceled == true) goto L6;
            ViewUtils.setTransitionVisibility(this.mView, this.mFinalVisibility);
            return;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionResume(@NonNull Transition r3) {
            suppressLayout(true);
            if (this.mCanceled == true) goto L6;
            ViewUtils.setTransitionVisibility(this.mView, 0);
            return;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionStart(@NonNull Transition r3) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator r3, boolean r4) {
            if (r4 == true) goto L5;
            hideViewWhenNotCanceled();
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NonNull Animator r3, boolean r4) {
            if (r4 == false) goto L7;
            ViewUtils.setTransitionVisibility(this.mView, 0);
            ViewGroup r5 = this.mParent;
            if (r5 == null) goto L8;
            r5.invalidate();
            return;
        L8:
            return;
        }
    }

    @SuppressLint({"UniqueConstants"})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface Mode {
    }

    private class OverlayListener extends AnimatorListenerAdapter implements Transition.TransitionListener {
        private boolean mHasOverlay;
        private final ViewGroup mOverlayHost;
        private final View mOverlayView;
        private final View mStartView;
        final /* synthetic */ Visibility this$0;

        OverlayListener(Visibility r3, ViewGroup r4, View r5, View r6) {
            this.this$0 = r3;
            this.mHasOverlay = true;
            this.mOverlayHost = r4;
            this.mOverlayView = r5;
            this.mStartView = r6;
        }

        private void removeFromOverlay() {
            this.mStartView.setTag(R.id.save_overlay_view, null);
            this.mOverlayHost.getOverlay().remove(this.mOverlayView);
            this.mHasOverlay = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            removeFromOverlay();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator r3) {
            this.mOverlayHost.getOverlay().remove(this.mOverlayView);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator r3) {
            if (this.mOverlayView.getParent() != null) goto L6;
            this.mOverlayHost.getOverlay().add(this.mOverlayView);
            return;
        L6:
            this.this$0.cancel();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NonNull Animator r3, boolean r4) {
            if (r4 == false) goto L5;
            this.mStartView.setTag(R.id.save_overlay_view, this.mOverlayView);
            this.mOverlayHost.getOverlay().add(this.mOverlayView);
            this.mHasOverlay = true;
            return;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionCancel(@NonNull Transition r3) {
            if (this.mHasOverlay == false) goto L6;
            removeFromOverlay();
            return;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionEnd(@NonNull Transition r3) {
            r3.removeListener(this);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionPause(@NonNull Transition r3) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionResume(@NonNull Transition r3) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionStart(@NonNull Transition r3) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator r3, boolean r4) {
            if (r4 == true) goto L5;
            removeFromOverlay();
            return;
        }
    }

    private static class VisibilityInfo {
        ViewGroup mEndParent;
        int mEndVisibility;
        boolean mFadeIn;
        ViewGroup mStartParent;
        int mStartVisibility;
        boolean mVisibilityChange;

        VisibilityInfo() {
        }
    }

    static {
        sTransitionProperties = new String[]{PROPNAME_VISIBILITY, PROPNAME_PARENT};
    }

    public Visibility() {
        this.mMode = 3;
    }

    private void captureValues(TransitionValues r4) {
        int r3 = r4.view.getVisibility();
        r4.values.put(PROPNAME_VISIBILITY, Integer.valueOf(r3));
        r4.values.put(PROPNAME_PARENT, r4.view.getParent());
        int[] r5 = new int[2];
        r4.view.getLocationOnScreen(r5);
        r4.values.put(PROPNAME_SCREEN_LOCATION, r5);
    }

    private VisibilityInfo getVisibilityChangeInfo(TransitionValues r8, TransitionValues r9) {
        VisibilityInfo r3 = new VisibilityInfo();
        r3.mVisibilityChange = false;
        r3.mFadeIn = false;
        if (r8 != null) goto L5;
    L7:
        r3.mStartVisibility = -1;
        r3.mStartParent = null;
    L8:
        if (r9 != null) goto L10;
    L12:
        r3.mEndVisibility = -1;
        r3.mEndParent = null;
    L14:
        if (r8 == null) goto L36;
        if (r9 == null) goto L36;
        int r10 = r3.mStartVisibility;
        int r11 = r3.mEndVisibility;
        if (r10 == r11) goto L19;
    L21:
        if (r10 == r11) goto L29;
        if (r10 != 0) goto L25;
        r3.mFadeIn = false;
        r3.mVisibilityChange = true;
        return r3;
    L25:
        if (r11 != 0) goto L45;
        r3.mFadeIn = true;
        r3.mVisibilityChange = true;
        return r3;
    L45:
        return r3;
    L29:
        if (r3.mEndParent != null) goto L33;
        r3.mFadeIn = false;
        r3.mVisibilityChange = true;
        return r3;
    L33:
        if (r3.mStartParent != null) goto L45;
        r3.mFadeIn = true;
        r3.mVisibilityChange = true;
        return r3;
    L19:
        if (r3.mStartParent != r3.mEndParent) goto L21;
    L36:
        if (r8 == null) goto L38;
    L41:
        if (r9 != null) goto L45;
        if (r3.mStartVisibility != 0) goto L45;
        r3.mFadeIn = false;
        r3.mVisibilityChange = true;
        goto L45
    L38:
        if (r3.mEndVisibility != 0) goto L41;
        r3.mFadeIn = true;
        r3.mVisibilityChange = true;
        return r3;
    L10:
        if (r9.values.containsKey(PROPNAME_VISIBILITY) == false) goto L12;
        r3.mEndVisibility = ((Integer) r9.values.get(PROPNAME_VISIBILITY)).intValue();
        r3.mEndParent = (ViewGroup) r9.values.get(PROPNAME_PARENT);
        goto L14
    L5:
        if (r8.values.containsKey(PROPNAME_VISIBILITY) == false) goto L7;
        r3.mStartVisibility = ((Integer) r8.values.get(PROPNAME_VISIBILITY)).intValue();
        r3.mStartParent = (ViewGroup) r8.values.get(PROPNAME_PARENT);
        goto L8
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(@NonNull TransitionValues r3) {
        captureValues(r3);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(@NonNull TransitionValues r3) {
        captureValues(r3);
    }

    @Override // androidx.transition.Transition
    @Nullable
    public Animator createAnimator(@NonNull ViewGroup r9, @Nullable TransitionValues r10, @Nullable TransitionValues r11) {
        VisibilityInfo r3 = getVisibilityChangeInfo(r10, r11);
        if (r3.mVisibilityChange == true) goto L5;
        return null;
    L5:
        if (r3.mStartParent != null) goto L9;
        if (r3.mEndParent != null) goto L9;
        return null;
    L9:
        if (r3.mFadeIn == false) goto L13;
        return onAppear(r9, r10, r3.mStartVisibility, r11, r3.mEndVisibility);
    L13:
        return onDisappear(r9, r10, r3.mStartVisibility, r11, r3.mEndVisibility);
    }

    public int getMode() {
        return this.mMode;
    }

    @Override // androidx.transition.Transition
    @Nullable
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    @Override // androidx.transition.Transition
    public boolean isTransitionRequired(@Nullable TransitionValues r5, @Nullable TransitionValues r6) {
        if (r5 != null) goto L6;
        if (r6 != null) goto L6;
        return false;
    L6:
        if (r5 == null) goto L11;
        if (r6 == null) goto L11;
        if (r6.values.containsKey(PROPNAME_VISIBILITY) == r5.values.containsKey(PROPNAME_VISIBILITY)) goto L11;
        return false;
    L11:
        VisibilityInfo r7 = getVisibilityChangeInfo(r5, r6);
        if (r7.mVisibilityChange == true) goto L14;
    L19:
        return false;
    L14:
        if (r7.mStartVisibility != 0) goto L16;
        return true;
    L16:
        if (r7.mEndVisibility != 0) goto L19;
        return true;
    }

    public boolean isVisible(@Nullable TransitionValues r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        int r3 = ((Integer) r4.values.get(PROPNAME_VISIBILITY)).intValue();
        View r5 = (View) r4.values.get(PROPNAME_PARENT);
        if (r3 != 0) goto L10;
        if (r5 == null) goto L10;
        return true;
    L10:
        return false;
    }

    @Nullable
    public Animator onAppear(@NonNull ViewGroup r3, @NonNull View r4, @Nullable TransitionValues r5, @Nullable TransitionValues r6) {
        return null;
    }

    @Nullable
    public Animator onDisappear(@NonNull ViewGroup r3, @NonNull View r4, @Nullable TransitionValues r5, @Nullable TransitionValues r6) {
        return null;
    }

    public void setMode(int r3) {
        if ((r3 & (-4)) != 0) goto L7;
        this.mMode = r3;
        return;
    L7:
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    @Nullable
    public Animator onAppear(@NonNull ViewGroup r3, @Nullable TransitionValues r4, int r5, @Nullable TransitionValues r6, int r7) {
        if ((this.mMode & 1) != 1) goto L12;
        if (r6 == null) goto L12;
        if (r4 != null) goto L11;
        View r8 = (View) r6.view.getParent();
        if (getVisibilityChangeInfo(getMatchedTransitionValues(r8, false), getTransitionValues(r8, false)).mVisibilityChange == false) goto L11;
        return null;
    L11:
        return onAppear(r3, r6.view, r4, r6);
    L12:
        return null;
    }

    @Nullable
    public Animator onDisappear(@NonNull ViewGroup r10, @Nullable TransitionValues r11, int r12, @Nullable TransitionValues r13, int r14) {
        if ((this.mMode & 2) == 2) goto L5;
        return null;
    L5:
        if (r11 != null) goto L7;
        return null;
    L7:
        View r15 = r11.view;
        if (r13 == null) goto L10;
        View r3 = r13.view;
    L11:
        View r4 = (View) r15.getTag(R.id.save_overlay_view);
        if (r4 == null) goto L14;
        View r5 = null;
        boolean r6 = true;
    L45:
        if (r4 == null) goto L55;
        if (r6 == true) goto L48;
        int[] r16 = (int[]) r11.values.get(PROPNAME_SCREEN_LOCATION);
        int r7 = r16[0];
        int r17 = r16[1];
        int[] r8 = new int[2];
        r10.getLocationOnScreen(r8);
        r4.offsetLeftAndRight((r7 - r8[0]) - r4.getLeft());
        r4.offsetTopAndBottom((r17 - r8[1]) - r4.getTop());
        r10.getOverlay().add(r4);
    L48:
        Animator r18 = onDisappear(r10, r4, r11, r13);
        if (r6 == true) goto L54;
        if (r18 != null) goto L53;
        r10.getOverlay().remove(r4);
        return r18;
    L53:
        r15.setTag(R.id.save_overlay_view, r4);
        OverlayListener r19 = new OverlayListener(this, r10, r4, r15);
        r18.addListener(r19);
        r18.addPauseListener(r19);
        getRootTransition().addListener(r19);
    L54:
        return r18;
    L55:
        if (r5 == null) goto L62;
        int r110 = r5.getVisibility();
        ViewUtils.setTransitionVisibility(r5, 0);
        Animator r111 = onDisappear(r10, r5, r11, r13);
        if (r111 == null) goto L60;
        DisappearListener r112 = new DisappearListener(r5, r14, true);
        r111.addListener(r112);
        getRootTransition().addListener(r112);
        return r111;
    L60:
        ViewUtils.setTransitionVisibility(r5, r110);
        return r111;
    L62:
        return null;
    L14:
        if (r3 != null) goto L16;
    L24:
        if (r3 != null) goto L25;
    L23:
        r3 = null;
        View r9 = null;
        boolean r20 = true;
    L26:
        if (r20 == true) goto L28;
    L35:
        View r21 = r9;
        r4 = r3;
        r5 = r21;
        r6 = false;
        goto L45
    L28:
        if (r15.getParent() != null) goto L31;
    L44:
        r5 = r9;
        r6 = false;
        r4 = r15;
        goto L45
    L31:
        if ((r15.getParent() instanceof View) == false) goto L35;
        View r22 = (View) r15.getParent();
        if (getVisibilityChangeInfo(getTransitionValues(r22, true), getMatchedTransitionValues(r22, true)).mVisibilityChange == true) goto L36;
        r3 = TransitionUtils.copyViewImage(r10, r15, r22);
        goto L35
    L36:
        int r23 = r22.getId();
        if (r22.getParent() != null) goto L35;
        if (r23 == (-1)) goto L35;
        if (r10.findViewById(r23) == null) goto L35;
        if (this.mCanRemoveViews == false) goto L35;
    L25:
        r9 = null;
        r20 = false;
        goto L26
    L16:
        if (r3.getParent() == null) goto L24;
        if (r14 == 4) goto L22;
        if (r15 != r3) goto L23;
    L22:
        r9 = r3;
        r20 = false;
        r3 = null;
        goto L26
    L10:
        r3 = null;
        goto L11
    }

    public Visibility(@NonNull Context r3, @NonNull AttributeSet r4) {
        super(r3, r4);
        this.mMode = 3;
        TypedArray r5 = r3.obtainStyledAttributes(r4, Styleable.VISIBILITY_TRANSITION);
        int r6 = TypedArrayUtils.getNamedInt(r5, (XmlResourceParser) r4, "transitionVisibilityMode", 0, 0);
        r5.recycle();
        if (r6 == 0) goto L6;
        setMode(r6);
        return;
    }
}
