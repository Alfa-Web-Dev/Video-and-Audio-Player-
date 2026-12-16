package com.mbridge.msdk.out;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MBCommonHandler {
    protected Context context;
    protected Map<String, Object> properties;

    public MBCommonHandler() {
    }

    public abstract boolean load();

    public abstract void release();

    public MBCommonHandler(Map<String, Object> r3, Context r4) {
        this.properties = r3;
        this.context = r4;
    }
}
