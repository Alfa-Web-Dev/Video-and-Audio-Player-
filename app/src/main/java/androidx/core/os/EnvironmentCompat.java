package androidx.core.os;

import android.os.Environment;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class EnvironmentCompat {

    @Deprecated
    public static final String MEDIA_UNKNOWN = "unknown";

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static String getExternalStorageState(File r3) {
            return Environment.getExternalStorageState(r3);
        }
    }

    private EnvironmentCompat() {
    }

    @NonNull
    public static String getStorageState(@NonNull File r3) {
        return Api21Impl.getExternalStorageState(r3);
    }
}
