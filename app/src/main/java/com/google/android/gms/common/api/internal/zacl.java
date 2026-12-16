package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@WorkerThread
public interface zacl {
    void zaa(ConnectionResult r3);

    void zab(int r3);

    void zac(@Nullable IAccountAccessor r3, @Nullable Set r4);
}
