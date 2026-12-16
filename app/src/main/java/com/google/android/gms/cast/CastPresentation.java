package com.google.android.gms.cast;

import android.annotation.TargetApi;
import android.app.Presentation;
import android.content.Context;
import android.view.Display;
import android.view.Window;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(19)
@Deprecated
public abstract class CastPresentation extends Presentation {
    public CastPresentation(@NonNull Context r3, @NonNull Display r4) {
        super(r3, r4);
        zza();
    }

    private final void zza() {
        Window r3 = getWindow();
        if (r3 == null) goto L6;
        r3.setType(2030);
        r3.addFlags(268435456);
        r3.addFlags(16777216);
        r3.addFlags(1024);
        return;
    }

    public CastPresentation(@NonNull Context r3, @NonNull Display r4, int r5) {
        super(r3, r4, r5);
        zza();
    }
}
