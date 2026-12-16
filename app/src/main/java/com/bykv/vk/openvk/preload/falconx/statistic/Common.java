package com.bykv.vk.openvk.preload.falconx.statistic;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public class Common {
    public String appVersion;
    public String deviceId;
    public String deviceModel;
    public int os;
    public String region;
    public String sdkVersion;

    public Common() {
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.deviceModel = Build.MODEL;
        this.os = 0;
    }
}
