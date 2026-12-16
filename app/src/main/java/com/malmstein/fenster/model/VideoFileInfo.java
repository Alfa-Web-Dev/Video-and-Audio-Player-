package com.malmstein.fenster.model;

import android.net.Uri;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.malmstein.fenster.activity.MyApplication;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.rocks.themelibrary.R;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes5.dex */
public class VideoFileInfo extends BaseFile implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("createdTime")
    public long createdTime;
    public String fileLocation;

    @SerializedName(DownloadModel.FILE_NAME)
    public String file_name;

    @SerializedName("file_path")
    public String file_path;

    @SerializedName("isDirectory")
    public boolean isDirectory;
    public boolean isFav;
    public boolean isSelected;

    @SerializedName("last_duration")
    public Long lastPlayedDuration;

    @SerializedName("newTag")
    public String newTag;

    @SerializedName("playingTime")
    public long playingTime;

    @SerializedName("recentTag")
    public String recentTag;

    @SerializedName("resolution")
    public String resolution;

    @SerializedName("row_id")
    public long row_ID;

    @SerializedName("uri")
    public transient Uri uri;

    public VideoFileInfo() {
        this.row_ID = 0;
        this.lastPlayedDuration = 0L;
        this.newTag = "";
        this.resolution = "";
        this.recentTag = "";
        this.uri = null;
        this.playingTime = 0;
    }

    public static long getSerialVersionUID() {
        return 1;
    }

    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        r3.defaultReadObject();
        String r4 = r3.readUTF();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.isEmpty() == true) goto L9;
        this.uri = Uri.parse(r4);
        return;
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.defaultWriteObject();
        Uri r4 = this.uri;
        if (r4 == null) goto L5;
        String r5 = r4.toString();
    L6:
        r3.writeUTF(r5);
        return;
    L5:
        r5 = "";
        goto L6
    }

    public boolean equals(Object r3) {
        if (this.isFindDuplicate == false) goto L7;
        return ((VideoFileInfo) r3).getFileInfo().equals(getFileInfo());
    L7:
        return this.file_path.equalsIgnoreCase(((VideoFileInfo) r3).file_path);
    }

    public String getCreatedDateFormat() {
    L8:
        return "N/A";
    L3:
        if (TextUtils.isEmpty(this.recentTag) == false) goto L5;
        File r3 = new File(this.file_path);     // Catch: Exception -> L8
        return new SimpleDateFormat("yyyy-MM-dd").format(Long.valueOf(r3.lastModified()));
    L5:
        return this.recentTag;
    }

    public Long getCreatedTime() {
        long r3 = new File(this.file_path).lastModified();     // Catch: Exception -> L4
        this.createdTime = r3;     // Catch: Exception -> L4
        return Long.valueOf(r3);
    L5:
        return 0L;
    }

    public long getFileDuration() {
        if (getFileInfo() != null) goto L5;
    L12:
        return 0;
    L5:
        if (getFileInfo().getDuration() == null) goto L12;
        long r3 = getFileInfo().getDuration().longValue();
        if (r3 >= 1) goto L11;
        return 0;
    L11:
        return r3 / 1000;
    }

    public String getFile_duration() {
        if (getFileInfo() != null) goto L5;
    L34:
        return "";
    L5:
        if (getFileInfo().getDuration() == null) goto L34;
        long r3 = getFileInfo().getDuration().longValue();
        if (r3 >= 1) goto L10;
        return "";
    L10:
        DecimalFormat r4 = new DecimalFormat("0.00");
        float r5 = r3;
        if (r5 >= 60000.0f) goto L19;
        if (MyApplication.d() == null) goto L17;
        return MyApplication.d().getString(R.string.duration_in_seconds, new Object[]{r4.format(r5 / 1000.0f)});
    L17:
        return r4.format(r5 / 1000.0f) + " seconds";
    L19:
        if (r5 >= 3600000.0f) goto L27;
        if (MyApplication.d() == null) goto L25;
        return MyApplication.d().getString(R.string.duration_in_minutes, new Object[]{r4.format(r5 / 60000.0f)});
    L25:
        return r4.format(r5 / 60000.0f) + " minutes";
    L27:
        if (r5 <= 3600000.0f) goto L34;
        if (MyApplication.d() == null) goto L33;
        return MyApplication.d().getString(R.string.duration_in_hours, new Object[]{r4.format(r5 / 3600000.0f)});
    L33:
        return r4.format(r5 / 3600000.0f) + " hours";
    }

    public String getFile_duration_inDetail() {
        if (getFileInfo() != null) goto L5;
    L46:
        return "";
    L5:
        if (getFileInfo().getDuration() == null) goto L46;
        long r3 = getFileInfo().getDuration().longValue();
        if (r3 >= 1) goto L10;
        return "";
    L10:
        long r4 = (long) (r3 / 1000.0f);
        long r6 = r4 % 60;
        long r10 = (r4 % 3600) / 60;
        long r5 = (r4 % 86400) / 3600;
        if (r5 <= 0) goto L31;
        if (r6 >= 10) goto L21;
        if (r10 >= 10) goto L19;
        return r5 + ":0" + r10 + ":0" + r6;
    L19:
        return r5 + ":" + r10 + ":0" + r6;
    L21:
        if (r6 <= 9) goto L29;
        if (r10 >= 10) goto L27;
        return r5 + ":0" + r10 + ":" + r6;
    L27:
        return r5 + ":" + r10 + ":" + r6;
    L29:
        return r5 + ":" + r10 + ":" + r6;
    L31:
        if (r10 <= 0) goto L39;
        if (r6 >= 10) goto L37;
        return r10 + ":0" + r6;
    L37:
        return r10 + ":" + r6;
    L39:
        if (r6 <= 0) goto L46;
        if (r6 >= 10) goto L45;
        return "0:0" + r6;
    L45:
        return "0:" + r6;
    }

    public String getRecentTag() {
        return this.recentTag;
    }

    public long getRow_ID() {
        return this.row_ID;
    }

    public String getStringSizeLengthFile() {
        if (getFileInfo() != null) goto L5;
        return "";
    L5:
        long r3 = getFileInfo().size;
        if (r3 >= 1) goto L8;
        return "";
    L8:
        DecimalFormat r4 = new DecimalFormat("0.00");
        float r5 = r3;
        if (r5 >= 1048576.0f) goto L13;
        return r4.format(r5 / 1024.0f) + " Kb";
    L13:
        if (r5 >= 1.0737418E9f) goto L17;
        return r4.format(r5 / 1048576.0f) + " Mb";
    L17:
        if (r5 < 1.0995116E12f) goto L19;
        return "";
    L19:
        return r4.format(r5 / 1.0737418E9f) + " Gb";
    }

    public int hashCode() {
        if (this.isFindDuplicate == false) goto L7;
        return getFileInfo().hashCode();
    L7:
        return this.file_path.hashCode();
    }

    @Override // com.malmstein.fenster.model.BaseFile
    public String toString() {
        return "VideoFileInfo{row_ID=" + this.row_ID + ", file_path='" + this.file_path + "', file_name='" + this.file_name + "', createdTime=" + this.createdTime + ", isDirectory=" + this.isDirectory + ", lastPlayedDuration=" + this.lastPlayedDuration + ", newTag='" + this.newTag + "', resolution='" + this.resolution + "', recentTag='" + this.recentTag + "'}";
    }
}
