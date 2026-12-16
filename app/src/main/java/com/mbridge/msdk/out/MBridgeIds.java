package com.mbridge.msdk.out;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeIds implements Serializable, NoProGuard {
    private String bidToken;
    private String contextId;
    private boolean isCache;
    private String placementId;
    private String requestId;
    private String unitId;

    public MBridgeIds() {
        this.bidToken = "";
        this.isCache = false;
    }

    public String getBidToken() {
        if (TextUtils.isEmpty(this.bidToken) == false) goto L6;
        this.bidToken = "";
    L6:
        return this.bidToken;
    }

    public String getContextId() {
        return this.contextId;
    }

    public String getPlacementId() {
        return this.placementId;
    }

    public String getRequestId() {
        if (TextUtils.isEmpty(this.requestId) == false) goto L7;
        return "";
    L7:
        return this.requestId;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public boolean isCache() {
        return this.isCache;
    }

    public void setBidToken(String r3) {
        this.bidToken = r3;
    }

    public void setCache(boolean r3) {
        this.isCache = r3;
    }

    public void setContextId(String r3) {
        this.contextId = r3;
    }

    public void setPlacementId(String r3) {
        this.placementId = r3;
    }

    public void setRequestId(String r3) {
        this.requestId = r3;
    }

    public void setUnitId(String r3) {
        this.unitId = r3;
    }

    @NonNull
    public String toString() {
        return "MBridgeIds{placementId='" + this.placementId + "', unitId='" + this.unitId + "', bidToken='" + this.bidToken + "'}";
    }

    public MBridgeIds(String r3, String r4) {
        this.bidToken = "";
        this.isCache = false;
        this.placementId = r3;
        this.unitId = r4;
    }

    public MBridgeIds(String r3, String r4, String r5) {
        this.bidToken = "";
        this.isCache = false;
        this.placementId = r3;
        this.unitId = r4;
        this.requestId = r5;
    }
}
