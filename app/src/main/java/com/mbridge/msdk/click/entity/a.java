package com.mbridge.msdk.click.entity;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f51658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f51659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f51660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f51661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f51662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f51663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f51664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f51665h;

    public a() {
    }

    public String a() {
        return "statusCode=" + this.f51663f + ", location=" + this.f51658a + ", contentType=" + this.f51659b + ", contentLength=" + this.f51662e + ", contentEncoding=" + this.f51660c + ", referer=" + this.f51661d;
    }

    @NonNull
    public String toString() {
        return "ClickResponseHeader{location='" + this.f51658a + "', contentType='" + this.f51659b + "', contentEncoding='" + this.f51660c + "', referer='" + this.f51661d + "', contentLength=" + this.f51662e + ", statusCode=" + this.f51663f + ", url='" + this.f51664g + "', exception='" + this.f51665h + "'}";
    }
}
