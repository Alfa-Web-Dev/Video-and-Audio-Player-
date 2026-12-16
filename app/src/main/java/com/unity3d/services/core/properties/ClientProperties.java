package com.unity3d.services.core.properties;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.core.log.DeviceLog;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes6.dex */
public class ClientProperties {
    private static final X500Principal DEBUG_CERT = null;
    private static WeakReference<Activity> _activity;
    private static Application _application;
    private static Context _applicationContext;
    private static String _gameId;
    private static String _previousGameId;

    static {
        DEBUG_CERT = new X500Principal("CN=Android Debug,O=Android,C=US");
    }

    public ClientProperties() {
    }

    public static Activity getActivity() {
        return _activity.get();
    }

    public static String getAppName() {
        Context r3 = _applicationContext;
        if (r3 != null) goto L7;
        return "";
    L7:
        return r3.getPackageName();
    }

    public static String getAppVersion() {
        String r3 = getApplicationContext().getPackageName();
        PackageManager r4 = getApplicationContext().getPackageManager();
    L9:
        e = move-exception;
        DeviceLog.exception("Error getting package info", e);
        return null;
    L4:
        if (r4.getPackageInfo(r3, 0).versionName != null) goto L7;
        return AndroidStaticDeviceInfoDataSource.APP_VERSION_FAKE;
    L7:
        return r4.getPackageInfo(r3, 0).versionName;
    }

    public static Application getApplication() {
        return _application;
    }

    public static Context getApplicationContext() {
        return _applicationContext;
    }

    public static String getGameId() {
        return _gameId;
    }

    public static String getPreviousGameId() {
        return _previousGameId;
    }

    public static boolean isAppDebuggable() {
        int r3 = 0;
        if (getApplicationContext() == null) goto L27;
        PackageManager r4 = getApplicationContext().getPackageManager();
        String r5 = getApplicationContext().getPackageName();
        boolean r6 = true;
        ApplicationInfo r7 = r4.getApplicationInfo(r5, 0);     // Catch: PackageManager.NameNotFoundException -> L10
        int r8 = r7.flags & 2;     // Catch: PackageManager.NameNotFoundException -> L10
        r7.flags = r8;     // Catch: PackageManager.NameNotFoundException -> L10
        if (r8 != 0) goto L9;
        r6 = false;
    L9:
        boolean r9 = r6;
        r6 = false;
    L12:
        if (r6 == true) goto L30;
    L26:
        return r9;
    L30:
        Signature[] r10 = r4.getPackageInfo(r5, 64).signatures;     // Catch: CertificateException -> L20 PackageManager.NameNotFoundException -> L22
        int r11 = r10.length;     // Catch: CertificateException -> L20 PackageManager.NameNotFoundException -> L22
    L15:
        if (r3 >= r11) goto L26;
        r9 = ((X509Certificate) CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509).generateCertificate(new ByteArrayInputStream(r10[r3].toByteArray()))).getSubjectX500Principal().equals(DEBUG_CERT);     // Catch: CertificateException -> L20 PackageManager.NameNotFoundException -> L22
        if (r9 == true) goto L26;
        r3 = r3 + 1;
        goto L15
    L22:
        e = move-exception;
        DeviceLog.exception("Could not find name", e);
    L20:
        e = move-exception;
        DeviceLog.exception("Certificate exception", e);
    L10:
        e = move-exception;
        DeviceLog.exception("Could not find name", e);
        r9 = false;
        goto L12
    L27:
        return false;
    }

    public static void setActivity(Activity r3) {
        _activity = new WeakReference(r3);
    }

    public static void setApplication(Application r3) {
        _application = r3;
    }

    public static void setApplicationContext(Context r3) {
        _applicationContext = r3;
    }

    public static void setGameId(String r3) {
        _previousGameId = _gameId;
        _gameId = r3;
    }
}
