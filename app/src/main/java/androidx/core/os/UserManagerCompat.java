package androidx.core.os;

import android.content.Context;
import android.os.UserManager;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public class UserManagerCompat {

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static boolean isUserUnlocked(Context r3) {
            return ((UserManager) r3.getSystemService(UserManager.class)).isUserUnlocked();
        }
    }

    private UserManagerCompat() {
    }

    public static boolean isUserUnlocked(@NonNull Context r3) {
        return Api24Impl.isUserUnlocked(r3);
    }
}
