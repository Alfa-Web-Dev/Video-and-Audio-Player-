package com.rocks.photosgallery.model;

import com.google.gson.annotations.SerializedName;
import com.malmstein.fenster.model.StatusMediaType;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class PhotoBaseFile extends StatusMediaType implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f72783a;

    @SerializedName("count")
    int count;

    @SerializedName("file_info")
    FileInfo fileInfo;

    @SerializedName("position")
    int position;

    public static class FileInfo implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f72784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f72785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f72786c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f72787d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f72788e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f72789f;

        public FileInfo(int r3, int r4, long r5, int r6) {
            this.f72784a = r3;
            this.f72785b = r4;
            this.f72786c = r5;
            this.f72789f = r6;
        }

        public boolean equals(Object r7) {
            if ((r7 instanceof FileInfo) == true) goto L5;
            return false;
        L5:
            FileInfo r8 = (FileInfo) r7;
            if (r8.f72784a == this.f72784a) goto L8;
        L17:
            return false;
        L8:
            if (r8.f72785b != this.f72785b) goto L17;
            if (r8.f72786c != this.f72786c) goto L17;
            if (r8.f72788e != this.f72788e) goto L17;
            if (r8.f72787d != this.f72787d) goto L17;
            return true;
        }

        public int hashCode() {
            return (int) (13 ^ (((this.f72786c * 37) + ((long) ((this.f72784a + this.f72785b) ^ 21))) + (this.f72788e + this.f72787d)));
        }
    }

    public PhotoBaseFile() {
    }

    public FileInfo d() {
        return this.fileInfo;
    }

    public void f(FileInfo r3) {
        this.fileInfo = r3;
    }

    public void increment() {
        this.count++;
    }

    public void setFindDuplicate(boolean r3) {
        this.f72783a = r3;
    }
}
