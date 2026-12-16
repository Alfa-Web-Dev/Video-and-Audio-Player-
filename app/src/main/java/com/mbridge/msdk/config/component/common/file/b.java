package com.mbridge.msdk.config.component.common.file;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f51917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f51918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f51919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f51920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f51921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f51922f;

    public b() {
    }

    public String a() {
        return this.f51919c + this.f51917a;
    }

    public void b(String r3) {
        this.f51917a = r3;
    }

    public void c(String r3) {
        this.f51918b = r3;
    }

    public String d() {
        return this.f51921e;
    }

    public void e(String r3) {
        this.f51921e = r3;
    }

    @NonNull
    public String toString() {
        return "FileDescription{fileName='" + this.f51917a + "', fileType='" + this.f51918b + "', dirPath='" + this.f51919c + "', unZipDirPath='" + this.f51920d + "', unZipFilePath='" + this.f51921e + "', fileExists=" + this.f51922f + '}';
    }

    public void a(String r3) {
        this.f51919c = r3;
    }

    public String b() {
        return this.f51918b;
    }

    public String c() {
        return this.f51920d;
    }

    public void d(String r3) {
        this.f51920d = r3;
    }

    public boolean e() {
        return this.f51922f;
    }

    public void a(boolean r3) {
        this.f51922f = r3;
    }
}
