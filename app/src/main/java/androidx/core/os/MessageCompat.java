package androidx.core.os;

import android.annotation.SuppressLint;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class MessageCompat {
    private static boolean sTryIsAsynchronous = true;
    private static boolean sTrySetAsynchronous = true;

    @RequiresApi(22)
    static class Api22Impl {
        private Api22Impl() {
        }

        static boolean isAsynchronous(Message r3) {
            return r3.isAsynchronous();
        }

        static void setAsynchronous(Message r3, boolean r4) {
            r3.setAsynchronous(r4);
        }
    }

    static {
    }

    private MessageCompat() {
    }

    @SuppressLint({"NewApi"})
    public static boolean isAsynchronous(@NonNull Message r3) {
        return Api22Impl.isAsynchronous(r3);
    }

    @SuppressLint({"NewApi"})
    public static void setAsynchronous(@NonNull Message r3, boolean r4) {
        Api22Impl.setAsynchronous(r3, r4);
    }
}
