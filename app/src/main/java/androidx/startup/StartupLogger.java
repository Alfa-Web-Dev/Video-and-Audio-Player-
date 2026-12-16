package androidx.startup;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class StartupLogger {
    static final boolean DEBUG = false;
    private static final String TAG = "StartupLogger";

    private StartupLogger() {
    }

    public static void e(@NonNull String r3, @Nullable Throwable r4) {
        Log.e(TAG, r3, r4);
    }

    public static void i(@NonNull String r3) {
        Log.i(TAG, r3);
    }

    public static void w(@NonNull String r3) {
        Log.w(TAG, r3);
    }
}
