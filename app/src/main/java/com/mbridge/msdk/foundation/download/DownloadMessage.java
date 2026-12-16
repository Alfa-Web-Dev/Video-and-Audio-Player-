package com.mbridge.msdk.foundation.download;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.GlobalComponent;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.download.utils.ILogger;
import com.mbridge.msdk.foundation.same.net.utils.b;
import com.mbridge.msdk.foundation.tools.q0;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadMessage<T> {
    private static final String TAG = "DownloadMessage";
    private boolean checkMD5;
    private long contentLength;
    private float currentDownloadRate;
    private int downloadRate;
    private DownloadResourceType downloadResourceType;
    private String downloadUrl;
    private Map<String, Object> extraData;
    private int from;
    private String host;
    private boolean isCache;
    private boolean isUseCronet;
    private String md5;
    private int md5VerifyResult;
    private T object;
    private String resourceUrl;
    private String saveFileName;
    private String saveFilePath;

    public DownloadMessage(T r4, String r5, String r6, int r7, DownloadResourceType r8) {
        this.checkMD5 = false;
        this.from = 0;
        this.isUseCronet = false;
        this.md5 = "";
        this.md5VerifyResult = 0;
        this.object = r4;
        this.downloadUrl = r5;
        this.saveFileName = r6;
        this.downloadRate = r7;
        this.downloadResourceType = r8;
        URL r9 = new URL(r5);     // Catch: MalformedURLException -> L5
        this.resourceUrl = r9.getProtocol() + "://" + r9.getHost() + r9.getPath();     // Catch: MalformedURLException -> L5
        ILogger r10 = GlobalComponent.getInstance().getLogger();     // Catch: MalformedURLException -> L5
        StringBuilder r11 = new StringBuilder();     // Catch: MalformedURLException -> L5
        r11.append(" resourceUrl: ");     // Catch: MalformedURLException -> L5
        r11.append(this.resourceUrl);     // Catch: MalformedURLException -> L5
        r10.log(TAG, r11.toString());     // Catch: MalformedURLException -> L5
    L17:
        Uri r12 = Uri.parse(r5);     // Catch: Throwable -> L12
        String r13 = r12.getQueryParameter(ResourceManager.KEY_MD5CHECK);     // Catch: Throwable -> L12
        String r14 = r12.getQueryParameter(ResourceManager.KEY_MD5FILENAME);     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r13) == true) goto L9;
        return;
    L9:
        if (TextUtils.isEmpty(r14) == true) goto L20;
        this.checkMD5 = true;     // Catch: Throwable -> L12
        this.md5 = r14;     // Catch: Throwable -> L12
        return;
    L20:
        return;
    L12:
        th = move-exception;
        GlobalComponent.getInstance().getLogger().log(TAG, th.getMessage());
        return;
    L5:
        this.resourceUrl = "";
        goto L17
    }

    public void addExtra(String r3, Object r4) {
        if (this.extraData != null) goto L5;
        this.extraData = new HashMap(4);
    L5:
        this.extraData.put(r3, r4);
    }

    public boolean canUseCronet() {
        return this.isUseCronet;
    }

    public long getContentLength() {
        return this.contentLength;
    }

    public float getCurrentDownloadRate() {
        return this.currentDownloadRate;
    }

    public int getDownloadRate() {
        return this.downloadRate;
    }

    public DownloadResourceType getDownloadResourceType() {
        return this.downloadResourceType;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public Object getExtra(String r3) {
        Map<String, Object> r4 = this.extraData;
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.containsKey(r3) == true) goto L7;
        return null;
    L7:
        return this.extraData.get(r3);
    }

    public int getFrom() {
        return this.from;
    }

    public String getMd5() {
        return this.md5;
    }

    public int getMd5VerifyResult() {
        return this.md5VerifyResult;
    }

    public T getObject() {
        return this.object;
    }

    public String getResourceUrl() {
        return this.resourceUrl;
    }

    public String getSaveFileName() {
        return this.saveFileName;
    }

    public String getSaveFilePath() {
        return this.saveFilePath;
    }

    public boolean isCache() {
        return this.isCache;
    }

    public boolean isCheckMD5() {
        return this.checkMD5;
    }

    public void setCache(boolean r3) {
        this.isCache = r3;
    }

    public void setCheckMD5(boolean r3) {
        this.checkMD5 = r3;
    }

    public void setContentLength(long r3) {
        this.contentLength = r3;
    }

    public void setCurrentDownloadRate(float r3) {
        this.currentDownloadRate = r3;
    }

    public void setDownloadRate(int r3) {
        this.downloadRate = r3;
    }

    public void setFrom(int r3) {
        this.from = r3;
    }

    public void setMd5(String r3) {
        this.md5 = r3;
    }

    public void setMd5VerifyResult(int r3) {
        this.md5VerifyResult = r3;
    }

    public void setSaveFilePath(String r3) {
        this.saveFilePath = r3;
    }

    public void setUseCronetDownload(int r3) {
        boolean r4 = true;
        if (r3 != 1) goto L5;
    L22:
        this.isUseCronet = r4;     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(this.downloadUrl) == false) goto L12;
        return;
    L12:
        if (TextUtils.isEmpty(this.host) == false) goto L17;
        this.host = new URL(this.downloadUrl).getHost();     // Catch: Throwable -> L14
    L17:
        if (this.isUseCronet == false) goto L25;
        b.a(this.host);     // Catch: Throwable -> L14
        return;
    L25:
        return;
    L14:
        th = move-exception;
        q0.b(TAG, th.getMessage());
        return;
    L5:
        if (r3 == 2) goto L22;
        r4 = false;
        goto L22
    }
}
