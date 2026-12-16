package com.bytedance.sdk.openadsdk.sks;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public interface wc {
    String jdl();

    String lej();

    Context nf();

    Map<String, String> no();

    HandlerThread qam(String r3, int r4);

    ExecutorService qam();

    JSONObject qam(JSONObject r3);

    boolean qgq();

    Handler sh();

    JSONObject wc();
}
