package com.unity3d.services.core.api;

import com.unity3d.services.core.device.StorageError;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class Storage {
    public Storage() {
    }

    public static void clear(String r3, WebViewCallback r4) {
        com.unity3d.services.core.device.Storage r5 = getStorage(r3);
        if (r5 != null) goto L5;
        r4.error(StorageError.COULDNT_GET_STORAGE, new Object[]{r3});
        return;
    L5:
        if (r5.clearStorage() == false) goto L8;
        r4.invoke(new Object[]{r3});
        return;
    L8:
        r4.error(StorageError.COULDNT_CLEAR_STORAGE, new Object[]{r3});
    }

    public static void delete(String r3, String r4, WebViewCallback r5) {
        com.unity3d.services.core.device.Storage r6 = getStorage(r3);
        if (r6 != null) goto L5;
        r5.error(StorageError.COULDNT_GET_STORAGE, new Object[]{r3});
        return;
    L5:
        if (r6.delete(r4) == false) goto L8;
        r5.invoke(new Object[]{r3});
        return;
    L8:
        r5.error(StorageError.COULDNT_DELETE_VALUE, new Object[]{r3});
    }

    public static void get(String r3, String r4, WebViewCallback r5) {
        com.unity3d.services.core.device.Storage r6 = getStorage(r3);
        if (r6 == null) goto L10;
        Object r7 = r6.get(r4);
        if (r7 != null) goto L8;
        r5.error(StorageError.COULDNT_GET_VALUE, new Object[]{r4});
        return;
    L8:
        r5.invoke(new Object[]{r7});
        return;
    L10:
        r5.error(StorageError.COULDNT_GET_STORAGE, new Object[]{r3, r4});
    }

    public static void getKeys(String r3, String r4, Boolean r5, WebViewCallback r6) {
        com.unity3d.services.core.device.Storage r7 = getStorage(r3);
        if (r7 == null) goto L10;
        List<String> r8 = r7.getKeys(r4, r5.booleanValue());
        if (r8 == null) goto L8;
        r6.invoke(new Object[]{new JSONArray(r8)});
        return;
    L8:
        r6.invoke(new Object[]{new JSONArray()});
        return;
    L10:
        r6.error(StorageError.COULDNT_GET_STORAGE, new Object[]{r3, r4});
    }

    private static com.unity3d.services.core.device.Storage getStorage(String r3) {
        return StorageManager.getStorage(StorageManager.StorageType.valueOf(r3));
    }

    public static void read(String r3, WebViewCallback r4) {
        com.unity3d.services.core.device.Storage r5 = getStorage(r3);
        if (r5 == null) goto L6;
        r5.readStorage();
        r4.invoke(new Object[]{r3});
        return;
    L6:
        r4.error(StorageError.COULDNT_GET_STORAGE, new Object[]{r3});
    }

    public static void set(String r3, String r4, Integer r5, WebViewCallback r6) {
        set(r3, r4, r5, r6);
    }

    public static void write(String r3, WebViewCallback r4) {
        com.unity3d.services.core.device.Storage r5 = getStorage(r3);
        if (r5 != null) goto L5;
        r4.error(StorageError.COULDNT_GET_STORAGE, new Object[]{r3});
        return;
    L5:
        if (r5.writeStorage() == false) goto L8;
        r4.invoke(new Object[]{r3});
        return;
    L8:
        r4.error(StorageError.COULDNT_WRITE_STORAGE_TO_CACHE, new Object[]{r3});
    }

    public static void set(String r3, String r4, Boolean r5, WebViewCallback r6) {
        set(r3, r4, r5, r6);
    }

    public static void set(String r3, String r4, Long r5, WebViewCallback r6) {
        set(r3, r4, r5, r6);
    }

    public static void set(String r3, String r4, Double r5, WebViewCallback r6) {
        set(r3, r4, r5, r6);
    }

    public static void set(String r3, String r4, String r5, WebViewCallback r6) {
        set(r3, r4, r5, r6);
    }

    public static void set(String r3, String r4, JSONObject r5, WebViewCallback r6) {
        set(r3, r4, r5, r6);
    }

    public static void set(String r3, String r4, JSONArray r5, WebViewCallback r6) {
        set(r3, r4, r5, r6);
    }

    public static void set(String r3, String r4, Object r5, WebViewCallback r6) {
        com.unity3d.services.core.device.Storage r7 = getStorage(r3);
        if (r7 != null) goto L5;
        r6.error(StorageError.COULDNT_GET_STORAGE, new Object[]{r3, r4});
        return;
    L5:
        if (r7.set(r4, r5) == false) goto L8;
        r6.invoke(new Object[]{r4});
        return;
    L8:
        r6.error(StorageError.COULDNT_SET_VALUE, new Object[]{r4});
    }
}
