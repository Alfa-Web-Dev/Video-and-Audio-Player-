package com.google.firebase.crashlytics.internal.common;

import ads_mobile_sdk.km4;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.google.firebase.crashlytics.internal.DevelopmentPlatformProvider;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AppData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f42011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f42013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f42014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f42015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DevelopmentPlatformProvider f42016h;

    public AppData(String r3, String r4, List r5, String r6, String r7, String r8, String r9, DevelopmentPlatformProvider r10) {
        this.f42009a = r3;
        this.f42010b = r4;
        this.f42011c = r5;
        this.f42012d = r6;
        this.f42013e = r7;
        this.f42014f = r8;
        this.f42015g = r9;
        this.f42016h = r10;
    }

    public static AppData a(Context r9, IdManager r10, String r11, String r12, List r13, DevelopmentPlatformProvider r14) {
        String r5 = r9.getPackageName();
        String r4 = r10.g();
        PackageInfo r15 = r9.getPackageManager().getPackageInfo(r5, 0);
        String r6 = b(r15);
        String r16 = r15.versionName;
        if (r16 != null) goto L6;
        r16 = "0.0";
    L6:
        return new AppData(r11, r12, r13, r4, r5, r6, r16, r14);
    }

    private static String b(PackageInfo r3) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return Long.toString(km4.a(r3));
    L7:
        return Integer.toString(r3.versionCode);
    }
}
