package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
class BenchmarkOperation {

    @RequiresApi(api = 21)
    private static class Api21ContextHelper {
        private Api21ContextHelper() {
        }

        static File getCodeCacheDir(Context r3) {
            return r3.getCodeCacheDir();
        }
    }

    @RequiresApi(api = 24)
    private static class Api24ContextHelper {
        private Api24ContextHelper() {
        }

        static Context createDeviceProtectedStorageContext(Context r3) {
            return r3.createDeviceProtectedStorageContext();
        }
    }

    private BenchmarkOperation() {
    }

    static boolean deleteFilesRecursively(File r6) {
        if (r6.isDirectory() == false) goto L16;
        File[] r7 = r6.listFiles();
        if (r7 != null) goto L7;
        return false;
    L7:
        int r3 = r7.length;
        int r4 = 0;
        boolean r5 = true;
    L8:
        if (r4 >= r3) goto L15;
        if (deleteFilesRecursively(r7[r4]) == false) goto L13;
        if (r5 == false) goto L13;
        r5 = true;
    L14:
        r4 = r4 + 1;
    L13:
        r5 = false;
        goto L14
    L15:
        return r5;
    L16:
        r6.delete();
        return true;
    }

    static void dropShaderCache(@NonNull Context r3, @NonNull ProfileInstallReceiver.ResultDiagnostics r4) {
        if (Build.VERSION.SDK_INT < 34) goto L5;
        File r5 = Api24ContextHelper.createDeviceProtectedStorageContext(r3).getCacheDir();
    L7:
        if (deleteFilesRecursively(r5) == false) goto L10;
        r4.onResultReceived(14, null);
        return;
    L10:
        r4.onResultReceived(15, null);
        return;
    L5:
        r5 = Api21ContextHelper.getCodeCacheDir(Api24ContextHelper.createDeviceProtectedStorageContext(r3));
        goto L7
    }
}
