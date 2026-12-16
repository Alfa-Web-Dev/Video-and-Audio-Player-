package org.chromium.net;

import android.content.IntentFilter;
import android.os.Build;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.File;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.cert.CertificateFactory;

/* JADX INFO: loaded from: classes7.dex */
final class zzaf {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile zzaf f98651e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CertificateFactory f98652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private KeyStore f98653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f98654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zzae f98655d;

    private zzaf() {
        this.f98652a = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
        X509UtilIA r3 = null;
        KeyStore r4 = KeyStore.getInstance("AndroidCAStore");     // Catch: KeyStoreException -> L13
        this.f98653b = r4;     // Catch: KeyStoreException -> L13
        r4.load(null);     // Catch: IOException -> L12 KeyStoreException -> L13
    L5:
        this.f98654c = new File(System.getenv("ANDROID_ROOT") + "/etc/security/cacerts");     // Catch: KeyStoreException -> L13
    L6:
        zzae r5 = new zzae(r3);
        this.f98655d = r5;
        IntentFilter r6 = new IntentFilter();
        if (Build.VERSION.SDK_INT < 26) goto L9;
        r6.addAction("android.security.action.KEYCHAIN_CHANGED");
        r6.addAction("android.security.action.KEY_ACCESS_CHANGED");
        r6.addAction("android.security.action.TRUST_STORE_CHANGED");
    L10:
        org.chromium.base.zze.c(org.chromium.base.zze.a(), r5, r6);
        return;
    L9:
        r6.addAction("android.security.STORAGE_CHANGED");
        goto L10
    }

    public static zzaf d() {
        if (f98651e != null) goto L16;
        Object r3 = X509Util.m479$$Nest$sfgetsLock();
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f98651e != null) goto L11;
        f98651e = new zzaf();     // Catch: Throwable -> L9
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
    L16:
        return f98651e;
    }

    public final File a() {
        return this.f98654c;
    }

    public final KeyStore b() {
        return this.f98653b;
    }

    public final CertificateFactory c() {
        return this.f98652a;
    }
}
