package com.bytedance.sdk.openadsdk.core.settings;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.utils.mug;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class lej {
    private static final ConcurrentHashMap<String, nf> qam = null;

    static {
        qam = new ConcurrentHashMap();
    }

    @NonNull
    private static HashMap<String, nf> nf(JSONArray r5) {
        HashMap<String, nf> r3 = new HashMap();
        int r4 = 0;
    L15:
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "euoemQyoWsKUXt5TiwI=", "S+8/hgaWWuiu", 75);
        return r3;
    L4:
        if (r4 >= r5.length()) goto L12;
        nf r6 = qam(r5.getJSONObject(r4));     // Catch: Exception -> L9
        if (r6 == null) goto L11;
        r3.put(r6.qam, r6);     // Catch: Exception -> L9
    L11:
        r4 = r4 + 1;
        goto L15
    L12:
        return r3;
    }

    @WorkerThread
    public static void qam(boolean r4) {
        File r5 = qam();
        if (r5.exists() == false) goto L20;
        HashMap<String, nf> r6 = nf(new JSONArray(new String(com.bytedance.sdk.component.utils.no.sh(r5))));     // Catch: Exception -> L13
        if (r6.isEmpty() == true) goto L12;
        Iterator<Map.Entry<String, nf>> r7 = r6.entrySet().iterator();     // Catch: Exception -> L13
    L9:
        if (r7.hasNext() == false) goto L21;
        Map.Entry<String, nf> r3 = r7.next();     // Catch: Exception -> L13
        String r8 = r3.getKey();     // Catch: Exception -> L13
        nf r9 = r3.getValue();     // Catch: Exception -> L13
        qam.put(r8, r9);     // Catch: Exception -> L13
        goto L9
    L21:
        return;
    L12:
        return;
    L13:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "euoemQyoWsKUXt5TiwI=", "V+EskSWuZsqsRdRcgA==", 57);
        return;
    }

    private static nf nf(String r3) {
        return new nf(r3, 1);
    }

    public static void nf() {
        File r3 = qam();
        if (r3.exists() == false) goto L6;
        r3.delete();
        return;
    }

    @NonNull
    public static File qam() {
        return com.bytedance.sdk.component.utils.no.qam(xp.qam(), xp.qam().getFilesDir(), "tt_ads_conf_sr");
    }

    private static nf qam(JSONObject r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return new nf(r3);
    }

    @NonNull
    public static nf qam(String r3) {
        nf r4 = qam.get(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return nf(r3);
    }

    @WorkerThread
    public static void qam(JSONArray r7) {
        if (r7 == null) goto L44;
        File r3 = qam();
        File r4 = new File(r3.getParent(), r3.getName() + ".tmp");
        FileWriter r5 = null;
    L8:
        th = th;
    L35:
        if (r4.exists() == false) goto L37;
        r4.delete();
    L37:
        mug.qam(r5);
        throw th;
    L10:
        e = e;
    L22:
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "euoemQyoWsKUXt5TiwI=", "SO87kCK4WsuPXuNSoB6jKVc=", 139);     // Catch: Throwable -> L8
        Log.e("SdkSettings.AdSlot", "saveAdSlotToLocal: ", e);     // Catch: Throwable -> L8
        if (r4.exists() == false) goto L26;
        r4.delete();
    L26:
        mug.qam(r5);
    L27:
        HashMap<String, nf> r8 = nf(r7);
        if (r8.isEmpty() == true) goto L33;
        Iterator<Map.Entry<String, nf>> r9 = r8.entrySet().iterator();
    L31:
        if (r9.hasNext() == false) goto L45;
        Map.Entry<String, nf> r6 = r9.next();
        qam.put(r6.getKey(), r6.getValue());
        goto L31
    L45:
        return;
    L33:
        return;
    L6:
        if (r4.exists() == false) goto L12;
        r4.delete();     // Catch: Throwable -> L8 Exception -> L10
    L12:
        FileWriter r10 = new FileWriter(r4);     // Catch: Throwable -> L8 Exception -> L10
        r10.write(r7.toString());     // Catch: Throwable -> L18 Exception -> L20
        r4.renameTo(r3);     // Catch: Throwable -> L18 Exception -> L20
    L15:
        if (r4.exists() == false) goto L17;
        r4.delete();
    L17:
        mug.qam(r10);
    L20:
        e = e;
        r5 = r10;
    L18:
        th = th;
        r5 = r10;
        goto L35
    }
}
