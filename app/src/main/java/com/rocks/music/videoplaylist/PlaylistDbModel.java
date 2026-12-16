package com.rocks.music.videoplaylist;

import androidx.room.Entity;
import com.google.gson.annotations.SerializedName;
import com.malmstein.fenster.model.VideoFileInfo;

/* JADX INFO: loaded from: classes6.dex */
@Entity(tableName = "videoPlaylistTable")
public class PlaylistDbModel implements SerializedName {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f71418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f71419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f71420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f71421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f71422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f71423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f71424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f71425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f71426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f71427k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f71428l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Boolean f71429m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f71430n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f71431o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f71432p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f71433q;

    public PlaylistDbModel() {
        this.f71418b = 0;
        this.f71424h = 0L;
        this.f71425i = "";
        this.f71426j = "";
        this.f71427k = "";
    }

    public VideoFileInfo a() {
        VideoFileInfo r3 = new VideoFileInfo();
        r3.row_ID = this.f71418b;
        r3.file_name = this.f71421e;
        r3.file_path = this.f71420d;
        r3.createdTime = this.f71422f;
        r3.isDirectory = this.f71423g;
        r3.lastPlayedDuration = this.f71424h;
        r3.newTag = this.f71425i;
        r3.resolution = this.f71426j;
        r3.recentTag = this.f71427k;
        r3.fileLocation = this.f71428l;
        return r3;
    }

    @Override // com.google.gson.annotations.SerializedName
    public String[] alternate() {
        return new String[0];
    }

    @Override // java.lang.annotation.Annotation
    public Class annotationType() {
        return null;
    }

    public void b(String r3) {
        this.f71432p = r3;
    }

    @Override // com.google.gson.annotations.SerializedName
    public String value() {
        return null;
    }

    public PlaylistDbModel(VideoFileInfo r3, Boolean r4, long r5, long r7, String r9, String r10) {
        this.f71418b = 0;
        this.f71424h = 0L;
        this.f71425i = "";
        this.f71426j = "";
        this.f71427k = "";
        this.f71418b = r3.row_ID;
        this.f71421e = r3.file_name;
        this.f71420d = r3.file_path;
        this.f71422f = r3.createdTime;
        this.f71423g = r3.isDirectory;
        this.f71424h = r3.lastPlayedDuration;
        this.f71425i = r3.newTag;
        this.f71426j = r3.resolution;
        this.f71427k = r3.recentTag;
        this.f71428l = r3.fileLocation;
        this.f71429m = r4;
        this.f71430n = r5;
        this.f71431o = r7;
        this.f71432p = r9;
        this.f71433q = r10;
    }
}
