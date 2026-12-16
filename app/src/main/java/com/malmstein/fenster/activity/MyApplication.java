package com.malmstein.fenster.activity;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.rareprob.core_pulgin.UnityAdsUtilsKt;
import com.rocks.themelibrary.AdLoadedDataHolder;
import com.rocks.themelibrary.AppThemePrefrences;
import com.rocks.themelibrary.PermissionContacts;
import com.rocks.themelibrary.SmallNativeAdManager;
import com.rocks.themelibrary.ThemeAppContextImpl;
import java.io.ObjectInputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class MyApplication extends Application {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static MyApplication f50359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static EqualizerModel f50360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static NativeAd f50361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static NativeAd f50362d;

    public MyApplication() {
    }

    static /* bridge */ /* synthetic */ void a(EqualizerModel r3) {
        f50360b = r3;
    }

    public static EqualizerModel b() {
        if (f50360b != null) goto L6;
        f50360b = new EqualizerModel();
    L6:
        return f50360b;
    }

    public static int[] c() {
        if (f50360b != null) goto L5;
        f50360b = new EqualizerModel();
    L5:
        EqualizerModel r3 = f50360b;
        return new int[]{r3.f50354a, r3.f50355b, r3.f50356c, r3.f50357d, r3.f50358e};
    }

    public static Context d() {
        return f50359a;
    }

    public static EqualizerModel e(Context r3) {
        return (EqualizerModel) new ObjectInputStream(r3.openFileInput("rocks_eqz.ser")).readObject();
    L4:
        return null;
    }

    public static NativeAd f() {
        StringBuilder r3 = new StringBuilder();
        r3.append("[SmallNativeAd] MyApplication.getSmallNativeAd() -> ");
        NativeAd r4 = f50362d;
        if (r4 == null) goto L5;
        String r5 = r4.getHeadline();
    L6:
        r3.append(r5);
        Log.d("SmallNativeAdManager", r3.toString());
        return f50362d;
    L5:
        r5 = "null";
        goto L6
    }

    public static NativeAd g() {
        if (f50361c != null) goto L12;
        ArrayList r3 = AdLoadedDataHolder.h();     // Catch: Throwable -> L13
        if (r3 == null) goto L12;
        if (r3.isEmpty() == true) goto L12;
        if ((r3.get(0) instanceof NativeAd) == false) goto L12;
        f50361c = (NativeAd) r3.get(0);     // Catch: Throwable -> L13
    L12:
        return f50361c;
    }

    public static boolean h(Context r5) {
        if (r5 == null) goto L10;
        boolean r3 = AppThemePrefrences.b(r5, "YOYO_DONE");
        String r4 = AppThemePrefrences.o(r5, "PYO_TOKN");
        int r6 = AppThemePrefrences.g(r5, "PYO_STATE", -1);
        if (TextUtils.isEmpty(r4) == true) goto L10;
        if (r6 != 1) goto L10;
        if (r3 == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static void i() {
        if (f50360b != null) goto L6;
        f50360b = e(f50359a);
        return;
    }

    public static void j() {
        if (f50360b != null) goto L6;
        new AnonymousClass1().execute();
        return;
    }

    public static void k(NativeAd r3) {
        StringBuilder r4 = new StringBuilder();
        r4.append("[SmallNativeAd] MyApplication.setSmallNativeAd() -> ");
        if (r3 == null) goto L5;
        String r5 = r3.getHeadline();
    L6:
        r4.append(r5);
        Log.d("SmallNativeAdManager", r4.toString());
        f50362d = r3;
        return;
    L5:
        r5 = "null";
        goto L6
    }

    public static void l(NativeAd r3) {
        StringBuilder r4 = new StringBuilder();
        r4.append("[UnifiedNativeAd-LARGE] MyApplication.setUnifiedNativeAd() -> ");
        if (r3 == null) goto L5;
        String r5 = r3.getHeadline();
    L6:
        r4.append(r5);
        Log.d("SmallNativeAdManager", r4.toString());
        f50361c = r3;
        if (r3 != null) goto L10;
        f50362d = null;
        SmallNativeAdManager.c();
        return;
    L10:
        return;
    L5:
        r5 = "null";
        goto L6
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        ThemeAppContextImpl.f75108a.b(this);
        UnityAdsUtilsKt.e(this);
        f50359a = this;
        f50361c = null;
        AppThemePrefrences.f74189a = false;
        AppThemePrefrences.f74190b = false;
        PermissionContacts.a(f50359a);     // Catch: Exception -> L5
        return;
    }
}
