package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
public class AccountAccessor extends IAccountAccessor.Stub {
    @Nullable
    @KeepForSdk
    public static Account getAccountBinderSafe(@NonNull IAccountAccessor r4) {
        if (r4 == null) goto L15;
        long r3 = Binder.clearCallingIdentity();
        Account r5 = r4.zzb();     // Catch: Throwable -> L8 RemoteException -> L10
        Binder.restoreCallingIdentity(r3);
        return r5;
    L10:
        Log.w("AccountAccessor", "Remote account accessor probably died");     // Catch: Throwable -> L8
        Binder.restoreCallingIdentity(r3);
        return null;
    L8:
        th = move-exception;
        Binder.restoreCallingIdentity(r3);
        throw th;
    L15:
        return null;
    }

    public final boolean equals(@Nullable Object r3) {
        throw null;
    }

    @Override // com.google.android.gms.common.internal.IAccountAccessor
    @NonNull
    public final Account zzb() {
        throw null;
    }
}
