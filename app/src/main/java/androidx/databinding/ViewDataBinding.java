package androidx.databinding;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.databinding.library.R;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewbinding.ViewBinding;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class ViewDataBinding extends BaseObservable implements ViewBinding {
    private static final int BINDING_NUMBER_START = 8;
    public static final String BINDING_TAG_PREFIX = "binding_";
    private static final CreateWeakListener CREATE_LIST_LISTENER = null;
    private static final CreateWeakListener CREATE_LIVE_DATA_LISTENER = null;
    private static final CreateWeakListener CREATE_MAP_LISTENER = null;
    private static final CreateWeakListener CREATE_PROPERTY_LISTENER = null;
    private static final int HALTED = 2;
    private static final int REBIND = 1;
    private static final CallbackRegistry.NotifierCallback<OnRebindCallback, ViewDataBinding, Void> REBIND_NOTIFIER = null;
    private static final int REBOUND = 3;
    private static final View.OnAttachStateChangeListener ROOT_REATTACHED_LISTENER = null;
    static int SDK_INT;
    private static final boolean USE_CHOREOGRAPHER = false;
    private static final ReferenceQueue<ViewDataBinding> sReferenceQueue = null;
    protected final DataBindingComponent mBindingComponent;
    private Choreographer mChoreographer;
    private ViewDataBinding mContainingBinding;
    private final Choreographer.FrameCallback mFrameCallback;
    private boolean mInLiveDataRegisterObserver;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected boolean mInStateFlowRegisterObserver;
    private boolean mIsExecutingPendingBindings;
    private LifecycleOwner mLifecycleOwner;
    private WeakListener[] mLocalFieldObservers;
    private OnStartListener mOnStartListener;
    private boolean mPendingRebind;
    private CallbackRegistry<OnRebindCallback, ViewDataBinding, Void> mRebindCallbacks;
    private boolean mRebindHalted;
    private final Runnable mRebindRunnable;
    private final View mRoot;
    private Handler mUIThreadHandler;

    protected static class IncludedLayouts {
        public final int[][] indexes;
        public final int[][] layoutIds;
        public final String[][] layouts;

        public IncludedLayouts(int r3) {
            this.layouts = new String[r3][];
            this.indexes = new int[r3][];
            this.layoutIds = new int[r3][];
        }

        public void setIncludes(int r3, String[] r4, int[] r5, int[] r6) {
            this.layouts[r3] = r4;
            this.indexes[r3] = r5;
            this.layoutIds[r3] = r6;
        }
    }

    private static class LiveDataListener implements Observer, ObservableReference<LiveData<?>> {

        @Nullable
        WeakReference<LifecycleOwner> mLifecycleOwnerRef;
        final WeakListener<LiveData<?>> mListener;

        public LiveDataListener(ViewDataBinding r3, int r4, ReferenceQueue<ViewDataBinding> r5) {
            this.mLifecycleOwnerRef = null;
            this.mListener = new WeakListener(r3, r4, this, r5);
        }

        @Nullable
        private LifecycleOwner getLifecycleOwner() {
            WeakReference<LifecycleOwner> r3 = this.mLifecycleOwnerRef;
            if (r3 != null) goto L7;
            return null;
        L7:
            return r3.get();
        }

        @Override // androidx.databinding.ObservableReference
        public /* bridge */ /* synthetic */ void addListener(LiveData<?> r3) {
            addListener2(r3);
        }

        @Override // androidx.databinding.ObservableReference
        public WeakListener<LiveData<?>> getListener() {
            return this.mListener;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable Object r4) {
            ViewDataBinding r5 = this.mListener.getBinder();
            if (r5 == null) goto L6;
            WeakListener<LiveData<?>> r3 = this.mListener;
            r5.handleFieldChange(r3.mLocalFieldId, r3.getTarget(), 0);
            return;
        }

        @Override // androidx.databinding.ObservableReference
        public /* bridge */ /* synthetic */ void removeListener(LiveData<?> r3) {
            removeListener2(r3);
        }

        @Override // androidx.databinding.ObservableReference
        public void setLifecycleOwner(@Nullable LifecycleOwner r3) {
            LifecycleOwner r4 = getLifecycleOwner();
            LiveData<?> r5 = this.mListener.getTarget();
            if (r5 == null) goto L8;
            if (r4 == null) goto L6;
            r5.removeObserver(this);
        L6:
            if (r3 == null) goto L8;
            r5.observe(r3, this);
        L8:
            if (r3 == null) goto L11;
            this.mLifecycleOwnerRef = new WeakReference(r3);
            return;
        }

        /* JADX INFO: renamed from: addListener, reason: avoid collision after fix types in other method */
        public void addListener2(LiveData<?> r3) {
            LifecycleOwner r4 = getLifecycleOwner();
            if (r4 == null) goto L6;
            r3.observe(r4, this);
            return;
        }

        /* JADX INFO: renamed from: removeListener, reason: avoid collision after fix types in other method */
        public void removeListener2(LiveData<?> r3) {
            r3.removeObserver(this);
        }
    }

    static class OnStartListener implements LifecycleObserver {
        final WeakReference<ViewDataBinding> mBinding;

        /* synthetic */ OnStartListener(ViewDataBinding r3, AnonymousClass1 r4) {
            this(r3);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStart() {
            ViewDataBinding r3 = this.mBinding.get();
            if (r3 == null) goto L6;
            r3.executePendingBindings();
            return;
        }

        private OnStartListener(ViewDataBinding r3) {
            this.mBinding = new WeakReference(r3);
        }
    }

    protected static abstract class PropertyChangedInverseListener extends Observable.OnPropertyChangedCallback implements InverseBindingListener {
        final int mPropertyId;

        public PropertyChangedInverseListener(int r3) {
            this.mPropertyId = r3;
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable r3, int r4) {
            if (r4 == this.mPropertyId) goto L7;
            if (r4 == 0) goto L7;
            return;
        L7:
            onChange();
        }
    }

    private static class WeakListListener extends ObservableList.OnListChangedCallback implements ObservableReference<ObservableList> {
        final WeakListener<ObservableList> mListener;

        public WeakListListener(ViewDataBinding r3, int r4, ReferenceQueue<ViewDataBinding> r5) {
            this.mListener = new WeakListener(r3, r4, this, r5);
        }

        @Override // androidx.databinding.ObservableReference
        public /* bridge */ /* synthetic */ void addListener(ObservableList r3) {
            addListener2(r3);
        }

        @Override // androidx.databinding.ObservableReference
        public WeakListener<ObservableList> getListener() {
            return this.mListener;
        }

        @Override // androidx.databinding.ObservableList.OnListChangedCallback
        public void onChanged(ObservableList r4) {
            ViewDataBinding r3 = this.mListener.getBinder();
            if (r3 == null) goto L10;
            ObservableList r5 = this.mListener.getTarget();
            if (r5 == r4) goto L8;
            return;
        L8:
            r3.handleFieldChange(this.mListener.mLocalFieldId, r5, 0);
            return;
        }

        @Override // androidx.databinding.ObservableList.OnListChangedCallback
        public void onItemRangeChanged(ObservableList r3, int r4, int r5) {
            onChanged(r3);
        }

        @Override // androidx.databinding.ObservableList.OnListChangedCallback
        public void onItemRangeInserted(ObservableList r3, int r4, int r5) {
            onChanged(r3);
        }

        @Override // androidx.databinding.ObservableList.OnListChangedCallback
        public void onItemRangeMoved(ObservableList r3, int r4, int r5, int r6) {
            onChanged(r3);
        }

        @Override // androidx.databinding.ObservableList.OnListChangedCallback
        public void onItemRangeRemoved(ObservableList r3, int r4, int r5) {
            onChanged(r3);
        }

        @Override // androidx.databinding.ObservableReference
        public /* bridge */ /* synthetic */ void removeListener(ObservableList r3) {
            removeListener2(r3);
        }

        @Override // androidx.databinding.ObservableReference
        public void setLifecycleOwner(LifecycleOwner r3) {
        }

        /* JADX INFO: renamed from: addListener, reason: avoid collision after fix types in other method */
        public void addListener2(ObservableList r3) {
            r3.addOnListChangedCallback(this);
        }

        /* JADX INFO: renamed from: removeListener, reason: avoid collision after fix types in other method */
        public void removeListener2(ObservableList r3) {
            r3.removeOnListChangedCallback(this);
        }
    }

    private static class WeakMapListener extends ObservableMap.OnMapChangedCallback implements ObservableReference<ObservableMap> {
        final WeakListener<ObservableMap> mListener;

        public WeakMapListener(ViewDataBinding r3, int r4, ReferenceQueue<ViewDataBinding> r5) {
            this.mListener = new WeakListener(r3, r4, this, r5);
        }

        @Override // androidx.databinding.ObservableReference
        public /* bridge */ /* synthetic */ void addListener(ObservableMap r3) {
            addListener2(r3);
        }

        @Override // androidx.databinding.ObservableReference
        public WeakListener<ObservableMap> getListener() {
            return this.mListener;
        }

        @Override // androidx.databinding.ObservableMap.OnMapChangedCallback
        public void onMapChanged(ObservableMap r3, Object r4) {
            ViewDataBinding r5 = this.mListener.getBinder();
            if (r5 != null) goto L5;
            return;
        L5:
            if (r3 != this.mListener.getTarget()) goto L10;
            r5.handleFieldChange(this.mListener.mLocalFieldId, r3, 0);
            return;
        }

        @Override // androidx.databinding.ObservableReference
        public /* bridge */ /* synthetic */ void removeListener(ObservableMap r3) {
            removeListener2(r3);
        }

        @Override // androidx.databinding.ObservableReference
        public void setLifecycleOwner(LifecycleOwner r3) {
        }

        /* JADX INFO: renamed from: addListener, reason: avoid collision after fix types in other method */
        public void addListener2(ObservableMap r3) {
            r3.addOnMapChangedCallback(this);
        }

        /* JADX INFO: renamed from: removeListener, reason: avoid collision after fix types in other method */
        public void removeListener2(ObservableMap r3) {
            r3.removeOnMapChangedCallback(this);
        }
    }

    private static class WeakPropertyListener extends Observable.OnPropertyChangedCallback implements ObservableReference<Observable> {
        final WeakListener<Observable> mListener;

        public WeakPropertyListener(ViewDataBinding r3, int r4, ReferenceQueue<ViewDataBinding> r5) {
            this.mListener = new WeakListener(r3, r4, this, r5);
        }

        @Override // androidx.databinding.ObservableReference
        public /* bridge */ /* synthetic */ void addListener(Observable r3) {
            addListener2(r3);
        }

        @Override // androidx.databinding.ObservableReference
        public WeakListener<Observable> getListener() {
            return this.mListener;
        }

        @Override // androidx.databinding.Observable.OnPropertyChangedCallback
        public void onPropertyChanged(Observable r3, int r4) {
            ViewDataBinding r5 = this.mListener.getBinder();
            if (r5 != null) goto L6;
            return;
        L6:
            if (this.mListener.getTarget() == r3) goto L8;
            return;
        L8:
            r5.handleFieldChange(this.mListener.mLocalFieldId, r3, r4);
        }

        @Override // androidx.databinding.ObservableReference
        public /* bridge */ /* synthetic */ void removeListener(Observable r3) {
            removeListener2(r3);
        }

        @Override // androidx.databinding.ObservableReference
        public void setLifecycleOwner(LifecycleOwner r3) {
        }

        /* JADX INFO: renamed from: addListener, reason: avoid collision after fix types in other method */
        public void addListener2(Observable r3) {
            r3.addOnPropertyChangedCallback(this);
        }

        /* JADX INFO: renamed from: removeListener, reason: avoid collision after fix types in other method */
        public void removeListener2(Observable r3) {
            r3.removeOnPropertyChangedCallback(this);
        }
    }

    static {
        SDK_INT = Build.VERSION.SDK_INT;
        USE_CHOREOGRAPHER = true;
        CREATE_PROPERTY_LISTENER = new AnonymousClass1();
        CREATE_LIST_LISTENER = new AnonymousClass2();
        CREATE_MAP_LISTENER = new AnonymousClass3();
        CREATE_LIVE_DATA_LISTENER = new AnonymousClass4();
        REBIND_NOTIFIER = new AnonymousClass5();
        sReferenceQueue = new ReferenceQueue();
        ROOT_REATTACHED_LISTENER = new AnonymousClass6();
    }

    protected ViewDataBinding(DataBindingComponent r3, View r4, int r5) {
        this.mRebindRunnable = new AnonymousClass7(this);
        this.mPendingRebind = false;
        this.mRebindHalted = false;
        this.mBindingComponent = r3;
        this.mLocalFieldObservers = new WeakListener[r5];
        this.mRoot = r4;
        if (Looper.myLooper() == null) goto L11;
        if (USE_CHOREOGRAPHER == false) goto L8;
        this.mChoreographer = Choreographer.getInstance();
        this.mFrameCallback = new AnonymousClass8(this);
        return;
    L8:
        this.mFrameCallback = null;
        this.mUIThreadHandler = new Handler(Looper.myLooper());
        return;
    L11:
        throw new IllegalStateException("DataBinding must be created in view's UI Thread");
    }

    static /* synthetic */ boolean access$002(ViewDataBinding r3, boolean r4) {
        r3.mRebindHalted = r4;
        return r4;
    }

    static /* synthetic */ Runnable access$100(ViewDataBinding r3) {
        return r3.mRebindRunnable;
    }

    static /* synthetic */ boolean access$202(ViewDataBinding r3, boolean r4) {
        r3.mPendingRebind = r4;
        return r4;
    }

    static /* synthetic */ void access$300() {
        processReferenceQueue();
    }

    static /* synthetic */ View access$400(ViewDataBinding r3) {
        return r3.mRoot;
    }

    static /* synthetic */ View.OnAttachStateChangeListener access$500() {
        return ROOT_REATTACHED_LISTENER;
    }

    protected static ViewDataBinding bind(Object r3, View r4, int r5) {
        return DataBindingUtil.bind(checkAndCastToBindingComponent(r3), r4, r5);
    }

    private static DataBindingComponent checkAndCastToBindingComponent(Object r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof DataBindingComponent) == false) goto L10;
        return (DataBindingComponent) r3;
    L10:
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    private void executeBindingsInternal() {
        if (this.mIsExecutingPendingBindings == false) goto L7;
        requestRebind();
        return;
    L7:
        if (hasPendingBindings() == true) goto L9;
        return;
    L9:
        this.mIsExecutingPendingBindings = true;
        this.mRebindHalted = false;
        CallbackRegistry<OnRebindCallback, ViewDataBinding, Void> r3 = this.mRebindCallbacks;
        if (r3 == null) goto L15;
        r3.notifyCallbacks(this, 1, null);
        if (this.mRebindHalted == false) goto L15;
        this.mRebindCallbacks.notifyCallbacks(this, 2, null);
    L15:
        if (this.mRebindHalted == true) goto L19;
        executeBindings();
        CallbackRegistry<OnRebindCallback, ViewDataBinding, Void> r4 = this.mRebindCallbacks;
        if (r4 == null) goto L19;
        r4.notifyCallbacks(this, 3, null);
    L19:
        this.mIsExecutingPendingBindings = false;
    }

    protected static void executeBindingsOn(ViewDataBinding r3) {
        r3.executeBindingsInternal();
    }

    private static int findIncludeIndex(String r3, int r4, IncludedLayouts r5, int r6) {
        CharSequence r7 = r3.subSequence(r3.indexOf(47) + 1, r3.length() - 2);
        String[] r8 = r5.layouts[r6];
        int r9 = r8.length;
    L3:
        if (r4 >= r9) goto L8;
        if (TextUtils.equals(r7, r8[r4]) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r4;
    L8:
        return -1;
    }

    private static int findLastMatching(ViewGroup r8, int r9) {
        String r3 = (String) r8.getChildAt(r9).getTag();
        String r4 = r3.substring(0, r3.length() - 1);
        int r5 = r4.length();
        int r6 = r8.getChildCount();
        int r7 = r9 + 1;
    L3:
        if (r7 >= r6) goto L20;
        View r10 = r8.getChildAt(r7);
        if ((r10.getTag() instanceof String) == false) goto L7;
        String r11 = (String) r10.getTag();
    L8:
        if (r11 == null) goto L19;
        if (r11.startsWith(r4) == false) goto L19;
        if (r11.length() != r3.length()) goto L17;
        if (r11.charAt(r11.length() - 1) == '0') goto L20;
    L17:
        if (isNumeric(r11, r5) == false) goto L19;
        r9 = r7;
    L19:
        r7 = r7 + 1;
        goto L3
    L7:
        r11 = null;
    L20:
        return r9;
    }

    static ViewDataBinding getBinding(View r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return (ViewDataBinding) r3.getTag(R.id.dataBinding);
    }

    public static int getBuildSdkInt() {
        return SDK_INT;
    }

    protected static int getColorFromResource(View r3, int r4) {
        return r3.getContext().getColor(r4);
    }

    protected static ColorStateList getColorStateListFromResource(View r3, int r4) {
        return r3.getContext().getColorStateList(r4);
    }

    protected static Drawable getDrawableFromResource(View r3, int r4) {
        return r3.getContext().getDrawable(r4);
    }

    protected static <K, T> T getFrom(Map<K, T> r3, K r4) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return r3.get(r4);
    }

    protected static <T> T getFromArray(T[] r3, int r4) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return null;
    L5:
        if (r4 < r3.length) goto L8;
        return null;
    L8:
        return r3[r4];
    L9:
        return null;
    }

    protected static <T> T getFromList(List<T> r3, int r4) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return null;
    L5:
        if (r4 < r3.size()) goto L8;
        return null;
    L8:
        return r3.get(r4);
    L9:
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected static <T extends ViewDataBinding> T inflateInternal(@NonNull LayoutInflater r3, int r4, @Nullable ViewGroup r5, boolean r6, @Nullable Object r7) {
        return (T) DataBindingUtil.inflate(r3, r4, r5, r6, checkAndCastToBindingComponent(r7));
    }

    private static boolean isNumeric(String r3, int r4) {
        int r5 = r3.length();
        if (r5 != r4) goto L5;
        return false;
    L5:
        if (r4 >= r5) goto L10;
        if (Character.isDigit(r3.charAt(r4)) == false) goto L8;
        r4 = r4 + 1;
        goto L5
    L8:
        return false;
    L10:
        return true;
    }

    protected static Object[] mapBindings(DataBindingComponent r6, View r7, int r8, IncludedLayouts r9, SparseIntArray r10) {
        Object[] r3 = new Object[r8];
        mapBindings(r6, r7, r3, r9, r10, true);
        return r3;
    }

    protected static boolean parse(String r3, boolean r4) {
        if (r3 != null) goto L5;
        return r4;
    L5:
        return Boolean.parseBoolean(r3);
    }

    private static int parseTagInt(String r3, int r4) {
        int r5 = r3.length();
        int r6 = 0;
    L3:
        if (r4 >= r5) goto L5;
        r6 = (r6 * 10) + (r3.charAt(r4) - '0');
        r4 = r4 + 1;
        goto L3
    L5:
        return r6;
    }

    private static void processReferenceQueue() {
    L2:
        Reference<? extends ViewDataBinding> r3 = sReferenceQueue.poll();
        if (r3 == null) goto L7;
        if ((r3 instanceof WeakListener) == false) goto L2;
        ((WeakListener) r3).unregister();
        goto L2
    }

    protected static int safeUnbox(Integer r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.intValue();
    }

    protected static void setBindingInverseListener(ViewDataBinding r3, InverseBindingListener r4, PropertyChangedInverseListener r5) {
        if (r4 == r5) goto L8;
        if (r4 == null) goto L5;
        r3.removeOnPropertyChangedCallback((PropertyChangedInverseListener) r4);
    L5:
        if (r5 == null) goto L9;
        r3.addOnPropertyChangedCallback(r5);
        return;
    L9:
        return;
    }

    protected static <T> void setTo(T[] r3, int r4, T r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.length) goto L11;
        r3[r4] = r5;
        return;
    L11:
        return;
    }

    public void addOnRebindCallback(@NonNull OnRebindCallback r3) {
        if (this.mRebindCallbacks != null) goto L5;
        this.mRebindCallbacks = new CallbackRegistry(REBIND_NOTIFIER);
    L5:
        this.mRebindCallbacks.add(r3);
    }

    protected void ensureBindingComponentIsNotNull(Class<?> r3) {
        if (this.mBindingComponent == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("Required DataBindingComponent is null in class " + getClass().getSimpleName() + ". A BindingAdapter in " + r3.getCanonicalName() + " is not static and requires an object to use, retrieved from the DataBindingComponent. If you don't use an inflation method taking a DataBindingComponent, use DataBindingUtil.setDefaultComponent or make all BindingAdapter methods static.");
    }

    protected abstract void executeBindings();

    public void executePendingBindings() {
        ViewDataBinding r3 = this.mContainingBinding;
        if (r3 != null) goto L6;
        executeBindingsInternal();
        return;
    L6:
        r3.executePendingBindings();
    }

    void forceExecuteBindings() {
        executeBindings();
    }

    @Nullable
    public LifecycleOwner getLifecycleOwner() {
        return this.mLifecycleOwner;
    }

    protected Object getObservedField(int r3) {
        WeakListener r4 = this.mLocalFieldObservers[r3];
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.getTarget();
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.mRoot;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected void handleFieldChange(int r3, Object r4, int r5) {
        if (this.mInLiveDataRegisterObserver == false) goto L5;
        return;
    L5:
        if (this.mInStateFlowRegisterObserver == false) goto L8;
        return;
    L8:
        if (onFieldChange(r3, r4, r5) == false) goto L12;
        requestRebind();
        return;
    }

    public abstract boolean hasPendingBindings();

    public abstract void invalidateAll();

    protected abstract boolean onFieldChange(int r3, Object r4, int r5);

    protected void registerTo(int r3, Object r4, CreateWeakListener r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        WeakListener r6 = this.mLocalFieldObservers[r3];
        if (r6 != null) goto L9;
        r6 = r5.create(this, r3, sReferenceQueue);
        this.mLocalFieldObservers[r3] = r6;
        LifecycleOwner r7 = this.mLifecycleOwner;
        if (r7 == null) goto L9;
        r6.setLifecycleOwner(r7);
    L9:
        r6.setTarget(r4);
    }

    public void removeOnRebindCallback(@NonNull OnRebindCallback r3) {
        CallbackRegistry<OnRebindCallback, ViewDataBinding, Void> r4 = this.mRebindCallbacks;
        if (r4 == null) goto L6;
        r4.remove(r3);
        return;
    }

    protected void requestRebind() {
        ViewDataBinding r3 = this.mContainingBinding;
        if (r3 == null) goto L6;
        r3.requestRebind();
        return;
    L6:
        LifecycleOwner r4 = this.mLifecycleOwner;
        if (r4 != null) goto L9;
    L11:
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L13:
        if (this.mPendingRebind == false) goto L18;
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L18:
        this.mPendingRebind = true;     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
        if (USE_CHOREOGRAPHER == false) goto L24;
        this.mChoreographer.postFrameCallback(this.mFrameCallback);
        return;
    L24:
        this.mUIThreadHandler.post(this.mRebindRunnable);
        return;
    L9:
        if (r4.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED) == true) goto L11;
    }

    protected void setContainedBinding(ViewDataBinding r3) {
        if (r3 == null) goto L5;
        r3.mContainingBinding = this;
        return;
    }

    @MainThread
    public void setLifecycleOwner(@Nullable LifecycleOwner r5) {
        if ((r5 instanceof Fragment) == false) goto L5;
        Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
    L5:
        LifecycleOwner r3 = this.mLifecycleOwner;
        if (r3 == r5) goto L22;
        if (r3 == null) goto L10;
        r3.getLifecycle().removeObserver(this.mOnStartListener);
    L10:
        this.mLifecycleOwner = r5;
        if (r5 != null) goto L13;
    L16:
        WeakListener[] r4 = this.mLocalFieldObservers;
        int r6 = r4.length;
        int r7 = 0;
    L17:
        if (r7 >= r6) goto L26;
        WeakListener r8 = r4[r7];
        if (r8 == null) goto L21;
        r8.setLifecycleOwner(r5);
    L21:
        r7 = r7 + 1;
        goto L17
    L26:
        return;
    L13:
        if (this.mOnStartListener != null) goto L15;
        this.mOnStartListener = new OnStartListener(this, null);
    L15:
        r5.getLifecycle().addObserver(this.mOnStartListener);
        goto L16
    }

    protected void setRootTag(View r3) {
        r3.setTag(R.id.dataBinding, this);
    }

    public abstract boolean setVariable(int r3, @Nullable Object r4);

    public void unbind() {
        WeakListener[] r3 = this.mLocalFieldObservers;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L8;
        WeakListener r6 = r3[r5];
        if (r6 == null) goto L7;
        r6.unregister();
    L7:
        r5 = r5 + 1;
        goto L3
    }

    protected boolean unregisterFrom(int r3) {
        WeakListener r4 = this.mLocalFieldObservers[r3];
        if (r4 != null) goto L5;
        return false;
    L5:
        return r4.unregister();
    }

    protected boolean updateLiveDataRegistration(int r3, LiveData<?> r4) {
        this.mInLiveDataRegisterObserver = true;
        boolean r5 = updateRegistration(r3, r4, CREATE_LIVE_DATA_LISTENER);     // Catch: Throwable -> L6
        this.mInLiveDataRegisterObserver = false;
        return r5;
    L6:
        th = move-exception;
        this.mInLiveDataRegisterObserver = false;
        throw th;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected boolean updateRegistration(int r3, Object r4, CreateWeakListener r5) {
        if (r4 == null) goto L4;
        WeakListener r6 = this.mLocalFieldObservers[r3];
        if (r6 != null) goto L10;
        registerTo(r3, r4, r5);
        return true;
    L10:
        if (r6.getTarget() != r4) goto L13;
        return false;
    L13:
        unregisterFrom(r3);
        registerTo(r3, r4, r5);
        return true;
    L4:
        return unregisterFrom(r3);
    }

    protected static byte parse(String r3, byte r4) {
        return Byte.parseByte(r3);
    L4:
        return r4;
    }

    protected static long safeUnbox(Long r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.longValue();
    }

    protected void setRootTag(View[] r5) {
        int r3 = r5.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r5[r4].setTag(R.id.dataBinding, this);
        r4 = r4 + 1;
        goto L3
    }

    protected static boolean getFromArray(boolean[] r3, int r4) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return false;
    L5:
        if (r4 < r3.length) goto L8;
        return false;
    L8:
        return r3[r4];
    L9:
        return false;
    }

    protected static <T> T getFromList(SparseArray<T> r3, int r4) {
        if (r3 == null) goto L7;
        if (r4 >= 0) goto L6;
        return null;
    L6:
        return r3.get(r4);
    L7:
        return null;
    }

    protected static Object[] mapBindings(DataBindingComponent r6, View[] r7, int r8, IncludedLayouts r9, SparseIntArray r10) {
        Object[] r3 = new Object[r8];
        int r11 = 0;
    L4:
        if (r11 >= r7.length) goto L6;
        mapBindings(r6, r7[r11], r3, r9, r10, true);
        r11 = r11 + 1;
        goto L4
    L6:
        return r3;
    }

    protected static short parse(String r3, short r4) {
        return Short.parseShort(r3);
    L4:
        return r4;
    }

    protected static short safeUnbox(Short r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.shortValue();
    }

    protected static void setTo(boolean[] r3, int r4, boolean r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.length) goto L11;
        r3[r4] = r5;
        return;
    L11:
        return;
    }

    @TargetApi(16)
    protected static <T> T getFromList(LongSparseArray<T> r3, int r4) {
        if (r3 == null) goto L7;
        if (r4 >= 0) goto L6;
        return null;
    L6:
        return r3.get(r4);
    L7:
        return null;
    }

    protected static int parse(String r3, int r4) {
        return Integer.parseInt(r3);
    L4:
        return r4;
    }

    protected static byte safeUnbox(Byte r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.byteValue();
    }

    protected static byte getFromArray(byte[] r3, int r4) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return 0;
    L5:
        if (r4 < r3.length) goto L8;
        return 0;
    L8:
        return r3[r4];
    L9:
        return 0;
    }

    protected static <T> T getFromList(androidx.collection.LongSparseArray<T> r3, int r4) {
        if (r3 == null) goto L7;
        if (r4 >= 0) goto L6;
        return null;
    L6:
        return r3.get(r4);
    L7:
        return null;
    }

    protected static long parse(String r3, long r4) {
        return Long.parseLong(r3);
    L4:
        return r4;
    }

    protected static char safeUnbox(Character r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.charValue();
    }

    protected static void setTo(byte[] r3, int r4, byte r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.length) goto L11;
        r3[r4] = r5;
        return;
    L11:
        return;
    }

    protected static boolean getFromList(SparseBooleanArray r3, int r4) {
        if (r3 == null) goto L7;
        if (r4 >= 0) goto L6;
        return false;
    L6:
        return r3.get(r4);
    L7:
        return false;
    }

    private static void mapBindings(DataBindingComponent r18, View r19, Object[] r20, IncludedLayouts r21, SparseIntArray r22, boolean r23) {
        IncludedLayouts r3 = r21;
        SparseIntArray r4 = r22;
        if (getBinding(r19) != null) goto L77;
        Object r5 = r19.getTag();
        if ((r5 instanceof String) == false) goto L8;
        String r6 = (String) r5;
    L9:
        boolean r8 = true;
        if (r23 == false) goto L26;
        if (r6 == null) goto L26;
        if (r6.startsWith("layout") == false) goto L26;
        int r9 = r6.lastIndexOf(95);
        if (r9 <= 0) goto L24;
        int r10 = r9 + 1;
        if (isNumeric(r6, r10) == false) goto L24;
        int r7 = parseTagInt(r6, r10);
        if (r20[r7] != null) goto L21;
        r20[r7] = r19;
    L21:
        if (r3 != null) goto L23;
        r7 = -1;
    L23:
        boolean r11 = true;
    L25:
        boolean r17 = r11;
        int r12 = r7;
        boolean r13 = r17;
    L36:
        if (r13 == true) goto L46;
        int r14 = r19.getId();
        if (r14 <= 0) goto L46;
        if (r4 == null) goto L46;
        int r15 = r4.get(r14, -1);
        if (r15 < 0) goto L46;
        if (r20[r15] != null) goto L46;
        r20[r15] = r19;
    L46:
        if ((r19 instanceof ViewGroup) == false) goto L72;
        ViewGroup r16 = (ViewGroup) r19;
        int r110 = r16.getChildCount();
        int r24 = 0;
        int r25 = 0;
    L48:
        if (r24 >= r110) goto L78;
        View r26 = r16.getChildAt(r24);
        if (r12 >= 0) goto L52;
    L68:
        boolean r111 = r8;
        int r27 = r24;
        int r28 = r25;
        boolean r29 = false;
    L69:
        if (r29 == true) goto L71;
        mapBindings(r18, r26, r20, r3, r4, false);
    L71:
        r24 = r27 + 1;
        r3 = r21;
        r4 = r22;
        r25 = r28;
        r8 = r111;
        goto L48
    L52:
        if ((r26.getTag() instanceof String) == false) goto L68;
        String r112 = (String) r26.getTag();
        if (r112.endsWith("_0") == false) goto L68;
        if (r112.startsWith("layout") == false) goto L68;
        if (r112.indexOf(47) <= 0) goto L68;
        int r113 = findIncludeIndex(r112, r25, r3, r12);
        if (r113 < 0) goto L68;
        int r30 = r113 + 1;
        int r114 = r3.indexes[r12][r113];
        int r115 = r3.layoutIds[r12][r113];
        int r116 = findLastMatching(r16, r24);
        if (r116 != r24) goto L64;
        r20[r114] = DataBindingUtil.bind(r18, r26, r115);
        r27 = r24;
        r29 = r8;
        r111 = r29;
        r28 = r30;
        goto L69
    L64:
        int r117 = r116 - r24;
        int r118 = r117 + 1;
        View[] r31 = new View[r118];
        r111 = r8;
        int r32 = 0;
    L65:
        if (r32 >= r118) goto L67;
        int r119 = r24;
        r31[r32] = r16.getChildAt(r119 + r32);
        r32 = r32 + 1;
        r24 = r119;
        goto L65
    L67:
        r20[r114] = DataBindingUtil.bind(r18, r31, r115);
        r27 = r24 + r117;
        r28 = r30;
        r29 = r111;
        goto L69
    L78:
        return;
    L72:
        return;
    L24:
        r7 = -1;
        r11 = false;
    L26:
        if (r6 != null) goto L28;
    L35:
        r12 = -1;
        r13 = false;
        goto L36
    L28:
        if (r6.startsWith(BINDING_TAG_PREFIX) == false) goto L35;
        int r33 = parseTagInt(r6, BINDING_NUMBER_START);
        if (r20[r33] != null) goto L32;
        r20[r33] = r19;
    L32:
        if (r3 != null) goto L34;
        r33 = -1;
    L34:
        r12 = r33;
        r13 = true;
        goto L36
    L8:
        r6 = null;
        goto L9
    }

    protected static float parse(String r3, float r4) {
        return Float.parseFloat(r3);
    L4:
        return r4;
    }

    protected static double safeUnbox(Double r3) {
        if (r3 != null) goto L6;
        return 0.0d;
    L6:
        return r3.doubleValue();
    }

    protected static short getFromArray(short[] r3, int r4) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return 0;
    L5:
        if (r4 < r3.length) goto L8;
        return 0;
    L8:
        return r3[r4];
    L9:
        return 0;
    }

    protected static int getFromList(SparseIntArray r3, int r4) {
        if (r3 == null) goto L7;
        if (r4 >= 0) goto L6;
        return 0;
    L6:
        return r3.get(r4);
    L7:
        return 0;
    }

    protected static double parse(String r3, double r4) {
        return Double.parseDouble(r3);
    L4:
        return r4;
    }

    protected static float safeUnbox(Float r3) {
        if (r3 != null) goto L6;
        return 0.0f;
    L6:
        return r3.floatValue();
    }

    protected static void setTo(short[] r3, int r4, short r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.length) goto L11;
        r3[r4] = r5;
        return;
    L11:
        return;
    }

    protected boolean updateRegistration(int r3, Observable r4) {
        return updateRegistration(r3, r4, CREATE_PROPERTY_LISTENER);
    }

    @TargetApi(18)
    protected static long getFromList(SparseLongArray r3, int r4) {
        if (r3 == null) goto L7;
        if (r4 >= 0) goto L6;
        return 0;
    L6:
        return r3.get(r4);
    L7:
        return 0;
    }

    protected static char parse(String r3, char r4) {
        if (r3 != null) goto L4;
    L8:
        return r4;
    L4:
        if (r3.isEmpty() == true) goto L8;
        return r3.charAt(0);
    }

    protected static boolean safeUnbox(Boolean r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        return r3.booleanValue();
    }

    protected boolean updateRegistration(int r3, ObservableList r4) {
        return updateRegistration(r3, r4, CREATE_LIST_LISTENER);
    }

    protected static char getFromArray(char[] r3, int r4) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return 0;
    L5:
        if (r4 < r3.length) goto L8;
        return 0;
    L8:
        return r3[r4];
    L9:
        return 0;
    }

    protected static void setTo(char[] r3, int r4, char r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.length) goto L11;
        r3[r4] = r5;
        return;
    L11:
        return;
    }

    protected boolean updateRegistration(int r3, ObservableMap r4) {
        return updateRegistration(r3, r4, CREATE_MAP_LISTENER);
    }

    protected static int getFromArray(int[] r3, int r4) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return 0;
    L5:
        if (r4 < r3.length) goto L8;
        return 0;
    L8:
        return r3[r4];
    L9:
        return 0;
    }

    protected static void setTo(int[] r3, int r4, int r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.length) goto L11;
        r3[r4] = r5;
        return;
    L11:
        return;
    }

    protected static long getFromArray(long[] r3, int r4) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return 0;
    L5:
        if (r4 < r3.length) goto L8;
        return 0;
    L8:
        return r3[r4];
    L9:
        return 0;
    }

    protected static void setTo(long[] r3, int r4, long r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.length) goto L11;
        r3[r4] = r5;
        return;
    L11:
        return;
    }

    protected ViewDataBinding(Object r3, View r4, int r5) {
        this(checkAndCastToBindingComponent(r3), r4, r5);
    }

    protected static float getFromArray(float[] r3, int r4) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return 0.0f;
    L5:
        if (r4 < r3.length) goto L8;
        return 0.0f;
    L8:
        return r3[r4];
    L9:
        return 0.0f;
    }

    protected static void setTo(float[] r3, int r4, float r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.length) goto L11;
        r3[r4] = r5;
        return;
    L11:
        return;
    }

    protected static double getFromArray(double[] r3, int r4) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return 0.0d;
    L5:
        if (r4 < r3.length) goto L8;
        return 0.0d;
    L8:
        return r3[r4];
    L9:
        return 0.0d;
    }

    protected static void setTo(double[] r3, int r4, double r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.length) goto L11;
        r3[r4] = r5;
        return;
    L11:
        return;
    }

    protected static <T> void setTo(List<T> r3, int r4, T r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.size()) goto L11;
        r3.set(r4, r5);
        return;
    L11:
        return;
    }

    protected static <T> void setTo(SparseArray<T> r3, int r4, T r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.size()) goto L11;
        r3.put(r4, r5);
        return;
    L11:
        return;
    }

    @TargetApi(16)
    protected static <T> void setTo(LongSparseArray<T> r3, int r4, T r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.size()) goto L11;
        r3.put(r4, r5);
        return;
    L11:
        return;
    }

    protected static <T> void setTo(androidx.collection.LongSparseArray<T> r3, int r4, T r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.size()) goto L11;
        r3.put(r4, r5);
        return;
    L11:
        return;
    }

    protected static void setTo(SparseBooleanArray r3, int r4, boolean r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.size()) goto L11;
        r3.put(r4, r5);
        return;
    L11:
        return;
    }

    protected static void setTo(SparseIntArray r3, int r4, int r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.size()) goto L11;
        r3.put(r4, r5);
        return;
    L11:
        return;
    }

    @TargetApi(18)
    protected static void setTo(SparseLongArray r3, int r4, long r5) {
        if (r3 == null) goto L9;
        if (r4 >= 0) goto L5;
        return;
    L5:
        if (r4 >= r3.size()) goto L11;
        r3.put(r4, r5);
        return;
    L11:
        return;
    }

    protected static <K, T> void setTo(Map<K, T> r3, K r4, T r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.put(r4, r5);
    }
}
