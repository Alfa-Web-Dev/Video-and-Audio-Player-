package com.google.firebase.crashlytics.internal.common;

/* JADX INFO: loaded from: classes4.dex */
public class BuildIdInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42027c;

    public BuildIdInfo(String r3, String r4, String r5) {
        this.f42025a = r3;
        this.f42026b = r4;
        this.f42027c = r5;
    }

    public String a() {
        return this.f42026b;
    }

    public String b() {
        return this.f42027c;
    }

    public String c() {
        return this.f42025a;
    }
}
