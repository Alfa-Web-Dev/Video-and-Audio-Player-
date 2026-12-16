package androidx.media3.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class AspectRatioFrameLayout extends FrameLayout {
    private static final float MAX_ASPECT_RATIO_DEFORMATION_FRACTION = 0.01f;
    public static final int RESIZE_MODE_FILL = 3;
    public static final int RESIZE_MODE_FIT = 0;
    public static final int RESIZE_MODE_FIXED_HEIGHT = 2;
    public static final int RESIZE_MODE_FIXED_WIDTH = 1;
    public static final int RESIZE_MODE_ZOOM = 4;

    @Nullable
    private AspectRatioListener aspectRatioListener;
    private final AspectRatioUpdateDispatcher aspectRatioUpdateDispatcher;
    private int resizeMode;
    private float videoAspectRatio;

    /* JADX INFO: renamed from: androidx.media3.ui.AspectRatioFrameLayout$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public interface AspectRatioListener {
        void onAspectRatioUpdated(float r3, float r4, boolean r5);
    }

    private final class AspectRatioUpdateDispatcher implements Runnable {
        private boolean aspectRatioMismatch;
        private boolean isScheduled;
        private float naturalAspectRatio;
        private float targetAspectRatio;
        final /* synthetic */ AspectRatioFrameLayout this$0;

        private AspectRatioUpdateDispatcher(AspectRatioFrameLayout r3) {
            this.this$0 = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.isScheduled = false;
            if (AspectRatioFrameLayout.access$100(this.this$0) != null) goto L5;
            return;
        L5:
            AspectRatioFrameLayout.access$100(this.this$0).onAspectRatioUpdated(this.targetAspectRatio, this.naturalAspectRatio, this.aspectRatioMismatch);
        }

        public void scheduleUpdate(float r3, float r4, boolean r5) {
            this.targetAspectRatio = r3;
            this.naturalAspectRatio = r4;
            this.aspectRatioMismatch = r5;
            if (this.isScheduled == true) goto L6;
            this.isScheduled = true;
            this.this$0.post(this);
            return;
        }

        /* synthetic */ AspectRatioUpdateDispatcher(AspectRatioFrameLayout r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ResizeMode {
    }

    public AspectRatioFrameLayout(Context r3) {
        this(r3, null);
    }

    static /* synthetic */ AspectRatioListener access$100(AspectRatioFrameLayout r3) {
        return r3.aspectRatioListener;
    }

    public int getResizeMode() {
        return this.resizeMode;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r9, int r10) {
        super.onMeasure(r9, r10);
        if (this.videoAspectRatio > 0.0f) goto L5;
        return;
    L5:
        int r11 = getMeasuredWidth();
        int r3 = getMeasuredHeight();
        float r4 = r11;
        float r5 = r3;
        float r6 = r4 / r5;
        float r7 = (this.videoAspectRatio / r6) - 1.0f;
        if (Math.abs(r7) > MAX_ASPECT_RATIO_DEFORMATION_FRACTION) goto L9;
        this.aspectRatioUpdateDispatcher.scheduleUpdate(this.videoAspectRatio, r6, false);
        return;
    L9:
        int r8 = this.resizeMode;
        if (r8 == 0) goto L26;
        if (r8 != 1) goto L13;
        float r12 = this.videoAspectRatio;
    L22:
        r3 = (int) (r4 / r12);
    L29:
        this.aspectRatioUpdateDispatcher.scheduleUpdate(this.videoAspectRatio, r6, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r11, 1073741824), View.MeasureSpec.makeMeasureSpec(r3, 1073741824));
        return;
    L13:
        if (r8 != 2) goto L15;
        float r13 = this.videoAspectRatio;
    L20:
        r11 = (int) (r5 * r13);
        goto L29
    L15:
        if (r8 != 4) goto L29;
        if (r7 <= 0.0f) goto L21;
        r13 = this.videoAspectRatio;
        goto L20
    L21:
        r12 = this.videoAspectRatio;
        goto L22
    L26:
        if (r7 <= 0.0f) goto L28;
        r12 = this.videoAspectRatio;
        goto L22
    L28:
        r13 = this.videoAspectRatio;
        goto L20
    }

    public void setAspectRatio(float r3) {
        if (this.videoAspectRatio == r3) goto L6;
        this.videoAspectRatio = r3;
        requestLayout();
        return;
    }

    public void setAspectRatioListener(@Nullable AspectRatioListener r3) {
        this.aspectRatioListener = r3;
    }

    public void setResizeMode(int r3) {
        if (this.resizeMode == r3) goto L6;
        this.resizeMode = r3;
        requestLayout();
        return;
    }

    public AspectRatioFrameLayout(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.resizeMode = 0;
        if (r4 == null) goto L10;
        TypedArray r5 = r3.getTheme().obtainStyledAttributes(r4, R.styleable.AspectRatioFrameLayout, 0, 0);
        this.resizeMode = r5.getInt(R.styleable.AspectRatioFrameLayout_resize_mode, 0);     // Catch: Throwable -> L7
        r5.recycle();
    L7:
        th = move-exception;
        r5.recycle();
        throw th;
    L10:
        this.aspectRatioUpdateDispatcher = new AspectRatioUpdateDispatcher(this, null);
    }
}
