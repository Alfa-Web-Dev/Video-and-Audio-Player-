package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes.dex */
public class DifferentialMotionFlingController {
    private final Context mContext;
    private final int[] mFlingVelocityThresholds;
    private float mLastFlingVelocity;
    private int mLastProcessedAxis;
    private int mLastProcessedDeviceId;
    private int mLastProcessedSource;
    private final DifferentialMotionFlingTarget mTarget;
    private final DifferentialVelocityProvider mVelocityProvider;
    private final FlingVelocityThresholdCalculator mVelocityThresholdCalculator;

    @Nullable
    private VelocityTracker mVelocityTracker;

    @VisibleForTesting
    interface DifferentialVelocityProvider {
        float getCurrentVelocity(VelocityTracker r3, MotionEvent r4, int r5);
    }

    @VisibleForTesting
    interface FlingVelocityThresholdCalculator {
        void calculateFlingVelocityThresholds(Context r3, int[] r4, MotionEvent r5, int r6);
    }

    public DifferentialMotionFlingController(@NonNull Context r3, @NonNull DifferentialMotionFlingTarget r4) {
        this(r3, r4, new q(), new r());
    }

    public static /* synthetic */ void a(Context r3, int[] r4, MotionEvent r5, int r6) {
        calculateFlingVelocityThresholds(r3, r4, r5, r6);
    }

    public static /* synthetic */ float b(VelocityTracker r3, MotionEvent r4, int r5) {
        return getCurrentVelocity(r3, r4, r5);
    }

    private boolean calculateFlingVelocityThresholds(MotionEvent r6, int r7) {
        int r3 = r6.getSource();
        int r4 = r6.getDeviceId();
        if (this.mLastProcessedSource == r3) goto L5;
    L11:
        this.mVelocityThresholdCalculator.calculateFlingVelocityThresholds(this.mContext, this.mFlingVelocityThresholds, r6, r7);
        this.mLastProcessedSource = r3;
        this.mLastProcessedDeviceId = r4;
        this.mLastProcessedAxis = r7;
        return true;
    L5:
        if (this.mLastProcessedDeviceId != r4) goto L11;
        if (this.mLastProcessedAxis != r7) goto L11;
        return false;
    }

    private float getCurrentVelocity(MotionEvent r3, int r4) {
        if (this.mVelocityTracker != null) goto L6;
        this.mVelocityTracker = VelocityTracker.obtain();
    L6:
        return this.mVelocityProvider.getCurrentVelocity(this.mVelocityTracker, r3, r4);
    }

    public void onMotionEvent(@NonNull MotionEvent r5, int r6) {
        boolean r3 = calculateFlingVelocityThresholds(r5, r6);
        if (this.mFlingVelocityThresholds[0] != Integer.MAX_VALUE) goto L8;
        VelocityTracker r7 = this.mVelocityTracker;
        if (r7 == null) goto L17;
        r7.recycle();
        this.mVelocityTracker = null;
        return;
    L17:
        return;
    L8:
        float r8 = getCurrentVelocity(r5, r6) * this.mTarget.getScaledScrollFactor();
        float r9 = Math.signum(r8);
        float r4 = 0.0f;
        if (r3 == false) goto L11;
    L14:
        this.mTarget.stopDifferentialMotionFling();
    L15:
        float r10 = Math.abs(r8);
        int[] r11 = this.mFlingVelocityThresholds;
        if (r10 < r11[0]) goto L23;
        int r12 = r11[1];
        float r13 = Math.max(-r12, Math.min(r8, r12));
        if (this.mTarget.startDifferentialMotionFling(r13) == false) goto L21;
        r4 = r13;
    L21:
        this.mLastFlingVelocity = r4;
        return;
    L23:
        return;
    L11:
        if (r9 == Math.signum(this.mLastFlingVelocity)) goto L15;
        if (r9 == 0.0f) goto L15;
        goto L14
    }

    @VisibleForTesting
    DifferentialMotionFlingController(Context r3, DifferentialMotionFlingTarget r4, FlingVelocityThresholdCalculator r5, DifferentialVelocityProvider r6) {
        this.mLastProcessedAxis = -1;
        this.mLastProcessedSource = -1;
        this.mLastProcessedDeviceId = -1;
        this.mFlingVelocityThresholds = new int[]{Integer.MAX_VALUE, 0};
        this.mContext = r3;
        this.mTarget = r4;
        this.mVelocityThresholdCalculator = r5;
        this.mVelocityProvider = r6;
    }

    private static float getCurrentVelocity(VelocityTracker r3, MotionEvent r4, int r5) {
        VelocityTrackerCompat.addMovement(r3, r4);
        VelocityTrackerCompat.computeCurrentVelocity(r3, 1000);
        return VelocityTrackerCompat.getAxisVelocity(r3, r5);
    }

    private static void calculateFlingVelocityThresholds(Context r3, int[] r4, MotionEvent r5, int r6) {
        ViewConfiguration r7 = ViewConfiguration.get(r3);
        r4[0] = ViewConfigurationCompat.getScaledMinimumFlingVelocity(r3, r7, r5.getDeviceId(), r6, r5.getSource());
        r4[1] = ViewConfigurationCompat.getScaledMaximumFlingVelocity(r3, r7, r5.getDeviceId(), r6, r5.getSource());
    }
}
