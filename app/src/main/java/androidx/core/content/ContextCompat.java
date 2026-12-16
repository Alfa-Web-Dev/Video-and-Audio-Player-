package androidx.core.content;

import android.accounts.AccountManager;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.app.DownloadManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.SearchManager;
import android.app.UiModeManager;
import android.app.WallpaperManager;
import android.app.admin.DevicePolicyManager;
import android.app.job.JobScheduler;
import android.app.usage.UsageStatsManager;
import android.appwidget.AppWidgetManager;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.RestrictionsManager;
import android.content.pm.LauncherApps;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.hardware.ConsumerIrManager;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraManager;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.hardware.usb.UsbManager;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.media.projection.MediaProjectionManager;
import android.media.session.MediaSessionManager;
import android.media.tv.TvInputManager;
import android.net.ConnectivityManager;
import android.net.nsd.NsdManager;
import android.net.wifi.WifiManager;
import android.net.wifi.p2p.WifiP2pManager;
import android.nfc.NfcManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.DropBoxManager;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Process;
import android.os.UserManager;
import android.os.Vibrator;
import android.os.storage.StorageManager;
import android.print.PrintManager;
import android.telecom.TelecomManager;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import android.view.inputmethod.InputMethodManager;
import android.view.textservice.TextServicesManager;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.ReplaceWith;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.app.LocaleManagerCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.os.ConfigurationCompat;
import androidx.core.os.ExecutorCompat;
import androidx.core.os.LocaleListCompat;
import androidx.core.util.ObjectsCompat;
import com.facebook.internal.ServerProtocol;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class ContextCompat {
    private static final String DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION_SUFFIX = ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
    public static final int RECEIVER_EXPORTED = 2;
    public static final int RECEIVER_NOT_EXPORTED = 4;
    public static final int RECEIVER_VISIBLE_TO_INSTANT_APPS = 1;
    private static final String TAG = "ContextCompat";
    private static final Object sSync = null;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static File getCodeCacheDir(Context r3) {
            return r3.getCodeCacheDir();
        }

        static Drawable getDrawable(Context r3, int r4) {
            return r3.getDrawable(r4);
        }

        static File getNoBackupFilesDir(Context r3) {
            return r3.getNoBackupFilesDir();
        }
    }

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        static int getColor(Context r3, int r4) {
            return r3.getColor(r4);
        }

        static <T> T getSystemService(Context r3, Class<T> r4) {
            return (T) r3.getSystemService(r4);
        }

        static String getSystemServiceName(Context r3, Class<?> r4) {
            return r3.getSystemServiceName(r4);
        }
    }

    @RequiresApi(24)
    static class Api24Impl {
        private Api24Impl() {
        }

        static Context createDeviceProtectedStorageContext(Context r3) {
            return r3.createDeviceProtectedStorageContext();
        }

        static File getDataDir(Context r3) {
            return r3.getDataDir();
        }

        static boolean isDeviceProtectedStorage(Context r3) {
            return r3.isDeviceProtectedStorage();
        }
    }

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        static Intent registerReceiver(Context r6, @Nullable BroadcastReceiver r7, IntentFilter r8, String r9, Handler r10, int r11) {
            if ((r11 & 4) == 0) goto L8;
            if (r9 != null) goto L8;
            return r6.registerReceiver(r7, r8, ContextCompat.obtainAndCheckReceiverPermission(r6), r10);
        L8:
            return r6.registerReceiver(r7, r8, r9, r10, r11 & 1);
        }

        static ComponentName startForegroundService(Context r3, Intent r4) {
            return r3.startForegroundService(r4);
        }
    }

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static Executor getMainExecutor(Context r3) {
            return r3.getMainExecutor();
        }
    }

    @RequiresApi(30)
    static class Api30Impl {
        private Api30Impl() {
        }

        @NonNull
        static Context createAttributionContext(@NonNull Context r3, @Nullable String r4) {
            return r3.createAttributionContext(r4);
        }

        static String getAttributionTag(Context r3) {
            return r3.getAttributionTag();
        }

        static Display getDisplayOrDefault(Context r3) {
            return r3.getDisplay();
        L4:
            Log.w(ContextCompat.TAG, "The context:" + r3 + " is not associated with any display. Return a fallback display instead.");
            return ((DisplayManager) r3.getSystemService(DisplayManager.class)).getDisplay(0);
        }
    }

    @RequiresApi(33)
    static class Api33Impl {
        private Api33Impl() {
        }

        static Intent registerReceiver(Context r3, @Nullable BroadcastReceiver r4, IntentFilter r5, String r6, Handler r7, int r8) {
            return r3.registerReceiver(r4, r5, r6, r7, r8);
        }
    }

    private static final class LegacyServiceMapHolder {
        static final HashMap<Class<?>, String> SERVICES = null;

        static {
            HashMap<Class<?>, String> r3 = new HashMap();
            SERVICES = r3;
            r3.put(SubscriptionManager.class, "telephony_subscription_service");
            r3.put(UsageStatsManager.class, "usagestats");
            r3.put(AppWidgetManager.class, "appwidget");
            r3.put(BatteryManager.class, "batterymanager");
            r3.put(CameraManager.class, "camera");
            r3.put(JobScheduler.class, "jobscheduler");
            r3.put(LauncherApps.class, "launcherapps");
            r3.put(MediaProjectionManager.class, "media_projection");
            r3.put(MediaSessionManager.class, "media_session");
            r3.put(RestrictionsManager.class, "restrictions");
            r3.put(TelecomManager.class, "telecom");
            r3.put(TvInputManager.class, "tv_input");
            r3.put(AppOpsManager.class, "appops");
            r3.put(CaptioningManager.class, "captioning");
            r3.put(ConsumerIrManager.class, "consumer_ir");
            r3.put(PrintManager.class, "print");
            r3.put(BluetoothManager.class, "bluetooth");
            r3.put(DisplayManager.class, ServerProtocol.DIALOG_PARAM_DISPLAY);
            r3.put(UserManager.class, "user");
            r3.put(InputManager.class, "input");
            r3.put(MediaRouter.class, "media_router");
            r3.put(NsdManager.class, "servicediscovery");
            r3.put(AccessibilityManager.class, "accessibility");
            r3.put(AccountManager.class, "account");
            r3.put(ActivityManager.class, "activity");
            r3.put(AlarmManager.class, NotificationCompat.CATEGORY_ALARM);
            r3.put(AudioManager.class, "audio");
            r3.put(ClipboardManager.class, "clipboard");
            r3.put(ConnectivityManager.class, "connectivity");
            r3.put(DevicePolicyManager.class, "device_policy");
            r3.put(DownloadManager.class, "download");
            r3.put(DropBoxManager.class, "dropbox");
            r3.put(InputMethodManager.class, "input_method");
            r3.put(KeyguardManager.class, "keyguard");
            r3.put(LayoutInflater.class, "layout_inflater");
            r3.put(LocationManager.class, "location");
            r3.put(NfcManager.class, "nfc");
            r3.put(NotificationManager.class, "notification");
            r3.put(PowerManager.class, "power");
            r3.put(SearchManager.class, "search");
            r3.put(SensorManager.class, "sensor");
            r3.put(StorageManager.class, "storage");
            r3.put(TelephonyManager.class, "phone");
            r3.put(TextServicesManager.class, "textservices");
            r3.put(UiModeManager.class, "uimode");
            r3.put(UsbManager.class, "usb");
            r3.put(Vibrator.class, "vibrator");
            r3.put(WallpaperManager.class, "wallpaper");
            r3.put(WifiP2pManager.class, "wifip2p");
            r3.put(WifiManager.class, "wifi");
            r3.put(WindowManager.class, "window");
        }

        private LegacyServiceMapHolder() {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface RegisterReceiverFlags {
    }

    static {
        sSync = new Object();
    }

    protected ContextCompat() {
    }

    public static int checkSelfPermission(@NonNull Context r3, @NonNull String r4) {
        ObjectsCompat.requireNonNull(r4, "permission must be non-null");
        if (Build.VERSION.SDK_INT >= 33) goto L13;
        if (TextUtils.equals("android.permission.POST_NOTIFICATIONS", r4) == false) goto L13;
        if (NotificationManagerCompat.from(r3).areNotificationsEnabled() == false) goto L10;
        return 0;
    L10:
        return -1;
    L13:
        return r3.checkPermission(r4, Process.myPid(), Process.myUid());
    }

    @NonNull
    public static Context createAttributionContext(@NonNull Context r3, @Nullable String r4) {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        return r3;
    L5:
        return Api30Impl.createAttributionContext(r3, r4);
    }

    @Nullable
    public static Context createDeviceProtectedStorageContext(@NonNull Context r3) {
        return Api24Impl.createDeviceProtectedStorageContext(r3);
    }

    private static File createFilesDir(File r4) {
        Object r3 = sSync;
        monitor-enter(r3);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (r4.exists() == false) goto L7;
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r4;
    L7:
        if (r4.mkdirs() == false) goto L12;
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r4;
    L12:
        Log.w(TAG, "Unable to create files subdir " + r4.getPath());     // Catch: Throwable -> L10
        goto L13
    }

    @Nullable
    public static String getAttributionTag(@NonNull Context r3) {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        return null;
    L5:
        return Api30Impl.getAttributionTag(r3);
    }

    @NonNull
    public static File getCodeCacheDir(@NonNull Context r3) {
        return Api21Impl.getCodeCacheDir(r3);
    }

    @ColorInt
    public static int getColor(@NonNull Context r3, @ColorRes int r4) {
        return Api23Impl.getColor(r3, r4);
    }

    @Nullable
    public static ColorStateList getColorStateList(@NonNull Context r3, @ColorRes int r4) {
        return ResourcesCompat.getColorStateList(r3.getResources(), r4, r3.getTheme());
    }

    @NonNull
    public static Context getContextForLanguage(@NonNull Context r3) {
        LocaleListCompat r4 = LocaleManagerCompat.getApplicationLocales(r3);
        if (Build.VERSION.SDK_INT <= 32) goto L5;
        return r3;
    L5:
        if (r4.isEmpty() == true) goto L9;
        Configuration r5 = new Configuration(r3.getResources().getConfiguration());
        ConfigurationCompat.setLocales(r5, r4);
        return r3.createConfigurationContext(r5);
    L9:
        return r3;
    }

    @Nullable
    public static File getDataDir(@NonNull Context r3) {
        return Api24Impl.getDataDir(r3);
    }

    @NonNull
    public static Display getDisplayOrDefault(@NonNull Context r3) {
        if (Build.VERSION.SDK_INT < 30) goto L7;
        return Api30Impl.getDisplayOrDefault(r3);
    L7:
        return ((WindowManager) r3.getSystemService("window")).getDefaultDisplay();
    }

    @Nullable
    public static Drawable getDrawable(@NonNull Context r3, @DrawableRes int r4) {
        return Api21Impl.getDrawable(r3, r4);
    }

    @NonNull
    @ReplaceWith(expression = "context.getExternalCacheDirs()")
    @Deprecated
    public static File[] getExternalCacheDirs(@NonNull Context r3) {
        return r3.getExternalCacheDirs();
    }

    @NonNull
    @ReplaceWith(expression = "context.getExternalFilesDirs(type)")
    @Deprecated
    public static File[] getExternalFilesDirs(@NonNull Context r3, @Nullable String r4) {
        return r3.getExternalFilesDirs(r4);
    }

    @NonNull
    public static Executor getMainExecutor(@NonNull Context r3) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return Api28Impl.getMainExecutor(r3);
    L7:
        return ExecutorCompat.create(new Handler(r3.getMainLooper()));
    }

    @Nullable
    public static File getNoBackupFilesDir(@NonNull Context r3) {
        return Api21Impl.getNoBackupFilesDir(r3);
    }

    @NonNull
    @ReplaceWith(expression = "context.getObbDirs()")
    @Deprecated
    public static File[] getObbDirs(@NonNull Context r3) {
        return r3.getObbDirs();
    }

    @NonNull
    public static String getString(@NonNull Context r3, int r4) {
        return getContextForLanguage(r3).getString(r4);
    }

    @Nullable
    public static <T> T getSystemService(@NonNull Context r3, @NonNull Class<T> r4) {
        return (T) Api23Impl.getSystemService(r3, r4);
    }

    @Nullable
    public static String getSystemServiceName(@NonNull Context r3, @NonNull Class<?> r4) {
        return Api23Impl.getSystemServiceName(r3, r4);
    }

    public static boolean isDeviceProtectedStorage(@NonNull Context r3) {
        return Api24Impl.isDeviceProtectedStorage(r3);
    }

    static String obtainAndCheckReceiverPermission(Context r3) {
        String r4 = r3.getPackageName() + DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION_SUFFIX;
        if (PermissionChecker.checkSelfPermission(r3, r4) != 0) goto L6;
        return r4;
    L6:
        throw new RuntimeException("Permission " + r4 + " is required by your application to receive broadcasts, please add it to your manifest");
    }

    @Nullable
    public static Intent registerReceiver(@NonNull Context r6, @Nullable BroadcastReceiver r7, @NonNull IntentFilter r8, int r9) {
        return registerReceiver(r6, r7, r8, null, null, r9);
    }

    public static boolean startActivities(@NonNull Context r3, @NonNull Intent[] r4) {
        return startActivities(r3, r4, null);
    }

    @ReplaceWith(expression = "context.startActivity(intent, options)")
    @Deprecated
    public static void startActivity(@NonNull Context r3, @NonNull Intent r4, @Nullable Bundle r5) {
        r3.startActivity(r4, r5);
    }

    public static void startForegroundService(@NonNull Context r3, @NonNull Intent r4) {
        if (Build.VERSION.SDK_INT < 26) goto L6;
        Api26Impl.startForegroundService(r3, r4);
        return;
    L6:
        r3.startService(r4);
    }

    @Nullable
    public static Intent registerReceiver(@NonNull Context r6, @Nullable BroadcastReceiver r7, @NonNull IntentFilter r8, @Nullable String r9, @Nullable Handler r10, int r11) {
        int r3 = r11 & 1;
        if (r3 != 0) goto L5;
    L9:
        if (r3 == 0) goto L11;
        r11 = r11 | 2;
    L11:
        int r5 = r11;
        int r12 = r5 & 2;
        if (r12 == 0) goto L14;
    L18:
        if (r12 != 0) goto L20;
    L24:
        int r13 = Build.VERSION.SDK_INT;
        if (r13 < 33) goto L29;
        return Api33Impl.registerReceiver(r6, r7, r8, r9, r10, r5);
    L29:
        if (r13 < 26) goto L33;
        return Api26Impl.registerReceiver(r6, r7, r8, r9, r10, r5);
    L33:
        if ((r5 & 4) == 0) goto L38;
        if (r9 != null) goto L38;
        return r6.registerReceiver(r7, r8, obtainAndCheckReceiverPermission(r6), r10);
    L38:
        return r6.registerReceiver(r7, r8, r9, r10);
    L20:
        if ((r5 & 4) == 0) goto L24;
        throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
    L14:
        if ((r5 & 4) != 0) goto L18;
        throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
    L5:
        if ((r11 & 4) == 0) goto L9;
        throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
    }

    public static boolean startActivities(@NonNull Context r3, @NonNull Intent[] r4, @Nullable Bundle r5) {
        r3.startActivities(r4, r5);
        return true;
    }
}
