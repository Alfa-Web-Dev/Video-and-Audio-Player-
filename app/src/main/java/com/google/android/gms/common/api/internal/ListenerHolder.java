package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.HandlerExecutor;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class ListenerHolder<L> {
    private final Executor zaa;

    @Nullable
    private volatile ListenerKey zab;

    @KeepForSdk
    public static final class ListenerKey<L> {
        private final Object zaa;
        private final String zab;

        @KeepForSdk
        ListenerKey(L r3, String r4) {
            this.zaa = r3;
            this.zab = r4;
        }

        @KeepForSdk
        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof ListenerKey) == true) goto L8;
            return false;
        L8:
            ListenerKey r6 = (ListenerKey) r5;
            if (this.zaa == r6.zaa) goto L11;
        L13:
            return false;
        L11:
            if (this.zab.equals(r6.zab) == false) goto L13;
            return true;
        }

        @KeepForSdk
        public int hashCode() {
            return (System.identityHashCode(this.zaa) * 31) + this.zab.hashCode();
        }

        @NonNull
        @KeepForSdk
        public String toIdString() {
            int r3 = System.identityHashCode(this.zaa);
            String r4 = this.zab;
            int r5 = String.valueOf(r4).length();
            int r6 = r5 + 1;
            StringBuilder r7 = new StringBuilder(r6 + String.valueOf(r3).length());
            r7.append(r4);
            r7.append("@");
            r7.append(r3);
            return r7.toString();
        }

        final /* synthetic */ Object zaa() {
            return this.zaa;
        }
    }

    @KeepForSdk
    public interface Notifier<L> {
        @KeepForSdk
        void notifyListener(@NonNull L r3);

        @KeepForSdk
        void onNotifyListenerFailed();
    }

    @KeepForSdk
    ListenerHolder(@NonNull Looper r3, @NonNull L r4, @NonNull String r5) {
        this.zaa = new HandlerExecutor(r3);
        this.zab = new ListenerKey(Preconditions.checkNotNull(r4, "Listener must not be null"), Preconditions.checkNotEmpty(r5));
    }

    @KeepForSdk
    public void clear() {
        this.zab = null;
    }

    @Nullable
    @KeepForSdk
    public ListenerKey<L> getListenerKey() {
        return this.zab;
    }

    @KeepForSdk
    public boolean hasListener() {
        if (this.zab == null) goto L6;
        return true;
    L6:
        return false;
    }

    @KeepForSdk
    public void notifyListener(@NonNull final Notifier<? super L> r3) {
        Preconditions.checkNotNull(r3, "Notifier must not be null");
        Runnable r4 = new zabw(this, r3);
        this.zaa.execute(r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ void zaa(Notifier r3) {
        ListenerKey r4 = this.zab;
        if (r4 != null) goto L11;
        r3.onNotifyListenerFailed();
        return;
    L11:
        r3.notifyListener(r4.zaa());     // Catch: RuntimeException -> L8
        return;
    L8:
        e = move-exception;
        r3.onNotifyListenerFailed();
        throw e;
    }

    @KeepForSdk
    ListenerHolder(@NonNull Executor r3, @NonNull L r4, @NonNull String r5) {
        this.zaa = (Executor) Preconditions.checkNotNull(r3, "Executor must not be null");
        this.zab = new ListenerKey(Preconditions.checkNotNull(r4, "Listener must not be null"), Preconditions.checkNotEmpty(r5));
    }
}
