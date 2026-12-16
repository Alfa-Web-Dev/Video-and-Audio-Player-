package com.mbridge.msdk.foundation.entity;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class AabEntity implements Serializable, NoProGuard {
    private static final String TAG = "AabEntity";
    public int h3c;
    public int hlp;

    static {
    }

    public AabEntity() {
    }

    public static AabEntity parser(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L16;
        return null;
    L16:
        JSONObject r4 = new JSONObject(r3);     // Catch: Throwable -> L13
        AabEntity r5 = new AabEntity();
        if (r4.has("hlp") == false) goto L10;
        r5.setHlp(r4.optInt("hlp"));
    L10:
        if (r4.has("h3c") == false) goto L12;
        r5.setH3c(r4.optInt("h3c"));
    L12:
        return r5;
    L13:
        th = move-exception;
        q0.b(TAG, th.getMessage());
        return null;
    }

    public int getH3c() {
        return this.h3c;
    }

    public int getHlp() {
        return this.hlp;
    }

    public void setH3c(int r3) {
        this.h3c = r3;
    }

    public void setHlp(int r3) {
        this.hlp = r3;
    }

    public JSONObject toJson() {
        JSONObject r3 = new JSONObject();
        r3.put("hlp", this.hlp);     // Catch: JSONException -> L5
        r3.put("h3c", this.h3c);     // Catch: JSONException -> L5
        return r3;
    L5:
        e = move-exception;
        q0.b(TAG, e.getMessage());
        return r3;
    }
}
