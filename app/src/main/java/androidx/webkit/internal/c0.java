package androidx.webkit.internal;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class c0 {
    public static /* bridge */ /* synthetic */ ServiceInfo a(PackageManager r3, ComponentName r4, PackageManager.ComponentInfoFlags r5) {
        return r3.getServiceInfo(r4, r5);
    }
}
