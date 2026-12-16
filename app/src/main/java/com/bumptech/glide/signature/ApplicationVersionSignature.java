package com.bumptech.glide.signature;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.Log;
import com.bumptech.glide.load.Key;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ApplicationVersionSignature {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentMap f25564a = null;

    static {
        f25564a = new ConcurrentHashMap();
    }

    private static PackageInfo a(Context r3) {
        return r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0);
    L4:
        e = move-exception;
        Log.e("AppVersionSignature", "Cannot resolve info for" + r3.getPackageName(), e);
        return null;
    }

    private static String b(PackageInfo r3) {
        if (r3 == null) goto L6;
        return String.valueOf(r3.versionCode);
    L6:
        return UUID.randomUUID().toString();
    }

    public static Key c(Context r3) {
        String r4 = r3.getPackageName();
        ConcurrentMap r5 = f25564a;
        Key r6 = (Key) r5.get(r4);
        if (r6 != null) goto L8;
        Key r7 = d(r3);
        Key r8 = (Key) r5.putIfAbsent(r4, r7);
        if (r8 != null) goto L7;
        return r7;
    L7:
        return r8;
    L8:
        return r6;
    }

    private static Key d(Context r3) {
        return new ObjectKey(b(a(r3)));
    }
}
