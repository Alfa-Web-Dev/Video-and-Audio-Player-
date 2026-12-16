package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
class ViewOverlayApi14 implements ViewOverlayImpl {
    protected OverlayViewGroup overlayViewGroup;

    @SuppressLint({"ViewConstructor", "PrivateApi"})
    static class OverlayViewGroup extends ViewGroup {
        static Method invalidateChildInParentFastMethod;
        private boolean disposed;
        ArrayList<Drawable> drawables;
        ViewGroup hostView;
        View requestingView;
        ViewOverlayApi14 viewOverlay;

        static {
            Class r3 = Integer.TYPE;     // Catch: NoSuchMethodException -> L4
            invalidateChildInParentFastMethod = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", new Class[]{r3, r3, Rect.class});     // Catch: NoSuchMethodException -> L4
            return;
        }

        OverlayViewGroup(Context r3, ViewGroup r4, View r5, ViewOverlayApi14 r6) {
            super(r3);
            this.drawables = null;
            this.hostView = r4;
            this.requestingView = r5;
            setRight(r4.getWidth());
            setBottom(r4.getHeight());
            r4.addView(this);
            this.viewOverlay = r6;
        }

        private void assertNotDisposed() {
            if (this.disposed == true) goto L6;
            return;
        L6:
            throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
        }

        private void disposeIfEmpty() {
            if (getChildCount() != 0) goto L10;
            ArrayList<Drawable> r3 = this.drawables;
            if (r3 != null) goto L7;
        L8:
            this.disposed = true;
            this.hostView.removeView(this);
            return;
        L7:
            if (r3.size() == 0) goto L8;
            return;
        }

        private void getOffset(int[] r6) {
            int[] r3 = new int[2];
            int[] r4 = new int[2];
            this.hostView.getLocationOnScreen(r3);
            this.requestingView.getLocationOnScreen(r4);
            r6[0] = r4[0] - r3[0];
            r6[1] = r4[1] - r3[1];
        }

        public void add(Drawable r3) {
            assertNotDisposed();
            if (this.drawables != null) goto L6;
            this.drawables = new ArrayList();
        L6:
            if (this.drawables.contains(r3) == true) goto L9;
            this.drawables.add(r3);
            invalidate(r3.getBounds());
            r3.setCallback(this);
            return;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas r6) {
            int[] r3 = new int[2];
            int[] r4 = new int[2];
            this.hostView.getLocationOnScreen(r3);
            this.requestingView.getLocationOnScreen(r4);
            int r5 = 0;
            r6.translate(r4[0] - r3[0], r4[1] - r3[1]);
            r6.clipRect(new Rect(0, 0, this.requestingView.getWidth(), this.requestingView.getHeight()));
            super.dispatchDraw(r6);
            ArrayList<Drawable> r7 = this.drawables;
            if (r7 != null) goto L5;
            int r8 = 0;
        L6:
            if (r5 >= r8) goto L8;
            this.drawables.get(r5).draw(r6);
            r5 = r5 + 1;
            goto L6
        L8:
            return;
        L5:
            r8 = r7.size();
            goto L6
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent r3) {
            return false;
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] r5, Rect r6) {
            if (this.hostView == null) goto L11;
            r6.offset(r5[0], r5[1]);
            if (this.hostView == null) goto L8;
            r5[0] = 0;
            r5[1] = 0;
            int[] r3 = new int[2];
            getOffset(r3);
            r6.offset(r3[0], r3[1]);
            return super.invalidateChildInParent(r5, r6);
        L8:
            invalidate(r6);
            return null;
        L11:
            return null;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        protected ViewParent invalidateChildInParentFast(int r3, int r4, Rect r5) {
            if (this.hostView != null) goto L5;
            return null;
        L5:
            if (invalidateChildInParentFastMethod != null) goto L17;
            return null;
        L17:
            getOffset(new int[2]);     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11
            invalidateChildInParentFastMethod.invoke(this.hostView, new Object[]{Integer.valueOf(r3), Integer.valueOf(r4), r5});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L11
        L22:
            return null;
        L11:
            e = move-exception;
            e.printStackTrace();
            return null;
        L9:
            e = move-exception;
            e.printStackTrace();
            return null;
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable r3) {
            invalidate(r3.getBounds());
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        }

        public void remove(Drawable r3) {
            ArrayList<Drawable> r4 = this.drawables;
            if (r4 == null) goto L6;
            r4.remove(r3);
            invalidate(r3.getBounds());
            r3.setCallback(null);
            disposeIfEmpty();
            return;
        }

        @Override // android.view.View
        protected boolean verifyDrawable(@NonNull Drawable r3) {
            if (super.verifyDrawable(r3) == true) goto L11;
            ArrayList<Drawable> r4 = this.drawables;
            if (r4 != null) goto L7;
            return false;
        L7:
            if (r4.contains(r3) == true) goto L14;
            return false;
        L14:
            return true;
        L11:
            return true;
        }

        public void remove(View r3) {
            super.removeView(r3);
            disposeIfEmpty();
        }

        public void add(View r6) {
            assertNotDisposed();
            if ((r6.getParent() instanceof ViewGroup) == false) goto L14;
            ViewGroup r3 = (ViewGroup) r6.getParent();
            if (r3 != this.hostView) goto L7;
        L11:
            r3.removeView(r6);
            if (r6.getParent() == null) goto L14;
            r3.removeView(r6);
            goto L14
        L7:
            if (r3.getParent() == null) goto L11;
            if (ViewCompat.isAttachedToWindow(r3) == false) goto L11;
            int[] r4 = new int[2];
            int[] r5 = new int[2];
            r3.getLocationOnScreen(r4);
            this.hostView.getLocationOnScreen(r5);
            ViewCompat.offsetLeftAndRight(r6, r4[0] - r5[0]);
            ViewCompat.offsetTopAndBottom(r6, r4[1] - r5[1]);
        L14:
            super.addView(r6);
        }
    }

    ViewOverlayApi14(Context r3, ViewGroup r4, View r5) {
        this.overlayViewGroup = new OverlayViewGroup(r3, r4, r5, this);
    }

    static ViewOverlayApi14 createFrom(View r5) {
        ViewGroup r3 = ViewUtils.getContentView(r5);
        if (r3 == null) goto L13;
        int r4 = r3.getChildCount();
        int r6 = 0;
    L5:
        if (r6 >= r4) goto L12;
        View r7 = r3.getChildAt(r6);
        if ((r7 instanceof OverlayViewGroup) == true) goto L9;
        r6 = r6 + 1;
        goto L5
    L9:
        return ((OverlayViewGroup) r7).viewOverlay;
    L12:
        return new ViewGroupOverlayApi14(r3.getContext(), r3, r5);
    L13:
        return null;
    }

    @Override // com.google.android.material.internal.ViewOverlayImpl
    public void add(@NonNull Drawable r3) {
        this.overlayViewGroup.add(r3);
    }

    @Override // com.google.android.material.internal.ViewOverlayImpl
    public void remove(@NonNull Drawable r3) {
        this.overlayViewGroup.remove(r3);
    }
}
