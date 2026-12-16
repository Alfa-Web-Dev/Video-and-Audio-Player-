package androidx.databinding;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LifecycleOwner;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
class WeakListener<T> extends WeakReference<ViewDataBinding> {
    protected final int mLocalFieldId;
    private final ObservableReference<T> mObservable;
    private T mTarget;

    public WeakListener(ViewDataBinding r3, int r4, ObservableReference<T> r5, ReferenceQueue<ViewDataBinding> r6) {
        super(r3, r6);
        this.mLocalFieldId = r4;
        this.mObservable = r5;
    }

    @Nullable
    protected ViewDataBinding getBinder() {
        ViewDataBinding r3 = (ViewDataBinding) get();
        if (r3 != null) goto L5;
        unregister();
    L5:
        return r3;
    }

    public T getTarget() {
        return this.mTarget;
    }

    public void setLifecycleOwner(LifecycleOwner r3) {
        this.mObservable.setLifecycleOwner(r3);
    }

    public void setTarget(T r3) {
        unregister();
        this.mTarget = r3;
        if (r3 == null) goto L6;
        this.mObservable.addListener(r3);
        return;
    }

    public boolean unregister() {
        T r3 = this.mTarget;
        if (r3 == null) goto L5;
        this.mObservable.removeListener(r3);
        boolean r4 = true;
    L6:
        this.mTarget = null;
        return r4;
    L5:
        r4 = false;
        goto L6
    }
}
