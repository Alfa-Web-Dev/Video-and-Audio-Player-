package com.bykv.vk.openvk.preload.falconx.statistic;

import android.os.SystemClock;
import com.bykv.vk.openvk.preload.falconx.a.a;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class InterceptorModel {
    public String ac;
    public String accessKey;
    public String channel;
    public String errCode;
    public String errMsg;
    public String logId;
    public String mimeType;
    public Long offlineDuration;
    public String offlineRule;
    public Integer offlineStatus;
    public Long onlineDuration;
    public String pageUrl;
    public Long pkgVersion;
    public String resRootDir;
    public Long startTime;
    public String url;

    public InterceptorModel() {
        this.startTime = Long.valueOf(SystemClock.uptimeMillis());
    }

    public InterceptorModel fromJson(String r20) {
        JSONObject r3 = new JSONObject(r20);     // Catch: Throwable -> L54
        if (r3.has(DownloadModel.RESOURCE_URL) == false) goto L8;
        this.url = (String) a.a(r3, DownloadModel.RESOURCE_URL, String.class);     // Catch: Throwable -> L54
    L8:
        if (r3.has("access_key") == false) goto L11;
        this.accessKey = (String) a.a(r3, "access_key", String.class);     // Catch: Throwable -> L54
    L11:
        if (r3.has("channel") == false) goto L14;
        this.channel = (String) a.a(r3, "channel", String.class);     // Catch: Throwable -> L54
    L14:
        if (r3.has("mime_type") == false) goto L17;
        this.mimeType = (String) a.a(r3, "mime_type", String.class);     // Catch: Throwable -> L54
    L17:
        if (r3.has("offline_status") == false) goto L21;
        this.offlineStatus = (Integer) a.a(r3, "offline_status", Integer.class);     // Catch: Throwable -> L54
    L21:
        if (r3.has("offline_duration") == false) goto L24;
        this.offlineDuration = (Long) a.a(r3, "offline_duration", Long.class);     // Catch: Throwable -> L54
    L24:
        if (r3.has(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME) == false) goto L27;
        this.ac = (String) a.a(r3, CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, String.class);     // Catch: Throwable -> L54
    L27:
        if (r3.has("offline_rule") == false) goto L30;
        this.offlineRule = (String) a.a(r3, "offline_rule", String.class);     // Catch: Throwable -> L54
    L30:
        if (r3.has("err_code") == false) goto L33;
        this.errCode = (String) a.a(r3, "err_code", String.class);     // Catch: Throwable -> L54
    L33:
        if (r3.has("err_msg") == false) goto L36;
        this.errMsg = (String) a.a(r3, "err_msg", String.class);     // Catch: Throwable -> L54
    L36:
        if (r3.has("pkg_version") == false) goto L39;
        this.pkgVersion = (Long) a.a(r3, "pkg_version", Long.class);     // Catch: Throwable -> L54
    L39:
        if (r3.has("online_duration") == false) goto L42;
        this.onlineDuration = (Long) a.a(r3, "online_duration", Long.class);     // Catch: Throwable -> L54
    L42:
        if (r3.has("res_root_dir") == false) goto L45;
        this.resRootDir = (String) a.a(r3, "res_root_dir", String.class);     // Catch: Throwable -> L54
    L45:
        if (r3.has("log_id") == false) goto L48;
        this.logId = (String) a.a(r3, "log_id", String.class);     // Catch: Throwable -> L54
    L48:
        if (r3.has("startTime") == false) goto L51;
        this.startTime = (Long) a.a(r3, "startTime", Long.class);     // Catch: Throwable -> L54
    L51:
        if (r3.has("page_url") == false) goto L53;
        this.pageUrl = (String) a.a(r3, "page_url", String.class);     // Catch: Throwable -> L54
    L53:
        return this;
    }

    public void loadFinish(boolean r5) {
        if (r5 == false) goto L5;
        this.offlineDuration = Long.valueOf(SystemClock.uptimeMillis() - this.startTime.longValue());
        this.offlineStatus = 1;
        return;
    L5:
        this.offlineStatus = 0;
    }

    public void setErrorCode(String r3) {
        this.errCode = r3;
    }

    public void setErrorMsg(String r3) {
        this.errMsg = r3;
    }

    public String toJson() {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L4
        r3.put(DownloadModel.RESOURCE_URL, this.url);     // Catch: Throwable -> L4
        r3.put("access_key", this.accessKey);     // Catch: Throwable -> L4
        r3.put("channel", this.channel);     // Catch: Throwable -> L4
        r3.put("mime_type", this.mimeType);     // Catch: Throwable -> L4
        r3.put("offline_status", this.offlineStatus);     // Catch: Throwable -> L4
        r3.put("offline_duration", this.offlineDuration);     // Catch: Throwable -> L4
        r3.put(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, this.ac);     // Catch: Throwable -> L4
        r3.put("offline_rule", this.offlineRule);     // Catch: Throwable -> L4
        r3.put("err_code", this.errCode);     // Catch: Throwable -> L4
        r3.put("err_msg", this.errMsg);     // Catch: Throwable -> L4
        r3.put("pkg_version", this.pkgVersion);     // Catch: Throwable -> L4
        r3.put("online_duration", this.onlineDuration);     // Catch: Throwable -> L4
        r3.put("res_root_dir", this.resRootDir);     // Catch: Throwable -> L4
        r3.put("log_id", this.logId);     // Catch: Throwable -> L4
        r3.put("startTime", this.startTime);     // Catch: Throwable -> L4
        r3.put("page_url", this.pageUrl);     // Catch: Throwable -> L4
        return r3.toString();
    L4:
        return null;
    }
}
