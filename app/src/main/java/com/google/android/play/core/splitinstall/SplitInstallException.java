package com.google.android.play.core.splitinstall;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes4.dex */
public class SplitInstallException extends ApiException {
    public SplitInstallException(int r4) {
        super(new Status(r4, String.format("Split Install Error(%d): %s", new Object[]{Integer.valueOf(r4), com.google.android.play.core.splitinstall.model.zza.b(r4)})));
        if (r4 == 0) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("errorCode should not be 0.");
    }

    public int d() {
        return super.getStatusCode();
    }
}
