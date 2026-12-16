package com.google.android.material.internal;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ContextUtils {
    public ContextUtils() {
    }

    @Nullable
    public static Activity getActivity(Context r3) {
    L3:
        if ((r3 instanceof ContextWrapper) == false) goto L9;
        if ((r3 instanceof Activity) == true) goto L7;
        r3 = ((ContextWrapper) r3).getBaseContext();
        goto L3
    L7:
        return (Activity) r3;
    L9:
        return null;
    }
}
