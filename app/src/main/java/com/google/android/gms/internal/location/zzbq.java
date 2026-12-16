package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class zzbq implements Continuation {
    private final /* synthetic */ TaskCompletionSource zza;

    /* synthetic */ zzbq(TaskCompletionSource r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task r3) {
        Api r4 = zzbi.zzb;
        TaskCompletionSource r5 = this.zza;
        if (r3.isSuccessful() == false) goto L5;
        r5.trySetResult((Location) r3.getResult());
        return null;
    L5:
        Exception r6 = r3.getException();
        Objects.requireNonNull(r6);
        r5.trySetException(r6);
        return null;
    }
}
