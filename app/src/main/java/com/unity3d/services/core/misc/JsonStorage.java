package com.unity3d.services.core.misc;

import android.text.TextUtils;
import com.unity3d.services.core.log.DeviceLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class JsonStorage implements IJsonStorageReader {
    private JSONObject _data;

    public JsonStorage() {
    }

    private synchronized void createObjectTree(String r5) {
        monitor-enter(this);
        String[] r3 = r5.split("\\.");     // Catch: Throwable -> L14
        JSONObject r4 = this._data;     // Catch: Throwable -> L14
        if (r5.length() != 0) goto L7;
        monitor-exit(this);
        return;
    L7:
        int r6 = 0;
    L8:
        if (r6 >= r3.length) goto L24;
        if (r4.has(r3[r6]) == false) goto L30;
        r4 = r4.getJSONObject(r3[r6]);     // Catch: Throwable -> L14 Exception -> L21
    L23:
        r6 = r6 + 1;
    L21:
        e = move-exception;
        DeviceLog.exception("Couldn't get existing JSONObject", e);     // Catch: Throwable -> L14
        goto L23
    L30:
        r4 = r4.put(r3[r6], new JSONObject()).getJSONObject(r3[r6]);     // Catch: Throwable -> L14 Exception -> L16
    L16:
        e = move-exception;
        DeviceLog.exception("Couldn't create new JSONObject", e);     // Catch: Throwable -> L14
        goto L23
    L24:
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private synchronized Object findObject(String r6) {
        monitor-enter(this);
        String[] r3 = r6.split("\\.");     // Catch: Throwable -> L15
        JSONObject r4 = this._data;     // Catch: Throwable -> L15
        if (r6.length() != 0) goto L7;
        monitor-exit(this);
        return r4;
    L7:
        int r7 = 0;
    L9:
        if (r7 >= r3.length) goto L23;
        if (r4.has(r3[r7]) == false) goto L21;
        r4 = r4.getJSONObject(r3[r7]);     // Catch: Throwable -> L15 Exception -> L17
        r7 = r7 + 1;
        goto L9
    L17:
        e = move-exception;
        DeviceLog.exception("Couldn't read JSONObject: " + r3[r7], e);     // Catch: Throwable -> L15
        return null;
    L21:
        monitor-exit(this);
        return null;
    L23:
        monitor-exit(this);
        return r4;
    L15:
        th = move-exception;
        throw th;
    }

    private synchronized String getParentObjectTreeFor(String r3) {
        monitor-enter(this);
        ArrayList r4 = new ArrayList(Arrays.asList(r3.split("\\.")));     // Catch: Throwable -> L6
        r4.remove(r4.size() - 1);     // Catch: Throwable -> L6
        String r5 = TextUtils.join(".", r4.toArray());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void clearData() {
        monitor-enter(this);
        this._data = null;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized boolean delete(String r5) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this._data != null) goto L10;
        DeviceLog.error("Data is NULL, readStorage probably not called");     // Catch: Throwable -> L8
        monitor-exit(this);
        return false;
    L10:
        String[] r3 = r5.split("\\.");     // Catch: Throwable -> L8
        if ((findObject(getParentObjectTreeFor(r5)) instanceof JSONObject) == false) goto L18;
        JSONObject r6 = (JSONObject) findObject(getParentObjectTreeFor(r5));     // Catch: Throwable -> L8
        if (r6 == null) goto L18;
        if (r6.remove(r3[r3.length - 1]) == null) goto L18;
        monitor-exit(this);
        return true;
    L18:
        monitor-exit(this);
        return false;
    }

    @Override // com.unity3d.services.core.misc.IJsonStorageReader
    public synchronized Object get(String r4) {
        monitor-enter(this);
        Object r3 = null;
        if (this._data != null) goto L10;
        DeviceLog.error("Data is NULL, readStorage probably not called");     // Catch: Throwable -> L8
        monitor-exit(this);
        return null;
    L10:
        String[] r5 = r4.split("\\.");     // Catch: Throwable -> L8
        if ((findObject(getParentObjectTreeFor(r4)) instanceof JSONObject) == false) goto L22;
        JSONObject r6 = (JSONObject) findObject(getParentObjectTreeFor(r4));     // Catch: Throwable -> L8
        if (r6 == null) goto L22;
    L18:
        e = move-exception;
        DeviceLog.exception("Error getting data", e);     // Catch: Throwable -> L8
    L20:
        monitor-exit(this);
        return r3;
    L15:
        if (r6.has(r5[r5.length - 1]) == false) goto L20;
        r3 = r6.get(r5[r5.length - 1]);     // Catch: Throwable -> L8 Exception -> L18
    L22:
        monitor-exit(this);
        return null;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.unity3d.services.core.misc.IJsonStorageReader
    public synchronized JSONObject getData() {
        monitor-enter(this);
        JSONObject r3 = this._data;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized List<String> getKeys(String r9, boolean r10) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if ((get(r9) instanceof JSONObject) == false) goto L25;
        JSONObject r3 = (JSONObject) get(r9);     // Catch: Throwable -> L13
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L13
        if (r3 == null) goto L23;
        Iterator<String> r5 = r3.keys();     // Catch: Throwable -> L13
    L8:
        if (r5.hasNext() == false) goto L23;
        String r6 = r5.next();     // Catch: Throwable -> L13
        if (r10 == false) goto L15;
        List<String> r7 = getKeys(r9 + "." + r6, r10);     // Catch: Throwable -> L13
    L16:
        r4.add(r6);     // Catch: Throwable -> L13
        if (r7 == null) goto L8;
        Iterator<String> r8 = r7.iterator();     // Catch: Throwable -> L13
    L20:
        if (r8.hasNext() == false) goto L8;
        r4.add(r6 + "." + r8.next());     // Catch: Throwable -> L13
        goto L20
    L15:
        r7 = null;
    L23:
        monitor-exit(this);
        return r4;
    L25:
        monitor-exit(this);
        return null;
    }

    public synchronized boolean hasData() {
        monitor-enter(this);
        JSONObject r3 = this._data;     // Catch: Throwable -> L10
        if (r3 == null) goto L12;
        if (r3.length() <= 0) goto L12;
        monitor-exit(this);
        return true;
    L12:
        monitor-exit(this);
        return false;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized boolean initData() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this._data != null) goto L11;
        this._data = new JSONObject();     // Catch: Throwable -> L9
        monitor-exit(this);
        return true;
    L11:
        monitor-exit(this);
        return false;
    }

    public synchronized boolean set(String r5, Object r6) {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L4:
        if (this._data == null) goto L28;
        if (r5 == null) goto L28;
        if (r5.length() == 0) goto L28;
        if (r6 == null) goto L28;
        createObjectTree(getParentObjectTreeFor(r5));     // Catch: Throwable -> L17
        if ((findObject(getParentObjectTreeFor(r5)) instanceof JSONObject) == false) goto L25;
        JSONObject r3 = (JSONObject) findObject(getParentObjectTreeFor(r5));     // Catch: Throwable -> L17
        String[] r7 = r5.split("\\.");     // Catch: Throwable -> L17
        if (r3 != null) goto L33;
    L23:
        monitor-exit(this);
        return true;
    L33:
        r3.put(r7[r7.length - 1], r6);     // Catch: Throwable -> L17 JSONException -> L19
    L19:
        e = move-exception;
        DeviceLog.exception("Couldn't set value", e);     // Catch: Throwable -> L17
        return false;
    L25:
        DeviceLog.debug("Cannot set subvalue to an object that is not JSONObject");     // Catch: Throwable -> L17
        monitor-exit(this);
        return false;
    L28:
        DeviceLog.error("Storage not properly initialized or incorrect parameters:" + this._data + ", " + r5 + ", " + r6);     // Catch: Throwable -> L17
        monitor-exit(this);
        return false;
    }

    public synchronized void setData(JSONObject r3) {
        monitor-enter(this);
        this._data = r3;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
