package com.malmstein.fenster.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.gson.annotations.SerializedName;
import com.rocks.themelibrary.MyLogsKt;
import java.io.File;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class VideoFolderinfo implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("bucket_id")
    public String bucket_id;

    @SerializedName("createdTime")
    public Long createdTime;

    @SerializedName(TypedValues.TransitionType.S_DURATION)
    public long duration;

    @SerializedName("duration2")
    public long duration2;

    @SerializedName("fileCount")
    public String fileCount;

    @SerializedName("fileSize")
    public long fileSize;

    @SerializedName("folderName")
    public String folderName;

    @SerializedName("folderPath")
    public String folderPath;
    public transient boolean isSelected;

    @SerializedName("last_modified")
    public long last_modified;

    @SerializedName("newFileCount")
    public String newFileCount;

    @SerializedName(ViewHierarchyConstants.TAG_KEY)
    public String newTag;

    @SerializedName("resolutionFlags")
    public String resolutionFlags;

    @SerializedName("thumbnailPath")
    public String thumbnailPath;

    @SerializedName("thumbnailPath2")
    public String thumbnailPath2;

    public VideoFolderinfo() {
        this.newTag = "";
        this.resolutionFlags = "";
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L31:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L31;
        VideoFolderinfo r8 = (VideoFolderinfo) r7;
        if (Objects.equals(this.folderPath, r8.folderPath) == false) goto L31;
        if (Objects.equals(this.folderName, r8.folderName) == false) goto L31;
        if (Objects.equals(this.fileCount, r8.fileCount) == false) goto L31;
        if (this.fileSize != r8.fileSize) goto L31;
        if (this.last_modified != r8.last_modified) goto L31;
        if (Objects.equals(this.bucket_id, r8.bucket_id) == false) goto L31;
        if (Objects.equals(this.newTag, r8.newTag) == false) goto L31;
        if (Objects.equals(this.createdTime, r8.createdTime) == false) goto L31;
        if (Objects.equals(this.thumbnailPath, r8.thumbnailPath) == false) goto L31;
        if (Objects.equals(this.newFileCount, r8.newFileCount) == false) goto L31;
        return true;
    }

    public String getCreatedDateFormat() {
        File r3 = new File(this.folderPath);
        return new SimpleDateFormat("yyyy-MM-dd").format(Long.valueOf(r3.lastModified()));
    }

    public Long getCreatedTime() {
        Long r3 = Long.valueOf(this.last_modified);     // Catch: Exception -> L4
        this.createdTime = r3;     // Catch: Exception -> L4
        return r3;
    L4:
        e = move-exception;
        MyLogsKt.a(new Throwable("Failed to get create time", e));
        return 0L;
    }

    public List<File> getFiles() {
        String r3 = this.folderName;     // Catch: Exception -> L17
        if (r3 != null) goto L6;
    L19:
        return null;
    L6:
        if (r3.trim().length() <= 0) goto L19;
        if (this.folderPath == null) goto L19;
        File r4 = new File(this.folderName);     // Catch: Exception -> L17
        if (r4.isDirectory() == false) goto L19;
        if (r4.exists() == false) goto L19;
        if (r4.canRead() == false) goto L19;
        return Arrays.asList(r4.listFiles());
    L17:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public String getFolderName() {
        return this.folderName;
    }

    public String getNewTag() {
        return this.newTag;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.folderName, this.folderPath, this.fileCount, Long.valueOf(this.fileSize), Long.valueOf(this.last_modified), this.bucket_id, this.newTag, this.createdTime, this.thumbnailPath, this.newFileCount});
    }

    public String toString() {
        return "VideoFolderinfo{folderName='" + this.folderName + "', folderPath='" + this.folderPath + "', fileCount='" + this.fileCount + "', fileSize=" + this.fileSize + ", last_modified=" + this.last_modified + ", bucket_id=" + this.bucket_id + '}';
    }
}
