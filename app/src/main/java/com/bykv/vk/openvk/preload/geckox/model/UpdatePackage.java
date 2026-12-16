package com.bykv.vk.openvk.preload.geckox.model;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.a.a;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class UpdatePackage {
    private String accessKey;
    private String channel;
    private int channelIndex;
    private Content content;
    private String groupName;
    private long localVersion;
    private int packageType;
    private long version;

    public static class Content {
        private Package fullPackage;
        private Package patch;
        private Strategy strategy;

        public Content() {
        }

        static /* synthetic */ Package access$000(Content r3) {
            return r3.fullPackage;
        }

        static /* synthetic */ Package access$002(Content r3, Package r4) {
            r3.fullPackage = r4;
            return r4;
        }

        static /* synthetic */ Package access$100(Content r3) {
            return r3.patch;
        }

        static /* synthetic */ Package access$102(Content r3, Package r4) {
            r3.patch = r4;
            return r4;
        }

        static /* synthetic */ Strategy access$200(Content r3) {
            return r3.strategy;
        }

        static /* synthetic */ Strategy access$202(Content r3, Strategy r4) {
            r3.strategy = r4;
            return r4;
        }

        public Content fromJson(JSONObject r5) {
            if (r5 != null) goto L21;
        L19:
            return this;
        L21:
            if (r5.has("package") == false) goto L10;
            JSONObject r3 = r5.optJSONObject("package");     // Catch: Throwable -> L20
            if (r3 == null) goto L10;
            Package r4 = new Package();     // Catch: Throwable -> L20
            this.fullPackage = r4;     // Catch: Throwable -> L20
            r4.fromJson(r3);     // Catch: Throwable -> L20
        L10:
            if (r5.has("patch") == false) goto L15;
            JSONObject r6 = r5.optJSONObject("patch");     // Catch: Throwable -> L20
            if (r6 == null) goto L15;
            Package r7 = new Package();     // Catch: Throwable -> L20
            this.patch = r7;     // Catch: Throwable -> L20
            r7.fromJson(r6);     // Catch: Throwable -> L20
        L15:
            if (r5.has("strategies") == false) goto L19;
            JSONObject r8 = r5.optJSONObject("strategies");     // Catch: Throwable -> L20
            if (r8 == null) goto L19;
            Strategy r9 = new Strategy();     // Catch: Throwable -> L20
            this.strategy = r9;     // Catch: Throwable -> L20
            r9.fromJson(r8);     // Catch: Throwable -> L20
            goto L19
        }
    }

    public static final class FileType {
        public static final int COMPRESSED_FILE = 0;
        public static final int MY_ARCHIVE_FILE = 2;
        public static final int UNCOMPRESSED_FILE = 1;

        public FileType() {
        }
    }

    public static class Package {
        long id;
        long length;
        String md5;

        @Deprecated
        String url;
        List<String> urlList;

        public Package() {
        }

        public Package fromJson(JSONObject r8) {
            if (r8 != null) goto L29;
        L27:
            return this;
        L29:
            if (r8.has("id") == false) goto L9;
            this.id = r8.optLong("id");     // Catch: Throwable -> L28
        L9:
            if (r8.has("url") == false) goto L12;
            this.url = (String) a.a(r8, "url", String.class);     // Catch: Throwable -> L28
        L12:
            if (r8.has("url_list") == false) goto L22;
            JSONArray r3 = r8.optJSONArray("url_list");     // Catch: Throwable -> L28
            if (r3 == null) goto L22;
            if (r3.length() <= 0) goto L22;
            this.urlList = new ArrayList();     // Catch: Throwable -> L28
            int r4 = 0;
        L19:
            if (r4 >= r3.length()) goto L22;
            this.urlList.add(r3.optString(r4));     // Catch: Throwable -> L28
            r4 = r4 + 1;     // Catch: Throwable -> L28
        L22:
            if (r8.has("md5") == false) goto L25;
            this.md5 = (String) a.a(r8, "md5", String.class);     // Catch: Throwable -> L28
        L25:
            if (r8.has("size") == false) goto L27;
            this.length = r8.optLong("size");     // Catch: Throwable -> L28
            goto L27
        }

        public long getId() {
            return this.id;
        }

        public long getLength() {
            return this.length;
        }

        public String getMd5() {
            return this.md5;
        }

        public String getUrl() {
            return this.url;
        }

        public List<String> getUrlList() {
            return this.urlList;
        }

        public void setId(int r3) {
            this.id = r3;
        }

        public void setMd5(String r3) {
            this.md5 = r3;
        }

        public void setUrl(String r3) {
            this.url = r3;
        }

        public void setUrlList(List<String> r3) {
            this.urlList = r3;
        }

        public String toString() {
            return "Package{url='" + this.url + "', md5='" + this.md5 + "'}";
        }

        public Package(int r3, List<String> r4, String r5) {
            this.id = r3;
            this.urlList = r4;
            this.md5 = r5;
        }
    }

    public static class Strategy {
        private boolean deleteIfFail;
        private boolean deleteOldPackageBeforeDownload;
        private boolean needUnzip;

        public Strategy() {
        }

        public Strategy fromJson(JSONObject r5) {
            if (r5 != null) goto L15;
        L13:
            return this;
        L15:
            if (r5.has("del_if_download_failed") == false) goto L8;
            this.deleteIfFail = r5.optBoolean("del_if_download_failed");     // Catch: Throwable -> L14
        L8:
            if (r5.has("del_old_pkg_before_download") == false) goto L11;
            this.deleteOldPackageBeforeDownload = r5.optBoolean("del_old_pkg_before_download");     // Catch: Throwable -> L14
        L11:
            if (r5.has("need_unzip") == false) goto L13;
            this.needUnzip = r5.optBoolean("need_unzip");     // Catch: Throwable -> L14
            goto L13
        }

        public boolean isDeleteIfFail() {
            return this.deleteIfFail;
        }

        public boolean isDeleteOldPackageBeforeDownload() {
            return this.deleteOldPackageBeforeDownload;
        }

        public boolean isNeedUnzip() {
            return this.needUnzip;
        }

        public void setDeleteIfFail(boolean r3) {
            this.deleteIfFail = r3;
        }

        public void setDeleteOldPackageBeforeDownload(boolean r3) {
            this.deleteOldPackageBeforeDownload = r3;
        }

        public void setNeedUnzip(boolean r3) {
            this.needUnzip = r3;
        }

        public Strategy(int r3) {
            boolean r4 = true;
            if (r3 == 1) goto L6;
            r4 = false;
        L6:
            this.deleteIfFail = r4;
        }
    }

    public UpdatePackage() {
    }

    private static boolean isInvalidName(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return true;
    L6:
        if (r3.contains("../") == false) goto L8;
    L14:
        return true;
    L8:
        if (r3.contains("/") == true) goto L14;
        if (r3.contains("..") == true) goto L14;
        return false;
    }

    public UpdatePackage fromJson(JSONObject r11) {
        if (r11 != null) goto L35;
    L33:
        return this;
    L35:
        if (r11.has("group_name") == false) goto L9;
        this.groupName = (String) a.a(r11, "group_name", String.class);     // Catch: Throwable -> L34
    L9:
        if (r11.has("channel_index") == false) goto L12;
        this.channelIndex = r11.optInt("channel_index");     // Catch: Throwable -> L34
    L12:
        if (r11.has("package_version") == false) goto L15;
        this.version = r11.optLong("package_version");     // Catch: Throwable -> L34
    L15:
        if (r11.has("channel") == false) goto L20;
        String r4 = (String) a.a(r11, "channel", String.class);     // Catch: Throwable -> L34
        if (isInvalidName(r4) == true) goto L20;
        this.channel = r4;     // Catch: Throwable -> L34
    L20:
        if (r11.has(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT) == false) goto L25;
        JSONObject r3 = r11.optJSONObject(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);     // Catch: Throwable -> L34
        if (r3 == null) goto L25;
        Content r5 = new Content();     // Catch: Throwable -> L34
        this.content = r5;     // Catch: Throwable -> L34
        r5.fromJson(r3);     // Catch: Throwable -> L34
    L25:
        if (r11.has("localVersion") == false) goto L28;
        this.localVersion = r11.optLong("localVersion");     // Catch: Throwable -> L34
    L28:
        if (r11.has("accessKey") == false) goto L31;
        this.accessKey = (String) a.a(r11, "accessKey", String.class);     // Catch: Throwable -> L34
    L31:
        if (r11.has("package_type") == false) goto L33;
        this.packageType = r11.optInt("package_type");     // Catch: Throwable -> L34
        goto L33
    }

    public String getAccessKey() {
        return this.accessKey;
    }

    public String getChannel() {
        if (isInvalidName(this.channel) == false) goto L7;
        return null;
    L7:
        return this.channel;
    }

    public int getChannelIndex() {
        return this.channelIndex;
    }

    public Package getFullPackage() {
        return Content.access$000(this.content);
    }

    public String getGroupName() {
        return this.groupName;
    }

    public long getLocalVersion() {
        return this.localVersion;
    }

    public int getPackageType() {
        return this.packageType;
    }

    public Package getPatch() {
        return Content.access$100(this.content);
    }

    public Strategy getStrategy() {
        return Content.access$200(this.content);
    }

    public long getVersion() {
        return this.version;
    }

    public boolean isFullUpdate() {
        if (getFullPackage() != null) goto L5;
        return false;
    L5:
        if (getFullPackage().getUrlList().size() <= 0) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean isPatchUpdate() {
        if (getPatch() != null) goto L5;
        return false;
    L5:
        if (getPatch().getUrlList().size() <= 0) goto L10;
        return true;
    L10:
        return false;
    }

    public void setAccessKey(String r3) {
        this.accessKey = r3;
    }

    public void setChannel(String r3) {
        if (isInvalidName(r3) == false) goto L5;
        return;
    L5:
        this.channel = r3;
    }

    public void setChannelIndex(int r3) {
        this.channelIndex = r3;
    }

    public void setFullPackage(Package r3) {
        Content.access$002(this.content, r3);
    }

    public void setGroupName(String r3) {
        this.groupName = r3;
    }

    public void setLocalVersion(long r3) {
        this.localVersion = r3;
    }

    public void setPatch(Package r3) {
        Content.access$102(this.content, r3);
    }

    public void setStrategy(Strategy r3) {
        Content.access$202(this.content, r3);
    }

    public void setVersion(long r3) {
        this.version = r3;
    }

    public String toString() {
        return "UpdatePackage{version=" + this.version + ", channel='" + this.channel + "', content=" + this.content + ", packageType=" + this.packageType + '}';
    }

    public UpdatePackage(long r3, String r4, Package r5, Package r6) {
        this.version = r3;
        this.channel = r4;
        Content r7 = new Content();
        this.content = r7;
        Content.access$002(r7, r5);
        Content.access$102(this.content, r6);
    }
}
