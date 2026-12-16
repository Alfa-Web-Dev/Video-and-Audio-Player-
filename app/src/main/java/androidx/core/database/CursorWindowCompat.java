package androidx.core.database;

import android.database.CursorWindow;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class CursorWindowCompat {

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static CursorWindow createCursorWindow(String r3, long r4) {
            return new CursorWindow(r3, r4);
        }
    }

    private CursorWindowCompat() {
    }

    @NonNull
    public static CursorWindow create(@Nullable String r3, long r4) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return Api28Impl.createCursorWindow(r3, r4);
    L7:
        return new CursorWindow(r3);
    }
}
