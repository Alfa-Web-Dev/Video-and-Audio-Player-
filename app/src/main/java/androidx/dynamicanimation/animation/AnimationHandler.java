package androidx.dynamicanimation.animation;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.annotation.RequiresApi;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class AnimationHandler {
    private static final long FRAME_DELAY_MS = 10;
    public static final ThreadLocal<AnimationHandler> sAnimatorHandler = null;
    final ArrayList<AnimationFrameCallback> mAnimationCallbacks;
    private final AnimationCallbackDispatcher mCallbackDispatcher;
    long mCurrentFrameTime;
    private final SimpleArrayMap<AnimationFrameCallback, Long> mDelayedCallbackStartTime;
    private boolean mListDirty;
    private AnimationFrameCallbackProvider mProvider;

    class AnimationCallbackDispatcher {
        final /* synthetic */ AnimationHandler this$0;

        AnimationCallbackDispatcher(AnimationHandler r3) {
            this.this$0 = r3;
        }

        void dispatchAnimationFrame() {
            AnimationHandler r3 = this.this$0;
            r3.mCurrentFrameTime = SystemClock.uptimeMillis();
            AnimationHandler r4 = this.this$0;
            r4.doAnimationFrame(r4.mCurrentFrameTime);
            if (this.this$0.mAnimationCallbacks.size() <= 0) goto L6;
            this.this$0.getProvider().postFrameCallback();
            return;
        }
    }

    interface AnimationFrameCallback {
        boolean doAnimationFrame(long r3);
    }

    static abstract class AnimationFrameCallbackProvider {
        final AnimationCallbackDispatcher mDispatcher;

        AnimationFrameCallbackProvider(AnimationCallbackDispatcher r3) {
            this.mDispatcher = r3;
        }

        abstract void postFrameCallback();
    }

    private static class FrameCallbackProvider14 extends AnimationFrameCallbackProvider {
        private final Handler mHandler;
        long mLastFrameTime;
        private final Runnable mRunnable;

        FrameCallbackProvider14(AnimationCallbackDispatcher r3) {
            super(r3);
            this.mLastFrameTime = -1;
            this.mRunnable = new AnonymousClass1(this);
            this.mHandler = new Handler(Looper.myLooper());
        }

        @Override // androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallbackProvider
        void postFrameCallback() {
            long r3 = Math.max(10 - (SystemClock.uptimeMillis() - this.mLastFrameTime), 0);
            this.mHandler.postDelayed(this.mRunnable, r3);
        }
    }

    @RequiresApi(16)
    private static class FrameCallbackProvider16 extends AnimationFrameCallbackProvider {
        private final Choreographer mChoreographer;
        private final Choreographer.FrameCallback mChoreographerCallback;

        FrameCallbackProvider16(AnimationCallbackDispatcher r3) {
            super(r3);
            this.mChoreographer = Choreographer.getInstance();
            this.mChoreographerCallback = new AnonymousClass1(this);
        }

        @Override // androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallbackProvider
        void postFrameCallback() {
            this.mChoreographer.postFrameCallback(this.mChoreographerCallback);
        }
    }

    static {
        sAnimatorHandler = new ThreadLocal();
    }

    AnimationHandler() {
        this.mDelayedCallbackStartTime = new SimpleArrayMap();
        this.mAnimationCallbacks = new ArrayList();
        this.mCallbackDispatcher = new AnimationCallbackDispatcher(this);
        this.mCurrentFrameTime = 0;
        this.mListDirty = false;
    }

    private void cleanUpList() {
        if (this.mListDirty == false) goto L15;
        int r3 = this.mAnimationCallbacks.size() - 1;
    L5:
        if (r3 < 0) goto L10;
        if (this.mAnimationCallbacks.get(r3) != null) goto L9;
        this.mAnimationCallbacks.remove(r3);
    L9:
        r3 = r3 - 1;
        goto L5
    L10:
        this.mListDirty = false;
        return;
    }

    public static long getFrameTime() {
        ThreadLocal<AnimationHandler> r3 = sAnimatorHandler;
        if (r3.get() != null) goto L7;
        return 0;
    L7:
        return r3.get().mCurrentFrameTime;
    }

    public static AnimationHandler getInstance() {
        ThreadLocal<AnimationHandler> r3 = sAnimatorHandler;
        if (r3.get() != null) goto L6;
        r3.set(new AnimationHandler());
    L6:
        return r3.get();
    }

    private boolean isCallbackDue(AnimationFrameCallback r5, long r6) {
        Long r3 = this.mDelayedCallbackStartTime.get(r5);
        if (r3 != null) goto L6;
        return true;
    L6:
        if (r3.longValue() >= r6) goto L9;
        this.mDelayedCallbackStartTime.remove(r5);
        return true;
    L9:
        return false;
    }

    public void addAnimationFrameCallback(AnimationFrameCallback r4, long r5) {
        if (this.mAnimationCallbacks.size() != 0) goto L6;
        getProvider().postFrameCallback();
    L6:
        if (this.mAnimationCallbacks.contains(r4) == true) goto L9;
        this.mAnimationCallbacks.add(r4);
    L9:
        if (r5 <= 0) goto L12;
        this.mDelayedCallbackStartTime.put(r4, Long.valueOf(SystemClock.uptimeMillis() + r5));
        return;
    }

    void doAnimationFrame(long r6) {
        long r3 = SystemClock.uptimeMillis();
        int r4 = 0;
    L4:
        if (r4 >= this.mAnimationCallbacks.size()) goto L12;
        AnimationFrameCallback r5 = this.mAnimationCallbacks.get(r4);
        if (r5 == null) goto L11;
        if (isCallbackDue(r5, r3) == false) goto L11;
        r5.doAnimationFrame(r6);
    L11:
        r4 = r4 + 1;
        goto L4
    L12:
        cleanUpList();
    }

    AnimationFrameCallbackProvider getProvider() {
        if (this.mProvider != null) goto L6;
        this.mProvider = new FrameCallbackProvider16(this.mCallbackDispatcher);
    L6:
        return this.mProvider;
    }

    public void removeCallback(AnimationFrameCallback r3) {
        this.mDelayedCallbackStartTime.remove(r3);
        int r4 = this.mAnimationCallbacks.indexOf(r3);
        if (r4 < 0) goto L6;
        this.mAnimationCallbacks.set(r4, null);
        this.mListDirty = true;
        return;
    }

    public void setProvider(AnimationFrameCallbackProvider r3) {
        this.mProvider = r3;
    }
}
