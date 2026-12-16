package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class ListenerHolders {
    private final Set zaa;

    public ListenerHolders() {
        this.zaa = Collections.newSetFromMap(new WeakHashMap());
    }

    @NonNull
    @KeepForSdk
    public static <L> ListenerHolder<L> createListenerHolder(@NonNull L r3, @NonNull Looper r4, @NonNull String r5) {
        Preconditions.checkNotNull(r3, "Listener must not be null");
        Preconditions.checkNotNull(r4, "Looper must not be null");
        Preconditions.checkNotNull(r5, "Listener type must not be null");
        return new ListenerHolder(r4, r3, r5);
    }

    @NonNull
    @KeepForSdk
    public static <L> ListenerHolder.ListenerKey<L> createListenerKey(@NonNull L r3, @NonNull String r4) {
        Preconditions.checkNotNull(r3, "Listener must not be null");
        Preconditions.checkNotNull(r4, "Listener type must not be null");
        Preconditions.checkNotEmpty(r4, "Listener type must not be empty");
        return new ListenerHolder.ListenerKey(r3, r4);
    }

    @NonNull
    public final ListenerHolder zaa(@NonNull Object r3, @NonNull Looper r4, @NonNull String r5) {
        Set r6 = this.zaa;
        ListenerHolder r7 = createListenerHolder(r3, r4, "NO_TYPE");
        r6.add(r7);
        return r7;
    }

    public final void zab() {
        Set r3 = this.zaa;
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((ListenerHolder) r4.next()).clear();
        goto L4
    L6:
        r3.clear();
    }

    @NonNull
    @KeepForSdk
    public static <L> ListenerHolder<L> createListenerHolder(@NonNull L r3, @NonNull Executor r4, @NonNull String r5) {
        Preconditions.checkNotNull(r3, "Listener must not be null");
        Preconditions.checkNotNull(r4, "Executor must not be null");
        Preconditions.checkNotNull(r5, "Listener type must not be null");
        return new ListenerHolder(r4, r3, r5);
    }
}
