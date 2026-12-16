package androidx.webkit.internal;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(33)
public class ApiHelperForTiramisu {
    private ApiHelperForTiramisu() {
    }

    static ServiceInfo getServiceInfo(PackageManager r3, ComponentName r4, PackageManager.ComponentInfoFlags r5) throws PackageManager.NameNotFoundException {
        return c0.a(r3, r4, r5);
    }

    static PackageManager.ComponentInfoFlags of(long r3) {
        return d0.a(r3);
    }
}
