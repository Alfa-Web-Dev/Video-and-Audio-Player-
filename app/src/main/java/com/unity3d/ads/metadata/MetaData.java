package com.unity3d.ads.metadata;

import android.content.Context;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageEvent;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.misc.Utilities;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class MetaData extends JsonStorage {
    private String _category;
    protected Context _context;

    public MetaData(Context r3) {
        this._context = r3.getApplicationContext();
    }

    private String getActualKey(String r3) {
        if (getCategory() != null) goto L5;
        return r3;
    L5:
        return getCategory() + "." + r3;
    }

    private synchronized boolean set(String r3, boolean r4) {
        monitor-enter(this);
        boolean r5 = set(r3, Boolean.valueOf(r4));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    public void commit() {
        if (StorageManager.init(this._context) == false) goto L23;
        Storage r3 = StorageManager.getStorage(getStorageType());
        if (getData() == null) goto L33;
        if (r3 == null) goto L34;
        Iterator<String> r4 = getData().keys();
    L9:
        if (r4.hasNext() == false) goto L21;
        String r5 = r4.next();
        Object r6 = get(r5);
        if (r3.get(r5) == null) goto L20;
        if ((r3.get(r5) instanceof JSONObject) == false) goto L20;
        if ((get(r5) instanceof JSONObject) == false) goto L20;
        r6 = Utilities.mergeJsonObjects((JSONObject) r6, (JSONObject) r3.get(r5));     // Catch: Exception -> L18
    L18:
        e = move-exception;
        DeviceLog.exception("Exception merging JSONs", e);
    L20:
        r3.set(r5, r6);
        goto L9
    L21:
        r3.writeStorage();
        r3.sendEvent(StorageEvent.SET, getData());
        return;
    L34:
        return;
    L33:
        return;
    L23:
        DeviceLog.error("Unity Ads could not commit metadata due to storage error");
    }

    public String getCategory() {
        return this._category;
    }

    public StorageManager.StorageType getStorageType() {
        return StorageManager.StorageType.PUBLIC;
    }

    public void setCategory(String r3) {
        this._category = r3;
    }

    protected synchronized boolean setRaw(String r3, Object r4) {
        monitor-enter(this);
        initData();     // Catch: Throwable -> L6
        boolean r5 = super.set(getActualKey(r3), r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized boolean set(String r3, int r4) {
        monitor-enter(this);
        boolean r5 = set(r3, Integer.valueOf(r4));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized boolean set(String r3, long r4) {
        monitor-enter(this);
        boolean r5 = set(r3, Long.valueOf(r4));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.unity3d.services.core.misc.JsonStorage
    public synchronized boolean set(String r3, Object r4) {
        monitor-enter(this);
        initData();     // Catch: Throwable -> L8
        if (super.set(getActualKey(r3) + ".value", r4) == false) goto L10;
        if (super.set(getActualKey(r3) + ".ts", Long.valueOf(System.currentTimeMillis())) == false) goto L10;
        boolean r5 = true;
    L11:
        monitor-exit(this);
        return r5;
    L10:
        r5 = false;
    L8:
        th = move-exception;
        throw th;
    }
}
