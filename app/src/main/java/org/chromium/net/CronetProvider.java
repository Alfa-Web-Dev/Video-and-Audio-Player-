package org.chromium.net;

import ads_mobile_sdk.in4;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.chromium.net.impl.CronetLogger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CronetProvider {

    @VisibleForTesting
    static final int EMBEDDED_CRONET_PROVIDER_SCORE = 5;

    @VisibleForTesting
    static final int FALLBACK_CRONET_PROVIDER_SCORE = 1;
    private static final String GMS_CORE_CRONET_PROVIDER_CLASS = "com.google.android.gms.net.GmsCoreCronetProvider";
    private static final String HTTPENGINE_PROVIDER_CLASS = "org.chromium.net.impl.HttpEngineNativeProvider";
    private static final String JAVA_CRONET_PROVIDER_CLASS = "org.chromium.net.impl.JavaCronetProvider";
    private static final String NATIVE_CRONET_PROVIDER_CLASS = "org.chromium.net.impl.NativeCronetProvider";

    @VisibleForTesting
    static final int NOT_PREFERRED_HTTP_ENGINE_PROVIDER_SCORE = 2;
    private static final String PLAY_SERVICES_CRONET_PROVIDER_CLASS = "com.google.android.gms.net.PlayServicesCronetProvider";

    @VisibleForTesting
    static final int PLAY_SERVICES_CRONET_PROVIDER_SCORE = 3;

    @VisibleForTesting
    static final int PREFERRED_HTTP_ENGINE_PROVIDER_SCORE = 4;

    @VisibleForTesting
    static final String PREFERRED_MINIMUM_HTTPENGINE_VERSION_HTTP_FLAG_NAME = "Cronet_PreferredMinimumHttpEngineVersion";
    public static final String PROVIDER_NAME_APP_PACKAGED = "App-Packaged-Cronet-Provider";
    public static final String PROVIDER_NAME_FALLBACK = "Fallback-Cronet-Provider";
    public static final String PROVIDER_NAME_HTTPENGINE_NATIVE = "HttpEngine-Native-Provider";

    @VisibleForTesting
    static final int RESOURCES_CRONET_PROVIDER_SCORE = 6;
    private static final String RES_KEY_CRONET_IMPL_CLASS = "CronetProviderClassName";
    private static final String TAG = "CronetProvider";
    protected final Context mContext;

    static {
    }

    protected CronetProvider(Context r3) {
        if (r3 == null) goto L7;
        this.mContext = r3;
        return;
    L7:
        throw new IllegalArgumentException("Context must not be null");
    }

    private static boolean addCronetProviderFromResourceFile(Context r8, CronetLogger.CronetSource r9, Set<zzf> r10) {
        int r3 = r8.getResources().getIdentifier(RES_KEY_CRONET_IMPL_CLASS, TypedValues.Custom.S_STRING, r8.getPackageName());
        if (r3 != 0) goto L5;
        return false;
    L5:
        String r4 = r8.getString(r3);
        if (r4 != null) goto L8;
    L23:
        return false;
    L8:
        if (r4.equals(PLAY_SERVICES_CRONET_PROVIDER_CLASS) == true) goto L23;
        if (r4.equals(GMS_CORE_CRONET_PROVIDER_CLASS) == true) goto L23;
        if (r4.equals("org.chromium.net.impl.JavaCronetProvider") == true) goto L23;
        if (r4.equals(NATIVE_CRONET_PROVIDER_CLASS) == true) goto L23;
        if (r4.equals(HTTPENGINE_PROVIDER_CLASS) == true) goto L23;
        if (addCronetProviderImplByClassName(r8, r4, 6, r9, r10, true) == true) goto L24;
        String r11 = "Unable to instantiate Cronet implementation class " + r4 + " that is listed as in the app string resource file under CronetProviderClassName key";
        Log.e("cn_".concat(String.valueOf(TAG)), r11);
        return true;
    L24:
        return true;
    }

    private static boolean addCronetProviderImplByClassName(Context r3, String r4, int r5, CronetLogger.CronetSource r6, Set<zzf> r7, boolean r8) {
        Constructor r9 = r3.getClassLoader().loadClass(r4).asSubclass(CronetProvider.class).getConstructor(new Class[]{Context.class});     // Catch: ClassNotFoundException -> L6 IllegalAccessException -> L8 NoSuchMethodException -> L10 InvocationTargetException -> L12 InstantiationException -> L14
        zzf r10 = new zzf();     // Catch: ClassNotFoundException -> L6 IllegalAccessException -> L8 NoSuchMethodException -> L10 InvocationTargetException -> L12 InstantiationException -> L14
        r10.f98658a = (CronetProvider) r9.newInstance(new Object[]{r3});     // Catch: ClassNotFoundException -> L6 IllegalAccessException -> L8 NoSuchMethodException -> L10 InvocationTargetException -> L12 InstantiationException -> L14
        r10.f98659b = r5;     // Catch: ClassNotFoundException -> L6 IllegalAccessException -> L8 NoSuchMethodException -> L10 InvocationTargetException -> L12 InstantiationException -> L14
        r10.f98660c = r6;     // Catch: ClassNotFoundException -> L6 IllegalAccessException -> L8 NoSuchMethodException -> L10 InvocationTargetException -> L12 InstantiationException -> L14
        r7.add(r10);     // Catch: ClassNotFoundException -> L6 IllegalAccessException -> L8 NoSuchMethodException -> L10 InvocationTargetException -> L12 InstantiationException -> L14
        return true;
    L6:
        e = move-exception;
        logReflectiveOperationException(r4, r8, e);
        return false;
    L8:
        e = move-exception;
        logReflectiveOperationException(r4, r8, e);
        return false;
    L14:
        e = move-exception;
        logReflectiveOperationException(r4, r8, e);
        return false;
    L10:
        e = move-exception;
        logReflectiveOperationException(r4, r8, e);
        return false;
    L12:
        e = move-exception;
        logReflectiveOperationException(r4, r8, e);
        return false;
    }

    private static int calculateHttpEngineNativeProviderScore(Context r3) {
        return calculateHttpEngineNativeProviderScoreInternal(r3, null);
    }

    @VisibleForTesting
    static int calculateHttpEngineNativeProviderScoreInternal(Context r3, String r4) {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        return Integer.MIN_VALUE;
    L5:
        if (in4.a(31) < 7) goto L21;
        org.chromium.net.internal.zzac r5 = (org.chromium.net.internal.zzac) zzi.a(r3).a().get(PREFERRED_MINIMUM_HTTPENGINE_VERSION_HTTP_FLAG_NAME);
        if (r5 != null) goto L10;
        String r6 = "133.0.6876.3";
    L11:
        if (r4 != null) goto L14;
        r4 = e.a();
    L14:
        if (compareVersions(r4, r6) < 0) goto L17;
        return 4;
    L17:
        return 2;
    L10:
        r6 = r5.d();
        goto L11
    L21:
        return Integer.MIN_VALUE;
    }

    @VisibleForTesting
    static int compareVersions(String r4, String r5) {
        if (r4 == null) goto L22;
        if (r5 == null) goto L22;
        String[] r3 = r4.split("\\.");
        String[] r6 = r5.split("\\.");
        if (r3.length != r6.length) goto L20;
        int r7 = 0;
    L8:
        if (r7 >= r3.length) goto L18;
        int r8 = Integer.parseInt(r3[r7]);     // Catch: NumberFormatException -> L13
        int r9 = Integer.parseInt(r6[r7]);     // Catch: NumberFormatException -> L13
        if (r8 != r9) goto L11;
        r7 = r7 + 1;
        goto L8
    L11:
        return Integer.compare(r8, r9);
    L13:
        e = move-exception;
        throw new IllegalArgumentException("Unable to convert version segments into integers: " + r3[r7] + " & " + r6[r7], e);
    L18:
        return 0;
    L20:
        throw new IllegalArgumentException("Version strings must have an equal number of segments for comparison: " + r4 + " vs " + r5);
    L22:
        throw new IllegalArgumentException("The input values cannot be null");
    }

    static List<zzf> getAllProviderInfos(Context r6) {
        LinkedHashSet r4 = new LinkedHashSet();
        addCronetProviderFromResourceFile(r6, CronetLogger.CronetSource.f97814b, r4);
        CronetLogger.CronetSource r3 = CronetLogger.CronetSource.f97816d;
        addCronetProviderImplByClassName(r6, PLAY_SERVICES_CRONET_PROVIDER_CLASS, 3, r3, r4, false);
        addCronetProviderImplByClassName(r6, GMS_CORE_CRONET_PROVIDER_CLASS, 3, r3, r4, false);
        addCronetProviderImplByClassName(r6, NATIVE_CRONET_PROVIDER_CLASS, 5, CronetLogger.CronetSource.f97815c, r4, false);
        addCronetProviderImplByClassName(r6, HTTPENGINE_PROVIDER_CLASS, calculateHttpEngineNativeProviderScore(r6), CronetLogger.CronetSource.f97818f, r4, false);
        addCronetProviderImplByClassName(r6, "org.chromium.net.impl.JavaCronetProvider", 1, CronetLogger.CronetSource.f97817e, r4, false);
        return Collections.unmodifiableList(new ArrayList(r4));
    }

    public static List<CronetProvider> getAllProviders(Context r3) {
        ArrayList r4 = new ArrayList();
        Iterator<zzf> r5 = getAllProviderInfos(r3).iterator();
    L4:
        if (r5.hasNext() == false) goto L7;
        r4.add(r5.next().f98658a);
        goto L4
    L7:
        return Collections.unmodifiableList(r4);
    }

    private static void logReflectiveOperationException(String r3, boolean r4, Exception r5) {
        if (r4 == false) goto L5;
        String r6 = String.valueOf(r3);
        Log.e("cn_".concat(String.valueOf(TAG)), "Unable to load provider class: ".concat(r6), r5);
        return;
    L5:
        String r7 = TAG;
        if (Log.isLoggable(r7, 3) == false) goto L9;
        org.chromium.base.zzn.a(r7, "Tried to load %s provider class but it wasn't included in the app classpath", new Object[]{r3});
        return;
    }

    public abstract CronetEngine.Builder createBuilder();

    public abstract String getName();

    public abstract String getVersion();

    public abstract boolean isEnabled();

    public String toString() {
        return "[class=" + getClass().getName() + ", name=" + getName() + ", version=" + getVersion() + ", enabled=" + isEnabled() + ']';
    }
}
