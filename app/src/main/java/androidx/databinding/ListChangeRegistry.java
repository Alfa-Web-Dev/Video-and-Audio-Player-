package androidx.databinding;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;

/* JADX INFO: loaded from: classes.dex */
public class ListChangeRegistry extends CallbackRegistry<ObservableList.OnListChangedCallback, ObservableList, ListChanges> {
    private static final int ALL = 0;
    private static final int CHANGED = 1;
    private static final int INSERTED = 2;
    private static final int MOVED = 3;
    private static final CallbackRegistry.NotifierCallback<ObservableList.OnListChangedCallback, ObservableList, ListChanges> NOTIFIER_CALLBACK = null;
    private static final int REMOVED = 4;
    private static final Pools.SynchronizedPool<ListChanges> sListChanges = null;

    static class ListChanges {
        public int count;
        public int start;
        public int to;

        ListChanges() {
        }
    }

    static {
        sListChanges = new Pools.SynchronizedPool(10);
        NOTIFIER_CALLBACK = new AnonymousClass1();
    }

    public ListChangeRegistry() {
        super(NOTIFIER_CALLBACK);
    }

    private static ListChanges acquire(int r3, int r4, int r5) {
        ListChanges r6 = sListChanges.acquire();
        if (r6 != null) goto L5;
        r6 = new ListChanges();
    L5:
        r6.start = r3;
        r6.to = r4;
        r6.count = r5;
        return r6;
    }

    @Override // androidx.databinding.CallbackRegistry
    public /* bridge */ /* synthetic */ void notifyCallbacks(@NonNull ObservableList r3, int r4, ListChanges r5) {
        notifyCallbacks2(r3, r4, r5);
    }

    public void notifyChanged(@NonNull ObservableList r3) {
        notifyCallbacks2(r3, 0, null);
    }

    public void notifyInserted(@NonNull ObservableList r3, int r4, int r5) {
        notifyCallbacks2(r3, 2, acquire(r4, 0, r5));
    }

    public void notifyMoved(@NonNull ObservableList r3, int r4, int r5, int r6) {
        notifyCallbacks2(r3, 3, acquire(r4, r5, r6));
    }

    public void notifyRemoved(@NonNull ObservableList r3, int r4, int r5) {
        notifyCallbacks2(r3, 4, acquire(r4, 0, r5));
    }

    /* JADX INFO: renamed from: notifyCallbacks, reason: avoid collision after fix types in other method */
    public synchronized void notifyCallbacks2(@NonNull ObservableList r3, int r4, ListChanges r5) {
        monitor-enter(this);
        super.notifyCallbacks(r3, r4, r5);     // Catch: Throwable -> L7
        if (r5 == null) goto L9;
        sListChanges.release(r5);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void notifyChanged(@NonNull ObservableList r3, int r4, int r5) {
        notifyCallbacks2(r3, 1, acquire(r4, 0, r5));
    }
}
