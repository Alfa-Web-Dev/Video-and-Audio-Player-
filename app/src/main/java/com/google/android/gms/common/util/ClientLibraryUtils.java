package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.wrappers.Wrappers;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class ClientLibraryUtils {
    private ClientLibraryUtils() {
    }

    @KeepForSdk
    public static int getClientVersion(@NonNull Context r3, @NonNull String r4) {
        PackageInfo r5 = getPackageInfo(r3, r4);
        if (r5 == null) goto L11;
        ApplicationInfo r6 = r5.applicationInfo;
        if (r6 == null) goto L11;
        Bundle r7 = r6.metaData;
        if (r7 == null) goto L11;
        return r7.getInt("com.google.android.gms.version", -1);
    L11:
        return -1;
    }

    @Nullable
    @KeepForSdk
    public static PackageInfo getPackageInfo(@NonNull Context r3, @NonNull String r4) {
        return Wrappers.packageManager(r3).getPackageInfo(r4, 128);
    L4:
        return null;
    }

    @KeepForSdk
    public static boolean isPackageSide() {
        return false;
    }
}
