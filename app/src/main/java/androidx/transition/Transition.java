package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.annotation.DoNotInline;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.util.Consumer;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Transition implements Cloneable {
    static final boolean DBG = false;
    private static final int[] DEFAULT_MATCH_ORDER = null;
    private static final Animator[] EMPTY_ANIMATOR_ARRAY = null;
    private static final String LOG_TAG = "Transition";
    private static final int MATCH_FIRST = 1;
    public static final int MATCH_ID = 3;
    private static final String MATCH_ID_STR = "id";
    public static final int MATCH_INSTANCE = 1;
    private static final String MATCH_INSTANCE_STR = "instance";
    public static final int MATCH_ITEM_ID = 4;
    private static final String MATCH_ITEM_ID_STR = "itemId";
    private static final int MATCH_LAST = 4;
    public static final int MATCH_NAME = 2;
    private static final String MATCH_NAME_STR = "name";
    private static final PathMotion STRAIGHT_PATH_MOTION = null;
    private static ThreadLocal<ArrayMap<Animator, AnimationInfo>> sRunningAnimators;
    private Animator[] mAnimatorCache;
    ArrayList<Animator> mAnimators;
    boolean mCanRemoveViews;
    private Transition mCloneParent;
    ArrayList<Animator> mCurrentAnimators;
    long mDuration;
    private TransitionValuesMaps mEndValues;
    private ArrayList<TransitionValues> mEndValuesList;
    boolean mEnded;
    private EpicenterCallback mEpicenterCallback;
    private TimeInterpolator mInterpolator;
    private ArrayList<TransitionListener> mListeners;
    private TransitionListener[] mListenersCache;
    private int[] mMatchOrder;
    private String mName;
    private ArrayMap<String, String> mNameOverrides;
    int mNumInstances;
    TransitionSet mParent;
    private PathMotion mPathMotion;
    private boolean mPaused;
    TransitionPropagation mPropagation;
    SeekController mSeekController;
    long mSeekOffsetInParent;
    private long mStartDelay;
    private TransitionValuesMaps mStartValues;
    private ArrayList<TransitionValues> mStartValuesList;
    private ArrayList<View> mTargetChildExcludes;
    private ArrayList<View> mTargetExcludes;
    private ArrayList<Integer> mTargetIdChildExcludes;
    private ArrayList<Integer> mTargetIdExcludes;
    ArrayList<Integer> mTargetIds;
    private ArrayList<String> mTargetNameExcludes;
    private ArrayList<String> mTargetNames;
    private ArrayList<Class<?>> mTargetTypeChildExcludes;
    private ArrayList<Class<?>> mTargetTypeExcludes;
    private ArrayList<Class<?>> mTargetTypes;
    ArrayList<View> mTargets;
    long mTotalDuration;

    private static class AnimationInfo {
        Animator mAnimator;
        String mName;
        Transition mTransition;
        TransitionValues mValues;
        View mView;
        WindowId mWindowId;

        AnimationInfo(View r3, String r4, Transition r5, WindowId r6, TransitionValues r7, Animator r8) {
            this.mView = r3;
            this.mName = r4;
            this.mValues = r7;
            this.mWindowId = r6;
            this.mTransition = r5;
            this.mAnimator = r8;
        }
    }

    private static class ArrayListManager {
        private ArrayListManager() {
        }

        static <T> ArrayList<T> add(ArrayList<T> r3, T r4) {
            if (r3 != null) goto L5;
            r3 = new ArrayList();
        L5:
            if (r3.contains(r4) == true) goto L7;
            r3.add(r4);
        L7:
            return r3;
        }

        static <T> ArrayList<T> remove(ArrayList<T> r3, T r4) {
            if (r3 == null) goto L7;
            r3.remove(r4);
            if (r3.isEmpty() == false) goto L8;
            return null;
        L8:
            return r3;
        L7:
            return r3;
        }
    }

    public static abstract class EpicenterCallback {
        public EpicenterCallback() {
        }

        @Nullable
        public abstract Rect onGetEpicenter(@NonNull Transition r3);
    }

    @RequiresApi(26)
    private static class Impl26 {
        private Impl26() {
        }

        @DoNotInline
        static long getTotalDuration(Animator r3) {
            return r3.getTotalDuration();
        }

        @DoNotInline
        static void setCurrentPlayTime(Animator r3, long r4) {
            b.a((AnimatorSet) r3, r4);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface MatchOrder {
    }

    @RequiresApi(34)
    class SeekController extends TransitionListenerAdapter implements TransitionSeekController, DynamicAnimation.OnAnimationUpdateListener {
        private long mCurrentPlayTime;
        private boolean mIsCanceled;
        private boolean mIsReady;
        private Consumer<TransitionSeekController>[] mListenerCache;
        private ArrayList<Consumer<TransitionSeekController>> mOnProgressListeners;
        private ArrayList<Consumer<TransitionSeekController>> mOnReadyListeners;
        private Runnable mResetToStartState;
        private SpringAnimation mSpringAnimation;
        private final VelocityTracker1D mVelocityTracker;
        final /* synthetic */ Transition this$0;

        SeekController(Transition r3) {
            this.this$0 = r3;
            this.mCurrentPlayTime = -1;
            this.mOnReadyListeners = null;
            this.mOnProgressListeners = null;
            this.mListenerCache = null;
            this.mVelocityTracker = new VelocityTracker1D();
        }

        public static /* synthetic */ void a(SeekController r4, DynamicAnimation r5, boolean r6, float r7, float r8) {
            if (r6 == false) goto L4;
            r4.getClass();
            return;
        L4:
            if (r7 >= 1.0f) goto L12;
            long r9 = r4.getDurationMillis();
            Transition r10 = ((TransitionSet) r4.this$0).getTransitionAt(0);
            Transition r11 = Transition.access$000(r10);
            Transition.access$002(r10, null);
            r4.this$0.setCurrentPlayTimeMillis(-1, r4.mCurrentPlayTime);
            r4.this$0.setCurrentPlayTimeMillis(r9, -1);
            r4.mCurrentPlayTime = r9;
            Runnable r12 = r4.mResetToStartState;
            if (r12 == null) goto L8;
            r12.run();
        L8:
            r4.this$0.mAnimators.clear();
            if (r11 == null) goto L16;
            r11.notifyListeners(TransitionNotification.ON_END, true);
            return;
        L16:
            return;
        L12:
            r4.this$0.notifyListeners(TransitionNotification.ON_END, false);
        }

        private void callProgressListeners() {
            ArrayList<Consumer<TransitionSeekController>> r3 = this.mOnProgressListeners;
            if (r3 != null) goto L5;
            return;
        L5:
            if (r3.isEmpty() == true) goto L17;
            int r4 = this.mOnProgressListeners.size();
            if (this.mListenerCache != null) goto L10;
            this.mListenerCache = new Consumer[r4];
        L10:
            Consumer<TransitionSeekController>[] r5 = (Consumer[]) this.mOnProgressListeners.toArray(this.mListenerCache);
            this.mListenerCache = null;
            int r6 = 0;
        L11:
            if (r6 >= r4) goto L13;
            r5[r6].accept(this);
            r5[r6] = null;
            r6 = r6 + 1;
            goto L11
        L13:
            this.mListenerCache = r5;
            return;
        }

        private void ensureAnimation() {
            if (this.mSpringAnimation == null) goto L5;
            return;
        L5:
            this.mVelocityTracker.addDataPoint(AnimationUtils.currentAnimationTimeMillis(), this.mCurrentPlayTime);
            this.mSpringAnimation = new SpringAnimation(new FloatValueHolder());
            SpringForce r3 = new SpringForce();
            r3.setDampingRatio(1.0f);
            r3.setStiffness(200.0f);
            this.mSpringAnimation.setSpring(r3);
            this.mSpringAnimation.setStartValue(this.mCurrentPlayTime);
            this.mSpringAnimation.addUpdateListener(this);
            this.mSpringAnimation.setStartVelocity(this.mVelocityTracker.calculateVelocity());
            this.mSpringAnimation.setMaxValue(getDurationMillis() + 1);
            this.mSpringAnimation.setMinValue(-1.0f);
            this.mSpringAnimation.setMinimumVisibleChange(4.0f);
            this.mSpringAnimation.addEndListener(new c(this));
        }

        @Override // androidx.transition.TransitionSeekController
        public void addOnProgressChangedListener(@NonNull Consumer<TransitionSeekController> r3) {
            if (this.mOnProgressListeners != null) goto L5;
            this.mOnProgressListeners = new ArrayList();
        L5:
            this.mOnProgressListeners.add(r3);
        }

        @Override // androidx.transition.TransitionSeekController
        public void addOnReadyListener(@NonNull Consumer<TransitionSeekController> r3) {
            if (isReady() == false) goto L7;
            r3.accept(this);
            return;
        L7:
            if (this.mOnReadyListeners != null) goto L9;
            this.mOnReadyListeners = new ArrayList();
        L9:
            this.mOnReadyListeners.add(r3);
        }

        @Override // androidx.transition.TransitionSeekController
        public void animateToEnd() {
            ensureAnimation();
            this.mSpringAnimation.animateToFinalPosition(getDurationMillis() + 1);
        }

        @Override // androidx.transition.TransitionSeekController
        public void animateToStart(@NonNull Runnable r3) {
            this.mResetToStartState = r3;
            ensureAnimation();
            this.mSpringAnimation.animateToFinalPosition(0.0f);
        }

        @Override // androidx.transition.TransitionSeekController
        public float getCurrentFraction() {
            return getCurrentPlayTimeMillis() / getDurationMillis();
        }

        @Override // androidx.transition.TransitionSeekController
        public long getCurrentPlayTimeMillis() {
            return Math.min(getDurationMillis(), Math.max(0, this.mCurrentPlayTime));
        }

        @Override // androidx.transition.TransitionSeekController
        public long getDurationMillis() {
            return this.this$0.getTotalDurationMillis();
        }

        void initPlayTime() {
            long r3 = 0;
            if (getDurationMillis() != 0) goto L5;
            r3 = 1;
        L5:
            this.this$0.setCurrentPlayTimeMillis(r3, this.mCurrentPlayTime);
            this.mCurrentPlayTime = r3;
        }

        @Override // androidx.transition.TransitionSeekController
        public boolean isReady() {
            return this.mIsReady;
        }

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
        public void onAnimationUpdate(DynamicAnimation r5, float r6, float r7) {
            long r8 = Math.max(-1, Math.min(getDurationMillis() + 1, Math.round(r6)));
            this.this$0.setCurrentPlayTimeMillis(r8, this.mCurrentPlayTime);
            this.mCurrentPlayTime = r8;
            callProgressListeners();
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public void onTransitionCancel(@NonNull Transition r3) {
            this.mIsCanceled = true;
        }

        public void ready() {
            this.mIsReady = true;
            ArrayList<Consumer<TransitionSeekController>> r3 = this.mOnReadyListeners;
            if (r3 == null) goto L8;
            this.mOnReadyListeners = null;
            int r4 = 0;
        L6:
            if (r4 >= r3.size()) goto L8;
            r3.get(r4).accept(this);
            r4 = r4 + 1;
        L8:
            callProgressListeners();
        }

        @Override // androidx.transition.TransitionSeekController
        public void removeOnProgressChangedListener(@NonNull Consumer<TransitionSeekController> r3) {
            ArrayList<Consumer<TransitionSeekController>> r4 = this.mOnProgressListeners;
            if (r4 == null) goto L6;
            r4.remove(r3);
            return;
        }

        @Override // androidx.transition.TransitionSeekController
        public void removeOnReadyListener(@NonNull Consumer<TransitionSeekController> r3) {
            ArrayList<Consumer<TransitionSeekController>> r4 = this.mOnReadyListeners;
            if (r4 == null) goto L8;
            r4.remove(r3);
            if (this.mOnReadyListeners.isEmpty() == false) goto L9;
            this.mOnReadyListeners = null;
            return;
        L9:
            return;
        }

        @Override // androidx.transition.TransitionSeekController
        public void setCurrentFraction(float r3) {
            if (this.mSpringAnimation != null) goto L7;
            setCurrentPlayTimeMillis((long) (r3 * getDurationMillis()));
            return;
        L7:
            throw new IllegalStateException("setCurrentFraction() called after animation has been started");
        }

        @Override // androidx.transition.TransitionSeekController
        public void setCurrentPlayTimeMillis(long r5) {
            if (this.mSpringAnimation != null) goto L27;
            if (r5 != this.mCurrentPlayTime) goto L7;
            return;
        L7:
            if (isReady() == true) goto L10;
            return;
        L10:
            if (this.mIsCanceled == false) goto L12;
        L24:
            callProgressListeners();
            this.mVelocityTracker.addDataPoint(AnimationUtils.currentAnimationTimeMillis(), r5);
            return;
        L12:
            if (r5 == 0) goto L14;
        L16:
            long r3 = getDurationMillis();
            if (r5 == r3) goto L19;
        L21:
            long r4 = this.mCurrentPlayTime;
            if (r5 == r4) goto L24;
            this.this$0.setCurrentPlayTimeMillis(r5, r4);
            this.mCurrentPlayTime = r5;
            goto L24
        L19:
            if (this.mCurrentPlayTime >= r3) goto L21;
            r5 = 1 + r3;
            goto L21
        L14:
            if (this.mCurrentPlayTime <= 0) goto L16;
            r5 = -1;
            goto L21
        L27:
            throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
        }
    }

    public interface TransitionListener {
        void onTransitionCancel(@NonNull Transition r3);

        void onTransitionEnd(@NonNull Transition r3);

        default void onTransitionEnd(@NonNull Transition r3, boolean r4) {
            onTransitionEnd(r3);
        }

        void onTransitionPause(@NonNull Transition r3);

        void onTransitionResume(@NonNull Transition r3);

        void onTransitionStart(@NonNull Transition r3);

        default void onTransitionStart(@NonNull Transition r3, boolean r4) {
            onTransitionStart(r3);
        }
    }

    interface TransitionNotification {
        public static final TransitionNotification ON_CANCEL = null;
        public static final TransitionNotification ON_END = null;
        public static final TransitionNotification ON_PAUSE = null;
        public static final TransitionNotification ON_RESUME = null;
        public static final TransitionNotification ON_START = null;

        static {
            ON_START = new d();
            ON_END = new e();
            ON_CANCEL = new f();
            ON_PAUSE = new g();
            ON_RESUME = new h();
        }

        static /* synthetic */ void a(TransitionListener r3, Transition r4, boolean r5) {
            r3.onTransitionResume(r4);
        }

        static /* synthetic */ void b(TransitionListener r3, Transition r4, boolean r5) {
            r3.onTransitionCancel(r4);
        }

        static /* synthetic */ void c(TransitionListener r3, Transition r4, boolean r5) {
            r3.onTransitionPause(r4);
        }

        void notifyListener(@NonNull TransitionListener r3, @NonNull Transition r4, boolean r5);
    }

    static {
        EMPTY_ANIMATOR_ARRAY = new Animator[0];
        DEFAULT_MATCH_ORDER = new int[]{2, 1, 3, 4};
        STRAIGHT_PATH_MOTION = new AnonymousClass1();
        sRunningAnimators = new ThreadLocal();
    }

    public Transition() {
        this.mName = getClass().getName();
        this.mStartDelay = -1;
        this.mDuration = -1;
        this.mInterpolator = null;
        this.mTargetIds = new ArrayList();
        this.mTargets = new ArrayList();
        this.mTargetNames = null;
        this.mTargetTypes = null;
        this.mTargetIdExcludes = null;
        this.mTargetExcludes = null;
        this.mTargetTypeExcludes = null;
        this.mTargetNameExcludes = null;
        this.mTargetIdChildExcludes = null;
        this.mTargetChildExcludes = null;
        this.mTargetTypeChildExcludes = null;
        this.mStartValues = new TransitionValuesMaps();
        this.mEndValues = new TransitionValuesMaps();
        this.mParent = null;
        this.mMatchOrder = DEFAULT_MATCH_ORDER;
        this.mCanRemoveViews = false;
        this.mCurrentAnimators = new ArrayList();
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        this.mNumInstances = 0;
        this.mPaused = false;
        this.mEnded = false;
        this.mCloneParent = null;
        this.mListeners = null;
        this.mAnimators = new ArrayList();
        this.mPathMotion = STRAIGHT_PATH_MOTION;
    }

    static /* synthetic */ Transition access$000(Transition r3) {
        return r3.mCloneParent;
    }

    static /* synthetic */ Transition access$002(Transition r3, Transition r4) {
        r3.mCloneParent = r4;
        return r4;
    }

    private void addUnmatched(ArrayMap<View, TransitionValues> r6, ArrayMap<View, TransitionValues> r7) {
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r4 >= r6.size()) goto L10;
        TransitionValues r5 = r6.valueAt(r4);
        if (isValidTarget(r5.view) == false) goto L8;
        this.mStartValuesList.add(r5);
        this.mEndValuesList.add(null);
    L8:
        r4 = r4 + 1;
    L10:
        if (r3 >= r7.size()) goto L15;
        TransitionValues r8 = r7.valueAt(r3);
        if (isValidTarget(r8.view) == false) goto L14;
        this.mEndValuesList.add(r8);
        this.mStartValuesList.add(null);
    L14:
        r3 = r3 + 1;
        goto L10
    }

    private static void addViewValues(TransitionValuesMaps r3, View r4, TransitionValues r5) {
        r3.mViewValues.put(r4, r5);
        int r6 = r4.getId();
        if (r6 >= 0) goto L5;
    L8:
        String r7 = ViewCompat.getTransitionName(r4);
        if (r7 == null) goto L15;
        if (r3.mNameValues.containsKey(r7) == false) goto L13;
        r3.mNameValues.put(r7, null);
        goto L15
    L13:
        r3.mNameValues.put(r7, r4);
    L15:
        if ((r4.getParent() instanceof ListView) == false) goto L26;
        ListView r8 = (ListView) r4.getParent();
        if (r8.getAdapter().hasStableIds() == false) goto L27;
        long r9 = r8.getItemIdAtPosition(r8.getPositionForView(r4));
        if (r3.mItemIdValues.indexOfKey(r9) < 0) goto L24;
        View r10 = r3.mItemIdValues.get(r9);
        if (r10 == null) goto L28;
        r10.setHasTransientState(false);
        r3.mItemIdValues.put(r9, null);
        return;
    L28:
        return;
    L24:
        r4.setHasTransientState(true);
        r3.mItemIdValues.put(r9, r4);
        return;
    L27:
        return;
    L26:
        return;
    L5:
        if (r3.mIdValues.indexOfKey(r6) < 0) goto L7;
        r3.mIdValues.put(r6, null);
        goto L8
    L7:
        r3.mIdValues.put(r6, r4);
        goto L8
    }

    private static boolean alreadyContains(int[] r4, int r5) {
        int r3 = r4[r5];
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L9;
        if (r4[r6] == r3) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private void captureHierarchy(View r6, boolean r7) {
        if (r6 == null) goto L62;
        int r3 = r6.getId();
        ArrayList<Integer> r4 = this.mTargetIdExcludes;
        if (r4 != null) goto L7;
    L9:
        ArrayList<View> r5 = this.mTargetExcludes;
        if (r5 != null) goto L12;
    L14:
        ArrayList<Class<?>> r8 = this.mTargetTypeExcludes;
        int r9 = 0;
        if (r8 == null) goto L23;
        int r10 = r8.size();
        int r11 = 0;
    L17:
        if (r11 >= r10) goto L23;
        if (this.mTargetTypeExcludes.get(r11).isInstance(r6) == true) goto L67;
        r11 = r11 + 1;
        goto L17
    L67:
        return;
    L23:
        if ((r6.getParent() instanceof ViewGroup) == false) goto L33;
        TransitionValues r12 = new TransitionValues(r6);
        if (r7 == false) goto L27;
        captureStartValues(r12);
    L28:
        r12.mTargetedTransitions.add(this);
        capturePropagationValues(r12);
        if (r7 == false) goto L31;
        addViewValues(this.mStartValues, r6, r12);
        goto L33
    L31:
        addViewValues(this.mEndValues, r6, r12);
        goto L33
    L27:
        captureEndValues(r12);
    L33:
        if ((r6 instanceof ViewGroup) == false) goto L56;
        ArrayList<Integer> r13 = this.mTargetIdChildExcludes;
        if (r13 != null) goto L37;
    L39:
        ArrayList<View> r14 = this.mTargetChildExcludes;
        if (r14 != null) goto L42;
    L44:
        ArrayList<Class<?>> r15 = this.mTargetTypeChildExcludes;
        if (r15 == null) goto L52;
        int r16 = r15.size();
        int r17 = 0;
    L47:
        if (r17 >= r16) goto L52;
        if (this.mTargetTypeChildExcludes.get(r17).isInstance(r6) == true) goto L68;
        r17 = r17 + 1;
        goto L47
    L68:
        return;
    L52:
        ViewGroup r18 = (ViewGroup) r6;
    L54:
        if (r9 >= r18.getChildCount()) goto L69;
        captureHierarchy(r18.getChildAt(r9), r7);
        r9 = r9 + 1;
        goto L54
    L69:
        return;
    L42:
        if (r14.contains(r6) == false) goto L44;
        return;
    L37:
        if (r13.contains(Integer.valueOf(r3)) == false) goto L39;
        return;
    L56:
        return;
    L12:
        if (r5.contains(r6) == false) goto L14;
        return;
    L7:
        if (r4.contains(Integer.valueOf(r3)) == false) goto L9;
        return;
    }

    private ArrayList<Integer> excludeId(ArrayList<Integer> r3, int r4, boolean r5) {
        if (r4 <= 0) goto L8;
        if (r5 == false) goto L7;
        return ArrayListManager.add(r3, Integer.valueOf(r4));
    L7:
        return ArrayListManager.remove(r3, Integer.valueOf(r4));
    L8:
        return r3;
    }

    private static <T> ArrayList<T> excludeObject(ArrayList<T> r3, T r4, boolean r5) {
        if (r4 == null) goto L8;
        if (r5 == false) goto L7;
        return ArrayListManager.add(r3, r4);
    L7:
        return ArrayListManager.remove(r3, r4);
    L8:
        return r3;
    }

    private ArrayList<Class<?>> excludeType(ArrayList<Class<?>> r3, Class<?> r4, boolean r5) {
        if (r4 == null) goto L8;
        if (r5 == false) goto L7;
        return ArrayListManager.add(r3, r4);
    L7:
        return ArrayListManager.remove(r3, r4);
    L8:
        return r3;
    }

    private ArrayList<View> excludeView(ArrayList<View> r3, View r4, boolean r5) {
        if (r4 == null) goto L8;
        if (r5 == false) goto L7;
        return ArrayListManager.add(r3, r4);
    L7:
        return ArrayListManager.remove(r3, r4);
    L8:
        return r3;
    }

    private static ArrayMap<Animator, AnimationInfo> getRunningAnimators() {
        ArrayMap<Animator, AnimationInfo> r3 = sRunningAnimators.get();
        if (r3 != null) goto L6;
        ArrayMap<Animator, AnimationInfo> r4 = new ArrayMap();
        sRunningAnimators.set(r4);
        return r4;
    L6:
        return r3;
    }

    private static boolean isValidMatch(int r3) {
        if (r3 >= 1) goto L5;
        return false;
    L5:
        if (r3 > 4) goto L9;
        return true;
    L9:
        return false;
    }

    private static boolean isValueChanged(TransitionValues r3, TransitionValues r4, String r5) {
        Object r6 = r3.values.get(r5);
        Object r7 = r4.values.get(r5);
        if (r6 != null) goto L8;
        if (r7 != null) goto L8;
        return false;
    L8:
        if (r6 == null) goto L13;
        if (r7 == null) goto L13;
        return !r6.equals(r7);
    L13:
        return true;
    }

    private void matchIds(ArrayMap<View, TransitionValues> r8, ArrayMap<View, TransitionValues> r9, SparseArray<View> r10, SparseArray<View> r11) {
        int r3 = r10.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L17;
        View r5 = r10.valueAt(r4);
        if (r5 == null) goto L16;
        if (isValidTarget(r5) == false) goto L16;
        View r6 = r11.get(r10.keyAt(r4));
        if (r6 == null) goto L16;
        if (isValidTarget(r6) == false) goto L16;
        TransitionValues r7 = r8.get(r5);
        TransitionValues r12 = r9.get(r6);
        if (r7 == null) goto L16;
        if (r12 == null) goto L16;
        this.mStartValuesList.add(r7);
        this.mEndValuesList.add(r12);
        r8.remove(r5);
        r9.remove(r6);
    L16:
        r4 = r4 + 1;
        goto L3
    }

    private void matchInstances(ArrayMap<View, TransitionValues> r5, ArrayMap<View, TransitionValues> r6) {
        int r3 = r5.size() - 1;
    L3:
        if (r3 < 0) goto L14;
        View r4 = r5.keyAt(r3);
        if (r4 == null) goto L13;
        if (isValidTarget(r4) == false) goto L13;
        TransitionValues r7 = r6.remove(r4);
        if (r7 == null) goto L13;
        if (isValidTarget(r7.view) == false) goto L13;
        this.mStartValuesList.add(r5.removeAt(r3));
        this.mEndValuesList.add(r7);
    L13:
        r3 = r3 - 1;
        goto L3
    }

    private void matchItemIds(ArrayMap<View, TransitionValues> r8, ArrayMap<View, TransitionValues> r9, LongSparseArray<View> r10, LongSparseArray<View> r11) {
        int r3 = r10.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L17;
        View r5 = r10.valueAt(r4);
        if (r5 == null) goto L16;
        if (isValidTarget(r5) == false) goto L16;
        View r6 = r11.get(r10.keyAt(r4));
        if (r6 == null) goto L16;
        if (isValidTarget(r6) == false) goto L16;
        TransitionValues r7 = r8.get(r5);
        TransitionValues r12 = r9.get(r6);
        if (r7 == null) goto L16;
        if (r12 == null) goto L16;
        this.mStartValuesList.add(r7);
        this.mEndValuesList.add(r12);
        r8.remove(r5);
        r9.remove(r6);
    L16:
        r4 = r4 + 1;
        goto L3
    }

    private void matchNames(ArrayMap<View, TransitionValues> r8, ArrayMap<View, TransitionValues> r9, ArrayMap<String, View> r10, ArrayMap<String, View> r11) {
        int r3 = r10.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L17;
        View r5 = r10.valueAt(r4);
        if (r5 == null) goto L16;
        if (isValidTarget(r5) == false) goto L16;
        View r6 = r11.get(r10.keyAt(r4));
        if (r6 == null) goto L16;
        if (isValidTarget(r6) == false) goto L16;
        TransitionValues r7 = r8.get(r5);
        TransitionValues r12 = r9.get(r6);
        if (r7 == null) goto L16;
        if (r12 == null) goto L16;
        this.mStartValuesList.add(r7);
        this.mEndValuesList.add(r12);
        r8.remove(r5);
        r9.remove(r6);
    L16:
        r4 = r4 + 1;
        goto L3
    }

    private void matchStartAndEnd(TransitionValuesMaps r6, TransitionValuesMaps r7) {
        ArrayMap<View, TransitionValues> r3 = new ArrayMap(r6.mViewValues);
        ArrayMap<View, TransitionValues> r4 = new ArrayMap(r7.mViewValues);
        int r5 = 0;
    L3:
        int[] r8 = this.mMatchOrder;
        if (r5 >= r8.length) goto L19;
        int r9 = r8[r5];
        if (r9 != 1) goto L8;
        matchInstances(r3, r4);
    L18:
        r5 = r5 + 1;
        goto L3
    L8:
        if (r9 != 2) goto L10;
        matchNames(r3, r4, r6.mNameValues, r7.mNameValues);
        goto L18
    L10:
        if (r9 != 3) goto L12;
        matchIds(r3, r4, r6.mIdValues, r7.mIdValues);
        goto L18
    L12:
        if (r9 != 4) goto L18;
        matchItemIds(r3, r4, r6.mItemIdValues, r7.mItemIdValues);
        goto L18
    L19:
        addUnmatched(r3, r4);
    }

    private void notifyFromTransition(Transition r6, TransitionNotification r7, boolean r8) {
        Transition r3 = this.mCloneParent;
        if (r3 == null) goto L5;
        r3.notifyFromTransition(r6, r7, r8);
    L5:
        ArrayList<TransitionListener> r4 = this.mListeners;
        if (r4 != null) goto L8;
        return;
    L8:
        if (r4.isEmpty() == true) goto L19;
        int r5 = this.mListeners.size();
        TransitionListener[] r9 = this.mListenersCache;
        if (r9 != null) goto L12;
        r9 = new TransitionListener[r5];
    L12:
        this.mListenersCache = null;
        TransitionListener[] r10 = (TransitionListener[]) this.mListeners.toArray(r9);
        int r11 = 0;
    L13:
        if (r11 >= r5) goto L15;
        r7.notifyListener(r10[r11], r6, r8);
        r10[r11] = null;
        r11 = r11 + 1;
        goto L13
    L15:
        this.mListenersCache = r10;
        return;
    }

    private static int[] parseMatchOrder(String r6) {
        StringTokenizer r3 = new StringTokenizer(r6, ",");
        int[] r7 = new int[r3.countTokens()];
        int r4 = 0;
    L4:
        if (r3.hasMoreTokens() == false) goto L23;
        String r5 = r3.nextToken().trim();
        if ("id".equalsIgnoreCase(r5) == false) goto L9;
        r7[r4] = 3;
    L20:
        r4 = r4 + 1;
        goto L4
    L9:
        if (MATCH_INSTANCE_STR.equalsIgnoreCase(r5) == false) goto L12;
        r7[r4] = 1;
        goto L20
    L12:
        if ("name".equalsIgnoreCase(r5) == false) goto L15;
        r7[r4] = 2;
        goto L20
    L15:
        if (MATCH_ITEM_ID_STR.equalsIgnoreCase(r5) == false) goto L18;
        r7[r4] = 4;
        goto L20
    L18:
        if (r5.isEmpty() == false) goto L22;
        int[] r8 = new int[r7.length - 1];
        System.arraycopy(r7, 0, r8, 0, r4);
        r4 = r4 - 1;
        r7 = r8;
        goto L20
    L22:
        throw new InflateException("Unknown match type in matchOrder: '" + r5 + "'");
    L23:
        return r7;
    }

    private void runAnimator(Animator r3, final ArrayMap<Animator, AnimationInfo> r4) {
        if (r3 == null) goto L5;
        r3.addListener(new AnonymousClass2(this, r4));
        animate(r3);
        return;
    }

    @NonNull
    public Transition addListener(@NonNull TransitionListener r3) {
        if (this.mListeners != null) goto L5;
        this.mListeners = new ArrayList();
    L5:
        this.mListeners.add(r3);
        return this;
    }

    @NonNull
    public Transition addTarget(@NonNull View r3) {
        this.mTargets.add(r3);
        return this;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    protected void animate(@Nullable Animator r5) {
        if (r5 != null) goto L6;
        end();
        return;
    L6:
        if (getDuration() < 0) goto L9;
        r5.setDuration(getDuration());
    L9:
        if (getStartDelay() < 0) goto L12;
        r5.setStartDelay(getStartDelay() + r5.getStartDelay());
    L12:
        if (getInterpolator() == null) goto L14;
        r5.setInterpolator(getInterpolator());
    L14:
        r5.addListener(new AnonymousClass3(this));
        r5.start();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    protected void cancel() {
        int r3 = this.mCurrentAnimators.size();
        Animator[] r4 = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        int r5 = r3 - 1;
    L3:
        if (r5 < 0) goto L5;
        Animator r6 = r4[r5];
        r4[r5] = null;
        r6.cancel();
        r5 = r5 - 1;
        goto L3
    L5:
        this.mAnimatorCache = r4;
        notifyListeners(TransitionNotification.ON_CANCEL, false);
    }

    public abstract void captureEndValues(@NonNull TransitionValues r3);

    void capturePropagationValues(TransitionValues r5) {
        if (this.mPropagation != null) goto L5;
        return;
    L5:
        if (r5.values.isEmpty() == true) goto L20;
        String[] r3 = this.mPropagation.getPropagationProperties();
        if (r3 == null) goto L21;
        int r4 = 0;
    L11:
        if (r4 >= r3.length) goto L22;
        if (r5.values.containsKey(r3[r4]) == false) goto L14;
        r4 = r4 + 1;
        goto L11
    L14:
        this.mPropagation.captureValues(r5);
        return;
    L22:
        return;
    L21:
        return;
    }

    public abstract void captureStartValues(@NonNull TransitionValues r3);

    void captureValues(@NonNull ViewGroup r6, boolean r7) {
        clearValues(r7);
        int r3 = 0;
        if (this.mTargetIds.size() <= 0) goto L5;
    L6:
        ArrayList<String> r4 = this.mTargetNames;
        if (r4 != null) goto L9;
    L10:
        ArrayList<Class<?>> r5 = this.mTargetTypes;
        if (r5 != null) goto L13;
    L16:
        int r8 = 0;
    L18:
        if (r8 >= this.mTargetIds.size()) goto L30;
        View r9 = r6.findViewById(this.mTargetIds.get(r8).intValue());
        if (r9 == null) goto L29;
        TransitionValues r10 = new TransitionValues(r9);
        if (r7 == false) goto L24;
        captureStartValues(r10);
    L25:
        r10.mTargetedTransitions.add(this);
        capturePropagationValues(r10);
        if (r7 == false) goto L28;
        addViewValues(this.mStartValues, r9, r10);
        goto L29
    L28:
        addViewValues(this.mEndValues, r9, r10);
        goto L29
    L24:
        captureEndValues(r10);
    L29:
        r8 = r8 + 1;
        goto L18
    L30:
        int r11 = 0;
    L32:
        if (r11 >= this.mTargets.size()) goto L42;
        View r12 = this.mTargets.get(r11);
        TransitionValues r13 = new TransitionValues(r12);
        if (r7 == false) goto L36;
        captureStartValues(r13);
    L37:
        r13.mTargetedTransitions.add(this);
        capturePropagationValues(r13);
        if (r7 == false) goto L40;
        addViewValues(this.mStartValues, r12, r13);
    L41:
        r11 = r11 + 1;
        goto L32
    L40:
        addViewValues(this.mEndValues, r12, r13);
        goto L41
    L36:
        captureEndValues(r13);
    L42:
        if (r7 == true) goto L53;
        ArrayMap<String, String> r14 = this.mNameOverrides;
        if (r14 == null) goto L65;
        int r15 = r14.size();
        ArrayList r16 = new ArrayList(r15);
        int r17 = 0;
    L46:
        if (r17 >= r15) goto L48;
        r16.add(this.mStartValues.mNameValues.remove(this.mNameOverrides.keyAt(r17)));
        r17 = r17 + 1;
    L48:
        if (r3 >= r15) goto L66;
        View r18 = (View) r16.get(r3);
        if (r18 == null) goto L52;
        this.mStartValues.mNameValues.put(this.mNameOverrides.valueAt(r3), r18);
    L52:
        r3 = r3 + 1;
        goto L48
    L66:
        return;
    L65:
        return;
    L53:
        return;
    L13:
        if (r5.isEmpty() == true) goto L16;
    L15:
        captureHierarchy(r6, r7);
        goto L42
    L9:
        if (r4.isEmpty() == false) goto L15;
    L5:
        if (this.mTargets.size() <= 0) goto L15;
        goto L6
    }

    void clearValues(boolean r3) {
        if (r3 == false) goto L5;
        this.mStartValues.mViewValues.clear();
        this.mStartValues.mIdValues.clear();
        this.mStartValues.mItemIdValues.clear();
        return;
    L5:
        this.mEndValues.mViewValues.clear();
        this.mEndValues.mIdValues.clear();
        this.mEndValues.mItemIdValues.clear();
    }

    @NonNull
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object mo202clone() throws CloneNotSupportedException {
        return clone();
    }

    @Nullable
    public Animator createAnimator(@NonNull ViewGroup r3, @Nullable TransitionValues r4, @Nullable TransitionValues r5) {
        return null;
    }

    void createAnimators(@NonNull ViewGroup r23, @NonNull TransitionValuesMaps r24, @NonNull TransitionValuesMaps r25, @NonNull ArrayList<TransitionValues> r26, @NonNull ArrayList<TransitionValues> r27) {
        ArrayMap<Animator, AnimationInfo> r8 = getRunningAnimators();
        SparseIntArray r9 = new SparseIntArray();
        int r10 = r26.size();
        if (getRootTransition().mSeekController == null) goto L5;
        boolean r12 = true;
    L6:
        long r3 = Long.MAX_VALUE;
        int r13 = 0;
    L7:
        if (r13 >= r10) goto L65;
        TransitionValues r4 = r26.get(r13);
        TransitionValues r5 = r27.get(r13);
        if (r4 != null) goto L11;
    L13:
        if (r5 != null) goto L15;
    L17:
        if (r4 != null) goto L20;
        if (r5 != null) goto L20;
    L19:
        int r17 = r10;
        boolean r18 = r12;
        int r19 = r13;
    L63:
        r13 = r19 + 1;
        r10 = r17;
        r12 = r18;
    L20:
        if (r4 == null) goto L24;
        if (r5 == null) goto L24;
        if (isTransitionRequired(r4, r5) == false) goto L19;
    L24:
        Animator r6 = createAnimator(r23, r4, r5);
        if (r6 == null) goto L19;
        if (r5 == null) goto L53;
        View r7 = r5.view;
        String[] r11 = getTransitionProperties();
        if (r11 != null) goto L30;
    L51:
        View r20 = r7;
        r17 = r10;
        r18 = r12;
        r19 = r13;
        Animator r14 = r6;
        TransitionValues r15 = null;
    L52:
        Animator r16 = r14;
        View r21 = r20;
    L54:
        if (r16 == null) goto L63;
        TransitionPropagation r110 = this.mPropagation;
        if (r110 == null) goto L58;
        long r111 = r110.getStartDelay(r23, this, r4, r5);
        r9.put(this.mAnimators.size(), (int) r111);
        r3 = Math.min(r111, r3);
    L58:
        long r112 = r3;
        View r22 = r21;
        TransitionValues r28 = r15;
        Animator r29 = r16;
        AnimationInfo r30 = new AnimationInfo(r22, getName(), this, r23.getWindowId(), r28, r29);
        if (r18 == false) goto L61;
        AnimatorSet r31 = new AnimatorSet();
        r31.play(r29);
        Animator r32 = r31;
    L62:
        r8.put(r32, r30);
        this.mAnimators.add(r32);
        r3 = r112;
        goto L63
    L61:
        r32 = r29;
        goto L62
    L30:
        if (r11.length <= 0) goto L51;
        r15 = new TransitionValues(r7);
        r17 = r10;
        r18 = r12;
        TransitionValues r113 = r25.mViewValues.get(r7);
        r19 = r13;
        if (r113 == null) goto L37;
        int r114 = 0;
    L35:
        if (r114 >= r11.length) goto L37;
        Map<String, Object> r115 = r15.values;
        int r210 = r114;
        String r116 = r11[r210];
        r115.put(r116, r113.values.get(r116));
        r114 = r210 + 1;
        r11 = r11;
    L37:
        int r117 = r8.size();
        int r118 = 0;
    L38:
        if (r118 >= r117) goto L50;
        AnimationInfo r119 = r8.get(r8.keyAt(r118));
        if (r119.mValues != null) goto L42;
    L48:
        r20 = r7;
    L49:
        r118 = r118 + 1;
        r7 = r20;
        goto L38
    L42:
        if (r119.mView != r7) goto L48;
        r20 = r7;
        if (r119.mName.equals(getName()) == false) goto L49;
        if (r119.mValues.equals(r15) == false) goto L49;
        r14 = null;
        goto L52
    L50:
        r20 = r7;
        r14 = r6;
        goto L52
    L53:
        r16 = r6;
        r17 = r10;
        r18 = r12;
        r19 = r13;
        r21 = r4.view;
        r15 = null;
        goto L54
    L15:
        if (r5.mTargetedTransitions.contains(this) == true) goto L17;
        r5 = null;
        goto L17
    L11:
        if (r4.mTargetedTransitions.contains(this) == true) goto L13;
        r4 = null;
        goto L13
    L65:
        if (r9.size() == 0) goto L70;
        int r120 = 0;
    L68:
        if (r120 >= r9.size()) goto L82;
        AnimationInfo r33 = r8.get(this.mAnimators.get(r9.keyAt(r120)));
        r33.mAnimator.setStartDelay((((long) r9.valueAt(r120)) - r3) + r33.mAnimator.getStartDelay());
        r120 = r120 + 1;
        goto L68
    L82:
        return;
    L70:
        return;
    L5:
        r12 = false;
        goto L6
    }

    @NonNull
    @RequiresApi(34)
    TransitionSeekController createSeekController() {
        SeekController r3 = new SeekController(this);
        this.mSeekController = r3;
        addListener(r3);
        return this.mSeekController;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    protected void end() {
        int r3 = this.mNumInstances - 1;
        this.mNumInstances = r3;
        if (r3 != 0) goto L26;
        notifyListeners(TransitionNotification.ON_END, false);
        int r4 = 0;
    L6:
        if (r4 >= this.mStartValues.mItemIdValues.size()) goto L11;
        View r5 = this.mStartValues.mItemIdValues.valueAt(r4);
        if (r5 == null) goto L10;
        r5.setHasTransientState(false);
    L10:
        r4 = r4 + 1;
        goto L6
    L11:
        int r6 = 0;
    L13:
        if (r6 >= this.mEndValues.mItemIdValues.size()) goto L18;
        View r7 = this.mEndValues.mItemIdValues.valueAt(r6);
        if (r7 == null) goto L17;
        r7.setHasTransientState(false);
    L17:
        r6 = r6 + 1;
        goto L13
    L18:
        this.mEnded = true;
        return;
    }

    @NonNull
    public Transition excludeChildren(@NonNull View r3, boolean r4) {
        this.mTargetChildExcludes = excludeView(this.mTargetChildExcludes, r3, r4);
        return this;
    }

    @NonNull
    public Transition excludeTarget(@NonNull View r3, boolean r4) {
        this.mTargetExcludes = excludeView(this.mTargetExcludes, r3, r4);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    void forceToEnd(@Nullable ViewGroup r5) {
        ArrayMap<Animator, AnimationInfo> r3 = getRunningAnimators();
        int r4 = r3.size();
        if (r5 == null) goto L14;
        if (r4 == 0) goto L19;
        WindowId r6 = r5.getWindowId();
        ArrayMap r7 = new ArrayMap(r3);
        r3.clear();
        int r8 = r4 - 1;
    L7:
        if (r8 < 0) goto L20;
        AnimationInfo r9 = (AnimationInfo) r7.valueAt(r8);
        if (r9.mView == null) goto L13;
        if (r6.equals(r9.mWindowId) == false) goto L13;
        ((Animator) r7.keyAt(r8)).end();
    L13:
        r8 = r8 - 1;
        goto L7
    L20:
        return;
    L19:
        return;
    }

    public long getDuration() {
        return this.mDuration;
    }

    @Nullable
    public Rect getEpicenter() {
        EpicenterCallback r3 = this.mEpicenterCallback;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.onGetEpicenter(this);
    }

    @Nullable
    public EpicenterCallback getEpicenterCallback() {
        return this.mEpicenterCallback;
    }

    @Nullable
    public TimeInterpolator getInterpolator() {
        return this.mInterpolator;
    }

    TransitionValues getMatchedTransitionValues(View r6, boolean r7) {
        TransitionSet r3 = this.mParent;
        if (r3 != null) goto L5;
        if (r7 == false) goto L8;
        ArrayList<TransitionValues> r4 = this.mStartValuesList;
    L10:
        if (r4 != null) goto L12;
        return null;
    L12:
        int r5 = r4.size();
        int r8 = 0;
    L13:
        if (r8 >= r5) goto L21;
        TransitionValues r9 = r4.get(r8);
        if (r9 == null) goto L16;
        if (r9.view == r6) goto L22;
        r8 = r8 + 1;
    L22:
        if (r8 < 0) goto L28;
        if (r7 == false) goto L25;
        ArrayList<TransitionValues> r10 = this.mEndValuesList;
    L27:
        return r10.get(r8);
    L25:
        r10 = this.mStartValuesList;
        goto L27
    L28:
        return null;
    L16:
        return null;
    L21:
        r8 = -1;
        goto L22
    L8:
        r4 = this.mEndValuesList;
        goto L10
    L5:
        return r3.getMatchedTransitionValues(r6, r7);
    }

    @NonNull
    public String getName() {
        return this.mName;
    }

    @NonNull
    public PathMotion getPathMotion() {
        return this.mPathMotion;
    }

    @Nullable
    public TransitionPropagation getPropagation() {
        return this.mPropagation;
    }

    @NonNull
    public final Transition getRootTransition() {
        TransitionSet r3 = this.mParent;
        if (r3 != null) goto L5;
        return this;
    L5:
        return r3.getRootTransition();
    }

    public long getStartDelay() {
        return this.mStartDelay;
    }

    @NonNull
    public List<Integer> getTargetIds() {
        return this.mTargetIds;
    }

    @Nullable
    public List<String> getTargetNames() {
        return this.mTargetNames;
    }

    @Nullable
    public List<Class<?>> getTargetTypes() {
        return this.mTargetTypes;
    }

    @NonNull
    public List<View> getTargets() {
        return this.mTargets;
    }

    final long getTotalDurationMillis() {
        return this.mTotalDuration;
    }

    @Nullable
    public String[] getTransitionProperties() {
        return null;
    }

    @Nullable
    public TransitionValues getTransitionValues(@NonNull View r3, boolean r4) {
        TransitionSet r5 = this.mParent;
        if (r5 != null) goto L5;
        if (r4 == false) goto L8;
        TransitionValuesMaps r6 = this.mStartValues;
    L10:
        return r6.mViewValues.get(r3);
    L8:
        r6 = this.mEndValues;
        goto L10
    L5:
        return r5.getTransitionValues(r3, r4);
    }

    boolean hasAnimators() {
        return !this.mCurrentAnimators.isEmpty();
    }

    public boolean isSeekingSupported() {
        return false;
    }

    public boolean isTransitionRequired(@Nullable TransitionValues r7, @Nullable TransitionValues r8) {
        if (r7 == null) goto L19;
        if (r8 == null) goto L19;
        String[] r3 = getTransitionProperties();
        if (r3 == null) goto L13;
        int r4 = r3.length;
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L19;
        if (isValueChanged(r7, r8, r3[r5]) == true) goto L11;
        r5 = r5 + 1;
        goto L8
    L11:
        return true;
    L13:
        Iterator<String> r6 = r7.values.keySet().iterator();
    L15:
        if (r6.hasNext() == false) goto L19;
        if (isValueChanged(r7, r8, r6.next()) == false) goto L15;
        return true;
    L19:
        return false;
    }

    boolean isValidTarget(View r6) {
        int r3 = r6.getId();
        ArrayList<Integer> r4 = this.mTargetIdExcludes;
        if (r4 != null) goto L5;
    L7:
        ArrayList<View> r5 = this.mTargetExcludes;
        if (r5 != null) goto L10;
    L12:
        ArrayList<Class<?>> r7 = this.mTargetTypeExcludes;
        if (r7 == null) goto L21;
        int r8 = r7.size();
        int r9 = 0;
    L15:
        if (r9 >= r8) goto L21;
        if (this.mTargetTypeExcludes.get(r9).isInstance(r6) == true) goto L18;
        r9 = r9 + 1;
        goto L15
    L18:
        return false;
    L21:
        if (this.mTargetNameExcludes == null) goto L28;
        if (ViewCompat.getTransitionName(r6) == null) goto L28;
        if (this.mTargetNameExcludes.contains(ViewCompat.getTransitionName(r6)) == false) goto L28;
        return false;
    L28:
        if (this.mTargetIds.size() != 0) goto L41;
        if (this.mTargets.size() != 0) goto L41;
        ArrayList<Class<?>> r10 = this.mTargetTypes;
        if (r10 != null) goto L34;
    L35:
        ArrayList<String> r11 = this.mTargetNames;
        if (r11 != null) goto L38;
    L39:
        return true;
    L38:
        if (r11.isEmpty() == false) goto L41;
    L34:
        if (r10.isEmpty() == true) goto L35;
    L41:
        if (this.mTargetIds.contains(Integer.valueOf(r3)) == false) goto L43;
    L60:
        return true;
    L43:
        if (this.mTargets.contains(r6) == true) goto L60;
        ArrayList<String> r12 = this.mTargetNames;
        if (r12 == null) goto L51;
        if (r12.contains(ViewCompat.getTransitionName(r6)) == false) goto L51;
        return true;
    L51:
        if (this.mTargetTypes == null) goto L59;
        int r13 = 0;
    L54:
        if (r13 >= this.mTargetTypes.size()) goto L59;
        if (this.mTargetTypes.get(r13).isInstance(r6) == true) goto L57;
        r13 = r13 + 1;
        goto L54
    L57:
        return true;
    L59:
        return false;
    L10:
        if (r5.contains(r6) == false) goto L12;
        return false;
    L5:
        if (r4.contains(Integer.valueOf(r3)) == false) goto L7;
        return false;
    }

    void notifyListeners(TransitionNotification r3, boolean r4) {
        notifyFromTransition(this, r3, r4);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void pause(@Nullable View r5) {
        if (this.mEnded == true) goto L10;
        int r6 = this.mCurrentAnimators.size();
        Animator[] r3 = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        int r7 = r6 - 1;
    L5:
        if (r7 < 0) goto L7;
        Animator r4 = r3[r7];
        r3[r7] = null;
        r4.pause();
        r7 = r7 - 1;
        goto L5
    L7:
        this.mAnimatorCache = r3;
        notifyListeners(TransitionNotification.ON_PAUSE, false);
        this.mPaused = true;
        return;
    }

    void playTransition(@NonNull ViewGroup r11) {
        this.mStartValuesList = new ArrayList();
        this.mEndValuesList = new ArrayList();
        matchStartAndEnd(this.mStartValues, this.mEndValues);
        ArrayMap<Animator, AnimationInfo> r3 = getRunningAnimators();
        int r4 = r3.size();
        WindowId r5 = r11.getWindowId();
        int r6 = r4 - 1;
    L3:
        if (r6 < 0) goto L35;
        Animator r7 = r3.keyAt(r6);
        if (r7 == null) goto L34;
        AnimationInfo r8 = r3.get(r7);
        if (r8 == null) goto L34;
        if (r8.mView == null) goto L34;
        if (r5.equals(r8.mWindowId) == false) goto L34;
        TransitionValues r9 = r8.mValues;
        View r10 = r8.mView;
        TransitionValues r12 = getTransitionValues(r10, true);
        TransitionValues r13 = getMatchedTransitionValues(r10, true);
        if (r12 != null) goto L16;
        if (r13 != null) goto L16;
        r13 = this.mEndValues.mViewValues.get(r10);
    L16:
        if (r12 != null) goto L19;
        if (r13 == null) goto L34;
    L19:
        if (r8.mTransition.isTransitionRequired(r9, r13) == false) goto L34;
        Transition r14 = r8.mTransition;
        if (r14.getRootTransition().mSeekController == null) goto L28;
        r7.cancel();
        r14.mCurrentAnimators.remove(r7);
        r3.remove(r7);
        if (r14.mCurrentAnimators.size() != 0) goto L34;
        r14.notifyListeners(TransitionNotification.ON_CANCEL, false);
        if (r14.mEnded == true) goto L34;
        r14.mEnded = true;
        r14.notifyListeners(TransitionNotification.ON_END, false);
        goto L34
    L28:
        if (r7.isRunning() == false) goto L30;
    L33:
        r7.cancel();
        goto L34
    L30:
        if (r7.isStarted() == true) goto L33;
        r3.remove(r7);
    L34:
        r6 = r6 - 1;
        goto L3
    L35:
        createAnimators(r11, this.mStartValues, this.mEndValues, this.mStartValuesList, this.mEndValuesList);
        if (this.mSeekController != null) goto L40;
        runAnimators();
        return;
    L40:
        if (Build.VERSION.SDK_INT < 34) goto L55;
        prepareAnimatorsForSeeking();
        this.mSeekController.initPlayTime();
        this.mSeekController.ready();
        return;
    }

    @RequiresApi(34)
    void prepareAnimatorsForSeeking() {
        ArrayMap<Animator, AnimationInfo> r3 = getRunningAnimators();
        this.mTotalDuration = 0;
        int r4 = 0;
    L4:
        if (r4 >= this.mAnimators.size()) goto L19;
        Animator r5 = this.mAnimators.get(r4);
        AnimationInfo r6 = r3.get(r5);
        if (r5 == null) goto L18;
        if (r6 == null) goto L18;
        if (getDuration() < 0) goto L12;
        r6.mAnimator.setDuration(getDuration());
    L12:
        if (getStartDelay() < 0) goto L15;
        r6.mAnimator.setStartDelay(getStartDelay() + r6.mAnimator.getStartDelay());
    L15:
        if (getInterpolator() == null) goto L17;
        r6.mAnimator.setInterpolator(getInterpolator());
    L17:
        this.mCurrentAnimators.add(r5);
        this.mTotalDuration = Math.max(this.mTotalDuration, Impl26.getTotalDuration(r5));
    L18:
        r4 = r4 + 1;
        goto L4
    L19:
        this.mAnimators.clear();
    }

    @NonNull
    public Transition removeListener(@NonNull TransitionListener r3) {
        ArrayList<TransitionListener> r4 = this.mListeners;
        if (r4 != null) goto L6;
    L13:
        return this;
    L6:
        if (r4.remove(r3) == true) goto L11;
        Transition r5 = this.mCloneParent;
        if (r5 == null) goto L11;
        r5.removeListener(r3);
    L11:
        if (this.mListeners.size() != 0) goto L13;
        this.mListeners = null;
        goto L13
    }

    @NonNull
    public Transition removeTarget(@NonNull View r3) {
        this.mTargets.remove(r3);
        return this;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void resume(@Nullable View r5) {
        if (this.mPaused == true) goto L5;
        return;
    L5:
        if (this.mEnded == true) goto L10;
        int r6 = this.mCurrentAnimators.size();
        Animator[] r3 = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        int r7 = r6 - 1;
    L7:
        if (r7 < 0) goto L9;
        Animator r4 = r3[r7];
        r3[r7] = null;
        r4.resume();
        r7 = r7 - 1;
        goto L7
    L9:
        this.mAnimatorCache = r3;
        notifyListeners(TransitionNotification.ON_RESUME, false);
    L10:
        this.mPaused = false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    protected void runAnimators() {
        start();
        ArrayMap<Animator, AnimationInfo> r3 = getRunningAnimators();
        Iterator<Animator> r4 = this.mAnimators.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        Animator r5 = r4.next();
        if (r3.containsKey(r5) == false) goto L4;
        start();
        runAnimator(r5, r3);
        goto L4
    L8:
        this.mAnimators.clear();
        end();
    }

    void setCanRemoveViews(boolean r3) {
        this.mCanRemoveViews = r3;
    }

    @RequiresApi(34)
    void setCurrentPlayTimeMillis(long r19, long r21) {
        long r3 = getTotalDurationMillis();
        int r6 = 0;
        if (r19 >= r21) goto L5;
        boolean r5 = true;
    L7:
        if (r21 >= 0) goto L11;
        if (r19 < 0) goto L11;
    L14:
        this.mEnded = false;
        notifyListeners(TransitionNotification.ON_START, r5);
    L15:
        int r11 = this.mCurrentAnimators.size();
        Animator[] r12 = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
    L16:
        if (r6 >= r11) goto L18;
        Animator r13 = r12[r6];
        r12[r6] = null;
        Impl26.setCurrentPlayTime(r13, Math.min(Math.max(0, r19), Impl26.getTotalDuration(r13)));
        r6 = r6 + 1;
        r3 = r3;
        goto L16
    L18:
        long r16 = r3;
        this.mAnimatorCache = r12;
        if (r19 <= r16) goto L23;
        if (r21 > r16) goto L23;
    L25:
        if (r19 <= r16) goto L27;
        this.mEnded = true;
    L27:
        notifyListeners(TransitionNotification.ON_END, r5);
        return;
    L23:
        if (r19 >= 0) goto L30;
        if (r21 >= 0) goto L25;
        return;
    L30:
        return;
    L11:
        if (r21 <= r3) goto L15;
        if (r19 > r3) goto L15;
    L5:
        r5 = false;
        goto L7
    }

    @NonNull
    public Transition setDuration(long r3) {
        this.mDuration = r3;
        return this;
    }

    public void setEpicenterCallback(@Nullable EpicenterCallback r3) {
        this.mEpicenterCallback = r3;
    }

    @NonNull
    public Transition setInterpolator(@Nullable TimeInterpolator r3) {
        this.mInterpolator = r3;
        return this;
    }

    public void setMatchOrder(@Nullable int... r3) {
        if (r3 != null) goto L4;
    L20:
        this.mMatchOrder = DEFAULT_MATCH_ORDER;
        return;
    L4:
        if (r3.length == 0) goto L20;
        int r4 = 0;
    L8:
        if (r4 >= r3.length) goto L18;
        if (isValidMatch(r3[r4]) == false) goto L17;
        if (alreadyContains(r3, r4) == true) goto L15;
        r4 = r4 + 1;
        goto L8
    L15:
        throw new IllegalArgumentException("matches contains a duplicate value");
    L17:
        throw new IllegalArgumentException("matches contains invalid value");
    L18:
        this.mMatchOrder = (int[]) r3.clone();
    }

    public void setPathMotion(@Nullable PathMotion r3) {
        if (r3 != null) goto L5;
        this.mPathMotion = STRAIGHT_PATH_MOTION;
        return;
    L5:
        this.mPathMotion = r3;
    }

    public void setPropagation(@Nullable TransitionPropagation r3) {
        this.mPropagation = r3;
    }

    @NonNull
    public Transition setStartDelay(long r3) {
        this.mStartDelay = r3;
        return this;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    protected void start() {
        if (this.mNumInstances != 0) goto L5;
        notifyListeners(TransitionNotification.ON_START, false);
        this.mEnded = false;
    L5:
        this.mNumInstances++;
    }

    @NonNull
    public String toString() {
        return toString("");
    }

    @NonNull
    public Transition addTarget(@IdRes int r3) {
        if (r3 == 0) goto L4;
        this.mTargetIds.add(Integer.valueOf(r3));
    L4:
        return this;
    }

    @NonNull
    public Transition clone() {
        Transition r3 = (Transition) super.clone();     // Catch: CloneNotSupportedException -> L4
        r3.mAnimators = new ArrayList();     // Catch: CloneNotSupportedException -> L4
        r3.mStartValues = new TransitionValuesMaps();     // Catch: CloneNotSupportedException -> L4
        r3.mEndValues = new TransitionValuesMaps();     // Catch: CloneNotSupportedException -> L4
        r3.mStartValuesList = null;     // Catch: CloneNotSupportedException -> L4
        r3.mEndValuesList = null;     // Catch: CloneNotSupportedException -> L4
        r3.mSeekController = null;     // Catch: CloneNotSupportedException -> L4
        r3.mCloneParent = this;     // Catch: CloneNotSupportedException -> L4
        r3.mListeners = null;     // Catch: CloneNotSupportedException -> L4
        return r3;
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public Transition excludeChildren(@IdRes int r3, boolean r4) {
        this.mTargetIdChildExcludes = excludeId(this.mTargetIdChildExcludes, r3, r4);
        return this;
    }

    @NonNull
    public Transition excludeTarget(@IdRes int r3, boolean r4) {
        this.mTargetIdExcludes = excludeId(this.mTargetIdExcludes, r3, r4);
        return this;
    }

    @NonNull
    public Transition removeTarget(@IdRes int r3) {
        if (r3 == 0) goto L4;
        this.mTargetIds.remove(Integer.valueOf(r3));
    L4:
        return this;
    }

    String toString(String r8) {
        StringBuilder r3 = new StringBuilder(r8);
        r3.append(getClass().getSimpleName());
        r3.append("@");
        r3.append(Integer.toHexString(hashCode()));
        r3.append(": ");
        if (this.mDuration == (-1)) goto L6;
        r3.append("dur(");
        r3.append(this.mDuration);
        r3.append(") ");
    L6:
        if (this.mStartDelay == (-1)) goto L9;
        r3.append("dly(");
        r3.append(this.mStartDelay);
        r3.append(") ");
    L9:
        if (this.mInterpolator == null) goto L12;
        r3.append("interp(");
        r3.append(this.mInterpolator);
        r3.append(") ");
    L12:
        if (this.mTargetIds.size() <= 0) goto L14;
    L15:
        r3.append("tgts(");
        int r4 = 0;
        if (this.mTargetIds.size() <= 0) goto L24;
        int r9 = 0;
    L19:
        if (r9 >= this.mTargetIds.size()) goto L24;
        if (r9 <= 0) goto L22;
        r3.append(", ");
    L22:
        r3.append(this.mTargetIds.get(r9));
        r9 = r9 + 1;
    L24:
        if (this.mTargets.size() > 0) goto L26;
    L30:
        r3.append(")");
    L32:
        return r3.toString();
    L26:
        if (r4 >= this.mTargets.size()) goto L30;
        if (r4 <= 0) goto L29;
        r3.append(", ");
    L29:
        r3.append(this.mTargets.get(r4));
        r4 = r4 + 1;
        goto L26
    L14:
        if (this.mTargets.size() <= 0) goto L32;
        goto L15
    }

    @NonNull
    public Transition addTarget(@NonNull String r3) {
        if (this.mTargetNames != null) goto L5;
        this.mTargetNames = new ArrayList();
    L5:
        this.mTargetNames.add(r3);
        return this;
    }

    @NonNull
    public Transition excludeChildren(@NonNull Class<?> r3, boolean r4) {
        this.mTargetTypeChildExcludes = excludeType(this.mTargetTypeChildExcludes, r3, r4);
        return this;
    }

    @NonNull
    public Transition excludeTarget(@NonNull String r3, boolean r4) {
        this.mTargetNameExcludes = excludeObject(this.mTargetNameExcludes, r3, r4);
        return this;
    }

    @NonNull
    public Transition removeTarget(@NonNull String r3) {
        ArrayList<String> r4 = this.mTargetNames;
        if (r4 == null) goto L5;
        r4.remove(r3);
    L5:
        return this;
    }

    @NonNull
    public Transition excludeTarget(@NonNull Class<?> r3, boolean r4) {
        this.mTargetTypeExcludes = excludeType(this.mTargetTypeExcludes, r3, r4);
        return this;
    }

    @NonNull
    public Transition removeTarget(@NonNull Class<?> r3) {
        ArrayList<Class<?>> r4 = this.mTargetTypes;
        if (r4 == null) goto L5;
        r4.remove(r3);
    L5:
        return this;
    }

    @NonNull
    public Transition addTarget(@NonNull Class<?> r3) {
        if (this.mTargetTypes != null) goto L5;
        this.mTargetTypes = new ArrayList();
    L5:
        this.mTargetTypes.add(r3);
        return this;
    }

    public Transition(@NonNull Context r9, @NonNull AttributeSet r10) {
        this.mName = getClass().getName();
        this.mStartDelay = -1;
        this.mDuration = -1;
        this.mInterpolator = null;
        this.mTargetIds = new ArrayList();
        this.mTargets = new ArrayList();
        this.mTargetNames = null;
        this.mTargetTypes = null;
        this.mTargetIdExcludes = null;
        this.mTargetExcludes = null;
        this.mTargetTypeExcludes = null;
        this.mTargetNameExcludes = null;
        this.mTargetIdChildExcludes = null;
        this.mTargetChildExcludes = null;
        this.mTargetTypeChildExcludes = null;
        this.mStartValues = new TransitionValuesMaps();
        this.mEndValues = new TransitionValuesMaps();
        this.mParent = null;
        this.mMatchOrder = DEFAULT_MATCH_ORDER;
        this.mCanRemoveViews = false;
        this.mCurrentAnimators = new ArrayList();
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        this.mNumInstances = 0;
        this.mPaused = false;
        this.mEnded = false;
        this.mCloneParent = null;
        this.mListeners = null;
        this.mAnimators = new ArrayList();
        this.mPathMotion = STRAIGHT_PATH_MOTION;
        TypedArray r3 = r9.obtainStyledAttributes(r10, Styleable.TRANSITION);
        XmlResourceParser r11 = (XmlResourceParser) r10;
        long r4 = TypedArrayUtils.getNamedInt(r3, r11, TypedValues.TransitionType.S_DURATION, 1, -1);
        if (r4 < 0) goto L5;
        setDuration(r4);
    L5:
        long r5 = TypedArrayUtils.getNamedInt(r3, r11, "startDelay", 2, -1);
        if (r5 <= 0) goto L8;
        setStartDelay(r5);
    L8:
        int r6 = TypedArrayUtils.getNamedResourceId(r3, r11, "interpolator", 0, 0);
        if (r6 <= 0) goto L11;
        setInterpolator(AnimationUtils.loadInterpolator(r9, r6));
    L11:
        String r12 = TypedArrayUtils.getNamedString(r3, r11, "matchOrder", 3);
        if (r12 == null) goto L14;
        setMatchOrder(parseMatchOrder(r12));
    L14:
        r3.recycle();
    }
}
