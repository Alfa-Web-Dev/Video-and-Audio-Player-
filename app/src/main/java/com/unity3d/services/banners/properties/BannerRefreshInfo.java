package com.unity3d.services.banners.properties;

import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class BannerRefreshInfo {
    private static BannerRefreshInfo instance;
    private HashMap<String, Integer> _refreshRateMap;

    public BannerRefreshInfo() {
        this._refreshRateMap = new HashMap();
    }

    public static BannerRefreshInfo getInstance() {
        if (instance != null) goto L6;
        instance = new BannerRefreshInfo();
    L6:
        return instance;
    }

    public synchronized Integer getRefreshRate(String r3) {
        monitor-enter(this);
        Integer r4 = this._refreshRateMap.get(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void setRefreshRate(String r3, Integer r4) {
        monitor-enter(this);
        this._refreshRateMap.put(r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
