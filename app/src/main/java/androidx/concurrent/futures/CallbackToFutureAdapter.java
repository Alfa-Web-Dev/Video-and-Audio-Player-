package androidx.concurrent.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class CallbackToFutureAdapter {

    public static final class Completer<T> {
        private boolean attemptedSetting;
        private ResolvableFuture<Void> cancellationFuture;
        SafeFuture<T> future;
        Object tag;

        Completer() {
            this.cancellationFuture = ResolvableFuture.create();
        }

        private void setCompletedNormally() {
            this.tag = null;
            this.future = null;
            this.cancellationFuture = null;
        }

        public void addCancellationListener(@NonNull Runnable r3, @NonNull Executor r4) {
            ResolvableFuture<Void> r5 = this.cancellationFuture;
            if (r5 == null) goto L6;
            r5.addListener(r3, r4);
            return;
        }

        protected void finalize() {
            SafeFuture<T> r3 = this.future;
            if (r3 == null) goto L8;
            if (r3.isDone() == true) goto L8;
            r3.setException(new FutureGarbageCollectedException("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.tag));
        L8:
            if (this.attemptedSetting == true) goto L13;
            ResolvableFuture<Void> r4 = this.cancellationFuture;
            if (r4 == null) goto L14;
            r4.set(null);
            return;
        L14:
            return;
        }

        void fireCancellationListeners() {
            this.tag = null;
            this.future = null;
            this.cancellationFuture.set(null);
        }

        public boolean set(T r3) {
            boolean r4 = true;
            this.attemptedSetting = true;
            SafeFuture<T> r5 = this.future;
            if (r5 != null) goto L5;
        L7:
            r4 = false;
        L8:
            if (r4 == false) goto L10;
            setCompletedNormally();
        L10:
            return r4;
        L5:
            if (r5.set(r3) == false) goto L7;
            goto L7
        }

        public boolean setCancelled() {
            boolean r3 = true;
            this.attemptedSetting = true;
            SafeFuture<T> r4 = this.future;
            if (r4 != null) goto L5;
        L7:
            r3 = false;
        L8:
            if (r3 == false) goto L10;
            setCompletedNormally();
        L10:
            return r3;
        L5:
            if (r4.cancelWithoutNotifyingCompleter(true) == false) goto L7;
            goto L7
        }

        public boolean setException(@NonNull Throwable r3) {
            boolean r4 = true;
            this.attemptedSetting = true;
            SafeFuture<T> r5 = this.future;
            if (r5 != null) goto L5;
        L7:
            r4 = false;
        L8:
            if (r4 == false) goto L10;
            setCompletedNormally();
        L10:
            return r4;
        L5:
            if (r5.setException(r3) == false) goto L7;
            goto L7
        }
    }

    static final class FutureGarbageCollectedException extends Throwable {
        FutureGarbageCollectedException(String r3) {
            super(r3);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            monitor-enter(this);
            monitor-exit(this);
            return this;
        }
    }

    public interface Resolver<T> {
        @Nullable
        Object attachCompleter(@NonNull Completer<T> r3) throws Exception;
    }

    private static final class SafeFuture<T> implements ListenableFuture<T> {
        final WeakReference<Completer<T>> completerWeakReference;
        private final AbstractResolvableFuture<T> delegate;

        SafeFuture(Completer<T> r3) {
            this.delegate = new AnonymousClass1(this);
            this.completerWeakReference = new WeakReference(r3);
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public void addListener(@NonNull Runnable r3, @NonNull Executor r4) {
            this.delegate.addListener(r3, r4);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean r3) {
            Completer<T> r4 = this.completerWeakReference.get();
            boolean r5 = this.delegate.cancel(r3);
            if (r5 == false) goto L6;
            if (r4 == null) goto L6;
            r4.fireCancellationListeners();
        L6:
            return r5;
        }

        boolean cancelWithoutNotifyingCompleter(boolean r3) {
            return this.delegate.cancel(r3);
        }

        @Override // java.util.concurrent.Future
        public T get() throws InterruptedException, ExecutionException {
            return this.delegate.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.delegate.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.delegate.isDone();
        }

        boolean set(T r3) {
            return this.delegate.set(r3);
        }

        boolean setException(Throwable r3) {
            return this.delegate.setException(r3);
        }

        public String toString() {
            return this.delegate.toString();
        }

        @Override // java.util.concurrent.Future
        public T get(long r3, @NonNull TimeUnit r4) throws InterruptedException, ExecutionException, TimeoutException {
            return this.delegate.get(r3, r4);
        }
    }

    private CallbackToFutureAdapter() {
    }

    @NonNull
    public static <T> ListenableFuture<T> getFuture(@NonNull Resolver<T> r3) {
        Completer<T> r4 = new Completer();
        SafeFuture<T> r5 = new SafeFuture(r4);
        r4.future = r5;
        r4.tag = r3.getClass();
        Object r6 = r3.attachCompleter(r4);     // Catch: Exception -> L7
        if (r6 == null) goto L9;
        r4.tag = r6;     // Catch: Exception -> L7
        return r5;
    L9:
        return r5;
    L7:
        e = move-exception;
        r5.setException(e);
        return r5;
    }
}
