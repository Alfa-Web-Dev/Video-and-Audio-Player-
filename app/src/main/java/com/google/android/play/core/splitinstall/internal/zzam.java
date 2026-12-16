package com.google.android.play.core.splitinstall.internal;

import ads_mobile_sdk.km4;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzam {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.splitcompat.zze f34716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzah f34717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f34718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zzal f34719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PackageInfo f34720e;

    public zzam(Context r3, com.google.android.play.core.splitcompat.zze r4, zzah r5) {
        zzal r6 = new zzal(new com.google.android.play.core.splitcompat.zza(r4));
        this.f34716a = r4;
        this.f34717b = r5;
        this.f34718c = r3;
        this.f34719d = r6;
    }

    private final PackageInfo d() {
        if (this.f34720e != null) goto L9;
        this.f34720e = this.f34718c.getPackageManager().getPackageInfo(this.f34718c.getPackageName(), 64);     // Catch: PackageManager.NameNotFoundException -> L6
    L6:
        return null;
    L9:
        return this.f34720e;
    }

    private static X509Certificate e(Signature r3) {
        return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(r3.toByteArray()));
    L4:
        e = move-exception;
        Log.e("SplitCompat", "Cannot decode certificate.", e);
        return null;
    }

    public final boolean a(File[] r7) {
        PackageInfo r3 = d();
        if (Build.VERSION.SDK_INT < 28) goto L5;
        long r4 = km4.a(r3);
    L6:
        AssetManager r5 = (AssetManager) zzbk.c(AssetManager.class);
        int r6 = r7.length;
    L7:
        r6 = r6 - 1;
        if (r6 < 0) goto L13;
        this.f34719d.b(r5, r7[r6]);
        if (r4 == this.f34719d.a()) goto L7;
        return false;
    L13:
        return true;
    L5:
        r4 = r3.versionCode;
        goto L6
    }

    public final boolean b(List r3) {
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        String r5 = ((Intent) r4.next()).getStringExtra("split_id");
        if (this.f34716a.g(r5).exists() == true) goto L4;
        return false;
    L9:
        return true;
    }

    public final boolean c(File[] r13) {
        PackageInfo r3 = d();
        ArrayList r4 = null;
        if (r3 == null) goto L14;
        if (r3.signatures == null) goto L14;
        r4 = new ArrayList();
        Signature[] r5 = r3.signatures;
        int r6 = r5.length;
        int r7 = 0;
    L8:
        if (r7 >= r6) goto L14;
        X509Certificate r8 = e(r5[r7]);
        if (r8 == null) goto L12;
        r4.add(r8);
    L12:
        r7 = r7 + 1;
    L14:
        if (r4 != null) goto L16;
    L53:
        Log.e("SplitCompat", "No app certificates found.");
        return false;
    L16:
        if (r4.isEmpty() == true) goto L53;
        int r9 = r13.length;
    L19:
        r9 = r9 - 1;
        if (r9 < 0) goto L51;
        String r10 = r13[r9].getAbsolutePath();     // Catch: Exception -> L33
        X509Certificate[][] r11 = zzi.a(r10);     // Catch: Exception -> L45
        if (r11 == null) goto L44;
        if (r11.length == 0) goto L44;
        if (r11[0].length == 0) goto L44;
        if (r4.isEmpty() == true) goto L32;
        Iterator r12 = r4.iterator();     // Catch: Exception -> L33
    L37:
        if (r12.hasNext() == false) goto L19;
        X509Certificate r14 = (X509Certificate) r12.next();     // Catch: Exception -> L33
        int r15 = r11.length;     // Catch: Exception -> L33
        int r16 = 0;
    L39:
        if (r16 >= r15) goto L43;
        if (r11[r16][0].equals(r14) == true) goto L37;
        r16 = r16 + 1;     // Catch: Exception -> L33
        goto L39
    L43:
        Log.i("SplitCompat", "There's an app certificate that doesn't sign the split.");     // Catch: Exception -> L33
    L47:
        Log.e("SplitCompat", "Split verification failure.");     // Catch: Exception -> L33
        return false;
    L32:
        Log.e("SplitCompat", "No certificates found for app.");     // Catch: Exception -> L33
    L44:
        Log.e("SplitCompat", "Downloaded split " + r10 + " is not signed.");     // Catch: Exception -> L33
        goto L47
    L45:
        e = move-exception;
        Log.e("SplitCompat", "Downloaded split " + r10 + " is not signed.", e);     // Catch: Exception -> L33
    L33:
        e = move-exception;
        Log.e("SplitCompat", "Split verification error.", e);
        return false;
    L51:
        return true;
    }
}
