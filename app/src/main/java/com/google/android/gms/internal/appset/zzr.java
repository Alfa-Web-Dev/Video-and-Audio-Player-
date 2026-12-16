package com.google.android.gms.internal.appset;

import android.content.Context;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: classes3.dex */
public final class zzr implements AppSetIdClient {
    private final AppSetIdClient zza;
    private final AppSetIdClient zzb;

    public zzr(Context r3) {
        this.zza = new zzp(r3, GoogleApiAvailabilityLight.getInstance());
        this.zzb = zzl.zzc(r3);
    }

    public static /* synthetic */ Task zza(zzr r3, Task r4) {
        if (r4.isSuccessful() == false) goto L5;
    L29:
        return r4;
    L5:
        if (r4.isCanceled() == true) goto L29;
        Exception r5 = r4.getException();
        if ((r5 instanceof ApiException) == false) goto L29;
        int r6 = ((ApiException) r5).getStatusCode();
        if (r6 == 43001) goto L28;
        if (r6 == 43002) goto L28;
        if (r6 == 43003) goto L28;
        if (r6 == 17) goto L28;
        if (r6 != 43000) goto L23;
        return Tasks.forException(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
    L23:
        if (r6 != 15) goto L29;
        return Tasks.forException(new Exception("The operation to get app set ID timed out. Please try again later."));
    L28:
        return r3.zzb.getAppSetIdInfo();
    }

    @Override // com.google.android.gms.appset.AppSetIdClient
    public final Task<AppSetIdInfo> getAppSetIdInfo() {
        return this.zza.getAppSetIdInfo().continueWithTask(new zzq(this));
    }
}
