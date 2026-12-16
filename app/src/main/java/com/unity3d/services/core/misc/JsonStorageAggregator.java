package com.unity3d.services.core.misc;

import com.unity3d.services.core.log.DeviceLog;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class JsonStorageAggregator implements IJsonStorageReader {
    private final List<IJsonStorageReader> _jsonStorageReaders;

    public JsonStorageAggregator(List<IJsonStorageReader> r3) {
        this._jsonStorageReaders = r3;
    }

    @Override // com.unity3d.services.core.misc.IJsonStorageReader
    public Object get(String r4) {
        Iterator<IJsonStorageReader> r3 = this._jsonStorageReaders.iterator();
        Object r5 = null;
    L4:
        if (r3.hasNext() == false) goto L10;
        IJsonStorageReader r6 = r3.next();
        if (r6 == null) goto L4;
        r5 = r6.get(r4);
        if (r5 == null) goto L4;
    L10:
        return r5;
    }

    @Override // com.unity3d.services.core.misc.IJsonStorageReader
    public JSONObject getData() {
        JSONObject r3 = new JSONObject();
        Iterator<IJsonStorageReader> r4 = this._jsonStorageReaders.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        IJsonStorageReader r5 = r4.next();
        if (r5 == null) goto L4;
        r3 = Utilities.mergeJsonObjects(r3, r5.getData());     // Catch: JSONException -> L9
    L9:
        DeviceLog.error("Failed to merge storage: " + r5);
        goto L4
    L10:
        return r3;
    }
}
