package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.wrappers.Wrappers;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdk
public class AndroidUtilsLight {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = -1;

    @Nullable
    private static volatile zza zzc;
    private static final Object zzd = null;

    static {
        zzd = new Object();
    }

    public AndroidUtilsLight() {
    }

    @Nullable
    @KeepForSdk
    @Deprecated
    public static byte[] getPackageCertificateHashBytes(@NonNull Context r3, @NonNull String r4) throws PackageManager.NameNotFoundException {
        PackageInfo r5 = Wrappers.packageManager(r3).getPackageInfo(r4, 64);
        Signature[] r6 = r5.signatures;
        if (r6 != null) goto L5;
        return null;
    L5:
        if (r6.length != 1) goto L13;
        MessageDigest r7 = zza("SHA1");
        if (r7 != null) goto L10;
        return null;
    L10:
        return r7.digest(r5.signatures[0].toByteArray());
    L13:
        return null;
    }

    @Nullable
    public static MessageDigest zza(@NonNull String r3) {
        int r4 = 0;
    L4:
        if (r4 >= 2) goto L10;
        MessageDigest r5 = MessageDigest.getInstance(r3);     // Catch: NoSuchAlgorithmException -> L12
        if (r5 == null) goto L9;
        return r5;
    L9:
        r4 = r4 + 1;
        goto L4
    L10:
        return null;
    }
}
