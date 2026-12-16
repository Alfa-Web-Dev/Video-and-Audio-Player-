package com.mbridge.msdk.out;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MBBidCommonHandler {
    protected Context context;
    protected Map<String, Object> properties;

    public MBBidCommonHandler() {
    }

    public abstract void bidLoad(String r3);

    public abstract void bidRelease();

    public MBBidCommonHandler(Map<String, Object> r3, Context r4) {
        this.properties = r3;
        this.context = r4;
    }
}
