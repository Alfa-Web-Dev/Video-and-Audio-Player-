package androidx.test.core.app;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.test.internal.util.Checks;
import androidx.test.platform.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
class ListFuture<V> implements ListenableFuture<List<V>> {
    private final boolean mAllMustSucceed;

    @Nullable
    List<? extends ListenableFuture<? extends V>> mFutures;

    @NonNull
    private final AtomicInteger mRemaining;

    @NonNull
    private final ListenableFuture<List<V>> mResult;
    CallbackToFutureAdapter.Completer<List<V>> mResultNotifier;

    @Nullable
    List<V> mValues;

    ListFuture(@NonNull List<? extends ListenableFuture<? extends V>> r3, boolean r4, @NonNull Executor r5) {
        this.mFutures = (List) Checks.checkNotNull(r3);
        this.mValues = new ArrayList(r3.size());
        this.mAllMustSucceed = r4;
        this.mRemaining = new AtomicInteger(r3.size());
        this.mResult = CallbackToFutureAdapter.getFuture(new AnonymousClass1(this));
        init(r5);
    }

    private void callAllGets() throws InterruptedException {
        List<? extends ListenableFuture<? extends V>> r3 = this.mFutures;
        if (r3 != null) goto L5;
        return;
    L5:
        if (isDone() == true) goto L30;
        Iterator<? extends ListenableFuture<? extends V>> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L31;
        ListenableFuture<? extends V> r5 = r4.next();
    L11:
        if (r5.isDone() == true) goto L8;
        r5.get();     // Catch: Throwable -> L14 InterruptedException -> L17 Error -> L19
    L19:
        e = move-exception;
        throw e;
    L17:
        e = move-exception;
        throw e;
    L15:
        if (this.mAllMustSucceed == false) goto L11;
        return;
    L31:
        return;
    }

    private static Executor directExecutor() {
        return DirectExecutor.INSTANCE;
    }

    @Nullable
    private static <V> V getUninterruptibly(@NonNull Future<V> r3) throws ExecutionException {
        boolean r4 = false;
    L12:
        V r5 = r3.get();     // Catch: Throwable -> L7 InterruptedException -> L11
    L4:
        if (r4 == false) goto L6;
        Thread.currentThread().interrupt();
    L6:
        return r5;
    L11:
        r4 = true;
    L7:
        th = move-exception;
        if (r4 == false) goto L10;
        Thread.currentThread().interrupt();
    L10:
        throw th;
    }

    private void init(@NonNull Executor r5) {
        addListener(new AnonymousClass2(this), directExecutor());
        if (this.mFutures.isEmpty() == false) goto L6;
        this.mResultNotifier.set(new ArrayList(this.mValues));
        return;
    L6:
        final int r3 = 0;
        int r4 = 0;
    L8:
        if (r4 >= this.mFutures.size()) goto L10;
        this.mValues.add(null);
        r4 = r4 + 1;
        goto L8
    L10:
        List<? extends ListenableFuture<? extends V>> r6 = this.mFutures;
    L12:
        if (r3 >= r6.size()) goto L14;
        final ListenableFuture<? extends V> r7 = r6.get(r3);
        r7.addListener(new AnonymousClass3(this, r3, r7), r5);
        r3 = r3 + 1;
        goto L12
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(@NonNull Runnable r3, @NonNull Executor r4) {
        this.mResult.addListener(r3, r4);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r3) {
        List<? extends ListenableFuture<? extends V>> r4 = this.mFutures;
        if (r4 == null) goto L9;
        Iterator<? extends ListenableFuture<? extends V>> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L9;
        r5.next().cancel(r3);
    L9:
        return this.mResult.cancel(r3);
    }

    @Override // java.util.concurrent.Future
    @Nullable
    public /* bridge */ /* synthetic */ Object get() throws InterruptedException, ExecutionException {
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.mResult.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.mResult.isDone();
    }

    void setOneValue(int r7, @NonNull Future<? extends V> r8) {
        List<V> r3 = this.mValues;
        if (isDone() == true) goto L88;
        if (r3 == null) goto L88;
        boolean r4 = true;
        Checks.checkState(r8.isDone(), "Tried to set value from future which is not done");     // Catch: Throwable -> L20 Error -> L22 RuntimeException -> L24 ExecutionException -> L26 CancellationException -> L64
        r3.set(r7, (V) getUninterruptibly(r8));     // Catch: Throwable -> L20 Error -> L22 RuntimeException -> L24 ExecutionException -> L26 CancellationException -> L64
        int r9 = this.mRemaining.decrementAndGet();
        if (r9 >= 0) goto L12;
        r4 = false;
    L12:
        Checks.checkState(r4, "Less than 0 remaining futures");
        if (r9 != 0) goto L76;
        List<V> r10 = this.mValues;
        if (r10 == null) goto L18;
        this.mResultNotifier.set(new ArrayList(r10));
        return;
    L18:
        Checks.checkState(isDone());
        return;
    L76:
        return;
    L20:
        th = move-exception;
        int r11 = this.mRemaining.decrementAndGet();
        if (r11 >= 0) goto L81;
        r4 = false;
    L81:
        Checks.checkState(r4, "Less than 0 remaining futures");
        if (r11 != 0) goto L87;
        List<V> r12 = this.mValues;
        if (r12 == null) goto L86;
        this.mResultNotifier.set(new ArrayList(r12));
        goto L87
    L86:
        Checks.checkState(isDone());
    L87:
        throw th;
    L26:
        e = move-exception;
        if (this.mAllMustSucceed == false) goto L55;
        this.mResultNotifier.setException(e.getCause());     // Catch: Throwable -> L20
    L55:
        int r13 = this.mRemaining.decrementAndGet();
        if (r13 >= 0) goto L59;
        r4 = false;
    L59:
        Checks.checkState(r4, "Less than 0 remaining futures");
        if (r13 != 0) goto L96;
        List<V> r14 = this.mValues;
        if (r14 != null) goto L63;
    L39:
        Checks.checkState(isDone());
        return;
    L63:
        CallbackToFutureAdapter.Completer<List<V>> r15 = this.mResultNotifier;
        ArrayList r5 = new ArrayList(r14);
    L38:
        r15.set(r5);
        return;
    L96:
        return;
    L22:
        e = move-exception;
        this.mResultNotifier.setException(e);     // Catch: Throwable -> L20
        int r16 = this.mRemaining.decrementAndGet();
        if (r16 >= 0) goto L33;
        r4 = false;
    L33:
        Checks.checkState(r4, "Less than 0 remaining futures");
        if (r16 != 0) goto L92;
        List<V> r17 = this.mValues;
        if (r17 == null) goto L39;
        r15 = this.mResultNotifier;
        r5 = new ArrayList(r17);
        goto L38
    L92:
        return;
    L24:
        e = move-exception;
        if (this.mAllMustSucceed == false) goto L43;
        this.mResultNotifier.setException(e);     // Catch: Throwable -> L20
    L43:
        int r18 = this.mRemaining.decrementAndGet();
        if (r18 >= 0) goto L47;
        r4 = false;
    L47:
        Checks.checkState(r4, "Less than 0 remaining futures");
        if (r18 != 0) goto L95;
        List<V> r19 = this.mValues;
        if (r19 == null) goto L39;
        r15 = this.mResultNotifier;
        r5 = new ArrayList(r19);
        goto L38
    L95:
        return;
    L65:
        if (this.mAllMustSucceed == false) goto L67;
        cancel(false);     // Catch: Throwable -> L20
    L67:
        int r20 = this.mRemaining.decrementAndGet();
        if (r20 >= 0) goto L71;
        r4 = false;
    L71:
        Checks.checkState(r4, "Less than 0 remaining futures");
        if (r20 != 0) goto L97;
        List<V> r21 = this.mValues;
        if (r21 == null) goto L39;
        r15 = this.mResultNotifier;
        r5 = new ArrayList(r21);
        goto L38
    L97:
        return;
    L88:
        Checks.checkState(this.mAllMustSucceed, "Future was done before all dependencies completed");
    }

    @Override // java.util.concurrent.Future
    public /* bridge */ /* synthetic */ Object get(long r3, @NonNull TimeUnit r4) throws InterruptedException, ExecutionException, TimeoutException {
        return get(r3, r4);
    }

    @Override // java.util.concurrent.Future
    @Nullable
    public List<V> get() throws InterruptedException, ExecutionException {
        callAllGets();
        return this.mResult.get();
    }

    @Override // java.util.concurrent.Future
    public List<V> get(long r3, @NonNull TimeUnit r4) throws InterruptedException, ExecutionException, TimeoutException {
        return this.mResult.get(r3, r4);
    }
}
