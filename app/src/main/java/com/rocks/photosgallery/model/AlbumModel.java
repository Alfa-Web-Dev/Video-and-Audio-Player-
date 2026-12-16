package com.rocks.photosgallery.model;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public class AlbumModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f72772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f72773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f72777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f72779h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f72780i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f72781j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f72782k;

    public AlbumModel() {
        this.f72780i = 0;
        this.f72781j = 0;
    }

    public Long a() {
        return this.f72777f;
    }

    public String b() {
        if (TextUtils.isEmpty(this.f72778g) == false) goto L7;
        return "" + this.f72780i;
    L7:
        return this.f72778g;
    }

    public String c() {
        return this.f72776e;
    }

    public String d() {
        return this.f72775d;
    }

    public String e() {
        return this.f72774c;
    }

    public String f() {
        return this.f72779h;
    }

    public void g(Long r3) {
        this.f72777f = r3;
    }

    public void h(String r3) {
        this.f72778g = r3;
    }

    public void i(String r3) {
        this.f72776e = r3;
    }

    public void j(String r3) {
        this.f72775d = r3;
    }

    public void k(String r3) {
        this.f72774c = r3;
    }

    public void l(String r3) {
        this.f72779h = r3;
    }
}
