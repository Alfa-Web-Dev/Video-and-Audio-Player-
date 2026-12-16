package com.google.android.play.core.hsdp.service;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class HsdpReportRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f34350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f34351c;

    public HsdpReportRequest(String r3, int r4, int r5) {
        Objects.requireNonNull(r3, "targetPackage cannot be null");
        this.f34349a = r3;
        this.f34350b = r4;
        this.f34351c = r5;
    }

    public int a() {
        return this.f34350b;
    }

    public int b() {
        return this.f34351c;
    }

    public String c() {
        return this.f34349a;
    }
}
