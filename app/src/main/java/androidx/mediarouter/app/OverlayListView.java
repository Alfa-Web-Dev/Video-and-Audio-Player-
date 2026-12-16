package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class OverlayListView extends ListView {
    private final List<OverlayObject> mOverlayObjects;

    public static class OverlayObject {
        private BitmapDrawable mBitmap;
        private float mCurrentAlpha;
        private Rect mCurrentBounds;
        private int mDeltaY;
        private long mDuration;
        private float mEndAlpha;
        private Interpolator mInterpolator;
        private boolean mIsAnimationEnded;
        private boolean mIsAnimationStarted;
        private OnAnimationEndListener mListener;
        private float mStartAlpha;
        private Rect mStartRect;
        private long mStartTime;

        public interface OnAnimationEndListener {
            void onAnimationEnd();
        }

        OverlayObject(@Nullable BitmapDrawable r3, @Nullable Rect r4) {
            this.mCurrentAlpha = 1.0f;
            this.mStartAlpha = 1.0f;
            this.mEndAlpha = 1.0f;
            this.mBitmap = r3;
            this.mStartRect = r4;
            this.mCurrentBounds = new Rect(r4);
            BitmapDrawable r5 = this.mBitmap;
            if (r5 == null) goto L6;
            r5.setAlpha((int) (this.mCurrentAlpha * 255.0f));
            this.mBitmap.setBounds(this.mCurrentBounds);
            return;
        }

        @Nullable
        public BitmapDrawable getBitmapDrawable() {
            return this.mBitmap;
        }

        public boolean isAnimationStarted() {
            return this.mIsAnimationStarted;
        }

        @NonNull
        public OverlayObject setAlphaAnimation(float r3, float r4) {
            this.mStartAlpha = r3;
            this.mEndAlpha = r4;
            return this;
        }

        @NonNull
        public OverlayObject setAnimationEndListener(@Nullable OnAnimationEndListener r3) {
            this.mListener = r3;
            return this;
        }

        @NonNull
        public OverlayObject setDuration(long r3) {
            this.mDuration = r3;
            return this;
        }

        @NonNull
        public OverlayObject setInterpolator(@Nullable Interpolator r3) {
            this.mInterpolator = r3;
            return this;
        }

        @NonNull
        public OverlayObject setTranslateYAnimation(int r3) {
            this.mDeltaY = r3;
            return this;
        }

        public void startAnimation(long r3) {
            this.mStartTime = r3;
            this.mIsAnimationStarted = true;
        }

        public void stopAnimation() {
            this.mIsAnimationStarted = true;
            this.mIsAnimationEnded = true;
            OnAnimationEndListener r3 = this.mListener;
            if (r3 == null) goto L6;
            r3.onAnimationEnd();
            return;
        }

        public boolean update(long r6) {
            if (this.mIsAnimationEnded == false) goto L6;
            return false;
        L6:
            float r3 = 0.0f;
            float r7 = Math.max(0.0f, Math.min(1.0f, (r6 - this.mStartTime) / this.mDuration));
            if (this.mIsAnimationStarted == false) goto L10;
            r3 = r7;
        L10:
            Interpolator r8 = this.mInterpolator;
            if (r8 != null) goto L13;
            float r9 = r3;
        L14:
            int r4 = (int) (this.mDeltaY * r9);
            Rect r5 = this.mCurrentBounds;
            Rect r10 = this.mStartRect;
            r5.top = r10.top + r4;
            r5.bottom = r10.bottom + r4;
            float r11 = this.mStartAlpha;
            float r12 = r11 + ((this.mEndAlpha - r11) * r9);
            this.mCurrentAlpha = r12;
            BitmapDrawable r13 = this.mBitmap;
            if (r13 == null) goto L19;
            if (r5 == null) goto L19;
            r13.setAlpha((int) (r12 * 255.0f));
            this.mBitmap.setBounds(this.mCurrentBounds);
        L19:
            if (this.mIsAnimationStarted == false) goto L26;
            if (r3 < 1.0f) goto L26;
            this.mIsAnimationEnded = true;
            OnAnimationEndListener r14 = this.mListener;
            if (r14 == null) goto L26;
            r14.onAnimationEnd();
        L26:
            return !this.mIsAnimationEnded;
        L13:
            r9 = r8.getInterpolation(r3);
            goto L14
        }
    }

    public OverlayListView(Context r3) {
        super(r3);
        this.mOverlayObjects = new ArrayList();
    }

    public void addOverlayObject(OverlayObject r3) {
        this.mOverlayObjects.add(r3);
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas r5) {
        super.onDraw(r5);
        if (this.mOverlayObjects.size() <= 0) goto L13;
        Iterator<OverlayObject> r3 = this.mOverlayObjects.iterator();
    L6:
        if (r3.hasNext() == false) goto L19;
        OverlayObject r4 = r3.next();
        BitmapDrawable r6 = r4.getBitmapDrawable();
        if (r6 == null) goto L11;
        r6.draw(r5);
    L11:
        if (r4.update(getDrawingTime()) == true) goto L6;
        r3.remove();
        goto L6
    L19:
        return;
    }

    public void startAnimationAll() {
        Iterator<OverlayObject> r3 = this.mOverlayObjects.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        OverlayObject r4 = r3.next();
        if (r4.isAnimationStarted() == true) goto L4;
        r4.startAnimation(getDrawingTime());
        goto L4
    }

    public void stopAnimationAll() {
        Iterator<OverlayObject> r3 = this.mOverlayObjects.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().stopAnimation();
        goto L4
    }

    public OverlayListView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.mOverlayObjects = new ArrayList();
    }

    public OverlayListView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mOverlayObjects = new ArrayList();
    }
}
