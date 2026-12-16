package com.tiktok.util;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.GraphResponse;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTCrashHandler;
import com.tiktok.appevents.edp.Sensig;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TTUtil {
    private static final TTLogger logger = null;

    static {
        logger = new TTLogger("TTUtil", TikTokBusinessSdk.getLogLevel());
    }

    public TTUtil() {
    }

    public static void checkThread(String r3) {
        if (Looper.getMainLooper() != Looper.myLooper()) goto L6;
        TTCrashHandler.handleCrash(r3, new IllegalStateException("Current method should be called in a non-main thread"), 2);
        return;
    }

    public static JSONObject getMetaException(@Nullable Throwable r5, @Nullable Long r6, int r7) {
        JSONObject r8 = getMetaWithTS(r6);
        JSON.putObject(r8, "ex_sdk_version", SystemInfoUtil.getSDKVersion());     // Catch: Throwable -> L21
        if (r5 != null) goto L7;
        JSON.putBoolean(r8, GraphResponse.SUCCESS_KEY, true);     // Catch: Throwable -> L21
    L7:
        if (r5.getCause() == null) goto L11;
        if (r5.getCause() == r5) goto L11;
        r5 = r5.getCause();     // Catch: Throwable -> L21
    L11:
        JSON.putObject(r8, "ex_class", r5.getStackTrace()[0].getClassName());     // Catch: Throwable -> L21
        JSON.putObject(r8, "ex_method", r5.getStackTrace()[0].getMethodName());     // Catch: Throwable -> L21
        JSON.putObject(r8, "ex_args", r5.getStackTrace()[0].getFileName() + " " + r5.getStackTrace()[0].getLineNumber());     // Catch: Throwable -> L21
        JSON.putObject(r8, "ex_msg", r5.getMessage());     // Catch: Throwable -> L21
        JSON.putInt(r8, "ex_type", r7);     // Catch: Throwable -> L21
        String[] r3 = new String[15];     // Catch: Throwable -> L21
        int r4 = 0;
    L12:
        if (r4 >= 15) goto L17;
        if (r5.getStackTrace()[r4] == null) goto L16;
        r3[r4] = r5.getStackTrace()[r4].toString();     // Catch: Throwable -> L21
    L16:
        r4 = r4 + 1;     // Catch: Throwable -> L21
        goto L12
    L17:
        JSON.putObject(r8, "ex_stack", Arrays.toString(r3));     // Catch: Throwable -> L21
        JSON.putBoolean(r8, GraphResponse.SUCCESS_KEY, false);     // Catch: Throwable -> L21
        return r8;
    L20:
        return r8;
    }

    public static JSONObject getMetaWithTS(@Nullable Long r4) {
        if (r4 != null) goto L4;
        r4 = Long.valueOf(System.currentTimeMillis());
    L4:
        JSONObject r3 = JSON.build();
        JSON.putLong(r3, "ts", r4.longValue());
        return r3;
    }

    public static JSONObject getMonitorException(@Nullable Throwable r3, @Nullable Long r4, int r5) {
        JSONObject r6 = JSON.build();
        JSON.putObject(r6, "type", "exception");     // Catch: Throwable -> L5
        JSON.putObject(r6, "name", "exception");     // Catch: Throwable -> L5
        JSON.putObject(r6, "meta", getMetaException(r3, r4, r5));     // Catch: Throwable -> L5
        JSON.putObject(r6, "extra", null);     // Catch: Throwable -> L5
    L4:
        return r6;
    }

    public static String getOrGenAnoId(Context r3, boolean r4) {
        TTKeyValueStore r5 = new TTKeyValueStore(r3);     // Catch: Throwable -> L10
        String r6 = r5.get(TTConst.TTSDK_APP_ANONYMOUS_ID);     // Catch: Throwable -> L10
        if (TextUtils.isEmpty(r6) == true) goto L8;
        if (r4 == true) goto L8;
        return r6;
    L8:
        String r7 = UUID.randomUUID().toString();     // Catch: Throwable -> L10
        r5.set(TTConst.TTSDK_APP_ANONYMOUS_ID, r7);     // Catch: Throwable -> L10
        logger.info("AnonymousId reset to " + r7, new Object[0]);     // Catch: Throwable -> L10
        return r7;
    L10:
        return "";
    }

    public static Sensig getSensigInfo(Context r3) {
        TTKeyValueStore r4 = new TTKeyValueStore(r3);     // Catch: Throwable -> L4
        return new Sensig(r4.getInt(TTConst.TTSDK_APP_SENSIG_VERSION), r4.get(TTConst.TTSDK_APP_SENSIG_LIST));
    L4:
        return null;
    }

    public static void setSensigInfo(Context r3, Sensig r4) {
        if (r4 == null) goto L9;
        TTKeyValueStore r5 = new TTKeyValueStore(r3);     // Catch: Throwable -> L6
        r5.set(TTConst.TTSDK_APP_SENSIG_VERSION, Integer.valueOf(r4.version));     // Catch: Throwable -> L6
        r5.set(TTConst.TTSDK_APP_SENSIG_LIST, r4.regexList);     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }
}
