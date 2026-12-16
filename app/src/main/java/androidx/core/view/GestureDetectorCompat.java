package androidx.core.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class GestureDetectorCompat {
    private final GestureDetector mDetector;

    public GestureDetectorCompat(@NonNull Context r3, @NonNull GestureDetector.OnGestureListener r4) {
        this(r3, r4, null);
    }

    public boolean isLongpressEnabled() {
        return this.mDetector.isLongpressEnabled();
    }

    public boolean onTouchEvent(@NonNull MotionEvent r3) {
        return this.mDetector.onTouchEvent(r3);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setIsLongpressEnabled(boolean r3) {
        this.mDetector.setIsLongpressEnabled(r3);
    }

    public void setOnDoubleTapListener(@Nullable GestureDetector.OnDoubleTapListener r3) {
        this.mDetector.setOnDoubleTapListener(r3);
    }

    public GestureDetectorCompat(@NonNull Context r3, @NonNull GestureDetector.OnGestureListener r4, @Nullable Handler r5) {
        this.mDetector = new GestureDetector(r3, r4, r5);
    }
}
