package com.tiktok.appevents.edp;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TTAppLaunchEvent {
    private JSONObject prop;
    private long ts;

    public TTAppLaunchEvent(JSONObject r3, long r4) {
        this.prop = r3;
        this.ts = r4;
    }

    public JSONObject getProp() {
        return this.prop;
    }

    public long getTs() {
        return this.ts;
    }

    public void setProp(JSONObject r3) {
        this.prop = r3;
    }

    public void setTs(long r3) {
        this.ts = r3;
    }
}
