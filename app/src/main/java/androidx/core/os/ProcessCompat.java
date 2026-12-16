package androidx.core.os;

import android.annotation.SuppressLint;
import android.os.Process;
import android.os.UserHandle;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessCompat {

    static class Api19Impl {
        private static Method sMethodUserHandleIsAppMethod;
        private static boolean sResolved;
        private static final Object sResolvedLock = null;

        static {
            sResolvedLock = new Object();
        }

        private Api19Impl() {
        }

        @SuppressLint({"DiscouragedPrivateApi"})
        static boolean isApplicationUid(int r5) {
            Object r3 = sResolvedLock;     // Catch: Exception -> L17
            monitor-enter(r3);     // Catch: Exception -> L17
        L8:
            th = move-exception;
            throw th;     // Catch: Exception -> L17
        L6:
            if (sResolved == true) goto L10;
            sResolved = true;     // Catch: Throwable -> L8
            sMethodUserHandleIsAppMethod = UserHandle.class.getDeclaredMethod("isApp", new Class[]{Integer.TYPE});     // Catch: Throwable -> L8
        L10:
            monitor-exit(r3);     // Catch: Throwable -> L8
            Method r4 = sMethodUserHandleIsAppMethod;     // Catch: Exception -> L17
            if (r4 == null) goto L24;
            Boolean r6 = (Boolean) r4.invoke(null, new Object[]{Integer.valueOf(r5)});     // Catch: Exception -> L17
            if (r6 == null) goto L20;
            return r6.booleanValue();
        L20:
            throw new NullPointerException();     // Catch: Exception -> L17
        L24:
            return true;
        L17:
            e = move-exception;
            e.printStackTrace();
            goto L24
        }
    }

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static boolean isApplicationUid(int r3) {
            return Process.isApplicationUid(r3);
        }
    }

    private ProcessCompat() {
    }

    public static boolean isApplicationUid(int r3) {
        return Api24Impl.isApplicationUid(r3);
    }
}
