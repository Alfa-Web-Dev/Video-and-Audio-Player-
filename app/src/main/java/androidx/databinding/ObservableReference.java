package androidx.databinding;

import androidx.annotation.RestrictTo;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
interface ObservableReference<T> {
    void addListener(T r3);

    WeakListener<T> getListener();

    void removeListener(T r3);

    void setLifecycleOwner(LifecycleOwner r3);
}
