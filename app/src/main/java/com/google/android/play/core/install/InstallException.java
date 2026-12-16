package com.google.android.play.core.install;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class InstallException extends ApiException {
    public InstallException(int r5) {
        super(new Status(r5, String.format(Locale.getDefault(), "Install Error(%d): %s", new Object[]{Integer.valueOf(r5), com.google.android.play.core.install.model.zza.a(r5)})));
        if (r5 == 0) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("errorCode should not be 0.");
    }
}
