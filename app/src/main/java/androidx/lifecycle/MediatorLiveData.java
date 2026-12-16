package androidx.lifecycle;

import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.arch.core.internal.SafeIterableMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MediatorLiveData<T> extends MutableLiveData<T> {
    private SafeIterableMap<LiveData<?>, Source<?>> mSources;

    private static class Source<V> implements Observer<V> {
        final LiveData<V> mLiveData;
        final Observer<? super V> mObserver;
        int mVersion;

        Source(LiveData<V> r3, Observer<? super V> r4) {
            this.mVersion = -1;
            this.mLiveData = r3;
            this.mObserver = r4;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(V r3) {
            if (this.mVersion == this.mLiveData.getVersion()) goto L6;
            this.mVersion = this.mLiveData.getVersion();
            this.mObserver.onChanged(r3);
            return;
        }

        void plug() {
            this.mLiveData.observeForever(this);
        }

        void unplug() {
            this.mLiveData.removeObserver(this);
        }
    }

    public MediatorLiveData() {
        this.mSources = new SafeIterableMap();
    }

    @MainThread
    public <S> void addSource(LiveData<S> r3, Observer<? super S> r4) {
        if (r3 == null) goto L17;
        Source<?> r5 = new Source(r3, r4);
        Source<?> r6 = this.mSources.putIfAbsent(r3, r5);
        if (r6 != null) goto L6;
    L10:
        if (r6 == null) goto L13;
        return;
    L13:
        if (hasActiveObservers() == false) goto L18;
        r5.plug();
        return;
    L18:
        return;
    L6:
        if (r6.mObserver == r4) goto L10;
        throw new IllegalArgumentException("This source was already added with the different observer");
    L17:
        throw new NullPointerException("source cannot be null");
    }

    @Override // androidx.lifecycle.LiveData
    @CallSuper
    protected void onActive() {
        Iterator<Map.Entry<LiveData<?>, Source<?>>> r3 = this.mSources.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().getValue().plug();
        goto L4
    }

    @Override // androidx.lifecycle.LiveData
    @CallSuper
    protected void onInactive() {
        Iterator<Map.Entry<LiveData<?>, Source<?>>> r3 = this.mSources.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().getValue().unplug();
        goto L4
    }

    @MainThread
    public <S> void removeSource(LiveData<S> r3) {
        Source<?> r4 = this.mSources.remove(r3);
        if (r4 == null) goto L6;
        r4.unplug();
        return;
    }

    public MediatorLiveData(T r3) {
        super(r3);
        this.mSources = new SafeIterableMap();
    }
}
