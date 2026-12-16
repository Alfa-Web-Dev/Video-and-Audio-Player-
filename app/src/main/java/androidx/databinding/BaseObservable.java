package androidx.databinding;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class BaseObservable implements Observable {
    private transient PropertyChangeRegistry mCallbacks;

    public BaseObservable() {
    }

    @Override // androidx.databinding.Observable
    public void addOnPropertyChangedCallback(@NonNull Observable.OnPropertyChangedCallback r3) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.mCallbacks != null) goto L8;
        this.mCallbacks = new PropertyChangeRegistry();     // Catch: Throwable -> L6
    L8:
        monitor-exit(this);     // Catch: Throwable -> L6
        this.mCallbacks.add(r3);
    }

    public void notifyChange() {
        monitor-enter(this);
        PropertyChangeRegistry r3 = this.mCallbacks;     // Catch: Throwable -> L7
        if (r3 != null) goto L9;
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L9:
        monitor-exit(this);     // Catch: Throwable -> L7
        r3.notifyCallbacks(this, 0, null);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void notifyPropertyChanged(int r3) {
        monitor-enter(this);
        PropertyChangeRegistry r4 = this.mCallbacks;     // Catch: Throwable -> L7
        if (r4 != null) goto L9;
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L9:
        monitor-exit(this);     // Catch: Throwable -> L7
        r4.notifyCallbacks(this, r3, null);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.Observable
    public void removeOnPropertyChangedCallback(@NonNull Observable.OnPropertyChangedCallback r3) {
        monitor-enter(this);
        PropertyChangeRegistry r4 = this.mCallbacks;     // Catch: Throwable -> L7
        if (r4 != null) goto L9;
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L9:
        monitor-exit(this);     // Catch: Throwable -> L7
        r4.remove(r3);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
