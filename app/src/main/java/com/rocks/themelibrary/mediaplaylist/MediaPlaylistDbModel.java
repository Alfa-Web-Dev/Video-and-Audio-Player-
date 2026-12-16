package com.rocks.themelibrary.mediaplaylist;

import androidx.room.Entity;

/* JADX INFO: loaded from: classes6.dex */
@Entity(tableName = "mp3PlaylistTable")
public class MediaPlaylistDbModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f76233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f76234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f76235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f76236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f76237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f76238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f76239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f76240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f76241i;

    public MediaPlaylistDbModel(long r3, long r4, String r5, String r6, String r7) {
        this.f76235c = r3;
        this.f76236d = r5;
        this.f76239g = r4;
        this.f76240h = r6;
        this.f76234b = r7;
    }

    public long a() {
        return this.f76239g;
    }

    public long b() {
        return this.f76235c;
    }

    public void c(Long r3) {
        this.f76241i = r3.longValue();
    }

    public MediaPlaylistDbModel(long r3, long r4, String r5, String r6, String r7, String r8) {
        this.f76235c = r3;
        this.f76236d = r5;
        this.f76239g = r4;
        this.f76240h = r6;
        this.f76234b = r8;
        this.f76237e = r7;
        this.f76241i = System.currentTimeMillis();
    }

    public MediaPlaylistDbModel(long r3, long r4, String r5, String r6, String r7, String r8, String r9) {
        this.f76235c = r3;
        this.f76236d = r5;
        this.f76239g = r4;
        this.f76240h = r6;
        this.f76234b = r9;
        this.f76237e = r7;
        this.f76238f = r8;
        this.f76241i = System.currentTimeMillis();
    }

    public MediaPlaylistDbModel(MediaPlaylistDbModel r3) {
        this.f76235c = r3.f76235c;
        this.f76236d = r3.f76236d;
        this.f76239g = r3.f76239g;
        this.f76240h = r3.f76240h;
        this.f76234b = "";
        this.f76237e = r3.f76237e;
        this.f76241i = System.currentTimeMillis();
    }

    public MediaPlaylistDbModel(String r3, long r4) {
        this.f76234b = r3;
        this.f76235c = r4;
    }
}
