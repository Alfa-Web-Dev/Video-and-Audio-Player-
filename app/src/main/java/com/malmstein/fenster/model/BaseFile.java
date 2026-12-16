package com.malmstein.fenster.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class BaseFile extends StatusMediaType implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("count")
    int count;

    @SerializedName("file_info")
    FileInfo fileInfo;
    boolean isFindDuplicate;

    @SerializedName("isSaved")
    public boolean isSavedInStatus;

    @SerializedName("position")
    int position;

    public static class FileInfo implements Serializable {
        long bitrate;
        long duration;
        int fileType;
        int height;
        long size;
        int width;

        public FileInfo(int r3, int r4, long r5, long r6, long r7, int r9) {
            this.width = r3;
            this.height = r4;
            this.size = r5;
            this.duration = r6;
            this.fileType = r9;
            this.bitrate = r7;
        }

        public boolean equals(Object r7) {
            if ((r7 instanceof FileInfo) == true) goto L5;
            return false;
        L5:
            FileInfo r8 = (FileInfo) r7;
            if (r8.width == this.width) goto L8;
        L17:
            return false;
        L8:
            if (r8.height != this.height) goto L17;
            if (r8.size != this.size) goto L17;
            if (r8.bitrate != this.bitrate) goto L17;
            if (r8.duration != this.duration) goto L17;
            return true;
        }

        public Long getDuration() {
            return Long.valueOf(this.duration);
        }

        public int getFileType() {
            return this.fileType;
        }

        public Long getSize() {
            return Long.valueOf(this.size);
        }

        public int hashCode() {
            return (int) (13 ^ (((this.size * 37) + ((long) ((this.width + this.height) ^ 21))) + (this.bitrate + this.duration)));
        }

        public void setDuration(long r3) {
            this.duration = r3;
        }
    }

    public BaseFile() {
    }

    public int getCount() {
        return this.count;
    }

    public FileInfo getFileInfo() {
        return this.fileInfo;
    }

    public int getPosition() {
        return this.position;
    }

    public void increment() {
        this.count++;
    }

    public void setCount(int r3) {
        this.count = r3;
    }

    public void setFileInfo(FileInfo r3) {
        this.fileInfo = r3;
    }

    public void setFindDuplicate(boolean r3) {
        this.isFindDuplicate = r3;
    }

    public void setPosition(int r3) {
        this.position = r3;
    }

    public String toString() {
        return "BaseFile{position=" + this.position + ", fileInfo=" + this.fileInfo + ", count=" + this.count + ", isFindDuplicate=" + this.isFindDuplicate + '}';
    }
}
