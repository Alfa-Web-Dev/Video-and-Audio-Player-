package com.facebook.ads.internal.dynamicloading;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.BuildConfig;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;
import com.facebook.ads.internal.util.common.Preconditions;
import com.facebook.infer.annotation.Nullsafe;
import dalvik.system.DexClassLoader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class DynamicLoaderFactory {
    private static final String AUDIENCE_NETWORK_CODE_PATH = "audience_network";
    public static final String AUDIENCE_NETWORK_DEX_FOLDER_NAME = "audience_network";
    private static final String CODE_CACHE_DIR = "code_cache";
    static final String DEX_LOADING_ERROR_MESSAGE = "Can't load Audience Network Dex. Please, check that audience_network folder is inside of assets folder.";
    private static final int DEX_LOAD_RETRY_COUNT = 3;
    private static final int DEX_LOAD_RETRY_DELAY_MS = 200;
    private static final String DYNAMIC_LOADING_BUILD_TYPE = "releaseDL";
    public static final boolean LOAD_FROM_ASSETS = false;
    private static final String OPTIMIZED_DEX_PATH = "optimized";

    @VisibleForTesting
    public static final AtomicReference<DynamicLoader> sDynamicLoader = null;
    private static boolean sFallbackMode;
    private static final AtomicBoolean sInitializing = null;

    public interface RemoteClassLoaderFactory {
        @Nullable
        ClassLoader create(Context r3);
    }

    static {
        LOAD_FROM_ASSETS = DYNAMIC_LOADING_BUILD_TYPE.equals(BuildConfig.BUILD_TYPE);
        sDynamicLoader = new AtomicReference();
        sInitializing = new AtomicBoolean();
    }

    public DynamicLoaderFactory() {
    }

    static /* synthetic */ DynamicLoader access$000(Context r3, boolean r4) throws Exception {
        return doMakeLoader(r3, r4);
    }

    static /* synthetic */ String access$100(Throwable r3) {
        return createErrorMessage(r3);
    }

    static /* synthetic */ void access$200(Context r3, DynamicLoader r4, Throwable r5, boolean r6, MultithreadedBundleWrapper r7, AudienceNetworkAds.InitListener r8) {
        doCallInitialize(r3, r4, r5, r6, r7, r8);
    }

    static /* synthetic */ AtomicBoolean access$300() {
        return sInitializing;
    }

    static /* synthetic */ AudienceNetworkAds.InitResult access$400(Throwable r3) {
        return createErrorInitResult(r3);
    }

    private static AudienceNetworkAds.InitResult createErrorInitResult(final Throwable r3) {
        return new AnonymousClass3(r3);
    }

    private static String createErrorMessage(Throwable r3) {
        return "Can't load Audience Network Dex. Please, check that audience_network folder is inside of assets folder.\n" + stackTraceToString(r3);
    }

    @SuppressLint({"CatchGeneralException"})
    @TargetApi(27)
    private static ClassLoader createInMemoryClassLoader(Context r9) throws IOException {
        String[] r3 = r9.getAssets().list("audience_network");
        if (r3 != null) goto L5;
    L16:
        Log.e(AudienceNetworkAds.TAG, "Failed to find assets in audience_network");
        throw new RuntimeException("Failed to find assets in audience_network");
    L5:
        if (r3.length == 0) goto L16;
        ByteBuffer[] r4 = new ByteBuffer[r3.length];
        int r5 = 0;
    L8:
        if (r5 >= r3.length) goto L14;
        String r6 = r3[r5];
        InputStream r7 = r9.getAssets().open("audience_network" + File.separator + r6);
        ByteArrayOutputStream r8 = new ByteArrayOutputStream();
        byte[] r10 = new byte[1024];
    L10:
        int r11 = r7.read(r10);
        if (r11 <= 0) goto L13;
        r8.write(r10, 0, r11);
        goto L10
    L13:
        r7.close();
        r8.flush();
        r8.close();
        r4[r5] = ByteBuffer.wrap(r8.toByteArray());
        r5 = r5 + 1;
        goto L8
    L14:
        b.a();
        return a.a(r4, DynamicLoaderFactory.class.getClassLoader());
    }

    private static void doCallInitialize(Context r3, @Nullable DynamicLoader r4, @Nullable final Throwable r5, boolean r6, @Nullable MultithreadedBundleWrapper r7, @Nullable final AudienceNetworkAds.InitListener r8) {
        if (r5 == null) goto L8;
        if (r8 == null) goto L6;
        new Handler(Looper.getMainLooper()).postDelayed(new AnonymousClass2(r8, r5), 100);
        return;
    L6:
        Log.e(AudienceNetworkAds.TAG, DEX_LOADING_ERROR_MESSAGE, r5);
        return;
    L8:
        if (r4 == null) goto L14;
        if (r6 == false) goto L12;
        r4.createAudienceNetworkAdsApi().onContentProviderCreated(r3);
        return;
    L12:
        r4.createAudienceNetworkAdsApi().initialize(r3, r7, r8);
        return;
    }

    private static DynamicLoader doMakeLoader(Context r7, boolean r8) throws Exception {
        AtomicReference<DynamicLoader> r3 = sDynamicLoader;
        DynamicLoader r4 = r3.get();
        if (r4 == null) goto L5;
    L11:
        return r4;
    L5:
        if (LOAD_FROM_ASSETS == true) goto L7;
        r4 = (DynamicLoader) Class.forName("com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl").newInstance();
    L8:
        if (r8 == false) goto L10;
        r4.maybeInitInternally(r7);
    L10:
        r3.set(r4);
        goto L11
    L7:
        long r5 = System.currentTimeMillis();
        r4 = (DynamicLoader) makeAdsSdkClassLoader(r7.getApplicationContext()).loadClass("com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl").newInstance();
        Log.d(AudienceNetworkAds.TAG, "SDK dex loading time: " + (System.currentTimeMillis() - r5));
        goto L8
    }

    @Nullable
    @SuppressLint({"PrivateApi", "CatchGeneralException"})
    private static Context getApplicationContextViaReflection() {
        return (Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
    L5:
        th = move-exception;
        Log.e(AudienceNetworkAds.TAG, "Failed to fetch Context from  ActivityThread. Audience Network SDK won't work unless you call AudienceNetworkAds.buildInitSettings().withListener(InitListener).initialize().", th);
        return null;
    }

    private static File getCacheCodeDirLegacy(Context r3, File r4) throws IOException {
        File r5 = new File(r4, CODE_CACHE_DIR);
        mkdirChecked(r5);     // Catch: IOException -> L5
        return r5;
    L5:
        File r6 = r3.getDir(CODE_CACHE_DIR, 0);
        mkdirChecked(r6);
        return r6;
    }

    private static File getCodeCacheDir(Context r3, File r4) throws IOException {
        return r3.getCodeCacheDir();
    }

    @Nullable
    public static DynamicLoader getDynamicLoader() {
        return sDynamicLoader.get();
    }

    public static void initialize(final Context r3, @Nullable final MultithreadedBundleWrapper r4, @Nullable final AudienceNetworkAds.InitListener r5, final boolean r6) {
        if (r6 == false) goto L4;
    L7:
        new Thread(new AnonymousClass1(r3, r6, r4, r5)).start();
        return;
    L4:
        if (sInitializing.getAndSet(true) == false) goto L7;
    }

    public static synchronized boolean isFallbackMode() {
        monitor-enter(DynamicLoaderFactory.class);
        boolean r3 = sFallbackMode;     // Catch: Throwable -> L7
        monitor-exit(DynamicLoaderFactory.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    private static ClassLoader makeAdsSdkClassLoader(Context r3) throws Exception {
        if (Build.VERSION.SDK_INT < 30) goto L7;
        return createInMemoryClassLoader(r3);
    L7:
        return makeLegacyAdsSdkClassLoader(r3);
    }

    private static DexClassLoader makeLegacyAdsSdkClassLoader(Context r10) throws Exception {
        String r3 = r10.getFilesDir().getPath();
        String[] r4 = r10.getAssets().list("audience_network");
        if (r4 != null) goto L5;
    L16:
        Log.e(AudienceNetworkAds.TAG, "Failed to find assets in audience_network");
        throw new RuntimeException("Failed to find assets in audience_network");
    L5:
        if (r4.length == 0) goto L16;
        String[] r5 = new String[r4.length];
        int r6 = 0;
    L8:
        if (r6 >= r4.length) goto L15;
        String r7 = r4[r6];
        StringBuilder r8 = new StringBuilder();
        r8.append(r3);
        String r9 = File.separator;
        r8.append(r9);
        r8.append(r7);
        r5[r6] = r8.toString();
        InputStream r11 = r10.getAssets().open("audience_network" + r9 + r7);
        FileOutputStream r12 = new FileOutputStream(r5[r6]);
        byte[] r13 = new byte[1024];
    L10:
        int r14 = r11.read(r13);
        if (r14 <= 0) goto L13;
        r12.write(r13, 0, r14);
        goto L10
    L13:
        r11.close();
        r12.flush();
        r12.close();
        r6 = r6 + 1;
        goto L8
    L15:
        return new DexClassLoader(com.bytedance.sdk.openadsdk.core.model.a.a(File.pathSeparator, r5), r10.getDir(OPTIMIZED_DEX_PATH, 0).getPath(), null, DynamicLoaderFactory.class.getClassLoader());
    }

    public static synchronized DynamicLoader makeLoader(Context r3) {
        monitor-enter(DynamicLoaderFactory.class);
        DynamicLoader r4 = makeLoader(r3, true);     // Catch: Throwable -> L8
        monitor-exit(DynamicLoaderFactory.class);
        return r4;
    L8:
        th = move-exception;
        throw th;
    }

    @SuppressLint({"CatchGeneralException"})
    public static synchronized DynamicLoader makeLoaderUnsafe() {
        monitor-enter(DynamicLoaderFactory.class);
        AtomicReference<DynamicLoader> r3 = sDynamicLoader;     // Catch: Throwable -> L11
        if (r3.get() != null) goto L15;
        Context r4 = getApplicationContextViaReflection();     // Catch: Throwable -> L11
        if (r4 == null) goto L14;
        DynamicLoader r5 = makeLoader(r4, true);     // Catch: Throwable -> L11
        monitor-exit(DynamicLoaderFactory.class);
        return r5;
    L14:
        throw new RuntimeException("You must call AudienceNetworkAds.buildInitSettings(Context).initialize() before you can use Audience Network SDK.");     // Catch: Throwable -> L11
    L15:
        DynamicLoader r6 = r3.get();     // Catch: Throwable -> L11
        monitor-exit(DynamicLoaderFactory.class);
        return r6;
    L11:
        th = move-exception;
        throw th;
    }

    private static void mkdirChecked(File r4) throws IOException {
        r4.mkdir();
        if (r4.isDirectory() == true) goto L10;
        File r3 = r4.getParentFile();
        if (r3 != null) goto L7;
        String r5 = "Failed to create dir " + r4.getPath() + ". Parent file is null.";
    L8:
        Log.e(AudienceNetworkAds.TAG, r5);
        throw new IOException("Failed to create directory " + r4.getPath() + ", detailed message: " + r5);
    L7:
        r5 = "Failed to create dir " + r4.getPath() + ". parent file is a dir " + r3.isDirectory() + ", a file " + r3.isFile() + ", exists " + r3.exists() + ", readable " + r3.canRead() + ", writable " + r3.canWrite();
        goto L8
    }

    public static synchronized void setFallbackMode(boolean r3) {
        monitor-enter(DynamicLoaderFactory.class);
        if (r3 == false) goto L8;
        sDynamicLoader.set(DynamicLoaderFallback.makeFallbackLoader());     // Catch: Throwable -> L6
        sFallbackMode = true;     // Catch: Throwable -> L6
    L9:
        monitor-exit(DynamicLoaderFactory.class);
        return;
    L8:
        sDynamicLoader.set(null);     // Catch: Throwable -> L6
        sFallbackMode = false;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    private static String stackTraceToString(Throwable r3) {
        return Log.getStackTraceString(r3);
    }

    @SuppressLint({"CatchGeneralException"})
    public static synchronized DynamicLoader makeLoader(Context r3, boolean r4) {
        monitor-enter(DynamicLoaderFactory.class);
        Preconditions.checkNotNull(r3, "Context can not be null.");     // Catch: Throwable -> L12
        DynamicLoader r5 = doMakeLoader(r3, r4);     // Catch: Throwable -> L8
        monitor-exit(DynamicLoaderFactory.class);
        return r5;
    L8:
        th = move-exception;
        Log.e(AudienceNetworkAds.TAG, DEX_LOADING_ERROR_MESSAGE, th);     // Catch: Throwable -> L12
        DexLoadErrorReporter.reportDexLoadingIssue(r3, createErrorMessage(th), 0.1d);     // Catch: Throwable -> L12
        DynamicLoader r6 = DynamicLoaderFallback.makeFallbackLoader();     // Catch: Throwable -> L12
        sDynamicLoader.set(r6);     // Catch: Throwable -> L12
        sFallbackMode = true;     // Catch: Throwable -> L12
        return r6;
    L12:
        th = move-exception;
        throw th;
    }
}
