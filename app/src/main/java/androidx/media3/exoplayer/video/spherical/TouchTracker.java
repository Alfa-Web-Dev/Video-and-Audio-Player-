package androidx.media3.exoplayer.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.BinderThread;

/* JADX INFO: loaded from: classes2.dex */
final class TouchTracker extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, OrientationListener.Listener {
    static final float MAX_PITCH_DEGREES = 45.0f;
    private final PointF accumulatedTouchOffsetDegrees;
    private final GestureDetector gestureDetector;
    private final Listener listener;
    private final PointF previousTouchPointPx;
    private final float pxPerDegrees;
    private volatile float roll;

    public interface Listener {
        void onScrollChange(PointF r3);

        default boolean onSingleTapUp(MotionEvent r3) {
            return false;
        }
    }

    public TouchTracker(Context r3, Listener r4, float r5) {
        this.previousTouchPointPx = new PointF();
        this.accumulatedTouchOffsetDegrees = new PointF();
        this.listener = r4;
        this.pxPerDegrees = r5;
        this.gestureDetector = new GestureDetector(r3, this);
        this.roll = 3.1415927f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent r3) {
        this.previousTouchPointPx.set(r3.getX(), r3.getY());
        return true;
    }

    @Override // androidx.media3.exoplayer.video.spherical.OrientationListener.Listener
    @BinderThread
    public void onOrientationChange(float[] r3, float r4) {
        this.roll = -r4;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent r5, MotionEvent r6, float r7, float r8) {
        float r9 = (r6.getX() - this.previousTouchPointPx.x) / this.pxPerDegrees;
        float r10 = r6.getY();
        PointF r11 = this.previousTouchPointPx;
        float r12 = (r10 - r11.y) / this.pxPerDegrees;
        r11.set(r6.getX(), r6.getY());
        double r3 = this.roll;
        float r13 = (float) Math.cos(r3);
        float r14 = (float) Math.sin(r3);
        PointF r4 = this.accumulatedTouchOffsetDegrees;
        r4.x -= (r13 * r9) - (r14 * r12);
        float r15 = r4.y + ((r14 * r9) + (r13 * r12));
        r4.y = r15;
        r4.y = Math.max(-45.0f, Math.min(MAX_PITCH_DEGREES, r15));
        this.listener.onScrollChange(this.accumulatedTouchOffsetDegrees);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent r3) {
        return this.listener.onSingleTapUp(r3);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r3, MotionEvent r4) {
        return this.gestureDetector.onTouchEvent(r4);
    }
}
