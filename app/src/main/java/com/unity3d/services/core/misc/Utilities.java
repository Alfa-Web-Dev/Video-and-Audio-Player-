package com.unity3d.services.core.misc;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.firebase.sessions.c;
import com.inmobi.media.core.config.models.AdConfig;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.log.DeviceLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmClassMappingKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class Utilities {
    public Utilities() {
    }

    public static String Sha256(String r3) {
        return Sha256(r3.getBytes());
    }

    public static Map<String, Object> combineJsonIntoMap(Map<String, Object> r3, JSONObject r4, String r5) {
        HashMap r6 = new HashMap(r3);
        Iterator<String> r7 = r4.keys();
    L4:
        if (r7.hasNext() == false) goto L6;
        String r8 = r7.next();
        r6.put(r5 + r8, r4.opt(r8));
        goto L4
    L6:
        return r6;
    }

    public static Map<String, Object> convertJsonToMap(JSONObject r3) {
        return combineJsonIntoMap(new HashMap(), r3);
    }

    public static <T> T getService(String r3, Class r4) {
        return (T) ServiceProvider.INSTANCE.getRegistry().getService(r3, JvmClassMappingKt.e(r4));
    }

    public static JSONObject mergeJsonObjects(JSONObject r4, JSONObject r5) throws JSONException {
        if (r4 != null) goto L4;
        return r5;
    L4:
        if (r5 != null) goto L6;
        return r4;
    L6:
        JSONObject r3 = new JSONObject();
        Iterator<String> r6 = r5.keys();
    L8:
        if (r6.hasNext() == false) goto L10;
        String r7 = r6.next();
        r3.put(r7, r5.get(r7));
        goto L8
    L10:
        Iterator<String> r8 = r4.keys();
    L12:
        if (r8.hasNext() == false) goto L21;
        String r9 = r8.next();
        if (r3.has(r9) == false) goto L20;
        if ((r3.get(r9) instanceof JSONObject) == false) goto L20;
        if ((r4.get(r9) instanceof JSONObject) == false) goto L20;
        r3.put(r9, mergeJsonObjects(r4.getJSONObject(r9), r3.getJSONObject(r9)));
    L20:
        r3.put(r9, r4.get(r9));
        goto L12
    L21:
        return r3;
    }

    public static byte[] readFileBytes(File r4) throws IOException {
        FileInputStream r3 = null;
        if (r4 != null) goto L5;
    L24:
        return null;
    L5:
        if (r4.exists() == false) goto L24;
        if (Build.VERSION.SDK_INT >= 26) goto L10;
        FileInputStream r5 = new FileInputStream(r4);     // Catch: Throwable -> L20
        int r6 = (int) r4.length();     // Catch: Throwable -> L18
        byte[] r7 = new byte[r6];     // Catch: Throwable -> L18
        if (r5.read(r7) != r6) goto L17;
        r5.close();
        return r7;
    L17:
        throw new IOException("Failed to read all bytes from input file path: " + r4.getPath());     // Catch: Throwable -> L18
    L18:
        th = th;
        r3 = r5;
    L21:
        if (r3 == null) goto L23;
        r3.close();
    L23:
        throw th;
    L20:
        th = th;
        goto L21
    L10:
        return a.a(c.a(r4));
    }

    public static void runOnUiThread(Runnable r3) {
        runOnUiThread(r3, 0);
    }

    public static String toHexString(byte[] r5) {
        int r3 = r5.length;
        String r4 = "";
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L8;
        int r7 = r5[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r7 > 15) goto L7;
        r4 = r4 + "0";
    L7:
        r4 = r4 + Integer.toHexString(r7);
        r6 = r6 + 1;
        goto L3
    L8:
        return r4;
    }

    public static void wrapCustomerListener(Runnable r3) {
        r3.run();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        DeviceLog.error("An uncaught exception has occurred in the client application.  Exception: %s", new Object[]{e.getMessage()});
    }

    public static boolean writeFile(File r4, String r5) {
        boolean r3 = false;
        if (r4 != null) goto L5;
        return false;
    L5:
        FileOutputStream r6 = null;
        FileOutputStream r7 = new FileOutputStream(r4);     // Catch: Throwable -> L17 Exception -> L19
        r7.write(r5.getBytes());     // Catch: Throwable -> L13 Exception -> L15
        r7.flush();     // Catch: Throwable -> L13 Exception -> L15
        r7.close();     // Catch: Exception -> L10
    L12:
        r3 = true;
    L26:
        if (r3 == false) goto L28;
        DeviceLog.debug("Wrote file: " + r4.getAbsolutePath());
    L28:
        return r3;
    L10:
        e = move-exception;
        DeviceLog.exception("Error closing FileOutputStream", e);
        goto L12
    L15:
        e = e;
        r6 = r7;
    L20:
        DeviceLog.exception("Could not write file", e);     // Catch: Throwable -> L17
        if (r6 == null) goto L26;
        r6.close();     // Catch: Exception -> L24
    L24:
        e = move-exception;
        DeviceLog.exception("Error closing FileOutputStream", e);
    L13:
        th = th;
        r6 = r7;
    L29:
        if (r6 != null) goto L39;
    L34:
        throw th;
    L39:
        r6.close();     // Catch: Exception -> L32
    L32:
        e = move-exception;
        DeviceLog.exception("Error closing FileOutputStream", e);
    L17:
        th = th;
    L19:
        e = e;
        goto L20
    }

    public static String Sha256(byte[] r3) {
        if (r3 != null) goto L11;
        return null;
    L11:
        MessageDigest r4 = MessageDigest.getInstance("SHA-256");     // Catch: NoSuchAlgorithmException -> L8
        r4.update(r3, 0, r3.length);
        return toHexString(r4.digest());
    L8:
        e = move-exception;
        DeviceLog.exception("SHA-256 algorithm not found", e);
        return null;
    }

    public static <T> T getService(Class r3) {
        return (T) getService("", r3);
    }

    public static void runOnUiThread(Runnable r3, long r4) {
        Handler r5 = new Handler(Looper.getMainLooper());
        if (r4 <= 0) goto L6;
        r5.postDelayed(r3, r4);
        return;
    L6:
        r5.post(r3);
    }

    public static Map<String, Object> combineJsonIntoMap(Map<String, Object> r3, JSONObject r4) {
        return combineJsonIntoMap(r3, r4, "");
    }

    public static String Sha256(InputStream r4) throws IOException {
        if (r4 != null) goto L15;
        return null;
    L15:
        MessageDigest r3 = MessageDigest.getInstance("SHA-256");     // Catch: NoSuchAlgorithmException -> L12
        byte[] r5 = new byte[4096];
    L7:
        int r6 = r4.read(r5);
        if (r6 == (-1)) goto L11;
        r3.update(r5, 0, r6);
        goto L7
    L11:
        return toHexString(r3.digest());
    L12:
        e = move-exception;
        DeviceLog.exception("SHA-256 algorithm not found", e);
        return null;
    }
}
