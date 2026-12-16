package com.mbridge.msdk.foundation.download.database;

import android.content.ContentValues;
import android.database.Cursor;
import com.mbridge.msdk.foundation.download.DownloadResourceType;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadModel {
    public static final String CREATE_TABLE = "CREATE TABLE IF NOT EXISTS download_record( id INTEGER PRIMARY KEY AUTOINCREMENT,download_id TEXT,download_url TEXT, resource_url TEXT,etag TEXT, director_path TEXT, file_name TEXT, total_bytes INTEGER, downloaded_bytes INTEGER, last_modified_time INTEGER,download_rate INTEGER,usage_counter INTEGER,download_resource_type INTEGER,from_where INTEGER)";
    public static final String DIRECTORY_PATH = "director_path";
    public static final String DOWNLOADED_BYTES = "downloaded_bytes";
    public static final String DOWNLOAD_ID = "download_id";
    public static final String DOWNLOAD_RATE = "download_rate";
    public static final String DOWNLOAD_RESOURCE_TYPE = "download_resource_type";
    public static final String DOWNLOAD_URL = "download_url";
    public static final String ETAG = "etag";
    public static final String FILE_NAME = "file_name";
    public static final String ID = "id";
    public static final String LAST_MODIFIED_TIME = "last_modified_time";
    public static final String RESOURCE_FROM = "from_where";
    public static final String RESOURCE_URL = "resource_url";
    public static final String TABLE_NAME = "download_record";
    public static final String TOTAL_BYTES = "total_bytes";
    public static final String USAGE_COUNTER = "usage_counter";
    private String downloadId;
    private int downloadRate;
    private DownloadResourceType downloadResourceType;
    private String downloadUrl;
    private long downloadedBytes;
    private String etag;
    private int from;
    private long lastModifiedTime;
    private String resourceUrl;
    private String saveDirectorPath;
    private String saveFileName;
    private long totalBytes;
    private long unZipResourceByte;
    private String unZipResourceDirectory;
    private int usageCounter;

    private DownloadModel() {
    }

    public static DownloadModel create(String r3, String r4, String r5, String r6, String r7, String r8, long r9, long r10, int r11, int r12, DownloadResourceType r13, int r14) {
        DownloadModel r15 = new DownloadModel();
        r15.setDownloadId(r3);
        r15.setDownloadUrl(r4);
        r15.setResourceUrl(r5);
        r15.setEtag(r6);
        r15.setSaveDirectorPath(r7);
        r15.setSaveFileName(r8);
        r15.setDownloadedBytes(r10);
        r15.setTotalBytes(r9);
        r15.setLastModifiedTime(System.currentTimeMillis());
        r15.setUsageCounter(r12);
        r15.setDownloadRate(r11);
        r15.setDownloadResourceType(r13);
        r15.setUnZipResourceDirectory(null);
        r15.setUnZipResourceByte(0);
        r15.setFrom(r14);
        return r15;
    }

    public String getDownloadId() {
        return this.downloadId;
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

    public long getDownloadedBytes() {
        return this.downloadedBytes;
    }

    public String getEtag() {
        return this.etag;
    }

    public int getFrom() {
        return this.from;
    }

    public long getLastModifiedTime() {
        return this.lastModifiedTime;
    }

    public String getResourceUrl() {
        return this.resourceUrl;
    }

    public String getSaveDirectorPath() {
        return this.saveDirectorPath;
    }

    public String getSaveFileName() {
        return this.saveFileName;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public long getUnZipResourceByte() {
        return this.unZipResourceByte;
    }

    public String getUnZipResourceDirectory() {
        return this.unZipResourceDirectory;
    }

    public int getUsageCounter() {
        return this.usageCounter;
    }

    public void setDownloadId(String r3) {
        this.downloadId = r3;
    }

    public void setDownloadRate(int r3) {
        this.downloadRate = r3;
    }

    public void setDownloadResourceType(DownloadResourceType r3) {
        this.downloadResourceType = r3;
    }

    public void setDownloadUrl(String r3) {
        this.downloadUrl = r3;
    }

    public void setDownloadedBytes(long r3) {
        this.downloadedBytes = r3;
    }

    public void setEtag(String r3) {
        this.etag = r3;
    }

    public void setFrom(int r3) {
        this.from = r3;
    }

    public void setLastModifiedTime(long r3) {
        this.lastModifiedTime = r3;
    }

    public void setResourceUrl(String r3) {
        this.resourceUrl = r3;
    }

    public void setSaveDirectorPath(String r3) {
        this.saveDirectorPath = r3;
    }

    public void setSaveFileName(String r3) {
        this.saveFileName = r3;
    }

    public void setTotalBytes(long r3) {
        this.totalBytes = r3;
    }

    public void setUnZipResourceByte(long r3) {
        this.unZipResourceByte = r3;
    }

    public void setUnZipResourceDirectory(String r3) {
        this.unZipResourceDirectory = r3;
    }

    public void setUsageCounter(int r3) {
        this.usageCounter = r3;
    }

    public static DownloadModel create(String r3, String r4, String r5, String r6, String r7, String r8, long r9, long r10, int r11, int r12, DownloadResourceType r13) {
        DownloadModel r14 = new DownloadModel();
        r14.setDownloadId(r3);
        r14.setDownloadUrl(r4);
        r14.setResourceUrl(r5);
        r14.setEtag(r6);
        r14.setSaveDirectorPath(r7);
        r14.setSaveFileName(r8);
        r14.setDownloadedBytes(r10);
        r14.setTotalBytes(r9);
        r14.setLastModifiedTime(System.currentTimeMillis());
        r14.setUsageCounter(r12);
        r14.setDownloadRate(r11);
        r14.setDownloadResourceType(r13);
        r14.setUnZipResourceDirectory(null);
        r14.setUnZipResourceByte(0);
        r14.setFrom(0);
        return r14;
    }

    public static DownloadModel create(Cursor r3) {
        DownloadModel r4 = new DownloadModel();
        r4.setDownloadId(r3.getString(r3.getColumnIndex(DOWNLOAD_ID)));
        r4.setDownloadUrl(r3.getString(r3.getColumnIndex(DOWNLOAD_URL)));
        r4.setResourceUrl(r3.getString(r3.getColumnIndex(RESOURCE_URL)));
        r4.setEtag(r3.getString(r3.getColumnIndex(ETAG)));
        r4.setSaveDirectorPath(r3.getString(r3.getColumnIndex(DIRECTORY_PATH)));
        r4.setSaveFileName(r3.getString(r3.getColumnIndex(FILE_NAME)));
        r4.setTotalBytes(r3.getLong(r3.getColumnIndex(TOTAL_BYTES)));
        r4.setDownloadedBytes(r3.getLong(r3.getColumnIndex(DOWNLOADED_BYTES)));
        r4.setLastModifiedTime(r3.getLong(r3.getColumnIndex(LAST_MODIFIED_TIME)));
        r4.setDownloadRate(r3.getInt(r3.getColumnIndex(DOWNLOAD_RATE)));
        r4.setUsageCounter(r3.getInt(r3.getColumnIndex(USAGE_COUNTER)));
        r4.setDownloadResourceType(DownloadResourceType.getDownloadResourceType(r3.getInt(r3.getColumnIndex(DOWNLOAD_RESOURCE_TYPE))));
        r4.setFrom(r3.getInt(r3.getColumnIndex(RESOURCE_FROM)));
        return r4;
    }

    public static ContentValues create(DownloadModel r3) {
        ContentValues r4 = new ContentValues();
        r4.put(DOWNLOAD_ID, r3.getDownloadId());
        r4.put(DOWNLOAD_URL, r3.getDownloadUrl());
        r4.put(RESOURCE_URL, r3.getResourceUrl());
        r4.put(ETAG, r3.getEtag());
        r4.put(DIRECTORY_PATH, r3.getSaveDirectorPath());
        r4.put(FILE_NAME, r3.getSaveFileName());
        r4.put(TOTAL_BYTES, Long.valueOf(r3.getTotalBytes()));
        r4.put(DOWNLOADED_BYTES, Long.valueOf(r3.getDownloadedBytes()));
        r4.put(LAST_MODIFIED_TIME, Long.valueOf(r3.getLastModifiedTime()));
        r4.put(DOWNLOAD_RATE, Integer.valueOf(r3.getDownloadRate()));
        r4.put(USAGE_COUNTER, Integer.valueOf(r3.getUsageCounter()));
        r4.put(DOWNLOAD_RESOURCE_TYPE, Integer.valueOf(r3.getDownloadResourceType().resourceType));
        r4.put(RESOURCE_FROM, Integer.valueOf(r3.getFrom()));
        return r4;
    }
}
