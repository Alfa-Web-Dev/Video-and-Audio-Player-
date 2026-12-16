package androidx.webkit.internal;

import android.content.Context;
import android.webkit.ServiceWorkerClient;
import android.webkit.ServiceWorkerController;
import android.webkit.ServiceWorkerWebSettings;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import androidx.webkit.ServiceWorkerClientCompat;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class ApiHelperForN {
    private ApiHelperForN() {
    }

    public static boolean getAllowContentAccess(ServiceWorkerWebSettings r3) {
        return r3.getAllowContentAccess();
    }

    public static boolean getAllowFileAccess(ServiceWorkerWebSettings r3) {
        return r3.getAllowFileAccess();
    }

    public static boolean getBlockNetworkLoads(ServiceWorkerWebSettings r3) {
        return r3.getBlockNetworkLoads();
    }

    public static int getCacheMode(ServiceWorkerWebSettings r3) {
        return r3.getCacheMode();
    }

    public static File getDataDir(Context r3) {
        return r3.getDataDir();
    }

    public static int getDisabledActionModeMenuItems(WebSettings r3) {
        return r3.getDisabledActionModeMenuItems();
    }

    public static ServiceWorkerController getServiceWorkerControllerInstance() {
        return ServiceWorkerController.getInstance();
    }

    public static ServiceWorkerWebSettings getServiceWorkerWebSettings(ServiceWorkerController r3) {
        return r3.getServiceWorkerWebSettings();
    }

    public static ServiceWorkerWebSettingsImpl getServiceWorkerWebSettingsImpl(ServiceWorkerController r3) {
        return new ServiceWorkerWebSettingsImpl(getServiceWorkerWebSettings(r3));
    }

    public static boolean isRedirect(WebResourceRequest r3) {
        return r3.isRedirect();
    }

    public static void setAllowContentAccess(ServiceWorkerWebSettings r3, boolean r4) {
        r3.setAllowContentAccess(r4);
    }

    public static void setAllowFileAccess(ServiceWorkerWebSettings r3, boolean r4) {
        r3.setAllowFileAccess(r4);
    }

    public static void setBlockNetworkLoads(ServiceWorkerWebSettings r3, boolean r4) {
        r3.setBlockNetworkLoads(r4);
    }

    public static void setCacheMode(ServiceWorkerWebSettings r3, int r4) {
        r3.setCacheMode(r4);
    }

    public static void setDisabledActionModeMenuItems(WebSettings r3, int r4) {
        r3.setDisabledActionModeMenuItems(r4);
    }

    public static void setServiceWorkerClient(ServiceWorkerController r3, ServiceWorkerClient r4) {
        r3.setServiceWorkerClient(r4);
    }

    public static void setServiceWorkerClientCompat(ServiceWorkerController r3, ServiceWorkerClientCompat r4) {
        r3.setServiceWorkerClient(new FrameworkServiceWorkerClient(r4));
    }
}
