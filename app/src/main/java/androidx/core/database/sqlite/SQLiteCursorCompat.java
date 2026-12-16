package androidx.core.database.sqlite;

import android.database.sqlite.SQLiteCursor;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class SQLiteCursorCompat {

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static void setFillWindowForwardOnly(SQLiteCursor r3, boolean r4) {
            r3.setFillWindowForwardOnly(r4);
        }
    }

    private SQLiteCursorCompat() {
    }

    public static void setFillWindowForwardOnly(@NonNull SQLiteCursor r3, boolean r4) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        Api28Impl.setFillWindowForwardOnly(r3, r4);
        return;
    }
}
