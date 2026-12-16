package com.bykv.vk.openvk.preload.geckox.model;

import android.os.Build;
import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Common {
    public String ac;
    public long aid;
    public String appName;
    public String appVersion;
    public String deviceId;
    public String deviceModel;
    public String devicePlatform;
    public int os;
    public String osVersion;
    public String region;
    public String sdkVersion;
    public String uid;

    public Common() {
        this.os = 0;
        StringBuilder r3 = new StringBuilder();
        r3.append(Build.VERSION.SDK_INT);
        this.osVersion = r3.toString();
        this.deviceModel = Build.MODEL;
        this.devicePlatform = "android";
        this.sdkVersion = "2.0.3-rc.9-pangle";
    }

    public JSONObject toJson() {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L4
        r3.put("aid", this.aid);     // Catch: Throwable -> L4
        r3.put("app_version", this.appVersion);     // Catch: Throwable -> L4
        r3.put("os", this.os);     // Catch: Throwable -> L4
        r3.put("device_id", this.deviceId);     // Catch: Throwable -> L4
        r3.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, this.appName);     // Catch: Throwable -> L4
        r3.put(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, this.ac);     // Catch: Throwable -> L4
        r3.put("os_version", this.osVersion);     // Catch: Throwable -> L4
        r3.put("device_model", this.deviceModel);     // Catch: Throwable -> L4
        r3.put("device_platform", this.devicePlatform);     // Catch: Throwable -> L4
        r3.put("sdk_version", this.sdkVersion);     // Catch: Throwable -> L4
        r3.put("region", this.region);     // Catch: Throwable -> L4
        r3.put("uid", this.uid);     // Catch: Throwable -> L4
        return r3;
    L4:
        return null;
    }

    public Common(long r3, String r5, String r6, String r7, String r8) {
        this.os = 0;
        StringBuilder r4 = new StringBuilder();
        r4.append(Build.VERSION.SDK_INT);
        this.osVersion = r4.toString();
        this.deviceModel = Build.MODEL;
        this.devicePlatform = "android";
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.aid = r3;
        this.appVersion = r5;
        this.deviceId = r6;
        this.appName = r7;
        this.ac = r8;
    }

    public Common(long r3, String r5, String r6, String r7, String r8, String r9, String r10) {
        this.os = 0;
        StringBuilder r4 = new StringBuilder();
        r4.append(Build.VERSION.SDK_INT);
        this.osVersion = r4.toString();
        this.deviceModel = Build.MODEL;
        this.devicePlatform = "android";
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.aid = r3;
        this.appVersion = r5;
        this.deviceId = r6;
        this.appName = r7;
        this.ac = r8;
        this.uid = r9;
        this.region = r10;
    }
}
