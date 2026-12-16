package com.google.android.play.core.appupdate.internal;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class zzm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34215a;

    public zzm(String r5) {
        this.f34215a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(r5);
    }

    private static String f(String r3, String r4, Object... r5) {
        if (r5.length <= 0) goto L9;
        r4 = String.format(Locale.US, r4, r5);     // Catch: IllegalFormatException -> L6
    L6:
        e = move-exception;
        Log.e("PlayCore", "Unable to format ".concat(r4), e);
        r4 = r4 + " [" + TextUtils.join(", ", r5) + "]";
    L9:
        return r3 + " : " + r4;
    }

    public final int a(String r3, Object... r4) {
        if (Log.isLoggable("PlayCore", 3) == true) goto L5;
        return 0;
    L5:
        return Log.d("PlayCore", f(this.f34215a, r3, r4));
    }

    public final int b(String r3, Object... r4) {
        if (Log.isLoggable("PlayCore", 6) == true) goto L5;
        return 0;
    L5:
        return Log.e("PlayCore", f(this.f34215a, r3, r4));
    }

    public final int c(Throwable r3, String r4, Object... r5) {
        if (Log.isLoggable("PlayCore", 6) == true) goto L5;
        return 0;
    L5:
        return Log.e("PlayCore", f(this.f34215a, r4, r5), r3);
    }

    public final int d(String r3, Object... r4) {
        if (Log.isLoggable("PlayCore", 4) == true) goto L5;
        return 0;
    L5:
        return Log.i("PlayCore", f(this.f34215a, r3, r4));
    }

    public final int e(String r3, Object... r4) {
        if (Log.isLoggable("PlayCore", 5) == true) goto L5;
        return 0;
    L5:
        return Log.w("PlayCore", f(this.f34215a, "Phonesky package is not signed -- possibly self-built package. Could not verify.", r4));
    }
}
