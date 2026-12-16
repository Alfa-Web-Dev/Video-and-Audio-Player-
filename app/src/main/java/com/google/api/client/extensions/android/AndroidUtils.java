package com.google.api.client.extensions.android;

import android.os.Build;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class AndroidUtils {
    public static void a(int r3) {
        Preconditions.c(b(r3), "running on Android SDK level %s but requires minimum %s", new Object[]{Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(r3)});
    }

    public static boolean b(int r3) {
        if (Build.VERSION.SDK_INT < r3) goto L6;
        return true;
    L6:
        return false;
    }
}
