package com.bykv.vk.openvk.preload.geckox.statistic.model;

import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class StatisticModel {
    public Common common;
    public List<PackageStatisticModel> packages;

    public static class PackageStatisticModel {
        public String ac;
        public String accessKey;
        public Long activeCheckDuration;
        public Long applyDuration;
        public String channel;
        public Long cleanDuration;
        public Integer cleanStrategy;
        public Integer cleanType;
        public Long downloadDuration;
        public List<DownloadFailRecords> downloadFailRecords;
        public Integer downloadRetryTimes;
        public String downloadUrl;
        public String errCode;
        public String errMsg;
        public String groupName;
        public Long id;
        public String logId;
        public Long patchId;
        public Integer statsType;

        public static class DownloadFailRecords {
            public String domain;
            public String reason;

            public DownloadFailRecords(String r3, String r4) {
                this.domain = r3;
                this.reason = r4;
            }

            public JSONObject toJson() {
                JSONObject r3 = new JSONObject();     // Catch: Throwable -> L4
                r3.put("domain", this.domain);     // Catch: Throwable -> L4
                r3.put("reason", this.reason);     // Catch: Throwable -> L4
                return r3;
            L4:
                return null;
            }
        }

        public PackageStatisticModel() {
        }

        public JSONObject toJson() {
            JSONObject r3 = new JSONObject();     // Catch: Throwable -> L13
            r3.put("id", this.id);     // Catch: Throwable -> L13
            r3.put("stats_type", this.statsType);     // Catch: Throwable -> L13
            r3.put("patch_id", this.patchId);     // Catch: Throwable -> L13
            r3.put("err_code", this.errCode);     // Catch: Throwable -> L13
            r3.put("err_msg", this.errMsg);     // Catch: Throwable -> L13
            r3.put("channel", this.channel);     // Catch: Throwable -> L13
            r3.put("access_key", this.accessKey);     // Catch: Throwable -> L13
            r3.put("group_name", this.groupName);     // Catch: Throwable -> L13
            r3.put(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, this.ac);     // Catch: Throwable -> L13
            r3.put("download_retry_times", this.downloadRetryTimes);     // Catch: Throwable -> L13
            r3.put(DownloadModel.DOWNLOAD_URL, this.downloadUrl);     // Catch: Throwable -> L13
            List<DownloadFailRecords> r4 = this.downloadFailRecords;     // Catch: Throwable -> L13
            if (r4 != null) goto L5;
        L11:
            r3.put("log_id", this.logId);     // Catch: Throwable -> L13
            r3.put("download_duration", this.downloadDuration);     // Catch: Throwable -> L13
            r3.put("active_check_duration", this.activeCheckDuration);     // Catch: Throwable -> L13
            r3.put("apply_duration", this.applyDuration);     // Catch: Throwable -> L13
            r3.put("clean_type", this.cleanType);     // Catch: Throwable -> L13
            r3.put("clean_strategy", this.cleanStrategy);     // Catch: Throwable -> L13
            r3.put("clean_duration", this.cleanDuration);     // Catch: Throwable -> L13
            return r3;
        L5:
            if (r4.isEmpty() == true) goto L11;
            JSONArray r5 = new JSONArray();     // Catch: Throwable -> L13
            Iterator<DownloadFailRecords> r6 = this.downloadFailRecords.iterator();     // Catch: Throwable -> L13
        L8:
            if (r6.hasNext() == false) goto L10;
            r5.put(r6.next().toJson());     // Catch: Throwable -> L13
            goto L8
        L10:
            r3.put("download_fail_records", r5);     // Catch: Throwable -> L13
        L13:
            return null;
        }
    }

    public StatisticModel() {
        this.packages = new ArrayList();
    }

    public String toJson() {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L14
        Common r4 = this.common;     // Catch: Throwable -> L14
        if (r4 == null) goto L6;
        r3.put("common", r4.toJson());     // Catch: Throwable -> L14
    L6:
        if (this.packages == null) goto L12;
        JSONArray r5 = new JSONArray();     // Catch: Throwable -> L14
        Iterator<PackageStatisticModel> r6 = this.packages.iterator();     // Catch: Throwable -> L14
    L9:
        if (r6.hasNext() == false) goto L11;
        r5.put(r6.next().toJson());     // Catch: Throwable -> L14
        goto L9
    L11:
        r3.put("packages", r5);     // Catch: Throwable -> L14
    L12:
        return r3.toString();
    L14:
        return null;
    }
}
