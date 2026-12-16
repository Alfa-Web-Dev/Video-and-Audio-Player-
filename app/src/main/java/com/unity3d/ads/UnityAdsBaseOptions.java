package com.unity3d.ads;

import com.unity3d.services.core.log.DeviceLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class UnityAdsBaseOptions {
    private String OBJECT_ID;
    private JSONObject _data;

    public UnityAdsBaseOptions() {
        this.OBJECT_ID = "objectId";
        this._data = new JSONObject();
    }

    public JSONObject getData() {
        return this._data;
    }

    public String getObjectId() {
        return this._data.getString(this.OBJECT_ID);
    L4:
        return null;
    }

    public void set(String r3, String r4) {
        if (r3 == null) goto L11;
        if (r4 == null) goto L12;
        this._data.put(r3, r4);     // Catch: JSONException -> L6
        return;
    L6:
        e = move-exception;
        DeviceLog.exception("Failed to set Unity Ads options", e);
        return;
    L12:
        return;
    }

    public void setObjectId(String r3) {
        set(this.OBJECT_ID, r3);
    }
}
