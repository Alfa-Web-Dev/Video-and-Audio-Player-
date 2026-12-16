package androidx.core.view;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class DragStartHelper {
    private boolean mDragging;
    private int mLastTouchX;
    private int mLastTouchY;
    private final OnDragStartListener mListener;
    private final View.OnLongClickListener mLongClickListener;
    private final View.OnTouchListener mTouchListener;
    private final View mView;

    public interface OnDragStartListener {
        boolean onDragStart(@NonNull View r3, @NonNull DragStartHelper r4);
    }

    public DragStartHelper(@NonNull View r3, @NonNull OnDragStartListener r4) {
        this.mLongClickListener = new t(this);
        this.mTouchListener = new u(this);
        this.mView = r3;
        this.mListener = r4;
    }

    public void attach() {
        this.mView.setOnLongClickListener(this.mLongClickListener);
        this.mView.setOnTouchListener(this.mTouchListener);
    }

    public void detach() {
        this.mView.setOnLongClickListener(null);
        this.mView.setOnTouchListener(null);
    }

    public void getTouchPosition(@NonNull Point r3) {
        r3.set(this.mLastTouchX, this.mLastTouchY);
    }

    public boolean onLongClick(@NonNull View r3) {
        if (this.mDragging == false) goto L6;
        return true;
    L6:
        boolean r4 = this.mListener.onDragStart(r3, this);
        this.mDragging = r4;
        return r4;
    }

    public boolean onTouch(@NonNull View r7, @NonNull MotionEvent r8) {
        int r3 = (int) r8.getX();
        int r4 = (int) r8.getY();
        int r5 = r8.getAction();
        if (r5 != 0) goto L5;
        this.mLastTouchX = r3;
        this.mLastTouchY = r4;
    L28:
        return false;
    L5:
        if (r5 != 1) goto L7;
    L26:
        this.mDragging = false;
        goto L28
    L7:
        if (r5 == 2) goto L12;
        if (r5 == 3) goto L26;
    L12:
        if (MotionEventCompat.isFromSource(r8, 8194) == false) goto L28;
        if ((r8.getButtonState() & 1) == 0) goto L28;
        if (this.mDragging == true) goto L28;
        if (this.mLastTouchX == r3) goto L22;
    L24:
        this.mLastTouchX = r3;
        this.mLastTouchY = r4;
        boolean r9 = this.mListener.onDragStart(r7, this);
        this.mDragging = r9;
        return r9;
    L22:
        if (this.mLastTouchY != r4) goto L24;
        goto L24
    }
}
