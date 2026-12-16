package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.internal.SafeIterableMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class LiveData<T> {
    static final Object NOT_SET = null;
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile Object mData;
    final Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private SafeIterableMap<Observer<? super T>, LiveData<T>.ObserverWrapper> mObservers;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    private class AlwaysActiveObserver extends LiveData<T>.ObserverWrapper {
        final /* synthetic */ LiveData this$0;

        AlwaysActiveObserver(LiveData r3, Observer<? super T> r4) {
            this.this$0 = r3;
            super(r3, r4);
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        boolean shouldBeActive() {
            return true;
        }
    }

    class LifecycleBoundObserver extends LiveData<T>.ObserverWrapper implements LifecycleEventObserver {
        final LifecycleOwner mOwner;
        final /* synthetic */ LiveData this$0;

        LifecycleBoundObserver(LiveData r3, LifecycleOwner r4, Observer<? super T> r5) {
            this.this$0 = r3;
            super(r3, r5);
            this.mOwner = r4;
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        void detachObserver() {
            this.mOwner.getLifecycle().removeObserver(this);
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        boolean isAttachedTo(LifecycleOwner r3) {
            if (this.mOwner != r3) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner r3, Lifecycle.Event r4) {
            Lifecycle.State r5 = this.mOwner.getLifecycle().getCurrentState();
            if (r5 != Lifecycle.State.DESTROYED) goto L6;
            this.this$0.removeObserver(this.mObserver);
            return;
        L6:
            Lifecycle.State r6 = null;
        L7:
            if (r6 == r5) goto L9;
            activeStateChanged(shouldBeActive());
            Lifecycle.State r7 = this.mOwner.getLifecycle().getCurrentState();
            r6 = r5;
            r5 = r7;
            goto L7
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        boolean shouldBeActive() {
            return this.mOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
        }
    }

    private abstract class ObserverWrapper {
        boolean mActive;
        int mLastVersion;
        final Observer<? super T> mObserver;
        final /* synthetic */ LiveData this$0;

        ObserverWrapper(LiveData r3, Observer<? super T> r4) {
            this.this$0 = r3;
            this.mLastVersion = -1;
            this.mObserver = r4;
        }

        void activeStateChanged(boolean r3) {
            if (r3 == this.mActive) goto L14;
            this.mActive = r3;
            LiveData r4 = this.this$0;
            if (r3 == false) goto L8;
            int r5 = 1;
        L9:
            r4.changeActiveCounter(r5);
            if (this.mActive == false) goto L13;
            this.this$0.dispatchingValue(this);
            return;
        L13:
            return;
        L8:
            r5 = -1;
            goto L9
        }

        void detachObserver() {
        }

        boolean isAttachedTo(LifecycleOwner r3) {
            return false;
        }

        abstract boolean shouldBeActive();
    }

    static {
        NOT_SET = new Object();
    }

    public LiveData(T r3) {
        this.mDataLock = new Object();
        this.mObservers = new SafeIterableMap();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new AnonymousClass1(this);
        this.mData = r3;
        this.mVersion = 0;
    }

    static void assertMainThread(String r3) {
        if (ArchTaskExecutor.getInstance().isMainThread() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Cannot invoke " + r3 + " on a background thread");
    }

    private void considerNotify(LiveData<T>.ObserverWrapper r3) {
        if (r3.mActive == true) goto L6;
        return;
    L6:
        if (r3.shouldBeActive() == true) goto L9;
        r3.activeStateChanged(false);
        return;
    L9:
        int r4 = r3.mLastVersion;
        int r5 = this.mVersion;
        if (r4 < r5) goto L12;
        return;
    L12:
        r3.mLastVersion = r5;
        r3.mObserver.onChanged((Object) this.mData);
    }

    @MainThread
    void changeActiveCounter(int r5) {
        int r3 = this.mActiveCount;
        this.mActiveCount = r5 + r3;
        if (this.mChangingActiveState == false) goto L5;
        return;
    L5:
        this.mChangingActiveState = true;
    L28:
        int r4 = this.mActiveCount;     // Catch: Throwable -> L19
        if (r3 == r4) goto L24;
        if (r3 != 0) goto L12;
        if (r4 <= 0) goto L12;
        boolean r6 = true;
    L13:
        if (r3 <= 0) goto L16;
        if (r4 != 0) goto L16;
        boolean r7 = true;
    L17:
        if (r6 == false) goto L21;
        onActive();     // Catch: Throwable -> L19
    L23:
        r3 = r4;
        goto L28
    L21:
        if (r7 == false) goto L23;
        onInactive();     // Catch: Throwable -> L19
    L16:
        r7 = false;
    L12:
        r6 = false;
        goto L13
    L24:
        this.mChangingActiveState = false;
        return;
    L19:
        th = move-exception;
        this.mChangingActiveState = false;
        throw th;
    }

    void dispatchingValue(LiveData<T>.ObserverWrapper r4) {
        if (this.mDispatchingValue == false) goto L6;
        this.mDispatchInvalidated = true;
        return;
    L6:
        this.mDispatchingValue = true;
    L7:
        this.mDispatchInvalidated = false;
        if (r4 == null) goto L10;
        considerNotify(r4);
        r4 = null;
    L16:
        if (this.mDispatchInvalidated == true) goto L7;
        this.mDispatchingValue = false;
        return;
    L10:
        SafeIterableMap<Observer<? super T>, LiveData<T>.ObserverWrapper>.IteratorWithAdditions r3 = this.mObservers.iteratorWithAdditions();
    L12:
        if (r3.hasNext() == false) goto L16;
        considerNotify((ObserverWrapper) r3.next().getValue());
        if (this.mDispatchInvalidated == false) goto L12;
        goto L16
    }

    public T getValue() {
        T r3 = (T) this.mData;
        if (r3 == NOT_SET) goto L5;
        return r3;
    L5:
        return null;
    }

    int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        if (this.mActiveCount <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean hasObservers() {
        if (this.mObservers.size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isInitialized() {
        if (this.mData == NOT_SET) goto L6;
        return true;
    L6:
        return false;
    }

    @MainThread
    public void observe(LifecycleOwner r3, Observer<? super T> r4) {
        assertMainThread("observe");
        if (r3.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) goto L16;
        LifecycleBoundObserver r5 = new LifecycleBoundObserver(this, r3, r4);
        LiveData<T>.ObserverWrapper r6 = this.mObservers.putIfAbsent(r4, r5);
        if (r6 != null) goto L8;
    L12:
        if (r6 == null) goto L14;
        return;
    L14:
        r3.getLifecycle().addObserver(r5);
        return;
    L8:
        if (r6.isAttachedTo(r3) == true) goto L12;
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    @MainThread
    public void observeForever(Observer<? super T> r3) {
        assertMainThread("observeForever");
        AlwaysActiveObserver r4 = new AlwaysActiveObserver(this, r3);
        LiveData<T>.ObserverWrapper r5 = this.mObservers.putIfAbsent(r3, r4);
        if ((r5 instanceof LifecycleBoundObserver) == true) goto L9;
        if (r5 == null) goto L6;
        return;
    L6:
        r4.activeStateChanged(true);
        return;
    L9:
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    protected void onActive() {
    }

    protected void onInactive() {
    }

    protected void postValue(T r4) {
        Object r3 = this.mDataLock;
        monitor-enter(r3);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.mPendingData != NOT_SET) goto L7;
        boolean r5 = true;
    L8:
        this.mPendingData = r4;     // Catch: Throwable -> L14
        monitor-exit(r3);     // Catch: Throwable -> L14
        if (r5 == true) goto L12;
        return;
    L12:
        ArchTaskExecutor.getInstance().postToMainThread(this.mPostValueRunnable);
        return;
    L7:
        r5 = false;
        goto L8
    }

    @MainThread
    public void removeObserver(Observer<? super T> r3) {
        assertMainThread("removeObserver");
        LiveData<T>.ObserverWrapper r4 = this.mObservers.remove(r3);
        if (r4 != null) goto L5;
        return;
    L5:
        r4.detachObserver();
        r4.activeStateChanged(false);
    }

    @MainThread
    public void removeObservers(LifecycleOwner r4) {
        assertMainThread("removeObservers");
        Iterator<Map.Entry<Observer<? super T>, LiveData<T>.ObserverWrapper>> r3 = this.mObservers.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        Map.Entry<Observer<? super T>, LiveData<T>.ObserverWrapper> r5 = r3.next();
        if (r5.getValue().isAttachedTo(r4) == false) goto L4;
        removeObserver(r5.getKey());
        goto L4
    }

    @MainThread
    protected void setValue(T r3) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = r3;
        dispatchingValue(null);
    }

    public LiveData() {
        this.mDataLock = new Object();
        this.mObservers = new SafeIterableMap();
        this.mActiveCount = 0;
        Object r3 = NOT_SET;
        this.mPendingData = r3;
        this.mPostValueRunnable = new AnonymousClass1(this);
        this.mData = r3;
        this.mVersion = -1;
    }
}
