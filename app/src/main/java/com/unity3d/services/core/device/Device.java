package com.unity3d.services.core.device;

import ads_mobile_sdk.in4;
import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ConfigurationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import androidx.media3.exoplayer.mediacodec.x;
import androidx.media3.exoplayer.mediacodec.y;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.preferences.AndroidPreferences;
import com.unity3d.services.core.properties.ClientProperties;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class Device {
    private static ConcurrentHashMap<String, Boolean> _reportedWarning;

    /* JADX INFO: renamed from: com.unity3d.services.core.device.Device$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$unity3d$services$core$device$Device$MemoryInfoType = null;

        static {
            int[] r3 = new int[MemoryInfoType.values().length];
            $SwitchMap$com$unity3d$services$core$device$Device$MemoryInfoType = r3;
            r3[MemoryInfoType.TOTAL_MEMORY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            $SwitchMap$com$unity3d$services$core$device$Device$MemoryInfoType[MemoryInfoType.FREE_MEMORY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static final enum MemoryInfoType extends Enum<MemoryInfoType> {
        private static final /* synthetic */ MemoryInfoType[] $VALUES = null;
        public static final MemoryInfoType FREE_MEMORY = null;
        public static final MemoryInfoType TOTAL_MEMORY = null;

        private static /* synthetic */ MemoryInfoType[] $values() {
            return new MemoryInfoType[]{TOTAL_MEMORY, FREE_MEMORY};
        }

        static {
            TOTAL_MEMORY = new MemoryInfoType("TOTAL_MEMORY", 0);
            FREE_MEMORY = new MemoryInfoType("FREE_MEMORY", 1);
            $VALUES = $values();
        }

        private MemoryInfoType(String r3, int r4) {
            super(r3, r4);
        }

        public static MemoryInfoType valueOf(String r3) {
            return (MemoryInfoType) Enum.valueOf(MemoryInfoType.class, r3);
        }

        public static MemoryInfoType[] values() {
            return (MemoryInfoType[]) $VALUES.clone();
        }
    }

    static {
        _reportedWarning = new ConcurrentHashMap();
    }

    public Device() {
    }

    public static String getAdvertisingTrackingId() {
        return AdvertisingId.getAdvertisingTrackingId();
    }

    public static int getApiLevel() {
        return Build.VERSION.SDK_INT;
    }

    public static String getApkDigest() throws Exception {
        String r3 = ClientProperties.getApplicationContext().getPackageCodePath();
        System.nanoTime();
        File r4 = new File(r3);     // Catch: Throwable -> L9
        r4.length();     // Catch: Throwable -> L9
        FileInputStream r5 = new FileInputStream(r4);     // Catch: Throwable -> L9
        String r6 = Utilities.Sha256(r5);     // Catch: Throwable -> L7
        r5.close();     // Catch: IOException -> L14
    L6:
        return r6;
    L7:
        Throwable th = th;
    L11:
        if (r5 != null) goto L22;
    L13:
        throw th;
    L22:
        r5.close();     // Catch: IOException -> L15
    L9:
        th = move-exception;
        th = th;
        r5 = null;
        goto L11
    }

    public static String getAuid() {
        return AndroidPreferences.getString(UnityAdsConstants.Preferences.PREF_NAME_AUID, UnityAdsConstants.Preferences.PREF_KEY_AUID);
    }

    public static float getBatteryLevel() {
        if (ClientProperties.getApplicationContext() == null) goto L8;
        Intent r3 = ClientProperties.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (r3 != null) goto L7;
        return -1.0f;
    L7:
        return r3.getIntExtra("level", -1) / r3.getIntExtra("scale", -1);
    L8:
        return -1.0f;
    }

    public static int getBatteryStatus() {
        if (ClientProperties.getApplicationContext() == null) goto L8;
        Intent r3 = ClientProperties.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (r3 == null) goto L8;
        return r3.getIntExtra("status", -1);
    L8:
        return -1;
    }

    public static String getBoard() {
        return Build.BOARD;
    }

    public static String getBootloader() {
        return Build.BOOTLOADER;
    }

    public static String getBrand() {
        return Build.BRAND;
    }

    public static String getBuildId() {
        return Build.ID;
    }

    public static String getBuildVersionIncremental() {
        return Build.VERSION.INCREMENTAL;
    }

    public static long getCPUCount() {
        return Runtime.getRuntime().availableProcessors();
    }

    public static String getCertificateFingerprint() {
        Signature[] r3 = ClientProperties.getApplicationContext().getPackageManager().getPackageInfo(ClientProperties.getApplicationContext().getPackageName(), 64).signatures;     // Catch: Exception -> L9
        if (r3 != null) goto L6;
    L11:
        return null;
    L6:
        if (r3.length < 1) goto L11;
        X509Certificate r4 = (X509Certificate) CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509).generateCertificate(new ByteArrayInputStream(r3[0].toByteArray()));     // Catch: Exception -> L9
        return Utilities.toHexString(MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).digest(r4.getEncoded()));
    L9:
        e = move-exception;
        DeviceLog.exception("Exception when signing certificate fingerprint", e);
        return null;
    }

    public static String getConnectionType() {
        if (isUsingWifi() == false) goto L7;
        return "wifi";
    L7:
        if (isActiveNetworkConnected() == false) goto L10;
        return "cellular";
    L10:
        return "none";
    }

    public static String getDevice() {
        return Build.DEVICE;
    }

    public static float getDisplayMetricDensity() {
        if (ClientProperties.getApplicationContext() != null) goto L5;
        return -1.0f;
    L5:
        return ClientProperties.getApplicationContext().getResources().getDisplayMetrics().density;
    }

    public static long getElapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    public static int getExtensionVersion() {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        return -1;
    L5:
        return in4.a(30);
    }

    public static String getFingerprint() {
        return Build.FINGERPRINT;
    }

    public static long getFreeMemory() {
        return getMemoryInfo(MemoryInfoType.FREE_MEMORY);
    }

    public static long getFreeSpace(File r4) {
        if (r4 != null) goto L4;
        return -1;
    L4:
        if (r4.exists() == true) goto L6;
        return -1;
    L6:
        return Math.round(r4.getFreeSpace() / 1024);
    }

    public static String getGLVersion() {
        if (ClientProperties.getApplicationContext() == null) goto L10;
        ActivityManager r3 = (ActivityManager) ClientProperties.getApplicationContext().getSystemService("activity");
        if (r3 == null) goto L12;
        ConfigurationInfo r4 = r3.getDeviceConfigurationInfo();
        if (r4 != null) goto L9;
        return null;
    L9:
        return r4.getGlEsVersion();
    L12:
        return null;
    L10:
        return null;
    }

    public static String getHardware() {
        return Build.HARDWARE;
    }

    public static String getHost() {
        return Build.HOST;
    }

    public static String getIdfi() {
        String r3 = AndroidPreferences.getString(UnityAdsConstants.Preferences.PREF_NAME_IDFI, UnityAdsConstants.Preferences.PREF_KEY_IDFI);
        if (r3 != null) goto L6;
        String r4 = getUniqueEventId();
        AndroidPreferences.setString(UnityAdsConstants.Preferences.PREF_NAME_IDFI, UnityAdsConstants.Preferences.PREF_KEY_IDFI, r4);
        return r4;
    L6:
        return r3;
    }

    public static String getManufacturer() {
        return Build.MANUFACTURER;
    }

    private static long getMemoryInfo(MemoryInfoType r6) {
        int r3 = AnonymousClass1.$SwitchMap$com$unity3d$services$core$device$Device$MemoryInfoType[r6.ordinal()];
        int r4 = 1;
        if (r3 == 1) goto L7;
        r4 = 2;
        if (r3 == 2) goto L7;
        r4 = -1;
    L7:
        RandomAccessFile r5 = null;
        String r7 = null;
        RandomAccessFile r8 = new RandomAccessFile(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO, "r");     // Catch: Throwable -> L22 IOException -> L24
        int r9 = 0;
    L10:
        if (r9 >= r4) goto L16;
        r7 = r8.readLine();     // Catch: Throwable -> L12 IOException -> L14
        r9 = r9 + 1;     // Catch: Throwable -> L12 IOException -> L14
    L14:
        IOException e3 = e;
    L26:
        DeviceLog.exception("Error while reading memory info: " + r6, e3);     // Catch: Throwable -> L12
        if (r8 == null) goto L52;
        r8.close();     // Catch: IOException -> L30
        return -1;
    L30:
        e = move-exception;
        DeviceLog.exception("Error closing RandomAccessFile", e);
        return -1;
    L52:
        return -1;
    L12:
        th = th;
        r5 = r8;
    L34:
        if (r5 != null) goto L45;
    L39:
        throw th;
    L45:
        r5.close();     // Catch: IOException -> L37
    L37:
        e = move-exception;
        DeviceLog.exception("Error closing RandomAccessFile", e);
        goto L39
    L16:
        long r10 = getMemoryValueFromString(r7);     // Catch: Throwable -> L12 IOException -> L14
        r8.close();     // Catch: IOException -> L19
        return r10;
    L19:
        e = move-exception;
        DeviceLog.exception("Error closing RandomAccessFile", e);
        return r10;
    L24:
        e = move-exception;
        r8 = null;
        e3 = e;
    L22:
        th = th;
        goto L34
    }

    private static long getMemoryValueFromString(String r3) {
        if (r3 == null) goto L9;
        Matcher r4 = Pattern.compile("(\\d+)").matcher(r3);
        String r5 = "";
    L5:
        if (r4.find() == false) goto L8;
        r5 = r4.group(1);
        goto L5
    L8:
        return Long.parseLong(r5);
    L9:
        return -1;
    }

    public static String getModel() {
        return Build.MODEL;
    }

    public static String getNetworkCountryISO() {
        if (ClientProperties.getApplicationContext() != null) goto L5;
        return "";
    L5:
        return ((TelephonyManager) ClientProperties.getApplicationContext().getSystemService("phone")).getNetworkCountryIso();
    }

    public static boolean getNetworkMetered() {
        if (ClientProperties.getApplicationContext() == null) goto L9;
        ConnectivityManager r3 = (ConnectivityManager) ClientProperties.getApplicationContext().getSystemService("connectivity");
        if (r3 != null) goto L8;
        return false;
    L8:
        return r3.isActiveNetworkMetered();
    L9:
        return false;
    }

    public static String getNetworkOperator() {
        if (ClientProperties.getApplicationContext() != null) goto L5;
        return "";
    L5:
        return ((TelephonyManager) ClientProperties.getApplicationContext().getSystemService("phone")).getNetworkOperator();
    }

    public static String getNetworkOperatorName() {
        if (ClientProperties.getApplicationContext() != null) goto L5;
        return "";
    L5:
        return ((TelephonyManager) ClientProperties.getApplicationContext().getSystemService("phone")).getNetworkOperatorName();
    }

    public static int getNetworkType() {
        if (ClientProperties.getApplicationContext() != null) goto L12;
        return -1;
    L12:
        return ((TelephonyManager) ClientProperties.getApplicationContext().getSystemService("phone")).getNetworkType();
    L8:
        if (_reportedWarning.containsKey("getNetworkType") == true) goto L15;
        DeviceLog.warning("Unity Ads was not able to get current network type due to missing permission");
        _reportedWarning.put("getNetworkType", Boolean.TRUE);
        return -1;
    L15:
        return -1;
    }

    @TargetApi(21)
    private static ArrayList<String> getNewAbiList() {
        ArrayList<String> r3 = new ArrayList();
        r3.addAll(Arrays.asList(Build.SUPPORTED_ABIS));
        return r3;
    }

    private static ArrayList<String> getOldAbiList() {
        ArrayList<String> r3 = new ArrayList();
        r3.add(Build.CPU_ABI);
        r3.add(Build.CPU_ABI2);
        return r3;
    }

    public static String getOpenAdvertisingTrackingId() {
        return OpenAdvertisingId.getOpenAdvertisingTrackingId();
    }

    public static String getOsVersion() {
        return Build.VERSION.RELEASE;
    }

    public static JSONObject getPackageInfo(PackageManager r5) throws PackageManager.NameNotFoundException, JSONException {
        String r3 = ClientProperties.getAppName();
        PackageInfo r4 = r5.getPackageInfo(r3, 0);
        JSONObject r6 = new JSONObject();
        r6.put("installer", r5.getInstallerPackageName(r3));
        r6.put("firstInstallTime", r4.firstInstallTime);
        r6.put("lastUpdateTime", r4.lastUpdateTime);
        r6.put("versionCode", r4.versionCode);
        r6.put("versionName", r4.versionName);
        r6.put("packageName", r4.packageName);
        return r6;
    }

    public static Map<String, String> getProcessInfo() {
        HashMap r3 = new HashMap();
        RandomAccessFile r4 = null;
        RandomAccessFile r5 = new RandomAccessFile(AndroidDynamicDeviceInfoDataSource.DIRECTORY_PROCESS_INFO, "r");     // Catch: Throwable -> L13 IOException -> L15
        r3.put(AndroidDynamicDeviceInfoDataSource.KEY_STAT_CONTENT, r5.readLine());     // Catch: Throwable -> L9 IOException -> L11
        r5.close();     // Catch: IOException -> L7
        return r3;
    L11:
        IOException e3 = e;
    L17:
        DeviceLog.exception("Error while reading processor info: ", e3);     // Catch: Throwable -> L9
        if (r5 == null) goto L20;
        r5.close();     // Catch: IOException -> L7
    L20:
        return r3;
    L9:
        th = th;
        r4 = r5;
    L21:
        if (r4 != null) goto L31;
    L26:
        throw th;
    L31:
        r4.close();     // Catch: IOException -> L24
    L24:
        e = move-exception;
        DeviceLog.exception("Error closing RandomAccessFile", e);
        goto L26
    L7:
        e = move-exception;
        DeviceLog.exception("Error closing RandomAccessFile", e);
    L15:
        e = move-exception;
        r5 = null;
        e3 = e;
    L13:
        th = th;
        goto L21
    }

    public static String getProduct() {
        return Build.PRODUCT;
    }

    public static int getRingerMode() {
        if (ClientProperties.getApplicationContext() == null) goto L10;
        AudioManager r3 = (AudioManager) ClientProperties.getApplicationContext().getSystemService("audio");
        if (r3 != null) goto L7;
        return -2;
    L7:
        return r3.getRingerMode();
    L10:
        return -1;
    }

    public static int getScreenBrightness() {
        if (ClientProperties.getApplicationContext() != null) goto L5;
        return -1;
    L5:
        return Settings.System.getInt(ClientProperties.getApplicationContext().getContentResolver(), "screen_brightness", -1);
    }

    public static int getScreenDensity() {
        if (ClientProperties.getApplicationContext() != null) goto L5;
        return -1;
    L5:
        return ClientProperties.getApplicationContext().getResources().getDisplayMetrics().densityDpi;
    }

    public static int getScreenHeight() {
        if (ClientProperties.getApplicationContext() != null) goto L5;
        return -1;
    L5:
        return ClientProperties.getApplicationContext().getResources().getDisplayMetrics().heightPixels;
    }

    public static int getScreenLayout() {
        if (ClientProperties.getApplicationContext() != null) goto L5;
        return -1;
    L5:
        return ClientProperties.getApplicationContext().getResources().getConfiguration().screenLayout;
    }

    public static int getScreenWidth() {
        if (ClientProperties.getApplicationContext() != null) goto L5;
        return -1;
    L5:
        return ClientProperties.getApplicationContext().getResources().getDisplayMetrics().widthPixels;
    }

    public static List<Sensor> getSensorList() {
        if (ClientProperties.getApplicationContext() != null) goto L5;
        return null;
    L5:
        return ((SensorManager) ClientProperties.getApplicationContext().getSystemService("sensor")).getSensorList(-1);
    }

    public static int getStreamMaxVolume(int r3) {
        if (ClientProperties.getApplicationContext() == null) goto L10;
        AudioManager r4 = (AudioManager) ClientProperties.getApplicationContext().getSystemService("audio");
        if (r4 != null) goto L7;
        return -2;
    L7:
        return r4.getStreamMaxVolume(r3);
    L10:
        return -1;
    }

    public static int getStreamVolume(int r3) {
        if (ClientProperties.getApplicationContext() == null) goto L10;
        AudioManager r4 = (AudioManager) ClientProperties.getApplicationContext().getSystemService("audio");
        if (r4 != null) goto L7;
        return -2;
    L7:
        return r4.getStreamVolume(r3);
    L10:
        return -1;
    }

    public static ArrayList<String> getSupportedAbis() {
        if (getApiLevel() >= 21) goto L7;
        return getOldAbiList();
    L7:
        return getNewAbiList();
    }

    public static String getSystemProperty(String r3, String r4) {
        if (r4 == null) goto L6;
        return System.getProperty(r3, r4);
    L6:
        return System.getProperty(r3);
    }

    public static long getTotalMemory() {
        return getMemoryInfo(MemoryInfoType.TOTAL_MEMORY);
    }

    public static long getTotalSpace(File r4) {
        if (r4 != null) goto L4;
        return -1;
    L4:
        if (r4.exists() == true) goto L6;
        return -1;
    L6:
        return Math.round(r4.getTotalSpace() / 1024);
    }

    public static String getUniqueEventId() {
        return UUID.randomUUID().toString();
    }

    public static long getUptime() {
        return SystemClock.uptimeMillis();
    }

    public static boolean hasAV1Decoder() {
        if (selectAllDecodeCodecs("video/av01").size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean hasX264Decoder() {
        if (selectAllDecodeCodecs("video/avc").size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean hasX265Decoder() {
        if (selectAllDecodeCodecs("video/hevc").size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean isActiveNetworkConnected() {
        if (ClientProperties.getApplicationContext() == null) goto L12;
        ConnectivityManager r3 = (ConnectivityManager) ClientProperties.getApplicationContext().getSystemService("connectivity");
        if (r3 == null) goto L12;
        NetworkInfo r4 = r3.getActiveNetworkInfo();
        if (r4 == null) goto L12;
        if (r4.isConnected() == false) goto L12;
        return true;
    L12:
        return false;
    }

    public static Boolean isAdbEnabled() {
        if (getApiLevel() >= 17) goto L7;
        return oldAdbStatus();
    L7:
        return newAdbStatus();
    }

    private static boolean isHardwareAccelerated(MediaCodecInfo r3, String r4) {
        if (getApiLevel() < 29) goto L7;
        return isHardwareAcceleratedV29(r3);
    L7:
        return !isSoftwareOnly(r3, r4);
    }

    @TargetApi(29)
    private static boolean isHardwareAcceleratedV29(MediaCodecInfo r3) {
        return y.a(r3);
    }

    public static boolean isLimitAdTrackingEnabled() {
        return AdvertisingId.getLimitedAdTracking();
    }

    public static boolean isLimitOpenAdTrackingEnabled() {
        return OpenAdvertisingId.getLimitedOpenAdTracking();
    }

    public static boolean isRooted() {
        return searchPathForBinary("su");
    L4:
        e = move-exception;
        DeviceLog.exception("Rooted check failed", e);
        return false;
    }

    private static boolean isSoftwareOnly(MediaCodecInfo r3, String r4) {
        if (getApiLevel() >= 29) goto L5;
        String r5 = r3.getName().toLowerCase(Locale.ROOT);
        if (r5.startsWith("arc.") == false) goto L10;
        return false;
    L10:
        if (r5.startsWith("omx.google.") == false) goto L12;
        return true;
    L12:
        if (r5.startsWith("omx.ffmpeg.") == false) goto L14;
        return true;
    L14:
        if (r5.startsWith("omx.sec.") == false) goto L18;
        if (r5.contains(".sw.") == false) goto L18;
        return true;
    L18:
        if (r5.equals("omx.qcom.video.decoder.hevcswvdec") == false) goto L20;
        return true;
    L20:
        if (r5.startsWith("c2.android.") == false) goto L22;
        return true;
    L22:
        if (r5.startsWith("c2.google.") == false) goto L24;
        return true;
    L24:
        if (r5.startsWith("omx.") == false) goto L26;
    L28:
        return false;
    L26:
        if (r5.startsWith("c2.") == true) goto L28;
        return true;
    L5:
        return isSoftwareOnlyV29(r3);
    }

    @TargetApi(29)
    private static boolean isSoftwareOnlyV29(MediaCodecInfo r3) {
        return x.a(r3);
    }

    public static boolean isUSBConnected() {
        if (ClientProperties.getApplicationContext() == null) goto L8;
        Intent r3 = ClientProperties.getApplicationContext().registerReceiver(null, new IntentFilter(AndroidDynamicDeviceInfoDataSource.INTENT_USB_STATE));
        if (r3 == null) goto L8;
        return r3.getBooleanExtra(AndroidDynamicDeviceInfoDataSource.USB_EXTRA_CONNECTED, false);
    L8:
        return false;
    }

    public static boolean isUsingWifi() {
        if (ClientProperties.getApplicationContext() == null) goto L20;
        ConnectivityManager r3 = (ConnectivityManager) ClientProperties.getApplicationContext().getSystemService("connectivity");
        if (r3 != null) goto L7;
        return false;
    L7:
        TelephonyManager r4 = (TelephonyManager) ClientProperties.getApplicationContext().getSystemService("phone");
        NetworkInfo r5 = r3.getActiveNetworkInfo();
        if (r5 == null) goto L20;
        if (r3.getBackgroundDataSetting() == false) goto L20;
        if (r3.getActiveNetworkInfo().isConnected() == false) goto L20;
        if (r4 == null) goto L20;
        if (r5.getType() != 1) goto L20;
        if (r5.isConnected() == false) goto L20;
        return true;
    L20:
        return false;
    }

    public static boolean isWiredHeadsetOn() {
        if (ClientProperties.getApplicationContext() != null) goto L5;
        return false;
    L5:
        return ((AudioManager) ClientProperties.getApplicationContext().getSystemService("audio")).isWiredHeadsetOn();
    }

    @TargetApi(17)
    private static Boolean newAdbStatus() {
        boolean r3 = false;
        if (1 != Settings.Global.getInt(ClientProperties.getApplicationContext().getContentResolver(), "adb_enabled", 0)) goto L5;
        r3 = true;
    L5:
        return Boolean.valueOf(r3);
    L7:
        e = move-exception;
        DeviceLog.exception("Problems fetching adb enabled status", e);
        return null;
    }

    private static Boolean oldAdbStatus() {
        boolean r3 = false;
        if (1 != Settings.Secure.getInt(ClientProperties.getApplicationContext().getContentResolver(), "adb_enabled", 0)) goto L5;
        r3 = true;
    L5:
        return Boolean.valueOf(r3);
    L7:
        e = move-exception;
        DeviceLog.exception("Problems fetching adb enabled status", e);
        return null;
    }

    private static boolean searchPathForBinary(String r8) {
        String[] r3 = System.getenv(AndroidStaticDeviceInfoDataSource.ENVIRONMENT_VARIABLE_PATH).split(":");
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L18;
        File r6 = new File(r3[r5]);
        if (r6.exists() == false) goto L17;
        if (r6.isDirectory() == false) goto L17;
        File[] r7 = r6.listFiles();
        if (r7 == null) goto L17;
        int r9 = r7.length;
        int r10 = 0;
    L11:
        if (r10 >= r9) goto L17;
        if (r7[r10].getName().equals(r8) == true) goto L14;
        r10 = r10 + 1;
        goto L11
    L14:
        return true;
    L17:
        r5 = r5 + 1;
        goto L3
    L18:
        return false;
    }

    public static List<MediaCodecInfo> selectAllDecodeCodecs(String r8) {
        ArrayList r3 = new ArrayList();
        int r4 = MediaCodecList.getCodecCount();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L17;
        MediaCodecInfo r6 = MediaCodecList.getCodecInfoAt(r5);
        if (r6.isEncoder() == true) goto L16;
        String[] r7 = r6.getSupportedTypes();
        int r9 = 0;
    L9:
        if (r9 >= r7.length) goto L16;
        if (r7[r9].equalsIgnoreCase(r8) == false) goto L15;
        if (isHardwareAccelerated(r6, r8) == false) goto L15;
        r3.add(r6);
    L15:
        r9 = r9 + 1;
    L16:
        r5 = r5 + 1;
        goto L3
    L17:
        return r3;
    }
}
